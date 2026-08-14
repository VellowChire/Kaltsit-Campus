package com.alipay.sdk.p048m.p073m;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.alipay.sdk.p048m.p086t.C3772a;
import com.alipay.sdk.p048m.p087u.C3775c;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p089w.C3789b;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Random;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.alipay.sdk.m.m.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3732b {

    /* JADX INFO: renamed from: d */
    public static final String f5343d = "virtualImeiAndImsi";

    /* JADX INFO: renamed from: e */
    public static final String f5344e = "virtual_imei";

    /* JADX INFO: renamed from: f */
    public static final String f5345f = "virtual_imsi";

    /* JADX INFO: renamed from: g */
    public static volatile C3732b f5346g;

    /* JADX INFO: renamed from: a */
    public String f5347a;

    /* JADX INFO: renamed from: b */
    public String f5348b = "sdk-and-lite";

    /* JADX INFO: renamed from: c */
    public String f5349c;

    public C3732b() {
        String strM2572a = C3712a.m2572a();
        if (C3712a.m2574b()) {
            return;
        }
        this.f5348b += '_' + strM2572a;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3732b m2717b() {
        try {
            if (f5346g == null) {
                f5346g = new C3732b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5346g;
    }

    /* JADX INFO: renamed from: c */
    public static String m2719c() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    /* JADX INFO: renamed from: d */
    public static String m2720d() {
        return "-1;-1";
    }

    /* JADX INFO: renamed from: e */
    public static String m2721e() {
        return "1";
    }

    /* JADX INFO: renamed from: f */
    public static String m2722f() {
        Context contextM2906b = C3771b.m2902d().m2906b();
        SharedPreferences sharedPreferences = contextM2906b.getSharedPreferences(f5343d, 0);
        String string = sharedPreferences.getString(f5344e, null);
        if (TextUtils.isEmpty(string)) {
            string = TextUtils.isEmpty(C3772a.m2908a(contextM2906b).m2922d()) ? m2719c() : C3775c.m2943b(contextM2906b).m2947b();
            sharedPreferences.edit().putString(f5344e, string).apply();
        }
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static String m2723g() {
        String strM2948c;
        Context contextM2906b = C3771b.m2902d().m2906b();
        SharedPreferences sharedPreferences = contextM2906b.getSharedPreferences(f5343d, 0);
        String string = sharedPreferences.getString(f5345f, null);
        if (TextUtils.isEmpty(string)) {
            if (TextUtils.isEmpty(C3772a.m2908a(contextM2906b).m2922d())) {
                String strM2907c = C3771b.m2902d().m2907c();
                strM2948c = (TextUtils.isEmpty(strM2907c) || strM2907c.length() < 18) ? m2719c() : strM2907c.substring(3, 18);
            } else {
                strM2948c = C3775c.m2943b(contextM2906b).m2948c();
            }
            string = strM2948c;
            sharedPreferences.edit().putString(f5345f, string).apply();
        }
        return string;
    }

    /* JADX INFO: renamed from: h */
    public static String m2724h() {
        return "00";
    }

    /* JADX INFO: renamed from: i */
    public static String m2725i() {
        return BiddingConst.ADN_ID.OTHER;
    }

    /* JADX INFO: renamed from: a */
    public String m2726a() {
        return this.f5349c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2716a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(C3771b.m2902d().m2906b()).edit().putString(C3722b.f5213i, str).apply();
        C3721a.f5184f = str;
    }

    /* JADX INFO: renamed from: b */
    public static String m2718b(Context context) {
        if (context == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(";");
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2715a(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    /* JADX INFO: renamed from: a */
    public String m2727a(C3770a c3770a, C3772a c3772a, boolean z) {
        Context contextM2906b = C3771b.m2902d().m2906b();
        C3775c c3775cM2943b = C3775c.m2943b(contextM2906b);
        if (TextUtils.isEmpty(this.f5347a)) {
            this.f5347a = "Msp/15.8.17 (" + C3786n.m3044f() + ";" + C3786n.m3041e() + ";" + C3786n.m3033c(contextM2906b) + ";" + C3786n.m3042e(contextM2906b) + ";" + C3786n.m3045f(contextM2906b) + ";" + m2715a(contextM2906b);
        }
        String strM2963b = C3775c.m2945d(contextM2906b).m2963b();
        String strM3026b = C3786n.m3026b(contextM2906b);
        String strM2721e = m2721e();
        String strM2948c = c3775cM2943b.m2948c();
        String strM2947b = c3775cM2943b.m2947b();
        String strM2723g = m2723g();
        String strM2722f = m2722f();
        if (c3772a != null) {
            this.f5349c = c3772a.m2921c();
        }
        String strReplace = Build.MANUFACTURER.replace(";", TextNode.PADDING_TEXT);
        String strReplace2 = Build.MODEL.replace(";", TextNode.PADDING_TEXT);
        boolean zM2903e = C3771b.m2903e();
        String strM2949d = c3775cM2943b.m2949d();
        String strM2725i = m2725i();
        String strM2724h = m2724h();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5347a);
        sb.append(";");
        sb.append(strM2963b);
        sb.append(";");
        sb.append(strM3026b);
        sb.append(";");
        sb.append(strM2721e);
        sb.append(";");
        sb.append(strM2948c);
        sb.append(";");
        sb.append(strM2947b);
        sb.append(";");
        sb.append(this.f5349c);
        sb.append(";");
        sb.append(strReplace);
        sb.append(";");
        sb.append(strReplace2);
        sb.append(";");
        sb.append(zM2903e);
        sb.append(";");
        sb.append(strM2949d);
        sb.append(";");
        sb.append(m2720d());
        sb.append(";");
        sb.append(this.f5348b);
        sb.append(";");
        sb.append(strM2723g);
        sb.append(";");
        sb.append(strM2722f);
        sb.append(";");
        sb.append(strM2725i);
        sb.append(";");
        sb.append(strM2724h);
        if (c3772a != null) {
            String strM3063a = C3789b.m3063a(c3770a, contextM2906b, C3772a.m2908a(contextM2906b).m2922d(), C3789b.m3065c(c3770a, contextM2906b));
            if (!TextUtils.isEmpty(strM3063a)) {
                sb.append(";;;");
                sb.append(strM3063a);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
