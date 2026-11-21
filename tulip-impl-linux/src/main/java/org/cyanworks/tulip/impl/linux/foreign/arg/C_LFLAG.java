package org.cyanworks.tulip.impl.linux.foreign.arg;

import org.cyanworks.tulip.impl.linux.foreign.Struct;

/// `c_lflag` bitmasks required for `termios2` structure. The bitmasks defined here are defaults for
/// generic Linux implementation (`asm-generic/termbits.h` & `asm-generic/termbits-common.h`).
///
/// > For more information, use `man 3 termios` & review relevant headers.
///
/// @see Struct#TERMIOS2
/// @since 1.0
public final class C_LFLAG {
    public static final int ISIG = 0x00001;
    public static final int ICANON = 0x00002;
    public static final int XCASE = 0x00004;
    public static final int ECHO = 0x00008;
    public static final int ECHOE = 0x00010;
    public static final int ECHOK = 0x00020;
    public static final int ECHONL = 0x00040;
    public static final int NOFLSH = 0x00080;
    public static final int TOSTOP = 0x00100;
    public static final int ECHOCTL = 0x00200;
    public static final int ECHOPRT = 0x00400;
    public static final int ECHOKE = 0x00800;
    public static final int FLUSHO = 0x01000;
    public static final int PENDIN = 0x04000;
    public static final int IEXTEN = 0x08000;
    public static final int EXTPROC = 0x10000;
}
