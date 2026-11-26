package org.cyanworks.tulip.posix.function;

import org.cyanworks.tulip.base.exception.TulipException;

import java.lang.foreign.MemorySegment;

public abstract class POSIX_TERMINAL<speed_t, pid_t> {
    protected POSIX_TERMINAL() {
    }

    /// Get input baud rate.
    ///
    /// The `cfgetispeed()` function shall extract the input baud rate from the `termios` structure
    /// to which the `termios_p` argument points.
    ///
    /// This function shall return exactly the value in the `termios` data structure, without
    /// interpretation.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/cfgetispeed.html)
    ///
    /// @param termios_p `termios` pointer.
    /// @return Upon successful completion, `cfgetispeed()` shall return a value of type `speed_t`
    /// representing the input baud rate.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract speed_t cfgetispeed(MemorySegment termios_p) throws TulipException;

    /// Get output baud rate.
    ///
    /// The `cfgetospeed()` function shall extract the output baud rate from the `termios` structure
    /// to which the `termios_p` argument points.
    ///
    /// This function shall return exactly the value in the `termios` data structure, without
    /// interpretation.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/cfgetospeed.html)
    ///
    /// @param termios_p `termios` pointer.
    /// @return Upon successful completion, `cfgetospeed()` shall return a value of type `speed_t`
    /// representing the output baud rate.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract speed_t cfgetospeed(MemorySegment termios_p) throws TulipException;

