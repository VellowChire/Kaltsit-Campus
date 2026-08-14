package com.taobao.monitor.impl.data.leave;

import android.app.Activity;
import android.view.KeyEvent;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher;
import com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.PageLeaveDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class PageLeaveCollector implements CustomPageLifecycleDispatcher.CustomPageLifecycle, ApplicationBackgroundChangedDispatcher.BackgroundChangedListener, WindowEventDispatcher.OnEventListener {
    public PageLeaveDispatcher pageLeaveDispatcher;
    public final List<Page> pageList = new ArrayList();

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageCreate(Page page, Map<String, Object> map, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
    }

    public PageLeaveCollector() {
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("APPLICATION_BACKGROUND_CHANGED_DISPATCHER");
        if (dispatcher instanceof ApplicationBackgroundChangedDispatcher) {
            ((ApplicationBackgroundChangedDispatcher) dispatcher).addListener(this);
        }
        IDispatcher<?> dispatcher2 = DispatcherManager.getDispatcher("WINDOW_EVENT_DISPATCHER");
        if (dispatcher2 instanceof WindowEventDispatcher) {
            ((WindowEventDispatcher) dispatcher2).addListener(this);
        }
        IDispatcher<?> dispatcher3 = DispatcherManager.getDispatcher("PAGE_LEAVE_DISPATCHER");
        if (dispatcher3 instanceof PageLeaveDispatcher) {
            this.pageLeaveDispatcher = (PageLeaveDispatcher) dispatcher3;
        }
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageAppear(Page page, long j) {
        if (this.pageList.contains(page)) {
            return;
        }
        this.pageList.add(page);
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDisappear(Page page, long j) {
        if (page.isFinishing()) {
            return;
        }
        onLeave(page, -5, j);
    }

    @Override // com.taobao.monitor.impl.trace.CustomPageLifecycleDispatcher.CustomPageLifecycle
    public void onPageDestroy(Page page, long j) {
        this.pageList.remove(page);
        onLeave(page, -4, j);
    }

    @Override // com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.BackgroundChangedListener
    public void onChanged(int i, long j) {
        if (i == 1) {
            Iterator<Page> it = this.pageList.iterator();
            while (it.hasNext()) {
                onLeave(it.next(), -3, j);
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
        for (Page page : this.pageList) {
            if (!ViewUtils.inOneActivity(activity, page.getPageRootView())) {
                return;
            }
            int action = keyEvent.getAction();
            int keyCode = keyEvent.getKeyCode();
            if (action == 0 && keyCode == 4) {
                onLeave(page, -4, j);
            }
        }
    }

    private void onLeave(Page page, int i, long j) {
        if (DispatcherManager.isEmpty(this.pageLeaveDispatcher)) {
            return;
        }
        this.pageLeaveDispatcher.onLeave(page, i, j);
    }
}
