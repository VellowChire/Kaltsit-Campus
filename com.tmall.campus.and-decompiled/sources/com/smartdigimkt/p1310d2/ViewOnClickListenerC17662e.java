package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.ChopOnceG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17662e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChopOnceG2CV2View f65491a;

    public ViewOnClickListenerC17662e(ChopOnceG2CV2View chopOnceG2CV2View) {
        this.f65491a = chopOnceG2CV2View;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f65491a.removeAllViews();
        this.f65491a.m77822b();
    }
}
