package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FingerG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17674i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FingerG2CV2View f65518a;

    public ViewOnClickListenerC17674i(FingerG2CV2View fingerG2CV2View) {
        this.f65518a = fingerG2CV2View;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC17953e interfaceC17953e = this.f65518a.f69657e;
        if (interfaceC17953e != null) {
            interfaceC17953e.mo76567a(11, 20);
        }
    }
}
