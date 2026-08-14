package com.byazt.p729vv;

import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.vv.t */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC10370t implements InterfaceC10369i {
    QUESTION("?", 0),
    COLON(SymbolExpUtil.SYMBOL_COLON, 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI(AtomString.ATOM__star_, 4),
    DIVISION("/", 4),
    MOD("%", 4);


    /* JADX INFO: renamed from: jq */
    public final String f47093jq;

    /* JADX INFO: renamed from: tn */
    public final int f47094tn;

    /* JADX INFO: renamed from: qa */
    public static final Map<String, EnumC10370t> f47087qa = new HashMap(128);

    /* JADX INFO: renamed from: cz */
    public static final Set<EnumC10370t> f47077cz = new HashSet();

    static {
        for (EnumC10370t enumC10370t : values()) {
            f47087qa.put(enumC10370t.m50628vf(), enumC10370t);
            f47077cz.add(enumC10370t);
        }
    }

    EnumC10370t(String str, int i) {
        this.f47093jq = str;
        this.f47094tn = i;
    }

    /* JADX INFO: renamed from: vf */
    public static EnumC10370t m50625vf(String str) {
        return f47087qa.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50626vf(InterfaceC10369i interfaceC10369i) {
        return interfaceC10369i instanceof EnumC10370t;
    }

    /* JADX INFO: renamed from: vf */
    public String m50628vf() {
        return this.f47093jq;
    }

    /* JADX INFO: renamed from: a */
    public int m50627a() {
        return this.f47094tn;
    }
}
