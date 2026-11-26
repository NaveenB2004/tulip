package org.cyanworks.tulip.posix.structure;

import org.cyanworks.tulip.base.exception.TulipException;

public abstract class POSIX_WINSIZE {
    protected POSIX_WINSIZE() {
    }

    /// Set rows, in characters.
    ///
    /// @param ws_row Rows.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void ws_row(short ws_row) throws TulipException;

    /// Get rows, in characters.
    ///
    /// @return Rows.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract short ws_row() throws TulipException;

    /// Set columns, in characters.
    ///
    /// @param ws_col Columns.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    public abstract void ws_col(short ws_col) throws TulipException;

    /// Get columns, in characters.
    ///
    /// @return Columns.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    public abstract short ws_col() throws TulipException;
}
