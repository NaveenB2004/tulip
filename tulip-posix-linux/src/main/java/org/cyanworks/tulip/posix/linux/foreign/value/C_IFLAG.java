package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_IFLAG;

public final class C_IFLAG extends POSIX_C_IFLAG<Integer> {
    public C_IFLAG(final Integer BRKINT,
                   final Integer ICRNL,
                   final Integer IGNBRK,
                   final Integer IGNCR,
                   final Integer IGNPAR,
                   final Integer INLCR,
                   final Integer INPCK,
                   final Integer ISTRIP,
                   final Integer IXANY,
                   final Integer IXOFF,
                   final Integer IXON,
                   final Integer PARMRK) {
        super(BRKINT, ICRNL, IGNBRK, IGNCR, IGNPAR, INLCR, INPCK, ISTRIP, IXANY, IXOFF, IXON,
                PARMRK);
    }
}
