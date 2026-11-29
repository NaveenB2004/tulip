package org.cyanworks.tulip;

public sealed interface Terminal permits TerminalImpl {


    static void initialize() {
        TerminalImpl.initialize();
    }
}
