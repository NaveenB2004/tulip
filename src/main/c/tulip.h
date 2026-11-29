#ifndef TULIP_H_
#   define TULIP_H_

#include <stdint.h>

#define TULIP_SOCK_NAME             "tulip.sock"
#define TULIP_SOCK_BUFF_SIZE        256

#define TULIP_ERR_OK                0U
#define TULIP_ERR_SOCK_PATH_SIZE    1U
#define TULIP_ERR_SOCK_CONNECT      2U

uint32_t tulip_init(char*       tulip_sock_path,
                    uint64_t    tulip_sock_passwd);

#endif