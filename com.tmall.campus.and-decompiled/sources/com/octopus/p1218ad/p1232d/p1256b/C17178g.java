package com.octopus.p1218ad.p1232d.p1256b;

import android.content.Context;
import android.text.TextUtils;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.p1232d.p1233a.C17149b;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;

/* JADX INFO: renamed from: com.octopus.ad.d.b.g */
/* JADX INFO: compiled from: OaidAndGaidUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17178g {
    /* JADX INFO: renamed from: a */
    public static String m74456a(Context context) {
        String strM74455a = m74455a();
        if (context != null && TextUtils.isEmpty(strM74455a)) {
            strM74455a = C17247o.m75143b(context, "newOaid");
            if (TextUtils.isEmpty(strM74455a)) {
                strM74455a = C17247o.m75143b(context, "hoaid");
            }
        }
        return strM74455a == null ? "" : strM74455a;
    }

    /* JADX INFO: renamed from: a */
    public static String m74455a() {
        if (Octopus.getCustomController() != null) {
            String oaid = Octopus.getCustomController().getOaid();
            if (!TextUtils.isEmpty(oaid)) {
                C17169f.m74407b("Oaid is Outside Input: " + oaid);
                return oaid;
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static String m74457b(Context context) {
        String strM74387b;
        return (context == null || (strM74387b = C17149b.m74387b(context)) == null) ? "" : strM74387b;
    }

    /* JADX INFO: renamed from: c */
    public static String m74458c(Context context) {
        String strM74389c;
        if (context != null) {
            return ((Octopus.getCustomController() == null || Octopus.getCustomController().isCanUseOaid()) && (strM74389c = C17149b.m74389c(context)) != null) ? strM74389c : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public static String m74459d(Context context) {
        String str;
        return (context == null || Octopus.isLimitPersonalAds() || (str = (String) C17247o.m75144c(context, "__GAID__", C17149b.m74390d(context))) == null) ? "" : str;
    }
}
