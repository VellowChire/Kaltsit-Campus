package com.alipay.sdk.p048m.p052b0;

import android.content.Context;
import com.alipay.sdk.p048m.p091y.C3798c;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.alipay.sdk.m.b0.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C3654d {
    /* JADX INFO: renamed from: a */
    public static synchronized void m2469a(Context context, String str, String str2, String str3) {
        if (!C3799a.m3146a(str)) {
            if (!C3799a.m3146a(str2) && context != null) {
                try {
                    String strM3139a = C3798c.m3139a(C3798c.m3138a(), str3);
                    HashMap map = new HashMap();
                    map.put(str2, strM3139a);
                    C3655e.m2471a(context, str, map);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
