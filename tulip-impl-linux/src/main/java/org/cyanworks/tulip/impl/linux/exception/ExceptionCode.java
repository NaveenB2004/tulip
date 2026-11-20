package org.cyanworks.tulip.impl.linux.exception;

import org.cyanworks.tulip.base.exception.ExceptionCodeSpi;
import org.cyanworks.tulip.base.exception.TulipException;

/// Tulip Linux implementation specific exception codes.
///
/// @see TulipException
/// @see ExceptionCodeSpi
/// @since 1.0
public enum ExceptionCode implements ExceptionCodeSpi {
    ;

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
