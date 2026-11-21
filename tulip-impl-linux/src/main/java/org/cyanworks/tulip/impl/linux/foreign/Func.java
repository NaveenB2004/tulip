package org.cyanworks.tulip.impl.linux.foreign;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.impl.linux.exception.ExceptionCode;
import org.cyanworks.tulip.impl.linux.foreign.arg.TCFLSHARG;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.VarHandle;

/// Define native function calls for Tulip Linux implementation. These functions are using the
/// `libc`'s `ioctl` and only supported for `glibc` function signatures mentioned below. `ioctl`
/// function names reflect the original `op` argument names. For more info, use `man 2 ioctl`.
///
/// ```
/// int ioctl(int fd, unsigned long op, ...);
/// ```
///
/// The op-codes are default codes given only for generic-linux implementations. For more info, see
/// `asm-generic/ioctls.h` (Linux UAPI).
///
/// @since 1.0
public final class Func {
    private static final Linker linker = Linker.nativeLinker();
    private static final SymbolLookup stdlib = linker.defaultLookup();

    private static String glibcMetadata(final String symbol) throws TulipException {
        final MemorySegment ms = stdlib.find(symbol)
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_GLIBC));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.ADDRESS);
        final MethodHandle mh = linker.downcallHandle(ms, fd);
        try {
            final MemorySegment result = (MemorySegment) mh.invokeExact();
            return result.reinterpret(Long.MAX_VALUE).getString(0);
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Get `glibc` version string.
    ///
    /// > For more info, use `man gnu_get_libc_version`.
    ///
    /// @return A string that identifies the glibc version available on the system.
    /// @throws TulipException If system doesn't have `libc` implementation of `glibc` or else an
    /// FFMA downcall error.
    /// @since 1.0
    public static String glibcVersion() throws TulipException {
        return glibcMetadata("gnu_get_libc_version");
    }

    /// Get `glibc` release string.
    ///
    /// > For more info, use `man gnu_get_libc_release`.
    ///
    /// @return A string indicating the release status of the glibc version available on the system.
    /// This will be a string such as stable.
    /// @throws TulipException If system doesn't have `libc` implementation of `glibc` or else an
    /// FFMA downcall error.
    /// @since 1.0
    public static String glibcRelease() throws TulipException {
        return glibcMetadata("gnu_get_libc_release");
    }

    /// Get the current serial port settings.
    ///
    /// > For more info, use `man TCGETS2`.
    ///
    /// @param arena    Initialized arena for native calls.
    /// @param termios2 Allocated `termios2` structure (value return arg).
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TCGETS2(final Arena arena,
                               final MemorySegment termios2) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (termios2 == null) throw new TulipException(ExceptionCode.NULL_ARG, "termios2");

        final long op = 0x802c542aL;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.TERMIOS2);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, termios2);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Set the current serial port settings.
    ///
    /// > For more info, use `man TCSETS2`.
    ///
    /// @param arena    Initialized arena for native calls.
    /// @param termios2 Allocated `termios2` structure with changed values.
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TCSETS2(final Arena arena,
                               final MemorySegment termios2) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (termios2 == null) throw new TulipException(ExceptionCode.NULL_ARG, "termios2");

        final long op = 0x402c542bL;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.TERMIOS2);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, termios2);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Allow the output buffer to drain, and set the current serial port settings.
    ///
    /// > For more info, use `man TCSETSW2`.
    ///
    /// @param arena    Initialized arena for native calls.
    /// @param termios2 Allocated `termios2` structure with changed values.
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TCSETSW2(final Arena arena,
                                final MemorySegment termios2) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (termios2 == null) throw new TulipException(ExceptionCode.NULL_ARG, "termios2");

        final long op = 0x402c542cL;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.TERMIOS2);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, termios2);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Allow the output buffer to drain, discard pending input, and set the current serial port
    /// settings.
    ///
    /// > For more info, use `man TCSETSF2`.
    ///
    /// @param arena    Initialized arena for native calls.
    /// @param termios2 Allocated `termios2` structure with changed values.
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TCSETSF2(final Arena arena,
                                final MemorySegment termios2) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (termios2 == null) throw new TulipException(ExceptionCode.NULL_ARG, "termios2");

        final long op = 0x402c542dL;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.TERMIOS2);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, termios2);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Get window size.
    ///
    /// > For more info, use `man TIOCGWINSZ`.
    ///
    /// @param arena   Initialized arena for native calls.
    /// @param winsize Allocated `winsize` structure (value return arg).
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TIOCGWINSZ(final Arena arena,
                                  final MemorySegment winsize) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (winsize == null) throw new TulipException(ExceptionCode.NULL_ARG, "winsize");

        final long op = 0x5413L;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.WINSIZE);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, winsize);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Set window size.
    ///
    /// > For more info, use `man TIOCSWINSZ`.
    ///
    /// @param arena   Initialized arena for native calls.
    /// @param winsize Allocated `winsize` structure with changed values.
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @since 1.0
    public static void TIOCSWINSZ(final Arena arena,
                                  final MemorySegment winsize) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");
        if (winsize == null) throw new TulipException(ExceptionCode.NULL_ARG, "winsize");

        final long op = 0x5414L;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.WINSIZE);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, winsize);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Discard pending data.
    /// |Argument|Description|
    /// |---|---|
    /// |TCIFLUSH|flushes data received but not read.|
    /// |TCOFLUSH|flushes data written but not transmitted.|
    /// |TCIOFLUSH|flushes both data received but not read, and data written but not transmitted.|
    ///
    /// > For more info, use `man TCFLSH`.
    ///
    /// @param arena Initialized arena for native calls.
    /// @param arg   Calculated arguments value.
    /// @throws TulipException Symbol lookup/downcall handler/native return
    /// @see TCFLSHARG
    /// @since 1.0
    public static void TCFLSH(final Arena arena,
                              final int arg) throws TulipException {
        if (arena == null) throw new TulipException(ExceptionCode.NULL_ARG, "arena");

        final long op = 0x540BL;
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, ValueLayout.JAVA_INT);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));

        final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
        final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);
        final MemorySegment tcflshArg = arena.allocateFrom(ValueLayout.JAVA_INT, arg);

        final MemorySegment errStruct = arena.allocate(errStructLayout);
        final VarHandle errStructHandler = errStructLayout.varHandle(
                MemoryLayout.PathElement.groupElement("errno"));
        errStructHandler.set(errStruct, 0L, 0);

        try {
            final int ret = (int) mh.invokeExact(stdin, opcode, tcflshArg);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }
}
