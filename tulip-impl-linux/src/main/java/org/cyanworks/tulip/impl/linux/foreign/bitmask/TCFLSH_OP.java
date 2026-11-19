package org.cyanworks.tulip.impl.linux.foreign.bitmask;

public final class TCFLSH_OP {
    public static final int TCIFLUSH = 0;        /* Discard data received but not yet read */
    public static final int TCOFLUSH = 1;        /* Discard data written but not yet sent */
    public static final int TCIOFLUSH = 2;        /* Discard all pending data */
}
