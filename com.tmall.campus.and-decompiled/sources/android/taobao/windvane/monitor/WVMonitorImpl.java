package android.taobao.windvane.monitor;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.monitor.WVMonitorConfig;
import android.taobao.windvane.monitor.WVMonitorData;
import android.taobao.windvane.monitor.WVPerformanceMonitorInterface;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class WVMonitorImpl implements WVPerformanceMonitorInterface, WVErrorMonitorInterface, WVMonitorInterface {
    public long appStartTime;
    public boolean enabled;
    public boolean needCommitStartTime = true;
    public long initTime = 0;
    public boolean isInit = false;
    public String currentUrl = "";
    public HashSet<String> zipApps = new HashSet<>();
    public ConcurrentHashMap<String, WVMonitorData> dataMap = new ConcurrentHashMap<>();

    public WVMonitorImpl() {
        this.appStartTime = 0L;
        this.enabled = false;
        this.appStartTime = System.currentTimeMillis();
        this.enabled = true;
    }

    public static WVMonitorConfig getConfig() {
        return WVMonitorConfigManager.getInstance().config;
    }

    public final boolean isEnabled() {
        if (GlobalConfig.context == null) {
            return false;
        }
        return this.enabled;
    }

    public final void upload(String str) {
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap;
        WVMonitorData wVMonitorData;
        String str2;
        if (!isEnabled() || (concurrentHashMap = this.dataMap) == null || (wVMonitorData = concurrentHashMap.get(str)) == null) {
            return;
        }
        if (wVMonitorData.stat.onLoad == 0) {
            str2 = "";
        } else {
            str2 = "" + wVMonitorData.stat.onLoad;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("");
        WVMonitorData.stat statVar = wVMonitorData.stat;
        sb.append((statVar.onDomLoad == 0 && statVar.onLoad == 0) ? "" : Integer.valueOf(statVar.finish));
        UserTrackUtil.commitEvent(15301, str, str2, sb.toString(), wVMonitorData.toJsonStringDict());
        if (this.isInit) {
            long j = wVMonitorData.startTime;
            long j2 = this.initTime;
            if (j > j2) {
                this.isInit = false;
                wVMonitorData.isInit = true;
                wVMonitorData.init = j - j2;
            }
        }
        AppMonitorUtil.commitPerformanceInfo(wVMonitorData);
        String str3 = wVMonitorData.stat.packageAppName;
        if (this.zipApps != null && !TextUtils.isEmpty(str3) && !this.zipApps.contains(str3)) {
            AppMonitorUtil.commitPackageVisitStartInfo(str3, System.currentTimeMillis() - this.appStartTime);
            this.zipApps.add(str3);
        }
        if (this.needCommitStartTime) {
            long j3 = this.appStartTime;
            if (j3 != 0) {
                long j4 = wVMonitorData.startTime;
                if (j3 < j4) {
                    AppMonitorUtil.commitStartTimeInfo(wVMonitorData.url, j4 - j3);
                    this.needCommitStartTime = false;
                }
            }
        }
        TaoLog.m22i("WVMonitor", "upload performance info  URL: " + str + " fromType : " + wVMonitorData.stat.fromType + " packageAppName : " + wVMonitorData.stat.packageAppName);
    }

    public static String formatUrl(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf <= 0) {
            iIndexOf = str.length();
        }
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 <= 0) {
            iIndexOf2 = str.length();
        }
        if (iIndexOf >= iIndexOf2) {
            iIndexOf = iIndexOf2;
        }
        return str.substring(0, iIndexOf);
    }

    public static boolean errorNeedReport(String str, String str2, Integer num) {
        boolean z = getConfig().isErrorBlacklist;
        for (WVMonitorConfig.ErrorRule errorRule : getConfig().errorRule) {
            String str3 = errorRule.url;
            if (str3 != null && str != null) {
                if (errorRule.urlPattern == null) {
                    errorRule.urlPattern = Pattern.compile(str3);
                }
                if (!errorRule.urlPattern.matcher(str).matches()) {
                    continue;
                }
            }
            String str4 = errorRule.msg;
            if (str4 != null && str2 != null) {
                if (errorRule.msgPattern == null) {
                    errorRule.msgPattern = Pattern.compile(str4);
                }
                if (!errorRule.msgPattern.matcher(str2).matches()) {
                    continue;
                }
            }
            if (TextUtils.isEmpty(errorRule.code) || num == null || errorRule.code.equals(num.toString())) {
                return !z;
            }
        }
        return z;
    }

    public final WVMonitorData initData(String str) {
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap = this.dataMap;
        if (concurrentHashMap == null) {
            return null;
        }
        WVMonitorData wVMonitorData = concurrentHashMap.get(str);
        if (wVMonitorData == null) {
            synchronized (WVMonitorImpl.class) {
                if (wVMonitorData == null) {
                    try {
                        TaoLog.m22i("WVMonitor", "monitor data init");
                        wVMonitorData = new WVMonitorData();
                        this.currentUrl = str;
                        this.dataMap.put(str, wVMonitorData);
                    } finally {
                    }
                }
            }
        }
        return wVMonitorData;
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didPageStartLoadAtTime(String str, long j) {
        if (!isEnabled() || str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        TaoLog.m17d("WVMonitor", String.format("pageStart: %s", str));
        WVMonitorData wVMonitorDataInitData = initData(str);
        if (wVMonitorDataInitData == null) {
            return;
        }
        wVMonitorDataInitData.startTime = j;
        wVMonitorDataInitData.url = str;
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didPageFinishLoadAtTime(String str, long j) {
        if (str == null || Uri.parse(str) == null || !Uri.parse(str).isHierarchical()) {
            return;
        }
        pageFinish(str, j, true);
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didGetPageStatusCode(String str, int i, int i2, String str2, String str3, String str4, Map<String, String> map, WVPerformanceMonitorInterface.NetStat netStat) {
        WVMonitorData wVMonitorDataInitData;
        if (!isEnabled() || str == null || (wVMonitorDataInitData = initData(str)) == null) {
            return;
        }
        wVMonitorDataInitData.args.getClass();
        if (i > 0) {
            wVMonitorDataInitData.args.statusCode = i;
        }
        if (i2 > 1) {
            WVMonitorData.stat statVar = wVMonitorDataInitData.stat;
            if (statVar.fromType <= 1) {
                statVar.fromType = i2;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            wVMonitorDataInitData.stat.packageAppVersion = str2;
        }
        if (map != null) {
            wVMonitorDataInitData.args.via = map.get("via");
        }
        if (!TextUtils.isEmpty(str3)) {
            wVMonitorDataInitData.stat.packageAppName = str3;
        }
        if (TextUtils.isEmpty(str4)) {
            return;
        }
        wVMonitorDataInitData.stat.appSeq = str4;
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didExitAtTime(String str, long j) {
        pageFinish(str, j, false);
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didResourceStartLoadAtTime(String str, long j) {
        WVMonitorData wVMonitorData;
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap = this.dataMap;
        if (concurrentHashMap == null || (wVMonitorData = concurrentHashMap.get(this.currentUrl)) == null) {
            return;
        }
        try {
            if (checkNeedCollectResInfo(str)) {
                getResData(str).start = j - wVMonitorData.startTime;
            }
        } catch (Exception e) {
            TaoLog.m25w("WVMonitor", "didResourceStartLoadAtTime Exception : " + e.getMessage());
        }
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didResourceFinishLoadAtTime(String str, long j, String str2, long j2) {
        WVMonitorData wVMonitorData;
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap = this.dataMap;
        if (concurrentHashMap == null || (wVMonitorData = concurrentHashMap.get(this.currentUrl)) == null) {
            return;
        }
        try {
            if (checkNeedCollectResInfo(str)) {
                WVMonitorData.resStat resData = getResData(str);
                resData.end = j - wVMonitorData.startTime;
                resData.protocolType = str2;
                resData.tcpTime = j2;
            } else if (isPage(str)) {
                wVMonitorData.protocolType = str2;
            }
        } catch (Exception e) {
            TaoLog.m25w("WVMonitor", "didResourceFinishLoadAtTime Exception : " + e.getMessage());
        }
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didGetResourceStatusCode(String str, int i, int i2, Map<String, String> map, WVPerformanceMonitorInterface.NetStat netStat) {
        WVMonitorData.resStat resData;
        if (isPage(str)) {
            didGetPageStatusCode(str, i, i2, null, null, null, map, netStat);
        } else {
            if (!checkNeedCollectResInfo(str) || (resData = getResData(str)) == null) {
                return;
            }
            resData.fromType = i2;
            resData.statusCode = i;
            resData.via = map != null ? map.get("Via") : "";
        }
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didPageStartInFSP(String str, long j) {
        AppMonitorUtil.commitFSPInfo(str, j);
    }

    public final boolean isPage(String str) {
        if (this.dataMap == null) {
            return false;
        }
        return formatUrl(this.currentUrl).equals(formatUrl(str));
    }

    public final boolean checkNeedCollectResInfo(String str) {
        return (!isEnabled() || str == null || isPage(str)) ? false : true;
    }

    public final WVMonitorData.resStat getResData(String str) {
        WVMonitorData wVMonitorData;
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap = this.dataMap;
        if (concurrentHashMap == null || (wVMonitorData = concurrentHashMap.get(this.currentUrl)) == null) {
            return null;
        }
        WVMonitorData.resStat resstat = wVMonitorData.args.resStat.get(str);
        if (resstat != null) {
            return resstat;
        }
        WVMonitorData.resStat resstatCreateNewResStatInstance = WVMonitorData.createNewResStatInstance();
        wVMonitorData.args.resStat.put(str, resstatCreateNewResStatInstance);
        return resstatCreateNewResStatInstance;
    }

    public final void pageFinish(String str, long j, boolean z) {
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap;
        WVMonitorData wVMonitorData;
        if (!isEnabled() || str == null || (concurrentHashMap = this.dataMap) == null || (wVMonitorData = concurrentHashMap.get(str)) == null) {
            return;
        }
        TaoLog.m17d("WVMonitor", String.format("pageFinish: %s", str));
        long j2 = wVMonitorData.startTime;
        if (j2 > 0) {
            long j3 = j - j2;
            try {
                TaoLog.m17d("WVMonitor", String.format("url: %s", str) + " onLoad time :" + j3);
                WVMonitorConfig config = getConfig();
                if (config != null && isEnabled() && j3 >= config.stat.onLoad) {
                    WVMonitorData.stat statVar = wVMonitorData.stat;
                    statVar.onLoad = j3;
                    statVar.finish = z ? 1 : 0;
                    try {
                        Uri uri = Uri.parse(str);
                        if (uri != null && uri.isHierarchical()) {
                            String queryParameter = uri.getQueryParameter("wvAppMonitor");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                wVMonitorData.wvAppMonitor = Integer.valueOf(queryParameter).intValue();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    upload(str);
                }
            } catch (Exception unused2) {
            }
        }
        this.dataMap.remove(str);
    }

    @Override // android.taobao.windvane.monitor.WVErrorMonitorInterface
    @SuppressLint({"DefaultLocale"})
    public void didOccurNativeError(String str, int i, String str2) {
        if (!isEnabled() || str == null || str2 == null) {
            return;
        }
        TaoLog.m17d("WVMonitor", String.format("reportNativeError: %s ///// %s ///// %d", str, str2, Integer.valueOf(i)));
        if (isEnabled() && errorNeedReport(str, str2, Integer.valueOf(i))) {
            AppMonitorUtil.commitFail("NativeError", i, String.format("message=%s\ncode=%d", str2, Integer.valueOf(i)), str);
        }
    }

    @Override // android.taobao.windvane.monitor.WVPerformanceMonitorInterface
    public void didPagePerformanceInfo(String str, String str2) {
        WVMonitorData wVMonitorData;
        ConcurrentHashMap<String, WVMonitorData> concurrentHashMap = this.dataMap;
        if (concurrentHashMap == null || (wVMonitorData = concurrentHashMap.get(str)) == null) {
            return;
        }
        wVMonitorData.performanceInfo = str2;
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void WebViewWrapType(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        AppMonitorUtil.commitWVWrapType(str);
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void commitCoreInitTime(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "UnKnow";
        }
        AppMonitorUtil.commitCoreInitTime(j, str);
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void commitCoreTypeByPV(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty("UnKnow")) {
            str = "UnKnow";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "UnKnow";
        }
        AppMonitorUtil.commitCoreTypeByPV(str, str2, str3, str4);
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void commitWebMultiType(String str, int i, int i2) {
        AppMonitorUtil.commitRenderType(str, i, i2, String.valueOf(GlobalConfig.isBackground));
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void commitWebMultiTypeByPV(String str, String str2, String str3, String str4, String str5, String str6) {
        AppMonitorUtil.commitRenderTypeByPV(str, str2, str3, str4, str5, str6);
        TaoLog.m19e("WVMonitor", "UC Multi: initRenderType = [" + str + "], successRenderType = [" + str2 + "], renderTypeReason = [" + str3 + "], initGpuType = [" + str4 + "], successGpuType = [" + str5 + "],gpuTypeReason = [" + str6 + "]");
    }

    @Override // android.taobao.windvane.monitor.WVMonitorInterface
    public void commitUseWebgl(String str) {
        AppMonitorUtil.commitUseWebgl(str);
    }
}
