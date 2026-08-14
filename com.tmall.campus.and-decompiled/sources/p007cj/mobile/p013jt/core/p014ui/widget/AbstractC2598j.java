package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2598j extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C2468g0 f4080a;

    /* JADX INFO: renamed from: b */
    public final C2458b0 f4081b;

    public AbstractC2598j(Context context, C2468g0 c2468g0, C2458b0 c2458b0) {
        super(context);
        this.f4080a = c2468g0;
        this.f4081b = c2458b0;
        mo1785a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1785a();

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
