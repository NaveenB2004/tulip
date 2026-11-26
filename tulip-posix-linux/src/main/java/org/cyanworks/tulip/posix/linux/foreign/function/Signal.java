package org.cyanworks.tulip.posix.linux.foreign.function;

import org.cyanworks.tulip.posix.function.POSIX_Signal;
import org.cyanworks.tulip.posix.structure.POSIX_SIGSET;

import java.lang.foreign.MemorySegment;

public final class Signal implements POSIX_Signal {
    public Signal() {
    }

    @Override
    public int sigemptyset(final POSIX_SIGSET set) {
        return 0;
    }

    @Override
    public int sigaddset(final POSIX_SIGSET set,
                         final int signo) {
        return 0;
    }

    @Override
    public int pthread_sigmask(final int how,
                               final POSIX_SIGSET set,
                               final POSIX_SIGSET oset) {
        return 0;
    }

    @Override
    public int sigwait(final POSIX_SIGSET set,
                       final MemorySegment sig) {
        return 0;
    }
}
