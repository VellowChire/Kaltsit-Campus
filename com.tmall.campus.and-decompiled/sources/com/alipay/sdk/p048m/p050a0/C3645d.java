package com.alipay.sdk.p048m.p050a0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.alipay.sdk.m.a0.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3645d {

    /* JADX INFO: renamed from: a */
    public static final Map<String, a> f4919a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.alipay.sdk.m.a0.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f4920a;

        /* JADX INFO: renamed from: b */
        public long f4921b;

        /* JADX INFO: renamed from: c */
        public long f4922c;
    }

    /* JADX INFO: renamed from: a */
    public static String m2442a(String str) {
        a aVar;
        String str2;
        Map<String, a> map = f4919a;
        if (map == null || (aVar = map.get(str)) == null) {
            return null;
        }
        if (System.currentTimeMillis() - aVar.f4921b < aVar.f4922c && (str2 = aVar.f4920a) != null) {
            return str2;
        }
        map.remove(str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m2443a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        Map<String, a> map = f4919a;
        a aVar = map.get(str);
        if (aVar == null) {
            aVar = new a();
        }
        aVar.f4920a = str2;
        aVar.f4922c = 86400000L;
        aVar.f4921b = System.currentTimeMillis();
        map.put(str, aVar);
    }
}
