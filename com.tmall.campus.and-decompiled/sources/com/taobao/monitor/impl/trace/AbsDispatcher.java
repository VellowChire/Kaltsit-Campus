package com.taobao.monitor.impl.trace;

import com.taobao.monitor.impl.common.Global;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AbsDispatcher<LISTENER> implements IDispatcher<LISTENER> {
    public final List<LISTENER> listeners = new ArrayList();

    public interface ListenerCaller<LISTENER> {
        void callListener(LISTENER listener);
    }

    @Override // com.taobao.monitor.impl.trace.IDispatcher
    public final void addListener(final LISTENER listener) {
        if ((this instanceof EmptyDispatcher) || listener == null) {
            return;
        }
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.1
            @Override // java.lang.Runnable
            public void run() {
                if (AbsDispatcher.this.listeners.contains(listener)) {
                    return;
                }
                AbsDispatcher.this.listeners.add((LISTENER) listener);
            }
        });
    }

    @Override // com.taobao.monitor.impl.trace.IDispatcher
    public final void removeListener(final LISTENER listener) {
        if ((this instanceof EmptyDispatcher) || listener == null) {
            return;
        }
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.2
            @Override // java.lang.Runnable
            public void run() {
                AbsDispatcher.this.listeners.remove(listener);
            }
        });
    }

    public final void async(Runnable runnable) {
        Global.instance().handler().post(runnable);
    }

    public final void foreach(final ListenerCaller<LISTENER> listenerCaller) {
        async(new Runnable() { // from class: com.taobao.monitor.impl.trace.AbsDispatcher.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator<LISTENER> it = AbsDispatcher.this.listeners.iterator();
                while (it.hasNext()) {
                    listenerCaller.callListener(it.next());
                }
            }
        });
    }
}
