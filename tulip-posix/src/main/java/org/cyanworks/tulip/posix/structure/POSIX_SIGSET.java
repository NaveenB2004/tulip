package org.cyanworks.tulip.posix.structure;

import java.lang.foreign.MemorySegment;

public interface POSIX_SIGSET {
    /// Return the allocated `MemorySegment` unique to this structure.
    ///
    /// @return Allocated `MemorySegment`.
    /// @since 1.0
    MemorySegment getMemorySegment();
}
