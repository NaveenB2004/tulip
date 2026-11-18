package org.cyanworks.tulip.impl.linux.exception;

import org.cyanworks.tulip.base.exception.ExceptionCode;

/// Tulip Linux implementation specific exception codes.
///
/// @see LinuxImplException
/// @see ExceptionCode
/// @since 1.0
public enum LinuxImplExceptionCode implements ExceptionCode {
    ;

    final byte code;
    final String message;

    LinuxImplExceptionCode(final byte code,
                           final String message) {
        this.code = code;
        this.message = message;
    }

    @Override
    public byte getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
