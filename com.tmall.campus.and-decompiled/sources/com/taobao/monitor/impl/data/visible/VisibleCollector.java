package com.taobao.monitor.impl.data.visible;

import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.launcher.PageList;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FirstFrameDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.PageLeaveDispatcher;
import com.taobao.monitor.procedure.NotifyApm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class VisibleCollector implements CustomPageLifecycleDispatcher.CustomPageLifecycle, ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, PageLeaveDispatcher.PageLeaveListener, NotifyApm.OuterEventReceiver, FirstFrameDispatcher.FirstFrameListener {
    public final Map<Page, Boolean> hasCreatedMap = new HashMap();
    public final Map<Page, Boolean> hasAppearedMap = new HashMap();
    public final Map<Page, Boolean> hasDisappearedMap = new HashMap();
    public final Map<Page, BaseVisibleCalculator> calculatorMap = new HashMap();
    public final Map<Page, BaseVisibleCalculator> triggeredCalculatorMap = new HashMap();

    @Override // com.taobao.monitor.impl.trace.FirstFrameDispatcher.FirstFrameListener
    public void firstMsgAfterFirstDraw(Page page, long j) {
    }

    public VisibleCollector() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER");
        if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
            ((ApplicationBackgroundChangedDispatcher) dispatcher).addListener(this);
        }
        IDispatcher<?> dispatcher2 = DispatcherManager.getDispatcher("PAGE_LEAVE_DISPATCHER");
        if (dispatcher2 instanceof PageLeaveDispatcher) {
            ((PageLeaveDispatcher) dispatcher2).addListener(this);
        }
        IDispatcher<?> dispatcher3 = DispatcherManager.getDispatcher("PAGE_FIRST_FRAME_DISPATCHER");
        if (dispatcher3 instanceof FirstFrameDispatcher) {
            ((FirstFrameDispatcher) dispatcher3).addListener(this);
        }
        NotifyApm.getInstance().addOuterEventReceiver(2, this);
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageCreate(Page page, Map<String, Object> map, long j) {
        this.hasCreatedMap.put(page, Boolean.TRUE);
        if (this.calculatorMap.containsKey(page)) {
            return;
        }
        this.calculatorMap.put(page, new AutoVisibleCalculator(page));
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageAppear(Page page, long j) {
        BaseVisibleCalculator baseVisibleCalculator;
        this.hasAppearedMap.put(page, Boolean.TRUE);
        if (PageList.inCalculateBlackList(page.getFullPageName()) || (baseVisibleCalculator = this.calculatorMap.get(page)) == null) {
            return;
        }
        baseVisibleCalculator.startPageCalculateExecutor(page.getPageRootView(), j);
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDisappear(Page page, long j) {
        this.hasDisappearedMap.put(page, Boolean.TRUE);
        BaseVisibleCalculator baseVisibleCalculator = this.calculatorMap.get(page);
        if (baseVisibleCalculator != null) {
            baseVisibleCalculator.stopPageCalculateExecutor();
        }
        BaseVisibleCalculator baseVisibleCalculator2 = this.triggeredCalculatorMap.get(page);
        if (baseVisibleCalculator2 != null) {
            baseVisibleCalculator2.stopPageCalculateExecutor();
        }
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDestroy(Page page, long j) {
        BaseVisibleCalculator baseVisibleCalculator = this.calculatorMap.get(page);
        if (baseVisibleCalculator != null) {
            if (isLifecycleMiss(page)) {
                baseVisibleCalculator.errorNotify(-6);
            }
            baseVisibleCalculator.stopPageCalculateExecutor();
        }
        this.hasCreatedMap.remove(page);
        this.hasAppearedMap.remove(page);
        this.hasDisappearedMap.remove(page);
        this.calculatorMap.remove(page);
        this.triggeredCalculatorMap.remove(page);
    }

    public final boolean isLifecycleMiss(Page page) {
        Boolean bool = Boolean.TRUE;
        return (bool.equals(this.hasCreatedMap.get(page)) && bool.equals(this.hasAppearedMap.get(page)) && bool.equals(this.hasDisappearedMap.get(page))) ? false : true;
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        if (i == 0) {
            this.hasAppearedMap.clear();
            this.hasDisappearedMap.clear();
            ArrayList arrayList = new ArrayList(this.calculatorMap.keySet());
            this.calculatorMap.clear();
            this.triggeredCalculatorMap.clear();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Page page = (Page) arrayList.get(i2);
                if (page != null) {
                    this.calculatorMap.put(page, new AutoVisibleCalculator(page));
                }
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.PageLeaveDispatcher.PageLeaveListener
    public void onLeave(Page page, int i, long j) {
        BaseVisibleCalculator baseVisibleCalculator;
        if (page == null || (baseVisibleCalculator = this.calculatorMap.get(page)) == null) {
            return;
        }
        if (i == -5) {
            baseVisibleCalculator.errorNotify(-5);
        } else if (i == -4) {
            baseVisibleCalculator.errorNotify(-4);
        } else {
            if (i != -3) {
                return;
            }
            baseVisibleCalculator.errorNotify(-3);
        }
    }
}
