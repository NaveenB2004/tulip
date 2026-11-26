package org.cyanworks.tulip.posix.linux.foreign.value;

import org.cyanworks.tulip.posix.value.POSIX_SIGMASK_HOW;

public final class SIGMASK_HOW extends POSIX_SIGMASK_HOW {
    public SIGMASK_HOW(final int SIG_BLOCK,
                       final int SIG_SETMASK,
                       final int SIG_UNBLOCK) {
        super(SIG_BLOCK, SIG_SETMASK, SIG_UNBLOCK);
    }
}
