/// Implements Linux specific terminal handlers and native functions using Java FFMA. Current
/// implementation uses Linux kernel's user-space API (UAPI) for native structures and macros and
/// libc's ioctl() function for native calls. See relevant implementation classes for more details.
///
/// @since 1.0
package org.cyanworks.tulip.impl.linux.foreign;