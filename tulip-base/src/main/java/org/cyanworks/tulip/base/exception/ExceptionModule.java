package org.cyanworks.tulip.base.exception;

/// Generic enum for exception module. The point of this enum is to give details of which module
/// cause the exception, because even though the exception codes are specific to a module, the
/// module should be clearly identified without relying on any parsers and in centralized manner.
/// Every module that uses `TulipException` (or child) must have a record in this enum.
///
/// @see TulipException
/// @since 1.0
public enum ExceptionModule {
    TULIP,
    TULIP_BASE,
    TULIP_IMPL_LINUX
}
