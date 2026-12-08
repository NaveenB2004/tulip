package org.cyanworks.tulip.foreign;

import org.cyanworks.tulip.exception.ExceptionCode;
import org.cyanworks.tulip.exception.TulipException;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.VarHandle;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class Libtulip {
    private static final Lock lock;
    private static final Arena arena;
    private static final Linker linker;
    private static SymbolLookup libtulip;

    private static final MemorySegment winSize;
    private static final VarHandle winSizeCols;
    private static final VarHandle winSizeRows;
    private static final MemorySegment signal;

    private Libtulip() {
    }

    static {
        lock = new ReentrantLock();
        arena = Arena.ofAuto();
        linker = Linker.nativeLinker();

        final StructLayout winSizeStruct = MemoryLayout.structLayout(
                ValueLayout.JAVA_INT.withName("cols"),
                ValueLayout.JAVA_INT.withName("rows"));
        winSize = arena.allocate(winSizeStruct);
        winSizeCols = winSizeStruct.varHandle(MemoryLayout.PathElement.groupElement("cols"));
        winSizeRows = winSizeStruct.varHandle(MemoryLayout.PathElement.groupElement("rows"));
        signal = arena.allocate(ValueLayout.JAVA_INT);
    }

    public static void initialize() throws TulipException {
        if (libtulip != null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "already initialized");
        lock.lock();
        try {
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
            final URL libInJar = Libtulip.class.getResource(libPath + libName);
            if (libInJar == null) throw new TulipException(ExceptionCode.LIBTULIP_NO_LIB);
            final Path lib;
            try {
                lib = Path.of(libInJar.toURI());
            } catch (final URISyntaxException e) {
                throw new TulipException(ExceptionCode.LIBTULIP_NO_LIB, e);
            }

            libtulip = SymbolLookup.libraryLookup(lib, arena);
        } finally {
            lock.unlock();
        }
    }

    public static String getVersion() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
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
        } finally {
            lock.unlock();
        }
    }

    public static void enterRawMode() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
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
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
        } finally {
            lock.unlock();
        }
    }

    public static void exitRawMode() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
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
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
        } finally {
            lock.unlock();
        }
    }

    public static WinSize getWindowSize() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
            final MemorySegment ms = libtulip.find("tulip_get_win_size")
                    .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
            final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS);
            final MethodHandle mh = linker.downcallHandle(ms, fd);
            final int ret;
            try {
                ret = (int) mh.invokeExact(winSize);
            } catch (final Throwable e) {
                throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
            }
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
            return new WinSize((int) winSizeCols.get(winSize, 0L), (int) winSizeRows.get(winSize, 0L));
        } finally {
            lock.unlock();
        }
    }

    public static void setWindowSize(final WinSize winSize) throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        if (winSize == null)
            throw new TulipException(ExceptionCode.INVALID_ARG, "winSize cannot be null");
        lock.lock();
        try {
            final MemorySegment ms = libtulip.find("tulip_set_win_size")
                    .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
            final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS);
            final MethodHandle mh = linker.downcallHandle(ms, fd);
            winSizeCols.set(Libtulip.winSize, 0L, winSize.cols());
            winSizeRows.set(Libtulip.winSize, 0L, winSize.rows());
            final int ret;
            try {
                ret = (int) mh.invokeExact(Libtulip.winSize);
            } catch (final Throwable e) {
                throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
            }
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
        } finally {
            lock.unlock();
        }
    }

    public static void regSignalHandler(final LibtulipSignal[] signals) throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        if (signals == null)
            throw new TulipException(ExceptionCode.INVALID_ARG, "signals cannot be null");
        lock.lock();
        try {
            final MemorySegment ms = libtulip.find("tulip_reg_sig_handler")
                    .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
            final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                    ValueLayout.ADDRESS, ValueLayout.JAVA_INT);
            final MethodHandle mh = linker.downcallHandle(ms, fd);
            final SequenceLayout arrLayout = MemoryLayout.sequenceLayout(signals.length,
                    ValueLayout.JAVA_INT);
            final int ret;
            try (final Arena tempArena = Arena.ofConfined()) {
                final MemorySegment arr = tempArena.allocate(arrLayout);
                for (int i = 0; i < signals.length; i++) {
                    arr.setAtIndex(ValueLayout.JAVA_INT, i, signals[i].getValue());
                }
                ret = (int) mh.invokeExact(arr, signals.length);
            } catch (final Throwable e) {
                throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
            }
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
        } finally {
            lock.unlock();
        }
    }

    public static void unregSignalHandler() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
            final MemorySegment ms = libtulip.find("tulip_unreg_sig_handler")
                    .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
            final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT);
            final MethodHandle mh = linker.downcallHandle(ms, fd);
            final int ret;
            try {
                ret = (int) mh.invokeExact();
            } catch (final Throwable e) {
                throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
            }
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
        } finally {
            lock.unlock();
        }
    }

    public static LibtulipSignal listenSignal() throws TulipException {
        if (libtulip == null)
            throw new TulipException(ExceptionCode.LIBTULIP_INIT, "not initialized");
        lock.lock();
        try {
            final MemorySegment ms = libtulip.find("tulip_listen_sig")
                    .orElseThrow(() -> new TulipException(ExceptionCode.LIBTULIP_NO_SYMBOL));
            final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS);
            final MethodHandle mh = linker.downcallHandle(ms, fd);
            final int ret;
            try {
                ret = (int) mh.invokeExact(signal);
            } catch (final Throwable e) {
                throw new TulipException(ExceptionCode.NATIVE_CALL_ERR, e);
            }
            final LibtulipError err = LibtulipError.valueOf(ret);
            if (err != LibtulipError.TULIP_ERR_OK)
                throw new TulipException(ExceptionCode.LIBTULIP_RET_ERR, err.name());
            return LibtulipSignal.valueOf(signal.get(ValueLayout.JAVA_INT, 0L));
        } finally {
            lock.unlock();
        }
    }
}
