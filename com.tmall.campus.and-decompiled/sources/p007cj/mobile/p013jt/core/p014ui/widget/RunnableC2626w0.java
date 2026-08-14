package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2626w0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2630y0 f4171a;

    public RunnableC2626w0(C2630y0 c2630y0) {
        this.f4171a = c2630y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2630y0 c2630y0 = this.f4171a;
        ObjectAnimator objectAnimator = c2630y0.f4178c;
        if (objectAnimator == null || c2630y0.f4176a == null) {
            return;
        }
        objectAnimator.cancel();
        this.f4171a.f4176a.setLayerType(0, null);
    }
}
