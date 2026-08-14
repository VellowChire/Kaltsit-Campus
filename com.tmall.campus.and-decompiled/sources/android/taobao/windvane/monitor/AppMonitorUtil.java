package android.taobao.windvane.monitor;

import android.net.Uri;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.performance2.WVWPData;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.anythink.core.p215e.C5273l;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.android.nav.Nav;
import com.taobao.android.weex_framework.util.AtomString;
import com.vivo.push.PushClientConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class AppMonitorUtil {
    public static AtomicBoolean isAppMonitorEnabled = new AtomicBoolean(false);
    public static int coreTypeCount = 0;

    public static Measure createMeasuerWithRange(String str, double d, double d2) {
        Measure measure = new Measure(str);
        measure.setRange(Double.valueOf(d), Double.valueOf(d2));
        return measure;
    }

    public static void init() {
        try {
            if (isAppMonitorEnabled.compareAndSet(false, true)) {
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("url");
                dimensionSetCreate.addDimension("version");
                dimensionSetCreate.addDimension("bizcode");
                dimensionSetCreate.addDimension("result");
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure(createMeasuerWithRange("score", 0.0d, 100.0d));
                AppMonitor.register("WindVane", "WebPerformanceCheck", measureSetCreate, dimensionSetCreate);
                DimensionSet dimensionSetCreate2 = DimensionSet.create();
                dimensionSetCreate2.addDimension(PushClientConstants.TAG_PKG_NAME);
                MeasureSet measureSetCreate2 = MeasureSet.create();
                measureSetCreate2.addMeasure(createMeasuerWithRange("time", 0.0d, 4.32E7d));
                AppMonitor.register("WindVane", "PackageVisitStart", measureSetCreate2, dimensionSetCreate2);
                DimensionSet dimensionSetCreate3 = DimensionSet.create();
                dimensionSetCreate3.addDimension("url");
                MeasureSet measureSetCreate3 = MeasureSet.create();
                measureSetCreate3.addMeasure(createMeasuerWithRange("time", 0.0d, 1800000.0d));
                AppMonitor.register("WindVane", "WebViewStart", measureSetCreate3, dimensionSetCreate3);
                DimensionSet dimensionSetCreate4 = DimensionSet.create();
                dimensionSetCreate4.addDimension("name");
                dimensionSetCreate4.addDimension("from");
                dimensionSetCreate4.addDimension("isSuccess");
                MeasureSet measureSetCreate4 = MeasureSet.create();
                measureSetCreate4.addMeasure(createMeasuerWithRange(C5273l.a.f18687ac, 0.0d, 600000.0d));
                measureSetCreate4.addMeasure(createMeasuerWithRange("updateCount", 0.0d, 1000.0d));
                AppMonitor.register("WindVane", "Config", measureSetCreate4, dimensionSetCreate4);
                DimensionSet dimensionSetCreate5 = DimensionSet.create();
                dimensionSetCreate5.addDimension("url");
                dimensionSetCreate5.addDimension("isHTML");
                dimensionSetCreate5.addDimension("statusCode");
                dimensionSetCreate5.addDimension(Nav.KExtraReferrer);
                dimensionSetCreate5.addDimension("bizCode");
                AppMonitor.register("WindVane", "StatusCode", MeasureSet.create(), dimensionSetCreate5);
                DimensionSet dimensionSetCreate6 = DimensionSet.create();
                dimensionSetCreate6.addDimension("name");
                dimensionSetCreate6.addDimension("ret");
                dimensionSetCreate6.addDimension("msg");
                dimensionSetCreate6.addDimension("url");
                AppMonitor.register("WindVane", "JSBridgeReturn", MeasureSet.create(), dimensionSetCreate6);
                MeasureSet measureSetCreate5 = MeasureSet.create();
                measureSetCreate5.addMeasure("tbInitTime");
                measureSetCreate5.addMeasure("wvInitTime");
                AppMonitor.register("WindVane", "WVInitTime", measureSetCreate5);
                MeasureSet measureSetCreate6 = MeasureSet.create();
                measureSetCreate6.addMeasure("zcacheDownLoadTime");
                measureSetCreate6.addMeasure("zcacheTaskTime");
                measureSetCreate6.addMeasure(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME);
                DimensionSet dimensionSetCreate7 = DimensionSet.create();
                dimensionSetCreate7.addDimension("appName");
                dimensionSetCreate7.addDimension("msg");
                dimensionSetCreate7.addDimension("isSuccess");
                AppMonitor.register("ZCache", "ZCacheDownLoadTime", measureSetCreate6, dimensionSetCreate7);
                DimensionSet dimensionSetCreate8 = DimensionSet.create();
                dimensionSetCreate8.addDimension("type");
                AppMonitor.register("WindVane", "WebViewWrapType", MeasureSet.create(), dimensionSetCreate8);
                DimensionSet dimensionSetCreate9 = DimensionSet.create();
                dimensionSetCreate9.addDimension("fromType");
                MeasureSet measureSetCreate7 = MeasureSet.create();
                measureSetCreate7.addMeasure("initTime");
                AppMonitor.register("WindVane", "CoreInitTime", measureSetCreate7, dimensionSetCreate9);
                DimensionSet dimensionSetCreate10 = DimensionSet.create();
                dimensionSetCreate10.addDimension("fromType");
                dimensionSetCreate10.addDimension("coreType");
                dimensionSetCreate10.addDimension("version");
                dimensionSetCreate10.addDimension("url");
                AppMonitor.register("WindVane", "CoreTypeByPV", MeasureSet.create(), dimensionSetCreate10);
                DimensionSet dimensionSetCreate11 = DimensionSet.create();
                dimensionSetCreate11.addDimension("url");
                dimensionSetCreate11.addDimension("web_init_mode");
                dimensionSetCreate11.addDimension("web_succ_mode");
                dimensionSetCreate11.addDimension(AtomString.ATOM_EXT_background);
                AppMonitor.register("WindVane", "MultiProcess", MeasureSet.create(), dimensionSetCreate11);
                DimensionSet dimensionSetCreate12 = DimensionSet.create();
                dimensionSetCreate12.addDimension("web_init_mode");
                dimensionSetCreate12.addDimension("web_succ_mode");
                dimensionSetCreate12.addDimension("web_succ_reason");
                dimensionSetCreate12.addDimension("gpu_succ_mode");
                dimensionSetCreate12.addDimension("gpu_succ_mode");
                dimensionSetCreate12.addDimension("gpu_succ_reason");
                AppMonitor.register("WindVane", "MultiProcessByPV", MeasureSet.create(), dimensionSetCreate11);
                DimensionSet dimensionSetCreate13 = DimensionSet.create();
                dimensionSetCreate13.addDimension("url");
                AppMonitor.register("WindVane", "UseWebGl", MeasureSet.create(), dimensionSetCreate13);
                DimensionSet dimensionSetCreate14 = DimensionSet.create();
                dimensionSetCreate14.addDimension("uc_bkpg");
                dimensionSetCreate14.addDimension("page_current_status");
                dimensionSetCreate14.addDimension("init_render_mode");
                dimensionSetCreate14.addDimension("init_gpu_mode");
                dimensionSetCreate14.addDimension("real_render_mode");
                dimensionSetCreate14.addDimension("real_gpu_mode");
                dimensionSetCreate14.addDimension("progress");
                dimensionSetCreate14.addDimension("url");
                dimensionSetCreate14.addDimension("probable_reason");
                dimensionSetCreate14.addDimension("html_error");
                dimensionSetCreate14.addDimension("js_error");
                dimensionSetCreate14.addDimension("js_error_stack");
                MeasureSet measureSetCreate8 = MeasureSet.create();
                measureSetCreate8.addMeasure("t2");
                measureSetCreate8.addMeasure("loadurl");
                AppMonitor.register("WindVane", "WhitePageData", measureSetCreate8, dimensionSetCreate14);
                DimensionSet dimensionSetCreate15 = DimensionSet.create();
                dimensionSetCreate15.addDimension("pageUrl");
                dimensionSetCreate15.addDimension("crashInfo");
                dimensionSetCreate15.addDimension("params");
                dimensionSetCreate15.addDimension("invokeMethod");
                AppMonitor.register("WindVane", "ParamParseError", MeasureSet.create(), dimensionSetCreate15);
                DimensionSet dimensionSetCreate16 = DimensionSet.create();
                dimensionSetCreate16.addDimension("url");
                dimensionSetCreate16.addDimension("via");
                dimensionSetCreate16.addDimension(PushClientConstants.TAG_PKG_NAME);
                dimensionSetCreate16.addDimension("pkgVersion");
                dimensionSetCreate16.addDimension("pkgSeq");
                dimensionSetCreate16.addDimension("fromType");
                dimensionSetCreate16.addDimension("protocolType");
                dimensionSetCreate16.addDimension("hasInit");
                dimensionSetCreate16.addDimension("isFinished");
                dimensionSetCreate16.addDimension("statusCode");
                dimensionSetCreate16.addDimension("verifyError");
                dimensionSetCreate16.addDimension("inMainProcess");
                MeasureSet measureSetCreate9 = MeasureSet.create();
                measureSetCreate9.addMeasure(createMeasuerWithRange("verifyResTime", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("verifyTime", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("verifyCacheSize", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("allVerifyTime", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("initTime", 0.0d, 60000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange(LiveConfigKey.TCP, 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("ssl", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("firstByte", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("domLoad", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("pageLoad", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("c", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("dc", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("dcl", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("dl", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange(BaseMonitor.COUNT_POINT_DNS, 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("lee", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("les", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange(HiAnalyticsConstant.Direction.REQUEST, 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("rpe", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("rps", 0.0d, 600000.0d));
                measureSetCreate9.addMeasure(createMeasuerWithRange("scs", 0.0d, 600000.0d));
                AppMonitor.register("WindVane", "H5", measureSetCreate9, dimensionSetCreate16);
                AppMonitor.register("WindVane", "H5_2", measureSetCreate9, dimensionSetCreate16);
                AppMonitor.register("WindVane", "H5_3", measureSetCreate9, dimensionSetCreate16);
                AppMonitor.register("WindVane", "H5_4", measureSetCreate9, dimensionSetCreate16);
                AppMonitor.register("WindVane", "H5_5", measureSetCreate9, dimensionSetCreate16);
                DimensionSet dimensionSetCreate17 = DimensionSet.create();
                dimensionSetCreate17.addDimension("type");
                dimensionSetCreate17.addDimension("url");
                MeasureSet measureSetCreate10 = MeasureSet.create();
                measureSetCreate10.addMeasure(createMeasuerWithRange("time", 0.0d, 1800000.0d));
                AppMonitor.register("WindVane", "preloadMainHtml", measureSetCreate10, dimensionSetCreate17);
                DimensionSet dimensionSetCreate18 = DimensionSet.create();
                dimensionSetCreate10.addDimension("webUrl");
                dimensionSetCreate10.addDimension("url");
                dimensionSetCreate10.addDimension("externalKey");
                dimensionSetCreate10.addDimension("method");
                dimensionSetCreate10.addDimension("code");
                dimensionSetCreate10.addDimension("msg");
                dimensionSetCreate10.addDimension("isSuccess");
                AppMonitor.register("WindVane", "WVPrefetch", MeasureSet.create(), dimensionSetCreate18);
            }
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor not found");
            isAppMonitorEnabled.set(false);
        }
    }

    public static void commitWVPrefetchInfo(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            setNonNullDimensionValue(dimensionValueSetCreate, "webUrl", str);
            setNonNullDimensionValue(dimensionValueSetCreate, "url", str2);
            setNonNullDimensionValue(dimensionValueSetCreate, "externalKey", str3);
            setNonNullDimensionValue(dimensionValueSetCreate, "method", str4);
            setNonNullDimensionValue(dimensionValueSetCreate, "code", str5);
            setNonNullDimensionValue(dimensionValueSetCreate, "msg", str6);
            setNonNullDimensionValue(dimensionValueSetCreate, "isSuccess", String.valueOf(z));
            AppMonitor.Stat.commit("WindVane", "WVPrefetch", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Exception unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitWVPrefetchInfo exception");
        }
    }

    public static void setNonNullDimensionValue(DimensionValueSet dimensionValueSet, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        dimensionValueSet.setValue(str, str2);
    }

    public static void commitFail(String str, int i, String str2, String str3) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", str, str3, Integer.toString(i), str2);
    }

    public static void commitFail(String str, String str2, JSONObject jSONObject) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get() || jSONObject == null) {
            return;
        }
        try {
            AppMonitor.Alarm.commitFail("WindVane", str, str2, jSONObject.toJSONString());
        } catch (Exception unused) {
        }
    }

    public static void commitSuccess(String str, String str2) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        AppMonitor.Alarm.commitSuccess("WindVane", str, str2);
    }

    public static void commitSuccess(String str, JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        try {
            commitSuccess(str, jSONObject.toJSONString());
        } catch (Exception unused) {
        }
    }

    public static void commitCounter(String str, String str2, double d) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        AppMonitor.Counter.commit("WindVane", str, str2, d);
    }

    public static void commitOffMonitor(String str, String str2, String str3) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        AppMonitor.Alarm.commitFail("WindVane", "OffMonitor", str2, str3, str);
    }

    public static void commitEmptyPage(String str, String str2) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        TaoLog.m25w("AppMonitorUtil", "Webview commitEmptyPage : " + str);
        AppMonitor.Alarm.commitFail("WindVane", "PageEmpty", str, "101", str2);
    }

    public static void commitStartTimeInfo(String str, long j) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("url", WVUrlUtil.removeQueryParam(str));
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            TaoLog.m22i("AppMonitorUtil", "Webview start after : " + j + "ms, url : " + WVUrlUtil.removeQueryParam(str));
            AppMonitor.Stat.commit("WindVane", "WebViewStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitStartTimeInfo exception");
        }
    }

    public static void commitPreloadMainHtmlInfo(String str, long j, String str2) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("type", str2);
            if (!TextUtils.isEmpty(str)) {
                dimensionValueSetCreate.setValue("url", WVUrlUtil.removeQueryParam(str));
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            TaoLog.m22i("AppMonitorUtil", "preloadMainHtml use : " + j + "ms, url : " + WVUrlUtil.removeQueryParam(str));
            AppMonitor.Stat.commit("WindVane", "preloadMainHtml", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitStartTimeInfo exception");
        }
    }

    public static void commitPackageVisitStartInfo(String str, long j) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(PushClientConstants.TAG_PKG_NAME, str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            AppMonitor.Stat.commit("WindVane", "PackageVisitStart", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Exception unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitPackageVisitStartInfo exception");
        }
    }

    public static void commitStatusCode(String str, String str2, String str3, String str4, String str5) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("isHTML", str4);
            dimensionValueSetCreate.setValue("statusCode", str3);
            dimensionValueSetCreate.setValue(Nav.KExtraReferrer, str2);
            dimensionValueSetCreate.setValue("bizCode", str5);
            AppMonitor.Stat.commit("WindVane", "StatusCode", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Exception unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitStatusCode exception");
        }
    }

    public static void commitJsBridgeReturn(String str, String str2, String str3, String str4) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("name", str);
            dimensionValueSetCreate.setValue("ret", str2);
            dimensionValueSetCreate.setValue("message", str3);
            dimensionValueSetCreate.setValue("url", str4);
            AppMonitor.Stat.commit("WindVane", "JSBridgeReturn", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitJsBridgeReturn exception");
        }
    }

    public static void commitPerformanceInfo(WVMonitorData wVMonitorData) {
        DimensionValueSet dimensionValueSetCreate;
        org.json.JSONObject jSONObject;
        String str = "AppMonitorUtil";
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            dimensionValueSetCreate = DimensionValueSet.create();
        } catch (Exception unused) {
        }
        try {
            dimensionValueSetCreate.setValue("url", wVMonitorData.url);
            dimensionValueSetCreate.setValue("via", wVMonitorData.args.via);
            dimensionValueSetCreate.setValue(PushClientConstants.TAG_PKG_NAME, wVMonitorData.stat.packageAppName);
            dimensionValueSetCreate.setValue("pkgVersion", wVMonitorData.stat.packageAppVersion);
            dimensionValueSetCreate.setValue("pkgSeq", wVMonitorData.stat.appSeq);
            dimensionValueSetCreate.setValue("fromType", String.valueOf(wVMonitorData.stat.fromType));
            dimensionValueSetCreate.setValue("hasInit", wVMonitorData.isInit ? "1" : "0");
            dimensionValueSetCreate.setValue("isFinished", String.valueOf(wVMonitorData.stat.finish));
            dimensionValueSetCreate.setValue("statusCode", String.valueOf(wVMonitorData.args.statusCode));
            dimensionValueSetCreate.setValue("verifyError", String.valueOf(wVMonitorData.stat.verifyError));
            dimensionValueSetCreate.setValue("protocolType", wVMonitorData.protocolType);
            dimensionValueSetCreate.setValue("inMainProcess", CommonUtils.isMainProcess(GlobalConfig.context) ? "1" : "0");
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("verifyResTime", wVMonitorData.stat.verifyResTime);
            measureValueSetCreate.setValue("verifyTime", wVMonitorData.stat.verifyTime);
            measureValueSetCreate.setValue("verifyCacheSize", wVMonitorData.stat.verifyCacheSize);
            measureValueSetCreate.setValue("allVerifyTime", wVMonitorData.stat.allVerifyTime);
            measureValueSetCreate.setValue("initTime", wVMonitorData.init);
            measureValueSetCreate.setValue(LiveConfigKey.TCP, 0.0d);
            measureValueSetCreate.setValue("ssl", 0.0d);
            measureValueSetCreate.setValue("firstByte", wVMonitorData.stat.firstByteTime);
            measureValueSetCreate.setValue("domLoad", wVMonitorData.stat.onDomLoad);
            measureValueSetCreate.setValue("pageLoad", wVMonitorData.stat.onLoad);
            if (TextUtils.isEmpty(wVMonitorData.performanceInfo)) {
                jSONObject = null;
            } else {
                String strSubstring = wVMonitorData.performanceInfo;
                if (strSubstring.startsWith("\"") && strSubstring.endsWith("\"")) {
                    strSubstring = wVMonitorData.performanceInfo.substring(1, strSubstring.length() - 1);
                }
                jSONObject = new org.json.JSONObject(strSubstring.replace("\\", ""));
            }
            if (jSONObject != null) {
                measureValueSetCreate.setValue("c", jSONObject.optInt("c", 0));
                measureValueSetCreate.setValue("dc", jSONObject.optInt("dc", 0));
                measureValueSetCreate.setValue("dcl", jSONObject.optInt("dcl", 0));
                measureValueSetCreate.setValue("dl", jSONObject.optInt("dl", 0));
                measureValueSetCreate.setValue(BaseMonitor.COUNT_POINT_DNS, jSONObject.optInt(BaseMonitor.COUNT_POINT_DNS, 0));
                measureValueSetCreate.setValue("lee", jSONObject.optInt("lee", 0));
                measureValueSetCreate.setValue("les", jSONObject.optInt("les", 0));
                measureValueSetCreate.setValue(HiAnalyticsConstant.Direction.REQUEST, jSONObject.optInt(HiAnalyticsConstant.Direction.REQUEST, 0));
                measureValueSetCreate.setValue("rpe", jSONObject.optInt("rpe", 0));
                measureValueSetCreate.setValue("rps", jSONObject.optInt("rps", 0));
                measureValueSetCreate.setValue("scs", jSONObject.optInt("scs", 0));
            }
            int i = wVMonitorData.wvAppMonitor;
            String str2 = "H5";
            if (i != 1) {
                if (i == 2) {
                    str2 = "H5_2";
                } else if (i == 3) {
                    str2 = "H5_3";
                } else if (i == 4) {
                    str2 = "H5_4";
                } else if (i == 5) {
                    str2 = "H5_5";
                }
            }
            AppMonitor.Stat.commit("WindVane", str2, dimensionValueSetCreate, measureValueSetCreate);
            if (!TaoLog.getLogStatus() || wVMonitorData.stat == null) {
                return;
            }
            str = "AppMonitorUtil";
            TaoLog.m19e(str, "PERFORMANCE : " + wVMonitorData.url + ": pageLoad : " + wVMonitorData.stat.onLoad + " fromType : " + wVMonitorData.stat.fromType);
        } catch (Exception unused2) {
            str = "AppMonitorUtil";
            TaoLog.m22i(str, "AppMonitor exception");
        }
    }

    public static void commitWVWrapType(String str) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("type", str);
            AppMonitor.Stat.commit("WindVane", "WebViewWrapType", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitWVWrapType exception");
        }
    }

    public static void commitCoreInitTime(long j, String str) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("initTime", j);
            AppMonitor.Stat.commit("WindVane", "CoreInitTime", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitCoreInitTime exception");
        }
    }

    public static void commitCoreTypeByPV(String str, String str2, String str3, String str4) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("fromType", str);
            dimensionValueSetCreate.setValue("coreType", str2);
            dimensionValueSetCreate.setValue("version", str3);
            dimensionValueSetCreate.setValue("url", str4);
            int i = coreTypeCount;
            coreTypeCount = i + 1;
            dimensionValueSetCreate.setValue("coreTypeCount", String.valueOf(i));
            AppMonitor.Stat.commit("WindVane", "CoreTypeByPV", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor commitCoreTypeByPV exception");
        }
    }

    public static void commitRenderType(String str, int i, int i2, String str2) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("web_init_mode", String.valueOf(i));
            dimensionValueSetCreate.setValue("web_succ_mode", String.valueOf(i2));
            dimensionValueSetCreate.setValue(AtomString.ATOM_EXT_background, str2);
            AppMonitor.Stat.commit("WindVane", "MultiProcess", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
        }
    }

    public static void commitRenderTypeByPV(String str, String str2, String str3, String str4, String str5, String str6) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("web_init_mode", str);
            dimensionValueSetCreate.setValue("web_succ_mode", str2);
            dimensionValueSetCreate.setValue("web_succ_reason", str3);
            dimensionValueSetCreate.setValue("gpu_init_mode", str4);
            dimensionValueSetCreate.setValue("gpu_succ_mode", str5);
            dimensionValueSetCreate.setValue("gpu_succ_reason", str6);
            AppMonitor.Stat.commit("WindVane", "MultiProcessByPV", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
        }
    }

    public static void commitUseWebgl(String str) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            Uri uri = Uri.parse(str);
            dimensionValueSetCreate.setValue("url", uri.getHost() + uri.getPath());
            AppMonitor.Stat.commit("WindVane", "UseWebGl", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
        }
    }

    public static void commitWPData(String str, WVWPData wVWPData) {
        if (!isAppMonitorEnabled.get() || wVWPData == null) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("url", str);
            dimensionValueSetCreate.setValue("page_current_status", wVWPData.pageCurrentStatus);
            dimensionValueSetCreate.setValue("probable_reason", wVWPData.probableReason);
            dimensionValueSetCreate.setValue("html_error", wVWPData.htmlError);
            dimensionValueSetCreate.setValue("js_error_code", wVWPData.jsErrorCode);
            dimensionValueSetCreate.setValue("js_error", wVWPData.jsError);
            dimensionValueSetCreate.setValue("js_error_stack", wVWPData.stack);
            dimensionValueSetCreate.setValue("uc_bkpg", String.valueOf(wVWPData.ucBkpg));
            dimensionValueSetCreate.setValue("init_render_mode", wVWPData.initRenderType);
            dimensionValueSetCreate.setValue("init_gpu_mode", wVWPData.initGpuType);
            dimensionValueSetCreate.setValue("real_render_mode", wVWPData.realRenderType);
            dimensionValueSetCreate.setValue("real_gpu_mode", wVWPData.realGpuType);
            dimensionValueSetCreate.setValue("progress", wVWPData.progress);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("t2", Double.parseDouble(wVWPData.f4t2));
            measureValueSetCreate.setValue("loadurl", System.currentTimeMillis() - wVWPData.timeLoadurl);
            AppMonitor.Stat.commit("WindVane", "WhitePageData", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
        }
    }

    public static void commitParamParseError(String str, String str2, String str3, String str4) {
        if (WVCommonConfig.commonConfig.monitorStatus == 0 || !isAppMonitorEnabled.get()) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("pageUrl", str);
            dimensionValueSetCreate.setValue("crashInfo", str2);
            dimensionValueSetCreate.setValue("params", str3);
            dimensionValueSetCreate.setValue("invokeMethod", str4);
            AppMonitor.Stat.commit("WindVane", "ParamParseError", dimensionValueSetCreate, MeasureValueSet.create());
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor paramParseError exception");
        }
    }

    public static void commitFSPInfo(String str, long j) {
        if (str == null || j == 0) {
            return;
        }
        try {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(MonitorItemConstants.KEY_URL, str);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("time", j);
            AppMonitor.Stat.commit("WindVane", "FSP", dimensionValueSetCreate, measureValueSetCreate);
        } catch (Throwable unused) {
            TaoLog.m22i("AppMonitorUtil", "AppMonitor paramParseError exception");
        }
    }

    public static void commitJsError(String str, String str2, String str3) {
        AppMonitor.Alarm.commitFail("WindVane", "JsError", str, str2, str3);
    }
}
