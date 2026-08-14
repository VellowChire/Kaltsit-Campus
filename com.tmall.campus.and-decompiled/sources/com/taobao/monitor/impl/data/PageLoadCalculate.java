package com.taobao.monitor.impl.data;

import android.text.TextUtils;
import android.view.View;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.calculator.CalculateResult;
import com.taobao.monitor.impl.data.calculator.CanvasCalculator;
import com.taobao.monitor.impl.data.calculator.ICalculator;
import com.taobao.monitor.impl.data.calculator.ShadowCalculator;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.launcher.PageList;
import com.taobao.monitor.impl.util.TimeUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class PageLoadCalculate implements Runnable {
    public WeakReference<View> containRef;
    public IPageLoadPercent lifecycle;
    public final Page page;
    public volatile boolean stopped = false;

    public interface IPageLoadPercent {
        void pageLoadPercent(float f, long j);

        void pageRootViewChanged(View view);
    }

    public PageLoadCalculate(View view, Page page) {
        this.containRef = new WeakReference<>(view);
        this.page = page;
    }

    public void setLifecycle(IPageLoadPercent iPageLoadPercent) {
        this.lifecycle = iPageLoadPercent;
    }

    public void execute() {
        Global.instance().getAsyncUiHandler().postDelayed(this, 50L);
    }

    public void stop() {
        this.stopped = true;
        Global.instance().getAsyncUiHandler().removeCallbacks(this);
        Global.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.PageLoadCalculate.1
            @Override // java.lang.Runnable
            public void run() {
                PageLoadCalculate.this.lifecycle = null;
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.stopped) {
            return;
        }
        View view = this.containRef.get();
        if (view == null) {
            stop();
            return;
        }
        try {
            View viewFindViewById = view.findViewById(GlobalStats.contentId);
            if (viewFindViewById == null) {
                viewFindViewById = view;
            }
            if (viewFindViewById.getHeight() * viewFindViewById.getWidth() != 0) {
                calculateDraw(viewFindViewById, view);
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
        Global.instance().getAsyncUiHandler().postDelayed(this, 75L);
    }

    public final void calculateDraw(View view, View view2) {
        String fullPageName;
        ICalculator shadowCalculator;
        if (this.lifecycle == null) {
            return;
        }
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        if (DynamicConstants.use8060) {
            shadowCalculator = new ShadowCalculator(this.page);
        } else {
            if (this.page.isActivityPage() || this.page.isFragmentPage()) {
                fullPageName = this.page.getFullPageName();
            } else {
                fullPageName = this.page.getPageName();
            }
            if (!TextUtils.isEmpty(fullPageName) && PageList.inCanvasPage(fullPageName)) {
                shadowCalculator = new CanvasCalculator();
            } else {
                shadowCalculator = new ShadowCalculator(this.page);
            }
        }
        shadowCalculator.updateView(view, view2);
        CalculateResult calculateResultCalculate = shadowCalculator.calculate();
        View changedPageRootView = calculateResultCalculate.getChangedPageRootView();
        if (changedPageRootView != null) {
            this.containRef = new WeakReference<>(changedPageRootView);
            this.lifecycle.pageRootViewChanged(changedPageRootView);
            run();
            return;
        }
        this.lifecycle.pageLoadPercent(calculateResultCalculate.isEditFocus() ? 1.0f : calculateResultCalculate.getPageLoadPercent(), jCurrentTimeMillis);
    }
}
