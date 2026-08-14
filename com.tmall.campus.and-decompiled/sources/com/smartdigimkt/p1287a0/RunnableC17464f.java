package com.smartdigimkt.p1287a0;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.a0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17464f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f64983a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17465g f64984b;

    public RunnableC17464f(C17465g c17465g, RelativeLayout relativeLayout) {
        this.f64984b = c17465g;
        this.f64983a = relativeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f64984b.f64989e = ValueAnimator.ofFloat(0.0f, 720.0f);
        this.f64984b.f64989e.setDuration(2000L);
        this.f64984b.f64989e.addUpdateListener(new C17463e(this));
        if (this.f64984b.f64989e.isStarted()) {
            return;
        }
        this.f64984b.f64989e.start();
    }
}
