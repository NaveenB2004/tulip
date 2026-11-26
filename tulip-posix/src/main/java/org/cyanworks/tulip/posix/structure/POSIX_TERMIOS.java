package org.cyanworks.tulip.posix.structure;

import org.cyanworks.tulip.base.exception.TulipException;

import java.lang.foreign.MemorySegment;

public interface POSIX_TERMIOS<cc_t, tcflag_t> {
    /// Set input modes.
    ///
    /// @param c_iflag Input modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void c_iflag(tcflag_t c_iflag) throws TulipException;

    /// Get input modes.
    ///
    /// @return Input modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    tcflag_t c_iflag() throws TulipException;

    /// Set output modes.
    ///
    /// @param c_oflag Output modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void c_oflag(tcflag_t c_oflag) throws TulipException;

    /// Get output modes.
    ///
    /// @return Output modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    tcflag_t c_oflag() throws TulipException;

    /// Set control modes.
    ///
    /// @param c_cflag Control modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void c_cflag(tcflag_t c_cflag) throws TulipException;

    /// Get control modes.
    ///
    /// @return Control modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    tcflag_t c_cflag() throws TulipException;

    /// Set local modes.
    ///
    /// @param c_lflag Local modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void c_lflag(tcflag_t c_lflag) throws TulipException;

    /// Get local modes.
    ///
    /// @return Local modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    tcflag_t c_lflag() throws TulipException;

    /// Set control characters.
    ///
    /// @param c_cc Control characters.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void c_cc(cc_t[] c_cc) throws TulipException;

    /// Get control characters.
    ///
    /// @return Control characters.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    cc_t[] c_cc() throws TulipException;

    /// Return the allocated `MemorySegment` unique to this structure.
    ///
    /// @return Allocated `MemorySegment`.
    /// @since 1.0
    MemorySegment getMemorySegment();
}
