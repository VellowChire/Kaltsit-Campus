package com.alipay.sdk.p048m.p087u;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p075n.C3738e;
import com.alipay.sdk.p048m.p085s.C3770a;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.j */
/* JADX INFO: loaded from: classes2.dex */
public class C3782j {

    /* JADX INFO: renamed from: a */
    public static String f5612a;

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m2983a(Context context, String str) {
        boolean zContains;
        try {
            zContains = PreferenceManager.getDefaultSharedPreferences(context).contains(str);
        } catch (Throwable th) {
            C3777e.m2955a(th);
            zContains = false;
        }
        return zContains;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m2984b(Context context, String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().remove(str).apply();
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m2982a(C3770a c3770a, Context context, String str, String str2) {
        String strM2744a;
        try {
            try {
                String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, str2);
                strM2744a = TextUtils.isEmpty(string) ? null : C3738e.m2744a(m2981a(context), string, str);
                if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(strM2744a)) {
                    C3718a.m2606b(c3770a, C3719b.f5133m, C3719b.f5098F, String.format("%s,%s", str, string));
                }
            } catch (Exception e) {
                C3777e.m2955a(e);
            }
        } catch (Throwable th) {
            throw th;
        }
        return strM2744a;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m2985b(C3770a c3770a, Context context, String str, String str2) {
        try {
            String strM2746b = C3738e.m2746b(m2981a(context), str2, str);
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(strM2746b)) {
                C3718a.m2606b(c3770a, C3719b.f5133m, C3719b.f5099G, String.format("%s,%s", str, str2));
            }
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, strM2746b).apply();
        } catch (Throwable th) {
            try {
                C3777e.m2955a(th);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2981a(Context context) {
        String packageName;
        if (TextUtils.isEmpty(f5612a)) {
            try {
                packageName = context.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C3777e.m2955a(th);
                packageName = "";
            }
            f5612a = (packageName + "0000000000000000000000000000").substring(0, 24);
        }
        return f5612a;
    }
}
