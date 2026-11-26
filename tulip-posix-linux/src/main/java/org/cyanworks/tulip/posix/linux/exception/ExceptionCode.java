package org.cyanworks.tulip.posix.linux.exception;

import org.cyanworks.tulip.base.exception.ExceptionCodeSpi;

public enum ExceptionCode implements ExceptionCodeSpi {
    ;

    private final int code;
    private final String message;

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
