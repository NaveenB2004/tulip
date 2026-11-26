package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_C_CC;

public final class C_CC extends POSIX_C_CC<Byte> {
    public C_CC(final Byte VEOF,
                final Byte VEOL,
                final Byte VERASE,
                final Byte VINTR,
                final Byte VKILL,
                final Byte VMIN,
                final Byte VQUIT,
                final Byte VSTART,
                final Byte VSTOP,
                final Byte VSUSP,
                final Byte VTIME) {
        super(VEOF, VEOL, VERASE, VINTR, VKILL, VMIN, VQUIT, VSTART, VSTOP, VSUSP, VTIME);
    }
}
