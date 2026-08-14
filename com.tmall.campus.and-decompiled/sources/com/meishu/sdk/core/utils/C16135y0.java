package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.amap.api.services.district.DistrictSearchQuery;
import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.p545nl.PluginConstants;
import com.google.gson.Gson;
import com.huawei.hms.common.PackageConstants;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import com.meishu.sdk.core.loader.serverbidding.S2SBManager;
import com.meishu.sdk.core.loader.serverbidding.S2SBUtil;
import com.meishu.sdk.core.oaid.C15997c;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16069c;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.platform.p1179ms.splash.C16520k;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.y0 */
/* JADX INFO: compiled from: RequestUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16135y0 {

    /* JADX INFO: renamed from: A */
    public static String f60342A;

    /* JADX INFO: renamed from: B */
    public static C16121t0 f60343B;

    /* JADX INFO: renamed from: C */
    public static String f60344C;

    /* JADX INFO: renamed from: D */
    public static ConcurrentHashMap<String, String> f60345D;

    /* JADX INFO: renamed from: E */
    public static Integer f60346E;

    /* JADX INFO: renamed from: F */
    public static String f60347F;

    /* JADX INFO: renamed from: G */
    public static volatile boolean f60348G;

    /* JADX INFO: renamed from: H */
    public static String f60349H;

    /* JADX INFO: renamed from: I */
    public static int f60350I;

    /* JADX INFO: renamed from: J */
    public static Boolean f60351J;

    /* JADX INFO: renamed from: K */
    public static String[] f60352K;

    /* JADX INFO: renamed from: a */
    public static String f60353a;

    /* JADX INFO: renamed from: b */
    public static String f60354b;

    /* JADX INFO: renamed from: c */
    public static String f60355c;

    /* JADX INFO: renamed from: d */
    public static String f60356d;

    /* JADX INFO: renamed from: e */
    public static String f60357e;

    /* JADX INFO: renamed from: f */
    public static DisplayMetrics f60358f;

    /* JADX INFO: renamed from: g */
    public static String f60359g;

    /* JADX INFO: renamed from: h */
    public static String f60360h;

    /* JADX INFO: renamed from: i */
    public static String f60361i;

    /* JADX INFO: renamed from: j */
    public static String f60362j;

    /* JADX INFO: renamed from: k */
    public static String f60363k;

    /* JADX INFO: renamed from: l */
    public static String f60364l;

    /* JADX INFO: renamed from: m */
    public static String f60365m;

    /* JADX INFO: renamed from: n */
    public static String f60366n;

    /* JADX INFO: renamed from: o */
    public static String f60367o;

    /* JADX INFO: renamed from: p */
    public static String f60368p;

    /* JADX INFO: renamed from: q */
    public static String f60369q;

    /* JADX INFO: renamed from: r */
    public static String f60370r;

    /* JADX INFO: renamed from: s */
    public static String f60371s;

    /* JADX INFO: renamed from: t */
    public static String f60372t;

    /* JADX INFO: renamed from: u */
    public static String f60373u;

    /* JADX INFO: renamed from: v */
    public static String f60374v;

    /* JADX INFO: renamed from: w */
    public static String f60375w;

    /* JADX INFO: renamed from: x */
    public static String f60376x;

    /* JADX INFO: renamed from: y */
    public static String f60377y;

    /* JADX INFO: renamed from: z */
    public static String f60378z;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.y0$a */
    /* JADX INFO: compiled from: RequestUtil.java */
    public class a extends RunnableC16036l {
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains("Hardware")) {
                        String str = line.split(SymbolExpUtil.SYMBOL_COLON)[1];
                        C16135y0.f60374v = str;
                        if (!TextUtils.isEmpty(str)) {
                            C16135y0.f60374v = C16135y0.f60374v.trim();
                        }
                    }
                }
                bufferedReader.close();
                if (TextUtils.isEmpty(C16135y0.f60374v)) {
                    return;
                }
                C16114r.m71956a().m71964b("device_cpuname", C16135y0.f60374v);
            } catch (Throwable unused) {
            }
        }
    }

    static {
        new HashMap();
        f60343B = new C16121t0();
        f60344C = null;
        f60345D = new ConcurrentHashMap<>();
        f60350I = -1;
        f60351J = null;
        f60352K = new String[]{"/dev/socket/qemud", "/dev/qemu_pipe"};
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(4:304|234|298|235)|(4:236|(1:238)(1:314)|247|(1:252)(1:251))|239|291|240|247|(2:249|252)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x058f A[Catch: Exception -> 0x05bc, TryCatch #7 {Exception -> 0x05bc, blocks: (B:214:0x0589, B:216:0x058f, B:218:0x0599, B:220:0x05a4, B:222:0x05af), top: B:300:0x0589 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, String> m72003a(Context context, String str, AdType adType, long j, long j2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        String s2SBJson;
        String str2;
        String str3;
        String str4;
        Object obj;
        String str5;
        DisplayMetrics displayMetrics;
        BufferedReader bufferedReader;
        String strTrim;
        BufferedReader bufferedReader2;
        StringBuilder sb;
        long jM71958a;
        long jM71958a2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j3;
        HashMap<String, RecordBean> mapM71993a;
        RecordBean recordBean;
        PckIdBean pckIdBean;
        AdSdk.adConfig();
        HashMap map = new HashMap();
        try {
            String strM71959a = C16114r.m71956a().m71959a("cache_params", "");
            if (TextUtils.isEmpty(strM71959a)) {
                concurrentHashMap = null;
            } else {
                JSONObject jSONObject = new JSONObject(strM71959a);
                concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    if (jSONObject != JSONObject.NULL) {
                        ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            concurrentHashMap2.put(next, (String) jSONObject.get(next));
                        }
                        concurrentHashMap = concurrentHashMap2;
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            concurrentHashMap = null;
        }
        f60345D = concurrentHashMap;
        if (concurrentHashMap != null) {
            if (!concurrentHashMap.contains("app_y") && (pckIdBean = C16115r0.f60267b) != null) {
                String app_y = pckIdBean.getApp_y();
                String app_n = pckIdBean.getApp_n();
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
            }
            map.putAll(f60345D);
            ExecutorService executorService = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new C16133x0(context, adType));
        } else {
            m72004a(context, adType);
            ConcurrentHashMap<String, String> concurrentHashMap3 = f60345D;
            if (concurrentHashMap3 != null) {
                map.putAll(concurrentHashMap3);
            }
        }
        MSAdConfig mSAdConfigAdConfig = AdSdk.adConfig();
        map.put("version", "20251125");
        if (!TextUtils.isEmpty(str)) {
            map.put("pid", str);
        }
        map.put("is_mobile", "1");
        map.put("init_uuid", MSAdConfig.initUUID());
        map.put("hidp", "1");
        map.put("iflag_ant", String.valueOf(268435456));
        map.put("iflag_aefr", String.valueOf(8388608));
        map.put("iflag_ast", String.valueOf(536870912));
        map.put("iflag_act", String.valueOf(32768));
        map.put(C5781d.f21544a, Long.toString(AdSdk.getInitTime()));
        map.put("init_succ", Long.toString(AdSdk.getInitSuccTime()));
        map.put("all_times", Long.toString(j));
        map.put("type_times", Long.toString(j2));
        if (AdSdk.adConfig().isUseMediation()) {
            try {
                s2SBJson = S2SBUtil.getS2SBJson(context, S2SBManager.getAdByPid(context, str));
            } catch (Exception e) {
                e.printStackTrace();
                s2SBJson = null;
            }
            if (!TextUtils.isEmpty(s2SBJson)) {
                map.put("s2sb", s2SBJson);
            }
        }
        map.put("secure", String.valueOf(mSAdConfigAdConfig.secure()));
        map.put("dtc_net_http", m72029l() ? "1" : "0");
        if (!TextUtils.isEmpty(mSAdConfigAdConfig.userKeywords())) {
            map.put("keywords", mSAdConfigAdConfig.userKeywords());
        }
        if (!TextUtils.isEmpty(mSAdConfigAdConfig.userExt())) {
            map.put("ext", mSAdConfigAdConfig.userExt());
        }
        if (mSAdConfigAdConfig.userType() != null) {
            map.put("user_type", mSAdConfigAdConfig.userType().toString());
        }
        map.put("app_id", AdSdk.adConfig().appId());
        if (!TextUtils.isEmpty(mSAdConfigAdConfig.userDenyCats())) {
            map.put("deny_cats", mSAdConfigAdConfig.userDenyCats());
        }
        if (!TextUtils.isEmpty(mSAdConfigAdConfig.userDenyCids())) {
            map.put("deny_cids", mSAdConfigAdConfig.userDenyCids());
        }
        if (!TextUtils.isEmpty(mSAdConfigAdConfig.userDenyAderIds())) {
            map.put("deny_ader_ids", mSAdConfigAdConfig.userDenyAderIds());
        }
        if (AdSdk.adConfig().customController() == null || AdSdk.adConfig().customController().isCanUseLocation()) {
            m72005a(map, context);
        } else if (AdSdk.adConfig().customController().getLocation() != null) {
            Location location = AdSdk.adConfig().customController().getLocation();
            map.put("device_geo_lat", Double.valueOf(location.getLatitude()).toString());
            map.put("device_geo_lon", Double.valueOf(location.getLongitude()).toString());
        }
        if (!TextUtils.isEmpty(AdSdk.getLocalOaid()) && !"unknown".equals(AdSdk.getLocalOaid())) {
            if (TextUtils.isEmpty(f60343B.f60320s)) {
                f60343B.f60320s = AdSdk.getLocalOaid();
            }
            map.put("device_oaid", AdSdk.getLocalOaid());
        }
        String str6 = Build.MANUFACTURER;
        if (str6.equalsIgnoreCase("honor") && AdSdk.adConfig() != null && AdSdk.adConfig().enableOaid()) {
            String strM71959a2 = C16114r.m71956a().m71959a("honor_oaid", (String) null);
            if (!TextUtils.isEmpty(strM71959a2)) {
                map.put("honor_oaid", strM71959a2);
            }
        }
        if (!TextUtils.isEmpty(AdSdk.getLocalOaid()) && AdSdk.adConfig() != null && AdSdk.adConfig().enableOaid()) {
            map.put("m_oaid", AdSdk.getLocalOaid());
        }
        if (!TextUtils.isEmpty(AdSdk.adConfig().userId())) {
            map.put("user_id", AdSdk.adConfig().userId());
        }
        String str7 = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str7)) {
            map.put("device_type_os", str7);
        }
        map.put("device_apiLevel", String.valueOf(Build.VERSION.SDK_INT));
        Integer numM72014e = m72014e(context);
        if (numM72014e != null) {
            f60343B.getClass();
            map.put("device_battery_level", String.valueOf(numM72014e));
        }
        if (!TextUtils.isEmpty(str6)) {
            map.put("device_manufacturer", str6);
        }
        String str8 = Build.BRAND;
        if (!TextUtils.isEmpty(str8)) {
            map.put("device_brand", str8);
        }
        String str9 = Build.MODEL;
        if (!TextUtils.isEmpty(str9)) {
            map.put("device_model", str9);
        }
        try {
            if (f60365m == null && C16125u1.m71992d()) {
                String strM71990b = C16125u1.m71990b();
                f60365m = strM71990b;
                if (TextUtils.isEmpty(strM71990b)) {
                    f60365m = C16080f1.m71888a("deviceModelVivo", null);
                } else {
                    C16080f1.m71889b("deviceModelVivo", f60365m);
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        if (!TextUtils.isEmpty(f60365m)) {
            map.put("device_model_vivo", f60365m);
        }
        map.put("device_os", MUSConfig.ANDROID);
        if (TextUtils.isEmpty(f60361i)) {
            int i6 = context.getResources().getConfiguration().orientation;
            if (i6 == 1) {
                f60361i = "0";
            } else if (i6 != 2) {
                f60361i = BiddingConst.ADN_ID.OTHER;
            } else {
                f60361i = "1";
            }
        }
        if (!TextUtils.isEmpty(f60361i)) {
            map.put("device_orientation", f60361i);
        }
        Locale locale = context.getResources().getConfiguration().locale;
        if (locale != null) {
            map.put(DistrictSearchQuery.KEYWORDS_COUNTRY, locale.getCountry());
            map.put("language", locale.getLanguage());
        }
        if (!TextUtils.isEmpty("2.5.13.0")) {
            map.put(PluginConstants.KEY_SDK_VERSION, "2.5.13.0");
            map.put("sdk_version_code", Long.toString(2051300L));
        }
        if (adType != null) {
            map.put("accept_ad_type", String.valueOf(adType.value()));
        }
        if (C16115r0.f60269d != null) {
            map.put("dclk_s", C16115r0.f60269d.getStatus() + "");
        }
        try {
            mapM71993a = C16127v0.m71993a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (mapM71993a == null || (recordBean = mapM71993a.get(str)) == null) {
            str2 = null;
        } else {
            str2 = recordBean.getLoadNum() + "." + recordBean.getLoadSucc() + "." + recordBean.getExposureNum() + "." + recordBean.getClickNum() + "." + recordBean.getDynamicClickNum() + "." + recordBean.getLastDynamicLoadedTime() + "." + recordBean.getLastDynamicClickTime() + "." + recordBean.getLastClickTime();
        }
        if (str2 != null) {
            map.put("dclk_p", str2);
        }
        try {
            HashMap<String, RecordBean> mapM71993a2 = C16127v0.m71993a();
            jM71958a = C16114r.m71956a().m71958a("last_dynamic_time", 0L);
            jM71958a2 = C16114r.m71956a().m71958a("last_click_time", 0L);
            i = 0;
            if (mapM71993a2 != null) {
                ArrayList arrayList = new ArrayList(mapM71993a2.values());
                int loadNum = 0;
                int loadSucc = 0;
                int exposureNum = 0;
                int clickNum = 0;
                int dynamicClickNum = 0;
                long lastDynamicLoadedTime = 0;
                while (i < arrayList.size()) {
                    RecordBean recordBean2 = (RecordBean) arrayList.get(i);
                    if (recordBean2 != null) {
                        loadNum += recordBean2.getLoadNum();
                        loadSucc += recordBean2.getLoadSucc();
                        exposureNum += recordBean2.getExposureNum();
                        clickNum += recordBean2.getClickNum();
                        dynamicClickNum += recordBean2.getDynamicClickNum();
                        if (recordBean2.getLastDynamicLoadedTime() > lastDynamicLoadedTime) {
                            lastDynamicLoadedTime = recordBean2.getLastDynamicLoadedTime();
                        }
                    }
                    i++;
                }
                i = loadNum;
                str4 = "0";
                obj = "device_battery_level";
                i2 = loadSucc;
                i3 = exposureNum;
                i4 = clickNum;
                i5 = dynamicClickNum;
                j3 = lastDynamicLoadedTime;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                str4 = "0";
                obj = "device_battery_level";
                j3 = 0;
            }
        } catch (Exception e3) {
            e = e3;
            str3 = "";
            str4 = "0";
            obj = "device_battery_level";
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0 && j3 == 0 && jM71958a == 0) {
            str3 = "";
            str5 = null;
            if (str5 != null) {
            }
            if (TextUtils.isEmpty(f60343B.f60304c)) {
            }
            if (C16090j.f60212c != 675) {
            }
            if (C15997c.m71761a()) {
                if (TextUtils.isEmpty(f60349H)) {
                }
                if (!TextUtils.isEmpty(f60349H)) {
                    map.put("isulad", f60349H);
                }
            }
            if (AdSdk.adConfig() != null) {
                map.put("close_on_click", "1");
            }
            SoftReference softReference = new SoftReference(context);
            ExecutorService executorService2 = C16085h0.f60202a;
            C16085h0.b.f60206a.m71901a(new C16130w0(softReference));
            displayMetrics = f60358f;
            if (displayMetrics != null) {
            }
            if (f60346E != null) {
            }
            if (!TextUtils.isEmpty(f60347F)) {
            }
            if (!TextUtils.isEmpty(f60372t)) {
            }
            if (!TextUtils.isEmpty(f60373u)) {
            }
            return map;
        }
        str3 = "";
        try {
            str5 = i + "." + i2 + "." + i3 + "." + i4 + "." + i5 + "." + j3 + "." + jM71958a + "." + jM71958a2;
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            str5 = null;
        }
        if (str5 != null) {
            map.put("dclk_a", str5);
        }
        if (TextUtils.isEmpty(f60343B.f60304c)) {
            f60343B.f60304c = String.valueOf(C16090j.f60212c);
        }
        try {
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        if (C16090j.f60212c != 675) {
            map.put("accept_act_type", String.valueOf(C16090j.f60212c));
        } else {
            List<Integer> disableSensorTypes = AdSdk.adConfig().getDisableSensorTypes();
            if (disableSensorTypes != null && disableSensorTypes.contains(4) && disableSensorTypes.contains(1)) {
                if (disableSensorTypes.contains(9)) {
                }
            }
        }
        if (C15997c.m71761a() && Build.VERSION.SDK_INT >= 31) {
            if (TextUtils.isEmpty(f60349H)) {
                try {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/cgroup"), "UTF-8"));
                    try {
                        sb = new StringBuilder();
                    } catch (Throwable unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception unused2) {
                            }
                        }
                        strTrim = str3;
                    }
                } catch (Throwable unused3) {
                    bufferedReader = null;
                }
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                    if (TextUtils.isEmpty(strTrim) && strTrim.contains("isulad")) {
                        f60349H = "1";
                    } else {
                        f60349H = str4;
                    }
                }
                strTrim = sb.toString().trim();
                bufferedReader2.close();
                if (TextUtils.isEmpty(strTrim)) {
                    f60349H = str4;
                }
            }
            if (!TextUtils.isEmpty(f60349H) && "1".equals(f60349H)) {
                map.put("isulad", f60349H);
            }
        }
        if (AdSdk.adConfig() != null && AdSdk.adConfig().isSplashClickToClosed()) {
            map.put("close_on_click", "1");
        }
        SoftReference softReference2 = new SoftReference(context);
        ExecutorService executorService22 = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new C16130w0(softReference2));
        displayMetrics = f60358f;
        if (displayMetrics != null) {
            map.put("device_x_width", String.valueOf(displayMetrics.widthPixels));
            map.put("device_x_height", String.valueOf(f60358f.heightPixels));
        }
        if (f60346E != null) {
            f60343B.getClass();
            map.put(obj, String.valueOf(f60346E));
        }
        if (!TextUtils.isEmpty(f60347F)) {
            f60343B.getClass();
            map.put("device_network", f60347F);
        }
        if (!TextUtils.isEmpty(f60372t)) {
            if (TextUtils.isEmpty(f60343B.f60315n)) {
                f60343B.f60315n = f60372t;
            }
            map.put("device_disk_free", f60372t);
        }
        if (!TextUtils.isEmpty(f60373u)) {
            if (TextUtils.isEmpty(f60343B.f60319r)) {
                f60343B.f60319r = f60373u;
            }
            map.put("device_font_size", f60373u);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m72009b(Context context, String str, AdType adType, long j, long j2) {
        String strAppId = AdSdk.adConfig().appId();
        if (TextUtils.isEmpty(strAppId) || TextUtils.isEmpty(str) || adType == null) {
            LogUtil.m71802e("RequestUtil", String.format(Locale.US, "wrapParams pid or appId or ad Type is empty: %s %s %s", strAppId, str, String.valueOf(adType)));
        }
        return m72003a(context, str, adType, j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m72011c(Context context) {
        String str = "com.oppo.market";
        String str2 = null;
        try {
            switch (Build.MANUFACTURER.toLowerCase()) {
                case "honor":
                    str = "com.hihonor.appmarket";
                    return str;
                case "huawei":
                    str = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                    return str;
                case "xiaomi":
                    str = "com.xiaomi.market";
                    return str;
                case "vivo":
                    str = "com.bbk.appstore";
                    return str;
                case "oppo":
                    str2 = "com.heytap.market";
                    try {
                        if (context.getPackageManager().getPackageInfo("com.heytap.market", 0) != null) {
                            return "com.heytap.market";
                        }
                    } catch (Exception unused) {
                    }
                    return str;
                case "meizu":
                    str = "com.meizu.mstore";
                    return str;
                case "oneplus":
                    str = "com.oneplus.market";
                    return str;
                case "samsung":
                    str = "com.sec.android.app.samsungapps";
                    return str;
                default:
                    return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m72012d(Context context) {
        if (f60369q == null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m72011c(context), 0);
                if (packageInfo != null) {
                    f60369q = String.valueOf(packageInfo.versionCode);
                }
            } catch (Throwable unused) {
                f60369q = null;
            }
        }
        return f60369q;
    }

    /* JADX INFO: renamed from: f */
    public static String m72017f(Context context) {
        Boolean boolM72303a;
        try {
            if (f60359g == null && (boolM72303a = C16520k.m72303a(context)) != null) {
                f60359g = boolM72303a.booleanValue() ? "1" : "0";
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f60359g;
    }

    /* JADX INFO: renamed from: g */
    public static String m72019g(Context context) {
        if (f60368p == null) {
            try {
                if (Intent.parseUri("hap://app/", 0).resolveActivity(context.getPackageManager()) != null) {
                    f60368p = "1";
                } else {
                    f60368p = "";
                }
            } catch (Throwable unused) {
            }
        }
        return f60368p;
    }

    /* JADX INFO: renamed from: h */
    public static String m72021h(Context context) {
        PackageInfo packageInfo;
        try {
            if (TextUtils.isEmpty(f60370r)) {
                try {
                    packageInfo = context.getPackageManager().getPackageInfo("com.huawei.hwid", 16384);
                } catch (Throwable unused) {
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    if (packageInfo.versionCode >= 0) {
                        f60370r = packageInfo.versionCode + "";
                    } else {
                        f60370r = null;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return f60370r;
    }

    /* JADX INFO: renamed from: i */
    public static String m72022i() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(AdSdk.getBDVersionName())) {
            sb.append("BAIDU");
            sb.append("=");
            sb.append(AdSdk.getBDVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getCSJVersionName())) {
            sb.append("&");
            sb.append("CSJ");
            sb.append("=");
            sb.append(AdSdk.getCSJVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getGDTVersionName())) {
            sb.append("&");
            sb.append("GDT");
            sb.append("=");
            sb.append(AdSdk.getGDTVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getJDVersionName())) {
            sb.append("&");
            sb.append("JD");
            sb.append("=");
            sb.append(AdSdk.getJDVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getKSVersionName())) {
            sb.append("&");
            sb.append("KS");
            sb.append("=");
            sb.append(AdSdk.getKSVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getSGMVersionName())) {
            sb.append("&");
            sb.append("SGM");
            sb.append("=");
            sb.append(AdSdk.getSGMVersionName());
        }
        if (!TextUtils.isEmpty(AdSdk.getHWVersionName())) {
            sb.append("&");
            sb.append("HW");
            sb.append("=");
            sb.append(AdSdk.getHWVersionName());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m72024j(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return BiddingConst.ADN_ID.OTHER;
            }
            if (activeNetworkInfo.getType() == 1) {
                return "1";
            }
            if (activeNetworkInfo.getType() != 0) {
                return activeNetworkInfo.getType() == 9 ? "7" : BiddingConst.ADN_ID.OTHER;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    break;
                case 13:
                case 19:
                    break;
                case 18:
                default:
                    if (activeNetworkInfo.getSubtypeName().equalsIgnoreCase("WCDMA") || activeNetworkInfo.getSubtypeName().equalsIgnoreCase("CDMA2000")) {
                    }
                    break;
                case 20:
                    break;
            }
            return BiddingConst.ADN_ID.OTHER;
        } catch (Throwable th) {
            th.printStackTrace();
            return BiddingConst.ADN_ID.OTHER;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m72027k(Context context) {
        String lowerCase;
        if (f60362j == null) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr.length > 0) {
                    try {
                        lowerCase = C16101m1.m71934a(MessageDigest.getInstance("SHA1").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getEncoded())).toLowerCase();
                    } catch (NoSuchAlgorithmException e) {
                        e.printStackTrace();
                        lowerCase = null;
                    }
                    f60362j = lowerCase;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f60362j;
    }

    /* JADX INFO: renamed from: l */
    public static DisplayMetrics m72028l(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return displayMetrics;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m72031m() {
        try {
            if (m72033n() || m72006a()) {
                return true;
            }
            int i = 0;
            while (true) {
                try {
                    String[] strArr = f60352K;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (new File(strArr[i]).exists()) {
                        return true;
                    }
                    i++;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static String m72032n(Context context) {
        try {
            String string = AdSdk.getSharedPreferences().getString(C3722b.f5206b, null);
            f60360h = string;
            if (string == null) {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                f60360h = defaultUserAgent;
                if (defaultUserAgent != null) {
                    AdSdk.getSharedPreferences().edit().putString(C3722b.f5206b, f60360h).apply();
                }
            }
        } catch (Throwable unused) {
        }
        return f60360h;
    }

    /* JADX INFO: renamed from: o */
    public static int m72034o(Context context) {
        try {
            String wxAppid = AdSdk.adConfig().getWxAppid();
            if (TextUtils.isEmpty(wxAppid)) {
                return -1;
            }
            Class<?> cls = Class.forName("com.tencent.mm.opensdk.openapi.BaseWXApiImplV10");
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Context.class, String.class, Boolean.TYPE, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return ((Integer) cls.getDeclaredMethod("getWXAppSupportAPI", new Class[0]).invoke(declaredConstructor.newInstance(context, wxAppid, Boolean.TRUE, 2), new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Integer m72014e(Context context) {
        try {
            return Integer.valueOf(((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m72008b(Context context) {
        if (TextUtils.isEmpty(f60354b)) {
            try {
                f60354b = ((Object) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).loadLabel(context.getPackageManager())) + "";
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f60354b;
    }

    /* JADX INFO: renamed from: e */
    public static void m72015e() {
        if (TextUtils.isEmpty(f60373u)) {
            try {
                Configuration configuration = new Configuration();
                Class<?> cls = Class.forName("android.app.ActivityManagerNative");
                Object objInvoke = cls.getMethod("getDefault", new Class[0]).invoke(cls, new Object[0]);
                configuration.updateFrom((Configuration) objInvoke.getClass().getMethod("getConfiguration", new Class[0]).invoke(objInvoke, new Object[0]));
                f60373u = configuration.fontScale + "";
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[Catch: all -> 0x00ce, Exception -> 0x00fe, TRY_LEAVE, TryCatch #14 {Exception -> 0x00fe, all -> 0x00ce, blocks: (B:33:0x0076, B:35:0x0080), top: B:105:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m72016f() throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        int iIntValue;
        if (f60363k == null) {
            String[] strArr = {BiddingConst.ADN_ID.OTHER, BiddingConst.ADN_ID.OTHER, BiddingConst.ADN_ID.OTHER};
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    fileReader = new FileReader("/proc/meminfo");
                    try {
                        bufferedReader = new BufferedReader(fileReader, 8192);
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException unused2) {
                }
                try {
                    strArr[1] = Integer.toString(Math.round(Integer.valueOf(bufferedReader.readLine().split("\\s+")[1]).intValue() / 1024));
                    if (TextUtils.isEmpty(f60343B.f60311j)) {
                        f60343B.f60311j = strArr[1];
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                    fileReader.close();
                } catch (IOException unused4) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused5) {
                        }
                    }
                    if (fileReader != null) {
                        fileReader.close();
                    }
                    int i = 0;
                    if (AdSdk.adConfig().isUseMediation()) {
                    }
                    try {
                        iIntValue += (((Integer) Class.forName("com.meishu.sdk.core.LiveAdSdk").getMethod("getLoadedPlatforms", new Class[0]).invoke(null, new Object[0])).intValue() & 255) << 16;
                    } catch (Exception unused6) {
                    }
                    strArr[2] = Integer.toString(iIntValue);
                    f60363k = TextUtils.join("|", strArr);
                    return f60363k;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused7) {
                        }
                    }
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                            throw th;
                        } catch (IOException unused8) {
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (IOException unused9) {
                fileReader = null;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
            int i2 = 0;
            try {
                if (AdSdk.adConfig().isUseMediation()) {
                    iIntValue = 0;
                } else {
                    iIntValue = AdSdk.getBDVersionName() == null ? 0 : 1;
                    try {
                        try {
                            if (AdSdk.getCSJVersionName() != null) {
                                iIntValue += 2;
                            }
                            if (AdSdk.getGDTVersionName() != null) {
                                iIntValue += 4;
                            }
                            if (AdSdk.getKSVersionName() != null) {
                                iIntValue += 16;
                            }
                            if (AdSdk.getOPPOVersionName() != null) {
                                iIntValue += 32;
                            }
                            if (AdSdk.getMimoVersionName() != null) {
                                iIntValue += 64;
                            }
                            if (AdSdk.getJDVersionName() != null) {
                                iIntValue += 128;
                            }
                            if (AdSdk.getSGMVersionName() != null) {
                                iIntValue += 1024;
                            }
                            if (AdSdk.getHWVersionName() != null) {
                                iIntValue += 4096;
                            }
                        } catch (Exception unused10) {
                            i2 = iIntValue;
                            strArr[2] = Integer.toString(i2);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i2 = iIntValue;
                        strArr[2] = Integer.toString(i2);
                        throw th;
                    }
                }
                iIntValue += (((Integer) Class.forName("com.meishu.sdk.core.LiveAdSdk").getMethod("getLoadedPlatforms", new Class[0]).invoke(null, new Object[0])).intValue() & 255) << 16;
                strArr[2] = Integer.toString(iIntValue);
            } catch (Exception unused11) {
            } catch (Throwable th5) {
                th = th5;
            }
            f60363k = TextUtils.join("|", strArr);
        }
        return f60363k;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m72018g() {
        try {
            if (f60364l == null) {
                switch (Build.MANUFACTURER.toLowerCase()) {
                    case "smartisan":
                        f60364l = m72002a("getprop ro.smartisan.version");
                        break;
                    case "huawei":
                    case "xiaomi":
                        f60364l = m72002a("getprop ro.build.version.incremental");
                        break;
                    case "lemobile":
                        f60364l = m72002a("getprop ro.letv.release.version");
                        break;
                    case "vivo":
                        f60364l = m72002a("getprop ro.vivo.product.version");
                        break;
                    case "oppo":
                        f60364l = m72002a("getprop ro.build.version.ota");
                        break;
                    case "meizu":
                        f60364l = m72002a("getprop ro.build.display.id");
                        break;
                    default:
                        f60364l = m72002a("getprop ro.build.version.release");
                        break;
                }
                if (TextUtils.isEmpty(f60364l)) {
                    f60364l = AdSdk.getSharedPreferences().getString("romVersion", null);
                } else {
                    AdSdk.getSharedPreferences().edit().putString("romVersion", f60364l).apply();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f60364l;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m72033n() {
        String str = Build.FINGERPRINT;
        if (!str.startsWith("generic") && !str.toLowerCase().contains("vbox") && !str.toLowerCase().contains("test-keys")) {
            String str2 = Build.MODEL;
            if (!str2.contains("google_sdk") && !str2.contains("Emulator") && !str2.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !"google_sdk".equals(Build.PRODUCT))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static int m72030m(Context context) {
        int i = f60350I;
        if (i >= 0) {
            return i;
        }
        if (context == null) {
            try {
                context = AdSdk.getContext();
            } catch (Throwable unused) {
                return f60350I;
            }
        }
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            f60350I = context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
        }
        return f60350I;
    }

    /* JADX INFO: renamed from: d */
    public static void m72013d() {
        if (TextUtils.isEmpty(f60374v)) {
            String strM71959a = C16114r.m71956a().m71959a("device_cpuname", (String) null);
            f60374v = strM71959a;
            if (TextUtils.isEmpty(strM71959a)) {
                ExecutorService executorService = C16085h0.f60202a;
                C16085h0.b.f60206a.m71901a(new a());
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m72035o() {
        try {
            if (AdSdk.adConfig() == null || AdSdk.adConfig().customController() == null) {
                return false;
            }
            return !AdSdk.adConfig().customController().isStorageCollectEnable();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m72007b() {
        if (AdSdk.adConfig().isEnableBootId() && TextUtils.isEmpty(f60377y)) {
            try {
                char[] cArr = new char[36];
                if (36 == new FileReader("/proc/sys/kernel/random/boot_id").read(cArr)) {
                    f60377y = String.valueOf(cArr);
                }
            } catch (Exception unused) {
            }
        }
        return f60377y;
    }

    /* JADX INFO: renamed from: h */
    public static String m72020h() {
        if (f60367o == null) {
            f60367o = m72002a("getprop ro.vendor.build.date.utc");
        }
        return f60367o;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m72029l() {
        Boolean bool = f60351J;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            boolean zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            f60351J = Boolean.valueOf(zIsCleartextTrafficPermitted);
            return zIsCleartextTrafficPermitted;
        } catch (Throwable th) {
            th.printStackTrace();
            f60351J = Boolean.TRUE;
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a9 -> B:57:0x00ac). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m72026k() {
        BufferedReader bufferedReader;
        String strTrim;
        if (TextUtils.isEmpty(f60375w)) {
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("stat /data/data").getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                strTrim = null;
                                break;
                            }
                            if (line.startsWith("Modify:")) {
                                strTrim = line.substring(8).trim();
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                th.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (f60375w == null) {
                                }
                                if (!TextUtils.isEmpty(f60375w)) {
                                    f60376x = f60375w.substring(0, 17);
                                }
                                return f60375w;
                            } catch (Throwable th2) {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th3) {
                                        th3.printStackTrace();
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    if (strTrim != null) {
                        String[] strArrSplit = strTrim.split("\\.");
                        String str = strArrSplit[0];
                        String str2 = strArrSplit.length > 1 ? strArrSplit[1].split(TextNode.PADDING_TEXT)[0] : "0";
                        f60375w = (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(str).getTime() / 1000) + "." + str2;
                        AdSdk.getSharedPreferences().edit().putString("update_time", f60375w).apply();
                    }
                    bufferedReader.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
            }
            if (f60375w == null) {
                f60375w = AdSdk.getSharedPreferences().getString("update_time", null);
            }
            try {
                if (!TextUtils.isEmpty(f60375w) && f60375w.length() >= 17) {
                    f60376x = f60375w.substring(0, 17);
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        }
        return f60375w;
    }

    /* JADX INFO: renamed from: i */
    public static String m72023i(Context context) {
        String networkOperator;
        String simOperator;
        if (TextUtils.isEmpty(f60356d)) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                try {
                    simOperator = telephonyManager.getSimOperator();
                    f60356d = simOperator;
                } catch (Exception unused) {
                }
                if (TextUtils.isEmpty(simOperator)) {
                    try {
                        networkOperator = telephonyManager.getNetworkOperator();
                        f60356d = networkOperator;
                    } catch (Exception unused2) {
                    }
                    if (TextUtils.isEmpty(networkOperator)) {
                        f60356d = "";
                    }
                }
                if (!TextUtils.isEmpty(f60356d)) {
                    if (f60356d.length() > 5) {
                        return f60356d.substring(0, 5);
                    }
                    return f60356d;
                }
            } catch (Exception unused3) {
            }
        }
        return f60356d;
    }

    /* JADX INFO: renamed from: j */
    public static void m72025j() {
        try {
            if (!TextUtils.isEmpty(f60371s) || m72035o()) {
                return;
            }
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            if (AdSdk.getContext().getExternalFilesDir(null) != null) {
                f60371s = decimalFormat.format(r1.getTotalSpace() / 1048576);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m72010c() {
        try {
            return String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72004a(Context context, AdType adType) {
        long j;
        String property;
        int i;
        try {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            try {
                PackageManager packageManager = context.getApplicationContext().getPackageManager();
                if (TextUtils.isEmpty(f60353a)) {
                    f60353a = context.getPackageName();
                }
                j = packageManager.getPackageInfo(f60353a, 0).lastUpdateTime;
            } catch (Throwable th) {
                th.printStackTrace();
                j = 0;
            }
            if (j > 0) {
                concurrentHashMap.put("dtc_app_cvit", String.valueOf(j));
            }
            try {
                if (AdSdk.adConfig().enableDebug()) {
                    concurrentHashMap.put("dtc_sdk_debug", "1");
                } else {
                    concurrentHashMap.put("dtc_sdk_debug", "0");
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                try {
                    property = System.getProperty("http.proxyHost");
                    String property2 = System.getProperty("http.proxyPort");
                    if (property2 == null) {
                        property2 = BiddingConst.ADN_ID.OTHER;
                    }
                    i = Integer.parseInt(property2);
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            if (!TextUtils.isEmpty(property) && i != -1) {
                concurrentHashMap.put("dtc_net_proxy", "1");
            } else {
                concurrentHashMap.put("dtc_net_proxy", "0");
            }
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1) {
                    concurrentHashMap.put("dtc_console", "1");
                } else {
                    concurrentHashMap.put("dtc_console", "0");
                }
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
            try {
                concurrentHashMap.put("dtc_app_debug", "0");
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
            try {
                if (m72031m()) {
                    concurrentHashMap.put("dtc_emulator", "1");
                } else {
                    concurrentHashMap.put("dtc_emulator", "0");
                }
            } catch (Throwable th7) {
                th7.printStackTrace();
            }
            if (adType == AdType.FEED_MIX || adType == AdType.FEED_PRE_RENDER) {
                C16069c c16069c = C16069c.a.f60135a;
                if (c16069c.m71837a(context) != null) {
                    concurrentHashMap.put("fel_mtime", c16069c.m71837a(context).getMtime() + "");
                }
            }
            if (TextUtils.isEmpty(f60378z)) {
                String string = AdSdk.getSharedPreferences().getString("install_time", "");
                f60378z = string;
                if (!TextUtils.isEmpty(string)) {
                    f60343B.getClass();
                }
            }
            int iM72034o = m72034o(context);
            if (iM72034o != -1) {
                if (TextUtils.isEmpty(f60343B.f60302a)) {
                    f60343B.f60302a = String.valueOf(iM72034o);
                }
                concurrentHashMap.put("wxapi", String.valueOf(iM72034o));
            }
            concurrentHashMap.put("install_time", f60378z);
            if (AdSdk.adConfig().isUseMediation()) {
                String strM72022i = m72022i();
                if (!TextUtils.isEmpty(strM72022i)) {
                    concurrentHashMap.put("third_party_sdk", strM72022i);
                }
            }
            if (TextUtils.isEmpty(f60353a)) {
                f60353a = context.getPackageName();
            }
            if (!TextUtils.isEmpty(f60353a)) {
                concurrentHashMap.put("app_package", f60353a);
            }
            m72019g(context);
            if (!TextUtils.isEmpty(f60368p)) {
                if (TextUtils.isEmpty(f60343B.f60303b)) {
                    f60343B.f60303b = f60368p;
                }
                concurrentHashMap.put("h5_app_type", f60368p);
            }
            m72008b(context);
            if (!TextUtils.isEmpty(f60354b)) {
                concurrentHashMap.put("app_name", f60354b);
            }
            String wxVersionName = AdSdk.getWxVersionName();
            f60344C = wxVersionName;
            if (!TextUtils.isEmpty(wxVersionName)) {
                concurrentHashMap.put("wx_sdk_name", f60344C);
            }
            if (f60355c == null) {
                try {
                    f60355c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(f60355c)) {
                concurrentHashMap.put("app_ver", f60355c);
            }
            m72012d(context);
            if (!TextUtils.isEmpty(f60369q)) {
                if (TextUtils.isEmpty(f60343B.f60305d)) {
                    f60343B.f60305d = f60369q;
                }
                concurrentHashMap.put("device_appstore_ver", f60369q);
            }
            if (AdSdk.adConfig().customController() != null) {
                if (AdSdk.adConfig().customController().getAndroidId() != null) {
                    f60357e = AdSdk.adConfig().customController().getAndroidId();
                } else if (AdSdk.adConfig().customController().isCanUseAndroidId()) {
                    m72001a(context);
                }
            } else {
                m72001a(context);
            }
            if (!TextUtils.isEmpty(f60357e)) {
                if (TextUtils.isEmpty(f60343B.f60306e)) {
                    f60343B.f60306e = f60357e;
                }
                concurrentHashMap.put("device_adid", f60357e);
            }
            if (!TextUtils.isEmpty(AdSdk.adConfig().userId())) {
                concurrentHashMap.put("user_id", AdSdk.adConfig().userId());
            }
            if (AdSdk.adConfig().customController() == null || AdSdk.adConfig().customController().isCanUseImsi()) {
                f60356d = m72023i(context);
            }
            if (!TextUtils.isEmpty(f60356d)) {
                if (TextUtils.isEmpty(f60343B.f60307f)) {
                    f60343B.f60307f = f60356d;
                }
                concurrentHashMap.put("device_imsi", f60356d);
            }
            m72021h(context);
            if (!TextUtils.isEmpty(f60370r)) {
                if (TextUtils.isEmpty(f60343B.f60308g)) {
                    f60343B.f60308g = f60370r;
                }
                concurrentHashMap.put("device_hmscore", f60370r);
            }
            if (f60358f == null) {
                try {
                    f60358f = context.getResources().getDisplayMetrics();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            DisplayMetrics displayMetrics = f60358f;
            if (displayMetrics != null) {
                concurrentHashMap.put("device_x_width", String.valueOf(displayMetrics.widthPixels));
                concurrentHashMap.put("device_x_height", String.valueOf(f60358f.heightPixels));
            }
            DisplayMetrics displayMetricsM72028l = m72028l(context);
            concurrentHashMap.put("device_ppi", String.valueOf(displayMetricsM72028l.densityDpi));
            concurrentHashMap.put("device_width", String.valueOf(displayMetricsM72028l.widthPixels));
            concurrentHashMap.put("device_height", String.valueOf(displayMetricsM72028l.heightPixels));
            concurrentHashMap.put("device_density", String.valueOf(displayMetricsM72028l.density));
            m72017f(context);
            if (!TextUtils.isEmpty(f60359g)) {
                concurrentHashMap.put("device_type", f60359g);
            }
            if (TextUtils.isEmpty(f60360h)) {
                m72032n(context);
            }
            if (!TextUtils.isEmpty(f60360h)) {
                if (TextUtils.isEmpty(f60343B.f60309h)) {
                    f60343B.f60309h = f60360h;
                }
                concurrentHashMap.put("device_ua", f60360h);
            }
            m72027k(context);
            if (!TextUtils.isEmpty(f60362j)) {
                if (TextUtils.isEmpty(f60343B.f60310i)) {
                    f60343B.f60310i = f60362j;
                }
                concurrentHashMap.put("app_signature", f60362j);
            }
            m72016f();
            if (!TextUtils.isEmpty(f60363k)) {
                concurrentHashMap.put("device_performance", f60363k);
            }
            m72018g();
            if (!TextUtils.isEmpty(f60364l)) {
                if (TextUtils.isEmpty(f60343B.f60312k)) {
                    f60343B.f60312k = f60364l;
                }
                concurrentHashMap.put("device_rom_version", f60364l);
            }
            C16125u1.m71988a();
            if (!TextUtils.isEmpty(f60366n)) {
                concurrentHashMap.put("device_rom_version_vivo", f60366n);
            }
            m72020h();
            if (!TextUtils.isEmpty(f60367o)) {
                if (TextUtils.isEmpty(f60343B.f60313l)) {
                    f60343B.f60313l = f60367o;
                }
                concurrentHashMap.put("device_syscmp_time", f60367o);
            }
            m72025j();
            if (!TextUtils.isEmpty(f60371s)) {
                if (TextUtils.isEmpty(f60343B.f60314m)) {
                    f60343B.f60314m = f60371s;
                }
                concurrentHashMap.put("device_disk_total", f60371s);
            }
            m72013d();
            if (!TextUtils.isEmpty(f60374v)) {
                if (TextUtils.isEmpty(f60343B.f60316o)) {
                    f60343B.f60316o = f60374v;
                }
                concurrentHashMap.put("device_cpu_model", f60374v);
            }
            m72026k();
            if (!TextUtils.isEmpty(f60375w)) {
                if (TextUtils.isEmpty(f60343B.f60317p)) {
                    f60343B.f60317p = f60375w;
                }
                concurrentHashMap.put("device_update_mark", f60375w);
            }
            if (!Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) {
                m72007b();
                if (!TextUtils.isEmpty(f60377y)) {
                    if (TextUtils.isEmpty(f60343B.f60318q)) {
                        f60343B.f60318q = f60377y;
                    }
                    concurrentHashMap.put("device_boot_mark", f60377y);
                }
            }
            String strM72010c = m72010c();
            if (!TextUtils.isEmpty(strM72010c)) {
                concurrentHashMap.put("device_boot_time", strM72010c);
            }
            if (!TextUtils.isEmpty(f60376x)) {
                concurrentHashMap.put("device_sys_update", f60376x);
            }
            PckIdBean pckIdBean = C16115r0.f60267b;
            if (pckIdBean != null) {
                String app_y = pckIdBean.getApp_y();
                String app_n = pckIdBean.getApp_n();
                if (!TextUtils.isEmpty(app_y)) {
                    if (app_y.startsWith(".")) {
                        app_y = app_y.substring(1);
                    }
                    concurrentHashMap.put("app_y", app_y);
                }
                if (!TextUtils.isEmpty(app_n)) {
                    if (app_n.startsWith(".")) {
                        app_n = app_n.substring(1);
                    }
                    concurrentHashMap.put("app_n", app_n);
                }
            }
            f60345D = concurrentHashMap;
            C16114r.m71956a().m71964b("cache_params", new Gson().toJson(concurrentHashMap));
        } catch (Throwable th9) {
            th9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72005a(Map<String, String> map, Context context) {
        try {
            Constructor declaredConstructor = GPSUtils.class.getDeclaredConstructor(Context.class);
            declaredConstructor.setAccessible(true);
            double[] dArr = (double[]) GPSUtils.class.getMethod("getL", new Class[0]).invoke(declaredConstructor.newInstance(context), new Object[0]);
            if (dArr != null) {
                double d = dArr[0];
                double d2 = dArr[1];
                if (d <= 0.0d || d2 <= 0.0d) {
                    return;
                }
                map.put("device_geo_lat", String.valueOf(d));
                map.put("device_geo_lon", String.valueOf(d2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m72001a(Context context) {
        try {
            if (TextUtils.isEmpty(f60357e) && !f60348G) {
                f60348G = true;
                f60357e = Settings.System.getString(context.getContentResolver(), "android_id");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f60357e;
    }

    /* JADX INFO: renamed from: a */
    public static String m72002a(String str) {
        try {
            byte[] bArr = new byte[1024];
            return new String(bArr, 0, Runtime.getRuntime().exec(str).getInputStream().read(bArr), SymbolExpUtil.CHARSET_UTF8).trim();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72006a() {
        String str;
        if (TextUtils.isEmpty(f60342A)) {
            String strM71959a = C16114r.m71956a().m71959a("cpuInfo", (String) null);
            f60342A = strM71959a;
            if (!TextUtils.isEmpty(strM71959a)) {
                str = f60342A;
            } else {
                ExecutorService executorService = C16085h0.f60202a;
                C16085h0.b.f60206a.m71901a(new C16137z0());
                str = f60342A;
            }
        } else {
            str = f60342A;
        }
        return str == null || TextUtils.isEmpty(str) || str.contains("intel") || str.contains("amd");
    }
}
