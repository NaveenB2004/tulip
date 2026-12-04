#include "../tulip.h"
#include "tulip-linux.h"

#include <errno.h>
#include <string.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <signal.h>
#include <termios.h>
#include <unistd.h>
#include <asm/termbits.h>
#include <sys/ioctl.h>

int                 term_mode               = -1;
struct termios      old_termios             = {0};
struct termios      new_termios             = {0};

static tulip_err_t tulip_err() {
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

tulip_err_t tulip_enter_raw_mode() {
    if (term_mode == 1) return TULIP_ERR_IN_RAW;
    if (term_mode == -1) {
        if (tcgetattr(0, &old_termios) == -1) return tulip_err();
        memcpy(&new_termios, &old_termios, sizeof(struct termios));
        cfmakeraw(&new_termios);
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
    struct winsize winsize;
    if (ioctl(0, TIOCGWINSZ, &winsize) == -1) return tulip_err();
    tulip_win_size_p -> cols = winsize.ws_col;
    tulip_win_size_p -> rows = winsize.ws_row;
    return TULIP_ERR_OK;
}

tulip_err_t tulip_set_win_size(const struct tulip_win_size* tulip_win_size_p) {
    if (tulip_win_size_p == NULL) return TULIP_ERR_INVAL_ARG;
    struct winsize winsize;
    winsize.ws_col = tulip_win_size_p -> cols;
    winsize.ws_row = tulip_win_size_p -> rows;
    if (ioctl(0, TIOCSWINSZ, &winsize) == -1) return tulip_err();
    return TULIP_ERR_OK;
}

tulip_err_t tulip_sig_handler(const void (*tulip_sig_handler_p) (uint32_t),
                              const tulip_sig_t* tulip_sig_arr_p,
                              const unsigned int tulip_sig_count) {
    if (ffm_sig_handler_p != NULL) return TULIP_ERR_REG_SIG;
    if (tulip_sig_handler_p == NULL || tulip_sig_arr_p == NULL) return TULIP_ERR_INVAL_ARG;

}

tulip_err_t tulip_unreg_sig_handler() {
    if (ffm_sig_handler == NULL) return TULIP_ERR_UREG_SIG;

    ffm_sig_handler = NULL;
}
