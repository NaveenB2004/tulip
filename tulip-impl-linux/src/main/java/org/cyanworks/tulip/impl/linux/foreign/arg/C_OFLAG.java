package org.cyanworks.tulip.impl.linux.foreign.arg;

import org.cyanworks.tulip.impl.linux.foreign.Struct;

/// `c_oflag` bitmasks required for `termios2` structure. The bitmasks defined here are defaults for
/// generic Linux implementation (`asm-generic/termbits.h` & `asm-generic/termbits-common.h`).
///
/// > For more information, use `man 3 termios` & review relevant headers.
///
/// @see Struct#TERMIOS2
/// @since 1.0
public final class C_OFLAG {
    // asm-generic/termbits-common.h
    public static final int OPOST = 0x01;
    public static final int OCRNL = 0x08;
    public static final int ONOCR = 0x10;
    public static final int ONLRET = 0x20;
    public static final int OFILL = 0x40;
    public static final int OFDEL = 0x80;

    // asm-generic/termbits.h
    public static final int OLCUC = 0x00002;
    public static final int ONLCR = 0x00004;
    public static final int NLDLY = 0x00100;
    public static final int NL0 = 0x00000;
    public static final int NL1 = 0x00100;
    public static final int CRDLY = 0x00600;
    public static final int CR0 = 0x00000;
    public static final int CR1 = 0x00200;
    public static final int CR2 = 0x00400;
    public static final int CR3 = 0x00600;
    public static final int TABDLY = 0x01800;
    public static final int TAB0 = 0x00000;
    public static final int TAB1 = 0x00800;
    public static final int TAB2 = 0x01000;
    public static final int TAB3 = 0x01800;
    public static final int XTABS = 0x01800;
    public static final int BSDLY = 0x02000;
    public static final int BS0 = 0x00000;
    public static final int BS1 = 0x02000;
    public static final int VTDLY = 0x04000;
    public static final int VT0 = 0x00000;
    public static final int VT1 = 0x04000;
    public static final int FFDLY = 0x08000;
    public static final int FF0 = 0x00000;
    public static final int FF1 = 0x08000;
}
