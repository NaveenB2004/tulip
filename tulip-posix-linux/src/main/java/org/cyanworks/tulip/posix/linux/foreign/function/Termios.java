package org.cyanworks.tulip.posix.linux.foreign.function;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.posix.function.POSIX_Termios;
import org.cyanworks.tulip.posix.structure.POSIX_TERMIOS;
import org.cyanworks.tulip.posix.structure.POSIX_WINSIZE;

public final class Termios implements POSIX_Termios<Byte, Integer, Integer, Integer> {
    public Termios() {
    }

    @Override
    public Integer cfgetispeed(final POSIX_TERMIOS<Byte, Integer> termios_p) throws TulipException {
        return 0;
    }

    @Override
    public Integer cfgetospeed(final POSIX_TERMIOS<Byte, Integer> termios_p) throws TulipException {
        return 0;
    }

    @Override
    public int cfsetispeed(final POSIX_TERMIOS<Byte, Integer> termios_p,
                           final Integer speed) throws TulipException {
        return 0;
    }

    @Override
    public int cfsetospeed(final POSIX_TERMIOS<Byte, Integer> termios_p,
                           final Integer speed) throws TulipException {
        return 0;
    }

    @Override
    public int tcdrain(final int fildes) throws TulipException {
        return 0;
    }

    @Override
    public int tcflow(final int fildes,
                      final int action) throws TulipException {
        return 0;
    }

    @Override
    public int tcflush(final int fildes,
                       final int queue_selector) throws TulipException {
        return 0;
    }

    @Override
    public int tcgetattr(final int fildes,
                         final POSIX_TERMIOS<Byte, Integer> termios_p) throws TulipException {
        return 0;
    }

    @Override
    public Integer tcgetsid(final int fildes) throws TulipException {
        return 0;
    }

    @Override
    public int tcgetwinsize(final int fildes,
                            final POSIX_WINSIZE winsize_p) throws TulipException {
        return 0;
    }

    @Override
    public int tcsendbreak(final int fildes,
                           final int duration) throws TulipException {
        return 0;
    }

    @Override
    public int tcsetattr(final int fildes,
                         final int optional_actions,
                         final POSIX_TERMIOS<Byte, Integer> termios_p) throws TulipException {
        return 0;
    }

    @Override
    public int tcsetwinsize(final int fildes,
                            final POSIX_WINSIZE winsize_p) throws TulipException {
        return 0;
    }
}
