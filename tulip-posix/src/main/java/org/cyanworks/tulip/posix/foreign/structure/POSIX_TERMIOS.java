package org.cyanworks.tulip.posix.foreign.structure;

public abstract class POSIX_TERMIOS<cc_t, tcflag_t> {
        /// Input modes.
        public tcflag_t c_iflag;
        /// Output modes.
        public tcflag_t c_oflag;
        /// Control modes.
        public tcflag_t c_cflag;
        /// Local modes.
        public tcflag_t c_lflag;
        /// Control characters.
        public final cc_t[] c_cc;

        protected POSIX_TERMIOS(final cc_t[] c_cc) {
            this.c_cc = c_cc;
        }
    }
