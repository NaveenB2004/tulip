module org.cyanworks.tulip.linux {
    requires org.cyanworks.tulip.base;
    requires org.cyanworks.tulip.spi;

    provides org.cyanworks.tulip.spi.Terminal
            with org.cyanworks.tulip.linux.LinuxTerminal;
}