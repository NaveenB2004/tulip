package org.cyanworks.tulip.impl.linux.exception;

import org.cyanworks.tulip.base.exception.TulipException;

/// Tulip Linux implementation specific exception class. The generic exception codes can be found in
/// `LinuxImplExceptionCode`.
///
/// @see LinuxImplExceptionCode
/// @see TulipException
/// @since 1.0
public final class LinuxImplException extends TulipException {
    /// Construct exception with exception code.
    ///
    /// @param exceptionCode Tulip Linux implementation specific exception code.
    /// @see LinuxImplExceptionCode
    /// @since 1.0
    public LinuxImplException(final LinuxImplExceptionCode exceptionCode) {
        super(exceptionCode);
    }

    /// Construct exception with exception code and specific message.
    ///
    /// @param exceptionCode Module specific exception code defined by `LinuxImplExceptionCode` that
    /// can later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param message       Exception specific message. This may differ from the generic message
    /// defined in `LinuxImplExceptionCode`.
    /// @see LinuxImplExceptionCode
    /// @since 1.0
    public LinuxImplException(final LinuxImplExceptionCode exceptionCode,
                              final String message) {
        super(exceptionCode, message);
    }

    /// Construct exception with exception code, and specific cause.
    ///
    /// @param exceptionCode Module specific exception code defined by `LinuxImplExceptionCode` that
    /// can later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param cause         Exception specific cause. defined in `LinuxImplExceptionCode`
    /// @see LinuxImplExceptionCode
    /// @since 1.0
    public LinuxImplException(final LinuxImplExceptionCode exceptionCode,
                              final Throwable cause) {
        super(exceptionCode, cause);
    }

    /// Construct exception with exception code, specific message, and specific cause.
    ///
    /// @param exceptionCode Module specific exception code defined by `LinuxImplExceptionCode` that
    /// can later retrieved with [getExceptionCode()](#getExceptionCode()).
    /// @param message       Exception specific message. This may differ from the generic message
    /// defined in `LinuxImplExceptionCode`.
    /// @param cause         Exception specific cause.
    /// @see LinuxImplExceptionCode
    /// @since 1.0
    public LinuxImplException(final LinuxImplExceptionCode exceptionCode,
                              final String message,
                              final Throwable cause) {
        super(exceptionCode, message, cause);
    }
}
