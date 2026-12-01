#include "../tulip.h"
#include "tulip-posix.h"

#include <errno.h>
#include <string.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <termios.h>
#include <unistd.h>

int             term_mode   = -1;
struct termios  old_termios = {0};
struct termios  new_termios = {0};

static tulip_err_t tulip_err() {
    switch(errno) {
        case EBADF:     return TULIP_ERR_POSIX_EBADF;
        case ENOTTY:    return TULIP_ERR_POSIX_ENOTTY;
        case EINTR:     return TULIP_ERR_POSIX_EINTR;
        case EINVAL:    return TULIP_ERR_POSIX_EINVAL;
        case EIO:       return TULIP_ERR_POSIX_EIO;
        case ERANGE:    return TULIP_ERR_POSIX_ERANGE;
        default:        return TULIP_ERR_KO;
    }
}

tulip_err_t tulip_enter_raw_mode() {
    if (term_mode == 1) return TULIP_ERR_IN_RAW;
    if (term_mode == -1) {
        if (tcgetattr(0, &old_termios) == -1) return tulip_err();
        memcpy(&new_termios, &old_termios, sizeof(struct termios));
        new_termios.c_iflag &= ~(IGNBRK | BRKINT | PARMRK | ISTRIP | INLCR | IGNCR | ICRNL | IXON);
        new_termios.c_oflag &= ~OPOST;
        new_termios.c_lflag &= ~(ECHO | ECHONL | ICANON | ISIG | IEXTEN);
        new_termios.c_cflag &= ~(CSIZE | PARENB);
        new_termios.c_cflag |= CS8;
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
    #if (TULIP_POSIX_VERSION == 2024)
        struct winsize winsize;
        if (tcgetwinsize(0, &winsize) == -1) return tulip_err();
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
    #if (TULIP_POSIX_VERSION == 2024)
        struct winsize winsize;
        winsize.ws_col = tulip_win_size_p -> cols;
        winsize.ws_row = tulip_win_size_p -> rows;
        if (tcsetwinsize(0, &winsize) == -1) return tulip_err();
        return TULIP_ERR_OK;
    #else
        return TULIP_ERR_USUP;
    #endif
}

tulip_err_t tulip_sig_handler(const void (*sig_handler) (uint32_t)) {

}
