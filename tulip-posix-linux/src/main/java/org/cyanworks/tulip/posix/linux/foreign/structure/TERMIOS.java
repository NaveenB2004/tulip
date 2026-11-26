package org.cyanworks.tulip.posix.linux.foreign.structure;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.posix.structure.POSIX_TERMIOS;

public final class TERMIOS extends POSIX_TERMIOS<Byte, Integer> {
    public TERMIOS() {
    }

    @Override
    public void c_iflag(Integer c_iflag) throws TulipException {

    }

    @Override
    public Integer c_iflag() throws TulipException {
        return 0;
    }

    @Override
    public void c_oflag(Integer c_oflag) throws TulipException {

    }

    @Override
    public Integer c_oflag() throws TulipException {
        return 0;
    }

    @Override
    public void c_cflag(Integer c_cflag) throws TulipException {

    }

    @Override
    public Integer c_cflag() throws TulipException {
        return 0;
    }

    @Override
    public void c_lflag(Integer c_lflag) throws TulipException {

    }

    @Override
    public Integer c_lflag() throws TulipException {
        return 0;
    }

    @Override
    public void c_cc(Byte[] c_cc) throws TulipException {

    }

    @Override
    public Byte[] c_cc() throws TulipException {
        return new Byte[0];
    }
}
