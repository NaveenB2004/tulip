package org.cyanworks.tulip.foreign;

public enum LibtulipSignal {
    TULIP_SIG_WINSIZE(0);

    private final int value;

    LibtulipSignal(final int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static LibtulipSignal valueOf(final int value) {
        for (final LibtulipSignal sig : LibtulipSignal.values()) {
            if (sig.value == value) return sig;
        }
        return null;
    }
}
