package org.cyanworks.tulip.posix.structure;

import org.cyanworks.tulip.base.exception.TulipException;

import java.lang.foreign.MemorySegment;

public interface POSIX_WINSIZE {
    /// Set rows, in characters.
    ///
    /// @param ws_row Rows.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void ws_row(short ws_row) throws TulipException;

    /// Get rows, in characters.
    ///
    /// @return Rows.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    short ws_row() throws TulipException;

    /// Set columns, in characters.
    ///
    /// @param ws_col Columns.
    /// @throws TulipException Error while setting values.
    /// @since 1.0
    void ws_col(short ws_col) throws TulipException;

    /// Get columns, in characters.
    ///
    /// @return Columns.
    /// @throws TulipException Error while getting values.
    /// @since 1.0
    short ws_col() throws TulipException;

    /// Return the allocated `MemorySegment` unique to this structure.
    ///
    /// @return Allocated `MemorySegment`.
    /// @since 1.0
    MemorySegment getMemorySegment();
}
