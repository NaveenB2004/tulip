package org.cyanworks.tulip.posix.value;

public abstract class POSIX_SIGMASK_HOW {
    /// The resulting set shall be the union of the current set and the signal set pointed to by
    /// set.
    public final int SIG_BLOCK;
    /// The resulting set shall be the signal set pointed to by set.
    public final int SIG_SETMASK;
    /// The resulting set shall be the intersection of the current set and the complement of the
    /// signal set pointed to by set.
    public final int SIG_UNBLOCK;

    protected POSIX_SIGMASK_HOW(final int SIG_BLOCK,
                                final int SIG_SETMASK,
                                final int SIG_UNBLOCK) {
        this.SIG_BLOCK = SIG_BLOCK;
        this.SIG_SETMASK = SIG_SETMASK;
        this.SIG_UNBLOCK = SIG_UNBLOCK;
    }
}
