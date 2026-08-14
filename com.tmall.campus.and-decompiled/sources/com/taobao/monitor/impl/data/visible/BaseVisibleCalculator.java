package com.taobao.monitor.impl.data.visible;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.taobao.android.launcher.bootstrap.tao.ability.dispatch.SensitiveRunnable;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.PageLoadCalculate;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.launcher.PageCalculateThreshold;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseVisibleCalculator implements Runnable, SensitiveRunnable, PageLoadCalculate.IPageLoadPercent, WindowEventDispatcher.OnEventListener {
    public final Page page;
    public volatile PageLoadCalculate pageLoadCalculate;
    public WindowEventDispatcher windowEventDispatcher;
    public float oldDrawPercent = 0.0f;
    public boolean visibleDispatched = false;
    public int count = 0;
    public float DownX = 0.0f;
    public float DownY = 0.0f;
    public float moveX = 0.0f;
    public float moveY = 0.0f;
    public boolean isStopped = false;
    public volatile boolean isPageLoadCreated = false;
    public boolean usableDispatched = false;
    public final Runnable timeoutRunnable = new Runnable() { // from class: com.taobao.monitor.impl.data.visible.BaseVisibleCalculator.1
        @Override // java.lang.Runnable
        public void run() {
            BaseVisibleCalculator.this.onStopByStatus(-1);
            BaseVisibleCalculator.this.releasePageLoadCalculate();
        }
    };

    public abstract void onCalculate2Interactive(long j);

    public abstract void onCalculate2Visible(long j);

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
    }

    public abstract void onReleaseCalculate();

    public abstract void onStartPageCalculate(long j);

    public abstract void onStopByStatus(int i);

    public abstract void onVisiblePercentChange(float f, long j);

    public BaseVisibleCalculator(Page page) {
        if (page == null) {
            throw new IllegalArgumentException("Visible calculate must page not null");
        }
        this.page = page;
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("WINDOW_EVENT_DISPATCHER");
        if (dispatcher instanceof WindowEventDispatcher) {
            this.windowEventDispatcher = (WindowEventDispatcher) dispatcher;
        }
    }

    public void startPageCalculateExecutor(View view, long j) {
        if (this.isPageLoadCreated || !this.page.isNeedPageLoadCalculate()) {
            return;
        }
        if (this.isStopped) {
            onStopByStatus(-6);
            return;
        }
        this.pageLoadCalculate = new PageLoadCalculate(view, this.page);
        this.pageLoadCalculate.setLifecycle(this);
        this.pageLoadCalculate.execute();
        if (!DispatcherManager.isEmpty(this.windowEventDispatcher)) {
            this.windowEventDispatcher.addListener(this);
        }
        Global.instance().handler().postDelayed(this.timeoutRunnable, 20000L);
        onStartPageCalculate(j);
        this.isPageLoadCreated = true;
    }

    @Override // com.taobao.monitor.impl.data.PageLoadCalculate.IPageLoadPercent
    public void pageLoadPercent(float f, long j) {
        String fullPageName;
        if (this.page.isActivityPage() || this.page.isFragmentPage()) {
            fullPageName = this.page.getFullPageName();
        } else {
            fullPageName = this.page.getPageName();
        }
        float pageVisiblePercent = PageCalculateThreshold.getPageVisiblePercent(fullPageName);
        float f2 = isMainPage(this.page) ? 0.8f : 0.7f;
        if (Math.abs(f - this.oldDrawPercent) > 0.05f || f >= f2 || f >= pageVisiblePercent) {
            onVisiblePercentChange(f, TimeUtils.currentTimeMillis());
            DataLoggerUtils.log("BaseVisibleCalculator", "visiblePercent", Float.valueOf(f), this.page.getPageName());
            if ((f >= f2 || f >= pageVisiblePercent) && !this.visibleDispatched && !this.isStopped) {
                dispatchVisibleChanged(j);
                run();
            }
            this.oldDrawPercent = f;
        }
    }

    @Override // com.taobao.monitor.impl.data.PageLoadCalculate.IPageLoadPercent
    public void pageRootViewChanged(View view) {
        this.page.setPageRootView(view);
    }

    public final boolean isMainPage(Page page) {
        if (page.isActivityPage()) {
            return "com.taobao.tao.TBMainActivity".equals(page.getFullPageName());
        }
        if (page.isFragmentPage()) {
            return "com.taobao.tao.homepage.HomepageFragment".equals(page.getFullPageName());
        }
        return false;
    }

    public final void dispatchVisibleChanged(long j) {
        if (this.visibleDispatched || this.isStopped) {
            return;
        }
        onCalculate2Visible(j);
        releasePageLoadCalculate();
        this.visibleDispatched = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.count + 1;
        this.count = i;
        if (i > 2) {
            dispatchUsableChanged(TimeUtils.currentTimeMillis());
            return;
        }
        Handler handlerMainHandler = Global.instance().mainHandler();
        handlerMainHandler.removeCallbacks(this);
        handlerMainHandler.postAtFrontOfQueue(this);
    }

    public final void dispatchUsableChanged(long j) {
        if (this.usableDispatched) {
            return;
        }
        onCalculate2Interactive(j);
        releasePageLoadCalculate();
        this.usableDispatched = true;
    }

    public void stopPageCalculateExecutor() {
        releasePageLoadCalculate();
    }

    public void errorNotify(int i) {
        onStopByStatus(i);
        stopPageCalculateExecutor();
    }

    public final void releasePageLoadCalculate() {
        this.isStopped = true;
        if (this.pageLoadCalculate != null) {
            synchronized (this) {
                try {
                    if (this.pageLoadCalculate != null) {
                        Global.instance().handler().removeCallbacks(this.timeoutRunnable);
                        if (this.pageLoadCalculate != null) {
                            this.pageLoadCalculate.stop();
                        }
                        onReleaseCalculate();
                        this.pageLoadCalculate = null;
                    }
                } finally {
                }
            }
        }
        if (DispatcherManager.isEmpty(this.windowEventDispatcher)) {
            return;
        }
        this.windowEventDispatcher.removeListener(this);
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
        if (this.isStopped || this.visibleDispatched || !ViewUtils.inOneActivity(activity, this.page.getPageRootView())) {
            return;
        }
        if (i == 0) {
            this.DownX = f;
            this.DownY = f2;
            this.moveX = 0.0f;
            this.moveY = 0.0f;
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.moveX += Math.abs(f - this.DownX);
            this.moveY += Math.abs(f2 - this.DownY);
            this.DownX = f;
            this.DownY = f2;
            return;
        }
        float scaledTouchSlop = getScaledTouchSlop();
        if (this.moveX > scaledTouchSlop || this.moveY > scaledTouchSlop) {
            releasePageLoadCalculate();
            onStopByStatus(-2);
        }
    }

    public final int getScaledTouchSlop() {
        Context context = this.page.getContext();
        if (context != null) {
            return ViewConfiguration.get(context).getScaledTouchSlop();
        }
        return Integer.MAX_VALUE;
    }
}
