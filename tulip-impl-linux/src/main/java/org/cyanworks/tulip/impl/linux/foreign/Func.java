package org.cyanworks.tulip.impl.linux.foreign;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.impl.linux.exception.ExceptionCode;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.VarHandle;

/// Define native function calls for Tulip Linux implementation. These functions are using the
/// `libc`'s `ioctl` and only supported for `glibc` function signatures mentioned below. For more
/// info, use `man 2 ioctl`.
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
    /// @return A string that identifies the glibc version available on the system.
    /// @throws TulipException If system doesn't have `libc` implementation of `glibc` or else an
    /// FFMA downcall error.
    /// @since 1.0
    public static String glibcVersion() throws TulipException {
        return glibcMetadata("gnu_get_libc_version");
    }

    /// Get `glibc` release string.
    ///
    /// @return A string indicating the release status of the glibc version available on the system.
    /// This will be a string such as stable.
    /// @throws TulipException If system doesn't have `libc` implementation of `glibc` or else an
    /// FFMA downcall error.
    public static String glibcRelease() throws TulipException {
        return glibcMetadata("gnu_get_libc_release");
    }

    private static void TC_IOCTL(final long op,
                                 final StructLayout termios2) throws TulipException {
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.TERMIOS2);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));
        try (final Arena arena = Arena.ofConfined()) {
            final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
            final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);
            final MemorySegment termios2Struct = arena.allocate(termios2);
            final MemorySegment errStruct = arena.allocate(errStructLayout);

            final VarHandle errStructHandler = errStructLayout.varHandle(
                    MemoryLayout.PathElement.groupElement("errno"));
            errStructHandler.set(errStruct, 0L, 0);

            final int ret = (int) mh.invokeExact(stdin, opcode, termios2Struct);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    /// Get the current serial port settings.
    ///
    /// @param termios2 (value return argument)
    /// @throws TulipException
    public static void TCGETS2(final StructLayout termios2) throws TulipException {
        TC_IOCTL(0x802c542aL, termios2);
    }

    public static void TCSETS2(final StructLayout termios2) throws TulipException {
        TC_IOCTL(0x402c542bL, termios2);
    }

    public static void TCSETSW2(final StructLayout termios2) throws TulipException {
        TC_IOCTL(0x402c542cL, termios2);
    }

    public static void TCSETSF2(final StructLayout termios2) throws TulipException {
        TC_IOCTL(0x402c542dL, termios2);
    }

    private static void WINSZ_IOCTL(final long op,
                                    final StructLayout winsize) throws TulipException {
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, Struct.WINSIZE);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));
        try (final Arena arena = Arena.ofConfined()) {
            final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
            final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, op);
            final MemorySegment winsizeStruct = arena.allocate(winsize);
            final MemorySegment errStruct = arena.allocate(errStructLayout);

            final VarHandle errStructHandler = errStructLayout.varHandle(
                    MemoryLayout.PathElement.groupElement("errno"));
            errStructHandler.set(errStruct, 0L, 0);

            final int ret = (int) mh.invokeExact(stdin, opcode, winsizeStruct);
            if (ret == -1) {
                final int errno = (int) errStructHandler.get(errStruct, 0L);
                throw new TulipException(ExceptionCode.NATIVE_ERR, "errno=" + errno);
            }
        } catch (final Throwable e) {
            throw new TulipException(ExceptionCode.DOWNCALL, e);
        }
    }

    public static void TIOCGWINSZ(final StructLayout winsize) throws TulipException {
        WINSZ_IOCTL(0x5413, winsize);
    }

    public static void TIOCSWINSZ(final StructLayout winsize) throws TulipException {
        WINSZ_IOCTL(0x5414, winsize);
    }

    public static void TCFLSH(final int arg) throws TulipException {
        final MemorySegment ms = stdlib.find("ioctl")
                .orElseThrow(() -> new TulipException(ExceptionCode.NO_IOCTL));
        final FunctionDescriptor fd = FunctionDescriptor.of(ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG, ValueLayout.JAVA_INT);
        final StructLayout errStructLayout = Linker.Option.captureStateLayout();
        final MethodHandle mh = linker.downcallHandle(ms, fd,
                Linker.Option.firstVariadicArg(2),
                Linker.Option.captureCallState("errno"));
        try (final Arena arena = Arena.ofConfined()) {
            final MemorySegment stdin = arena.allocateFrom(ValueLayout.JAVA_INT, 0);
            final MemorySegment opcode = arena.allocateFrom(ValueLayout.JAVA_LONG, 0x540B);
            final MemorySegment tcflshArg = arena.allocateFrom(ValueLayout.JAVA_INT, arg);
            final MemorySegment errStruct = arena.allocate(errStructLayout);

            final VarHandle errStructHandler = errStructLayout.varHandle(
                    MemoryLayout.PathElement.groupElement("errno"));
            errStructHandler.set(errStruct, 0L, 0);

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
