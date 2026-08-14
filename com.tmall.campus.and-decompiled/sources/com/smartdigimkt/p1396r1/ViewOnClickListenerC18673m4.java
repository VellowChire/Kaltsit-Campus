package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.m4 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18673m4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerView f68649a;

    public ViewOnClickListenerC18673m4(PlayerView playerView) {
        this.f68649a = playerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerView playerView = this.f68649a;
        String str = PlayerView.TAG;
        InterfaceC19011k interfaceC19011k = playerView.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77566g();
        }
    }
}
