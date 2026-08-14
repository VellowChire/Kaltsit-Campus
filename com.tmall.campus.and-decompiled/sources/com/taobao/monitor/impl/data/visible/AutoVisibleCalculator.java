package com.taobao.monitor.impl.data.visible;

import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.application.common.IPageListener;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;

/* JADX INFO: loaded from: classes6.dex */
public class AutoVisibleCalculator extends BaseVisibleCalculator {
    public int lastPageRenderError;
    public final IPageListener pageListener;
    public final String pageName;
    public RenderDispatcher usableVisibleDispatcher;

    public AutoVisibleCalculator(Page page) {
        super(page);
        this.usableVisibleDispatcher = null;
        this.lastPageRenderError = 1;
        IPageListener pageListenerGroup = ApmImpl.instance().getPageListenerGroup();
        this.pageListener = pageListenerGroup;
        this.pageName = page.getPageName();
        pageListenerGroup.onPageChanged(page.getPageName(), 0, TimeUtils.currentTimeMillis());
        IDispatcher<?> dispatcher = APMContext.getDispatcher("PAGE_RENDER_DISPATCHER");
        if (dispatcher instanceof RenderDispatcher) {
            this.usableVisibleDispatcher = (RenderDispatcher) dispatcher;
        }
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onStartPageCalculate(long j) {
        if (!DispatcherManager.isEmpty(this.usableVisibleDispatcher)) {
            this.usableVisibleDispatcher.onPageRenderStart(this.page, j);
        }
        this.pageListener.onPageChanged(this.pageName, 1, TimeUtils.currentTimeMillis());
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onVisiblePercentChange(float f, long j) {
        if (DispatcherManager.isEmpty(this.usableVisibleDispatcher)) {
            return;
        }
        this.usableVisibleDispatcher.onPageRenderPercent(this.page, f, j);
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onCalculate2Visible(long j) {
        if (!DispatcherManager.isEmpty(this.usableVisibleDispatcher)) {
            DataLoggerUtils.logEvent("PageLifeCycle", this.page.getPageSession(), this.page.getFullPageName(), "Visible", Long.valueOf(j - this.page.getPageOnCreateTime()));
            this.usableVisibleDispatcher.onPageVisible(this.page, j);
            if (!DynamicConstants.needFixInteractiveMiss) {
                this.usableVisibleDispatcher.onPageLoadError(this.page, 0);
                this.lastPageRenderError = 0;
            }
        }
        this.pageListener.onPageChanged(this.pageName, 2, j);
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onCalculate2Interactive(long j) {
        if (!DispatcherManager.isEmpty(this.usableVisibleDispatcher)) {
            this.usableVisibleDispatcher.onPageInteractive(this.page, j);
            DataLoggerUtils.logEvent("PageLifeCycle", this.page.getPageSession(), this.page.getFullPageName(), "Interactive", Long.valueOf(j - this.page.getPageOnCreateTime()));
            if (DynamicConstants.needFixInteractiveMiss) {
                this.usableVisibleDispatcher.onPageLoadError(this.page, 0);
                this.lastPageRenderError = 0;
            }
        }
        this.pageListener.onPageChanged(this.pageName, 3, j);
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onReleaseCalculate() {
        doSendPageFinishedEvent();
    }

    @Override // com.taobao.monitor.impl.data.visible.BaseVisibleCalculator
    public void onStopByStatus(int i) {
        if (this.lastPageRenderError != 1 || DispatcherManager.isEmpty(this.usableVisibleDispatcher)) {
            return;
        }
        this.usableVisibleDispatcher.onPageLoadError(this.page, i);
        this.lastPageRenderError = i;
    }

    public final void doSendPageFinishedEvent() {
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(Global.instance().context());
        Intent intent = new Intent("ACTIVITY_FRAGMENT_VISIBLE_ACTION");
        intent.putExtra(MUSAppMonitor.PAGE_NAME, this.pageName);
        if (this.page.getActivity() != null) {
            intent.putExtra("type", "activity");
        } else if (this.page.getFragment() != null) {
            intent.putExtra("type", IAKPopRender.RenderType.FRAGMENT);
        } else {
            intent.putExtra("type", "unknown");
        }
        intent.putExtra("status", 1);
        localBroadcastManager.sendBroadcastSync(intent);
    }
}
