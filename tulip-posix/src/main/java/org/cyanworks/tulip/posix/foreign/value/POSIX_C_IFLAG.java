package org.cyanworks.tulip.posix.foreign.value;

/// The c_iflag field describes the basic terminal input control.
public abstract class POSIX_C_IFLAG<tcflag_t> {
    /// Signal interrupt on break.
    public final tcflag_t BRKINT;
    /// Map CR to NL on input.
    public final tcflag_t ICRNL;
    /// Ignore break condition.
    public final tcflag_t IGNBRK;
    /// Ignore CR.
    public final tcflag_t IGNCR;
    /// Ignore characters with parity errors.
    public final tcflag_t IGNPAR;
    /// Map NL to CR on input.
    public final tcflag_t INLCR;
    /// Enable input parity check.
    public final tcflag_t INPCK;
    /// Strip character.
    public final tcflag_t ISTRIP;
    /// Enable any character to restart output.
    public final tcflag_t IXANY;
    /// Enable start/stop input control.
    public final tcflag_t IXOFF;
    /// Enable start/stop output control.
    public final tcflag_t IXON;
    /// Mark parity errors.
    public final tcflag_t PARMRK;

    protected POSIX_C_IFLAG(final tcflag_t BRKINT,
                            final tcflag_t ICRNL,
                            final tcflag_t IGNBRK,
                            final tcflag_t IGNCR,
                            final tcflag_t IGNPAR,
                            final tcflag_t INLCR,
                            final tcflag_t INPCK,
                            final tcflag_t ISTRIP,
                            final tcflag_t IXANY,
                            final tcflag_t IXOFF,
                            final tcflag_t IXON,
                            final tcflag_t PARMRK) {
        this.BRKINT = BRKINT;
        this.ICRNL = ICRNL;
        this.IGNBRK = IGNBRK;
        this.IGNCR = IGNCR;
        this.IGNPAR = IGNPAR;
        this.INLCR = INLCR;
        this.INPCK = INPCK;
        this.ISTRIP = ISTRIP;
        this.IXANY = IXANY;
        this.IXOFF = IXOFF;
        this.IXON = IXON;
        this.PARMRK = PARMRK;
    }
}
