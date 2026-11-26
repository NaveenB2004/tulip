package org.cyanworks.tulip.posix.structure;

import org.cyanworks.tulip.base.exception.TulipException;

public abstract class POSIX_TERMIOS<cc_t, tcflag_t> {
    protected POSIX_TERMIOS() {
    }

    /// Set input modes.
    ///
    /// @param c_iflag Input modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void c_iflag(tcflag_t c_iflag) throws TulipException;

    /// Get input modes.
    ///
    /// @return Input modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract tcflag_t c_iflag() throws TulipException;

    /// Set output modes.
    ///
    /// @param c_oflag Output modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void c_oflag(tcflag_t c_oflag) throws TulipException;

    /// Get output modes.
    ///
    /// @return Output modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract tcflag_t c_oflag() throws TulipException;

    /// Set control modes.
    ///
    /// @param c_cflag Control modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void c_cflag(tcflag_t c_cflag) throws TulipException;

    /// Get control modes.
    ///
    /// @return Control modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract tcflag_t c_cflag() throws TulipException;

    /// Set local modes.
    ///
    /// @param c_lflag Local modes.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void c_lflag(tcflag_t c_lflag) throws TulipException;

    /// Get local modes.
    ///
    /// @return Local modes.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract tcflag_t c_lflag() throws TulipException;

    /// Set control characters.
    ///
    /// @param c_cc Control characters.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void c_cc(cc_t[] c_cc) throws TulipException;

    /// Get control characters.
    ///
    /// @return Control characters.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract cc_t[] c_cc() throws TulipException;
}
