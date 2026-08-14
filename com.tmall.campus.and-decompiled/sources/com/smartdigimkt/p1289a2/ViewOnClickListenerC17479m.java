package com.smartdigimkt.p1289a2;

import android.view.View;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17479m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RedPacketPage f65013a;

    public ViewOnClickListenerC17479m(RedPacketPage redPacketPage) {
        this.f65013a = redPacketPage;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18331m interfaceC18331m = this.f65013a.f69644t;
        if (interfaceC18331m != null) {
            interfaceC18331m.mo76466a(14, 31);
        }
    }
}
