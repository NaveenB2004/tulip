#include "tulip-linux.h"
#include "../tulip.h"

#include <errno.h>
#include <fcntl.h>
#include <string.h>
#include <stdint.h>
#include <signal.h>
#include <stdlib.h>
#include <termios.h>
#include <unistd.h>
#include <sys/ioctl.h>

struct sig_item {
    int              sig;
    struct sigaction osa;
};

int              term_mode   = -1;
struct termios   old_termios = {0};
struct termios   new_termios = {0};
struct sig_item* sig_arr_p   = NULL;
int              sig_count   = 0;
int              sig_pipe[2];

static tulip_err_t TULIP_ERR {
    switch(errno) {
        case EBADF:     return TULIP_ERR_LINUX_EBADF;
        case ENOTTY:    return TULIP_ERR_LINUX_ENOTTY;
        case EINTR:     return TULIP_ERR_LINUX_EINTR;
        case EINVAL:    return TULIP_ERR_LINUX_EINVAL;
        case EIO:       return TULIP_ERR_LINUX_EIO;
        case ERANGE:    return TULIP_ERR_LINUX_ERANGE;
        case ENOTSUP:   return TULIP_ERR_LINUX_ENOTSUP;
        case EFAULT:    return TULIP_ERR_LINUX_EFAULT;
        case EMFILE:    return TULIP_ERR_LINUX_EMFILE;
        case ENFILE:    return TULIP_ERR_LINUX_ENFILE;
        default:        return TULIP_ERR_KO;
    }
}

static void tulip_sig_catch(int sig) {
    write(sig_pipe[1], &sig, sizeof(sig));
}

char* tulip_get_ver(void) {
    return TULIP_VER;
}

tulip_err_t tulip_enter_raw_mode() {
    if (term_mode == 1) return TULIP_ERR_IN_RAW;
    if (term_mode == -1) {
        if (tcgetattr(0, &old_termios) == -1) return TULIP_ERR;
        memcpy(&new_termios, &old_termios, sizeof(struct termios));
        cfmakeraw(&new_termios);
    }
    if (tcsetattr(0, TCSAFLUSH, &new_termios) == -1) return TULIP_ERR;
    term_mode = 1;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_exit_raw_mode() {
    if (term_mode != 1) return TULIP_ERR_NOT_IN_RAW;
    if (tcsetattr(0, TCSAFLUSH, &old_termios) == -1) return TULIP_ERR;
    term_mode = 0;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_get_win_size(struct tulip_win_size* tulip_win_size_p) {
    if (tulip_win_size_p == NULL) return TULIP_ERR_INVAL_ARG;
    struct winsize winsize = {0};
    if (ioctl(0, TIOCGWINSZ, &winsize) == -1) return TULIP_ERR;
    tulip_win_size_p -> rows = winsize.ws_row;
    tulip_win_size_p -> cols = winsize.ws_col;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_set_win_size(const struct tulip_win_size* tulip_win_size_p) {
    if (tulip_win_size_p == NULL) return TULIP_ERR_INVAL_ARG;
    struct winsize winsize = {0};
    winsize.ws_row = tulip_win_size_p -> rows;
    winsize.ws_col = tulip_win_size_p -> cols;
    if (ioctl(0, TIOCSWINSZ, &winsize) == -1) return TULIP_ERR;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_reg_sig_handler(const tulip_sig_t* tulip_sig_arr_p,
                                  const unsigned int tulip_sig_count) {
    if (tulip_sig_arr_p == NULL) return TULIP_ERR_INVAL_ARG;
    if (sig_arr_p != NULL) return TULIP_ERR_REG_SIG;

    if (pipe(sig_pipe) == -1) return TULIP_ERR;
    int flags = fcntl(sig_pipe[1], F_GETFL);
    if (flags < 0) return TULIP_ERR;
    if (fcntl(sig_pipe[1], F_SETFL, flags | O_NONBLOCK) == -1) return TULIP_ERR;

    struct sigaction sa;
    sa.sa_handler = tulip_sig_catch;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = SA_RESTART;

    sig_arr_p = calloc(sizeof(struct sig_item), tulip_sig_count);
    sig_count = 0;
    for (int i = 0; i < tulip_sig_count; i++) {
        switch(tulip_sig_arr_p[i]) {
            case TULIP_SIG_WINSIZE:
                sig_arr_p[i].sig = SIGWINCH;
                break;
            default:
                tulip_unreg_sig_handler();
                return TULIP_ERR_USUP_SIG;
        }
        if (sigaction(sig_arr_p[i].sig, &sa, &sig_arr_p[i].osa) == -1) {
            tulip_unreg_sig_handler();
            return TULIP_ERR_SIG_ERR;
        }
        sig_count++;
    }

    return TULIP_ERR_OK;
}

tulip_err_t tulip_unreg_sig_handler() {
    if (sig_arr_p == NULL) return TULIP_ERR_UREG_SIG;
    for (int i = 0; i < sig_count; i++) {
        if (sigaction(sig_arr_p[i].sig, &sig_arr_p[i].osa, NULL))
            return TULIP_ERR;
    }
    free(sig_arr_p);
    sig_arr_p = NULL;
    for (int i = 0; i < 2; i++) {
        if (close(sig_pipe[i]) == -1) return TULIP_ERR;
    }
    return TULIP_ERR_OK;
}

tulip_err_t tulip_listen_sig(tulip_sig_t* sig) {
    if (sig_arr_p == NULL) return TULIP_ERR_UREG_SIG;
    int tmp_sig;
    ssize_t c = read(sig_pipe[0], &tmp_sig, sizeof(tmp_sig));
    switch(c) {
        case 0:
            *sig = 0;
            return TULIP_ERR_OK;
        case -1:
            *sig = 0;
            return TULIP_ERR_KO;
        default:
            switch(tmp_sig) {
                case SIGWINCH:
                    *sig = TULIP_SIG_WINSIZE;
                    return TULIP_ERR_OK;
            }
    }
}
