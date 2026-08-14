package com.kwad.components.p890ad.widget;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13565a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: NX */
    private WeakReference<View> f58439NX;

    /* JADX INFO: renamed from: a */
    public abstract void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj);

    public AbstractC13565a(View view) {
        this.f58439NX = new WeakReference<>(view);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        WeakReference<View> weakReference = this.f58439NX;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f58439NX.get();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        mo60031a(layoutParams, valueAnimator.getAnimatedValue());
        view.setLayoutParams(layoutParams);
    }
}
