package com.smartdigimkt.p1415u1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC19002b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseAnimPlayerView f70147a;

    public ViewOnClickListenerC19002b(BaseAnimPlayerView baseAnimPlayerView) {
        this.f70147a = baseAnimPlayerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC19011k interfaceC19011k = this.f70147a.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77566g();
        }
    }
}
