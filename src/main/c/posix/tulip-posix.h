#ifndef TULIP_POSIX_H
#define TULIP_POSIX_H

#include "../tulip.h"
#include <unistd.h>

#if !defined(_POSIX_VERSION) || (_POSIX_VERSION <= 0)
#   error "Not a POSIX-compliant environment"
#else
#   if (_POSIX_VERSION >= 202405L)
#       define TULIP_POSIX_VERSION  2024
#   elif (_POSIX_VERSION >= 200809L)
#       define TULIP_POSIX_VERSION  2008
#   elif (_POSIX_VERSION >= 200112L)
#       define TULIP_POSIX_VERSION  2001
#   else
#       error "POSIX version is too old"
#   endif
#endif

#define TULIP_ERR_POSIX_EBADF          ((tulip_err_t) 1000U)
#define TULIP_ERR_POSIX_ENOTTY         ((tulip_err_t) 1001U)
#define TULIP_ERR_POSIX_EINTR          ((tulip_err_t) 1002U)
#define TULIP_ERR_POSIX_EINVAL         ((tulip_err_t) 1003U)
#define TULIP_ERR_POSIX_EIO            ((tulip_err_t) 1004U)
#define TULIP_ERR_POSIX_ERANGE         ((tulip_err_t) 1005U)

#endif