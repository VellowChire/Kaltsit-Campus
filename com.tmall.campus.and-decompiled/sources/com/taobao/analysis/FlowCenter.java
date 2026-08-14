package com.taobao.analysis;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.taobao.analysis.flow.AbnormalFlowReport;
import com.taobao.analysis.flow.BackgroundFlowReport;
import com.taobao.analysis.flow.DayFlowReport;
import com.taobao.analysis.flow.PageFlowReport;
import com.taobao.analysis.flow.SingleFlowReport;
import com.taobao.analysis.flow.UtFlowReport;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.NWFullTracePlugin;
import com.taobao.analysis.monitor.AbnormalFlowMonitor;
import com.taobao.analysis.monitor.JankContinuousMonitor;
import com.taobao.analysis.p1452v3.FalcoGlobal;
import com.taobao.analysis.p1452v3.Tracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.NetAnalyUtils;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.IAppPreferences;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class FlowCenter {
    public static volatile FlowCenter flowCenter;
    public static final AtomicInteger integer = new AtomicInteger(0);
    public static volatile boolean isMainProcess;
    public String curPageActivityName;
    public String curPageWebviewUrl;
    public ScheduledThreadPoolExecutor scheduleThreadPoolExecutor;
    public boolean isBackground = false;
    public final InnerListener innerListener = new InnerListener();
    public AtomicBoolean isApmInited = new AtomicBoolean(false);

    public FlowCenter() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactory() { // from class: com.taobao.analysis.FlowCenter.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "FLOWCENTER:" + FlowCenter.integer.getAndIncrement());
            }
        });
        this.scheduleThreadPoolExecutor = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(120L, TimeUnit.SECONDS);
        this.scheduleThreadPoolExecutor.allowCoreThreadTimeOut(true);
        checkApmInitStatus();
        UemAnalysis.setAnalysisDelegate(FullTraceAnalysis.getInstance());
        FalcoGlobal.setContext(GlobalAppRuntimeInfo.getContext());
        Tracer.getInstance().init();
        NWFullTracePlugin.register();
        AbnormalFlowMonitor.getMonitorInstance().init();
        try {
            AbnormalFlowMonitor.getAbnormalFlowConfig("falco");
            OrangeConfig.getInstance().registerListener(new String[]{"falco"}, new OrangeConfigListenerV1() { // from class: com.taobao.analysis.FlowCenter.2
                @Override // com.taobao.orange.OrangeConfigListenerV1
                public void onConfigUpdate(String str, boolean z) {
                    boolean z2;
                    AbnormalFlowReport.getAbnormalFlowConfig("falco");
                    try {
                        String config = OrangeConfig.getInstance().getConfig("falco", "full_trace_tlog_enable", null);
                        if (!TextUtils.isEmpty(config)) {
                            FullTraceAnalysis.getInstance().setTLogTraceEnable(Boolean.valueOf(config).booleanValue());
                        }
                    } catch (Exception e) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e, new Object[0]);
                    }
                    try {
                        String config2 = OrangeConfig.getInstance().getConfig("falco", "important_mtop_apis", null);
                        if (!TextUtils.isEmpty(config2)) {
                            FullTraceAnalysis.getInstance().setImportantMtopApi(config2);
                        }
                    } catch (Exception e2) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e2, new Object[0]);
                    }
                    try {
                        String config3 = OrangeConfig.getInstance().getConfig("falco", "background_flow_max_minute_value", null);
                        if (!TextUtils.isEmpty(config3)) {
                            BackgroundFlowReport.setBackgroundFlowMaxMinuteValue(Integer.valueOf(config3).intValue());
                        }
                    } catch (Exception e3) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e3, new Object[0]);
                    }
                    try {
                        String config4 = OrangeConfig.getInstance().getConfig("falco", "background_flow_monitor", null);
                        if (!TextUtils.isEmpty(config4)) {
                            BackgroundFlowReport.setBackgroundFlowReportMonitor(Boolean.valueOf(config4).booleanValue());
                        }
                    } catch (Exception e4) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e4, new Object[0]);
                    }
                    try {
                        String config5 = OrangeConfig.getInstance().getConfig("falco", "important_network_urls", null);
                        if (!TextUtils.isEmpty(config5)) {
                            FullTraceAnalysis.getInstance().setImportantNetworkUrl(config5);
                        }
                    } catch (Exception e5) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e5, new Object[0]);
                    }
                    Tracer.getInstance().updateRemoteConfig("falco");
                    try {
                        String config6 = OrangeConfig.getInstance().getConfig("falco", "important_utdids", null);
                        if (!TextUtils.isEmpty(config6)) {
                            JSONArray jSONArray = new JSONArray(config6);
                            int i = 0;
                            while (true) {
                                if (i >= jSONArray.length()) {
                                    z2 = false;
                                    break;
                                } else {
                                    if (GlobalAppRuntimeInfo.getUtdid().equals(jSONArray.getString(i))) {
                                        z2 = true;
                                        break;
                                    }
                                    i++;
                                }
                            }
                            FullTraceAnalysis.getInstance().setImportantUser(z2);
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String config7 = OrangeConfig.getInstance().getConfig("falco", "falco_extend_enable", null);
                        if (!TextUtils.isEmpty(config7)) {
                            FullTraceAnalysis.getInstance().setFalcoExtendEnable(Boolean.valueOf(config7).booleanValue());
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        String config8 = OrangeConfig.getInstance().getConfig("falco", "mtop_ssr_ut_enable", null);
                        if (!TextUtils.isEmpty(config8)) {
                            FullTraceAnalysis.getInstance().setFalcoSSRMonitorEnable(Boolean.valueOf(config8).booleanValue());
                        }
                    } catch (Exception unused3) {
                    }
                    try {
                        String config9 = OrangeConfig.getInstance().getConfig("falco", "falco_extend_timeout", null);
                        if (!TextUtils.isEmpty(config9)) {
                            FullTraceAnalysis.getInstance().setFalcoExtendTimeout(Long.valueOf(config9).longValue());
                        }
                    } catch (Exception unused4) {
                    }
                    try {
                        String config10 = OrangeConfig.getInstance().getConfig("falco", "fix_timeout_clean", null);
                        if (!TextUtils.isEmpty(config10)) {
                            FullTraceAnalysis.getInstance().setTimeoutFix(Boolean.valueOf(config10).booleanValue());
                        }
                    } catch (Exception unused5) {
                    }
                    try {
                        String config11 = OrangeConfig.getInstance().getConfig("falco", "channel_flow_monitor", null);
                        if (!TextUtils.isEmpty(config11)) {
                            SingleFlowReport.getInstance().setChannelFlowMonitorEnable(Boolean.valueOf(config11).booleanValue());
                        }
                    } catch (Exception e6) {
                        ALog.m355e("falco.FlowCenter", "[onConfigUpdate]error", null, e6, new Object[0]);
                    }
                    try {
                        String config12 = OrangeConfig.getInstance().getConfig("falco", "jankContinuous_host_whitelist", null);
                        if (!TextUtils.isEmpty(config12)) {
                            JankContinuousMonitor.getInstance().setHostWhiteList(config12);
                        }
                    } catch (Exception unused6) {
                    }
                    try {
                        String config13 = OrangeConfig.getInstance().getConfig("falco", "jankContinuous_exclude_biz_codes", null);
                        if (!TextUtils.isEmpty(config13)) {
                            JankContinuousMonitor.getInstance().setExcludeBizCodes(config13);
                        }
                    } catch (Exception unused7) {
                    }
                    try {
                        String config14 = OrangeConfig.getInstance().getConfig("falco", "jankContinuous_threshold", null);
                        if (!TextUtils.isEmpty(config14)) {
                            JankContinuousMonitor.getInstance().setJankThreshold(Float.valueOf(config14).floatValue());
                        }
                    } catch (Exception unused8) {
                    }
                    try {
                        String config15 = OrangeConfig.getInstance().getConfig("falco", "jankContinuous_check_interval", null);
                        if (!TextUtils.isEmpty(config15)) {
                            JankContinuousMonitor.getInstance().setJankCheckInterval(Long.valueOf(config15).longValue());
                        }
                    } catch (Exception unused9) {
                    }
                    AbnormalFlowMonitor.getAbnormalFlowConfig("falco");
                }
            });
            AbnormalFlowReport.getAbnormalFlowConfig("falco");
        } catch (Exception unused) {
        }
    }

    public static FlowCenter getInstance() {
        if (flowCenter == null) {
            synchronized (FlowCenter.class) {
                try {
                    if (flowCenter == null) {
                        flowCenter = new FlowCenter();
                    }
                } finally {
                }
            }
        }
        return flowCenter;
    }

    public final void initWithContext(Context context) {
        synchronized (FlowCenter.class) {
            try {
                if (NetAnalyUtils.context == null) {
                    NetAnalyUtils.context = context.getApplicationContext();
                    this.innerListener.register();
                    ALog.m354d("falco.FlowCenter", "initWithContext: innerListener.register", null, new Object[0]);
                    isMainProcess = NetAnalyUtils.isMainProcess();
                    if (!isMainProcess) {
                        this.scheduleThreadPoolExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.taobao.analysis.FlowCenter.3
                            @Override // java.lang.Runnable
                            public void run() {
                                FlowCenter.this.tryCommitStatFlow();
                            }
                        }, 300000L, 300000L, TimeUnit.MILLISECONDS);
                    }
                    SceneIdentifier.setContext(NetAnalyUtils.context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public class InnerListener implements NetworkStatusHelper.INetworkStatusChangeListener {
        public InnerListener() {
        }

        public void register() {
            NetworkStatusHelper.addStatusChangeListener(this);
        }

        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.m354d("falco.FlowCenter", "onNetworkStatusChanged", null, new Object[0]);
            NetAnalyUtils.checkNetworkStatus();
        }
    }

    public void commitFlow(Context context, String str, String str2, String str3, long j, long j2) {
        commitFlow(context, str, str2, str3, this.curPageActivityName, this.curPageWebviewUrl, j, j2);
    }

    public void commitFlow(final int i, final String str, final String str2, final long j, final long j2, final long j3, final long j4) {
        if (j == 0 && j2 == 0) {
            return;
        }
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.4
            @Override // java.lang.Runnable
            public void run() {
                FlowCenter.this.checkApmInitStatus();
                int i2 = i;
                if (i2 == 1 || i2 == 2) {
                    ALog.m354d("NetworkAnalysis", "start AbnormalFlowMonitor", null, new Object[0]);
                    AbnormalFlowMonitor.getMonitorInstance().putData(str, FlowCenter.this.curPageActivityName, str2, FlowCenter.this.isBackground, j, j2, i);
                } else if (BackgroundFlowReport.isBackgroundFlowReportMonitor()) {
                    ALog.m354d("NetworkAnalysis", "start BgFlowMonitor", null, new Object[0]);
                    BackgroundFlowReport.getInstance().commitBackgroundFlowReport(FlowCenter.this.isBackground, str2, j, j2, j3, j4);
                }
            }
        });
    }

    public final void commitFlow(final Context context, final String str, final String str2, final String str3, final String str4, final String str5, final long j, final long j2) {
        if (j == 0 && j2 == 0) {
            return;
        }
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.5
            @Override // java.lang.Runnable
            public void run() {
                if (context == null) {
                    return;
                }
                if (NetAnalyUtils.context == null) {
                    FlowCenter.this.initWithContext(context);
                }
                FlowCenter.this.checkApmInitStatus();
                if (!"ut".equals(str)) {
                    SingleFlowReport.getInstance().commitFlow(str, FlowCenter.this.isBackground, str2, str3, str4, str5, j, j2);
                } else {
                    UtFlowReport.getInstance().commitUtFlow(j, j2);
                }
                DayFlowReport.getInstance().commitFlow(str, FlowCenter.this.isBackground, str3, j, j2);
                if (FlowCenter.isMainProcess) {
                    PageFlowReport.getInstance().commitPageFlow(str4, j, j2);
                    AbnormalFlowReport.getInstance().commitAbnormalFlow(str, str4, str3, FlowCenter.this.isBackground, j, j2);
                }
            }
        });
    }

    public final void enterBackground() {
        if (NetAnalyUtils.isLogger) {
            Log.i("falco.FlowCenter", "enterBackground");
        }
        this.isBackground = true;
        this.curPageActivityName = "";
        this.curPageWebviewUrl = "";
        this.scheduleThreadPoolExecutor.execute(new Runnable() { // from class: com.taobao.analysis.FlowCenter.6
            @Override // java.lang.Runnable
            public void run() {
                FlowCenter.this.tryCommitStatFlow();
            }
        });
    }

    public final void enterForeground() {
        if (NetAnalyUtils.isLogger) {
            Log.i("falco.FlowCenter", "enterForeground");
        }
        this.isBackground = false;
        AbnormalFlowReport.getInstance().setEnterAppPoint();
        AbnormalFlowMonitor.getMonitorInstance().setStartAppTime();
    }

    public final void tryCommitStatFlow() {
        UtFlowReport.getInstance().tryCommitUtFlow();
        DayFlowReport.getInstance().tryCommitDayFlow(true);
        if (isMainProcess) {
            PageFlowReport.getInstance().tryCommitPageFlow();
            AbnormalFlowReport.getInstance().tryCommitAbnormalFlow(true);
        }
    }

    public void createConnectCount(String str, String str2, String str3) {
        if (this.isBackground) {
            BackgroundFlowReport.getInstance().createConnectCount(str, str2, str3);
        }
    }

    public final boolean checkApmInitStatus() {
        if (ApmManager.getAppPreferences() == IAppPreferences.DEFAULT) {
            return false;
        }
        if (this.isApmInited.compareAndSet(false, true)) {
            ApmManager.addApmEventListener(new IApmEventListener() { // from class: com.taobao.analysis.FlowCenter.7
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i) {
                    if (i == 1) {
                        FlowCenter.this.enterBackground();
                    } else if (i == 2) {
                        FlowCenter.this.enterForeground();
                        BackgroundFlowReport.getInstance().commitNetworkInfoBackground();
                    }
                }
            });
            ApmManager.addActivityLifecycle(new OnActivityLifeCycle() { // from class: com.taobao.analysis.FlowCenter.8
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    if (activity != null) {
                        FlowCenter.this.curPageActivityName = activity.getLocalClassName();
                        PageFlowReport.getInstance().updatePageEnterPoint(FlowCenter.this.curPageActivityName);
                        Intent intent = activity.getIntent();
                        if (intent != null) {
                            FlowCenter.this.curPageWebviewUrl = NetAnalyUtils.convertUrl(intent.getStringExtra("URL_REFERER_ORIGIN"));
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    if (activity != null) {
                        FlowCenter.this.curPageActivityName = activity.getLocalClassName();
                        PageFlowReport.getInstance().updatePageExitPoint(FlowCenter.this.curPageActivityName);
                    }
                }
            }, false);
        }
        return true;
    }
}
