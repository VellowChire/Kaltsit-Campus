package com.taobao.android.weex_framework;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import com.taobao.android.weex_framework.util.MUSViewUtil;
import com.taobao.android.weex_framework.util.ResourcesUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSEnvironment {
    private static float WXScale = 0.0f;
    private static AccessibilityManager sAccessibilityManager = null;
    public static boolean sPerfEnable = false;
    private static final Map<String, Map<String, Object>> COMMON_CONFIG = new ConcurrentHashMap();
    private static final Map<String, Object> WX_COMMON_CONFIG = new ConcurrentHashMap();
    private static volatile boolean sCommonInit = false;
    private static volatile boolean sWXCommonInit = false;
    private static volatile boolean sDynamicAssets = false;
    public static boolean sTarget30 = false;

    public static boolean isAccessibilityEnabled() {
        if (sAccessibilityManager == null) {
            sAccessibilityManager = (AccessibilityManager) getApplication().getSystemService("accessibility");
        }
        AccessibilityManager accessibilityManager = sAccessibilityManager;
        if (accessibilityManager != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public static boolean enableDynamicAssets() {
        return sDynamicAssets;
    }

    public static void setDynamicAssets(boolean z) {
        sDynamicAssets = z;
    }

    public static Application getApplication() {
        return WeexEngineConfig.application;
    }

    public static boolean isDebuggable() {
        Application application = WeexEngineConfig.application;
        return (application == null || (application.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    @AnyThread
    public static Map<String, Map<String, Object>> getConfig() {
        if (!sCommonInit) {
            synchronized (COMMON_CONFIG) {
                try {
                    if (!sCommonInit) {
                        WeexTracing.sysTraceBegin("WeexInitCommonEnv");
                        initCommonConfig();
                        sCommonInit = true;
                        WeexTracing.sysTraceEnd();
                    }
                } finally {
                }
            }
        }
        return COMMON_CONFIG;
    }

    @AnyThread
    public static Map<String, Object> getWXConfig() {
        if (!sWXCommonInit) {
            synchronized (WX_COMMON_CONFIG) {
                try {
                    if (!sWXCommonInit) {
                        WeexTracing.sysTraceBegin("WeexInitWXEnv");
                        initWXEnvironment();
                        sWXCommonInit = true;
                        WeexTracing.sysTraceEnd();
                    }
                } finally {
                }
            }
        }
        return WX_COMMON_CONFIG;
    }

    @AnyThread
    public static String getWXConfig(String str) {
        Object obj = getWXConfig().get(str);
        return obj == null ? "" : String.valueOf(obj);
    }

    @AnyThread
    public static String getConfig(String str, String str2) {
        Object obj;
        Map<String, Object> map = getConfig().get(str);
        if (map == null || (obj = map.get(str2)) == null) {
            return "";
        }
        return String.valueOf(obj);
    }

    @AnyThread
    public static WeexValueImpl getTypeConfig(String str, String str2) {
        Object obj;
        Map<String, Object> map = getConfig().get(str);
        if (map == null) {
            return WeexValueImpl.ofUndefined();
        }
        if ("userAgent".equals(str2)) {
            obj = getWXConfig().get(str2);
        } else if ("system".equals(str) && "ttid".equals(str2)) {
            obj = getWXConfig().get(str2);
        } else if ("system".equals(str) && "appName".equals(str2)) {
            obj = getWXConfig().get(str2);
        } else {
            obj = map.get(str2);
        }
        if (obj == null) {
            return WeexValueImpl.ofUndefined();
        }
        return WeexValueImpl.convert(obj);
    }

    private static void initWXEnvironment() {
        Application application = WeexEngineConfig.getApplication();
        Map<String, Object> map = WX_COMMON_CONFIG;
        map.put("platform", MUSConfig.ANDROID);
        map.put(MUSConfig.OS_NAME, MUSConfig.ANDROID);
        String str = Build.VERSION.RELEASE;
        map.put("osVersion", str);
        map.put("appVersion", getAppVersion());
        map.put(MUSConfig.WX_VERSION, BuildConfig.VERSION_NAME);
        String str2 = Build.MODEL;
        map.put("deviceModel", str2);
        if (Process.is64Bit()) {
            map.put(MUSConfig.DEVICE_CPU_ARCH, MUSConfig.BIT_64);
        } else {
            map.put(MUSConfig.DEVICE_CPU_ARCH, MUSConfig.BIT_32);
        }
        int screenWidth = MUSViewUtil.getScreenWidth(application);
        map.put("deviceWidth", Float.valueOf(MUSSizeUtil.px2dipf(application, screenWidth)));
        map.put("deviceHeight", Float.valueOf(MUSSizeUtil.px2dipf(application, MUSViewUtil.getScreenHeight(application))));
        float f = screenWidth;
        map.put("devicePixelRatio", Double.valueOf(Math.round(((double) (f / ResourcesUtil.pxToDip(application, f))) * 100.0d) * 0.01d));
        map.put("scale", Float.valueOf(application.getResources().getDisplayMetrics().density));
        float fPxToDip = ResourcesUtil.pxToDip(application, MUSViewUtil.getStatusBarHeight(application));
        map.put(MUSConfig.NAV_BAR_HEIGHT, Float.valueOf(ResourcesUtil.pxToDip(application, MUSViewUtil.getNavigationBarHeight(application))));
        map.put("statusBarHeight", Float.valueOf(fPxToDip));
        map.put(MUSConfig.STATUS_BAR_HEIGHT_DP, Float.valueOf(fPxToDip));
        map.putAll(WeexEngineConfig.wxEnvironment);
        String str3 = String.format(MUSConfig.WX_USER_AGENT_FORMAT, str2, MUSConfig.ANDROID, BuildConfig.VERSION_NAME, str, application.getPackageName(), getAppVersion());
        if (WeexEngineConfig.extendWXUserAgent != null) {
            str3 = str3 + TextNode.PADDING_TEXT + WeexEngineConfig.extendWXUserAgent;
        }
        map.put("userAgent", str3);
    }

    private static void initCommonConfig() {
        Application application = WeexEngineConfig.getApplication();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("platform", MUSConfig.ANDROID);
        String str = Build.VERSION.RELEASE;
        concurrentHashMap.put("osVersion", str);
        concurrentHashMap.put(MUSConfig.OS_BUILD_VERSION, Build.VERSION.INCREMENTAL);
        String str2 = Build.MODEL;
        concurrentHashMap.put("deviceModel", str2);
        concurrentHashMap.put("deviceWidth", Float.valueOf(MUSSizeUtil.px2dipf(application, MUSViewUtil.getScreenWidth(application))));
        concurrentHashMap.put("deviceHeight", Float.valueOf(MUSSizeUtil.px2dipf(application, MUSViewUtil.getScreenHeight(application))));
        float screenWidth = MUSViewUtil.getScreenWidth(application);
        concurrentHashMap.put("devicePixelRatio", Double.valueOf(Math.round(((double) (screenWidth / ResourcesUtil.pxToDip(application, screenWidth))) * 100.0d) * 0.01d));
        concurrentHashMap.put("statusBarHeight", Integer.valueOf(MUSViewUtil.getStatusBarHeight(application)));
        concurrentHashMap.put(MUSConfig.STATUS_BAR_HEIGHT_DP, Float.valueOf(ResourcesUtil.pxToDip(application, MUSViewUtil.getStatusBarHeight(application))));
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        concurrentHashMap2.put(MUSConfig.MUS_VERSION, BuildConfig.VERSION_NAME);
        concurrentHashMap2.put(MUSConfig.MUS_GIT_TAG, BuildConfig.GIT_HASH_NAME);
        concurrentHashMap2.put(MUSConfig.MUS_API_LEVEL, "10");
        concurrentHashMap2.put("debug", WeexEngineConfig.isDebug ? "1" : "0");
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        concurrentHashMap3.put("appName", application.getPackageName());
        concurrentHashMap3.put("appVersion", getAppVersion());
        Map<String, Map<String, Object>> map = COMMON_CONFIG;
        map.put("system", concurrentHashMap);
        map.put("sdk", concurrentHashMap2);
        map.put("app", concurrentHashMap3);
        concurrentHashMap.putAll(WeexEngineConfig.systemEnvironment);
        concurrentHashMap2.putAll(WeexEngineConfig.sdkEnvironment);
        concurrentHashMap3.putAll(WeexEngineConfig.appEnvironment);
        String str3 = String.format(MUSConfig.USER_AGENT_FORMAT, BuildConfig.VERSION_NAME, MUSConfig.ANDROID, str, str2, application.getPackageName(), getAppVersion());
        if (WeexEngineConfig.extendMUSUserAgent != null) {
            str3 = str3 + TextNode.PADDING_TEXT + WeexEngineConfig.extendMUSUserAgent;
        }
        concurrentHashMap.put("userAgent", str3);
    }

    public static boolean isLayoutDirectionRTL() {
        return WeexEngineConfig.getApplication().getApplicationContext().getResources().getBoolean(C20422R.bool.mus_is_right_to_left);
    }

    public static String getAppVersion() {
        try {
            Application application = WeexEngineConfig.getApplication();
            return application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName;
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return "";
        }
    }

    public static float getWXScale() {
        if (WXScale == 0.0f) {
            WXScale = WeexEngineConfig.getApplication().getResources().getDisplayMetrics().density;
        }
        return WXScale;
    }
}
