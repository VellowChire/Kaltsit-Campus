package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.amap.api.services.district.DistrictSearchQuery;
import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.p545nl.PluginConstants;
import com.google.gson.Gson;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import com.meishu.sdk.core.utils.C16072d;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.PackageBean;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.r0 */
/* JADX INFO: compiled from: PackConfigUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16115r0 {

    /* JADX INFO: renamed from: a */
    public static String f60266a = null;

    /* JADX INFO: renamed from: b */
    public static PckIdBean f60267b = null;

    /* JADX INFO: renamed from: c */
    public static String f60268c = null;

    /* JADX INFO: renamed from: d */
    public static PackageBean.DClick f60269d = null;

    /* JADX INFO: renamed from: e */
    public static int f60270e = 1;

    /* JADX INFO: renamed from: f */
    public static List<PackageBean.DpFlagBean> f60271f = null;

    /* JADX INFO: renamed from: g */
    public static long f60272g = 0;

    /* JADX INFO: renamed from: h */
    public static HashMap<String, Integer> f60273h = null;

    /* JADX INFO: renamed from: i */
    public static int f60274i = 0;

    /* JADX INFO: renamed from: j */
    public static PackageBean.HappyBean f60275j = null;

    /* JADX INFO: renamed from: k */
    public static int f60276k = 0;

    /* JADX INFO: renamed from: l */
    public static int f60277l = 3;

    /* JADX INFO: renamed from: m */
    public static PackageBean.AdBean f60278m;

    /* JADX INFO: renamed from: n */
    public static Integer f60279n;

    /* JADX INFO: renamed from: o */
    public static int f60280o;

    /* JADX INFO: renamed from: p */
    public static List<String> f60281p;

    /* JADX INFO: renamed from: q */
    public static int f60282q;

    /* JADX INFO: renamed from: r */
    public static int f60283r;

    /* JADX INFO: renamed from: s */
    public static int f60284s;

    /* JADX INFO: renamed from: t */
    public static int f60285t;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.r0$a */
    /* JADX INFO: compiled from: PackConfigUtil.java */
    public class a implements InterfaceC16136z<C16112q0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f60286a;

        public a(Context context) {
            this.f60286a = context;
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        /* JADX INFO: renamed from: a */
        public void mo71711a(C16112q0 c16112q0) throws IOException {
            String string;
            C16112q0 c16112q02 = c16112q0;
            try {
                int i = c16112q02.f60254b;
                if (i == 200) {
                    string = c16112q02.f60255c;
                    String strM71891b = C16083g1.m71891b(string);
                    if (strM71891b != null) {
                        string = strM71891b;
                    }
                } else {
                    string = i == 304 ? AdSdk.getSharedPreferences().getString("packageKey", "") : "";
                }
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                Gson gson = new Gson();
                PackageBean packageBean = (PackageBean) gson.fromJson(string, PackageBean.class);
                C16115r0.f60269d = packageBean.getDclk();
                C16115r0.f60272g = packageBean.getShakeTimeout();
                C16115r0.m71972a(this.f60286a, packageBean, true);
                String json = gson.toJson(C16115r0.f60269d);
                AdSdk.getSharedPreferences().edit().putString("dclk", json).apply();
                C16114r.m71956a().m71964b("dclk", json);
                AdSdk.getSharedPreferences().edit().putLong("shakeTimeout", C16115r0.f60272g).apply();
                C16114r.m71956a().m71963b("shakeTimeout", C16115r0.f60272g);
                C16115r0.f60274i = packageBean.getVerbosity();
                AdSdk.getSharedPreferences().edit().putInt("verbosity", packageBean.getVerbosity()).apply();
                C16114r.m71956a().m71962b("verbosity", packageBean.getVerbosity());
                PackageBean.HappyBean happy = packageBean.getHappy();
                C16115r0.f60275j = happy;
                if (happy != null) {
                    String json2 = gson.toJson(happy);
                    AdSdk.getSharedPreferences().edit().putString("happybean", json2).apply();
                    C16114r.m71956a().m71964b("happybean", json2);
                }
                C16115r0.f60277l = packageBean.getUseHttps();
                C16114r.m71956a().m71962b("useHttps", C16115r0.f60277l);
                int dpstay = packageBean.getDpstay();
                C16115r0.f60276k = dpstay;
                if (dpstay > 0) {
                    AdSdk.getSharedPreferences().edit().putInt("dpstay", C16115r0.f60276k).apply();
                    C16114r.m71956a().m71962b("dpstay", C16115r0.f60276k);
                }
                PackageBean.AdBean ad = packageBean.getAd();
                C16115r0.f60278m = ad;
                if (ad != null) {
                    C16114r.m71956a().m71964b("pack_ad", gson.toJson(C16115r0.f60278m));
                }
                Integer fieldExport = packageBean.getFieldExport();
                C16115r0.f60279n = fieldExport;
                if (fieldExport != null) {
                    C16114r.m71956a().m71962b("field_export", C16115r0.f60279n.intValue());
                }
                C16115r0.f60280o = packageBean.getUseBrowser();
                C16114r.m71956a().m71962b("use_browser", C16115r0.f60280o);
                C16115r0.f60284s = packageBean.getDue();
                C16114r.m71956a().m71962b("due", C16115r0.f60284s);
                C16115r0.f60282q = packageBean.getOlp();
                C16114r.m71956a().m71962b("olp", C16115r0.f60282q);
                if (packageBean.getDefImages() != null) {
                    List<String> defImages = packageBean.getDefImages();
                    ExecutorService executorService = C16085h0.f60202a;
                    C16085h0.b.f60206a.m71901a(new C16118s0(defImages));
                }
                List<String> jbUrlPrefixes = packageBean.getJbUrlPrefixes();
                C16115r0.f60281p = jbUrlPrefixes;
                if (jbUrlPrefixes == null || jbUrlPrefixes.isEmpty()) {
                    C16114r c16114rM71956a = C16114r.m71956a();
                    c16114rM71956a.getClass();
                    try {
                        c16114rM71956a.f60263b.remove("jbUrlPrefixes");
                        c16114rM71956a.m71966d();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    C16114r.m71956a().m71964b("jbUrlPrefixes", gson.toJson(C16115r0.f60281p));
                }
                C16115r0.f60283r = packageBean.getSyncSave();
                C16114r.m71956a().m71962b("syncSave", C16115r0.f60283r);
                C16115r0.f60285t = packageBean.getNoldp();
                C16114r.m71956a().m71962b("noldp", C16115r0.f60285t);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        public void onFailure(@NotNull IOException iOException) {
            try {
                String string = AdSdk.getSharedPreferences().getString("packageKey", "");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                C16115r0.m71972a(this.f60286a, (PackageBean) new Gson().fromJson(string, PackageBean.class), false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.r0$b */
    /* JADX INFO: compiled from: PackConfigUtil.java */
    public class b implements InterfaceC16136z<C16112q0> {
        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ void mo71711a(C16112q0 c16112q0) throws IOException {
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        public void onFailure(@NotNull IOException iOException) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71970a(Context context) {
        PackageBean packageBean;
        try {
            String string = AdSdk.getSharedPreferences().getString("packageKey", "");
            HashMap map = new HashMap();
            if (AdSdk.adConfig() != null) {
                map.put("app_id", AdSdk.adConfig().appId());
            }
            if (!TextUtils.isEmpty("2.5.13.0")) {
                map.put(PluginConstants.KEY_SDK_VERSION, "2.5.13.0");
                map.put("sdk_version_code", Long.toString(2051300L));
            }
            if (TextUtils.isEmpty(f60266a)) {
                f60266a = context.getPackageName();
            }
            if (!TextUtils.isEmpty(f60266a)) {
                map.put("app_package", f60266a);
            }
            map.put("device_os", "android");
            map.put("oem", "ms");
            String str = C16135y0.f60353a;
            map.put("version", "20251125");
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2)) {
                map.put("device_manufacturer", str2);
            }
            String str3 = Build.BRAND;
            if (!TextUtils.isEmpty(str3)) {
                map.put("device_brand", str3);
            }
            String str4 = Build.MODEL;
            if (!TextUtils.isEmpty(str4)) {
                map.put("device_model", str4);
            }
            if (!TextUtils.isEmpty(AdSdk.getLocalOaid())) {
                map.put("device_oaid", AdSdk.getLocalOaid());
            }
            if (AdSdk.adConfig() == null || AdSdk.adConfig().customController() == null) {
                f60268c = C16135y0.m72001a(context);
            } else if (AdSdk.adConfig().customController().getAndroidId() != null) {
                f60268c = AdSdk.adConfig().customController().getAndroidId();
            } else if (AdSdk.adConfig().customController().isCanUseAndroidId()) {
                f60268c = C16135y0.m72001a(context);
            }
            if (!TextUtils.isEmpty(f60268c)) {
                map.put("device_adid", f60268c);
            }
            Locale locale = context.getResources().getConfiguration().locale;
            if (locale != null) {
                map.put(DistrictSearchQuery.KEYWORDS_COUNTRY, locale.getCountry());
                map.put("language", locale.getLanguage());
            }
            map.put("init_uuid", MSAdConfig.initUUID());
            map.put(C5781d.f21544a, Long.toString(MSAdConfig.initTime()));
            Gson gson = new Gson();
            if (!TextUtils.isEmpty(string) && (packageBean = (PackageBean) gson.fromJson(string, PackageBean.class)) != null && !TextUtils.isEmpty(packageBean.getVer())) {
                map.put("ver", packageBean.getVer());
            }
            String json = gson.toJson(map);
            try {
                json = C16083g1.m71892c(json);
            } catch (Exception unused) {
            }
            HashMap map2 = new HashMap();
            map2.put("message", json);
            C16063a0.m71822a((AdSdk.adConfig() == null || !AdSdk.adConfig().isTest()) ? "https://sdk.1rtb.net/sdk/config" : "https://sdk-demo.1rtb.net/sdk/config", null, map2, null, new a(context));
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m71975b() {
        try {
            PackageBean.AdBean adBean = f60278m;
            if (adBean == null || adBean.getSplash() == null) {
                return 0;
            }
            return f60278m.getSplash().getWwtt();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m71976c() {
        try {
            PackageBean.AdBean adBean = f60278m;
            if (adBean == null || adBean.getFeed() == null) {
                return false;
            }
            return f60278m.getFeed().getNorlsc() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m71977d() {
        try {
            PackageBean.AdBean adBean = f60278m;
            if (adBean == null || adBean.getFeed() == null) {
                return false;
            }
            return f60278m.getFeed().getUseOldStyle() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71971a(Context context, PackageBean packageBean) {
        if (packageBean != null) {
            try {
                if (packageBean.getApp() == null) {
                    return;
                }
                PackageBean.AppBean app = packageBean.getApp();
                String url = app.getUrl();
                String ver = packageBean.getVer();
                List<PackageBean.AppBean.PackBean> required = app.getRequired();
                List<PackageBean.AppBean.PackBean> others = app.getOthers();
                if (required == null || required.isEmpty()) {
                    if (others == null || others.isEmpty()) {
                        return;
                    }
                }
                m71973a(context, required, others, app.getTtl(), ver, url);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71972a(Context context, PackageBean packageBean, boolean z) {
        if (packageBean != null) {
            PackageBean.SplashBean sty = packageBean.getSty();
            if (sty != null) {
                f60270e = sty.getV();
                AdSdk.getSharedPreferences().edit().putInt("splshsty", f60270e).apply();
                C16114r.m71956a().m71962b("splshsty", f60270e);
            }
            try {
                HashMap<String, Integer> webviewLimitedSchemes = packageBean.getWebviewLimitedSchemes();
                if (webviewLimitedSchemes != null) {
                    f60273h = webviewLimitedSchemes;
                    String json = new Gson().toJson(webviewLimitedSchemes);
                    AdSdk.getSharedPreferences().edit().putString("black_scheme", json).apply();
                    C16114r.m71956a().m71964b("black_scheme", json);
                }
            } catch (Throwable unused) {
            }
            try {
                List<PackageBean.DpFlagBean> dpflag = packageBean.getDpflag();
                if (dpflag != null) {
                    f60271f = dpflag;
                    String json2 = new Gson().toJson(dpflag);
                    AdSdk.getSharedPreferences().edit().putString("dpflag", json2).apply();
                    C16114r.m71956a().m71964b("dpflag", json2);
                }
            } catch (Throwable unused2) {
            }
            if (packageBean.getApp() != null) {
                if (z) {
                    C16072d c16072d = C16072d.b.f60166a;
                    synchronized (c16072d.f60163m) {
                        c16072d.m71840a(packageBean);
                    }
                }
                C16072d.b.f60166a.m71841a(Looper.myLooper() == Looper.getMainLooper(), true);
            }
            try {
                AdSdk.getSharedPreferences().edit().putString("packageKey", new Gson().toJson(packageBean)).commit();
            } catch (Exception unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71973a(Context context, List<PackageBean.AppBean.PackBean> list, List<PackageBean.AppBean.PackBean> list2, Integer num, String str, String str2) {
        try {
            num.intValue();
            f60267b = m71968a(list);
            String strM71892c = C16083g1.m71892c(m71969a(context, m71968a(list2), str));
            HashMap map = new HashMap();
            map.put("data", strM71892c);
            if (!TextUtils.isEmpty(str2)) {
                C16063a0.m71822a(str2, null, map, null, new b());
            }
            String json = new Gson().toJson(f60267b);
            AdSdk.getSharedPreferences().edit().putString("pck_id_bean", json).apply();
            C16114r.m71956a().m71964b("pck_id_bean", json);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71969a(Context context, PckIdBean pckIdBean, String str) {
        HashMap map = new HashMap();
        if (AdSdk.adConfig() != null) {
            map.put("app_id", AdSdk.adConfig().appId());
        }
        if (!TextUtils.isEmpty("2.5.13.0")) {
            map.put(PluginConstants.KEY_SDK_VERSION, "2.5.13.0");
            map.put("sdk_version_code", Long.toString(2051300L));
        }
        if (TextUtils.isEmpty(f60266a)) {
            f60266a = context.getPackageName();
        }
        if (!TextUtils.isEmpty(f60266a)) {
            map.put("app_package", f60266a);
        }
        String str2 = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str2)) {
            map.put("device_manufacturer", str2);
        }
        String str3 = Build.BRAND;
        if (!TextUtils.isEmpty(str3)) {
            map.put("device_brand", str3);
        }
        String str4 = Build.MODEL;
        if (!TextUtils.isEmpty(str4)) {
            map.put("device_model", str4);
        }
        Locale locale = context.getResources().getConfiguration().locale;
        if (locale != null) {
            map.put(DistrictSearchQuery.KEYWORDS_COUNTRY, locale.getCountry());
            map.put("language", locale.getLanguage());
        }
        map.put("init_uuid", MSAdConfig.initUUID());
        map.put(C5781d.f21544a, Long.toString(MSAdConfig.initTime()));
        map.put("ver", str);
        if (!TextUtils.isEmpty(AdSdk.getLocalOaid())) {
            map.put("device_oaid", AdSdk.getLocalOaid());
        }
        if (AdSdk.adConfig() != null && AdSdk.adConfig().customController() != null) {
            if (AdSdk.adConfig().customController().getAndroidId() != null) {
                f60268c = AdSdk.adConfig().customController().getAndroidId();
            } else if (AdSdk.adConfig().customController().isCanUseAndroidId()) {
                C16135y0.m72001a(context);
            }
        } else {
            C16135y0.m72001a(context);
        }
        if (!TextUtils.isEmpty(f60268c)) {
            map.put("device_adid", f60268c);
        }
        String app_y = f60267b.getApp_y();
        if (!TextUtils.isEmpty(pckIdBean.getApp_y())) {
            app_y = app_y + "." + pckIdBean.getApp_y();
        }
        String app_n = f60267b.getApp_n();
        if (!TextUtils.isEmpty(pckIdBean.getApp_n())) {
            app_n = app_n + "." + pckIdBean.getApp_n();
        }
        if (!TextUtils.isEmpty(app_y)) {
            if (app_y.startsWith(".")) {
                app_y = app_y.substring(1);
            }
            map.put("app_y", app_y);
        }
        if (!TextUtils.isEmpty(app_n)) {
            if (app_n.startsWith(".")) {
                app_n = app_n.substring(1);
            }
            map.put("app_n", app_n);
        }
        DisplayMetrics displayMetricsM72028l = C16135y0.m72028l(context);
        map.put("device_ppi", String.valueOf(displayMetricsM72028l.densityDpi));
        map.put("device_width", String.valueOf(displayMetricsM72028l.widthPixels));
        map.put("device_height", String.valueOf(displayMetricsM72028l.heightPixels));
        map.put("device_density", String.valueOf(displayMetricsM72028l.density));
        return new Gson().toJson(map);
    }

    /* JADX INFO: renamed from: a */
    public static PckIdBean m71968a(List list) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                PackageBean.AppBean.PackBean packBean = (PackageBean.AppBean.PackBean) list.get(i);
                if (!TextUtils.isEmpty(packBean.getId())) {
                    C16072d c16072d = C16072d.b.f60166a;
                    c16072d.getClass();
                    Boolean bool = null;
                    if (!TextUtils.isEmpty(packBean.getId())) {
                        if (c16072d.f60151a.isEmpty()) {
                            synchronized (c16072d.f60163m) {
                                c16072d.m71840a((PackageBean) null);
                            }
                        }
                        String id = packBean.getId();
                        try {
                            if (c16072d.f60152b.containsKey(id)) {
                                bool = c16072d.f60152b.get(id);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            if (sb.length() > 0) {
                                sb.append(".");
                            }
                            sb.append(packBean.getId());
                        } else {
                            if (sb2.length() > 0) {
                                sb2.append(".");
                            }
                            sb2.append(packBean.getId());
                        }
                    }
                }
            }
        }
        PckIdBean pckIdBean = new PckIdBean();
        pckIdBean.setApp_y(sb.toString());
        pckIdBean.setApp_n(sb2.toString());
        return pckIdBean;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71974a(Context context, int i, PackageBean.AppBean.PackBean packBean) {
        boolean z = false;
        if (packBean == null || context == null) {
            return false;
        }
        String app_package = packBean.getApp_package();
        try {
            if (!TextUtils.isEmpty(app_package) && !app_package.contains("://")) {
                if (context.getPackageManager().getPackageInfo(app_package, 256) != null) {
                    z = true;
                }
            } else {
                Intent uri = Intent.parseUri(app_package, 0);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
                if (uri.resolveActivity(AdSdk.getContext().getPackageManager()) != null) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(packBean.getId())) {
            packBean.setInstalled(z);
        }
        packBean.setLastCheckTime(System.currentTimeMillis());
        packBean.setExpirationTime((((long) i) * 1000) + packBean.getLastCheckTime());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static int m71967a() {
        try {
            PackageBean.AdBean adBean = f60278m;
            if (adBean == null || adBean.getSplash() == null) {
                return 0;
            }
            return f60278m.getSplash().getVideoCacheTime();
        } catch (Exception unused) {
            return 0;
        }
    }
}
