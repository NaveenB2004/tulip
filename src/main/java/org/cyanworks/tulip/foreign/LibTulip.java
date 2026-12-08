package org.cyanworks.tulip.foreign;

import org.cyanworks.tulip.exception.ExceptionCode;
import org.cyanworks.tulip.exception.TulipException;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.Locale;

public final class LibTulip {
    private final Arena arena;
    private final Linker linker;
    private final SymbolLookup libtulip;

    private LibTulip(final Arena arena,
                     final Linker linker,
                     final SymbolLookup libtulip) {
        this.arena = arena;
        this.linker = linker;
        this.libtulip = libtulip;
    }

    public String getVersion() throws TulipException {
        final MemorySegment ms = libtulip.find("tulip_get_ver")
                .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.ADDRESS);
        final MethodHandle mh = linker.downcallHandle(ms, fd);
        final MemorySegment ret;
        try {
            ret = (MemorySegment) mh.invokeExact();
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
        }
        if (ret.equals(MemorySegment.NULL))
            throw new TulipException(ExceptionCode.LIBTULIP_NULL_PTR);
        return ret.reinterpret(Long.MAX_VALUE).getString(0);
    }

    public void enterRawMode() throws TulipException {
        final MemorySegment ms = libtulip.find("tulip_enter_raw_mode")
                .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT);
        final MethodHandle mh = linker.downcallHandle(ms, fd);
        final int ret;
        try {
            ret = (int) mh.invokeExact();
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
        }
        final Error err = Error.valueOf(ret);
        if (err != Error.TULIP_ERR_OK)
            throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
    }

    public void exitRawMode() throws TulipException {
        final MemorySegment ms = libtulip.find("tulip_exit_raw_mode")
                .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT);
        final MethodHandle mh = linker.downcallHandle(ms, fd);
        final int ret;
        try {
            ret = (int) mh.invokeExact();
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
        }
        final Error err = Error.valueOf(ret);
        if (err != Error.TULIP_ERR_OK)
            throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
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
            case "aarch64" -> arch = "aarch64";
            default -> throw new TulipException(ExceptionCode.LIBTULIP_UNSUB_ARCH);
        }
        switch (System.getProperty("os.name").toLowerCase(Locale.ENGLISH)) {
            case "linux" -> {
                platform = "linux";
                extension = "so";
            }
            default -> throw new TulipException(ExceptionCode.LIBTULIP_UNSUP_PLATFORM);
        }

        final String libPath = "/org/cyanworks/tulip/libtulip/";
        final String libName = "libtulip-" + platform + "-" + arch + "." + extension;
        final URL libInJar = LibTulip.class.getResource(libPath + libName);
        if (libInJar == null) throw new TulipException(ExceptionCode.LIBTULIP_NO_LIB);
        final Path lib;
        try {
            lib = Path.of(libInJar.toURI());
        } catch (final URISyntaxException e) {
            throw new TulipException(ExceptionCode.LIBTULIP_NO_LIB, e);
        }

        final Arena arena = Arena.ofAuto();
        final Linker linker = Linker.nativeLinker();
        final SymbolLookup libtulip = SymbolLookup.libraryLookup(lib, arena);
        return new LibTulip(arena, linker, libtulip);
    }
}
