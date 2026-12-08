package org.cyanworks.tulip.exception;

public final class TulipException extends Exception {
    private final ExceptionCode exceptionCode;

    public TulipException(final ExceptionCode exceptionCode) {
        super(exceptionCode.name());
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final String message) {
        super("[" + exceptionCode.name() + "] " + message);
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final String message,
                          final Throwable cause) {
        super("[" + exceptionCode.name() + "] " + message, cause);
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final Throwable cause) {
        super("[" + exceptionCode.name() + "]", cause);
        this.exceptionCode = exceptionCode;
    }

    public ExceptionCode getExceptionCode() {
        return exceptionCode;
    }
}
