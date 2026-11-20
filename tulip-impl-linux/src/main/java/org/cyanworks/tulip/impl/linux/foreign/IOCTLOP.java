package org.cyanworks.tulip.impl.linux.foreign;

/// Linux IOCTL Op-codes required for Tulip. The codes given here are only for generic-linux
/// implementations. For more info, see `asm-generic/ioctls.h` (Linux UAPI).
///
/// @see IOCTLBC
/// @since 1.0
public enum IOCTLOP {
    /// Get the current serial port settings.
    TCGETS2(IOCTLBC._IOR('T', 0x2A, Struct.TERMIOS2)),
    /// Set the current serial port settings.
    TCSETS2(IOCTLBC._IOW('T', 0x2B, Struct.TERMIOS2)),
    /// Allow the output buffer to drain, and set the current serial port settings.
    TCSETSW2(IOCTLBC._IOW('T', 0x2C, Struct.TERMIOS2)),
    /// Allow the output buffer to drain, discard pending input, and set the current serial port
    /// settings.
    TCSETSF2(IOCTLBC._IOW('T', 0x2D, Struct.TERMIOS2)),
    /// Get window size.
    TIOCGWINSZ(0x5413),
    /// Set window size.
    TIOCSWINSZ(0x5414),
    /// Discard pending data.
    /// |Argument|Description|
    /// |---|---|
    /// |TCIFLUSH|flushes data received but not read.|
    /// |TCOFLUSH|flushes data written but not transmitted.|
    /// |TCIOFLUSH|flushes both data received but not read, and data written but not transmitted.|
    TCFLSH(0x540B);

    private final int value;

    IOCTLOP(final int value) {
        this.value = value;
    }

    /// Get op-code (as 32-bit value).
    ///
    /// @return Op-code
    /// @since 1.0
    public int getValue() {
        return value;
    }
}
