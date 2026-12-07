package org.cyanworks.tulip.foreign;

public enum Signal {
    TULIP_SIG_EXIT(0),
    TULIP_SIG_WINSIZE(1);

    private final int value;

    Signal(final int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
