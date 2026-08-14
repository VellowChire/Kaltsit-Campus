package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.hm */
/* JADX INFO: loaded from: classes8.dex */
public enum EnumC24358hm {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);


    /* JADX INFO: renamed from: a */
    private final int f77114a;

    EnumC24358hm(int i) {
        this.f77114a = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24358hm m85188a(int i) {
        if (i == 1) {
            return INT;
        }
        if (i == 2) {
            return LONG;
        }
        if (i == 3) {
            return STRING;
        }
        if (i != 4) {
            return null;
        }
        return BOOLEAN;
    }
}
