/// Implements Linux specific terminal handlers and native functions using Java FFMA. Current
/// implementation uses Linux kernel's user-space API (UAPI) for native structures and macros and
/// libc's ioctl() function for native calls. See relevant implementation classes for more details.
///
/// > Note: This module implements **default Linux generic architecture values** and **glibc function
/// signatures** only. Clients that need to port to other architectures may need to recompile the
/// module with architecture specific Linux values (ex: ioctl op-codes). Clients using libc
/// implementations other than glibc (ex: muscle) may need to recompile the module with library
/// specific function signatures (ex: ioctl).
///
/// @since 1.0
package org.cyanworks.tulip.impl.linux.foreign;