package com.alibaba.android.umbrella.trace;

import android.text.TextUtils;
import com.alibaba.android.umbrella.utils.KVConfigItem;
import com.alibaba.android.umbrella.utils.converter.StringListConfigConverter;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UmbrellaSimple {
    public static HashMap<String, Double> sSampleRating = new HashMap<>();
    public static HashMap<String, Double> sFailSampleRating = new HashMap<>();
    public static HashMap<String, Double> sPerformanceSampleRating = new HashMap<>();
    public static boolean sForceCloseSuccess = false;
    public static boolean sForceCloseFailure = false;
    public static boolean sForceClosePerformancePoint = false;
    public static boolean sForceClosePerformancePage = false;
    public static boolean sOpenCrashReport = true;
    public static boolean sOpenGrayReport = true;
    public static boolean sIsGrayVersion = false;
    public static final KVConfigItem<List<String>> sUMUniformErrorReport = new KVConfigItem<>("umbrella_trace", "UMUniformErrorReport", "taobao.buy,buy", new StringListConfigConverter());

    public static boolean isGrayVersion() {
        return false;
    }

    static {
        init();
    }

    public static boolean getSampleResult(UmbrellaInfo umbrellaInfo) {
        if (umbrellaInfo != null && !TextUtils.isEmpty(umbrellaInfo.mainBizName) && !TextUtils.isEmpty(umbrellaInfo.tagId)) {
            if (getOrangeSampleRating(umbrellaInfo.mainBizName + '_' + umbrellaInfo.tagId) > Math.random()) {
                return true;
            }
        }
        return false;
    }

    public static boolean getFailSampleResult(UmbrellaInfo umbrellaInfo, String str) {
        if (umbrellaInfo != null && !TextUtils.isEmpty(umbrellaInfo.mainBizName) && !TextUtils.isEmpty(str)) {
            if (getOrangeFailSampleRating(umbrellaInfo.mainBizName + '_' + str) > Math.random()) {
                return true;
            }
        }
        return false;
    }

    public static boolean getPerformanceSampleResult(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (getPerformanceOrangeSampleRating("Performance_" + str + "_" + str2) > Math.random()) {
                return true;
            }
        }
        return false;
    }

    public static boolean getPerformancePageSampleResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Performance_Page_Load_");
        sb.append(str);
        return getPerformanceOrangeSampleRating(sb.toString()) > Math.random();
    }

    public static boolean isForceCloseSuccess() {
        return sForceCloseSuccess;
    }

    public static boolean isForceCloseFailure() {
        return sForceCloseFailure;
    }

    public static boolean isOpenGrayReport() {
        return sOpenGrayReport;
    }

    public static boolean getIsGrayVersion() {
        return sIsGrayVersion;
    }

    public static boolean isForceClosePerformancePoint() {
        return sForceClosePerformancePoint;
    }

    public static boolean isForceClosePerformancePage() {
        return sForceClosePerformancePage;
    }

    public static boolean getForceCloseOrange(String str) {
        return !TextUtils.isEmpty(str) && "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", str, "false"));
    }

    public static boolean getOpenCrashReport() {
        return "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isPointReportToCrash", "true"));
    }

    public static boolean getOpenGrayReport() {
        return "true".equals(OrangeConfig.getInstance().getConfig("umbrella_trace", "isGrayReport", "true"));
    }

    public static double getOrangeSampleRating(String str) {
        if (TextUtils.isEmpty(str)) {
            return 5.0E-5d;
        }
        Double d = sSampleRating.get(str);
        if (d != null) {
            return d.doubleValue();
        }
        try {
            double d2 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(5.0E-5d)));
            sSampleRating.put(str, Double.valueOf(d2));
            return d2;
        } catch (NumberFormatException unused) {
            sSampleRating.put(str, Double.valueOf(5.0E-5d));
            return 5.0E-5d;
        }
    }

    public static double getOrangeFailSampleRating(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1.0d;
        }
        Double d = sFailSampleRating.get(str);
        if (d != null) {
            return d.doubleValue();
        }
        try {
            double d2 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(1.0d)));
            sFailSampleRating.put(str, Double.valueOf(d2));
            return d2;
        } catch (NumberFormatException unused) {
            sFailSampleRating.put(str, Double.valueOf(1.0d));
            return 1.0d;
        }
    }

    public static double getPerformanceOrangeSampleRating(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.001d;
        }
        Double d = sPerformanceSampleRating.get(str);
        if (d != null) {
            return d.doubleValue();
        }
        try {
            double d2 = Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str, String.valueOf(0.001d)));
            sPerformanceSampleRating.put(str, Double.valueOf(d2));
            return d2;
        } catch (NumberFormatException unused) {
            sPerformanceSampleRating.put(str, Double.valueOf(0.001d));
            return 0.001d;
        }
    }

    public static void init() {
        sForceCloseSuccess = getForceCloseOrange("ForceCloseSuccess");
        sForceCloseFailure = getForceCloseOrange("ForceCloseFailure");
        sOpenCrashReport = getOpenCrashReport();
        sForceClosePerformancePoint = getForceCloseOrange("ForceClosePerformancePoint");
        sForceClosePerformancePage = getForceCloseOrange("ForceClosePerformancePage");
        sOpenGrayReport = getOpenGrayReport();
        sIsGrayVersion = isGrayVersion();
        sUMUniformErrorReport.refreshValue();
        OrangeConfig.getInstance().registerListener(new String[]{"umbrella_trace"}, new OrangeConfigListenerV1() { // from class: com.alibaba.android.umbrella.trace.UmbrellaSimple.1
            @Override // com.taobao.orange.OrangeConfigListenerV1
            public void onConfigUpdate(String str, boolean z) {
                if ("umbrella_trace".equals(str)) {
                    for (String str2 : UmbrellaSimple.sSampleRating.keySet()) {
                        try {
                            UmbrellaSimple.sSampleRating.put(str2, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str2, String.valueOf(5.0E-5d)))));
                        } catch (NumberFormatException unused) {
                            UmbrellaSimple.sSampleRating.put(str2, Double.valueOf(5.0E-5d));
                        }
                    }
                    for (String str3 : UmbrellaSimple.sFailSampleRating.keySet()) {
                        try {
                            UmbrellaSimple.sFailSampleRating.put(str3, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str3, String.valueOf(1.0d)))));
                        } catch (NumberFormatException unused2) {
                            UmbrellaSimple.sFailSampleRating.put(str3, Double.valueOf(1.0d));
                        }
                    }
                    for (String str4 : UmbrellaSimple.sPerformanceSampleRating.keySet()) {
                        try {
                            UmbrellaSimple.sFailSampleRating.put(str4, Double.valueOf(Double.parseDouble(OrangeConfig.getInstance().getConfig("umbrella_trace", str4, String.valueOf(0.001d)))));
                        } catch (NumberFormatException unused3) {
                            UmbrellaSimple.sFailSampleRating.put(str4, Double.valueOf(0.001d));
                        }
                    }
                    boolean unused4 = UmbrellaSimple.sForceCloseSuccess = UmbrellaSimple.getForceCloseOrange("ForceCloseSuccess");
                    boolean unused5 = UmbrellaSimple.sForceCloseFailure = UmbrellaSimple.getForceCloseOrange("ForceCloseFailure");
                    boolean unused6 = UmbrellaSimple.sForceClosePerformancePoint = UmbrellaSimple.getForceCloseOrange("ForceClosePerformancePoint");
                    boolean unused7 = UmbrellaSimple.sForceClosePerformancePage = UmbrellaSimple.getForceCloseOrange("ForceClosePerformancePage");
                    boolean unused8 = UmbrellaSimple.sOpenCrashReport = UmbrellaSimple.getOpenCrashReport();
                    boolean unused9 = UmbrellaSimple.sOpenGrayReport = UmbrellaSimple.getOpenGrayReport();
                    UmbrellaSimple.sUMUniformErrorReport.refreshValue();
                }
            }
        });
    }
}
