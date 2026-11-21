package org.cyanworks.tulip.impl.linux.foreign.arg;

import org.cyanworks.tulip.impl.linux.foreign.Func;

import java.lang.foreign.Arena;

/// Calculation arguments for `TCFLUSH` function.
///
/// @see Func#TCFLSH(Arena, int)
/// @since 1.0
public final class TCFLSHARG {
    /// Discard data received but not yet read.
    ///
    /// @since 1.0
    public static final int TCIFLUSH = 0;

    /// Discard data written but not yet sent.
    ///
    /// @since 1.0
    public static final int TCOFLUSH = 1;

    /// Discard all pending data.
    ///
    /// @since 1.0
    public static final int TCIOFLUSH = 2;
}
