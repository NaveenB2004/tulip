package org.cyanworks.tulip.posix.foreign.value;

public abstract class POSIX_C_CC<cc_t> {
    /// EOF character.
    public final cc_t VEOF;
    /// EOL character.
    public final cc_t VEOL;
    /// ERASE character.
    public final cc_t VERASE;
    /// INTR character.
    public final cc_t VINTR;
    /// KILL character.
    public final cc_t VKILL;
    /// MIN value.
    public final cc_t VMIN;
    /// QUIT character.
    public final cc_t VQUIT;
    /// START character.
    public final cc_t VSTART;
    /// STOP character.
    public final cc_t VSTOP;
    /// SUSP character.
    public final cc_t VSUSP;
    /// TIME value.
    public final cc_t VTIME;

    protected POSIX_C_CC(final cc_t VEOF,
                         final cc_t VEOL,
                         final cc_t VERASE,
                         final cc_t VINTR,
                         final cc_t VKILL,
                         final cc_t VMIN,
                         final cc_t VQUIT,
                         final cc_t VSTART,
                         final cc_t VSTOP,
                         final cc_t VSUSP,
                         final cc_t VTIME) {
        this.VEOF = VEOF;
        this.VEOL = VEOL;
        this.VERASE = VERASE;
        this.VINTR = VINTR;
        this.VKILL = VKILL;
        this.VMIN = VMIN;
        this.VQUIT = VQUIT;
        this.VSTART = VSTART;
        this.VSTOP = VSTOP;
        this.VSUSP = VSUSP;
        this.VTIME = VTIME;
    }
}
