package org.scilab.forge.jlatexmath;

/* JADX INFO: loaded from: classes8.dex */
public class Extension {
    private final Char bottom;
    private final Char middle;
    private final Char repeat;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private final Char f79139top;

    public Extension(Char r1, Char r2, Char r3, Char r4) {
        this.f79139top = r1;
        this.middle = r2;
        this.repeat = r3;
        this.bottom = r4;
    }

    public boolean hasTop() {
        return this.f79139top != null;
    }

    public boolean hasMiddle() {
        return this.middle != null;
    }

    public boolean hasBottom() {
        return this.bottom != null;
    }

    public Char getTop() {
        return this.f79139top;
    }

    public Char getMiddle() {
        return this.middle;
    }

    public Char getRepeat() {
        return this.repeat;
    }

    public Char getBottom() {
        return this.bottom;
    }
}
