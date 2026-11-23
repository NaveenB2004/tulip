module org.cyanworks.tulip.impl.linux {
    requires transitive org.cyanworks.tulip.base;
    requires org.cyanworks.tulip.posix.base;
    requires transitive org.cyanworks.tulip.spi;

    exports org.cyanworks.tulip.impl.linux;

    provides org.cyanworks.tulip.spi.Terminal
            with org.cyanworks.tulip.impl.linux.LinuxTerminal;
}