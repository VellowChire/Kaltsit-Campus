package com.byazt.p583pg;

/* JADX INFO: renamed from: com.byazt.pg.h */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9460h {
    NO_WRAP(0),
    WRAP(1),
    WRAP_REVERSE(2);


    /* JADX INFO: renamed from: dt */
    public final int f42170dt;

    EnumC9460h(int i) {
        this.f42170dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m45140vf() {
        return this.f42170dt;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9460h m45138vf(int i) {
        if (i == 0) {
            return NO_WRAP;
        }
        if (i == 1) {
            return WRAP;
        }
        if (i == 2) {
            return WRAP_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9460h m45139vf(String str) {
        String lowerCase;
        lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "nowrap":
                return NO_WRAP;
            case "wrap":
                return WRAP;
            case "wrap_reverse":
                return WRAP_REVERSE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(lowerCase));
        }
    }
}
