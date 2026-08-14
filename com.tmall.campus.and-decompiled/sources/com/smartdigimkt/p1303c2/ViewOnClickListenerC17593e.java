package com.smartdigimkt.p1303c2;

import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.c2.e */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17593e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17595g f65261a;

    public ViewOnClickListenerC17593e(C17595g c17595g) {
        this.f65261a = c17595g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17595g c17595g = this.f65261a;
        C17589a c17589a = c17595g.f65250e;
        if (c17589a != null) {
            c17589a.mo76567a(14, 26);
        } else {
            c17595g.mo76568a();
        }
    }
}
