package com.taobao.android.weex_framework.util;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.ut.abtest.UTABTest;
import com.alibaba.ut.abtest.Variation;
import com.alibaba.ut.abtest.VariationSet;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.adapter.IWeexConfigAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexConfigUtil {

    @NonNull
    private volatile Map<String, String> mCurrentConfig;

    @NonNull
    private volatile Map<String, String> mCurrentQkingConfig;

    @NonNull
    private volatile Map<String, String> mCurrentQkingRawConfig;

    @NonNull
    private volatile Map<String, String> mCurrentRawConfig;

    @NonNull
    private volatile Map<String, String> mCurrentWhiteScreenConfig;

    @NonNull
    private volatile Map<String, String> mCurrentWhiteScreenRawConfig;
    private int mDefaultFirstScreenSamePixelsMaxCountThreshold;
    private boolean mEnableEngineReuse;
    private boolean mEnableExtendFont;
    private boolean mEnableFixInputBlur;
    private boolean mEnableLazyLoadFonts;
    private boolean mEnablePrintThrowable;
    private String mEventLogReportUrls;
    private int mExceptionReportSampleRate;
    private String mImageModeWhiteUrlList;
    private int mLongTaskReportSampleRate;
    private int mMonitorReportSampleRate;

    @Nullable
    private final SharedPreferences mSP;
    public static final String[] UNICORN_TRUE_CONFIGS = {"enable-hybrid-plus", "enable-tile-render"};
    public static final String[] UNICORN_FALSE_CONFIGS = {"enable-share-thread", "enable-earlier-ready"};

    public static boolean isInterceptWeexPop() {
        return true;
    }

    public static boolean isInterceptWeexPopDowngrade() {
        return true;
    }

    public static class InstanceHolder {
        static WeexConfigUtil INST = new WeexConfigUtil();

        private InstanceHolder() {
        }
    }

    private static WeexConfigUtil getInstance() {
        return InstanceHolder.INST;
    }

    private WeexConfigUtil() {
        this.mCurrentConfig = new HashMap();
        this.mCurrentRawConfig = new HashMap();
        this.mCurrentWhiteScreenConfig = new HashMap();
        this.mCurrentWhiteScreenRawConfig = new HashMap();
        this.mCurrentQkingConfig = new HashMap();
        this.mCurrentQkingRawConfig = new HashMap();
        WeexTracing.sysTraceBegin("WeexConfigUtilInit");
        Application application = WeexEngineConfig.getApplication();
        if (application != null) {
            this.mSP = application.getSharedPreferences("weex_2_preference", 0);
        } else {
            this.mSP = null;
        }
        IWeexConfigAdapter configAdapter = WeexAdapterFactory.getConfigAdapter();
        configAdapter.registerListener(MUSDKInstance.UNICORN_CONFIG_GROUP, new IWeexConfigAdapter.ConfigListener() { // from class: com.taobao.android.weex_framework.util.WeexConfigUtil.1
            @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter.ConfigListener
            public void onConfigUpdate(Map<String, String> map) {
                WeexConfigUtil.this.updateConfigDefault(map);
            }
        });
        configAdapter.registerListener(MUSDKInstance.UNICORN_WHITE_SCREEN_CONFIG_GROUP, new IWeexConfigAdapter.ConfigListener() { // from class: com.taobao.android.weex_framework.util.WeexConfigUtil.2
            @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter.ConfigListener
            public void onConfigUpdate(Map<String, String> map) {
                WeexConfigUtil.this.updateConfigWhiteScreen(map);
            }
        });
        configAdapter.registerListener("qking_so_ab_config", new IWeexConfigAdapter.ConfigListener() { // from class: com.taobao.android.weex_framework.util.WeexConfigUtil.3
            @Override // com.taobao.android.weex_framework.adapter.IWeexConfigAdapter.ConfigListener
            public void onConfigUpdate(Map<String, String> map) {
                WeexConfigUtil.this.updateConfigQking(map);
            }
        });
        updateConfigDefault(configAdapter.getConfigs(MUSDKInstance.UNICORN_CONFIG_GROUP));
        updateConfigWhiteScreen(configAdapter.getConfigs(MUSDKInstance.UNICORN_WHITE_SCREEN_CONFIG_GROUP));
        updateConfigQking(configAdapter.getConfigs("qking_so_ab_config"));
        WeexTracing.sysTraceEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConfigDefault(Map<String, String> map) {
        synchronized (this) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        this.mCurrentRawConfig = Collections.emptyMap();
                    } else {
                        this.mCurrentRawConfig = Collections.unmodifiableMap(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                this.mCurrentRawConfig = Collections.emptyMap();
            }
            this.mCurrentConfig = updateConfigField(this.mCurrentRawConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConfigWhiteScreen(Map<String, String> map) {
        synchronized (this) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        this.mCurrentWhiteScreenRawConfig = Collections.emptyMap();
                    } else {
                        this.mCurrentWhiteScreenRawConfig = Collections.unmodifiableMap(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                this.mCurrentWhiteScreenRawConfig = Collections.emptyMap();
            }
            this.mCurrentWhiteScreenConfig = updateWhiteScreenConfigFiled(this.mCurrentWhiteScreenRawConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConfigQking(Map<String, String> map) {
        synchronized (this) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        this.mCurrentQkingRawConfig = Collections.emptyMap();
                    } else {
                        this.mCurrentQkingRawConfig = Collections.unmodifiableMap(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                this.mCurrentQkingRawConfig = Collections.emptyMap();
            }
            this.mCurrentQkingConfig = updateQkingConfigFiled(this.mCurrentQkingRawConfig);
        }
    }

    private Map<String, String> updateConfigField(@NonNull Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.mEnablePrintThrowable = readBoolean(map2, map, "enable-print-throwable", false, false);
        this.mEnableEngineReuse = readBoolean(map2, map, "enable-engine-reuse6", true, true);
        this.mEnableFixInputBlur = readBoolean(map2, map, "enable-new-focus-event2", false, false);
        this.mEnableExtendFont = readBoolean(map2, map, "enable-extend-font", true, true);
        this.mEnableLazyLoadFonts = readPersistBoolean(map2, map, "enable-lazy-load-fonts", true);
        this.mMonitorReportSampleRate = readInt(map2, map, "monitor_report_sample_rate", 1000);
        this.mExceptionReportSampleRate = readInt(map2, map, "exception_report_sample_rate", 1);
        this.mLongTaskReportSampleRate = readInt(map2, map, "long_task_report_sample_rate", 10);
        this.mEventLogReportUrls = readString(map2, map, "click-event-log-report", "");
        this.mImageModeWhiteUrlList = readString(map2, map, "image-mode-white-list", "app/mtb/icart/cart");
        return Collections.unmodifiableMap(map2);
    }

    private Map<String, String> updateWhiteScreenConfigFiled(@NonNull Map<String, String> map) {
        HashMap map2 = new HashMap();
        this.mDefaultFirstScreenSamePixelsMaxCountThreshold = readInt(map2, map, "default", 98);
        return Collections.unmodifiableMap(map2);
    }

    private Map<String, String> updateQkingConfigFiled(@NonNull Map<String, String> map) {
        return Collections.unmodifiableMap(new HashMap());
    }

    private boolean readBoolean(Map<String, String> map, Map<String, String> map2, @NonNull String str, boolean z, boolean z2) {
        if (map2.isEmpty()) {
            map.put(str, z2 ? "true" : "false");
            return z2;
        }
        String str2 = map2.get(str);
        if (str2 != null) {
            if ("true".equals(str2)) {
                map.put(str, "true");
                return true;
            }
            if ("false".equals(str2)) {
                map.put(str, "false");
                return false;
            }
        }
        map.put(str, String.valueOf(z));
        return z;
    }

    private boolean readPersistBoolean(Map<String, String> map, Map<String, String> map2, @NonNull String str, boolean z) {
        String str2 = map2.get(str);
        if (str2 != null) {
            if ("true".equals(str2)) {
                map.put(str, "true");
                editSPValue(str, true);
                return true;
            }
            if ("false".equals(str2)) {
                map.put(str, "false");
                editSPValue(str, false);
                return false;
            }
        }
        if (str2 != null) {
            map.put(str, String.valueOf(z));
            editSPValue(str, z);
            return z;
        }
        try {
            SharedPreferences sharedPreferences = this.mSP;
            if (sharedPreferences != null) {
                boolean z2 = sharedPreferences.getBoolean(str, z);
                map.put(str, String.valueOf(z2));
                return z2;
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
        map.put(str, String.valueOf(z));
        return z;
    }

    private void editSPValue(String str, boolean z) {
        try {
            SharedPreferences sharedPreferences = this.mSP;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putBoolean(str, z).apply();
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    private int readInt(Map<String, String> map, Map<String, String> map2, @NonNull String str, int i) {
        String str2 = map2.get(str);
        if (str2 != null) {
            try {
                int i2 = Integer.parseInt(str2);
                map.put(str, str2);
                return i2;
            } catch (NumberFormatException e) {
                MUSLog.m78535w("WeexConfig", "int format error for: " + str, e);
            }
        }
        map.put(str, String.valueOf(i));
        return i;
    }

    private String readString(Map<String, String> map, Map<String, String> map2, @NonNull String str, @NonNull String str2) {
        String str3 = map2.get(str);
        if (str3 != null) {
            map.put(str, str3);
            return str3;
        }
        map.put(str, str2);
        return str2;
    }

    public static boolean getBooleanByKey(@NonNull String str) {
        return TextUtils.equals(getInstance().mCurrentConfig.get(str), "true");
    }

    @Nullable
    public static String getStringByKey(@NonNull String str) {
        return getInstance().mCurrentConfig.get(str);
    }

    public static int getIntByKey(@NonNull String str) {
        String str2 = getInstance().mCurrentConfig.get(str);
        if (str2 == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Nullable
    public static String getWhiteScreenRawStringByKey(@NonNull String str) {
        return getInstance().mCurrentWhiteScreenRawConfig.get(str);
    }

    @Nullable
    public static String getRawStringByKey(@NonNull String str) {
        return getInstance().mCurrentRawConfig.get(str);
    }

    public static String getRawStringByKey(@NonNull String str, String str2, String str3) {
        Map<String, String> map = getInstance().mCurrentRawConfig;
        if (map.isEmpty()) {
            return str3;
        }
        String str4 = map.get(str);
        return str4 == null ? str2 : str4;
    }

    public static boolean getRawBoolSwitch(@NonNull String str, boolean z, boolean z2) {
        Map<String, String> map = getInstance().mCurrentRawConfig;
        if (map.isEmpty()) {
            return z2;
        }
        String str2 = map.get(str);
        if (str2 == null) {
            return z;
        }
        if ("true".equals(str2)) {
            return true;
        }
        if ("false".equals(str2)) {
            return false;
        }
        return z;
    }

    public static boolean enableExtendFont() {
        return getInstance().mEnableExtendFont;
    }

    public static boolean enableSwitchPrintThrowable() {
        return getInstance().mEnablePrintThrowable;
    }

    public static int getMonitorReportSampleRate() {
        return getInstance().mMonitorReportSampleRate;
    }

    public static int getExceptionReportSampleRate() {
        return getInstance().mExceptionReportSampleRate;
    }

    public static int getLongTaskReportSampleRate() {
        return getInstance().mLongTaskReportSampleRate;
    }

    public static boolean enableFixInputBlur() {
        return getInstance().mEnableFixInputBlur;
    }

    public static boolean enableEngineReuse() {
        return getInstance().mEnableEngineReuse;
    }

    public static int getDefaultFirstScreenSamePixelsMaxCountThreshold() {
        return getInstance().mDefaultFirstScreenSamePixelsMaxCountThreshold;
    }

    public static String getEventLogReportUrls() {
        return getInstance().mEventLogReportUrls;
    }

    public static String getImageModeWhiteUrlList() {
        return getInstance().mImageModeWhiteUrlList;
    }

    public static boolean enableLazyLoadFonts() {
        return getInstance().mEnableLazyLoadFonts;
    }

    public static int getFirstScreenSamePixelsMaxCountThreshold(String str) {
        int defaultFirstScreenSamePixelsMaxCountThreshold = getDefaultFirstScreenSamePixelsMaxCountThreshold();
        if (TextUtils.isEmpty(str)) {
            return defaultFirstScreenSamePixelsMaxCountThreshold;
        }
        try {
            String whiteScreenRawStringByKey = getWhiteScreenRawStringByKey(Uri.parse(str).buildUpon().clearQuery().fragment("").scheme("").build().toString().replaceFirst("^(/|://|:/|//)", ""));
            return TextUtils.isEmpty(whiteScreenRawStringByKey) ? defaultFirstScreenSamePixelsMaxCountThreshold : Integer.parseInt(whiteScreenRawStringByKey);
        } catch (Exception e) {
            e.printStackTrace();
            return defaultFirstScreenSamePixelsMaxCountThreshold;
        }
    }

    public static ArrayList<String> getRenderEngineOrangeList(Map<String, Boolean> map) {
        String rawStringByKey;
        String rawStringByKey2;
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : UNICORN_TRUE_CONFIGS) {
            if (map != null && map.get(str) != null) {
                rawStringByKey2 = String.valueOf(map.get(str));
            } else {
                rawStringByKey2 = getRawStringByKey(str);
                if (rawStringByKey2 == null) {
                    rawStringByKey2 = "true";
                }
            }
            arrayList.add("--" + str + "=" + rawStringByKey2);
        }
        for (String str2 : UNICORN_FALSE_CONFIGS) {
            if (map != null && map.get(str2) != null) {
                rawStringByKey = String.valueOf(map.get(str2));
            } else {
                rawStringByKey = getRawStringByKey(str2);
                if (rawStringByKey == null) {
                    rawStringByKey = "false";
                }
            }
            arrayList.add("--" + str2 + "=" + rawStringByKey);
        }
        return arrayList;
    }

    public static String getABTest(String str, String str2) {
        Variation variation;
        try {
            VariationSet variationSetActivate = UTABTest.activate("AB_", str);
            if (variationSetActivate == null || (variation = variationSetActivate.getVariation(str2)) == null) {
                return null;
            }
            return variation.getValueAsString("");
        } catch (Throwable unused) {
            return null;
        }
    }
}
