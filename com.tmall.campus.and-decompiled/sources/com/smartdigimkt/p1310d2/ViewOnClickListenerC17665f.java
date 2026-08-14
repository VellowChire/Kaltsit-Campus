package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.ChopOnceG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17665f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChopOnceG2CV2View f65513a;

    public ViewOnClickListenerC17665f(ChopOnceG2CV2View chopOnceG2CV2View) {
        this.f65513a = chopOnceG2CV2View;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f65513a.removeAllViews();
        this.f65513a.m77822b();
    }
}
