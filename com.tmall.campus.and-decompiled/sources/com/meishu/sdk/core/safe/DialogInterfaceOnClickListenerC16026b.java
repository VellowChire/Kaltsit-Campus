package com.meishu.sdk.core.safe;

import android.content.DialogInterface;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.b */
/* JADX INFO: compiled from: SafeDialogOnClickListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class DialogInterfaceOnClickListenerC16026b implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            safeOnClick(dialogInterface, i);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public void safeOnClick(DialogInterface dialogInterface, int i) {
    }
}
