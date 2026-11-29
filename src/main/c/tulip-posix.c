#include <unistd.h>

#ifdef _POSIX_VERSION
#   if _POSIX_VERSION < 200112L
#       error("POSIX version is older than POSIX.1-2001")
#   endif
#else
#   error("Not a POSIX-compliant environment")
#endif

#include "tulip.h"
#include <errno.h>
#include <string.h>
#include <stdint.h>
#include <sys/socket.h>
#include <sys/un.h>

int sock_fd;
struct sockaddr_un addr = {0};

static int tulip_connect(char* tulip_sock) {
    if ((sock_fd = socket(AF_UNIX, SOCK_STREAM, 0) == -1) return errno;
    addr.sun_family = AF_UNIX;
    strncpy(addr.sun_path, tulip_sock, sizeof(addr.sun_path) - 1);
    if (connect(sock_fd, (struct sockaddr*) &addr, sizeof(sockaddr) == -1) return errno;
}



uint32_t tulip_init(char*       tulip_sock_dir,
                    uint64_t    tulip_sock_passwd) {
    const char* tulip_sock = strncat(tulip_sock_dir, TULIP_SOCK_NAME, sizeof(TULIP_SOCK_NAME));
    if (strlen(tulip_sock) + 1 > sizeof(addr.sun_path)) return TULIP_ERR_SOCK_PATH_SIZE;

    const int connect_ret = tulip_connect(tulip_sock);
    if (connect_ret != 0) {
        errno = connect_ret;
        return TULIP_ERR_SOCK_CONNECT;
    }


}
