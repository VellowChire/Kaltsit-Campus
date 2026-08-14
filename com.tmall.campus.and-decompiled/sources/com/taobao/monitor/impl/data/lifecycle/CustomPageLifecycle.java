package com.taobao.monitor.impl.data.lifecycle;

import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.firstframe.FirstFrameCollector;
import com.taobao.monitor.impl.data.fps.FrameRateCollectorManager;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.procedure.BackCalculateResult;
import com.taobao.monitor.procedure.IPage;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CustomPageLifecycle implements IPage.PageLifecycleCallback {
    public boolean isFirstAppear = true;
    public CustomPageLifecycleDispatcher lifeCycleDispatcher;
    public final Page page;

    public CustomPageLifecycle(Page page) {
        this.page = page;
        IDispatcher<?> dispatcher = APMContext.getDispatcher("CUSTOM_PAGE_LIFECYCLE_DISPATCHER");
        if (dispatcher instanceof CustomPageLifecycleDispatcher) {
            this.lifeCycleDispatcher = (CustomPageLifecycleDispatcher) dispatcher;
        }
    }

    @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
    public void onPageCreate(String str, String str2, Map<String, Object> map) {
        GlobalStats.activityStatusManager.setFirst(this.page.getFullPageName());
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.page.setPageName(str);
        this.page.setPageUrl(str2);
        long pageOnCreateTime = this.page.getPageOnCreateTime() > 0 ? this.page.getPageOnCreateTime() : TimeUtils.currentTimeMillis();
        this.page.setOnCreateTime(pageOnCreateTime);
        this.lifeCycleDispatcher.onPageCreate(this.page, map, pageOnCreateTime);
    }

    @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
    public void onPageAppear() {
        if (this.isFirstAppear) {
            this.page.getPageDataSetter().onStage("pageStructureTime", TimeUtils.currentTimeMillis());
        }
        if (this.isFirstAppear) {
            new FirstFrameCollector(this.page).trace();
        }
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onPageAppear(this.page, TimeUtils.currentTimeMillis());
        }
        FrameRateCollectorManager.getInstance().listenSubPage(this.page);
        this.isFirstAppear = false;
    }

    @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
    public void onPageDisappear() {
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.onPageDisappear(this.page, TimeUtils.currentTimeMillis());
        }
        FrameRateCollectorManager.getInstance().unlistenSubPage(this.page);
        if (DynamicConstants.useNewStandard) {
            calculateFSP();
        }
    }

    public final void calculateFSP() {
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.CustomPageLifecycle.1
            @Override // java.lang.Runnable
            public void run() {
                BackCalculateResult backCalculateResultDoBackCalculate;
                IPage.IFspBackCalculator fspBackCalculator = CustomPageLifecycle.this.page.getFspBackCalculator();
                if (fspBackCalculator == null || (backCalculateResultDoBackCalculate = fspBackCalculator.doBackCalculate(CustomPageLifecycle.this.page)) == null || backCalculateResultDoBackCalculate.getCoverageRate() <= 0.7f) {
                    return;
                }
                IDispatcher<?> dispatcher = APMContext.getDispatcher("PAGE_RENDER_DISPATCHER");
                if (dispatcher instanceof RenderDispatcher) {
                    ((RenderDispatcher) dispatcher).onPageCustomVisible(CustomPageLifecycle.this.page, backCalculateResultDoBackCalculate.getFspTimestamp());
                }
            }
        });
    }

    public void onPagePause() {
        calculateFSP();
    }

    @Override // com.taobao.monitor.procedure.IPage.PageLifecycleCallback
    public void onPageDestroy() {
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.onPageDestroy(this.page, TimeUtils.currentTimeMillis());
    }
}
