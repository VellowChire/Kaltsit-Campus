package com.byazt.p583pg;

/* JADX INFO: renamed from: com.byazt.pg.ju */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9462ju {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);


    /* JADX INFO: renamed from: dt */
    public final int f42181dt;

    EnumC9462ju(int i) {
        this.f42181dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m45148vf() {
        return this.f42181dt;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9462ju m45146vf(int i) {
        if (i == 0) {
            return STATIC;
        }
        if (i == 1) {
            return RELATIVE;
        }
        if (i == 2) {
            return ABSOLUTE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9462ju m45147vf(String str) {
        str.hashCode();
        switch (str) {
            case "static":
                return STATIC;
            case "relative":
                return RELATIVE;
            case "absolute":
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
