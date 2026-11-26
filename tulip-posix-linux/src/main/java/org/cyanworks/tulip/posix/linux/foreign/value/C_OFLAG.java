package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_OFLAG;

public final class C_OFLAG extends POSIX_C_OFLAG<Integer> {
    public C_OFLAG(final Integer OPOST,
                   final Integer ONLCR,
                   final Integer OCRNL,
                   final Integer ONOCR,
                   final Integer ONLRET,
                   final Integer OFDEL,
                   final Integer OFILL,
                   final Integer NLDLY,
                   final Integer NL0,
                   final Integer NL1,
                   final Integer CRDLY,
                   final Integer CR0,
                   final Integer CR1,
                   final Integer CR2,
                   final Integer CR3,
                   final Integer TABDLY,
                   final Integer TAB0,
                   final Integer TAB1,
                   final Integer TAB2,
                   final Integer TAB3,
                   final Integer BSDLY,
                   final Integer BS0,
                   final Integer BS1,
                   final Integer VTDLY,
                   final Integer VT0,
                   final Integer VT1,
                   final Integer FFDLY,
                   final Integer FF0,
                   final Integer FF1) {
        super(OPOST, ONLCR, OCRNL, ONOCR, ONLRET, OFDEL, OFILL, NLDLY, NL0, NL1, CRDLY, CR0, CR1,
                CR2, CR3, TABDLY, TAB0, TAB1, TAB2, TAB3, BSDLY, BS0, BS1, VTDLY, VT0, VT1, FFDLY,
                FF0, FF1);
    }
}
