package com.octopus.p1218ad.internal.p1260c;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.huawei.hms.adapter.internal.CommonCode;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Locale;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.b */
/* JADX INFO: compiled from: DeviceInfoUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17234b {

    /* JADX INFO: renamed from: a */
    public static String f63700a = "ethernet";

    /* JADX INFO: renamed from: b */
    public static int f63701b = 2;

    /* JADX INFO: renamed from: c */
    private static DisplayMetrics f63702c;

    /* JADX INFO: renamed from: a */
    public static void m75051a(Context context) {
        C17233a c17233aM75046a = C17233a.m75046a();
        if (TextUtils.isEmpty(c17233aM75046a.f63680c)) {
            try {
                m75054b(context, c17233aM75046a);
                m75055c(context, c17233aM75046a);
                m75052a(context, c17233aM75046a);
                c17233aM75046a.m75049a(context);
                c17233aM75046a.f63696w = C17180i.m74490k(context);
                c17233aM75046a.f63697x = C17180i.m74491l(context);
                c17233aM75046a.f63698y = C17180i.m74479e();
                c17233aM75046a.f63699z = C17180i.m74492m(context);
                c17233aM75046a.f63674A = C17180i.m74493n(context);
                c17233aM75046a.f63675B = C17180i.m74494o(context);
                c17233aM75046a.f63676C = C17180i.m74495p(context);
                c17233aM75046a.f63677D = C17180i.m74496q(context);
                c17233aM75046a.f63678E = C17180i.m74478d(context, "com.tencent.mm");
                c17233aM75046a.f63679F = C17180i.m74470b(context);
            } catch (Throwable th) {
                C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m75052a(Context context, C17233a c17233a) {
        String str = (String) C17247o.m75142b(context, C17233a.f63669b, "");
        c17233a.f63680c = str;
        if (TextUtils.isEmpty(str)) {
            c17233a.m75050b(context);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m75054b(Context context, C17233a c17233a) {
        try {
            if (((TelephonyManager) context.getApplicationContext().getSystemService("phone")).getPhoneType() != 0) {
                c17233a.f63686i = C17091g.b.DEVICE_PHONE;
            } else {
                c17233a.f63686i = C17091g.b.DEVICE_FLAT;
            }
        } catch (SecurityException unused) {
            C17238f.m75102e(C17238f.f63732a, "No permission to access imei");
            int i = context.getResources().getConfiguration().screenLayout & 15;
            if (i != 4 && i != 3) {
                c17233a.f63686i = C17091g.b.DEVICE_PHONE;
            } else {
                c17233a.f63686i = C17091g.b.DEVICE_FLAT;
            }
        }
        c17233a.f63682e = C17180i.m74469b();
        c17233a.f63683f = C17180i.m74484g();
        c17233a.f63684g = C17180i.m74497r(context);
    }

    /* JADX INFO: renamed from: b */
    public static DisplayMetrics m75053b(Context context) {
        if (f63702c == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
            f63702c = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(f63702c);
        }
        return f63702c;
    }

    /* JADX INFO: renamed from: c */
    private static void m75055c(Context context, C17233a c17233a) {
        String strM75143b = C17247o.m75143b(context, CommonCode.MapKey.HAS_RESOLUTION);
        String strM75143b2 = C17247o.m75143b(context, "screenSize");
        if (TextUtils.isEmpty(strM75143b) || TextUtils.isEmpty(strM75143b2)) {
            DisplayMetrics displayMetricsM75053b = m75053b(context);
            String str = displayMetricsM75053b.widthPixels + "_" + displayMetricsM75053b.heightPixels;
            float f = displayMetricsM75053b.heightPixels / displayMetricsM75053b.ydpi;
            float f2 = displayMetricsM75053b.widthPixels / displayMetricsM75053b.xdpi;
            double dSqrt = Math.sqrt((f2 * f2) + (f * f));
            String str2 = String.format(Locale.US, "%.2f", Double.valueOf(Math.round(dSqrt * r6) / Math.pow(10.0d, f63701b)));
            C17247o.m75138a(context, CommonCode.MapKey.HAS_RESOLUTION, str);
            C17247o.m75138a(context, "screenSize", str2);
            strM75143b2 = str2;
            strM75143b = str;
        }
        c17233a.f63690m = strM75143b;
        c17233a.f63691n = strM75143b2;
    }
}
