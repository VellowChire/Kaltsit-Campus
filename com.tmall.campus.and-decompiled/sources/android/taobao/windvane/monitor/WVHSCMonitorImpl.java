package android.taobao.windvane.monitor;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.performance2.WVWPData;
import android.taobao.windvane.extra.performance2.WVWPManager;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.baidu.mobads.sdk.internal.C5761cm;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IAppPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public class WVHSCMonitorImpl implements WVHSCMonitorInterface$WVJsBridgeMonitorInterface, WVHSCMonitorInterface$WVJsErrorMonitorInterface, WVHSCMonitorInterface$WVNetWorkMonitorInterface, WVHSCMonitorInterface$WVWhitePageMonitorInterface, WVHSCMonitorInterface$WVZCacheMonitorInterface, WVHSCMonitorInterface$WVPerformanceMonitorInterface {
    public static String TAG = "WVHSCMonitorImpl";
    public static volatile Pattern URL_FILTER_PATTERN;
    public static AtomicBoolean isWVHSCMonitorEnabled = new AtomicBoolean(false);
    public final String WHITE_PAGE = "WhitePage";
    public final String MTOP_PLUGIN = "MtopPlugin";
    public final String FORMAT_REQUEST = "H5FormatRequest";
    public final String HTTP_RESPONSE = "H5HttpResponse";
    public final String ZCACHE_RESPONSE = "ZCacheResponse";
    public final String WV_PERFORMANCE = "WVPerformance";

    public WVHSCMonitorImpl() {
        try {
            if (isWVHSCMonitorEnabled.compareAndSet(false, true)) {
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("api");
                dimensionSetCreate.addDimension("ret");
                dimensionSetCreate.addDimension("url");
                dimensionSetCreate.addDimension("msg");
                MeasureSet measureSetCreate = MeasureSet.create();
                AppMonitor.register("WindVane", "MtopPlugin", measureSetCreate, dimensionSetCreate);
                DimensionSet dimensionSetCreate2 = DimensionSet.create();
                dimensionSetCreate2.addDimension("pageUrl");
                dimensionSetCreate2.addDimension("method");
                dimensionSetCreate2.addDimension("requestUrl");
                AppMonitor.register("WindVane", "H5FormatRequest", measureSetCreate, dimensionSetCreate2);
                DimensionSet dimensionSetCreate3 = DimensionSet.create();
                dimensionSetCreate3.addDimension("pageUrl");
                dimensionSetCreate3.addDimension("retCode");
                dimensionSetCreate3.addDimension("requestUrl");
                dimensionSetCreate3.addDimension("isHtml");
                AppMonitor.register("WindVane", "H5HttpResponse", measureSetCreate, dimensionSetCreate3);
                DimensionSet dimensionSetCreate4 = DimensionSet.create();
                dimensionSetCreate4.addDimension("pageUrl");
                dimensionSetCreate4.addDimension("isSuccess");
                dimensionSetCreate4.addDimension("requestUrl");
                dimensionSetCreate4.addDimension("mimeType");
                AppMonitor.register("WindVane", "ZCacheResponse", measureSetCreate, dimensionSetCreate4);
                DimensionSet dimensionSetCreate5 = DimensionSet.create();
                dimensionSetCreate5.addDimension("url");
                dimensionSetCreate5.addDimension("Type");
                MeasureSet measureSetCreate2 = MeasureSet.create();
                measureSetCreate2.addMeasure("time");
                AppMonitor.register("WindVane", "WVPerformance", measureSetCreate2, dimensionSetCreate5);
            }
        } catch (Throwable unused) {
            TaoLog.m22i(TAG, "AppMonitor not found");
            isWVHSCMonitorEnabled.set(false);
        }
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVWhitePageMonitorInterface
    public void onOccurWhitePage(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            WVWPData wVWPDataFindDataByUrl = WVWPManager.getInstance().findDataByUrl(str);
            TaoLog.m19e(TAG, "onOccurWhitePage " + str + wVWPDataFindDataByUrl);
            if (WVCommonConfig.commonConfig.hscWhitePageSampleRate < Math.random()) {
                return;
            }
            AppMonitorUtil.commitWPData(str, wVWPDataFindDataByUrl);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVJsErrorMonitorInterface
    public void onOccurJsError(String str, String str2, String str3) {
        if (WVCommonConfig.commonConfig.hscJsErrorSampleRate < Math.random()) {
            return;
        }
        AppMonitorUtil.commitJsError(str, str2, str3);
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVJsBridgeMonitorInterface
    public void onMtopJsBridgeReturn(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || !isWVHSCMonitorEnabled.get() || WVCommonConfig.commonConfig.hscMtopPluginSampleRate < Math.random()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("api", str);
            dimensionValueSetCreate.setValue("ret", str2);
            dimensionValueSetCreate.setValue("url", str4);
            dimensionValueSetCreate.setValue("msg", str3);
            AppMonitor.Stat.commit("WindVane", "MtopPlugin", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "onMtopJsBridgeReturn monitor exception:" + th);
            th.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVNetWorkMonitorInterface
    public void onFormatRequest(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || !isWVHSCMonitorEnabled.get() || WVCommonConfig.commonConfig.hscNetworkSampleRate < Math.random()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pageUrl", str2);
            dimensionValueSetCreate.setValue("method", str3);
            dimensionValueSetCreate.setValue("requestUrl", str);
            AppMonitor.Stat.commit("WindVane", "H5FormatRequest", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "onFormatRequest monitor exception:" + th);
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVNetWorkMonitorInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(String str, String str2, int i, boolean z, @Nullable Map<String, List<String>> map) {
        List<String> list;
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || !isWVHSCMonitorEnabled.get()) {
            return;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.tempEnableFilterResponseReport && i == -202) {
            if (URL_FILTER_PATTERN == null) {
                synchronized (WVHSCMonitorImpl.class) {
                    URL_FILTER_PATTERN = Pattern.compile(wVCommonConfigData.httpRequestUrlFilterPattern);
                }
            }
            if (URL_FILTER_PATTERN != null && !URL_FILTER_PATTERN.matcher(str).find()) {
                return;
            }
        }
        if (!wVCommonConfigData.tempEnableFilterResponseReport || i != 404 || TextUtils.isEmpty(str) || (strArrSplit = str.split("\\?")) == null || strArrSplit.length < 1 || TextUtils.isEmpty(strArrSplit[0]) || !strArrSplit[0].contains("hybird.miniapp.taobao.com")) {
            if (!wVCommonConfigData.enableReportWormhole302 || i != 302 || map == null || (list = map.get("x-wormhole-error")) == null || list.isEmpty() || !TextUtils.equals(list.get(0), C5761cm.f21435b)) {
                Map<String, String> map2 = wVCommonConfigData.hscResponseCodeSampleRate;
                if (map2 != null) {
                    String strValueOf = String.valueOf(i);
                    if (map2.containsKey(strValueOf)) {
                        if (Double.parseDouble(map2.get(strValueOf)) < Math.random()) {
                            return;
                        }
                    } else if (wVCommonConfigData.hscNetworkSampleRate < Math.random()) {
                        return;
                    }
                }
            }
            try {
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                dimensionValueSetCreate.setValue("pageUrl", str2);
                dimensionValueSetCreate.setValue("retCode", i + "");
                dimensionValueSetCreate.setValue("requestUrl", str);
                dimensionValueSetCreate.setValue("isHtml", z ? "true" : "false");
                IAppPreferences appPreferences = ApmManager.getAppPreferences();
                if (appPreferences != null) {
                    String string = appPreferences.getString("lastJumpPageSchemaUrl", "unknown");
                    if (!TextUtils.isEmpty(string)) {
                        dimensionValueSetCreate.setValue("lastJumpPageUrl", string);
                    }
                }
                if (map != null) {
                    map.remove(null);
                    TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                    treeMap.putAll(map);
                    for (String str3 : new ArrayList(Arrays.asList("x-air-trace-id", HttpHeaderConstant.EAGLE_TRACE_ID, "content-md5", "via", "content-type"))) {
                        List list2 = (List) treeMap.get(str3);
                        if (list2 != null && !list2.isEmpty()) {
                            String str4 = (String) list2.get(0);
                            if (!TextUtils.isEmpty(str4)) {
                                dimensionValueSetCreate.setValue(str3, str4);
                            }
                        }
                    }
                }
                AppMonitor.Stat.commit("WindVane", "H5HttpResponse", dimensionValueSetCreate, MeasureValueSet.create());
                TaoLog.m19e(TAG, "onResponse retCode:" + i + " pageUrl:" + str2 + " requestUrl:" + str);
            } catch (Throwable th) {
                TaoLog.m19e(TAG, "onResponse monitor exception:" + th);
                th.printStackTrace();
            }
        }
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVPerformanceMonitorInterface
    public void recordTTI(String str, long j) {
        if (TextUtils.isEmpty(str) || !isWVHSCMonitorEnabled.get()) {
            return;
        }
        TaoLog.m17d(TAG, "recordTTI url:" + str + " useTime=" + j);
        if (WVCommonConfig.commonConfig.hscPerformanceSampleRate < Math.random()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("Type", "TTI");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            AppMonitor.Stat.commit("WindVane", "WVPerformance", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "recordTTI monitor exception:" + th);
            th.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.monitor.WVHSCMonitorInterface$WVPerformanceMonitorInterface
    public void recordFSP(String str, long j) {
        if (TextUtils.isEmpty(str) || !isWVHSCMonitorEnabled.get()) {
            return;
        }
        TaoLog.m17d(TAG, "recordFSP url:" + str + " useTime=" + j);
        if (WVCommonConfig.commonConfig.hscPerformanceSampleRate < Math.random()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("Type", "FSP");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            AppMonitor.Stat.commit("WindVane", "WVPerformance", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "recordFSP monitor exception:" + th);
            th.printStackTrace();
        }
    }
}
