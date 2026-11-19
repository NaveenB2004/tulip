module org.cyanworks.tulip {
    requires transitive org.cyanworks.tulip.base;
    requires org.cyanworks.tulip.spi;

    uses org.cyanworks.tulip.spi.Terminal;
}