package org.cyanworks.tulip.exception;

public final class TulipException extends Exception {
    private final ExceptionCode exceptionCode;

    public TulipException(final ExceptionCode exceptionCode) {
        super();
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final String message) {
        super(message);
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final String message,
                          final Throwable cause) {
        super(message, cause);
        this.exceptionCode = exceptionCode;
    }

    public TulipException(final ExceptionCode exceptionCode,
                          final Throwable cause) {
        super(cause);
        this.exceptionCode = exceptionCode;
    }

    public ExceptionCode getExceptionCode() {
        return exceptionCode;
    }
}
