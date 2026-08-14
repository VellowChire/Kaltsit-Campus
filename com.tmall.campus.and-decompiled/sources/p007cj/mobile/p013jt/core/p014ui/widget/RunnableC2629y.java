package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.y */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2629y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2572a0 f4175a;

    public RunnableC2629y(C2572a0 c2572a0) {
        this.f4175a = c2572a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4175a.m1768a();
        ImageView imageView = this.f4175a.f4013a;
        if (imageView == null) {
            return;
        }
        imageView.setLayerType(2, null);
        C2572a0 c2572a0 = this.f4175a;
        c2572a0.f4014b = ObjectAnimator.ofFloat(c2572a0.f4013a, (Property<ImageView, Float>) View.ROTATION, 0.0f, 25.0f, -25.0f, 25.0f, 0.0f);
        this.f4175a.f4014b.setRepeatCount(-1);
        this.f4175a.f4014b.setDuration(1050L);
        this.f4175a.f4013a.setPivotX(r0.getWidth() / 2.0f);
        this.f4175a.f4013a.setPivotY(r0.getHeight() / 2.0f);
        this.f4175a.f4014b.setStartDelay(200L);
        this.f4175a.f4014b.start();
    }
}
