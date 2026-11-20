package org.cyanworks.tulip.impl.linux.foreign;

import java.lang.foreign.MemoryLayout;

public final class IOCTLBC {
    public static final int _IOC_NRBITS = 8;
    public static final int _IOC_TYPEBITS = 8;
    public static final int _IOC_SIZEBITS = 14;
    public static final int _IOC_DIRBITS = 2;
    public static final int _IOC_NRMASK = ((1 << _IOC_NRBITS) - 1);
    public static final int _IOC_TYPEMASK = ((1 << _IOC_TYPEBITS) - 1);
    public static final int _IOC_SIZEMASK = ((1 << _IOC_SIZEBITS) - 1);
    public static final int _IOC_DIRMASK = ((1 << _IOC_DIRBITS) - 1);
    public static final int _IOC_NRSHIFT = 0;
    public static final int _IOC_TYPESHIFT = (_IOC_NRSHIFT + _IOC_NRBITS);
    public static final int _IOC_SIZESHIFT = (_IOC_TYPESHIFT + _IOC_TYPEBITS);
    public static final int _IOC_DIRSHIFT = (_IOC_SIZESHIFT + _IOC_SIZEBITS);
    public static final int _IOC_NONE = 0;
    public static final int _IOC_WRITE = 1;
    public static final int _IOC_READ = 2;

    public static int _IOC(final int dir,
                           final int type,
                           final int nr,
                           final int size) {
        return (dir << _IOC_DIRSHIFT) |
                (type << _IOC_TYPESHIFT) |
                (nr << _IOC_NRSHIFT) |
                (size << _IOC_SIZESHIFT);
    }

    public static int _IOC_TYPECHECK(final MemoryLayout t) {
        return (int) t.byteSize();
    }

    public static int _IO(final int type,
                          final int nr) {
        return _IOC(_IOC_NONE, type, nr, 0);
    }

    public static int _IOR(final int type,
                           final int nr,
                           final MemoryLayout argtype) {
        return _IOC(_IOC_READ, type, nr, _IOC_TYPECHECK(argtype));
    }

    public static int _IOW(final int type,
                           final int nr,
                           final MemoryLayout argtype) {
        return _IOC(_IOC_WRITE, type, nr, _IOC_TYPECHECK(argtype));
    }

    public static int _IOWR(final int type,
                            final int nr,
                            final MemoryLayout argtype) {
        return _IOC(_IOC_READ | _IOC_WRITE, type, nr, _IOC_TYPECHECK(argtype));
    }

    public static int _IOR_BAD(final int type,
                               final int nr,
                               final MemoryLayout argtype) {
        return _IOC(_IOC_READ, type, nr, (int) argtype.byteSize());
    }

    public static int _IOW_BAD(final int type,
                               final int nr,
                               final MemoryLayout argtype) {
        return _IOC(_IOC_WRITE, type, nr, (int) argtype.byteSize());
    }

    public static int _IOWR_BAD(final int type,
                                final int nr,
                                final MemoryLayout argtype) {
        return _IOC(_IOC_READ | _IOC_WRITE, type, nr, (int) argtype.byteSize());
    }

    public static int _IOC_DIR(final int nr) {
        return (nr >> _IOC_DIRSHIFT) & _IOC_DIRMASK;
    }

    public static int _IOC_TYPE(final int nr) {
        return (nr >> _IOC_TYPESHIFT) & _IOC_TYPEMASK;
    }

    public static int _IOC_NR(final int nr) {
        return (nr >> _IOC_NRSHIFT) & _IOC_NRMASK;
    }

    public static int _IOC_SIZE(final int nr) {
        return (nr >> _IOC_SIZESHIFT) & _IOC_SIZEMASK;
    }

    public static final int IOC_IN = _IOC_WRITE << _IOC_DIRSHIFT;
    public static final int IOC_OUT = _IOC_READ << _IOC_DIRSHIFT;
    public static final int IOC_INOUT = (_IOC_WRITE | _IOC_READ) << _IOC_DIRSHIFT;
    public static final int IOCSIZE_MASK = _IOC_SIZEMASK << _IOC_SIZESHIFT;
    public static final int IOCSIZE_SHIFT = _IOC_SIZESHIFT;
}
