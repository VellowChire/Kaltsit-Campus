package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.trace.AbsDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class ApplicationBackgroundChangedDispatcher extends AbsDispatcher<BackgroundChangedListener> {

    public interface BackgroundChangedListener {
        void onChanged(int i, long j);
    }

    public void backgroundChanged(final int i, final long j) {
        foreach(new AbsDispatcher.ListenerCaller<BackgroundChangedListener>() { // from class: com.taobao.monitor.impl.trace.ApplicationBackgroundChangedDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(BackgroundChangedListener backgroundChangedListener) {
                backgroundChangedListener.onChanged(i, j);
            }
        });
    }
}
