package com.unionpay;

import android.view.View;

/* JADX INFO: renamed from: com.unionpay.j */
/* JADX INFO: loaded from: classes8.dex */
final class ViewOnClickListenerC23863j implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75423a;

    public ViewOnClickListenerC23863j(UPPayWapActivity uPPayWapActivity) {
        this.f75423a = uPPayWapActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f75423a.finish();
    }
}
