package com.taobao.application.common.impl;

import com.taobao.application.common.IPageListener;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class PageListenerGroup implements IPageListener, IListenerGroup<IPageListener> {
    public ArrayList<IPageListener> listeners = new ArrayList<>();

    @Override // com.taobao.application.common.IPageListener
    public void onPageChanged(final String str, final int i, final long j) {
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.PageListenerGroup.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = PageListenerGroup.this.listeners.iterator();
                while (it.hasNext()) {
                    ((IPageListener) it.next()).onPageChanged(str, i, j);
                }
            }
        });
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void addListener(final IPageListener iPageListener) {
        if (iPageListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.PageListenerGroup.2
            @Override // java.lang.Runnable
            public void run() {
                if (PageListenerGroup.this.listeners.contains(iPageListener)) {
                    return;
                }
                PageListenerGroup.this.listeners.add(iPageListener);
            }
        });
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void removeListener(final IPageListener iPageListener) {
        if (iPageListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.PageListenerGroup.3
            @Override // java.lang.Runnable
            public void run() {
                PageListenerGroup.this.listeners.remove(iPageListener);
            }
        });
    }

    private void innerRunnable(Runnable runnable) {
        ApmImpl.instance().secHandler(runnable);
    }
}
