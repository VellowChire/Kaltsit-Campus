package com.alipay.apmobilesecuritysdk.p042d;

import android.content.Context;
import com.alipay.sdk.p048m.p091y.C3797b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3577e {

    /* JADX INFO: renamed from: a */
    public static Map<String, String> f4788a;

    /* JADX INFO: renamed from: b */
    public static final String[] f4789b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* JADX INFO: renamed from: a */
    public static String m2245a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            String str2 = map.get(str);
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            if (i != 0) {
                str3 = "&";
            }
            sb.append(str3);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            stringBuffer.append(sb.toString());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Map<String, String> m2246a(Context context, Map<String, String> map) {
        try {
            if (f4788a == null) {
                m2249c(context, map);
            }
            f4788a.putAll(C3576d.m2243a());
        } catch (Throwable th) {
            throw th;
        }
        return f4788a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2247a() {
        f4788a = null;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m2248b(Context context, Map<String, String> map) {
        TreeMap treeMap;
        try {
            m2246a(context, map);
            treeMap = new TreeMap();
            for (String str : f4789b) {
                if (f4788a.containsKey(str)) {
                    treeMap.put(str, f4788a.get(str));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return C3797b.m3137a(m2245a(treeMap));
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m2249c(Context context, Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        f4788a = treeMap;
        treeMap.putAll(C3574b.m2241a(context, map));
        f4788a.putAll(C3576d.m2244a(context));
        f4788a.putAll(C3575c.m2242a(context));
        f4788a.putAll(C3573a.m2240a(context, map));
    }
}
