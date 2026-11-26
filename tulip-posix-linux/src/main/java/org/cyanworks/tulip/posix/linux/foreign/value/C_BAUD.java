package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_BAUD;

public final class C_BAUD extends POSIX_C_BAUD<Integer> {
    public C_BAUD(final Integer b0,
                  final Integer b50,
                  final Integer b75,
                  final Integer b110,
                  final Integer b134,
                  final Integer b150,
                  final Integer b200,
                  final Integer b300,
                  final Integer b600,
                  final Integer b1200,
                  final Integer b1800,
                  final Integer b2400,
                  final Integer b4800,
                  final Integer b9600,
                  final Integer b19200,
                  final Integer b38400) {
        super(b0, b50, b75, b110, b134, b150, b200, b300, b600, b1200, b1800, b2400, b4800, b9600,
                b19200, b38400);
    }
}
