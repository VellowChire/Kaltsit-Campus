package p007cj.mobile.p013jt.core.p014ui.widget;

import android.view.View;
import p007cj.mobile.p013jt.core.modle.InterfaceC2506y;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2618s0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2622u0 f4158a;

    public ViewOnClickListenerC2618s0(C2622u0 c2622u0) {
        this.f4158a = c2622u0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2506y interfaceC2506y;
        InterfaceC2620t0 interfaceC2620t0 = this.f4158a.f4166d;
        if (interfaceC2620t0 == null || (interfaceC2506y = ((C2587f0) interfaceC2620t0).f4045a.f4063j.f3661e) == null) {
            return;
        }
        interfaceC2506y.mo1663a();
    }
}
