package org.cyanworks.tulip.posix.linux.foreign.structure;

import org.cyanworks.tulip.base.exception.TulipException;
import org.cyanworks.tulip.posix.structure.POSIX_WINSIZE;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

public final class WINSIZE implements POSIX_WINSIZE {
    private final Arena arena;
    private final MemorySegment memorySegment;

    public WINSIZE() {
        this.arena = Arena.ofAuto();
        this.memorySegment = null;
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

    @Override
    public MemorySegment getMemorySegment() {
        return memorySegment;
    }
}
