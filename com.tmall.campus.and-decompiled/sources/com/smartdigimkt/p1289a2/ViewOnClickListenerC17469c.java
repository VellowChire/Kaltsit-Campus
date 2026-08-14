package com.smartdigimkt.p1289a2;

import android.view.View;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RPSecondEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.a2.c */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17469c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RPSecondEndCardView f65002a;

    public ViewOnClickListenerC17469c(RPSecondEndCardView rPSecondEndCardView) {
        this.f65002a = rPSecondEndCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18331m interfaceC18331m = this.f65002a.f69651g;
        if (interfaceC18331m != null) {
            interfaceC18331m.mo76466a(15, 35);
        }
    }
}
