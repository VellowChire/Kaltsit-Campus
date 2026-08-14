package com.alipay.sdk.p048m.p087u;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p085s.C3770a;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.i */
/* JADX INFO: loaded from: classes2.dex */
public class C3781i {

    /* JADX INFO: renamed from: a */
    public static final String f5605a = "pref_trade_token";

    /* JADX INFO: renamed from: b */
    public static final String f5606b = ";";

    /* JADX INFO: renamed from: c */
    public static final String f5607c = "result={";

    /* JADX INFO: renamed from: d */
    public static final String f5608d = "}";

    /* JADX INFO: renamed from: e */
    public static final String f5609e = "trade_token=\"";

    /* JADX INFO: renamed from: f */
    public static final String f5610f = "\"";

    /* JADX INFO: renamed from: g */
    public static final String f5611g = "trade_token=";

    /* JADX INFO: renamed from: a */
    public static void m2980a(C3770a c3770a, Context context, String str) {
        try {
            String strM2979a = m2979a(str);
            C3777e.m2957b(C3721a.f5176A, "trade token: " + strM2979a);
            if (TextUtils.isEmpty(strM2979a)) {
                return;
            }
            C3782j.m2985b(c3770a, context, f5605a, strM2979a);
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5101I, th);
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2979a(String str) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].startsWith(f5607c) && strArrSplit[i].endsWith(f5608d)) {
                String[] strArrSplit2 = strArrSplit[i].substring(8, r3.length() - 1).split("&");
                int i2 = 0;
                while (true) {
                    if (i2 >= strArrSplit2.length) {
                        break;
                    }
                    if (strArrSplit2[i2].startsWith(f5609e) && strArrSplit2[i2].endsWith("\"")) {
                        strSubstring = strArrSplit2[i2].substring(13, r1.length() - 1);
                        break;
                    }
                    if (strArrSplit2[i2].startsWith(f5611g)) {
                        strSubstring = strArrSplit2[i2].substring(12);
                        break;
                    }
                    i2++;
                }
            }
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: a */
    public static String m2978a(C3770a c3770a, Context context) {
        String strM2982a = C3782j.m2982a(c3770a, context, f5605a, "");
        C3777e.m2957b(C3721a.f5176A, "get trade token: " + strM2982a);
        return strM2982a;
    }
}
