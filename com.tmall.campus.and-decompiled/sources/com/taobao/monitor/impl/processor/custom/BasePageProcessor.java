package com.taobao.monitor.impl.processor.custom;

import android.text.TextUtils;
import android.view.FrameMetrics;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.common.config.SamplingConfig;
import com.taobao.monitor.impl.processor.AbsProcessor;
import com.taobao.monitor.impl.processor.launcher.PageList;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FPSDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.impl.trace.LooperHeavyMsgDispatcher;
import com.taobao.monitor.impl.trace.MemoryDispatcher;
import com.taobao.monitor.impl.trace.NetworkStageDispatcher;
import com.taobao.monitor.impl.trace.PageLeaveDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.impl.util.TopicUtils;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BasePageProcessor extends AbsProcessor implements CustomPageLifecycleDispatcher.CustomPageLifecycle, IPage.PageBeginStandard, IPage.PageDataSetter, RenderDispatcher.PageRenderStandard, FPSDispatcher.FPSListener, ApplicationLowMemoryDispatcher.LowMemoryListener, ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, WindowEventDispatcher.OnEventListener, ImageStageDispatcher.IImageStageListener, NetworkStageDispatcher.INetworkStageListener, PageLeaveDispatcher.PageLeaveListener, BatteryDispatcher.BatteryListener {
    public ApplicationBackgroundChangedDispatcher backgroundChangedDispatcher;
    public BatteryDispatcher batteryDispatcher;
    public WindowEventDispatcher eventDispatcher;
    public FPSDispatcher fpsDispatcher;
    public int imageCanceledCount;
    public ImageStageDispatcher imageDispatcher;
    public int imageFailedCount;
    public int imageRequestedCount;
    public int imageSuccessCount;
    public LooperHeavyMsgDispatcher looperHeavyMsgDispatcher;
    public ApplicationLowMemoryDispatcher lowMemoryDispatcher;
    public MemoryDispatcher memoryDispatcher;
    public int networkCanceledCount;
    public NetworkStageDispatcher networkDispatcher;
    public int networkFailedCount;
    public int networkRequestedCount;
    public int networkSuccessCount;
    public final Page page;
    public PageLeaveDispatcher pageLeaveDispatcher;
    public CustomPageLifecycleDispatcher pageLifecycleDispatcher;
    public IProcedure procedure;
    public RenderDispatcher renderDispatcher;
    public boolean isVisible = true;
    public final List<Integer> fpsList = new ArrayList();
    public final List<Integer> scrollFpsList = new ArrayList();
    public final List<Integer> blockFps = new ArrayList();
    public int frozenFrameCount = 0;
    public int slowFrameCount = 0;
    public int jankCount = 0;
    public int movieJankCount = 0;
    public int movieBigJankCount = 0;
    public final List<FrameMetrics> frozenFrameMetricsList = new ArrayList();
    public final List<Integer> hitchRateList = new ArrayList();
    public int mainThreadBlockCount = 0;
    public final Map<String, List<Object>> statsMap = new HashMap();

    public abstract void onLeave(String str, long j);

    public abstract void processPageAppear(long j);

    public abstract void processPageCreate(String str, String str2, Map<String, Object> map, long j);

    public abstract void processPageCustomVisible(long j);

    public abstract void processPageDestroy(long j);

    public abstract void processPageDisappear(long j);

    public abstract void processPageInteractive(long j);

    public abstract void processPageLoadError(int i);

    public abstract void processPageRenderPercent(float f, long j);

    public abstract void processPageRenderStart(long j);

    public abstract void processPageVisible(long j);

    public BasePageProcessor(Page page) {
        this.page = page;
        watchLifecycle();
        initProcedure();
    }

    public void watchLifecycle() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("CUSTOM_PAGE_LIFECYCLE_DISPATCHER");
        if (dispatcher instanceof CustomPageLifecycleDispatcher) {
            this.pageLifecycleDispatcher = (CustomPageLifecycleDispatcher) dispatcher;
        }
        if (DispatcherManager.isEmpty(this.pageLifecycleDispatcher)) {
            return;
        }
        this.pageLifecycleDispatcher.addListener(this);
    }

    public void initProcedure() {
        boolean z = false;
        ProcedureConfig.Builder parent = new ProcedureConfig.Builder().setPageSession(this.page.getPageSession()).setIndependent(false).setUpload(true).setParentNeedStats(true).setParent(null);
        if ((!DynamicConstants.closeSampleOnGrey || !Global.instance().isGreyPackage()) && DynamicConstants.needFilteredPageTag && !SamplingConfig.inPage(this.page.getFullPageName())) {
            z = true;
        }
        IProcedure iProcedureCreateProcedure = ProcedureFactoryProxy.PROXY.createProcedure(TopicUtils.getFullTopic("/pageLoad"), parent.setFilteredTag(z).build());
        this.procedure = iProcedureCreateProcedure;
        iProcedureCreateProcedure.begin();
        ProcedureGlobal.PROCEDURE_MANAGER.putProcedure(this.page, this.procedure);
    }

    public void initDispatcher() {
        IDispatcher<?> dispatcher = getDispatcher("WINDOW_EVENT_DISPATCHER");
        if (dispatcher instanceof WindowEventDispatcher) {
            this.eventDispatcher = (WindowEventDispatcher) dispatcher;
        }
        IDispatcher<?> dispatcher2 = getDispatcher("APPLICATION_LOW_MEMORY_DISPATCHER");
        if (dispatcher2 instanceof ApplicationLowMemoryDispatcher) {
            this.lowMemoryDispatcher = (ApplicationLowMemoryDispatcher) dispatcher2;
        }
        IDispatcher<?> dispatcher3 = getDispatcher("ACTIVITY_FPS_DISPATCHER");
        if (dispatcher3 instanceof FPSDispatcher) {
            this.fpsDispatcher = (FPSDispatcher) dispatcher3;
        }
        IDispatcher<?> dispatcher4 = getDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER");
        if (dispatcher4 instanceof ApplicationBackgroundChangedDispatcher) {
            this.backgroundChangedDispatcher = (ApplicationBackgroundChangedDispatcher) dispatcher4;
        }
        IDispatcher<?> dispatcher5 = getDispatcher("NETWORK_STAGE_DISPATCHER");
        if (dispatcher5 instanceof NetworkStageDispatcher) {
            this.networkDispatcher = (NetworkStageDispatcher) dispatcher5;
        }
        IDispatcher<?> dispatcher6 = getDispatcher("IMAGE_STAGE_DISPATCHER");
        if (dispatcher6 instanceof ImageStageDispatcher) {
            this.imageDispatcher = (ImageStageDispatcher) dispatcher6;
        }
        IDispatcher<?> dispatcher7 = getDispatcher("PAGE_RENDER_DISPATCHER");
        if (dispatcher7 instanceof RenderDispatcher) {
            this.renderDispatcher = (RenderDispatcher) dispatcher7;
        }
        IDispatcher<?> dispatcher8 = getDispatcher("PAGE_LEAVE_DISPATCHER");
        if (dispatcher8 instanceof PageLeaveDispatcher) {
            this.pageLeaveDispatcher = (PageLeaveDispatcher) dispatcher8;
        }
        IDispatcher<?> dispatcher9 = getDispatcher("LOOPER_HEAVY_MSG_DISPATCHER");
        if (dispatcher9 instanceof LooperHeavyMsgDispatcher) {
            this.looperHeavyMsgDispatcher = (LooperHeavyMsgDispatcher) dispatcher9;
        }
        IDispatcher<?> dispatcher10 = getDispatcher("BATTERY_DISPATCHER");
        if (dispatcher10 instanceof BatteryDispatcher) {
            this.batteryDispatcher = (BatteryDispatcher) dispatcher10;
        }
        IDispatcher<?> dispatcher11 = getDispatcher("CLOCKED_MEMORY_DISPATCHER");
        if (dispatcher11 instanceof MemoryDispatcher) {
            this.memoryDispatcher = (MemoryDispatcher) dispatcher11;
        }
        if (!DispatcherManager.isEmpty(this.lowMemoryDispatcher)) {
            this.lowMemoryDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.eventDispatcher)) {
            this.eventDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.fpsDispatcher)) {
            this.fpsDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.backgroundChangedDispatcher)) {
            this.backgroundChangedDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.networkDispatcher)) {
            this.networkDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.imageDispatcher)) {
            this.imageDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.renderDispatcher)) {
            this.renderDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.pageLeaveDispatcher)) {
            this.pageLeaveDispatcher.addListener(this);
        }
        if (!DispatcherManager.isEmpty(this.looperHeavyMsgDispatcher)) {
            this.looperHeavyMsgDispatcher.addListener(this);
        }
        if (DispatcherManager.isEmpty(this.batteryDispatcher)) {
            return;
        }
        this.batteryDispatcher.addListener(this);
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageCreate(Page page, Map<String, Object> map, long j) {
        if (isTargetPage(page)) {
            initDispatcher();
            startProcessor(j);
            processPageCreate(page.getPageName(), page.getPageUrl(), map, j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageAppear(Page page, long j) {
        if (isTargetPage(page)) {
            this.isVisible = true;
            processPageAppear(j);
            if (DispatcherManager.isEmpty(this.memoryDispatcher)) {
                return;
            }
            this.memoryDispatcher.addListener(this);
        }
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDisappear(Page page, long j) {
        if (isTargetPage(page)) {
            this.isVisible = false;
            processPageDisappear(j);
            if (DispatcherManager.isEmpty(this.memoryDispatcher)) {
                return;
            }
            this.memoryDispatcher.removeListener(this);
        }
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDestroy(Page page, long j) {
        if (isTargetPage(page)) {
            processPageDestroy(j);
            postStopProcessor();
        }
    }

    @Override // com.taobao.monitor.impl.processor.AbsProcessor
    public void stopProcessor() {
        super.stopProcessor();
        if (!DispatcherManager.isEmpty(this.pageLifecycleDispatcher)) {
            this.pageLifecycleDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.memoryDispatcher)) {
            this.memoryDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.lowMemoryDispatcher)) {
            this.lowMemoryDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.eventDispatcher)) {
            this.eventDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.fpsDispatcher)) {
            this.fpsDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.backgroundChangedDispatcher)) {
            this.backgroundChangedDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.imageDispatcher)) {
            this.imageDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.networkDispatcher)) {
            this.networkDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.renderDispatcher)) {
            this.renderDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.pageLeaveDispatcher)) {
            this.pageLeaveDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.looperHeavyMsgDispatcher)) {
            this.looperHeavyMsgDispatcher.removeListener(this);
        }
        if (!DispatcherManager.isEmpty(this.batteryDispatcher)) {
            this.batteryDispatcher.removeListener(this);
        }
        ProcedureGlobal.PROCEDURE_MANAGER.removeProcedure(this.page);
        updateDataWhenStop();
    }

    public final void updateDataWhenStop() {
        for (Map.Entry<String, List<Object>> entry : this.statsMap.entrySet()) {
            this.procedure.addStatistic(entry.getKey(), entry.getValue());
        }
    }

    public void resetCached() {
        this.fpsList.clear();
        this.scrollFpsList.clear();
        this.blockFps.clear();
        this.frozenFrameCount = 0;
        this.slowFrameCount = 0;
        this.jankCount = 0;
        this.movieJankCount = 0;
        this.movieBigJankCount = 0;
        this.frozenFrameMetricsList.clear();
        this.hitchRateList.clear();
        this.mainThreadBlockCount = 0;
        this.statsMap.clear();
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageRenderStart(Page page, long j) {
        if (isTargetPage(page)) {
            processPageRenderStart(j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageRenderPercent(Page page, float f, long j) {
        if (isTargetPage(page)) {
            processPageRenderPercent(f, j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageVisible(Page page, long j) {
        if (isTargetPage(page)) {
            processPageVisible(j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageCustomVisible(Page page, long j) {
        if (isTargetPage(page)) {
            processPageCustomVisible(j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageInteractive(Page page, long j) {
        if (isTargetPage(page)) {
            processPageInteractive(j);
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageLoadError(Page page, int i) {
        if (isTargetPage(page)) {
            processPageLoadError(i);
        }
    }

    @Override // com.taobao.monitor.impl.trace.ImageStageDispatcher.IImageStageListener
    public void onImageStage(int i) {
        if (this.isVisible) {
            if (i == 0) {
                this.imageRequestedCount++;
                return;
            }
            if (i == 1) {
                this.imageSuccessCount++;
            } else if (i == 2) {
                this.imageFailedCount++;
            } else if (i == 3) {
                this.imageCanceledCount++;
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.NetworkStageDispatcher.INetworkStageListener
    public void onNetworkStage(int i) {
        if (this.isVisible) {
            if (i == 0) {
                this.networkRequestedCount++;
                return;
            }
            if (i == 1) {
                this.networkSuccessCount++;
            } else if (i == 2) {
                this.networkFailedCount++;
            } else if (i == 3) {
                this.networkCanceledCount++;
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void frameDataPerSecond(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.fpsList.size() < 200 && this.isVisible) {
            this.fpsList.add(Integer.valueOf(i));
        }
        if ("fingerScroll".equals(str) && this.scrollFpsList.size() < 200 && this.isVisible) {
            this.jankCount += i2;
            this.movieJankCount += i3;
            this.movieBigJankCount += i4;
            this.frozenFrameCount += i5;
            this.slowFrameCount += i6;
            this.scrollFpsList.add(Integer.valueOf(i));
        }
    }

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void blockFps(int i) {
        if (this.blockFps.size() >= 200 || !this.isVisible) {
            return;
        }
        this.blockFps.add(Integer.valueOf(i));
    }

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void scrollHitchRate(int i) {
        if (this.hitchRateList.size() >= 200 || !this.isVisible) {
            return;
        }
        this.hitchRateList.add(Integer.valueOf(i));
    }

    public boolean isTargetPage(Page page) {
        return page != null && page == this.page;
    }

    @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
    public void onStage(String str, long j) {
        this.procedure.stage(str, j);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
    public void addStatisticListElement(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        List<Object> arrayList = this.statsMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.statsMap.put(str, arrayList);
        }
        arrayList.add(obj);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
    public void addProperty(String str, Object obj) {
        this.procedure.addProperty(str, obj);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageDataSetter
    public void addBiz(String str, Map<String, Object> map) {
        this.procedure.addBiz(str, map);
    }

    @Override // com.taobao.monitor.impl.trace.PageLeaveDispatcher.PageLeaveListener
    public void onLeave(Page page, int i, long j) {
        if (isTargetPage(page)) {
            if (i == -5) {
                onLeave("jumpNextPage", j);
                return;
            }
            if (i == -4) {
                onLeave(C3793d.f5690u, j);
                postStopProcessor();
            } else {
                if (i != -3) {
                    return;
                }
                onLeave("F2B", j);
                postStopProcessor();
                createBg2FgProcedure();
            }
        }
    }

    public final void createBg2FgProcedure() {
        if (PageList.inBg2FgFillInProcedure(this.page.getFullPageName()) || PageList.inBg2FgFillInProcedure(this.page.getPageName())) {
            Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.processor.custom.BasePageProcessor.1
                @Override // java.lang.Runnable
                public void run() {
                    BasePageProcessor.this.watchLifecycle();
                    BasePageProcessor.this.initProcedure();
                    BasePageProcessor.this.initDispatcher();
                    BasePageProcessor.this.resetFlag();
                    if (!DispatcherManager.isEmpty(BasePageProcessor.this.renderDispatcher)) {
                        BasePageProcessor.this.renderDispatcher.removeListener(BasePageProcessor.this);
                    }
                    long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                    BasePageProcessor.this.startProcessor(jCurrentTimeMillis);
                    BasePageProcessor basePageProcessor = BasePageProcessor.this;
                    basePageProcessor.processPageCreate(basePageProcessor.page.getPageName(), BasePageProcessor.this.page.getPageUrl(), new HashMap(), jCurrentTimeMillis);
                    BasePageProcessor.this.procedure.addProperty("loadType", "supplementary");
                }
            });
        }
    }
}
