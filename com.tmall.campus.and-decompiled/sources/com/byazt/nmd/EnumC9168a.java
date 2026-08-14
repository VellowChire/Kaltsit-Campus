package com.byazt.nmd;

/* JADX INFO: renamed from: com.byazt.nmd.a */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9168a {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8);


    /* JADX INFO: renamed from: mj */
    public final int f40673mj;

    EnumC9168a(int i) {
        this.f40673mj = i;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC9168a m43094vf(int i) {
        try {
            for (EnumC9168a enumC9168a : values()) {
                if (enumC9168a.f40673mj == i) {
                    return enumC9168a;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
