package com.byazt.p583pg;

/* JADX INFO: renamed from: com.byazt.pg.w */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9467w {
    FLEX_START(0),
    CENTER(1),
    FLEX_END(2),
    SPACE_BETWEEN(3),
    SPACE_AROUND(4),
    SPACE_EVENLY(5);


    /* JADX INFO: renamed from: mj */
    public final int f42205mj;

    EnumC9467w(int i) {
        this.f42205mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m45159vf() {
        return this.f42205mj;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9467w m45157vf(int i) {
        if (i == 0) {
            return FLEX_START;
        }
        if (i == 1) {
            return CENTER;
        }
        if (i == 2) {
            return FLEX_END;
        }
        if (i == 3) {
            return SPACE_BETWEEN;
        }
        if (i == 4) {
            return SPACE_AROUND;
        }
        if (i == 5) {
            return SPACE_EVENLY;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9467w m45158vf(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return CENTER;
            case "space_around":
                return SPACE_AROUND;
            case "space_evenly":
                return SPACE_EVENLY;
            case "flex_start":
                return FLEX_START;
            case "space_between":
                return SPACE_BETWEEN;
            case "flex_end":
                return FLEX_END;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
