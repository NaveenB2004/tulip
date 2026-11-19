module org.cyanworks.tulip.impl.linux {
    requires transitive org.cyanworks.tulip.base;
    requires org.cyanworks.tulip.spi;

    exports org.cyanworks.tulip.impl.linux;
    exports org.cyanworks.tulip.impl.linux.exception;

    provides org.cyanworks.tulip.spi.Terminal
            with org.cyanworks.tulip.impl.linux.LinuxTerminal;
}