package com.unionpay;

import android.content.DialogInterface;
import com.ali.user.mobile.eventbus.EventBusEnum;

/* JADX INFO: renamed from: com.unionpay.r */
/* JADX INFO: loaded from: classes8.dex */
final class DialogInterfaceOnClickListenerC23871r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75431a;

    public DialogInterfaceOnClickListenerC23871r(UPPayWapActivity uPPayWapActivity) {
        this.f75431a = uPPayWapActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f75431a.m83169a(EventBusEnum.ResultType.RESULT_CANCEL, (String) null);
    }
}
