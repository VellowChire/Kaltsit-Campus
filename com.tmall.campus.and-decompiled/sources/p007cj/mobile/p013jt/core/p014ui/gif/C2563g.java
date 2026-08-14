package p007cj.mobile.p013jt.core.p014ui.gif;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.gif.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2563g extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC2567k f3991a;

    public C2563g(RunnableC2567k runnableC2567k) {
        this.f3991a = runnableC2567k;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f3991a.f4005n);
    }
}
