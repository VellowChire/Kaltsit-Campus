package com.smartdigimkt.p1403s2;

import android.view.ViewTreeObserver;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;

/* JADX INFO: renamed from: com.smartdigimkt.s2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnPreDrawListenerC18853o implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebView f68848a;

    public ViewTreeObserverOnPreDrawListenerC18853o(WTWebView wTWebView) {
        this.f68848a = wTWebView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        try {
            if (this.f68848a.f69910n) {
                return false;
            }
            this.f68848a.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f68848a.f69910n = true;
            this.f68848a.m77860b();
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
