package org.cyanworks.tulip.impl.linux.foreign.arg;

import org.cyanworks.tulip.impl.linux.foreign.Struct;

/// `c_cc` characters required for `termios2` structure. The bitmasks defined here are defaults for
/// generic Linux implementation (`asm-generic/termbits.h` & `asm-generic/termbits-common.h`).
///
/// > For more information, use `man 3 termios` & review relevant headers.
///
/// @see Struct#TERMIOS2
/// @since 1.0
public final class C_CC {
    public static final int VINTR = 0;
    public static final int VQUIT = 1;
    public static final int VERASE = 2;
    public static final int VKILL = 3;
    public static final int VEOF = 4;
    public static final int VTIME = 5;
    public static final int VMIN = 6;
    public static final int VSWTC = 7;
    public static final int VSTART = 8;
    public static final int VSTOP = 9;
    public static final int VSUSP = 10;
    public static final int VEOL = 11;
    public static final int VREPRINT = 12;
    public static final int VDISCARD = 13;
    public static final int VWERASE = 14;
    public static final int VLNEXT = 15;
    public static final int VEOL2 = 16;
}
