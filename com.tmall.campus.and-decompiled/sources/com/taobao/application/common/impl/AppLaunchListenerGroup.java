package com.taobao.application.common.impl;

import com.taobao.application.common.IAppLaunchListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AppLaunchListenerGroup implements IAppLaunchListener, IListenerGroup<IAppLaunchListener> {
    public final List<IAppLaunchListener> listeners = new ArrayList(2);

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void addListener(final IAppLaunchListener iAppLaunchListener) {
        if (iAppLaunchListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.AppLaunchListenerGroup.1
            @Override // java.lang.Runnable
            public void run() {
                if (AppLaunchListenerGroup.this.listeners.contains(iAppLaunchListener)) {
                    return;
                }
                AppLaunchListenerGroup.this.listeners.add(iAppLaunchListener);
            }
        });
    }

    @Override // com.taobao.application.common.impl.IListenerGroup
    public void removeListener(final IAppLaunchListener iAppLaunchListener) {
        if (iAppLaunchListener == null) {
            throw new IllegalArgumentException();
        }
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.AppLaunchListenerGroup.2
            @Override // java.lang.Runnable
            public void run() {
                AppLaunchListenerGroup.this.listeners.remove(iAppLaunchListener);
            }
        });
    }

    @Override // com.taobao.application.common.IAppLaunchListener
    public void onLaunchChanged(final int i, final int i2) {
        innerRunnable(new Runnable() { // from class: com.taobao.application.common.impl.AppLaunchListenerGroup.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = AppLaunchListenerGroup.this.listeners.iterator();
                while (it.hasNext()) {
                    ((IAppLaunchListener) it.next()).onLaunchChanged(i, i2);
                }
            }
        });
    }

    private void innerRunnable(Runnable runnable) {
        ApmImpl.instance().secHandler(runnable);
    }
}
