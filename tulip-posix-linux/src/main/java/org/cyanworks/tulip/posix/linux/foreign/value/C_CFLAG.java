package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_CFLAG;

public final class C_CFLAG extends POSIX_C_CFLAG<Integer> {
    public C_CFLAG(final Integer CSIZE,
                   final Integer CS5,
                   final Integer CS6,
                   final Integer CS7,
                   final Integer CS8,
                   final Integer CSTOPB,
                   final Integer CREAD,
                   final Integer PARENB,
                   final Integer PARODD,
                   final Integer HUPCL,
                   final Integer CLOCAL) {
        super(CSIZE, CS5, CS6, CS7, CS8, CSTOPB, CREAD, PARENB, PARODD, HUPCL, CLOCAL);
    }
}