    /// Set input baud rate.
    ///
    /// The `cfsetispeed()` function shall set the input baud rate stored in the structure pointed
    /// to by `termios_p` to speed.
    ///
    /// There shall be no effect on the baud rates set in the hardware until a subsequent successful
    /// call to `tcsetattr()` with the same `termios` structure. Similarly, errors resulting from
    /// attempts to set baud rates not supported by the terminal device need not be detected until
    /// the `tcsetattr()` function is called.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/cfsetispeed.html)
    ///
    /// The `cfsetispeed()` function may fail if:
    /// - `EINVAL` - The speed value is not a valid baud rate
    /// - `EINVAL` - The value of speed is outside the range of possible speed values as specified
    /// in `<termios.h>`.
    ///
    /// @param termios_p `termios` pointer.
    /// @param speed     speed.
    /// @return Upon successful completion, `cfsetispeed()` shall return 0; otherwise, -1 shall be
    /// returned, and errno may be set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int cfsetispeed(MemorySegment termios_p,
                                    speed_t speed) throws TulipException;

    /// Set output baud rate.
    ///
    /// The `cfsetospeed()` function shall set the output baud rate stored in the structure pointed
    /// to by `termios_p` to speed.
    ///
    /// There shall be no effect on the baud rates set in the hardware until a subsequent successful
    /// call to `tcsetattr()` with the same `termios` structure. Similarly, errors resulting from
    /// attempts to set baud rates not supported by the terminal device need not be detected until
    /// the `tcsetattr()` function is called.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/cfsetospeed.html)
    ///
    /// The `cfsetospeed()` function may fail if:
    /// - `EINVAL` - The speed value is not a valid baud rate.
    /// - `EINVAL` - The value of speed is outside the range of possible speed values as specified
    /// in `<termios.h>`.
    ///
    /// @param termios_p `termios` pointer.
    /// @param speed     speed.
    /// @return Upon successful completion, `cfsetospeed()` shall return 0; otherwise, it shall
    /// return -1 and errno may be set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int cfsetospeed(MemorySegment termios_p,
                                    speed_t speed) throws TulipException;

    /// Wait for transmission of output.
    ///
    /// The `tcdrain()` function shall block until all output written to the object referred to by
    /// `fildes` is transmitted. The `fildes` argument is an open file descriptor associated with a
    /// terminal.
    ///
    /// Any attempts to use `tcdrain()` from a process which is a member of a background process
    /// group on a fildes associated with its controlling terminal, shall cause the process group to
    /// be sent a `SIGTTOU` signal. If the calling thread is blocking `SIGTTOU` signals or the
    /// process is ignoring `SIGTTOU` signals, the process shall be allowed to perform the
    /// operation, and no signal is sent.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcdrain.html)
    ///
    /// The `tcdrain()` function shall fail if:
    /// - `EBADF` - The fildes argument is not a valid file descriptor.
    /// - `EINTR` - A signal interrupted `tcdrain()`.
    /// - `EIO` - The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` - The file associated with fildes is not a terminal.
    ///
    /// @param fildes Open file descriptor associated with the terminal.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcdrain(int fildes) throws TulipException;

    /// Suspend or restart the transmission or reception of data.
    ///
    /// The `tcflow()` function shall suspend or restart transmission or reception of data on the
    /// object referred to by `fildes`, depending on the value of action. The `fildes` argument is
    /// an open file descriptor associated with a terminal.
    ///
    /// - If action is `TCOOFF`, output shall be suspended.
    /// - If action is `TCOON`, suspended output shall be restarted.
    /// - If action is `TCIOFF` and `fildes` refers to a terminal device, the system shall transmit
    /// a `STOP` character, which is intended to cause the terminal device to stop transmitting data
    /// to the system. If fildes is associated with a pseudo-terminal, the `STOP` character need not
    /// be transmitted.
    /// - If action is `TCION` and `fildes` refers to a terminal device, the system shall transmit a
    /// `START` character, which is intended to cause the terminal device to start transmitting data
    /// to the system. If fildes is associated with a pseudo-terminal, the `START` character need
    /// not be transmitted.
    ///
    /// The default on the opening of a terminal file is that neither its input nor its output are
    /// suspended.
    ///
    /// Attempts to use `tcflow()` from a process which is a member of a background process group on
    /// a fildes associated with its controlling terminal, shall cause the process group to be sent
    /// a `SIGTTOU` signal. If the calling thread is blocking `SIGTTOU` signals or the process is
    /// ignoring `SIGTTOU` signals, the process shall be allowed to perform the operation, and no
    /// signal is sent.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcflow.htm)
    ///
    /// The `tcflow()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `EINVAL` - The action argument is not a supported value.
    /// - `EIO` - The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` - The file associated with fildes is not a terminal.
    ///
    /// @param fildes Open file descriptor associated with the terminal.
    /// @param action Action.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcflow(int fildes,
                               int action) throws TulipException;

    /// Flush non-transmitted output data, non-read input data, or both.
    ///
    /// Upon successful completion, `tcflush()` shall discard data written to the object referred to
    /// by `fildes` (an open file descriptor associated with a terminal) but not transmitted, or
    /// data received but not read, depending on the value of queue_selector:
    ///
    /// - If `queue_selector` is `TCIFLUSH`, it shall flush data received but not read.
    /// - If `queue_selector` is `TCOFLUSH`, it shall flush data written but not transmitted.
    /// - If `queue_selector` is `TCIOFLUSH`, it shall flush both data received but not read and
    /// data written but not transmitted.
    ///
    /// Attempts to use `tcflush()` from a process which is a member of a background process group
    /// on a fildes associated with its controlling terminal shall cause the process group to be
    /// sent a `SIGTTOU` signal. If the calling thread is blocking `SIGTTOU` signals or the process
    /// is ignoring `SIGTTOU` signals, the process shall be allowed to perform the operation, and no
    /// signal is sent.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcflush.html)
    ///
    /// The `tcflush()` function shall fail if:
    /// - `EBADF` -  The fildes argument is not a valid file descriptor.
    /// - `EINVAL` -  The `queue_selector` argument is not a supported value.
    /// - `EIO` -  The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` -  The file associated with `fildes` is not a terminal.
    ///
    /// @param fildes         Open file descriptor associated with the terminal.
    /// @param queue_selector Queue selector.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcflush(int fildes,
                                int queue_selector) throws TulipException;

    /// Get the parameters associated with the terminal.
    ///
    /// The `tcgetattr()` function shall get the parameters associated with the terminal referred to
    /// by `fildes` and store them in the `termios` structure referenced by `termios_p`. The
    /// `fildes` argument is an open file descriptor associated with a terminal.
    ///
    /// The `termios_p` argument is a pointer to a `termios` structure.
    ///
    /// The `tcgetattr()` operation is allowed from any process.
    ///
    /// If the terminal device supports different input and output baud rates, the baud rates stored
    /// in the `termios` structure returned by `tcgetattr()` shall reflect the actual baud rates,
    /// even if they are equal. If differing baud rates are not supported, the rate returned as the
    /// output baud rate shall be the actual baud rate. If the terminal device does not support
    /// split baud rates, the input baud rate stored in the `termios` structure shall be the output
    /// rate (as one of the symbolic values).
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcgetattr.html)
    ///
    /// The `tcgetattr()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `ENOTTY` - The file associated with `fildes` is not a terminal.
    ///
    /// @param fildes    Open file descriptor associated with the terminal.
    /// @param termios_p `termios` pointer.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcgetattr(int fildes,
                                  MemorySegment termios_p) throws TulipException;

    /// Get the process group ID for the session leader for the controlling terminal.
    ///
    /// The `tcgetsid()` function shall obtain the process group ID of the session for which the
    /// terminal specified by fildes is the controlling terminal.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcgetsid.html)
    ///
    /// The `tcgetsid()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `ENOTTY` - The calling process does not have a controlling terminal, or the file is not
    /// the controlling terminal.
    ///
    /// @param fildes Open file descriptor associated with the terminal.
    /// @return Upon successful completion, `tcgetsid()` shall return the process group ID of the
    /// session associated with the terminal. Otherwise, a value of -1 shall be returned and errno
    /// set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract pid_t tcgetsid(int fildes) throws TulipException;

    /// Get the size of a terminal window.
    ///
    /// The `tcgetwinsize()` function shall get the terminal window size associated with the
    /// terminal referred to by fildes and store it in the `winsize` structure pointed to by
    /// `winsize_p`. The `fildes` argument is an open file descriptor associated with a terminal.
    /// The `winsize_p` argument is a pointer to a winsize structure.
    ///
    /// If the terminal referred to by fildes was opened without `O_TTY_INIT` and is not a
    /// pseudo-terminal, and the terminal window size has not been set by a call to
    /// `tcsetwinsize()`, the terminal window size is unspecified.
    ///
    /// If the terminal was opened with `O_TTY_INIT` or is a pseudo-terminal, and the terminal
    /// window size has not been set by a call to `tcsetwinsize()`, the terminal window size shall
    /// be set to an appropriate default (see `open()`).
    ///
    /// If the terminal window size has been set by a call to `tcsetwinsize()`, the values set by
    /// that call shall be returned.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcgetwinsize.html)
    ///
    /// The `tcgetwinsize()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `ENOTTY` - The file associated with `fildes` is not a terminal.
    ///
    /// @param fildes    Open file descriptor associated with the terminal.
    /// @param winsize_p `winsize` pointer.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcgetwinsize(int fildes,
                                     MemorySegment winsize_p) throws TulipException;

    /// Send a break for a specific duration.
    ///
    /// If the terminal is using asynchronous serial data transmission, `tcsendbreak()` shall cause
    /// transmission of a continuous stream of zero-valued bits for a specific duration. If duration
    /// is 0, it shall cause transmission of zero-valued bits for at least 0.25 seconds, and not
    /// more than 0.5 seconds. If duration is not 0, it shall send zero-valued bits for an
    /// implementation-defined period of time.
    ///
    /// The `fildes` argument is an open file descriptor associated with a terminal.
    ///
    /// If the terminal is not using asynchronous serial data transmission, it is
    /// implementation-defined whether `tcsendbreak()` sends data to generate a break condition or
    /// returns without taking any action.
    ///
    /// Attempts to use `tcsendbreak()` from a process which is a member of a background process
    /// group on a `fildes` associated with its controlling terminal shall cause the process group
    /// to be sent a `SIGTTOU` signal. If the calling thread is blocking `SIGTTOU` signals or the
    /// process is ignoring `SIGTTOU` signals, the process shall be allowed to perform the
    /// operation, and no signal is sent.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcsendbreak.html)
    ///
    /// The `tcsendbreak()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `EIO` - The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` - The file associated with `fildes` is not a terminal.
    ///
    /// @param fildes   Open file descriptor associated with the terminal.
    /// @param duration Duration
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcsendbreak(int fildes,
                                    int duration) throws TulipException;

    /// Set the parameters associated with the terminal.
    ///
    /// The `tcsetattr()` function shall set the parameters associated with the terminal referred to
    /// by the open file descriptor `fildes` (an open file descriptor associated with a terminal)
    /// from the `termios` structure referenced by `termios_p` as follows:
    ///
    /// - If `optional_actions` is `TCSANOW`, the change shall occur immediately.
    /// - If `optional_actions` is `TCSADRAIN`, the change shall occur after all output written to
    /// `fildes` is transmitted. This function should be used when changing parameters that affect
    /// output.
    /// - If `optional_actions` is `TCSAFLUSH`, the change shall occur after all output written to
    /// `fildes` is transmitted, and all input so far received but not read shall be discarded
    /// before the change is made.
    ///
    /// If the output baud rate stored in the `termios` structure pointed to by `termios_p` is the
    /// zero baud rate, `B0`, the modem control lines shall no longer be asserted. Normally, this
    /// shall disconnect the line.
    ///
    /// If the input baud rate stored in the `termios` structure pointed to by `termios_p` is 0, the
    /// input baud rate given to the hardware is the same as the output baud rate stored in the
    /// `termios` structure.
    ///
    /// The `tcsetattr()` function shall return successfully if it was able to perform any of the
    /// requested actions, even if some of the requested actions could not be performed. It shall
    /// set all the attributes that the implementation supports as requested and leave all the
    /// attributes not supported by the implementation unchanged. If no part of the request can be
    /// honored, it shall return -1 and set errno to `EINVAL`. If the input and output baud rates
    /// differ and are a combination that is not supported, neither baud rate shall be changed. A
    /// subsequent call to `tcgetattr()` shall return the actual state of the terminal device
    /// (reflecting both the changes made and not made in the previous `tcsetattr()` call). The
    /// `tcsetattr()` function shall not change the values found in the `termios` structure under
    /// any circumstances.
    ///
    /// The effect of `tcsetattr()` is undefined if the value of the `termios` structure pointed to
    /// by `termios_p` was not derived from the result of a call to `tcgetattr()` on fildes; an
    /// application should modify only fields and flags defined by this volume of POSIX.1-2024
    /// between the call to `tcgetattr()` and `tcsetattr()`, leaving all other fields and flags
    /// unmodified.
    ///
    /// No actions defined by this volume of POSIX.1-2024, other than a call to `tcsetattr()`, a
    /// close of the last file descriptor in the system associated with this terminal device, or an
    /// open of the first file descriptor in the system associated with this terminal device (using
    /// the `O_TTY_INIT` flag if it is non-zero and the device is not a pseudo-terminal), shall
    /// cause any of the terminal attributes defined by this volume of POSIX.1-2024 to change.
    ///
    /// If `tcsetattr()` is called from a process which is a member of a background process group on
    /// a fildes associated with its controlling terminal:
    /// - If the calling thread is blocking `SIGTTOU` signals or the process is ignoring `SIGTTOU`
    /// signals, the operation completes normally and no signal is sent.
    /// - Otherwise, a `SIGTTOU` signal shall be sent to the process group.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcsetattr.html)
    ///
    /// The `tcsetattr()` function shall fail if:
    /// - `EBADF` - The fildes argument is not a valid file descriptor.
    /// - `EINTR` - A signal interrupted `tcsetattr()`.
    /// - `EINVAL` - The `optional_actions` argument is not a supported value, or an attempt was
    /// made to change an attribute represented in the `termios` structure to an unsupported value.
    /// - `EIO` - The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` - The file associated with `fildes` is not a terminal.
    ///
    /// @param fildes           Open file descriptor associated with the terminal.
    /// @param optional_actions Optional actions.
    /// @param termios_p        `termios` pointer.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned and
    /// errno set to indicate the error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcsetattr(int fildes,
                                  int optional_actions,
                                  MemorySegment termios_p) throws TulipException;

    /// Set the size of a terminal window.
    ///
    /// The `tcsetwinsize()` function shall set the terminal window size associated with the
    /// terminal referred to by the open file descriptor `fildes` (an open file descriptor
    /// associated with a terminal) from the `winsize` structure referenced by `winsize_p`. The
    /// change shall occur immediately.
    ///
    /// If the terminal size was changed successfully, a `SIGWINCH` shall be delivered to the
    /// foreground process group associated with the terminal. No signal shall be delivered if the
    /// terminal size was changed to the same value it had before the `tcsetwinsize()` call. A
    /// `SIGWINCH` may also be delivered to an implementation-defined set of other processes.
    ///
    /// The `tcsetwinsize()` function shall return successfully if it was able to update all members
    /// of the winsize structure associated with the terminal.
    ///
    /// It is unspecified whether changing the terminal window size causes any changes to the size
    /// of the terminal's font.
    ///
    /// The effect of `tcsetwinsize()` is undefined if the value of the `winsize` structure pointed
    /// to by `winsize_p` was not derived from the result of a call to `tcgetwinsize()` on `fildes`;
    /// an application should modify only fields defined by this volume of POSIX.1-2024 between the
    /// call to `tcgetwinsize()` and `tcsetwinsize()`, leaving all other fields unmodified.
    ///
    /// No actions defined by this volume of POSIX.1-2024, other than a call to `tcsetwinsize()`, a
    /// close of the last file descriptor in the system associated with this terminal device, or an
    /// open of the first file descriptor in the system associated with this terminal device (using
    /// the `O_TTY_INIT` flag if it is non-zero and the device is not a pseudo-terminal), shall
    /// cause the terminal window size to change.
    ///
    /// If `tcsetwinsize()` is called from a process which is a member of a background process group
    /// on a `fildes` associated with its controlling terminal:
    /// - If the calling thread is blocking `SIGTTOU` signals or the process is ignoring `SIGTTOU`
    /// signals, the operation completes normally and no signal is sent.
    /// - Otherwise, a `SIGTTOU` signal shall be sent to the process group.
    ///
    /// [POSIX](https://pubs.opengroup.org/onlinepubs/9799919799/functions/tcsetwinsize.html)
    ///
    /// The `tcsetwinsize()` function shall fail if:
    /// - `EBADF` - The `fildes` argument is not a valid file descriptor.
    /// - `EIO` - The process group of the writing process is orphaned, the calling thread is not
    /// blocking `SIGTTOU`, and the process is not ignoring `SIGTTOU`.
    /// - `ENOTTY` - The file associated with `fildes` is not a terminal.
    ///
    /// The `tcsetwinsize()` function may fail if:
    /// - `EINVAL` - An attempt was made to change an attribute represented in the `winsize`
    /// structure to an unsupported value.
    ///
    /// @param fildes    Open file descriptor associated with the terminal.
    /// @param winsize_p `winsize` pointer.
    /// @return Upon successful completion, 0 shall be returned. Otherwise, -1 shall be returned,
    /// the terminal window size shall not be changed, and errno shall be set to indicate the
    /// error.
    /// @throws TulipException Error while executing the function.
    /// @since 1.0
    public abstract int tcsetwinsize(int fildes,
                                     MemorySegment winsize_p) throws TulipException;
}
