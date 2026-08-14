package com.byazt.p401gx;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.gx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 16})
public abstract class AbstractC8089vf extends ValueAnimator {

    /* JADX INFO: renamed from: vf */
    public final Set<ValueAnimator.AnimatorUpdateListener> f34957vf = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a */
    public final Set<Animator.AnimatorListener> f34955a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: t */
    public final Set<Animator.AnimatorPauseListener> f34956t = new CopyOnWriteArraySet();

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f34957vf.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f34957vf.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f34957vf.clear();
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f34955a.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f34955a.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f34955a.clear();
    }

    /* JADX INFO: renamed from: vf */
    public void m36329vf(boolean z) {
        Iterator<Animator.AnimatorListener> it = this.f34955a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z);
        }
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f34956t.add(animatorPauseListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f34956t.remove(animatorPauseListener);
    }

    /* JADX INFO: renamed from: vf */
    public void m36328vf() {
        Iterator<Animator.AnimatorListener> it = this.f34955a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36324a(boolean z) {
        Iterator<Animator.AnimatorListener> it = this.f34955a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo36299a() {
        Iterator<Animator.AnimatorListener> it = this.f34955a.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m36327t() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f34957vf.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m36325dt() {
        Iterator<Animator.AnimatorPauseListener> it = this.f34956t.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m36326i() {
        Iterator<Animator.AnimatorPauseListener> it = this.f34956t.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }
}
