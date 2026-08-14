package com.taobao.application.common.impl;

import android.app.Activity;
import com.taobao.application.common.IScrollListener;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class ScrollListenerGroup implements IScrollListener, IListenerGroup<IScrollListener> {
    public final List<IScrollListener> listeners = new CopyOnWriteArrayList();

    @Override // com.taobao.application.common.IScrollListener
    public void onDoFrame(long j) {
        Iterator<IScrollListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onDoFrame(j);
        }
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onStopMonitorDoFrame() {
        Iterator<IScrollListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onStopMonitorDoFrame();
        }
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onScrollStart(Activity activity, int i) {
        Iterator<IScrollListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onScrollStart(activity, i);
        }
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onScrollEnd(Activity activity, String str) {
        Iterator<IScrollListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onScrollEnd(activity, str);
        }
    }

    @Override // com.taobao.application.common.IScrollListener
    public void onScrollEnd(Activity activity, int i, String str) {
        Iterator<IScrollListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onScrollEnd(activity, i, str);
        }
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void addListener(IScrollListener iScrollListener) {
        this.listeners.add(iScrollListener);
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void removeListener(IScrollListener iScrollListener) {
        this.listeners.remove(iScrollListener);
    }
}
