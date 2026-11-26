package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_LFLAG;

public final class C_LFLAG extends POSIX_C_LFLAG<Integer> {
    public C_LFLAG(final Integer ECHO,
                   final Integer ECHOE,
                   final Integer ECHOK,
                   final Integer ECHONL,
                   final Integer ICANON,
                   final Integer IEXTEN,
                   final Integer ISIG,
                   final Integer NOFLSH,
                   final Integer TOSTOP) {
        super(ECHO, ECHOE, ECHOK, ECHONL, ICANON, IEXTEN, ISIG, NOFLSH, TOSTOP);
    }
}
