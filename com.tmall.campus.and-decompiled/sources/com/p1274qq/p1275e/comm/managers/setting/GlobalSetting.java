package com.p1274qq.p1275e.comm.managers.setting;

import android.text.TextUtils;
import com.p1274qq.p1275e.comm.util.GDTLogger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class GlobalSetting {
    public static final String ADMOB_SDK_WRAPPER = "ADMOB";
    public static final String AGREE_PRIVACY_KEY = "agree_privacy";
    public static final String AGREE_READ_AAID = "allow_read_aaid";
    public static final String APPLOVIN_SDK_WRAPPER = "APPLOVIN";
    public static final String BD_SDK_WRAPPER = "BD";
    public static final String CCPA = "ccpa";
    public static final String CONV_OPTIMIZE_KEY = "conv_opt_info";
    public static final String COPPA = "coppa";
    public static final String CUSTOM_INFO_KEY = "custom_info";
    public static final String DARK_MODE_KEY = "dark_mode_info";
    public static final String FACEBOOK_SDK_WRAPPER = "FACEBOOK";
    public static final String GDPR = "gdpr";
    public static final String KS_SDK_WRAPPER = "KS";
    public static final String NATIVE_EXPRESS_AD = "4";
    public static final String NATIVE_UNIFIED_AD = "6";
    public static final String OVERSEA_PRIVACY_INFO = "oversea_privacy_info";
    public static final String PAG_SDK_WRAPPER = "PAG";
    public static final String REWARD_VIDEO_AD = "5";
    public static final String SPLASH_AD = "3";
    public static final String TT_SDK_WRAPPER = "TT";
    public static final String UNIFIED_BANNER_AD = "7";
    public static final String UNIFIED_INTERSTITIAL_FS_AD = "9";
    public static final String UNIFIED_INTERSTITIAL_HS_AD = "8";

    /* JADX INFO: renamed from: a */
    public static volatile Integer f64847a = null;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f64848b = false;

    /* JADX INFO: renamed from: c */
    public static volatile boolean f64849c = true;

    /* JADX INFO: renamed from: d */
    public static volatile Integer f64850d;

    /* JADX INFO: renamed from: e */
    public static volatile Boolean f64851e;

    /* JADX INFO: renamed from: f */
    public static volatile Boolean f64852f;

    /* JADX INFO: renamed from: g */
    public static volatile Boolean f64853g;

    /* JADX INFO: renamed from: h */
    public static volatile Map<String, String> f64854h = new HashMap();

    /* JADX INFO: renamed from: i */
    public static volatile Map<String, String> f64855i = new HashMap();

    /* JADX INFO: renamed from: j */
    public static final Map<String, String> f64856j = new HashMap();

    /* JADX INFO: renamed from: k */
    public static final JSONObject f64857k = new JSONObject();

    /* JADX INFO: renamed from: l */
    public static volatile String f64858l = null;

    /* JADX INFO: renamed from: m */
    public static volatile String f64859m = null;

    /* JADX INFO: renamed from: n */
    public static volatile String f64860n = null;

    /* JADX INFO: renamed from: o */
    public static volatile String f64861o = null;

    /* JADX INFO: renamed from: p */
    public static volatile String f64862p = null;

    public static Boolean getAgreeReadAndroidId() {
        return f64853g;
    }

    public static Boolean getAgreeReadDeviceId() {
        return f64852f;
    }

    public static Integer getChannel() {
        return f64847a;
    }

    public static String getCustomADActivityClassName() {
        return f64858l;
    }

    public static String getCustomLandscapeActivityClassName() {
        return f64861o;
    }

    public static String getCustomPortraitActivityClassName() {
        return f64859m;
    }

    public static String getCustomRewardvideoLandscapeActivityClassName() {
        return f64862p;
    }

    public static String getCustomRewardvideoPortraitActivityClassName() {
        return f64860n;
    }

    public static Map<String, String> getExtraUserData() {
        return Collections.unmodifiableMap(f64854h);
    }

    public static Integer getPersonalizedState() {
        return f64850d;
    }

    public static Map<String, String> getPreloadAdapterMaps() {
        return f64856j;
    }

    public static JSONObject getSettings() {
        return f64857k;
    }

    public static boolean isAgreePrivacyStrategy() {
        return f64851e == null || f64851e.booleanValue();
    }

    public static boolean isAgreeReadAndroidId() {
        if (f64853g == null) {
            return true;
        }
        return f64853g.booleanValue();
    }

    public static boolean isAgreeReadDeviceId() {
        if (f64852f == null) {
            return true;
        }
        return f64852f.booleanValue();
    }

    public static boolean isEnableMediationTool() {
        return f64848b;
    }

    public static boolean isEnableVideoDownloadingCache() {
        return f64849c;
    }

    public static void setAgreePrivacyStrategy(boolean z) {
        if (f64851e == null) {
            f64851e = Boolean.valueOf(z);
        }
    }

    @Deprecated
    public static void setAgreeReadAndroidId(boolean z) {
        f64853g = Boolean.valueOf(z);
    }

    @Deprecated
    public static void setAgreeReadDeviceId(boolean z) {
        f64852f = Boolean.valueOf(z);
    }

    public static void setAgreeReadPrivacyInfo(Map<String, Boolean> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            f64857k.putOpt(AGREE_PRIVACY_KEY, new JSONObject((Map<?, ?>) map));
        } catch (Exception e) {
            GDTLogger.m76282e("setAgreeReadPrivacyInfo错误：" + e.toString());
        }
    }

    public static void setChannel(int i) {
        if (f64847a == null) {
            f64847a = Integer.valueOf(i);
        }
    }

    public static void setConvOptimizeInfo(Map<String, Boolean> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            f64857k.putOpt(CONV_OPTIMIZE_KEY, new JSONObject((Map<?, ?>) map));
        } catch (Exception e) {
            GDTLogger.m76282e("setConvOptimizeInfo错误：" + e.toString());
        }
    }

    public static void setCustomADActivityClassName(String str) {
        f64858l = str;
    }

    public static void setCustomInfo(Map<String, Map<String, String>> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            f64857k.putOpt(CUSTOM_INFO_KEY, new JSONObject((Map<?, ?>) map));
        } catch (Exception e) {
            GDTLogger.m76282e("setCustomInfo：" + e);
        }
    }

    public static void setCustomLandscapeActivityClassName(String str) {
        f64861o = str;
    }

    public static void setCustomPortraitActivityClassName(String str) {
        f64859m = str;
    }

    public static void setCustomRewardvideoLandscapeActivityClassName(String str) {
        f64862p = str;
    }

    public static void setCustomRewardvideoPortraitActivityClassName(String str) {
        f64860n = str;
    }

    public static void setEnableCollectAppInstallStatus(boolean z) {
        try {
            f64857k.putOpt("ecais", Boolean.valueOf(z));
        } catch (JSONException unused) {
        }
    }

    public static void setEnableMediationTool(boolean z) {
        f64848b = z;
    }

    public static void setEnableVideoDownloadingCache(boolean z) {
        f64849c = z;
    }

    public static void setExtraUserData(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue())) {
                GDTLogger.m76282e("参数key和value不能为空！");
                return;
            }
        }
        f64854h = map;
    }

    public static void setMediaExtData(Map<String, String> map, boolean z) {
        if (map == null) {
            return;
        }
        if (z) {
            f64855i = new HashMap();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                f64855i.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            f64857k.putOpt("media_ext", new JSONObject((Map<?, ?>) f64855i));
        } catch (JSONException unused) {
            GDTLogger.m76282e("setMediaExtData失败，请检查");
        }
    }

    public static void setPersonalizedState(int i) {
        f64850d = Integer.valueOf(i);
    }

    public static void setPreloadAdapters(Map<String, String> map) {
        if (map == null) {
            return;
        }
        f64856j.putAll(map);
    }
}
