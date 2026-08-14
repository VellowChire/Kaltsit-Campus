package com.taobao.monitor.impl.trace;

import android.app.Activity;
import android.view.KeyEvent;
import com.taobao.monitor.impl.trace.AbsDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public class WindowEventDispatcher extends AbsDispatcher<OnEventListener> {

    public interface OnEventListener {
        void onKey(Activity activity, KeyEvent keyEvent, long j);

        void onTouch(Activity activity, int i, float f, float f2, long j);
    }

    public void onKey(final Activity activity, final KeyEvent keyEvent, final long j) {
        foreach(new AbsDispatcher.ListenerCaller<OnEventListener>() { // from class: com.taobao.monitor.impl.trace.WindowEventDispatcher.1
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(OnEventListener onEventListener) {
                onEventListener.onKey(activity, keyEvent, j);
            }
        });
    }

    public void onTouch(final Activity activity, final int i, final float f, final float f2, final long j) {
        foreach(new AbsDispatcher.ListenerCaller<OnEventListener>() { // from class: com.taobao.monitor.impl.trace.WindowEventDispatcher.2
            @Override // com.taobao.monitor.impl.trace.AbsDispatcher.ListenerCaller
            public void callListener(OnEventListener onEventListener) {
                onEventListener.onTouch(activity, i, f, f2, j);
            }
        });
    }
}
