package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2631z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2572a0 f4182a;

    public RunnableC2631z(C2572a0 c2572a0) {
        this.f4182a = c2572a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2572a0 c2572a0 = this.f4182a;
        ObjectAnimator objectAnimator = c2572a0.f4014b;
        if (objectAnimator == null || c2572a0.f4013a == null) {
            return;
        }
        objectAnimator.cancel();
        this.f4182a.f4013a.setLayerType(0, null);
    }
}
