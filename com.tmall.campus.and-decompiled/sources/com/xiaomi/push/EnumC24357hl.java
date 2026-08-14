package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.hl */
/* JADX INFO: loaded from: classes8.dex */
public enum EnumC24357hl {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* JADX INFO: renamed from: a */
    private final int f77108a;

    EnumC24357hl(int i) {
        this.f77108a = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24357hl m85186a(int i) {
        if (i == 1) {
            return MISC_CONFIG;
        }
        if (i != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    /* JADX INFO: renamed from: a */
    public int m85187a() {
        return this.f77108a;
    }
}
