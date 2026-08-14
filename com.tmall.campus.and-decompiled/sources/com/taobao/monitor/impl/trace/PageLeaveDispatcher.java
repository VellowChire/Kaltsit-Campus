package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.AbsDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class PageLeaveDispatcher extends AbsDispatcher<PageLeaveListener> {

    public interface PageLeaveListener {
        void onLeave(Page page, int i, long j);
    }

    public void onLeave(final Page page, final int i, final long j) {
        foreach(new AbsDispatcher.ListenerCaller<PageLeaveListener>() { // from class: com.taobao.monitor.impl.trace.PageLeaveDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(PageLeaveListener pageLeaveListener) {
                pageLeaveListener.onLeave(page, i, j);
            }
        });
    }
}
