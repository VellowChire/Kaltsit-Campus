package com.smartdigimkt.p1360l2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimpleCircleView;

/* JADX INFO: renamed from: com.smartdigimkt.l2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18185b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimpleCircleView f67585a;

    public RunnableC18185b(SimpleCircleView simpleCircleView) {
        this.f67585a = simpleCircleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f67585a.setScaleX(0.1f);
        this.f67585a.setScaleY(0.1f);
        this.f67585a.f69827b = ValueAnimator.ofFloat(0.1f, Math.max((this.f67585a.getWidth() <= 0 || this.f67585a.getHeight() <= 0) ? 3.0f : (float) (Math.hypot(this.f67585a.getWidth() / 2, this.f67585a.getHeight() / 2) / ((double) (Math.min(this.f67585a.getWidth(), this.f67585a.getHeight()) / 2))), 3.0f));
        this.f67585a.f69827b.setDuration(500L);
        this.f67585a.f69827b.addUpdateListener(new C18184a(this));
        this.f67585a.f69827b.start();
    }
}
