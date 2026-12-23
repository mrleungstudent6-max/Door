package com.fizzware.dramaticdoors.state.properties;

import net.minecraft.util.StringRepresentable;

public enum TripleBlockPart implements StringRepresentable {
    UPPER,
    MIDDLE,
    LOWER;

    /** The third on top of this one : {@code null} for the upper one. */
    public TripleBlockPart above() { return this == LOWER ? MIDDLE : this == MIDDLE ? UPPER : null; }

    /** The third under this one : {@code null} for the lower one. */
    public TripleBlockPart below() { return this == UPPER ? MIDDLE : this == MIDDLE ? LOWER : null; }

    public String toString() { return this.getSerializedName(); }

    public String getSerializedName() {
        return this == UPPER ? "upper" : this == MIDDLE ? "middle" : "lower";
    }

}
