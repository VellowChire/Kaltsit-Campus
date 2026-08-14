package p007cj.mobile.p013jt.core.p014ui.widget;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.t */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2619t implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RelativeLayout f4159a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2621u f4160b;

    public ViewTreeObserverOnGlobalLayoutListenerC2619t(C2621u c2621u, RelativeLayout relativeLayout) {
        this.f4160b = c2621u;
        this.f4159a = relativeLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f4159a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f4159a.getLayoutParams();
        layoutParams.width = (this.f4160b.getWidth() - layoutParams.rightMargin) - layoutParams.leftMargin;
        C2621u c2621u = this.f4160b;
        if (!c2621u.f4074a) {
            this.f4159a.setBackgroundResource(C1244R.drawable.jutui_region_bg_80);
            return;
        }
        c2621u.f4162g = new C2589g(this.f4160b.getContext());
        this.f4159a.setBackground(this.f4160b.f4162g);
        this.f4160b.f4162g.start();
    }
}
