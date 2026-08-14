package com.taobao.monitor.impl.processor.weex;

import android.os.SystemClock;
import com.ali.alihadeviceevaluator.AliHAHardware;
import com.taobao.application.common.ApmManager;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.processor.AbsProcessor;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher;
import com.taobao.monitor.impl.trace.FPSDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.ImageStageDispatcher;
import com.taobao.monitor.impl.trace.NetworkStageDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.impl.util.TopicUtils;
import com.taobao.monitor.network.ProcedureLifecycleImpl;
import com.taobao.monitor.performance.IWXApmAdapter;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureConfig;
import com.taobao.monitor.procedure.ProcedureFactoryProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WeexProcessor extends AbsProcessor implements IWXApmAdapter, FPSDispatcher.FPSListener, ApplicationLowMemoryDispatcher.LowMemoryListener, ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, ImageStageDispatcher.IImageStageListener, NetworkStageDispatcher.INetworkStageListener, RenderDispatcher.PageRenderStandard {
    public IDispatcher backgroundChangedDispatcher;
    public IDispatcher fpsDispatcher;
    public int imageCanceledCount;
    public int imageFailedCount;
    public int imageRequestedCount;
    public int imageSuccessCount;

    @Deprecated
    public long loadStartTime;
    public IDispatcher lowMemoryDispatcher;
    public int networkCanceledCount;
    public int networkFailedCount;
    public int networkRequestedCount;
    public int networkSuccessCount;
    public final IProcedure procedure;
    public final String type;
    public IDispatcher usableDispatcher;
    public List<Integer> fpsList = new ArrayList();
    public int jankCount = 0;
    public int movieJankCount = 0;
    public int movieBigJankCount = 0;
    public boolean isVisible = true;
    public boolean isFirstFullUsable = true;
    public boolean isFirstDraw = true;
    public boolean isFirstFullVisible = true;
    public boolean isStopped = false;

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void blockFps(int i) {
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageCustomVisible(Page page, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageLoadError(Page page, int i) {
    }

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void scrollHitchRate(int i) {
    }

    public WeexProcessor(String str) {
        this.type = str;
        ProcedureConfig procedureConfigBuild = new ProcedureConfig.Builder().setIndependent(true).setUpload(true).setParentNeedStats(true).setParent(null).build();
        this.procedure = ProcedureFactoryProxy.PROXY.createProcedure(TopicUtils.getFullTopic("/" + str), procedureConfigBuild);
        this.lowMemoryDispatcher = getDispatcher("APPLICATION_LOW_MEMORY_DISPATCHER");
        this.fpsDispatcher = getDispatcher("ACTIVITY_FPS_DISPATCHER");
        this.backgroundChangedDispatcher = getDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER");
        this.usableDispatcher = getDispatcher("PAGE_RENDER_DISPATCHER");
    }

    @Override // com.taobao.monitor.impl.processor.AbsProcessor
    public void startProcessor(long j) {
        super.startProcessor(j);
        this.loadStartTime = TimeUtils.currentTimeMillis();
        this.procedure.begin();
        this.procedure.addProperty("timestampInterval", Long.valueOf(System.currentTimeMillis() - SystemClock.uptimeMillis()));
        this.procedure.stage("procedureStartTime", TimeUtils.currentTimeMillis());
        this.lowMemoryDispatcher.addListener(this);
        this.fpsDispatcher.addListener(this);
        this.backgroundChangedDispatcher.addListener(this);
        this.usableDispatcher.addListener(this);
    }

    @Override // com.taobao.monitor.impl.processor.AbsProcessor
    public void stopProcessor() {
        if (!this.isStopped) {
            this.procedure.stage("procedureEndTime", TimeUtils.currentTimeMillis());
            this.procedure.addStatistic("fps", this.fpsList.toString());
            this.procedure.addStatistic("jankCount", Integer.valueOf(this.jankCount));
            this.procedure.addStatistic("movieJankCount", Integer.valueOf(this.movieJankCount));
            this.procedure.addStatistic("movieBigJankCount", Integer.valueOf(this.movieBigJankCount));
            this.procedure.addProperty("deviceLevel", Integer.valueOf(ApmManager.getAppPreferences().getInt("deviceLevel", -1)));
            if (DynamicConstants.needWxEndRuntimeInfo) {
                AliHAHardware aliHAHardware = AliHAHardware.getInstance();
                this.procedure.addProperty("runtimeLevel", Integer.valueOf(aliHAHardware.getOutlineInfo().runtimeLevel));
                this.procedure.addProperty("cpuUsageOfDevcie", Float.valueOf(aliHAHardware.getCpuInfo().cpuUsageOfDevcie));
                this.procedure.addProperty("memoryRuntimeLevel", Integer.valueOf(aliHAHardware.getMemoryInfo().runtimeLevel));
            }
            this.procedure.addStatistic("imgLoadCount", Integer.valueOf(this.imageRequestedCount));
            this.procedure.addStatistic("imgLoadSuccessCount", Integer.valueOf(this.imageSuccessCount));
            this.procedure.addStatistic("imgLoadFailCount", Integer.valueOf(this.imageFailedCount));
            this.procedure.addStatistic("imgLoadCancelCount", Integer.valueOf(this.imageCanceledCount));
            this.procedure.addStatistic("networkRequestCount", Integer.valueOf(this.networkRequestedCount));
            this.procedure.addStatistic("networkRequestSuccessCount", Integer.valueOf(this.networkSuccessCount));
            this.procedure.addStatistic("networkRequestFailCount", Integer.valueOf(this.networkFailedCount));
            this.procedure.addStatistic("networkRequestCancelCount", Integer.valueOf(this.networkCanceledCount));
            this.lowMemoryDispatcher.removeListener(this);
            this.fpsDispatcher.removeListener(this);
            this.backgroundChangedDispatcher.removeListener(this);
            this.usableDispatcher.removeListener(this);
            this.procedure.end();
            super.stopProcessor();
        }
        this.isStopped = true;
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onStart(String str) {
        startProcessor(TimeUtils.currentTimeMillis());
        this.procedure.addProperty("instanceId", str);
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onEnd() {
        stopProcessor();
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onEvent(String str, Object obj) {
        HashMap map = new HashMap();
        map.put(str, obj);
        this.procedure.event(str, map);
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onStage(String str, long j) {
        this.procedure.stage(str, j);
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void addProperty(String str, Object obj) {
        this.procedure.addProperty(str, obj);
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void addStatistic(String str, double d) {
        this.procedure.addStatistic(str, Double.valueOf(d));
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void addBiz(String str, Map<String, Object> map) {
        this.procedure.addBiz(str, map);
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onStart() {
        this.isVisible = true;
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public void onStop() {
        this.isVisible = false;
    }

    @Override // com.taobao.monitor.performance.IWXApmAdapter
    public String toProcedureString() {
        return ProcedureLifecycleImpl.doSendData(ProcedureGlobal.PROCEDURE_MANAGER.getValue(this.procedure));
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationLowMemoryDispatcher.LowMemoryListener
    public void onLowMemory() {
        HashMap map = new HashMap(1);
        map.put("timestamp", Long.valueOf(TimeUtils.currentTimeMillis()));
        this.procedure.event("onLowMemory", map);
    }

    @Override // com.taobao.monitor.impl.trace.FPSDispatcher.FPSListener
    public void frameDataPerSecond(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.fpsList.size() >= 200 || !this.isVisible) {
            return;
        }
        this.jankCount += i2;
        this.movieJankCount = this.movieJankCount + i3 + i4;
        this.fpsList.add(Integer.valueOf(i));
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        if (i == 1) {
            HashMap map = new HashMap(1);
            map.put("timestamp", Long.valueOf(j));
            this.procedure.event("foreground2Background", map);
        } else {
            HashMap map2 = new HashMap(1);
            map2.put("timestamp", Long.valueOf(j));
            this.procedure.event("background2Foreground", map2);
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

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageRenderStart(Page page, long j) {
        if (this.isFirstDraw && this.isVisible && page.isActivityPage()) {
            this.procedure.addProperty("pageInitDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("renderStartTime", j);
            this.isFirstDraw = false;
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageRenderPercent(Page page, float f, long j) {
        if (this.isVisible && page.isActivityPage()) {
            this.procedure.addProperty("onRenderPercent", Float.valueOf(f));
            this.procedure.addProperty("drawPercentTime", Long.valueOf(j));
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageVisible(Page page, long j) {
        if (this.isFirstFullVisible && this.isVisible && page.isActivityPage()) {
            this.procedure.addProperty("displayDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("displayedTime", j);
            this.isFirstFullVisible = false;
        }
    }

    @Override // com.taobao.monitor.impl.trace.RenderDispatcher.PageRenderStandard
    public void onPageInteractive(Page page, long j) {
        if (this.isFirstFullUsable && this.isVisible && page.isActivityPage()) {
            this.procedure.addProperty("interactiveDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.addProperty("loadDuration", Long.valueOf(j - this.loadStartTime));
            this.procedure.stage("interactiveTime", j);
            this.isFirstFullUsable = false;
        }
    }
}
