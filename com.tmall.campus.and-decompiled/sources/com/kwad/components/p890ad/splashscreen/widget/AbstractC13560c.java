package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13560c extends KSFrameLayout {

    /* JADX INFO: renamed from: qU */
    private Animator f58381qU;

    /* JADX INFO: renamed from: qV */
    private boolean f58382qV;

    /* JADX INFO: renamed from: a */
    public void mo62865a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
    }

    /* JADX INFO: renamed from: fZ */
    public abstract Animator mo62866fZ();

    public abstract int getAnimationDelayTime();

    public abstract View getInteractionView();

    /* JADX INFO: renamed from: oa */
    public abstract void mo62867oa();

    /* JADX INFO: renamed from: ob */
    public abstract void mo62868ob();

    public AbstractC13560c(@NonNull Context context) {
        this(context, null, 0);
    }

    public AbstractC13560c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC13560c(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f58382qV = false;
        mo62865a(context, attributeSet, i);
        mo62867oa();
    }

    @MainThread
    /* JADX INFO: renamed from: fY */
    public final void m62925fY() {
        Animator animator = this.f58381qU;
        if (animator != null) {
            animator.cancel();
            this.f58381qU = null;
        }
        Animator animatorMo62866fZ = mo62866fZ();
        this.f58381qU = animatorMo62866fZ;
        if (animatorMo62866fZ != null) {
            animatorMo62866fZ.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.c.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (AbstractC13560c.this.f58382qV) {
                        return;
                    }
                    AbstractC13560c.this.getInteractionView().postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.widget.c.1.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            if (AbstractC13560c.this.f58381qU != null) {
                                AbstractC13560c.this.f58381qU.start();
                            }
                        }
                    }, AbstractC13560c.this.getAnimationDelayTime());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    AbstractC13560c.this.mo62868ob();
                }
            });
            this.f58381qU.start();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        Animator animator = this.f58381qU;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: oc */
    public final void m62926oc() {
        this.f58382qV = true;
        Animator animator = this.f58381qU;
        if (animator != null) {
            animator.cancel();
        }
    }
}
