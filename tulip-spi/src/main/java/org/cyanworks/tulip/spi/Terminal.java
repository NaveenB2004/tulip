package org.cyanworks.tulip.spi;

public interface Terminal {
    void loadTerminal();

    void loadStaticTerminal();

    void loadDynamicTerminal();

    boolean enterCanonicalMode();

    boolean enterNonCanonicalMode();
}
