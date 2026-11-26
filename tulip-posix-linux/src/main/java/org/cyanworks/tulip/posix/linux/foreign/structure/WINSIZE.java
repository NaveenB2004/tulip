package org.cyanworks.tulip.posix.linux.foreign.structure;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.posix.structure.POSIX_WINSIZE;

public final class WINSIZE extends POSIX_WINSIZE {
    public WINSIZE() {
    }

    @Override
    public void ws_row(short ws_row) throws TulipException {

    }

    @Override
    public short ws_row() throws TulipException {
        return 0;
    }

    @Override
    public void ws_col(short ws_col) throws TulipException {

    }

    @Override
    public short ws_col() throws TulipException {
        return 0;
    }
}
