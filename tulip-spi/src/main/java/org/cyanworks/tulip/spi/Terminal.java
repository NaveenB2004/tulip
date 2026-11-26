package org.cyanworks.tulip.spi;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.spi.signal.SignalHandler;

import java.io.InputStream;
import java.io.OutputStream;

public interface Terminal {
    boolean enterCanonicalMode() throws TulipException;

    boolean enterNonCanonicalMode() throws TulipException;

    int getHeight() throws TulipException;

    int getWidth() throws TulipException;

    InputStream getInputStream() throws TulipException;

    OutputStream getOutputStream() throws TulipException;

    void regSignalHandler(SignalHandler signalHandler) throws TulipException;
}
