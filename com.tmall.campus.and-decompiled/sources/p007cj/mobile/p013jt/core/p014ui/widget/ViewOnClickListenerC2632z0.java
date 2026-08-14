package p007cj.mobile.p013jt.core.p014ui.widget;

import android.view.View;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2456a0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2632z0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2579c1 f4183a;

    public ViewOnClickListenerC2632z0(C2579c1 c2579c1) {
        this.f4183a = c2579c1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2456a0 interfaceC2456a0;
        C2458b0 c2458b0 = this.f4183a.f4095g;
        if (c2458b0 == null || (interfaceC2456a0 = c2458b0.f3662f) == null) {
            return;
        }
        interfaceC2456a0.mo1661a();
    }
}
