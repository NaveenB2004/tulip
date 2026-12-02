#include "../tulip.h"
#include "tulip-posix.h"

#include <errno.h>
#include <string.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <signal.h>
#include <termios.h>
#include <unistd.h>

#ifdef _DEFAULT_SOURCE
#   include <asm/termbits.h>
#   include <sys/ioctl.h>
#endif

struct sig_item {
    int                 sig;
    struct sigaction    osa  = {0};
    struct sig_arr*     next = NULL;
};

int                 term_mode               = -1;
struct termios      old_termios             = {0};
struct termios      new_termios             = {0};
void (*ffm_sig_handler_p) (uint32_t)        = NULL;
struct sig_item*    sig_arr_p               = NULL;
unsigned int        sig_count               = 0;

static tulip_err_t tulip_err() {
    switch(errno) {
        case EBADF:     return TULIP_ERR_POSIX_EBADF;
        case ENOTTY:    return TULIP_ERR_POSIX_ENOTTY;
        case EINTR:     return TULIP_ERR_POSIX_EINTR;
        case EINVAL:    return TULIP_ERR_POSIX_EINVAL;
        case EIO:       return TULIP_ERR_POSIX_EIO;
        case ERANGE:    return TULIP_ERR_POSIX_ERANGE;
        case ENOTSUP:   return TULIP_ERR_POSIX_ENOTSUP;
        case EFAULT:    return TULIP_ERR_POSIX_EFAULT;
        default:        return TULIP_ERR_KO;
    }
}

static void sig_handler(int sig) {
    tulip_sig_t tulip_sig = 0;
    switch(sig) {
        case SIGWINCH:
            tulip_sig = TULIP_SIG_WINSIZE;
            break;
    }
    ffm_sig_handler(tulip_sig);
}

tulip_err_t tulip_enter_raw_mode() {
    if (term_mode == 1) return TULIP_ERR_IN_RAW;
    if (term_mode == -1) {
        if (tcgetattr(0, &old_termios) == -1) return tulip_err();
        memcpy(&new_termios, &old_termios, sizeof(struct termios));
        #ifdef _DEFAULT_SOURCE
            cfmakeraw(&new_termios);
        #else
            new_termios.c_iflag &= ~(IGNBRK | BRKINT | PARMRK | ISTRIP | INLCR | IGNCR | ICRNL | IXON);
            new_termios.c_oflag &= ~OPOST;
            new_termios.c_lflag &= ~(ECHO | ECHONL | ICANON | ISIG | IEXTEN);
            new_termios.c_cflag &= ~(CSIZE | PARENB);
            new_termios.c_cflag |= CS8;
        #endif
    }
    if (tcsetattr(0, TCSAFLUSH, &new_termios) == -1) return tulip_err();
    term_mode = 1;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_exit_raw_mode() {
    if (term_mode == 0) return TULIP_ERR_NOT_IN_RAW;
    if (tcsetattr(0, TCSAFLUSH, &old_termios) == -1) return tulip_err();
    term_mode = 0;
}

tulip_err_t tulip_get_win_size(struct tulip_win_size* tulip_win_size_p) {
    if (tulip_win_size_p == NULL) return TULIP_ERR_INVAL_ARG;
    #if defined(_POSIX_VERSION) && (_POSIX_VERSION >= 202405L)
        struct winsize winsize;
        if (tcgetwinsize(0, &winsize) == -1) return tulip_err();
        tulip_win_size_p -> cols = winsize.ws_col;
        tulip_win_size_p -> rows = winsize.ws_row;
        return TULIP_ERR_OK;
    #elif defined(_DEFAULT_SOURCE)
        struct winsize winsize;
        if (ioctl(int fd, TIOCGWINSZ, &winsize) == -1) return tulip_err();
        tulip_win_size_p -> cols = winsize.ws_col;
        tulip_win_size_p -> rows = winsize.ws_row;
        return TULIP_ERR_OK;
    #else
        errno = 0;
        const long cols = strtoul(getenv("COLUMNS"), NULL, 10);
        const long rows = strtoul(getenv("LINES"), NULL, 10);
        if (errno != 0) return tulip_err();
        if (cols > UINT32_MAX || rows > UINT32_MAX) return TULIP_ERR_DATA_OVRFLW;
        tulip_win_size_p -> cols = cols;
        tulip_win_size_p -> rows = rows;
        return TULIP_ERR_OK;
    #endif
}

tulip_err_t tulip_set_win_size(const struct tulip_win_size* tulip_win_size_p) {
    if (tulip_win_size_p == NULL) return TULIP_ERR_INVAL_ARG;
    #if defined(_POSIX_VERSION) && (_POSIX_VERSION >= 202405L)
        struct winsize winsize;
        winsize.ws_col = tulip_win_size_p -> cols;
        winsize.ws_row = tulip_win_size_p -> rows;
        if (tcsetwinsize(0, &winsize) == -1) return tulip_err();
        return TULIP_ERR_OK;
    #elif defined(_DEFAULT_SOURCE)
        struct winsize winsize;
        winsize.ws_col = tulip_win_size_p -> cols;
        winsize.ws_row = tulip_win_size_p -> rows;
        if (ioctl(int fd, TIOCSWINSZ, &winsize) == -1) return tulip_err();
        return TULIP_ERR_OK;
    #else
        return TULIP_ERR_USUP;
    #endif
}

tulip_err_t tulip_sig_handler(const void (*tulip_sig_handler_p) (uint32_t),
                              const tulip_sig_t* tulip_sig_arr_p,
                              const unsigned int tulip_sig_count) {
    if (ffm_sig_handler_p != NULL) return TULIP_ERR_REG_SIG;
    if (tulip_sig_handler_p == NULL || tulip_sig_arr_p == NULL) return TULIP_ERR_INVAL_ARG;
    ffm_sig_handler_p = tulip_sig_handler_p;

    struct sigaction sa = {0};
    sa.sa_handler = &sig_handler;
    sigemptyset(&sa.sa_mask);

    struct sig_item* sig_item = (struct sig_item*) malloc(sizeof(struct sig_arr));

    sig_count = tulip_sig_count;
    for (int i = 0; i < tulip_sig_count; i++) {
        if (tulip_sig_arr_p[i] == TULIP_SIG_WINSIZE) {
            #if (TULIP_POSIX_VERSION == 2024)
                if (sigaction(SIGWINCH, &sa, sig_arr_p[i] -> osa) == -1) return tulip_err();
            #else
                errno = TULIP_SIG_WINSIZE;
                return TULIP_ERR_USUP_SIG;
            #endif
        } else {
            errno = 0;
            return TULIP_ERR_USUP_SIG;
        }
    }
}

tulip_err_t tulip_unreg_sig_handler() {
    if (ffm_sig_handler == NULL) return TULIP_ERR_UREG_SIG;
    for (int i = 0; i < tulip_sig_count; i++) {
        if (sigaction(sig_arr[i] -> sig, sig_arr[i] -> osa, NULL) == -1) return tulip_err();
    }
    sig_arr = NULL;
    sig_count = 0;
    ffm_sig_handler = NULL;
}
