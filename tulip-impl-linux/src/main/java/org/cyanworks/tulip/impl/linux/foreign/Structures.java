package org.cyanworks.tulip.impl.linux.foreign;

import java.lang.foreign.MemoryLayout;
import java.lang.foreign.StructLayout;
import java.lang.foreign.ValueLayout;

public final class Structures {
    public static StructLayout WINSIZE() {
        return MemoryLayout.structLayout(
                ValueLayout.JAVA_SHORT.withName("ws_row"),
                ValueLayout.JAVA_SHORT.withName("ws_col"),
                ValueLayout.JAVA_SHORT.withName("ws_xpixel"),
                ValueLayout.JAVA_SHORT.withName("ws_ypixel"));
    }

    public static StructLayout TERMIOS2() {
        return MemoryLayout.structLayout(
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
}
