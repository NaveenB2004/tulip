package org.cyanworks.tulip.posix.foreign.value;

/// The c_oflag field specifies the system treatment of output.
public abstract class POSIX_C_OFLAG<tcflag_t> {
    /// Post-process output.
    public final tcflag_t OPOST;
    /// Map NL to CR-NL on output.
    public final tcflag_t ONLCR;
    /// Map CR to NL on output.
    public final tcflag_t OCRNL;
    /// No CR output at column 0.
    public final tcflag_t ONOCR;
    /// NL performs CR function.
    public final tcflag_t ONLRET;
    /// Fill is DEL.
    public final tcflag_t OFDEL;
    /// Use fill characters for delay.
    public final tcflag_t OFILL;
    /// Select newline delays:
    public final tcflag_t NLDLY;
    /// Newline type 0.
    public final tcflag_t NL0;
    /// Newline type 1.
    public final tcflag_t NL1;
    /// Select carriage-return delays:
    public final tcflag_t CRDLY;
    /// Carriage-return delay type 0.
    public final tcflag_t CR0;
    /// Carriage-return delay type 1.
    public final tcflag_t CR1;
    /// Carriage-return delay type 2.
    public final tcflag_t CR2;
    /// Carriage-return delay type 3.
    public final tcflag_t CR3;
    /// Select horizontal-tab delays:
    public final tcflag_t TABDLY;
    /// Horizontal-tab delay type 0.
    public final tcflag_t TAB0;
    /// Horizontal-tab delay type 1.
    public final tcflag_t TAB1;
    /// Horizontal-tab delay type 2.
    public final tcflag_t TAB2;
    /// Expand tabs to spaces.
    public final tcflag_t TAB3;
    /// Select backspace delays:
    public final tcflag_t BSDLY;
    /// Backspace-delay type 0.
    public final tcflag_t BS0;
    /// Backspace-delay type 1.
    public final tcflag_t BS1;
    /// Select vertical-tab delays:
    public final tcflag_t VTDLY;
    /// Vertical-tab delay type 0.
    public final tcflag_t VT0;
    /// Vertical-tab delay type 1.
    public final tcflag_t VT1;
    /// Select form-feed delays:
    public final tcflag_t FFDLY;
    /// Form-feed delay type 0.
    public final tcflag_t FF0;
    /// Form-feed delay type 1.
    public final tcflag_t FF1;

    protected POSIX_C_OFLAG(final tcflag_t OPOST,
                            final tcflag_t ONLCR,
                            final tcflag_t OCRNL,
                            final tcflag_t ONOCR,
                            final tcflag_t ONLRET,
                            final tcflag_t OFDEL,
                            final tcflag_t OFILL,
                            final tcflag_t NLDLY,
                            final tcflag_t NL0,
                            final tcflag_t NL1,
                            final tcflag_t CRDLY,
                            final tcflag_t CR0,
                            final tcflag_t CR1,
                            final tcflag_t CR2,
                            final tcflag_t CR3,
                            final tcflag_t TABDLY,
                            final tcflag_t TAB0,
                            final tcflag_t TAB1,
                            final tcflag_t TAB2,
                            final tcflag_t TAB3,
                            final tcflag_t BSDLY,
                            final tcflag_t BS0,
                            final tcflag_t BS1,
                            final tcflag_t VTDLY,
                            final tcflag_t VT0,
                            final tcflag_t VT1,
                            final tcflag_t FFDLY,
                            final tcflag_t FF0,
                            final tcflag_t FF1) {
        this.OPOST = OPOST;
        this.ONLCR = ONLCR;
        this.OCRNL = OCRNL;
        this.ONOCR = ONOCR;
        this.ONLRET = ONLRET;
        this.OFDEL = OFDEL;
        this.OFILL = OFILL;
        this.NLDLY = NLDLY;
        this.NL0 = NL0;
        this.NL1 = NL1;
        this.CRDLY = CRDLY;
        this.CR0 = CR0;
        this.CR1 = CR1;
        this.CR2 = CR2;
        this.CR3 = CR3;
        this.TABDLY = TABDLY;
        this.TAB0 = TAB0;
        this.TAB1 = TAB1;
        this.TAB2 = TAB2;
        this.TAB3 = TAB3;
        this.BSDLY = BSDLY;
        this.BS0 = BS0;
        this.BS1 = BS1;
        this.VTDLY = VTDLY;
        this.VT0 = VT0;
        this.VT1 = VT1;
        this.FFDLY = FFDLY;
        this.FF0 = FF0;
        this.FF1 = FF1;
    }
}
