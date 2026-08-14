package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import com.ali.user.mobile.register.RegistConstants;
import com.xiaomi.push.C24318g;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.service.C24462aw;
import java.util.Locale;

/* JADX INFO: renamed from: com.xiaomi.push.service.l */
/* JADX INFO: loaded from: classes8.dex */
public class C24510l {

    /* JADX INFO: renamed from: a */
    public final int f78118a;

    /* JADX INFO: renamed from: a */
    public final String f78119a;

    /* JADX INFO: renamed from: b */
    public final String f78120b;

    /* JADX INFO: renamed from: c */
    public final String f78121c;

    /* JADX INFO: renamed from: d */
    public final String f78122d;

    /* JADX INFO: renamed from: e */
    public final String f78123e;

    /* JADX INFO: renamed from: f */
    public final String f78124f;

    public C24510l(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f78119a = str;
        this.f78120b = str2;
        this.f78121c = str3;
        this.f78122d = str4;
        this.f78123e = str5;
        this.f78124f = str6;
        this.f78118a = i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86277a() {
        try {
            return C24526t.m86352a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86278a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && m86277a();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m86279b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    /* JADX INFO: renamed from: a */
    public C24462aw.b m86280a(XMPushService xMPushService) {
        C24462aw.b bVar = new C24462aw.b(xMPushService);
        m86281a(bVar, xMPushService, xMPushService.m85925b(), "c");
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    public C24462aw.b m86281a(C24462aw.b bVar, Context context, C24503e c24503e, String str) {
        bVar.f77953a = context.getPackageName();
        bVar.f77957b = this.f78119a;
        bVar.f77964h = this.f78121c;
        bVar.f77959c = this.f78120b;
        bVar.f77963g = "5";
        bVar.f77960d = "XMPUSH-PASS";
        bVar.f77955a = false;
        bVar.f77961e = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s:%7$s:%8$s,%9$s:%10$s,%11$s:%12$s,%13$s:%14$s,%15$s:%16$s,%17$s:%18$s,%19$s:%20$s", "sdk_ver", 45, "cpvn", "3_8_6", "cpvc", 30806, "aapn", m86279b(context) ? C24318g.m84970b(context) : "", RegistConstants.REGISTER_COUNTRY_CODE, C24441a.m85951a(context).m85956b(), RegistConstants.REGION_INFO, C24441a.m85951a(context).m85952a(), "miui_vn", C24414l.m85858c(), "miui_vc", Integer.valueOf(C24414l.m85845a(context)), "xmsf_vc", Integer.valueOf(C24318g.m84959a(context, "com.xiaomi.xmsf")), "android_ver", Integer.valueOf(Build.VERSION.SDK_INT));
        bVar.f77962f = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s,sync:1", "appid", m86279b(context) ? "1000271" : this.f78122d, "locale", Locale.getDefault().toString(), "miid", C24526t.m86354a(context));
        if (m86278a(context)) {
            bVar.f77962f += String.format(",%1$s:%2$s", "ab", str);
        }
        bVar.f77952a = c24503e;
        return bVar;
    }
}
