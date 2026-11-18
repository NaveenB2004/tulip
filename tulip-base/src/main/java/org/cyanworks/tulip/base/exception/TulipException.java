package org.cyanworks.tulip.base.exception;

/// Generic exception class for all Tulip modules. All the implementing modules must use their own
/// defined `ExceptionCode` and generic module name defined in `ExceptionModule`. See respective
/// classes for in-depth information.
///
/// @see ExceptionCode
/// @see ExceptionModule
/// @since 1.0
public class TulipException extends Exception {
    private final ExceptionCode exceptionCode;
    private final ExceptionModule exceptionModule;

    /// Construct exception with exception code and exception module.
    ///
    /// @param exceptionCode   Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode())
    /// @param exceptionModule Generic module name specified in `ExceptionModule` that can later
    /// retrieved with [getExceptionModule()](#getExceptionModule())
    /// @see ExceptionCode
    /// @see ExceptionModule
    /// @since 1.0
    public TulipException(final ExceptionCode exceptionCode,
                          final ExceptionModule exceptionModule) {
        this.exceptionCode = exceptionCode;
        this.exceptionModule = exceptionModule;
    }

    /// Construct exception with exception code, exception module, and specific message.
    ///
    /// @param exceptionCode   Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param exceptionModule Generic module name specified in `ExceptionModule` that can later
    /// retrieved with [getExceptionModule()](#getExceptionModule()).
    /// @param message         Exception specific message. This may differ from the generic message
    /// defined in `ExceptionCode`.
    /// @see ExceptionCode
    /// @see ExceptionModule
    /// @since 1.0
    public TulipException(final ExceptionCode exceptionCode,
                          final ExceptionModule exceptionModule,
                          final String message) {
        this.exceptionCode = exceptionCode;
        this.exceptionModule = exceptionModule;
        super(message);
    }

    /// Construct exception with exception code, exception module, and specific cause.
    ///
    /// @param exceptionCode   Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param exceptionModule Generic module name specified in `ExceptionModule` that can later
    /// retrieved with [getExceptionModule()](#getExceptionModule()).
    /// @param cause           Exception specific cause. defined in `ExceptionCode`
    /// @see ExceptionCode
    /// @see ExceptionModule
    /// @since 1.0
    public TulipException(final ExceptionCode exceptionCode,
                          final ExceptionModule exceptionModule,
                          final Throwable cause) {
        this.exceptionCode = exceptionCode;
        this.exceptionModule = exceptionModule;
        super(cause);
    }

    /// Construct exception with exception code, exception module, specific message, and specific
    /// cause.
    ///
    /// @param exceptionCode   Module specific exception code defined by `ExceptionCode` that can
    /// later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param exceptionModule Generic module name specified in `ExceptionModule` that can later
    /// retrieved with [getExceptionModule()](#getExceptionModule()).
    /// @param message         Exception specific message. This may differ from the generic message
    /// defined in `ExceptionCode`.
    /// @param cause           Exception specific cause.
    /// @see ExceptionCode
    /// @see ExceptionModule
    /// @since 1.0
    public TulipException(final ExceptionCode exceptionCode,
                          final ExceptionModule exceptionModule,
                          final String message,
                          final Throwable cause) {
        this.exceptionCode = exceptionCode;
        this.exceptionModule = exceptionModule;
        super(message, cause);
    }

    /// Retrieve exception code that specific to the module. See module specific implementation of
    /// `ExceptionCode` for more details.
    ///
    /// @return Exception code specific to the module.
    /// @see ExceptionCode
    /// @since 1.0
    public ExceptionCode getExceptionCode() {
        return exceptionCode;
    }

    /// Retrieve generic module identifier specific to the module. See `ExceptionModule` for more
    /// details.
    ///
    /// @return Module identifier specific to the module.
    /// @see ExceptionModule
    /// @since 1.0
    public ExceptionModule getExceptionModule() {
        return exceptionModule;
    }
}
