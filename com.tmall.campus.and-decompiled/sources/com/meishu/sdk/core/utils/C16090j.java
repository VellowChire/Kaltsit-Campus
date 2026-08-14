package com.meishu.sdk.core.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.google.gson.Gson;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.C15901a;
import com.meishu.sdk.core.oaid.C15997c;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.impl.C16000a;
import com.meishu.sdk.core.oaid.impl.C16001b;
import com.meishu.sdk.core.oaid.impl.C16002c;
import com.meishu.sdk.core.oaid.impl.C16003d;
import com.meishu.sdk.core.oaid.impl.C16004e;
import com.meishu.sdk.core.oaid.impl.C16005f;
import com.meishu.sdk.core.oaid.impl.C16006g;
import com.meishu.sdk.core.oaid.impl.C16007h;
import com.meishu.sdk.core.oaid.impl.C16008i;
import com.meishu.sdk.core.oaid.impl.C16009j;
import com.meishu.sdk.core.oaid.impl.C16010k;
import com.meishu.sdk.core.oaid.impl.C16011l;
import com.meishu.sdk.core.oaid.impl.C16013n;
import com.meishu.sdk.core.oaid.impl.C16014o;
import com.meishu.sdk.core.oaid.impl.C16015p;
import com.meishu.sdk.core.oaid.impl.C16016q;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.PackageBean;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.j */
/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16090j {

    /* JADX INFO: renamed from: a */
    public static String f60210a = null;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f60211b = false;

    /* JADX INFO: renamed from: c */
    public static int f60212c = 675;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.j$a */
    /* JADX INFO: compiled from: DeviceUtil.java */
    public class a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f60213a;

        public a(Context context) {
            this.f60213a = context;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                boolean unused = C16090j.f60211b = true;
                Context context = this.f60213a;
                try {
                    String string = AdSdk.getSharedPreferences().getString(C3722b.f5206b, null);
                    if (string == null) {
                        string = WebSettings.getDefaultUserAgent(context);
                    }
                    if (string != null) {
                        AdSdk.getSharedPreferences().edit().putString(C3722b.f5206b, string).apply();
                        C16135y0.f60360h = string;
                    }
                } catch (Throwable unused2) {
                }
                try {
                    C16135y0.f60364l = C16135y0.m72018g();
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable unused3) {
                }
                if (AdSdk.adConfig() == null || !AdSdk.adConfig().enableOaid()) {
                    C16090j.f60210a = "unknown";
                } else {
                    C16090j.m71918a(this.f60213a);
                }
                C16115r0.m71970a(this.f60213a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71920b(Context context) {
        if (f60211b || context == null) {
            return;
        }
        try {
            C15901a.m71656a("MS").config().init(context, AdSdk.adConfig().appId(), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (AdSdk.adConfig() != null && AdSdk.adConfig().enableOaid()) {
                try {
                    if (C16114r.m71956a().m71960a("oaid_e")) {
                        String strM71959a = C16114r.m71956a().m71959a("oaid_e", (String) null);
                        if (!TextUtils.isEmpty(strM71959a)) {
                            f60210a = C16083g1.m71891b(strM71959a);
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (TextUtils.isEmpty(f60210a)) {
                    if (C16114r.m71956a().m71960a("oaid")) {
                        f60210a = C16114r.m71956a().m71959a("oaid", (String) null);
                    } else {
                        f60210a = AdSdk.getSharedPreferences().getString("oaid", null);
                    }
                }
                if (TextUtils.isEmpty(f60210a) && Build.MANUFACTURER.equalsIgnoreCase("honor")) {
                    f60210a = C16114r.m71956a().m71959a("honor_oaid", (String) null);
                }
            }
            LogUtil.m71801d("DeviceUtil", "Read oaid from cache, oaid=" + f60210a);
            C16115r0.f60277l = C16114r.m71956a().m71957a("useHttps", 3);
            if (C16114r.m71956a().m71960a("shake_act_type")) {
                f60212c |= C16114r.m71956a().m71957a("shake_act_type", 0);
            } else {
                f60212c |= AdSdk.getSharedPreferences().getInt("shake_act_type", 0);
            }
            f60212c = C16084h.m71893a(f60212c);
            Gson gson = new Gson();
            try {
                String strM71959a2 = C16114r.m71956a().m71960a("pck_id_bean") ? C16114r.m71956a().m71959a("pck_id_bean", "") : AdSdk.getSharedPreferences().getString("pck_id_bean", "");
                if (!TextUtils.isEmpty(strM71959a2)) {
                    C16115r0.f60267b = (PckIdBean) gson.fromJson(strM71959a2, PckIdBean.class);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                String strM71959a3 = C16114r.m71956a().m71959a("pack_ad", "");
                if (!TextUtils.isEmpty(strM71959a3)) {
                    C16115r0.f60278m = (PackageBean.AdBean) gson.fromJson(strM71959a3, PackageBean.AdBean.class);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                String strM71959a4 = C16114r.m71956a().m71960a("dclk") ? C16114r.m71956a().m71959a("dclk", "") : AdSdk.getSharedPreferences().getString("dclk", "");
                if (!TextUtils.isEmpty(strM71959a4)) {
                    C16115r0.f60269d = (PackageBean.DClick) gson.fromJson(strM71959a4, PackageBean.DClick.class);
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } catch (Throwable th4) {
            LogUtil.m71801d("DeviceUtil", "Read oaid from cache failed");
            th4.printStackTrace();
        }
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new a(context));
    }

    /* JADX INFO: renamed from: a */
    public static void m71917a(int i) {
        f60212c = i | f60212c;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c3 A[PHI: r0
  0x01c3: PHI (r0v5 com.meishu.sdk.core.oaid.b) = (r0v3 com.meishu.sdk.core.oaid.b), (r0v4 com.meishu.sdk.core.oaid.b) binds: [B:114:0x01c1, B:117:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m71918a(Context context) {
        InterfaceC15996b c16007h;
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        C16096l c16096l = new C16096l(context);
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        InterfaceC15996b c16003d = C16011l.f59997a;
        if (c16003d == null) {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("LENOVO")) {
                String str2 = Build.BRAND;
                if (!str2.equalsIgnoreCase("LENOVO") && !str2.equalsIgnoreCase("ZUK") && !str.equalsIgnoreCase("MOTOLORA") && !str2.equalsIgnoreCase("MOTOLORA")) {
                    if (str.equalsIgnoreCase("MEIZU") || str2.equalsIgnoreCase("MEIZU") || Build.DISPLAY.toUpperCase().contains("FLYME")) {
                        c16007h = new C16008i(context);
                    } else if (str.equalsIgnoreCase("NUBIA") || str2.equalsIgnoreCase("NUBIA")) {
                        c16007h = new C16010k(context);
                    } else if (!str.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("REDMI") && !(!TextUtils.isEmpty(C15997c.m71760a("ro.miui.ui.version.name", ""))) && !str.equalsIgnoreCase("BLACKSHARK") && !str2.equalsIgnoreCase("BLACKSHARK")) {
                        if (str.equalsIgnoreCase("SAMSUNG") || str2.equalsIgnoreCase("SAMSUNG")) {
                            c16007h = new C16014o(context);
                        } else if (str.equalsIgnoreCase("VIVO") || str2.equalsIgnoreCase("VIVO") || !TextUtils.isEmpty(C15997c.m71760a("ro.vivo.os.version", ""))) {
                            c16007h = new C16015p(context);
                        } else if (str.equalsIgnoreCase("ASUS") || str2.equalsIgnoreCase("ASUS")) {
                            c16007h = new C16000a(context);
                        } else if (!C15997c.m71761a() && !(!TextUtils.isEmpty(C15997c.m71760a(C3657a.f4932a, "")))) {
                            if (!str.equalsIgnoreCase("OPPO") && !str2.equalsIgnoreCase("OPPO") && !str2.equalsIgnoreCase("REALME") && TextUtils.isEmpty(C15997c.m71760a("ro.build.version.opporom", "")) && !str.equalsIgnoreCase("ONEPLUS") && !str2.equalsIgnoreCase("ONEPLUS")) {
                                if (!str.equalsIgnoreCase("Coolpad")) {
                                    if (!str2.equalsIgnoreCase("Coolpad")) {
                                        if (C15997c.m71760a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE")) {
                                            c16007h = new C16002c(context);
                                        } else {
                                            c16007h = TextUtils.isEmpty(C15997c.m71760a("ro.build.freeme.label", "")) ^ true ? new C16004e(context) : null;
                                        }
                                    }
                                }
                                c16007h = new C16001b(context);
                            } else {
                                c16007h = new C16013n(context);
                            }
                        } else {
                            c16007h = new C16006g(context);
                        }
                    } else {
                        c16007h = new C16016q(context);
                    }
                } else {
                    c16007h = new C16007h(context);
                }
                C16011l.f59997a = c16007h;
                if (c16007h != null && c16007h.mo71759a()) {
                    C16011l.f59997a.getClass();
                    c16003d = C16011l.f59997a;
                } else {
                    InterfaceC15996b c16009j = new C16009j(context);
                    if (!c16009j.mo71759a()) {
                        c16009j = new C16005f(context);
                        if (!c16009j.mo71759a()) {
                            c16003d = new C16003d();
                        }
                        C16011l.f59997a = c16003d;
                    } else {
                        c16003d = c16009j;
                        C16011l.f59997a = c16003d;
                    }
                }
            }
        }
        c16003d.mo71758a(c16096l);
    }
}
