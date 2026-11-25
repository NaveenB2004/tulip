package org.cyanworks.tulip.posix.foreign.value;

public abstract class POSIX_C_LFLAG<tcflag_t> {
    /// Enable echo.
    public final tcflag_t ECHO;
    /// Echo erase character as error-correcting backspace.
    public final tcflag_t ECHOE;
    /// Echo KILL.
    public final tcflag_t ECHOK;
    /// Echo NL.
    public final tcflag_t ECHONL;
    /// Canonical input (erase and kill processing).
    public final tcflag_t ICANON;
    /// Enable extended input character processing.
    public final tcflag_t IEXTEN;
    /// Enable signals.
    public final tcflag_t ISIG;
    /// Disable flush after interrupt or quit.
    public final tcflag_t NOFLSH;
    /// Send SIGTTOU for background output.
    public final tcflag_t TOSTOP;

    protected POSIX_C_LFLAG(final tcflag_t ECHO,
                            final tcflag_t ECHOE,
                            final tcflag_t ECHOK,
                            final tcflag_t ECHONL,
                            final tcflag_t ICANON,
                            final tcflag_t IEXTEN,
                            final tcflag_t ISIG,
                            final tcflag_t NOFLSH,
                            final tcflag_t TOSTOP) {
        this.ECHO = ECHO;
        this.ECHOE = ECHOE;
        this.ECHOK = ECHOK;
        this.ECHONL = ECHONL;
        this.ICANON = ICANON;
        this.IEXTEN = IEXTEN;
        this.ISIG = ISIG;
        this.NOFLSH = NOFLSH;
        this.TOSTOP = TOSTOP;
    }
}
