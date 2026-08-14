package com.smartdigimkt.p1429w3;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.smartdigimkt.w3.d */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnPreDrawListenerC19176d implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19180h f70610a;

    public ViewTreeObserverOnPreDrawListenerC19176d(C19180h c19180h) {
        this.f70610a = c19180h;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C19180h c19180h = this.f70610a;
        if (!c19180h.f70629i) {
            c19180h.f70629i = true;
            c19180h.f70628h.postDelayed(c19180h.f70627g, 100);
        }
        return true;
    }
}
