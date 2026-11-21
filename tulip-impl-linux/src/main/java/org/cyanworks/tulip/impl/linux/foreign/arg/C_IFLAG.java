package org.cyanworks.tulip.impl.linux.foreign.arg;

import org.cyanworks.tulip.impl.linux.foreign.Struct;

/// `c_iflag` bitmasks required for `termios2` structure. The bitmasks defined here are defaults for
/// generic Linux implementation (`asm-generic/termbits.h` & `asm-generic/termbits-common.h`).
///
/// > For more information, use `man 3 termios` & review relevant headers.
///
/// @see Struct#TERMIOS2
/// @since 1.0
public final class C_IFLAG {
    // asm-generic/termbits-common.h
    public static final int IGNBRK = 0x001;
    public static final int BRKINT = 0x002;
    public static final int IGNPAR = 0x004;
    public static final int PARMRK = 0x008;
    public static final int INPCK = 0x010;
    public static final int ISTRIP = 0x020;
    public static final int INLCR = 0x040;
    public static final int IGNCR = 0x080;
    public static final int ICRNL = 0x100;
    public static final int IXANY = 0x800;

    // asm-generic/termbits.h
    public static final int IUCLC = 0x0200;
    public static final int IXON = 0x0400;
    public static final int IXOFF = 0x1000;
    public static final int IMAXBEL = 0x2000;
    public static final int IUTF8 = 0x4000;
}
