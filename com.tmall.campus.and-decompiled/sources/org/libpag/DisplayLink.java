package org.libpag;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes8.dex */
class DisplayLink implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private ValueAnimator f78541a;
    private long nativeContext = 0;

    /* JADX INFO: renamed from: b */
    private Handler f78542b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: org.libpag.DisplayLink$a */
    public class RunnableC25681a implements Runnable {
        public RunnableC25681a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f78541a.start();
        }
    }

    /* JADX INFO: renamed from: org.libpag.DisplayLink$b */
    public class RunnableC25682b implements Runnable {
        public RunnableC25682b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f78541a.cancel();
        }
    }

    private DisplayLink() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f78541a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f78541a.addUpdateListener(this);
        this.f78541a.setRepeatCount(-1);
    }

    public static DisplayLink Create(long j) {
        DisplayLink displayLink = new DisplayLink();
        displayLink.nativeContext = j;
        return displayLink;
    }

    private native void onUpdate(long j);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        onUpdate(this.nativeContext);
    }

    public void start() {
        this.f78542b.post(new RunnableC25681a());
    }

    public void stop() {
        this.f78542b.post(new RunnableC25682b());
    }
}
