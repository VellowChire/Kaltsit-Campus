package com.taobao.monitor.impl.data.firstframe;

import android.view.Choreographer;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FirstFrameDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class FirstFrameCollector implements Choreographer.FrameCallback {
    public FirstFrameDispatcher dispatcher;
    public WeakReference<Page> mPageRef;

    public FirstFrameCollector(Page page) {
        this.mPageRef = new WeakReference<>(page);
        IDispatcher<?> dispatcher = DispatcherManager.getDispatcher("PAGE_FIRST_FRAME_DISPATCHER");
        if (dispatcher instanceof FirstFrameDispatcher) {
            this.dispatcher = (FirstFrameDispatcher) dispatcher;
        }
    }

    public void trace() {
        Choreographer.getInstance().postFrameCallback(this);
    }

    public final void runFirstMsgAfterFrame() {
        Global.instance().mainHandler().postAtFrontOfQueue(new Runnable() { // from class: com.taobao.monitor.impl.data.firstframe.FirstFrameCollector.1
            @Override // java.lang.Runnable
            public void run() {
                Page page = (Page) FirstFrameCollector.this.mPageRef.get();
                if (page == null) {
                    return;
                }
                FirstFrameCollector.this.mPageRef = null;
                long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                page.setFirstFrameTime(jCurrentTimeMillis);
                if (FirstFrameCollector.this.dispatcher != null) {
                    FirstFrameCollector.this.dispatcher.firstMsgAfterFirstFrame(page, jCurrentTimeMillis);
                }
            }
        });
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        Page page = this.mPageRef.get();
        if (page == null) {
            return;
        }
        runFirstMsgAfterFrame();
        DataLoggerUtils.logEvent("doFrame", page.getPageSession(), page.getPageName());
    }
}
