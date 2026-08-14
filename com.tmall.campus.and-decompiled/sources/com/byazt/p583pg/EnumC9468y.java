package com.byazt.p583pg;

/* JADX INFO: renamed from: com.byazt.pg.y */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9468y {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);


    /* JADX INFO: renamed from: dt */
    public final int f42210dt;

    EnumC9468y(int i) {
        this.f42210dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9468y m45160vf(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return EXACTLY;
        }
        if (i == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }
}
