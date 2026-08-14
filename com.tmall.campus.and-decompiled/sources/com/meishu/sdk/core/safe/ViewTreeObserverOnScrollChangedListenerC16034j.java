package com.meishu.sdk.core.safe;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.j */
/* JADX INFO: compiled from: SafeOnScrollChangedListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewTreeObserverOnScrollChangedListenerC16034j implements ViewTreeObserver.OnScrollChangedListener {
    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        try {
            safeOnScrollChanged();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safeOnScrollChanged() {
    }
}
