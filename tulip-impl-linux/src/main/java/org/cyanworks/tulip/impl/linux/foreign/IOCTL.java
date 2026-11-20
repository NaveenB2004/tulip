package org.cyanworks.tulip.impl.linux.foreign;


public enum IOCTL {
    /// get and set terminal attributes Get the current serial port settings.
    TCGETS2(IOCTLBC._IOR('T', 0x2A, Structures.TERMIOS2)),
    /// Set the current serial port settings.
    TCSETS2(IOCTLBC._IOW('T', 0x2B, Structures.TERMIOS2)),
    /// Allow the output buffer to drain, and set the current serial port settings.
    TCSETSW2(IOCTLBC._IOW('T', 0x2C, Structures.TERMIOS2)),
    /// Allow the output buffer to drain, discard pending input, and set the current serial port
    /// settings.
    TCSETSF2(IOCTLBC._IOW('T', 0x2D, Structures.TERMIOS2)),

    /// get and set window size Get window size.
    TIOCGWINSZ(0x5413),
    /// Set window size.
    TIOCSWINSZ(0x5414),
    /// discard pending data TCIFLUSH - flushes data received but not read. TCOFLUSH - flushes data
    /// written but not transmitted. TCIOFLUSH - flushes both data received but not read, and data
    /// written but not transmitted.
    TCFLSH(0x540B);

    private final int value;

    IOCTL(final int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
