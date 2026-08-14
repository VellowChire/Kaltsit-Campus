package com.byazt.p583pg;

/* JADX INFO: renamed from: com.byazt.pg.i */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9461i {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);


    /* JADX INFO: renamed from: i */
    public final int f42176i;

    EnumC9461i(int i) {
        this.f42176i = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m45144vf() {
        return this.f42176i;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9461i m45142vf(int i) {
        if (i == 0) {
            return COLUMN;
        }
        if (i == 1) {
            return COLUMN_REVERSE;
        }
        if (i == 2) {
            return ROW;
        }
        if (i == 3) {
            return ROW_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9461i m45143vf(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return COLUMN_REVERSE;
            case "column":
                return COLUMN;
            case "row_reverse":
                return ROW_REVERSE;
            case "row":
                return ROW;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
