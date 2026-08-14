package com.meishu.sdk.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.renderscript.RenderScript;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mobads.sdk.api.AdSettings;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.msp.mobad.api.MobAdManager;
import com.huawei.hms.ads.HwAds;
import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import com.kwad.sdk.api.KsAdSDK;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16079f0;
import com.meishu.sdk.core.utils.C16090j;
import com.meishu.sdk.core.utils.C16094k0;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16117s;
import com.meishu.sdk.core.utils.C16123u;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.PackageBean;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import com.sigmob.windad.WindAds;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AdSdk {
    private static final String TAG = "AdSdk";
    private static MSAdConfig adConfig = null;
    private static Context context = null;
    private static long initSuccTime = 0;
    private static long initTime = 0;
    public static boolean isTestMode = false;
    private static String local_oaid = null;
    private static String oaid = null;
    private static int oaid_errno = -1;

    /* JADX INFO: renamed from: com.meishu.sdk.core.AdSdk$a */
    public class C15898a extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MSAdConfig f59770a;

        public C15898a(MSAdConfig mSAdConfig) {
            this.f59770a = mSAdConfig;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            C16063a0.m71824a("");
            C16117s.m71979a(AdSdk.context, this.f59770a.getAuthority());
            AdSdk.checkCleartextTrafficConfig(this.f59770a.secure());
            try {
                List<InetAddress> listAsList = Arrays.asList(InetAddress.getAllByName("sdk.1rtb.net"));
                synchronized (C16123u.class) {
                    C16123u.f60326a = listAsList;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.AdSdk$b */
    public class C15899b extends RunnableC16036l {

        /* JADX INFO: renamed from: com.meishu.sdk.core.AdSdk$b$a */
        public class a extends TypeToken<List<PackageBean.DpFlagBean>> {
            public a(C15899b c15899b) {
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.AdSdk$b$b */
        public class b extends TypeToken<List<String>> {
            public b(C15899b c15899b) {
            }
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            PackageBean.HappyBean happyBean;
            C16114r.m71956a().m71959a("", "");
            try {
                if (TextUtils.isEmpty(AdSdk.getSharedPreferences().getString("install_time", ""))) {
                    AdSdk.getSharedPreferences().edit().putString("install_time", String.valueOf(System.currentTimeMillis())).apply();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Gson gson = new Gson();
            try {
                C16115r0.f60270e = C16114r.m71956a().m71957a("splshsty", 1);
                String strM71959a = C16114r.m71956a().m71959a("dpflag", "");
                if (!TextUtils.isEmpty(strM71959a)) {
                    C16115r0.f60271f = (List) gson.fromJson(strM71959a, new a(this).getType());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                String strM71959a2 = C16114r.m71956a().m71959a("black_scheme", "");
                if (!TextUtils.isEmpty(strM71959a2)) {
                    C16115r0.f60273h = AdSdk.getStringIntegerHashMap(strM71959a2);
                }
            } catch (Throwable unused) {
            }
            try {
                String strM71959a3 = C16114r.m71956a().m71959a("happybean", "");
                if (!TextUtils.isEmpty(strM71959a3) && (happyBean = (PackageBean.HappyBean) gson.fromJson(strM71959a3, PackageBean.HappyBean.class)) != null) {
                    C16115r0.f60275j = happyBean;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            C16115r0.f60276k = C16114r.m71956a().m71957a("dpstay", 2);
            C16115r0.f60279n = Integer.valueOf(C16114r.m71956a().m71957a("field_export", 0));
            C16115r0.f60280o = C16114r.m71956a().m71957a("use_browser", 0);
            C16115r0.f60282q = C16114r.m71956a().m71957a("olp", 0);
            C16115r0.f60283r = C16114r.m71956a().m71957a("syncSave", 0);
            C16115r0.f60284s = C16114r.m71956a().m71957a("due", 0);
            C16115r0.f60285t = C16114r.m71956a().m71957a("noldp", 0);
            C16115r0.f60272g = C16114r.m71956a().m71958a("shakeTimeout", 0L);
            C16115r0.f60274i = C16114r.m71956a().m71957a("verbosity", 0);
            try {
                String strM71959a4 = C16114r.m71956a().m71959a("jbUrlPrefixes", "");
                if (!TextUtils.isEmpty(strM71959a4)) {
                    C16115r0.f60281p = (List) gson.fromJson(strM71959a4, new b(this).getType());
                }
            } catch (Exception e2) {
                LogUtil.dev(AdSdk.TAG, e2);
            }
            RenderScript renderScript = C16079f0.f60189a;
            try {
                C16079f0.f60189a = RenderScript.create(AdSdk.getContext());
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
    }

    public static MSAdConfig adConfig() {
        if (adConfig == null) {
            Log.e(LogUtil.TAG, "adConfig is null ,check sdk init");
        }
        return adConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkCleartextTrafficConfig(int i) {
        if (C16135y0.m72029l()) {
            return;
        }
        if (i == 0) {
            String str = TAG;
            LogUtil.m71802e(str, "==================================================");
            LogUtil.m71802e(str, "配置冲突：SDK secure 配置为 SECURE_HTTP，但当前 App 不允许 HTTP 明文流量！");
            LogUtil.m71802e(str, "请在 AndroidManifest.xml 中添加 android:usesCleartextTraffic=\"true\"");
            LogUtil.m71802e(str, "或在 res/xml/network_security_config.xml 中配置允许明文流量");
            LogUtil.m71802e(str, "==================================================");
            return;
        }
        if (i == 2) {
            String str2 = TAG;
            LogUtil.m71806w(str2, "==================================================");
            LogUtil.m71806w(str2, "配置提示：SDK secure 配置为 SECURE_ALL，但当前 App 不允许 HTTP 明文流量！");
            LogUtil.m71806w(str2, "请在 AndroidManifest.xml 中添加 android:usesCleartextTraffic=\"true\"");
            LogUtil.m71806w(str2, "或在 res/xml/network_security_config.xml 中配置允许明文流量");
            LogUtil.m71806w(str2, "==================================================");
        }
    }

    public static IAdManager getAdManager() {
        return new MAdManager();
    }

    public static String getAdmobVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            Class.forName("com.google.android.gms.ads.MobileAds").getDeclaredMethod("getVersionString", new Class[0]).setAccessible(true);
            return "21.0.0";
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getBDVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            return AdSettings.getSDKVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getCSJVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            int i = TTAdConstant.INTERACTION_TYPE_BROWSER;
            return TTAdSdk.getAdManager().getSDKVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Context getContext() {
        return context;
    }

    public static String getDuoMengVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            Method declaredMethod = Class.forName("com.domob.sdk.l.b").getDeclaredMethod("getSdkVersion", new Class[0]);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getGDTVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            return SDKStatus.getIntegrationSDKVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getHWVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            if (AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI.equalsIgnoreCase(Build.MANUFACTURER)) {
                Class.forName("com.huawei.hms.ads.HwAds");
                return HwAds.getSDKVersion();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static long getInitSuccTime() {
        return initSuccTime;
    }

    public static long getInitTime() {
        return initTime;
    }

    public static String getJDVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            return JADYunSdk.getSDKVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getKSVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            return KsAdSDK.getSDKVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getLocalOaid() {
        String str = C16090j.f60210a;
        local_oaid = str;
        if ((TextUtils.isEmpty(str) || "unknown".equals(local_oaid)) && adConfig() != null && adConfig().customController() != null) {
            local_oaid = adConfig().customController().getOaid();
        }
        String str2 = local_oaid;
        if (TextUtils.isEmpty(str2) || str2.toLowerCase().startsWith("support:")) {
            return null;
        }
        return local_oaid;
    }

    public static String getMimoVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            if ("Xiaomi".equalsIgnoreCase(Build.MANUFACTURER)) {
                Class.forName("com.miui.zeus.mimo.sdk.BuildConfig");
                return "5.1.7";
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String getOPPOVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            if ("OPPO".equalsIgnoreCase(Build.MANUFACTURER)) {
                Class.forName("com.heytap.msp.mobad.api.MobAdManager");
                return MobAdManager.getInstance().getSdkVerName();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String getOaid() {
        String str = C16090j.f60210a;
        oaid = str;
        if (TextUtils.isEmpty(str) && adConfig() != null && adConfig().customController() != null) {
            oaid = adConfig().customController().getOaid();
        }
        String str2 = oaid;
        if (TextUtils.isEmpty(str2) || str2.toLowerCase().startsWith("support:")) {
            return null;
        }
        return oaid;
    }

    public static int getOaid_errno() {
        return oaid_errno;
    }

    public static String getPangleVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            Class.forName("com.bytedance.sdk.openadsdk.api.init.PAGSdk");
            return PAGSdk.getSDKVersion();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String getSGMVersionName() {
        if (adConfig() != null && !adConfig().isUseMediation()) {
            return null;
        }
        try {
            Class.forName("com.sigmob.windad.WindAds");
            return WindAds.getVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static SharedPreferences getSharedPreferences() {
        return context.getApplicationContext().getSharedPreferences(LogUtil.TAG, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, Integer> getStringIntegerHashMap(String str) throws JSONException {
        HashMap<String, Integer> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject(str.toString());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, (Integer) jSONObject.get(next));
        }
        return map;
    }

    public static String getVersionName() {
        return "2.5.13.0";
    }

    public static String getWxVersionName() {
        try {
            return "" + getContext().getPackageManager().getApplicationInfo("com.tencent.mm", 128).metaData.getInt("com.tencent.mm.BuildInfo.OPEN_SDK_VERSION", 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void init(Context context2, MSAdConfig mSAdConfig) {
        try {
            if (adConfig != null) {
                return;
            }
            if (mSAdConfig == null) {
                throw new IllegalArgumentException("config is null");
            }
            initTime = System.currentTimeMillis();
            context = context2.getApplicationContext();
            new Thread(new C15898a(mSAdConfig)).start();
            adConfig = mSAdConfig;
            setInstallTime();
            initSuccTime = System.currentTimeMillis();
        } catch (Exception e) {
            adConfig = null;
            e.printStackTrace();
            LogUtil.m71802e(TAG, "SDK INIT ERROR");
        }
    }

    private static void initOtherSdks() {
        if (adConfig() == null || !adConfig().isUseMediation() || adConfig().getInitSdkMap() == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : adConfig().getInitSdkMap().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                String str = (String) value;
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(str)) {
                    key.getClass();
                    switch (key) {
                        case "KS":
                            C15901a.m71656a("KS").config().init(context, str, "");
                            break;
                        case "CSJ":
                            C15901a.m71656a("CSJ").config().init(context, str, "");
                            break;
                        case "GDT":
                            C15901a.m71656a("GDT").config().init(context, str, "");
                            break;
                        case "BAIDU":
                            C15901a.m71656a("BAIDU").config().init(context, str, "");
                            break;
                    }
                }
            } else if (value instanceof Map) {
                try {
                    if (((Boolean) ((Map) value).get("isUseMediation")).booleanValue()) {
                        C16094k0.f60216b = true;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void initSdkIfNot(Context context2, SdkAdInfo sdkAdInfo) {
        InterfaceC15970e interfaceC15970eM71656a = C15901a.m71656a(sdkAdInfo.getSdk());
        if (interfaceC15970eM71656a != null) {
            interfaceC15970eM71656a.config().init(context2, sdkAdInfo.getApp_id(), sdkAdInfo.getApp_key());
        }
    }

    private static void setInstallTime() {
        new Thread(new C15899b()).start();
    }

    public static void setOaid_errno(int i) {
        oaid_errno = i;
    }
}
