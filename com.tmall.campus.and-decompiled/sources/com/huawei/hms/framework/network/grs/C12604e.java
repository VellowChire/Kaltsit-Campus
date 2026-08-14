package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12604e {

    /* JADX INFO: renamed from: a */
    private static Map<String, C12596d> f53256a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b */
    private static final Object f53257b = new Object();

    /* JADX INFO: renamed from: a */
    public static C12596d m56652a(GrsBaseInfo grsBaseInfo, Context context) {
        synchronized (f53257b) {
            try {
                int iUniqueCode = grsBaseInfo.uniqueCode();
                C12596d c12596d = f53256a.get(context.getPackageName() + iUniqueCode);
                if (c12596d == null) {
                    C12596d c12596d2 = new C12596d(context, grsBaseInfo);
                    f53256a.put(context.getPackageName() + iUniqueCode, c12596d2);
                    return c12596d2;
                }
                if (c12596d.m56632a((Object) new C12596d(grsBaseInfo))) {
                    return c12596d;
                }
                C12596d c12596d3 = new C12596d(context, grsBaseInfo);
                f53256a.put(context.getPackageName() + iUniqueCode, c12596d3);
                return c12596d3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
