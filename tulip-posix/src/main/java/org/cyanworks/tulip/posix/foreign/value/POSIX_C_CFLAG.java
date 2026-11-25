package org.cyanworks.tulip.posix.foreign.value;

/// The c_cflag field describes the hardware control of the terminal; not all values specified are
/// required to be supported by the underlying hardware.
public abstract class POSIX_C_CFLAG<tcflag_t> {
    /// Character size:
    public final tcflag_t CSIZE;
    /// 5 bits
    public final tcflag_t CS5;
    /// 6 bits
    public final tcflag_t CS6;
    /// 7 bits
    public final tcflag_t CS7;
    /// 8 bits
    public final tcflag_t CS8;
    /// Send two stop bits, else one.
    public final tcflag_t CSTOPB;
    /// Enable receiver.
    public final tcflag_t CREAD;
    /// Parity enable.
    public final tcflag_t PARENB;
    /// Odd parity, else even.
    public final tcflag_t PARODD;
    /// Hang up on last close.
    public final tcflag_t HUPCL;
    /// Ignore modem status lines.
    public final tcflag_t CLOCAL;

    protected POSIX_C_CFLAG(final tcflag_t CSIZE,
                            final tcflag_t CS5,
                            final tcflag_t CS6,
                            final tcflag_t CS7,
                            final tcflag_t CS8,
                            final tcflag_t CSTOPB,
                            final tcflag_t CREAD,
                            final tcflag_t PARENB,
                            final tcflag_t PARODD,
                            final tcflag_t HUPCL,
                            final tcflag_t CLOCAL) {
        this.CSIZE = CSIZE;
        this.CS5 = CS5;
        this.CS6 = CS6;
        this.CS7 = CS7;
        this.CS8 = CS8;
        this.CSTOPB = CSTOPB;
        this.CREAD = CREAD;
        this.PARENB = PARENB;
        this.PARODD = PARODD;
        this.HUPCL = HUPCL;
        this.CLOCAL = CLOCAL;
    }
}
