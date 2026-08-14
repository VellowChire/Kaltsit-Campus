package com.taobao.analysis.fulltrace;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.analysis.IFullTraceAnalysis;
import com.taobao.analysis.monitor.JankContinuousMonitor;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.stat.FullTraceMonitor;
import com.taobao.analysis.stat.FullTraceSSRMonitor;
import com.taobao.analysis.stat.FullTraceStatistic;
import com.taobao.analysis.util.Switcher;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.falco.FalcoBatteryInfo;
import com.taobao.falco.FalcoDevicePortrait;
import com.taobao.falco.FalcoEnvironmentImpl;
import com.taobao.falco.FalcoFlowSession;
import com.taobao.falco.FalcoLaunchVisit;
import com.taobao.falco.FalcoLoadActionSpan;
import com.taobao.falco.FalcoNetworkInfo;
import com.taobao.falco.FalcoProcessVisit;
import com.taobao.opentracing.impl.Utils;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tlog.adapter.AdapterForTLog;
import com.taobao.tlog.adapter.AdapterForTraceLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import mtopsdk.ssrcore.SsrFullTraceHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class FullTraceAnalysis implements IFullTraceAnalysis {
    private static final String FALCO_LOG_TAG = "FalcoEye";
    private static final long MAX_HISTORY_SIZE = 512;
    private static final long MAX_TIME_OUT = 60000;
    public static final String SEPARATOR = "|";
    public static final String TAG = "falco.FullTraceV2";
    private Map<String, Object> extraInfos;
    private long falcoExtendTimeout;
    private List<String> importantApis;
    private List<String> importantNetworkUrls;
    private volatile boolean isFalcoExtendEnable;
    private volatile boolean isFalcoSSRMonitorEnable;
    private volatile boolean isImportantUser;
    private volatile boolean isTimeoutFix;
    private boolean mIsTLogTraceEnable;
    private boolean mIsTlogTraceError;
    private ConcurrentHashMap<String, FullTraceStatistic> requestMap;

    private FullTraceAnalysis() {
        this.requestMap = new ConcurrentHashMap<>();
        this.extraInfos = new ConcurrentHashMap();
        this.importantApis = new CopyOnWriteArrayList();
        this.importantNetworkUrls = new CopyOnWriteArrayList();
        this.isImportantUser = false;
        this.mIsTLogTraceEnable = false;
        this.mIsTlogTraceError = false;
        this.isFalcoExtendEnable = false;
        this.falcoExtendTimeout = C3774b.f5560a;
        this.isFalcoSSRMonitorEnable = true;
        this.isTimeoutFix = true;
    }

    public static class Holder {
        public static final FullTraceAnalysis INSTANCE = new FullTraceAnalysis();
    }

    public static FullTraceAnalysis getInstance() {
        return Holder.INSTANCE;
    }

    @Deprecated
    public String getTraceId() {
        return getFalcoId();
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public String getFalcoId() {
        return createRequest("mtop");
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void registerStages(final String str, final List<String> list) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.1
            @Override // java.lang.Runnable
            public void run() {
                List list2;
                ALog.m357i(FullTraceAnalysis.TAG, "[registerStages]", null, "module", str, "stages", list.toString());
                if (TextUtils.isEmpty(str) || (list2 = list) == null || list2.size() <= 0) {
                    return;
                }
                ModuleTrace.addModuleStages(str, list);
            }
        });
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void start(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.2
            @Override // java.lang.Runnable
            public void run() {
                FullTraceStatistic fullTraceStatistic;
                ALog.m357i(FullTraceAnalysis.TAG, "[start]", str, "module", str2, "tag", str3, TLogEventConst.PARAM_UPLOAD_STAGE, str4, "time", Long.valueOf(jCurrentTimeMillis));
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4) || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null) {
                    return;
                }
                ModuleTrace moduleTrace = fullTraceStatistic.modules.get(str2);
                if (moduleTrace == null) {
                    moduleTrace = new ModuleTrace(str2);
                    fullTraceStatistic.modules.put(str2, moduleTrace);
                }
                if (!TextUtils.isEmpty(str3)) {
                    moduleTrace.tag = str3;
                }
                if (moduleTrace.isStageValid(str4)) {
                    moduleTrace.stages.put(str4, new Pair<>(Long.valueOf(jCurrentTimeMillis), 0L));
                }
            }
        });
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void end(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.3
            @Override // java.lang.Runnable
            public void run() {
                FullTraceStatistic fullTraceStatistic;
                ModuleTrace moduleTrace;
                Pair<Long, Long> pair;
                ALog.m357i(FullTraceAnalysis.TAG, "[end]", str, "module", str2, "tag", str3, TLogEventConst.PARAM_UPLOAD_STAGE, str4, "time", Long.valueOf(jCurrentTimeMillis));
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str4) || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null || (moduleTrace = fullTraceStatistic.modules.get(str2)) == null || (pair = moduleTrace.stages.get(str4)) == null || ((Long) pair.first).longValue() <= 0) {
                    return;
                }
                if (moduleTrace.isStageValid(str4)) {
                    moduleTrace.stages.put(str4, new Pair<>(pair.first, Long.valueOf(jCurrentTimeMillis)));
                }
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    @Override // com.taobao.analysis.IFullTraceAnalysis
    public void forceCommit(final String str, final String str2) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.4
            @Override // java.lang.Runnable
            public void run() {
                ModuleTrace moduleTrace;
                ALog.m357i(FullTraceAnalysis.TAG, "[forceCommit]", str, "module", str2);
                FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                if (fullTraceStatistic == null || (moduleTrace = fullTraceStatistic.modules.get(str2)) == null) {
                    return;
                }
                moduleTrace.forceCommit = true;
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    public void commitModuleTrace(final String str, final String str2, final String str3, final Map<String, Pair<Long, Long>> map) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.5
            @Override // java.lang.Runnable
            public void run() {
                Map map2;
                FullTraceStatistic fullTraceStatistic;
                ALog.m357i(FullTraceAnalysis.TAG, "[commitModuleTrace]", str, "module", str2, "tag", str3, "stages", map);
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (map2 = map) == null || map2.size() <= 0 || (fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str)) == null) {
                    return;
                }
                ModuleTrace moduleTrace = fullTraceStatistic.modules.get(str2);
                if (moduleTrace == null) {
                    moduleTrace = new ModuleTrace(str2);
                    fullTraceStatistic.modules.put(str2, moduleTrace);
                }
                if (!TextUtils.isEmpty(str3)) {
                    moduleTrace.tag = str3;
                }
                moduleTrace.stages.putAll(map);
                moduleTrace.forceCommit = true;
                FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndCommit(FullTraceStatistic fullTraceStatistic) {
        if (fullTraceStatistic.isTargetFinished) {
            Iterator<ModuleTrace> it = fullTraceStatistic.modules.values().iterator();
            while (it.hasNext()) {
                if (!it.next().isFinished()) {
                    return;
                }
            }
            fullTraceStatistic.moduleTrace = fullTraceStatistic.buildModuleTrace();
            if (TextUtils.isEmpty(fullTraceStatistic.url)) {
                return;
            }
            if (Switcher.isFullTraceEnable()) {
                Log.e(TAG, fullTraceStatistic.toString());
            } else {
                ALog.m356e(TAG, fullTraceStatistic.toString(), null, new Object[0]);
            }
            reportTraceLog(fullTraceStatistic.falcoId, fullTraceStatistic.pTraceId, fullTraceStatistic.ret, fullTraceStatistic.netErrorCode, fullTraceStatistic.bizErrorCode, fullTraceStatistic.toTraceLog());
            AppMonitor.getInstance().commitStat(fullTraceStatistic);
            JankContinuousMonitor.getInstance().end(fullTraceStatistic.falcoId, fullTraceStatistic);
            if (isImportantMtopUrl(fullTraceStatistic.url) || isImportantUser() || isImportantNetworkUrl(fullTraceStatistic.url)) {
                AppMonitor.getInstance().commitStat(new FullTraceMonitor(fullTraceStatistic));
            }
            if (this.isFalcoSSRMonitorEnable && SsrFullTraceHelper.MODULE_SSR.equals(fullTraceStatistic.reqType)) {
                AppMonitor.getInstance().commitStat(new FullTraceSSRMonitor(fullTraceStatistic));
            }
            this.requestMap.remove(fullTraceStatistic.falcoId);
            Runnable runnable = fullTraceStatistic.timeoutRunnable;
            if (runnable != null) {
                ThreadPoolExecutorFactory.removeFullTraceTask(runnable);
            }
        }
    }

    public String createRequest(final String str) {
        final String strGenerateFalcoId = generateFalcoId();
        if (!GlobalAppRuntimeInfo.isTargetProcess()) {
            return strGenerateFalcoId;
        }
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.6
            @Override // java.lang.Runnable
            public void run() {
                FullTraceStatistic fullTraceStatistic = new FullTraceStatistic(str);
                FullTraceAnalysis.this.requestMap.put(strGenerateFalcoId, fullTraceStatistic);
                FullTraceAnalysis.this.handlerTimeoutClean(strGenerateFalcoId, fullTraceStatistic);
                JankContinuousMonitor.getInstance().start(strGenerateFalcoId, fullTraceStatistic);
            }
        });
        return strGenerateFalcoId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerTimeoutClean(final String str, FullTraceStatistic fullTraceStatistic) {
        if (this.isTimeoutFix) {
            Runnable runnable = new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.7
                @Override // java.lang.Runnable
                public void run() {
                    FullTraceAnalysis.this.requestMap.remove(str);
                }
            };
            fullTraceStatistic.timeoutRunnable = runnable;
            ThreadPoolExecutorFactory.submitFullTraceTask(runnable, 60000L, TimeUnit.MILLISECONDS);
        } else if (this.requestMap.size() > 512) {
            ALog.m356e(TAG, "requestMap record check.", null, "size", Integer.valueOf(this.requestMap.size()));
            Iterator<Map.Entry<String, FullTraceStatistic>> it = this.requestMap.entrySet().iterator();
            while (it.hasNext()) {
                if (System.currentTimeMillis() - it.next().getValue().createTimestamp > 60000) {
                    it.remove();
                }
            }
        }
    }

    public void commitRequest(final String str, final String str2, final RequestInfo requestInfo) {
        if (!GlobalAppRuntimeInfo.isTargetProcess() || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.8
            @Override // java.lang.Runnable
            public void run() {
                String jumpUrl;
                FalcoLoadActionSpan recentLoadActionRootSpan;
                FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                if (fullTraceStatistic == null) {
                    return;
                }
                boolean zEquals = str2.equals(fullTraceStatistic.reqType);
                RequestInfo requestInfo2 = requestInfo;
                if (requestInfo2 == null) {
                    return;
                }
                if (zEquals) {
                    fullTraceStatistic.falcoId = str;
                    fullTraceStatistic.bizId = requestInfo2.bizId;
                    fullTraceStatistic.ret = requestInfo2.ret;
                    fullTraceStatistic.topic = requestInfo2.topic;
                    fullTraceStatistic.pageIndex = requestInfo2.pageIndex;
                    fullTraceStatistic.isReqMain = requestInfo2.isReqMain ? 1 : 0;
                    fullTraceStatistic.isReqSync = requestInfo2.isReqSync ? 1 : 0;
                    fullTraceStatistic.isStreamMode = requestInfo2.isStreamMode ? 1 : 0;
                }
                if (str2.equals("network")) {
                    RequestInfo requestInfo3 = requestInfo;
                    fullTraceStatistic.url = requestInfo3.url;
                    fullTraceStatistic.host = requestInfo3.host;
                    fullTraceStatistic.protocolType = requestInfo3.protocolType;
                    fullTraceStatistic.retryTimes = requestInfo3.retryTimes;
                    fullTraceStatistic.netType = requestInfo3.netType;
                    fullTraceStatistic.netReqStart = requestInfo3.netReqStart;
                    fullTraceStatistic.netReqServiceBindEnd = requestInfo3.netReqServiceBindEnd;
                    fullTraceStatistic.netReqProcessStart = requestInfo3.netReqProcessStart;
                    fullTraceStatistic.netReqSendStart = requestInfo3.netReqSendStart;
                    fullTraceStatistic.netRspRecvEnd = requestInfo3.netRspRecvEnd;
                    fullTraceStatistic.netRspCbDispatch = requestInfo3.netRspCbDispatch;
                    fullTraceStatistic.netRspCbStart = requestInfo3.netRspCbStart;
                    fullTraceStatistic.netRspCbEnd = requestInfo3.netRspCbEnd;
                    fullTraceStatistic.reqInflateSize = requestInfo3.reqInflateSize;
                    fullTraceStatistic.reqDeflateSize = requestInfo3.reqDeflateSize;
                    fullTraceStatistic.rspDeflateSize = requestInfo3.rspDeflateSize;
                    fullTraceStatistic.rspInflateSize = requestInfo3.rspInflateSize;
                    fullTraceStatistic.serverRT = requestInfo3.serverRT;
                    fullTraceStatistic.sendDataTime = requestInfo3.sendDataTime;
                    fullTraceStatistic.firstDataTime = requestInfo3.firstDataTime;
                    fullTraceStatistic.recvDataTime = requestInfo3.recvDataTime;
                    fullTraceStatistic.isCbMain = 0;
                    fullTraceStatistic.netErrorCode = requestInfo3.netErrorCode;
                    fullTraceStatistic.multiNetworkStatus = requestInfo3.multiNetworkStatus;
                    fullTraceStatistic.useMultiPath = requestInfo3.useMultiPath;
                    fullTraceStatistic.pageReferer = requestInfo3.pageReferer;
                } else {
                    if ("cache".equalsIgnoreCase(requestInfo.protocolType)) {
                        RequestInfo requestInfo4 = requestInfo;
                        fullTraceStatistic.url = requestInfo4.url;
                        fullTraceStatistic.host = requestInfo4.host;
                        fullTraceStatistic.protocolType = requestInfo4.protocolType;
                        fullTraceStatistic.rspInflateSize = requestInfo4.rspInflateSize;
                    }
                    if (str2.equals("mtop") || str2.equals(SsrFullTraceHelper.MODULE_SSR)) {
                        RequestInfo requestInfo5 = requestInfo;
                        fullTraceStatistic.isCbMain = requestInfo5.isCbMain ? 1 : 0;
                        fullTraceStatistic.serverRT = requestInfo5.serverRT;
                        fullTraceStatistic.serverBizRT = requestInfo5.serverBizRT;
                        fullTraceStatistic.serverCrossUnit = requestInfo5.serverCrossUnit;
                        fullTraceStatistic.reqFrom = requestInfo5.isFromH5 ? 1 : 0;
                        fullTraceStatistic.signTime = requestInfo5.signTime;
                        fullTraceStatistic.bizFirstChunkInflateSize = requestInfo5.bizFirstChunkInflateSize;
                        fullTraceStatistic.bizFirstChunkTime = requestInfo5.bizFirstChunkTime;
                        fullTraceStatistic.isLoginRedo = requestInfo5.isLoginRedo ? 1 : 0;
                    } else if (str2.equals("picture")) {
                        fullTraceStatistic.isCbMain = 1;
                    }
                    if (str2.equals("picture")) {
                        RequestInfo requestInfo6 = requestInfo;
                        fullTraceStatistic.format = requestInfo6.format;
                        fullTraceStatistic.hitServerCache = requestInfo6.hitServerCache;
                    }
                    RequestInfo requestInfo7 = requestInfo;
                    fullTraceStatistic.serverTraceId = requestInfo7.serverTraceId;
                    fullTraceStatistic.bizReqStart = requestInfo7.bizReqStart;
                    fullTraceStatistic.bizReqProcessStart = requestInfo7.bizReqProcessStart;
                    fullTraceStatistic.bizRspProcessStart = requestInfo7.bizRspProcessStart;
                    fullTraceStatistic.bizRspCbDispatch = requestInfo7.bizRspCbDispatch;
                    fullTraceStatistic.bizRspCbStart = requestInfo7.bizRspCbStart;
                    fullTraceStatistic.bizRspCbEnd = requestInfo7.bizRspCbEnd;
                    fullTraceStatistic.deserializeTime = requestInfo7.deserializeTime;
                    fullTraceStatistic.bizErrorCode = requestInfo7.bizErrorCode;
                }
                if (zEquals) {
                    fullTraceStatistic.startType = SceneIdentifier.getStartType();
                    fullTraceStatistic.isFromExternal = SceneIdentifier.isUrlLaunch() ? 1 : 0;
                    fullTraceStatistic.appLaunch = SceneIdentifier.getAppLaunchTime();
                    fullTraceStatistic.lastAppLaunch = SceneIdentifier.getLastLaunchTime();
                    fullTraceStatistic.homeCreate = SceneIdentifier.getHomeCreateTime();
                    fullTraceStatistic.deviceLevel = SceneIdentifier.getDeviceLevel();
                    fullTraceStatistic.pageName = SceneIdentifier.getCurrentPageNameWithFragment();
                    fullTraceStatistic.pageUrl = SceneIdentifier.getCurrentPageUrl();
                    fullTraceStatistic.isBg = SceneIdentifier.isAppBackground() ? 1 : 0;
                    fullTraceStatistic.pageResumeTime = SceneIdentifier.getPageResumeTime();
                    fullTraceStatistic.pageCreateTime = SceneIdentifier.getPageCreateTime();
                    fullTraceStatistic.speedBucket = SceneIdentifier.getBucketInfo();
                    fullTraceStatistic.userType = SceneIdentifier.getUserType();
                    fullTraceStatistic.processId = SceneIdentifier.getProcessId();
                    fullTraceStatistic.processStart = SceneIdentifier.getProcessStartTime();
                    fullTraceStatistic.processType = SceneIdentifier.getProcessName();
                    fullTraceStatistic.lowBuyer = SceneIdentifier.isLowBuyer() ? 1 : 0;
                    FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                    if (falcoTracer != null && (recentLoadActionRootSpan = falcoTracer.getRecentLoadActionRootSpan()) != null) {
                        fullTraceStatistic.loadFalcoId = recentLoadActionRootSpan.getFalcoId();
                    }
                    FalcoEnvironmentImpl globalInstance = FalcoEnvironmentImpl.getGlobalInstance();
                    if (globalInstance != null) {
                        String strFalcoId = globalInstance.falcoId();
                        FalcoDevicePortrait falcoDevicePortraitDevicePortrait = globalInstance.devicePortrait();
                        FalcoProcessVisit falcoProcessVisitProcessVisit = globalInstance.processVisit();
                        FalcoLaunchVisit falcoLaunchVisitLaunchVisit = globalInstance.launchVisit();
                        FalcoFlowSession falcoFlowSessionFlowSession = globalInstance.flowSession();
                        FalcoNetworkInfo falcoNetworkInfoNetworkInfo = globalInstance.networkInfo();
                        FalcoBatteryInfo falcoBatteryInfoBatteryInfo = globalInstance.batteryInfo();
                        fullTraceStatistic.envFalcoId = strFalcoId;
                        fullTraceStatistic.afcId = falcoFlowSessionFlowSession.afcId;
                        fullTraceStatistic.afcType = falcoFlowSessionFlowSession.afcType;
                        fullTraceStatistic.processStart = falcoProcessVisitProcessVisit.processStart;
                        fullTraceStatistic.launchStart = falcoLaunchVisitLaunchVisit.launchStart;
                        fullTraceStatistic.launchType = falcoLaunchVisitLaunchVisit.launchType;
                        fullTraceStatistic.installation = falcoLaunchVisitLaunchVisit.installation;
                        fullTraceStatistic.launchStatus = falcoLaunchVisitLaunchVisit.launchStatus;
                        fullTraceStatistic.lowPowerMode = falcoBatteryInfoBatteryInfo.lowPowerMode;
                        fullTraceStatistic.temperature = falcoBatteryInfoBatteryInfo.temperature;
                        fullTraceStatistic.netType = falcoNetworkInfoNetworkInfo.netType;
                        fullTraceStatistic.netQualityLevel = falcoNetworkInfoNetworkInfo.netQualityLevel;
                        fullTraceStatistic.deviceType = falcoDevicePortraitDevicePortrait.deviceType;
                    }
                    if (fullTraceStatistic.isFromExternal == 1) {
                        fullTraceStatistic.landingUrl = SceneIdentifier.getLandingUrl();
                        fullTraceStatistic.landingCreate = SceneIdentifier.getLandingCreateTime();
                        fullTraceStatistic.landingCompletion = SceneIdentifier.getLandingCompletionTime();
                        jumpUrl = SceneIdentifier.getJumpUrl();
                    } else {
                        jumpUrl = null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!TextUtils.isEmpty(jumpUrl)) {
                            jSONObject.put("jumpUrl", jumpUrl);
                        }
                        for (Map.Entry entry : FullTraceAnalysis.this.extraInfos.entrySet()) {
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    fullTraceStatistic.extra = jSONObject.toString();
                    fullTraceStatistic.pTraceId = requestInfo.pTraceId;
                    fullTraceStatistic.isTargetFinished = true;
                    if (!FullTraceAnalysis.this.isFalcoExtendEnable || fullTraceStatistic.reqFrom != 1 || fullTraceStatistic.isFalcoExtendCommit) {
                        FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
                    } else {
                        FullTraceAnalysis.this.delayCommit(str);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delayCommit(final String str) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.9
            @Override // java.lang.Runnable
            public void run() {
                ALog.m357i(FullTraceAnalysis.TAG, "[delayCommit]", null, "falcoId", str);
                FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                if (fullTraceStatistic == null) {
                    ALog.m357i(FullTraceAnalysis.TAG, "[delayCommit] commit already, return.", null, new Object[0]);
                } else {
                    fullTraceStatistic.isFalcoExtendCommit = true;
                    FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
                }
            }
        }, this.falcoExtendTimeout, TimeUnit.MILLISECONDS);
    }

    private void reportTraceLog(String str, String str2, int i, String str3, String str4, String str5) {
        String strValueOf;
        String string;
        if (!this.mIsTLogTraceEnable || this.mIsTlogTraceError) {
            return;
        }
        try {
            String str6 = TextUtils.isEmpty(str2) ? DXRecyclerLayout.LOAD_MORE_EMPTY : str2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i == 0) {
                strValueOf = "1";
            } else if (i == 1) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(i);
            }
            String str7 = strValueOf;
            String str8 = "";
            if (i == 1) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(TextUtils.isEmpty(str3) ? "" : str3);
                sb.append("_");
                if (!TextUtils.isEmpty(str4)) {
                    str8 = str4;
                }
                sb.append(str8);
                string = sb.toString();
            }
            AdapterForTraceLog.event(str, str6, "AliFulltraceSDK", jCurrentTimeMillis, "request_finish", str7, string, str5);
        } catch (Throwable unused) {
            ALog.m356e(TAG, "[reportTraceLog]error.", null, new Object[0]);
            this.mIsTlogTraceError = true;
        }
    }

    private String generateFalcoId() {
        return Utils.traceId();
    }

    public void addExtraInfo(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.extraInfos.put(str, obj);
    }

    public void setTLogTraceEnable(boolean z) {
        this.mIsTLogTraceEnable = z;
    }

    public void setImportantMtopApi(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                copyOnWriteArrayList.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            ALog.m356e(TAG, "parse important mtop apis error", null, new Object[0]);
        }
        this.importantApis = copyOnWriteArrayList;
    }

    public boolean isImportantMtopUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < this.importantApis.size(); i++) {
            String str2 = this.importantApis.get(i);
            if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public void setImportantNetworkUrl(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                copyOnWriteArrayList.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            ALog.m356e(TAG, "parse important network urls error", null, new Object[0]);
        }
        this.importantNetworkUrls = copyOnWriteArrayList;
    }

    public boolean isImportantNetworkUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < this.importantNetworkUrls.size(); i++) {
            try {
                String str2 = this.importantNetworkUrls.get(i);
                if (!TextUtils.isEmpty(str2) && str.toLowerCase().contains(str2)) {
                    return true;
                }
            } catch (Exception unused) {
                ALog.m356e(TAG, "[isImportantNetworkUrl]error", null, new Object[0]);
            }
        }
        return false;
    }

    public boolean isImportantUser() {
        return this.isImportantUser || SceneIdentifier.getUserType() == 2 || SceneIdentifier.getUserType() == 1;
    }

    public boolean isImportantMtopApi(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.importantApis.contains(str);
    }

    public void log(String str, String str2, String str3, String str4) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("|");
            sb.append(str2);
            sb.append("|");
            sb.append(str3);
            sb.append("|");
            if (!TextUtils.isEmpty(str4)) {
                sb.append(str4);
            }
            AdapterForTLog.loge(FALCO_LOG_TAG, sb.toString());
        } catch (Throwable unused) {
            ALog.m356e(TAG, "log error.", null, new Object[0]);
        }
    }

    public void setImportantUser(boolean z) {
        this.isImportantUser = z;
    }

    public void falcoExtend(final String str, final Map<String, Object> map) {
        ThreadPoolExecutorFactory.submitFullTraceTask(new Runnable() { // from class: com.taobao.analysis.fulltrace.FullTraceAnalysis.10
            @Override // java.lang.Runnable
            public void run() {
                if (FullTraceAnalysis.this.isFalcoExtendEnable) {
                    ALog.m357i(FullTraceAnalysis.TAG, "[falcoExtend]", null, "falcoId", str, "params", map);
                    FullTraceStatistic fullTraceStatistic = (FullTraceStatistic) FullTraceAnalysis.this.requestMap.get(str);
                    if (fullTraceStatistic == null) {
                        return;
                    }
                    try {
                        long jLongValue = ((Long) map.get("preProcessStart")).longValue();
                        long jLongValue2 = ((Long) map.get("postProcessEnd")).longValue();
                        fullTraceStatistic.preProcessStart = jLongValue;
                        fullTraceStatistic.postProcessEnd = jLongValue2;
                        fullTraceStatistic.isFalcoExtendCommit = true;
                        FullTraceAnalysis.this.checkAndCommit(fullTraceStatistic);
                    } catch (Exception unused) {
                        ALog.m356e(FullTraceAnalysis.TAG, "[falcoExtend]params error", null, new Object[0]);
                    }
                }
            }
        });
    }

    public void setFalcoExtendEnable(boolean z) {
        this.isFalcoExtendEnable = z;
    }

    public void setFalcoExtendTimeout(long j) {
        if (j < 0) {
            return;
        }
        this.falcoExtendTimeout = j;
    }

    public void setFalcoSSRMonitorEnable(boolean z) {
        this.isFalcoSSRMonitorEnable = z;
    }

    public void setTimeoutFix(boolean z) {
        this.isTimeoutFix = z;
    }
}
