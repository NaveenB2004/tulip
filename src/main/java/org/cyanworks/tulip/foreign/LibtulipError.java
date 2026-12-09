package org.cyanworks.tulip.foreign;

public enum LibtulipError {
    TULIP_ERR_OK(0),
    TULIP_ERR_KO(1),
    TULIP_ERR_USUP(2),
    TULIP_ERR_IN_RAW(3),
    TULIP_ERR_NOT_IN_RAW(4),
    TULIP_ERR_DATA_OVRFLW(5),
    TULIP_ERR_REG_SIG(6),
    TULIP_ERR_UREG_SIG(7),
    TULIP_ERR_USUP_SIG(8),
    TULIP_ERR_SIG_ERR(9),
    TULIP_ERR_LISTEN_SIG(10),
    TULIP_ERR_INVAL_ARG(11),

    TULIP_ERR_LINUX_EBADF(1000),
    TULIP_ERR_LINUX_ENOTTY(1001),
    TULIP_ERR_LINUX_EINTR(1002),
    TULIP_ERR_LINUX_EINVAL(1003),
    TULIP_ERR_LINUX_EIO(1004),
    TULIP_ERR_LINUX_ERANGE(1005),
    TULIP_ERR_LINUX_ENOTSUP(1006),
    TULIP_ERR_LINUX_EFAULT(1007),
    TULIP_ERR_LINUX_EMFILE(1008),
    TULIP_ERR_LINUX_ENFILE(1009);

    private final int value;

    LibtulipError(final int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static LibtulipError valueOf(final int value) {
        for (final LibtulipError err : LibtulipError.values()) {
            if (err.value == value) return err;
        }
        return TULIP_ERR_KO;
    }
}
