package org.cyanworks.tulip.impl.linux.foreign.bitmask;

public final class C_IFLAG {
    // asm-generic/termbits-common.h
    public static final int IGNBRK = 0x001;            /* Ignore break condition */
    public static final int BRKINT = 0x002;            /* Signal interrupt on break */
    public static final int IGNPAR = 0x004;            /* Ignore characters with parity errors */
    public static final int PARMRK = 0x008;            /* Mark parity and framing errors */
    public static final int INPCK = 0x010;            /* Enable input parity check */
    public static final int ISTRIP = 0x020;            /* Strip 8th bit off characters */
    public static final int INLCR = 0x040;            /* Map NL to CR on input */
    public static final int IGNCR = 0x080;            /* Ignore CR */
    public static final int ICRNL = 0x100;            /* Map CR to NL on input */
    public static final int IXANY = 0x800;

    // asm-generic/termbits.h
    public static final int IUCLC = 0x0200;
    public static final int IXON = 0x0400;
    public static final int IXOFF = 0x1000;
    public static final int IMAXBEL = 0x2000;
    public static final int IUTF8 = 0x4000;
}
