#ifndef TULIP_POSIX_H
#define TULIP_POSIX_H

#include "../tulip.h"
#include <unistd.h>

#define TULIP_ERR_POSIX_EBADF           ((tulip_err_t) 1000U)
#define TULIP_ERR_POSIX_ENOTTY          ((tulip_err_t) 1001U)
#define TULIP_ERR_POSIX_EINTR           ((tulip_err_t) 1002U)
#define TULIP_ERR_POSIX_EINVAL          ((tulip_err_t) 1003U)
#define TULIP_ERR_POSIX_EIO             ((tulip_err_t) 1004U)
#define TULIP_ERR_POSIX_ERANGE          ((tulip_err_t) 1005U)
#define TULIP_ERR_POSIX_ENOTSUP         ((tulip_err_t) 1006U)
#define TULIP_ERR_POSIX_EFAULT          ((tulip_err_t) 1007U)

#endif