package org.cyanworks.tulip.impl.linux.foreign;

import org.cyanworks.tulip.impl.linux.foreign.arg.C_CC;
import org.cyanworks.tulip.impl.linux.foreign.arg.C_CFLAG;
import org.cyanworks.tulip.impl.linux.foreign.arg.C_IFLAG;
import org.cyanworks.tulip.impl.linux.foreign.arg.C_OFLAG;

import java.lang.foreign.MemoryLayout;
import java.lang.foreign.StructLayout;
import java.lang.foreign.ValueLayout;

/// Implements C structures for Tulip Linux implementation. The code given here are only for
/// default generic Linux implementations that supports `termios2` structure. For more info, see
/// `asm-generic/termios.h` (for `winsize` struct) and `asm-generic/termbits.h` (for `termios2`
/// struct) (Linux UAPI).
///
/// @since 1.0
public final class Struct {
    private Struct() {
    }

    /// `winsize` structure (`asm-generic/termios.h`).
    ///
    /// @since 1.0
    public static final StructLayout WINSIZE = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withName("ws_row"),
            ValueLayout.JAVA_SHORT.withName("ws_col"),
            ValueLayout.JAVA_SHORT.withName("ws_xpixel"),
            ValueLayout.JAVA_SHORT.withName("ws_ypixel"));

    /// `termios2` structure (`asm-generic/termbits.h`). Arguments for the members can be found in
    /// `org.cyanworks.tulip.impl.linux.foreign.arg` package.
    ///
    /// |Member     |Description        |
    /// |---        |---                |
    /// |c_iflag    |input mode flags   |
    /// |c_oflag    |output mode flags  |
    /// |c_cflag    |control mode flags |
    /// |c_lflag    |local mode flags   |
    /// |c_line     |line discipline    |
    /// |c_cc       |control characters |
    /// |c_ispeed   |input speed        |
    /// |c_ospeed   |output speed       |
    ///
    /// @see C_IFLAG
    /// @see C_OFLAG
    /// @see C_CFLAG
    /// @see C_CC
    /// @since 1.0
    public static final StructLayout TERMIOS2 = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withName("c_iflag"),
            ValueLayout.JAVA_INT.withName("c_oflag"),
            ValueLayout.JAVA_INT.withName("c_cflag"),
            ValueLayout.JAVA_INT.withName("c_lflag"),
            ValueLayout.JAVA_BYTE.withName("c_line"),
            MemoryLayout.sequenceLayout(19,
                    ValueLayout.JAVA_BYTE).withName("c_cc"),
            ValueLayout.JAVA_INT.withName("c_ispeed"),
            ValueLayout.JAVA_INT.withName("c_ospeed"));
}
