package com.taobao.android.weex_ability.apm;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.analysis.p1452v3.FalcoBusinessSpan;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.config.IWeexInjectPerformance;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex_ability.WeexAbilityInit;
import com.taobao.android.weex_ability.utils.WXUriUtil;
import com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter;
import com.taobao.android.weex_framework.performance.IWeexApmCalculateListener;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.falco.FalcoLoadActionSpan;
import com.taobao.falco.FalcoViewNavigator;
import com.taobao.monitor.performance.APMAdapterFactoryProxy;
import com.taobao.monitor.performance.IWXApmAdapter;
import com.taobao.monitor.procedure.BackCalculateResult;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.PageManagerProxy;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.monitor.procedure.ViewToken;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public class WeexAPMAdapter implements IWMApmMonitorAdapter {
    public static final String KEY_INSTANCE_ID = "wxInstanceId";
    public static final String KEY_REMOTE_QKING = "wxRemoteQking";
    public static final String KEY_UNI_FIRST_PAINT = "wxUniFirstPaint";
    public static final String KEY_USER_ACTION_T = "wxUserActionT";
    public static int RUM_DELAY_SPAN_TIME = 5000;
    public static boolean sUseRemoteQking = false;
    public String instanceId;
    private IWXApmAdapter mAliHaAdapter;
    private FalcoLoadActionSpan mBizStandardSpan;
    private FalcoBusinessSpan mFalcoBusinessSpan;
    private FalcoViewNavigator.FalcoViewInfo mFalcoViewInfo;
    private FalcoViewNavigator mFalcoViewNavigator;
    private boolean mHasStarted;
    private WeexInstanceImpl mImpl;
    private boolean mIsEmbedPopRUM;
    private IProcedure mLauncherProcedure;
    private FalcoLoadActionSpan mParentSpan;
    private View mRootView;
    private WeakReference<IWeexApmCalculateListener> mWeexApmWeakReference;
    private IWeexInjectPerformance mWeexInjectPerformance;
    private LruCache<Integer, WeexAPMReporter> mApmPerformanceInfoReporter = new LruCache<>(50);
    private volatile boolean mRUMInited = false;
    private volatile boolean mRUMBizSpanInject = false;
    private CopyOnWriteArrayList<RunnableEx> mSpanRunableList = new CopyOnWriteArrayList<>();
    private WeexInstanceConfig.WeexEmbedPresentMode mEmbedMode = WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModeCard;
    private boolean mIsSetDelayFinishTime = false;
    private boolean mIsRUMAddViewEnable = false;
    private boolean mIsRumFinishEarlyEnable = false;
    private boolean mFixApmLeakEnable = false;

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onSubProcedureEvent(String str, String str2) {
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onSubProcedureStage(String str, String str2) {
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void setSubProcedureProperties(String str, String str2, Object obj) {
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void setSubProcedureStats(String str, String str2, double d) {
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onStart(String str, WeexInstanceImpl weexInstanceImpl) {
        if (TextUtils.isEmpty(str) || this.mHasStarted) {
            return;
        }
        this.mIsRUMAddViewEnable = WeexConfigUtil.getRawBoolSwitch("enable-rum-add-view-valid", true, true);
        this.mIsRumFinishEarlyEnable = WeexConfigUtil.getRawBoolSwitch("rum-enable-cancel-delay", true, true);
        this.mFixApmLeakEnable = WeexConfigUtil.getRawBoolSwitch("weex-fix-apm-page-leak", true, true);
        this.instanceId = str;
        this.mImpl = weexInstanceImpl;
        IWXApmAdapter iWXApmAdapterCreateApmAdapter = APMAdapterFactoryProxy.instance().createApmAdapter();
        this.mAliHaAdapter = iWXApmAdapterCreateApmAdapter;
        if (iWXApmAdapterCreateApmAdapter == null) {
            return;
        }
        if (WeexConfigUtil.getRawBoolSwitch("enable-launch-pro-apm", true, true)) {
            this.mLauncherProcedure = ProcedureManagerProxy.PROXY.getLauncherProcedure();
        }
        this.mAliHaAdapter.onStart(str);
        if (Build.VERSION.SDK_INT >= 30) {
            addProperty(KEY_REMOTE_QKING, sUseRemoteQking ? "true" : "false");
        } else {
            addProperty(KEY_REMOTE_QKING, "other");
        }
        this.mHasStarted = true;
    }

    private void initRUMSpan(String str, IWeexInjectPerformance iWeexInjectPerformance, View view, JSONObject jSONObject) {
        this.mRootView = view;
        if (iWeexInjectPerformance != null) {
            this.mWeexInjectPerformance = iWeexInjectPerformance;
            iWeexInjectPerformance.getWeexInjectPerformanceAsync(new IWeexInjectPerformance.SpanAsyncCallback() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.1
                @Override // com.taobao.android.weex.config.IWeexInjectPerformance.SpanAsyncCallback
                public void getInjectSpan(Object obj, Object obj2) {
                    if ((obj instanceof FalcoLoadActionSpan) && (obj2 instanceof FalcoBusinessSpan)) {
                        WeexAPMAdapter.this.mBizStandardSpan = (FalcoLoadActionSpan) obj;
                        WeexAPMAdapter.this.mFalcoBusinessSpan = (FalcoBusinessSpan) obj2;
                        WeexAPMAdapter.this.initWithConsumeSpanData();
                    }
                }
            });
            return;
        }
        final FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            return;
        }
        if (jSONObject.get("embedMode") instanceof WeexInstanceConfig.WeexEmbedPresentMode) {
            this.mEmbedMode = (WeexInstanceConfig.WeexEmbedPresentMode) jSONObject.get("embedMode");
        }
        if (this.mEmbedMode == WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePopup) {
            this.mIsEmbedPopRUM = true;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            String string = jSONObject.getString("bundleUrl");
            FalcoViewNavigator.FalcoViewInfo falcoViewInfo = new FalcoViewNavigator.FalcoViewInfo();
            this.mFalcoViewInfo = falcoViewInfo;
            falcoViewInfo.pageCode = view.hashCode();
            FalcoViewNavigator.FalcoViewInfo falcoViewInfo2 = this.mFalcoViewInfo;
            falcoViewInfo2.isHomePage = false;
            falcoViewInfo2.pageName = "";
            falcoViewInfo2.pageUrl = string;
            falcoViewInfo2.transitionType = "popOver";
            FalcoViewNavigator viewNavigator = falcoTracer.getViewNavigator();
            this.mFalcoViewNavigator = viewNavigator;
            if (viewNavigator != null) {
                viewNavigator.beginTransitionWithViewInfo(this.mFalcoViewInfo);
                this.mFalcoViewNavigator.getViewLoadActionSpan(this.mFalcoViewInfo, new FalcoLoadActionSpan.SpanCallback() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.2
                    @Override // com.taobao.falco.FalcoLoadActionSpan.SpanCallback
                    public void onLoadActionSpan(FalcoLoadActionSpan falcoLoadActionSpan) {
                        WeexAPMAdapter.this.mBizStandardSpan = falcoLoadActionSpan;
                        WeexAPMAdapter.this.mBizStandardSpan.pageCreateStart(Long.valueOf(jCurrentTimeMillis));
                        WeexAPMAdapter.this.mBizStandardSpan.pageCreateEnd(Long.valueOf(jCurrentTimeMillis));
                        WeexAPMAdapter weexAPMAdapter = WeexAPMAdapter.this;
                        weexAPMAdapter.setDelayFinishTime(weexAPMAdapter.mBizStandardSpan);
                        WeexAPMAdapter.this.mFalcoBusinessSpan = falcoTracer.buildSpan("themis_load", "").asChildOf(WeexAPMAdapter.this.mBizStandardSpan).withStartTimestamp(WeexAPMAdapter.this.mBizStandardSpan.startTime()).startBusinessSpan();
                        WeexAPMAdapter.this.initWithConsumeSpanData();
                    }
                });
                view.post(new Runnable() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.3
                    @Override // java.lang.Runnable
                    public void run() {
                        WeexAPMAdapter.this.mFalcoViewNavigator.finishTransitionWithViewInfo(WeexAPMAdapter.this.mFalcoViewInfo);
                    }
                });
                return;
            }
            return;
        }
        falcoTracer.getLoadActionRootSpanAsync(new FalcoLoadActionSpan.SpanCallback() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.4
            @Override // com.taobao.falco.FalcoLoadActionSpan.SpanCallback
            public void onLoadActionSpan(FalcoLoadActionSpan falcoLoadActionSpan) {
                WeexAPMAdapter.this.mParentSpan = falcoLoadActionSpan;
                if (WeexAPMAdapter.this.mEmbedMode == WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePage) {
                    WeexAPMAdapter.this.mBizStandardSpan = falcoLoadActionSpan;
                } else {
                    WeexAPMAdapter.this.mBizStandardSpan = falcoTracer.buildSpan("falco_load", "tap").asChildOf(falcoLoadActionSpan).startLoadActionSpan();
                    if (falcoLoadActionSpan != null) {
                        WeexAPMAdapter.this.mBizStandardSpan.copyPropsFromSpan(falcoLoadActionSpan);
                    }
                }
                WeexAPMAdapter.this.mFalcoBusinessSpan = falcoTracer.buildSpan("themis_load", "").asChildOf(WeexAPMAdapter.this.mBizStandardSpan).withStartTimestamp(WeexAPMAdapter.this.mBizStandardSpan.startTime()).startBusinessSpan();
                if (falcoLoadActionSpan != null) {
                    WeexAPMAdapter.this.mFalcoBusinessSpan.setTag(WeexAPMAdapter.KEY_USER_ACTION_T, Long.valueOf(falcoLoadActionSpan.startTime()));
                }
                WeexAPMAdapter.this.initWithConsumeSpanData();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWithConsumeSpanData() {
        FalcoLoadActionSpan falcoLoadActionSpan;
        this.mRUMInited = true;
        if (this.mFalcoBusinessSpan == null || (falcoLoadActionSpan = this.mBizStandardSpan) == null) {
            return;
        }
        FalcoLoadActionSpan falcoLoadActionSpan2 = this.mParentSpan;
        if (falcoLoadActionSpan2 != null) {
            if (this.mEmbedMode != WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModeCard) {
                setDelayFinishTime(falcoLoadActionSpan2);
            }
        } else {
            setDelayFinishTime(falcoLoadActionSpan);
        }
        this.mBizStandardSpan.techStack("weex");
        WeexInstanceImpl weexInstanceImpl = this.mImpl;
        if (weexInstanceImpl != null) {
            weexInstanceImpl.updateApmTime(WMInstanceApm.Stages.NAV_START, generateUptimeFromCurrentTime(this.mBizStandardSpan.startTime()));
        }
        this.mFalcoBusinessSpan.setTag(KEY_INSTANCE_ID, this.instanceId);
        if (Build.VERSION.SDK_INT >= 30) {
            addProperty(KEY_REMOTE_QKING, sUseRemoteQking ? "true" : "false");
        } else {
            addProperty(KEY_REMOTE_QKING, "other");
        }
        if (this.mSpanRunableList.isEmpty()) {
            return;
        }
        Iterator<RunnableEx> it = this.mSpanRunableList.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelayFinishTime(FalcoLoadActionSpan falcoLoadActionSpan) {
        this.mIsSetDelayFinishTime = true;
        falcoLoadActionSpan.setDelayFinishTime(RUM_DELAY_SPAN_TIME);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onEnd() {
        recordDeviceLevel();
        executeRUMRunable(new RunnableEx() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.5
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexAPMAdapter.this.mWeexInjectPerformance != null) {
                    WeexAPMAdapter.this.mWeexInjectPerformance.onEnd();
                }
                if (WeexAPMAdapter.this.mBizStandardSpan != null && WeexAPMAdapter.this.mEmbedMode != WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePopup && WeexAPMAdapter.this.mEmbedMode != WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePage && WeexAPMAdapter.this.mWeexInjectPerformance == null) {
                    WeexAPMAdapter.this.mBizStandardSpan.finish();
                }
                if (WeexAPMAdapter.this.mFalcoBusinessSpan != null) {
                    WeexAPMAdapter.this.mFalcoBusinessSpan.finish();
                }
                if (!WeexAPMAdapter.this.mIsEmbedPopRUM || WeexAPMAdapter.this.mFalcoViewInfo == null) {
                    return;
                }
                WeexAPMAdapter.this.mFalcoViewInfo.transitionType = C3793d.f5690u;
                if (WeexAPMAdapter.this.mFalcoViewNavigator != null) {
                    WeexAPMAdapter.this.mFalcoViewNavigator.beginTransitionWithViewInfo(WeexAPMAdapter.this.mFalcoViewInfo);
                    WeexAPMAdapter.this.mFalcoViewNavigator.finishTransitionWithViewInfo(WeexAPMAdapter.this.mFalcoViewInfo);
                }
            }
        });
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return;
        }
        iWXApmAdapter.onEnd();
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onRumEnd() {
        executeRUMRunable(new RunnableEx() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.6
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexAPMAdapter.this.mBizStandardSpan != null && WeexAPMAdapter.this.mEmbedMode != WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePopup && WeexAPMAdapter.this.mEmbedMode != WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePage && WeexAPMAdapter.this.mWeexInjectPerformance == null) {
                    WeexAPMAdapter.this.mBizStandardSpan.finish();
                }
                if (WeexAPMAdapter.this.mIsRumFinishEarlyEnable && WeexAPMAdapter.this.mIsSetDelayFinishTime && WeexAPMAdapter.this.mBizStandardSpan != null) {
                    WeexAPMAdapter.this.mBizStandardSpan.cancelDelayFinish();
                }
            }
        });
    }

    private void executeRUMRunable(RunnableEx runnableEx) {
        if (this.mRUMInited) {
            runnableEx.run();
        } else {
            this.mSpanRunableList.add(runnableEx);
        }
    }

    private void addStartupProp(String str, Map<String, Object> map) {
        Object obj = map.get(str);
        if (obj == null) {
            return;
        }
        this.mAliHaAdapter.addProperty(str, obj);
        MUSLog.m78525e("StartUpAPM", "prop:" + str + ", val: " + obj);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onEvent(String str, Object obj) {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return;
        }
        iWXApmAdapter.onEvent(str, obj);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onStage(String str, long j) {
        onRUMStageExecute(str, j);
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter != null) {
            iWXApmAdapter.onStage(str, j);
        }
        IProcedure iProcedure = this.mLauncherProcedure;
        if (iProcedure != null) {
            iProcedure.stage(str, j);
        }
    }

    private void onRUMStageExecute(final String str, final long j) {
        if (this.mFalcoBusinessSpan == null) {
            this.mSpanRunableList.add(new RunnableEx() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.7
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexAPMAdapter.this.onRUMStage(str, j);
                }
            });
        } else {
            onRUMStage(str, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRUMStage(String str, long j) {
        if (this.mFalcoBusinessSpan != null) {
            long jGenerateTimeStampFromUptime = generateTimeStampFromUptime(j);
            if (this.mBizStandardSpan != null) {
                if (WMInstanceApm.KEY_PAGE_STAGES_CUSTOM_START_TIME.equals(str)) {
                    if (!this.mRUMBizSpanInject) {
                        this.mBizStandardSpan.userActionStart(Long.valueOf(j));
                    }
                    this.mFalcoBusinessSpan.setTag(KEY_USER_ACTION_T, Long.valueOf(j));
                } else if (WMInstanceApm.KEY_PAGE_STAGES_STANDARD_CONTAINER_START.equals(str)) {
                    if (!this.mRUMBizSpanInject) {
                        this.mBizStandardSpan.containerInitStart(Long.valueOf(j));
                    }
                } else if (WMInstanceApm.KEY_PAGE_STAGES_DOWN_BUNDLE_START.equals(str)) {
                    this.mBizStandardSpan.mainDocRequestStart(Long.valueOf(jGenerateTimeStampFromUptime));
                } else if (WMInstanceApm.KEY_PAGE_STAGES_DOWN_BUNDLE_END.equals(str)) {
                    this.mBizStandardSpan.mainDocRequestEnd(Long.valueOf(jGenerateTimeStampFromUptime));
                } else if (KEY_UNI_FIRST_PAINT.equals(str)) {
                    this.mBizStandardSpan.pageFcpTime(Long.valueOf(jGenerateTimeStampFromUptime));
                } else if (WMInstanceApm.KEY_PAGE_STAGES_RASTER_INTERACTION_OPT.equals(str)) {
                    this.mBizStandardSpan.pageFspTime(Long.valueOf(jGenerateTimeStampFromUptime));
                } else if (WMInstanceApm.KEY_PAGE_STAGES_RASTER_INTERACTION_SCREEN_RATIO.equals(str)) {
                    this.mBizStandardSpan.pageFFSPTime(Long.valueOf(jGenerateTimeStampFromUptime));
                } else if (WMInstanceApm.KEY_PAGE_STAGES_FFSP.equals(str) && this.mIsRUMAddViewEnable) {
                    this.mRootView.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
                }
            }
            if (WMInstanceApm.KEY_PAGE_STAGES_CUSTOM_START_TIME.equals(str) || WMInstanceApm.KEY_PAGE_STAGES_STANDARD_CONTAINER_START.equals(str) || WMInstanceApm.KEY_PAGE_STAGES_FPS.equals(str)) {
                this.mFalcoBusinessSpan.setTag(str, Long.valueOf(j));
            } else {
                this.mFalcoBusinessSpan.setTag(str, Long.valueOf(jGenerateTimeStampFromUptime));
            }
        }
    }

    public long generateTimeStampFromUptime(long j) {
        if (j > 0) {
            return (System.currentTimeMillis() - SystemClock.uptimeMillis()) + j;
        }
        return 0L;
    }

    private long generateUptimeFromCurrentTime(long j) {
        if (j > 0) {
            return (SystemClock.uptimeMillis() - System.currentTimeMillis()) + j;
        }
        return 0L;
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void addProperty(String str, Object obj) {
        onRUMAddProperty(str, obj);
        IProcedure iProcedure = this.mLauncherProcedure;
        if (iProcedure != null) {
            iProcedure.addProperty(str, obj);
        }
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter != null) {
            iWXApmAdapter.addProperty(str, obj);
        }
    }

    private void onRUMAddProperty(final String str, final Object obj) {
        if (this.mFalcoBusinessSpan != null) {
            onRUMBizTag(str, obj.toString());
        } else {
            this.mSpanRunableList.add(new RunnableEx() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.8
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexAPMAdapter.this.onRUMBizTag(str, obj.toString());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRUMBizTag(String str, String str2) {
        if (WMInstanceApm.KEY_PAGE_PROPERTIES_BUNDLE_URL.equals(str)) {
            this.mBizStandardSpan.pageUrl(str2);
        }
        if (WMInstanceApm.KEY_PAGE_PROPERTIES_RUM_PAGE_TYPE.equals(str)) {
            this.mBizStandardSpan.pageType(str2);
        }
        if (WMInstanceApm.KEY_PAGE_PROPERTIES_IS_FIRST_LOAD.equals(str)) {
            this.mBizStandardSpan.firstLoad("true".equals(str2));
        }
        this.mFalcoBusinessSpan.setTag(str, str2);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void addStats(String str, double d) {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return;
        }
        iWXApmAdapter.addStatistic(str, d);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onAppear() {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return;
        }
        iWXApmAdapter.onStart();
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onDisappear() {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return;
        }
        iWXApmAdapter.onStop();
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public String parseReportUrl(String str) {
        String realNameFromNameOrUrl = WXUriUtil.getRealNameFromNameOrUrl(str, false);
        return TextUtils.isEmpty(realNameFromNameOrUrl) ? "emptyParseUrl" : realNameFromNameOrUrl;
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void addBiz(String str, Map<String, Object> map) {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter != null) {
            iWXApmAdapter.addBiz(str, map);
        }
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public String toProcedureString() {
        IWXApmAdapter iWXApmAdapter = this.mAliHaAdapter;
        if (iWXApmAdapter == null) {
            return "";
        }
        return iWXApmAdapter.toProcedureString();
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void onWindowAttached(final int i, View view, JSONObject jSONObject, IWeexInjectPerformance iWeexInjectPerformance, final IWeexApmCalculateListener iWeexApmCalculateListener) {
        if (this.mFixApmLeakEnable) {
            PageManagerProxy.PROXY.getPage(view).setFspBackCalculator(view, new IPage.IFspBackCalculator() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.9
                @Override // com.taobao.monitor.procedure.IPage.IFspBackCalculator
                public BackCalculateResult doBackCalculate(IPage iPage) {
                    try {
                        return WeexAPMAdapter.this.getBackCalculateResult(i, iWeexApmCalculateListener, iPage);
                    } catch (Throwable th) {
                        MUSLog.m78527e("WeexAPMAdapter report error", th);
                        return null;
                    }
                }
            });
        } else {
            PageManagerProxy.PROXY.getPageGroup(view).setFspBackCalculator(view, new IPage.IFspBackCalculator() { // from class: com.taobao.android.weex_ability.apm.WeexAPMAdapter.10
                @Override // com.taobao.monitor.procedure.IPage.IFspBackCalculator
                public BackCalculateResult doBackCalculate(IPage iPage) {
                    try {
                        return WeexAPMAdapter.this.getBackCalculateResult(i, iWeexApmCalculateListener, iPage);
                    } catch (Throwable th) {
                        MUSLog.m78527e("WeexAPMAdapter report error", th);
                        return null;
                    }
                }
            });
        }
        pageApmOnStage(i, "wxAttachWindowIntervalOpt", SystemClock.uptimeMillis());
        initRUMSpan(String.valueOf(i), iWeexInjectPerformance, view, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BackCalculateResult getBackCalculateResult(int i, IWeexApmCalculateListener iWeexApmCalculateListener, IPage iPage) {
        long j;
        float f;
        long j2;
        if (this.mApmPerformanceInfoReporter == null) {
            this.mApmPerformanceInfoReporter = new LruCache<>(50);
        }
        WeexAPMReporter weexAPMReporter = this.mApmPerformanceInfoReporter.get(Integer.valueOf(i));
        if (weexAPMReporter == null) {
            weexAPMReporter = new WeexAPMReporter();
            this.mApmPerformanceInfoReporter.put(Integer.valueOf(i), weexAPMReporter);
        }
        LruCache<Integer, WeexAPMReporter> lruCache = this.mApmPerformanceInfoReporter;
        if (lruCache != null) {
            weexAPMReporter = lruCache.get(Integer.valueOf(i));
        }
        HashMap<String, String> firstScreenInfo = weexAPMReporter != null ? weexAPMReporter.getFirstScreenInfo() : null;
        if (firstScreenInfo == null) {
            firstScreenInfo = iWeexApmCalculateListener.getWeexFirstScreenInfo();
            if (weexAPMReporter != null) {
                weexAPMReporter.setFirstScreenInfo(firstScreenInfo);
            }
        }
        if (firstScreenInfo == null) {
            return null;
        }
        String str = firstScreenInfo.get("false".equals(WeexConfigUtil.getRawStringByKey("enable_apm_align_native_algorithm")) ? "raster_end_time_interval_opt" : "end_time_interval_opt");
        if (TextUtils.isEmpty(str)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                j = -1;
            }
        }
        if (TextUtils.isEmpty(firstScreenInfo.get("area_coverage"))) {
            f = 0.0f;
        } else {
            try {
                f = Long.parseLong(r14) / 100.0f;
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
                f = 0.0f;
            }
        }
        BackCalculateResult backCalculateResult = new BackCalculateResult(j, f);
        for (Map.Entry<String, String> entry : firstScreenInfo.entrySet()) {
            if ("timeline".equals(entry.getKey())) {
                String str2 = firstScreenInfo.get("timeline");
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject object = JSON.parseObject(str2);
                        if (object != null) {
                            for (Map.Entry<String, Object> entry2 : object.entrySet()) {
                                if (entry2.getValue() instanceof JSONObject) {
                                    Object obj = ((JSONObject) entry2.getValue()).get("interval");
                                    if (obj instanceof BigDecimal) {
                                        iPage.getPageDataSetter().onStage("wxUni" + entry2.getKey(), ((BigDecimal) obj).longValue());
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } else {
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    try {
                        j2 = Long.parseLong(value);
                    } catch (NumberFormatException unused) {
                        j2 = -1;
                    }
                    if (j2 > 0) {
                        if ("end_time_interval_opt".equals(entry.getKey())) {
                            iPage.getPageDataSetter().onStage(WMInstanceApm.KEY_PAGE_STAGES_INTERACTION_OPT, j2);
                        } else if ("raster_end_time_interval_opt".equals(entry.getKey())) {
                            iPage.getPageDataSetter().onStage("wxRasterEndTimeIntervalOpt", j2);
                            iPage.getPageDataSetter().onStage(WMInstanceApm.KEY_PAGE_STAGES_RASTER_INTERACTION_OPT, j2);
                        } else {
                            iPage.getPageDataSetter().onStage(entry.getKey(), j2);
                        }
                    }
                }
            }
        }
        WeexAPMReporter weexAPMReporter2 = this.mApmPerformanceInfoReporter.get(Integer.valueOf(i));
        if (weexAPMReporter2 != null) {
            for (Map.Entry<String, Long> entry3 : weexAPMReporter2.getPerformanceInfo().entrySet()) {
                iPage.getPageDataSetter().onStage(entry3.getKey(), entry3.getValue().longValue());
            }
            for (Map.Entry<String, String> entry4 : weexAPMReporter2.getPropertyInfo().entrySet()) {
                iPage.getPageDataSetter().addProperty(entry4.getKey(), entry4.getValue());
            }
            for (Map.Entry<String, JSONObject> entry5 : weexAPMReporter2.getBizInfo().entrySet()) {
                iPage.getPageDataSetter().addBiz(entry5.getKey(), entry5.getValue());
            }
        }
        return backCalculateResult;
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void pageApmOnStage(int i, String str, long j) {
        if (this.mApmPerformanceInfoReporter == null) {
            this.mApmPerformanceInfoReporter = new LruCache<>(50);
        }
        WeexAPMReporter weexAPMReporter = this.mApmPerformanceInfoReporter.get(Integer.valueOf(i));
        if (weexAPMReporter == null) {
            weexAPMReporter = new WeexAPMReporter();
            this.mApmPerformanceInfoReporter.put(Integer.valueOf(i), weexAPMReporter);
        }
        weexAPMReporter.getPerformanceInfo().put(str, Long.valueOf(j));
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void pageApmAddProperty(int i, String str, String str2) {
        if (this.mApmPerformanceInfoReporter == null) {
            this.mApmPerformanceInfoReporter = new LruCache<>(50);
        }
        WeexAPMReporter weexAPMReporter = this.mApmPerformanceInfoReporter.get(Integer.valueOf(i));
        if (weexAPMReporter == null) {
            weexAPMReporter = new WeexAPMReporter();
            this.mApmPerformanceInfoReporter.put(Integer.valueOf(i), weexAPMReporter);
        }
        weexAPMReporter.getPropertyInfo().put(str, str2);
    }

    @Override // com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter
    public void pageApmAddBiz(int i, String str, JSONObject jSONObject) {
        if (this.mApmPerformanceInfoReporter == null) {
            this.mApmPerformanceInfoReporter = new LruCache<>(50);
        }
        WeexAPMReporter weexAPMReporter = this.mApmPerformanceInfoReporter.get(Integer.valueOf(i));
        if (weexAPMReporter == null) {
            weexAPMReporter = new WeexAPMReporter();
            this.mApmPerformanceInfoReporter.put(Integer.valueOf(i), weexAPMReporter);
        }
        if (weexAPMReporter.getBizInfo().get(str) != null) {
            weexAPMReporter.getBizInfo().get(str).putAll(jSONObject);
        } else {
            weexAPMReporter.getBizInfo().put(str, jSONObject);
        }
    }

    private void recordDeviceLevel() {
        addProperty("wxDeviceLevel", Integer.valueOf(WeexAbilityInit.getDeviceLevel()));
    }
}
