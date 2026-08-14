package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseLifecycleG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17696t implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC17700v f65550a;

    public ViewOnClickListenerC17696t(InterfaceC17700v interfaceC17700v) {
        this.f65550a = interfaceC17700v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseLifecycleG2CV2View baseLifecycleG2CV2View;
        InterfaceC17953e interfaceC17953e;
        InterfaceC17700v interfaceC17700v = this.f65550a;
        if (interfaceC17700v == null || (interfaceC17953e = (baseLifecycleG2CV2View = ((C17656c) interfaceC17700v).f65478a).f69657e) == null) {
            return;
        }
        interfaceC17953e.mo76567a(11, baseLifecycleG2CV2View.getClickArea());
    }
}
