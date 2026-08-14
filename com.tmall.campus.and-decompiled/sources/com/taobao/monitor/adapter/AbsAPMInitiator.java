package com.taobao.monitor.adapter;

import android.app.Application;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.View;
import com.ali.p018ha.datahub.BizSubscriber;
import com.ali.p018ha.datahub.DataHub;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1574uc.webview.export.WebView;
import com.p1580ut.mini.internal.UTTeamWork;
import com.taobao.android.ab.api.ABGlobal;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.dinamicx.DXRenderPipeline;
import com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory;
import com.taobao.monitor.APMLauncher;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.ProcedureLauncher;
import com.taobao.monitor.adapter.common.TBAPMConstants;
import com.taobao.monitor.adapter.data.network.TBNetworkMonitor;
import com.taobao.monitor.adapter.init.ParamCache;
import com.taobao.monitor.adapter.logger.LoggerAdapter;
import com.taobao.monitor.adapter.network.RealtimeTmqUploadSender;
import com.taobao.monitor.adapter.network.TBRestSender;
import com.taobao.monitor.adapter.test.AliAPMBridge;
import com.taobao.monitor.adapter.test.H5ProcedureGetterBridge;
import com.taobao.monitor.common.IHandlerThreadMaker;
import com.taobao.monitor.common.ThreadUtils;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.AbsWebView;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.WebViewProxy;
import com.taobao.monitor.impl.data.utsession.IUTSession;
import com.taobao.monitor.impl.data.utsession.UTSessionProxy;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.impl.util.TopicUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.network.NetworkSenderProxy;
import com.taobao.monitor.performance.common.ParseUtil;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbsAPMInitiator implements Serializable {
    private static final String TAG = "AbsAPMInitiator";
    private final long apmStartTime = TimeUtils.currentTimeMillis();
    private final long cpuStartTime = SystemClock.currentThreadTimeMillis();

    public void initExpendLauncher(Application application) {
    }

    public abstract void initPage(Application application);

    public void init(Application application, HashMap<String, Object> map) {
        if (TBAPMConstants.init) {
            return;
        }
        initAPMFunction(application, map);
        TBAPMConstants.init = true;
    }

    private void initAPMFunction(Application application, HashMap<String, Object> map) {
        initParams(application, map);
        initThread();
        initDataLogger();
        ParamCache.load(application);
        initEnv(map);
        initAPMLauncher(application, map);
        initNetwork();
        initSender();
        initDataHub();
        initLauncherProcedure();
        initWebView();
        initExpendLauncher(application);
        initUTSession(map);
    }

    public void initParams(Application application, HashMap<String, Object> map) {
        if (TBAPMConstants.needApmSpeed) {
            DynamicConstants.needFixedScrollHitchThreshold = ABGlobal.isFeatureOpened(application, "apmFixedScrollHitchThreshold");
        }
        Global globalInstance = Global.instance();
        globalInstance.setContext(application);
        Object obj = map.get("userId");
        if (obj != null) {
            TBAPMAdapterProperty.onProperty("sid", map.get("sid"));
            TBAPMAdapterProperty.onProperty("userId", obj);
        }
        TBAPMAdapterProperty.onProperty("isLoginSessionValid", map.get("checkSessionInvalid"));
        globalInstance.setTtid(ParseUtil.getSafeString(map.get("ttid"), null));
    }

    private void initThread() {
        if (TBAPMConstants.needTBExecutor) {
            ThreadUtils.setVacantHandlerThreadMaker(new IHandlerThreadMaker() { // from class: com.taobao.monitor.adapter.AbsAPMInitiator.1
                @Override // com.taobao.monitor.common.IHandlerThreadMaker
                public HandlerThread make(String str) {
                    return HandlerThreadFactory.handlerThread(str);
                }
            });
        }
    }

    private void initDataLogger() {
        DataLoggerUtils.setDataLogger(new LoggerAdapter());
    }

    private void initNetwork() {
        try {
            TBNetworkMonitor.init();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void initSender() {
        NetworkSenderProxy.instance().addSender(new TBRestSender());
        if (TextUtils.isEmpty(TBAPMConstants.sRealtimeTraceId)) {
            return;
        }
        NetworkSenderProxy.instance().addSender(new RealtimeTmqUploadSender());
    }

    private void initWebView() {
        if (TBAPMConstants.needWindVane) {
            WVPluginManager.registerPlugin("H5ProcedureGetterBridge", H5ProcedureGetterBridge.class, false);
            WVPluginManager.registerPlugin("AliAPMBridge", AliAPMBridge.class, false);
            WebViewProxy.INSTANCE.setReal(new AbsWebView() { // from class: com.taobao.monitor.adapter.AbsAPMInitiator.2
                @Override // com.taobao.monitor.impl.data.IWebView
                public boolean isWebView(View view) {
                    return view instanceof WebView;
                }

                @Override // com.taobao.monitor.impl.data.AbsWebView
                public int getProgress(View view) {
                    return ((WebView) view).getProgress();
                }
            });
        }
    }

    private void initLauncherProcedure() {
        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(TopicUtils.getFullTopic("/startup"), new ProcedureConfig.Builder().setIndependent(false).setUpload(true).setParentNeedStats(false).setParent(null).build());
        iProcedureCreateProcedure.begin();
        ProcedureGlobal.PROCEDURE_MANAGER.setLauncherProcedure(iProcedureCreateProcedure);
        IProcedure iProcedureCreateProcedure2 = ProcedureFactoryProxy.PROXY.createProcedure("/APMSelf", new ProcedureConfig.Builder().setIndependent(false).setUpload(false).setParentNeedStats(false).setParent(iProcedureCreateProcedure).build());
        iProcedureCreateProcedure2.begin();
        iProcedureCreateProcedure2.addProperty(AKConst.KEY_IS_MAIN, Boolean.valueOf(Looper.getMainLooper().getThread() == Thread.currentThread()));
        iProcedureCreateProcedure2.addProperty(DXRenderPipeline.THREAD_NAME, Thread.currentThread().getName());
        iProcedureCreateProcedure2.stage("taskStart", this.apmStartTime);
        iProcedureCreateProcedure2.stage("cpuStartTime", this.cpuStartTime);
        TBAPMAdapterSubTaskManager.transferPendingTasks();
        TBAPMAdapterProperty.transferPendingTasks();
        iProcedureCreateProcedure2.stage("taskEnd", TimeUtils.currentTimeMillis());
        iProcedureCreateProcedure2.stage("cpuEndTime", SystemClock.currentThreadTimeMillis());
        iProcedureCreateProcedure2.end();
    }

    private static void initEnv(Map<String, Object> map) {
        try {
            Number number = (Number) map.get("envIndex");
            if (number != null) {
                if (number.intValue() != 0 && number.intValue() != 1 && number.intValue() != 2) {
                    return;
                }
                TBAPMConstants.envIndex = number.intValue();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void initAPMLauncher(Application application, HashMap<String, Object> map) {
        initPage(application);
        ProcedureLauncher.init(application, map);
        APMLauncher.init(application, map);
    }

    private void initDataHub() {
        if (TBAPMConstants.needDatahub) {
            DataHub.getInstance().init(new BizSubscriber() { // from class: com.taobao.monitor.adapter.AbsAPMInitiator.3
                @Override // com.ali.p018ha.datahub.BizSubscriber
                public void pub(final String str, final HashMap<String, String> map) {
                    if (MediationConstant.RIT_TYPE_SPLASH.equals(str)) {
                        GlobalStats.hasSplash = true;
                    }
                    async(new Runnable() { // from class: com.taobao.monitor.adapter.AbsAPMInitiator.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            HashMap map2;
                            if ("afc".equals(str) && (map2 = map) != null) {
                                DataLoggerUtils.log(AbsAPMInitiator.TAG, str, map2);
                            }
                            IProcedure currentProcedures = DataHubProcedureGroupHelper.getCurrentProcedures();
                            if (currentProcedures != null) {
                                currentProcedures.addBiz(str, map);
                            }
                        }
                    });
                }

                public final void async(Runnable runnable) {
                    Global.instance().handler().post(runnable);
                }
            });
        }
    }

    private void initUTSession(HashMap<String, Object> map) {
        if (ParseUtil.parseBoolean(map.get("needUT"), true)) {
            UTSessionProxy.getInstance().setReal(new IUTSession() { // from class: com.taobao.monitor.adapter.AbsAPMInitiator.4
                @Override // com.taobao.monitor.impl.data.utsession.IUTSession
                public String getUtsid() {
                    return UTTeamWork.getInstance().getUtsid();
                }
            });
        }
    }
}
