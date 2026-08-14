package com.byazt.p729vv;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.vv.vf */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC10371vf implements InterfaceC10369i {
    TRUE,
    FALSE,
    NULL;


    /* JADX INFO: renamed from: dt */
    public static final Map<String, EnumC10371vf> f47096dt = new HashMap(128);

    static {
        for (EnumC10371vf enumC10371vf : values()) {
            f47096dt.put(enumC10371vf.name().toLowerCase(), enumC10371vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC10371vf m50629vf(String str) {
        return f47096dt.get(str.toLowerCase());
    }
}
