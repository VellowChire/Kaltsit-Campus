package com.beizi.fusion;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.beizi.fusion.hn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6263hn {

    /* JADX INFO: renamed from: a */
    private final ValueAnimator f24485a;

    /* JADX INFO: renamed from: com.beizi.fusion.hn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            AbstractC6263hn.this.m21951a(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC6263hn.this.mo20193b(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            AbstractC6263hn.this.m21954c(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC6263hn.this.mo20194d(animator);
        }
    }

    public AbstractC6263hn(int i, int i2, long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        this.f24485a = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(j);
        m21949a();
    }

    /* JADX INFO: renamed from: a */
    private void m21949a() {
        this.f24485a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.beizi.fusion.hn$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.mo19658a(valueAnimator);
            }
        });
        this.f24485a.addListener(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m21951a(Animator animator) {
    }

    /* JADX INFO: renamed from: a */
    public void mo19658a(ValueAnimator valueAnimator) {
    }

    /* JADX INFO: renamed from: b */
    public void m21952b() {
        ValueAnimator valueAnimator = this.f24485a;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f24485a.pause();
    }

    /* JADX INFO: renamed from: b */
    public void mo20193b(Animator animator) {
    }

    /* JADX INFO: renamed from: c */
    public void m21953c() {
        ValueAnimator valueAnimator = this.f24485a;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            return;
        }
        this.f24485a.start();
    }

    /* JADX INFO: renamed from: c */
    public void m21954c(Animator animator) {
    }

    /* JADX INFO: renamed from: d */
    public void mo20194d(Animator animator) {
    }

    /* JADX INFO: renamed from: a */
    public void m21950a(int i, int i2) {
        ValueAnimator valueAnimator = this.f24485a;
        if (valueAnimator != null) {
            valueAnimator.setRepeatCount(i);
            this.f24485a.setRepeatMode(i2);
        }
    }
}
