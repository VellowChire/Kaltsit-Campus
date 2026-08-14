package com.unionpay;

import android.content.DialogInterface;

/* JADX INFO: renamed from: com.unionpay.s */
/* JADX INFO: loaded from: classes8.dex */
final class DialogInterfaceOnClickListenerC23872s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75432a;

    public DialogInterfaceOnClickListenerC23872s(UPPayWapActivity uPPayWapActivity) {
        this.f75432a = uPPayWapActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f75432a.f75350d.dismiss();
    }
}
