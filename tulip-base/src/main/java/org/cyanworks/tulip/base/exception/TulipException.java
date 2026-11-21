package org.cyanworks.tulip.base.exception;

/// Generic exception class for all Tulip modules. All the implementing modules must use their own
/// defined `ExceptionCode`. See respective classes for in-depth information.
///
/// @see ExceptionCodeSpi
/// @since 1.0
public final class TulipException extends Exception {
    private final ExceptionCodeSpi exceptionCode;

    /// Construct exception with exception code.
    ///
    /// @param exceptionCode Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode())
    /// @see ExceptionCodeSpi
    /// @since 1.0
    public TulipException(final ExceptionCodeSpi exceptionCode) {
        this.exceptionCode = exceptionCode;
    }

    /// Construct exception with exception code and specific message.
    ///
    /// @param exceptionCode Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param message       Exception specific message. This may differ from the generic message
    /// defined in `ExceptionCode`.
    /// @see ExceptionCodeSpi
    /// @since 1.0
    public TulipException(final ExceptionCodeSpi exceptionCode,
                          final String message) {
        this.exceptionCode = exceptionCode;
        super(message);
    }

    /// Construct exception with exception code, and specific cause.
    ///
    /// @param exceptionCode Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param cause         Exception specific cause. defined in `ExceptionCode`
    /// @see ExceptionCodeSpi
    /// @since 1.0
    public TulipException(final ExceptionCodeSpi exceptionCode,
                          final Throwable cause) {
        this.exceptionCode = exceptionCode;
        super(cause);
    }

    /// Construct exception with exception code, specific message, and specific cause.
    ///
    /// @param exceptionCode Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param message       Exception specific message. This may differ from the generic message
    /// defined in `ExceptionCode`.
    /// @param cause         Exception specific cause.
    /// @see ExceptionCodeSpi
    /// @since 1.0
    public TulipException(final ExceptionCodeSpi exceptionCode,
                          final String message,
                          final Throwable cause) {
        this.exceptionCode = exceptionCode;
        super(message, cause);
    }

    /// Retrieve exception code that specific to the module. See module specific implementation of
    /// `ExceptionCode` for more details.
    ///
    /// @return Exception code specific to the module.
    /// @see ExceptionCodeSpi
    /// @since 1.0
    public ExceptionCodeSpi getExceptionCode() {
        return exceptionCode;
    }
}
