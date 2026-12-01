#ifndef TULIP_H
#define TULIP_H

#include <stdint.h>

typedef uint32_t tulip_err_t;

struct tulip_win_size {
    uint32_t cols;
    uint32_t rows;
};

#define TULIP_ERR_OK            ((tulip_err_t) 0U) // no error
#define TULIP_ERR_KO            ((tulip_err_t) 1U) // undefined error
#define TULIP_ERR_USUP          ((tulip_err_t) 2U) // unsupported
#define TULIP_ERR_IN_RAW        ((tulip_err_t) 3U) // already in raw mode
#define TULIP_ERR_NOT_IN_RAW    ((tulip_err_t) 4U) // already not in raw mode
#define TULIP_ERR_DATA_OVRFLW   ((tulip_err_t) 5U) // data overflow while convert

tulip_err_t tulip_enter_raw_mode(void);
tulip_err_t tulip_exit_raw_mode(void);
tulip_err_t tulip_get_win_size(struct tulip_win_size* tulip_win_size_p);
tulip_err_t tulip_set_win_size(const struct tulip_win_size* tulip_win_size_p);
tulip_err_t tulip_sig_handler(const void (*sig_handler_p) (uint32_t));

#endif