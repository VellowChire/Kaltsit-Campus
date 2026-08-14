package p007cj.mobile.p013jt.core.utils;

import android.view.View;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.InterfaceC2506y;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.i */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2641i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2644l f4210a;

    public ViewOnClickListenerC2641i(C2644l c2644l) {
        this.f4210a = c2644l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC2506y interfaceC2506y;
        C2458b0 c2458b0 = this.f4210a.f4220b;
        if (c2458b0 == null || (interfaceC2506y = c2458b0.f3661e) == null) {
            return;
        }
        interfaceC2506y.mo1663a();
    }
}
