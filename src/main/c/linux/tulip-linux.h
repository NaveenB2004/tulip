#ifndef TULIP_LINUX_H
#define TULIP_LINUX_H

#define _DEFAULT_SOURCE
#define TULIP_VER "linux-1.0.0"

#include "../tulip.h"

// libtulip-linux errors
#define TULIP_ERR_LINUX_EBADF           ((tulip_err_t) 1000U)
#define TULIP_ERR_LINUX_ENOTTY          ((tulip_err_t) 1001U)
#define TULIP_ERR_LINUX_EINTR           ((tulip_err_t) 1002U)
#define TULIP_ERR_LINUX_EINVAL          ((tulip_err_t) 1003U)
#define TULIP_ERR_LINUX_EIO             ((tulip_err_t) 1004U)
#define TULIP_ERR_LINUX_ERANGE          ((tulip_err_t) 1005U)
#define TULIP_ERR_LINUX_ENOTSUP         ((tulip_err_t) 1006U)
#define TULIP_ERR_LINUX_EFAULT          ((tulip_err_t) 1007U)
#define TULIP_ERR_LINUX_EMFILE          ((tulip_err_t) 1008U)
#define TULIP_ERR_LINUX_ENFILE          ((tulip_err_t) 1009U)

#endif