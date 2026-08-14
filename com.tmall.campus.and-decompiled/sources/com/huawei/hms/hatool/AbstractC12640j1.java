package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.huawei.hms.hatool.j1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12640j1 {

    /* JADX INFO: renamed from: a */
    public static C12634h1 f53334a;

    /* JADX INFO: renamed from: a */
    public static synchronized C12634h1 m56852a() {
        try {
            if (f53334a == null) {
                f53334a = C12649m1.m56936c().m56939b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f53334a;
    }

    /* JADX INFO: renamed from: a */
    public static void m56853a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m56852a() == null || !C12665u0.m57007b().m57008a()) {
            return;
        }
        if (i == 1 || i == 0) {
            f53334a.m56825a(i, str, linkedHashMap);
            return;
        }
        C12672y.m57057d("hmsSdk", "Data type no longer collects range.type: " + i);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m56854a(Context context, String str, String str2) {
        if (m56852a() != null) {
            f53334a.m56826a(context, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56855b() {
        return C12649m1.m56936c().m56938a();
    }

    /* JADX INFO: renamed from: c */
    public static void m56856c() {
        if (m56852a() == null || !C12665u0.m57007b().m57008a()) {
            return;
        }
        f53334a.m56824a(-1);
    }
}
