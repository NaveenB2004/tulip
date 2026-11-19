package org.cyanworks.tulip.impl.linux.foreign.bitmask;

public final class C_CFLAG {
    // asm-generic/termbits-common.h
    public static final int B0 = 0x00000000;    /* hang up */
    public static final int B50 = 0x00000001;
    public static final int B75 = 0x00000002;
    public static final int B110 = 0x00000003;
    public static final int B134 = 0x00000004;
    public static final int B150 = 0x00000005;
    public static final int B200 = 0x00000006;
    public static final int B300 = 0x00000007;
    public static final int B600 = 0x00000008;
    public static final int B1200 = 0x00000009;
    public static final int B1800 = 0x0000000a;
    public static final int B2400 = 0x0000000b;
    public static final int B4800 = 0x0000000c;
    public static final int B9600 = 0x0000000d;
    public static final int B19200 = 0x0000000e;
    public static final int B38400 = 0x0000000f;
    public static final int EXTA = B19200;
    public static final int EXTB = B38400;

    public static final int ADDRB = 0x20000000;    /* address bit */
    public static final int CMSPAR = 0x40000000;    /* mark or space (stick) parity */
    public static final int CRTSCTS = 0x80000000;    /* flow control */

    public static final int IBSHIFT = 16;        /* Shift from CBAUD to CIBAUD */

    // asm-generic/termbits.h
    public static final int CBAUD = 0x0000100f;
    public static final int CSIZE = 0x00000030;
    public static final int CS5 = 0x00000000;
    public static final int CS6 = 0x00000010;
    public static final int CS7 = 0x00000020;
    public static final int CS8 = 0x00000030;
    public static final int CSTOPB = 0x00000040;
    public static final int CREAD = 0x00000080;
    public static final int PARENB = 0x00000100;
    public static final int PARODD = 0x00000200;
    public static final int HUPCL = 0x00000400;
    public static final int CLOCAL = 0x00000800;
    public static final int CBAUDEX = 0x00001000;
    public static final int BOTHER = 0x00001000;
    public static final int B57600 = 0x00001001;
    public static final int B115200 = 0x00001002;
    public static final int B230400 = 0x00001003;
    public static final int B460800 = 0x00001004;
    public static final int B500000 = 0x00001005;
    public static final int B576000 = 0x00001006;
    public static final int B921600 = 0x00001007;
    public static final int B1000000 = 0x00001008;
    public static final int B1152000 = 0x00001009;
    public static final int B1500000 = 0x0000100a;
    public static final int B2000000 = 0x0000100b;
    public static final int B2500000 = 0x0000100c;
    public static final int B3000000 = 0x0000100d;
    public static final int B3500000 = 0x0000100e;
    public static final int B4000000 = 0x0000100f;
    public static final int CIBAUD = 0x100f0000;    /* input baud rate */
}
