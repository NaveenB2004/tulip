package org.cyanworks.tulip.impl.linux.foreign;

import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;

public final class Functions {
    private static final Linker linker = Linker.nativeLinker();
    private static final MemorySegment ioctlMemSeg = linker.defaultLookup().findOrThrow("ioctl");

    public static MethodHandle IOCTL() {
        final FunctionDescriptor ioctlFunDes = FunctionDescriptor.of(
                ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT,
                ValueLayout.JAVA_LONG);
        return linker.downcallHandle(ioctlMemSeg, ioctlFunDes, Linker.Option.firstVariadicArg(2));
    }
}
