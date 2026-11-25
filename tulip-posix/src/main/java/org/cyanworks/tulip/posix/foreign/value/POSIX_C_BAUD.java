package org.cyanworks.tulip.posix.foreign.value;

public abstract class POSIX_C_BAUD<speed_t> {
    /// Hang up
    public final speed_t B0;
    /// 50 baud
    public final speed_t B50;
    /// 75 baud
    public final speed_t B75;
    /// 110 baud
    public final speed_t B110;
    /// 134.5 baud
    public final speed_t B134;
    /// 150 baud
    public final speed_t B150;
    /// 200 baud
    public final speed_t B200;
    /// 300 baud
    public final speed_t B300;
    /// 600 baud
    public final speed_t B600;
    /// 1200 baud
    public final speed_t B1200;
    /// 1800 baud
    public final speed_t B1800;
    /// 2400 baud
    public final speed_t B2400;
    /// 4800 baud
    public final speed_t B4800;
    /// 9600 baud
    public final speed_t B9600;
    /// 19200 baud
    public final speed_t B19200;
    /// 38400 baud
    public final speed_t B38400;

    protected POSIX_C_BAUD(final speed_t b0,
                           final speed_t b50,
                           final speed_t b75,
                           final speed_t b110,
                           final speed_t b134,
                           final speed_t b150,
                           final speed_t b200,
                           final speed_t b300,
                           final speed_t b600,
                           final speed_t b1200,
                           final speed_t b1800,
                           final speed_t b2400,
                           final speed_t b4800,
                           final speed_t b9600,
                           final speed_t b19200,
                           final speed_t b38400) {
        B0 = b0;
        B50 = b50;
        B75 = b75;
        B110 = b110;
        B134 = b134;
        B150 = b150;
        B200 = b200;
        B300 = b300;
        B600 = b600;
        B1200 = b1200;
        B1800 = b1800;
        B2400 = b2400;
        B4800 = b4800;
        B9600 = b9600;
        B19200 = b19200;
        B38400 = b38400;
    }
}