package p007cj.mobile;

import java.util.HashMap;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _m2 {

    /* JADX INFO: renamed from: _a */
    public static final HashMap f1858_a;

    static {
        HashMap map = new HashMap();
        f1858_a = map;
        map.put("1", "dXNlcl9pZA==");
        map.put("2", "dHJhbnNfaWQ=");
        map.put("3", "cmV3YXJkX25hbWU=");
        map.put("4", "cmV3YXJkX2Ftb3VudA==");
        map.put("5", "ZXh0cmE=");
        map.put("6", "c2lnbg==");
        map.put("7", "YXBwX2lk");
        map.put("8", "c2xvdF9pZA==");
    }

    /* JADX INFO: renamed from: _a */
    public static String m938_a(String str) {
        return C1973_a.m1212_a((String) f1858_a.get(str));
    }
}
