package com.alipay.sdk.p048m.p052b0;

import android.content.Context;
import com.alipay.sdk.p048m.p091y.C3798c;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.alipay.sdk.m.b0.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3651a {
    /* JADX INFO: renamed from: a */
    public static String m2464a(Context context, String str, String str2) {
        synchronized (C3651a.class) {
            String strM3142b = null;
            if (context != null) {
                if (!C3799a.m3146a(str) && !C3799a.m3146a(str2)) {
                    try {
                        String strM2470a = C3655e.m2470a(context, str, str2, "");
                        if (C3799a.m3146a(strM2470a)) {
                            return null;
                        }
                        strM3142b = C3798c.m3142b(C3798c.m3138a(), strM2470a);
                    } catch (Throwable unused) {
                    }
                    return strM3142b;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2465a(Context context, String str, String str2, String str3) {
        synchronized (C3651a.class) {
            try {
                if (C3799a.m3146a(str) || C3799a.m3146a(str2) || context == null) {
                    return;
                }
                try {
                    String strM3139a = C3798c.m3139a(C3798c.m3138a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM3139a);
                    C3655e.m2471a(context, str, map);
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
