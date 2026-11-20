package org.cyanworks.tulip.impl.linux.foreign;

import java.lang.foreign.MemoryLayout;

/// Linux IOCTL Bit Calculator. This class is a mirror of generic-linux IOCTL handling. For more
/// info, see `asm-generic/ioctl.h` (Linux UAPI). This class implements all the calculation, even
/// though it may not currently be required for Tulip Linux implementation (future savings!).
/// > For `IOCTLOP` only!
///
/// @see IOCTLOP
/// @since 1.0
final class IOCTLBC {
    private IOCTLBC() {
    }

    static final int _IOC_NRBITS = 8;
    static final int _IOC_TYPEBITS = 8;

    // ===

    static final int _IOC_SIZEBITS = 14;
    static final int _IOC_DIRBITS = 2;
    static final int _IOC_NRMASK = ((1 << _IOC_NRBITS) - 1);
    static final int _IOC_TYPEMASK = ((1 << _IOC_TYPEBITS) - 1);
    static final int _IOC_SIZEMASK = ((1 << _IOC_SIZEBITS) - 1);
    static final int _IOC_DIRMASK = ((1 << _IOC_DIRBITS) - 1);
    static final int _IOC_NRSHIFT = 0;
    static final int _IOC_TYPESHIFT = (_IOC_NRSHIFT + _IOC_NRBITS);
    static final int _IOC_SIZESHIFT = (_IOC_TYPESHIFT + _IOC_TYPEBITS);
    static final int _IOC_DIRSHIFT = (_IOC_SIZESHIFT + _IOC_SIZEBITS);

    // ===

    static final int _IOC_NONE = 0;
    static final int _IOC_WRITE = 1;
    static final int _IOC_READ = 2;

    static int _IOC(final int dir,
                    final int type,
                    final int nr,
                    final int size) {
        return (dir << _IOC_DIRSHIFT) |
                (type << _IOC_TYPESHIFT) |
                (nr << _IOC_NRSHIFT) |
                (size << _IOC_SIZESHIFT);
    }

    static int _IOC_TYPECHECK(final MemoryLayout t) {
        return (int) t.byteSize();
    }

    // ===

    static int _IO(final int type,
                   final int nr) {
        return _IOC(_IOC_NONE, type, nr, 0);
    }

    static int _IOR(final int type,
                    final int nr,
                    final MemoryLayout argtype) {
        return _IOC(_IOC_READ, type, nr, _IOC_TYPECHECK(argtype));
    }

    static int _IOW(final int type,
                    final int nr,
                    final MemoryLayout argtype) {
        return _IOC(_IOC_WRITE, type, nr, _IOC_TYPECHECK(argtype));
    }

    static int _IOWR(final int type,
                     final int nr,
                     final MemoryLayout argtype) {
        return _IOC(_IOC_READ | _IOC_WRITE, type, nr, _IOC_TYPECHECK(argtype));
    }

    static int _IOR_BAD(final int type,
                        final int nr,
                        final MemoryLayout argtype) {
        return _IOC(_IOC_READ, type, nr, (int) argtype.byteSize());
    }

    static int _IOW_BAD(final int type,
                        final int nr,
                        final MemoryLayout argtype) {
        return _IOC(_IOC_WRITE, type, nr, (int) argtype.byteSize());
    }

    static int _IOWR_BAD(final int type,
                         final int nr,
                         final MemoryLayout argtype) {
        return _IOC(_IOC_READ | _IOC_WRITE, type, nr, (int) argtype.byteSize());
    }

    // ===

    static int _IOC_DIR(final int nr) {
        return (nr >> _IOC_DIRSHIFT) & _IOC_DIRMASK;
    }

    static int _IOC_TYPE(final int nr) {
        return (nr >> _IOC_TYPESHIFT) & _IOC_TYPEMASK;
    }

    static int _IOC_NR(final int nr) {
        return (nr >> _IOC_NRSHIFT) & _IOC_NRMASK;
    }

    static int _IOC_SIZE(final int nr) {
        return (nr >> _IOC_SIZESHIFT) & _IOC_SIZEMASK;
    }

    // ===

    static final int IOC_IN = _IOC_WRITE << _IOC_DIRSHIFT;
    static final int IOC_OUT = _IOC_READ << _IOC_DIRSHIFT;
    static final int IOC_INOUT = (_IOC_WRITE | _IOC_READ) << _IOC_DIRSHIFT;
    static final int IOCSIZE_MASK = _IOC_SIZEMASK << _IOC_SIZESHIFT;
    static final int IOCSIZE_SHIFT = _IOC_SIZESHIFT;
}
