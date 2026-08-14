package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.q */
/* JADX INFO: loaded from: classes.dex */
public final class C2613q implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2617s f4129a;

    public C2613q(C2617s c2617s) {
        this.f4129a = c2617s;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4129a.f4147l = 100 - ((Integer) valueAnimator.getAnimatedValue()).intValue();
        C2617s c2617s = this.f4129a;
        c2617s.f4149n = c2617s.f4148m - valueAnimator.getCurrentPlayTime();
        InterfaceC2609o interfaceC2609o = this.f4129a.f4150o;
        if (interfaceC2609o != null) {
            interfaceC2609o.mo1770a((int) valueAnimator.getCurrentPlayTime(), this.f4129a.f4147l == 0);
        }
        this.f4129a.invalidate();
    }
}
