package org.cyanworks.tulip.impl.linux.exception;

import org.cyanworks.tulip.base.exception.ExceptionCodeSpi;
import org.cyanworks.tulip.base.exception.TulipException;

/// Tulip Linux implementation specific exception codes.
///
/// @see TulipException
/// @see ExceptionCodeSpi
/// @since 1.0
public enum ExceptionCode implements ExceptionCodeSpi {
    NULL_ARG(0x00, "null argument received"),
    NO_GLIBC(0x01, "glibc version/release symbol lookup failure"),
    NO_IOCTL(0x02, "ioctl symbol lookup failure"),
    DOWNCALL(0x03, "ffma downcall handler exception"),
    NATIVE_ERR(0x04, "native call returned error");

    final int code;
    final String message;

    ExceptionCode(final int code,
                  final String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
