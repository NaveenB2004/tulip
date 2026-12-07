package org.cyanworks.tulip.foreign;

import org.cyanworks.tulip.exception.ExceptionCode;
import org.cyanworks.tulip.exception.TulipException;

import java.lang.foreign.Arena;
import java.lang.foreign.SymbolLookup;
import java.util.Locale;

public final class LibTulip {
    private final Arena arena;
    private final SymbolLookup libtulip;

    private LibTulip(final Arena arena,
                     final SymbolLookup libtulip) {
        this.arena = arena;
        this.libtulip = libtulip;
    }

    public String getVersion() {
        return null;
    }

    public void enterRawMode() throws TulipException {

    }

    public void exitRawMode() throws TulipException {

    }

    public WinSize getWindowSize() throws TulipException {
        return null;
    }

    public void setWindowSize(final WinSize winSize) throws TulipException {

    }

    public void regSignalHandler(final Signal[] signals) throws TulipException {

    }

    public void unregSignalHandler() throws TulipException {

    }

    public void listenSignal() throws TulipException {

    }

    public static LibTulip initialize() throws TulipException {
        final String arch;
        final String platform;
        final String extension;

        switch (System.getProperty("os.arch").toLowerCase(Locale.ENGLISH)) {
            case "x86_64", "amd64" -> arch = "x86_64";
            default -> throw new TulipException(ExceptionCode.LIBTULIP_UNSUB_ARCH);
        }
        switch (System.getProperty("os.name").toLowerCase(Locale.ENGLISH)) {
            case "linux" -> {
                platform = "linux";
                extension = "so";
            }
            default -> throw new TulipException(ExceptionCode.LIBTULIP_UNSUP_PLATFORM);
        }

        final String libPath = "/org/cyanworks/tulip/libtulip";
        final String libName = "libtulip-" + platform + "-" + arch + "." + extension;
        final String lib = LibTulip.class.getResource(libPath + libName).toString();
        if (lib == null) throw new TulipException(ExceptionCode.LIBTULIP_NO_LIB);

        final var arena = Arena.ofAuto();
        final var libtulip = SymbolLookup.libraryLookup(lib, arena);
        return new LibTulip(arena, libtulip);
    }
}
