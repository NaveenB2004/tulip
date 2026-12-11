#ifndef TULIP_H
#define TULIP_H

#include <stdint.h>

typedef uint32_t tulip_err_t;
typedef uint32_t tulip_sig_t;

struct tulip_win_size {
    uint32_t rows;
    uint32_t cols;
};

// libtulip errors
#define TULIP_ERR               tulip_err()         // platform specific err ret impl
#define TULIP_ERR_OK            ((tulip_err_t) 0U)  // no error
#define TULIP_ERR_KO            ((tulip_err_t) 1U)  // undefined error
#define TULIP_ERR_USUP          ((tulip_err_t) 2U)  // unsupported
#define TULIP_ERR_IN_RAW        ((tulip_err_t) 3U)  // already in raw mode
#define TULIP_ERR_NOT_IN_RAW    ((tulip_err_t) 4U)  // already not in raw mode
#define TULIP_ERR_DATA_OVRFLW   ((tulip_err_t) 5U)  // data overflow while convert
#define TULIP_ERR_REG_SIG       ((tulip_err_t) 6U)  // signal handler already registered
#define TULIP_ERR_UREG_SIG      ((tulip_err_t) 7U)  // signal handler already unregistered
#define TULIP_ERR_USUP_SIG      ((tulip_err_t) 8U)  // unsupported signal
#define TULIP_ERR_SIG_ERR       ((tulip_err_t) 9U)  // err while registering signal
#define TULIP_ERR_LISTEN_SIG    ((tulip_err_t) 10U) // err on listening to signals
#define TULIP_ERR_INVAL_ARG     ((tulip_err_t) 11U) // invalid argument passed

// libtulip signals
#define TULIP_SIG_WINSIZE       ((tulip_sig_t) 1U) // window size change

// platform specific err ret function
static tulip_err_t TULIP_ERR;

// global libtulip functions
char* tulip_get_ver(void);
tulip_err_t tulip_enter_raw_mode(void);
tulip_err_t tulip_exit_raw_mode(void);
tulip_err_t tulip_get_win_size(struct tulip_win_size* tulip_win_size_p);
tulip_err_t tulip_set_win_size(const struct tulip_win_size* tulip_win_size_p);
tulip_err_t tulip_reg_sig_handler(const tulip_sig_t* tulip_sig_arr_p,
                                  const unsigned int tulip_sig_count);
tulip_err_t tulip_unreg_sig_handler(void);
tulip_err_t tulip_listen_sig(tulip_sig_t* sig);

#endif