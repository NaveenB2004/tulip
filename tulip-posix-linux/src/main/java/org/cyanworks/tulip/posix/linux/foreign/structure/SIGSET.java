package org.cyanworks.tulip.posix.linux.foreign.structure;

import org.cyanworks.tulip.posix.structure.POSIX_SIGSET;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

/// sigset_t
public final class SIGSET implements POSIX_SIGSET {
    private final Arena arena;
    private final MemorySegment memorySegment;

    public SIGSET() {
        this.arena = Arena.ofAuto();
        this.memorySegment = null;
    }

    @Override
    public MemorySegment getMemorySegment() {
        return memorySegment;
    }
}
