package org.cyanworks.tulip.posix.linux;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.spi.Terminal;
import org.cyanworks.tulip.spi.signal.SignalHandler;

import java.io.InputStream;
import java.io.OutputStream;

public final class LinuxTerminal implements Terminal {
    public LinuxTerminal() {
    }

    @Override
    public boolean enterCanonicalMode() throws TulipException {
        return false;
    }

    @Override
    public boolean enterNonCanonicalMode() throws TulipException {
        return false;
    }

    @Override
    public int getHeight() throws TulipException {
        return 0;
    }

    @Override
    public int getWidth() throws TulipException {
        return 0;
    }

    @Override
    public InputStream getInputStream() throws TulipException {
        return null;
    }

    @Override
    public OutputStream getOutputStream() throws TulipException {
        return null;
    }

    @Override
    public void regSignalHandler(SignalHandler signalHandler) throws TulipException {

    }
}
