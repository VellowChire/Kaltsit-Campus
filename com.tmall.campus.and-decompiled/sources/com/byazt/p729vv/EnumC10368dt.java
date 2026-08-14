package com.byazt.p729vv;

import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.vv.dt */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC10368dt implements InterfaceC10369i {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(SymbolExpUtil.SYMBOL_COMMA);


    /* JADX INFO: renamed from: w */
    public static final Map<String, EnumC10368dt> f47072w;

    /* JADX INFO: renamed from: mj */
    public final String f47074mj;

    static {
        HashMap map = new HashMap(128);
        f47072w = map;
        for (EnumC10368dt enumC10368dt : map.values()) {
            f47072w.put(enumC10368dt.m50623vf(), enumC10368dt);
        }
    }

    EnumC10368dt(String str) {
        this.f47074mj = str;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50622vf(InterfaceC10369i interfaceC10369i) {
        return interfaceC10369i instanceof EnumC10368dt;
    }

    /* JADX INFO: renamed from: vf */
    public String m50623vf() {
        return this.f47074mj;
    }
}
