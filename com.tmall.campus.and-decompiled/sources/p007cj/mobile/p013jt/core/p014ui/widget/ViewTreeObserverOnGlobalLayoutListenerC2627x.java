package p007cj.mobile.p013jt.core.p014ui.widget;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.x */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2627x implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2572a0 f4172a;

    public ViewTreeObserverOnGlobalLayoutListenerC2627x(C2572a0 c2572a0) {
        this.f4172a = c2572a0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver = this.f4172a.f4017e;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.f4172a.f4017e.removeOnGlobalLayoutListener(this);
        }
        C2572a0 c2572a0 = this.f4172a;
        c2572a0.setVisibility(0);
        c2572a0.post(new RunnableC2629y(c2572a0));
    }
}
