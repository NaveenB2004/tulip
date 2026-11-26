module org.cyanworks.tulip.impl.linux {
    requires org.cyanworks.tulip.base;
    requires org.cyanworks.tulip.spi;
    requires org.cyanworks.tulip.posix;

    exports org.cyanworks.tulip.posix.linux;

    provides org.cyanworks.tulip.spi.Terminal
            with org.cyanworks.tulip.posix.linux.LinuxTerminal;
}