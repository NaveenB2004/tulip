package org.cyanworks.tulip.base.exception;

/// Generic interface for module specific exception code. The point of this interface is to give
/// users a specific exception, rather than variable message and maintain a list of exception that
/// could happen in the implemented module. All Tulip modules must implement this interface and use
/// `TulipException` (or child) to communicate exceptions.
///
/// @see TulipException
/// @since 1.0
public interface ExceptionCodeSpi {
    /// Module specific exception code.
    ///
    /// @return Exception code.
    /// @since 1.0
    int getCode();

    /// Generic human-readable message related to the exception code.
    ///
    /// @return Exception message.
    /// @since 1.0
    String getMessage();
}
