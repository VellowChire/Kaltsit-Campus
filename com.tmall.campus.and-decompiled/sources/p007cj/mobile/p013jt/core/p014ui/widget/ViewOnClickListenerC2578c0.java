package p007cj.mobile.p013jt.core.p014ui.widget;

import android.view.View;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2578c0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2590g0 f4028a;

    public ViewOnClickListenerC2578c0(C2590g0 c2590g0) {
        this.f4028a = c2590g0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2456a0 interfaceC2456a0 = this.f4028a.f4063j.f3662f;
        if (interfaceC2456a0 == null || interfaceC2456a0.mo1661a()) {
            return;
        }
        C2590g0 c2590g0 = this.f4028a;
        C2617s c2617s = c2590g0.f4062i;
        if (c2617s != null) {
            c2617s.m1796c();
        }
        C2622u0 c2622u0 = c2590g0.f4060g;
        if (c2622u0 == null || c2622u0.getVisibility() != 8) {
            return;
        }
        c2590g0.f4060g.setVisibility(0);
    }
}
