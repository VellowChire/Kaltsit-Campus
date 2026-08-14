package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2624v0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2630y0 f4170a;

    public RunnableC2624v0(C2630y0 c2630y0) {
        this.f4170a = c2630y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2630y0 c2630y0 = this.f4170a;
        c2630y0.getClass();
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ObjectAnimator objectAnimator = c2630y0.f4178c;
            if (objectAnimator != null && c2630y0.f4176a != null) {
                objectAnimator.cancel();
                c2630y0.f4176a.setLayerType(0, null);
            }
        } else {
            c2630y0.post(new RunnableC2626w0(c2630y0));
        }
        ImageView imageView = this.f4170a.f4176a;
        if (imageView == null) {
            return;
        }
        imageView.setLayerType(2, null);
        C2630y0 c2630y02 = this.f4170a;
        c2630y02.f4178c = ObjectAnimator.ofFloat(c2630y02.f4176a, (Property<ImageView, Float>) View.ROTATION, 0.0f, 25.0f, -25.0f, 25.0f, 0.0f);
        this.f4170a.f4178c.setRepeatCount(-1);
        this.f4170a.f4178c.setDuration(1050L);
        this.f4170a.f4176a.setPivotX(r0.getWidth() / 2.0f);
        this.f4170a.f4176a.setPivotY(r0.getHeight() / 2.0f);
        this.f4170a.f4178c.setStartDelay(200L);
        this.f4170a.f4178c.start();
        this.f4170a.f4179d.start();
    }
}
