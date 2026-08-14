package com.taobao.application.common.impl;

import com.taobao.application.common.IApmEventListener;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class ApmEventListenerGroup implements IApmEventListener, IListenerGroup<IApmEventListener> {
    public final ArrayList<IApmEventListener> listeners = new ArrayList<>();

    @Override // com.taobao.application.common.IApmEventListener
    public void onEvent(final int i) {
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.ApmEventListenerGroup.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = ApmEventListenerGroup.this.listeners.iterator();
                while (it.hasNext()) {
                    ((IApmEventListener) it.next()).onEvent(i);
                }
            }
        });
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void addListener(final IApmEventListener iApmEventListener) {
        if (iApmEventListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.ApmEventListenerGroup.2
            @Override // java.lang.Runnable
            public void run() {
                if (ApmEventListenerGroup.this.listeners.contains(iApmEventListener)) {
                    return;
                }
                ApmEventListenerGroup.this.listeners.add(iApmEventListener);
            }
        });
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void removeListener(final IApmEventListener iApmEventListener) {
        if (iApmEventListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.ApmEventListenerGroup.3
            @Override // java.lang.Runnable
            public void run() {
                ApmEventListenerGroup.this.listeners.remove(iApmEventListener);
            }
        });
    }

    private void innerRunnable(Runnable runnable) {
        ApmImpl.instance().secHandler(runnable);
    }
}
