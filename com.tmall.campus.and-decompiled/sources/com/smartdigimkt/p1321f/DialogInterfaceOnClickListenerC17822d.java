package com.smartdigimkt.p1321f;

import android.content.DialogInterface;
import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;

/* JADX INFO: renamed from: com.smartdigimkt.f.d */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC17822d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ATApkDialogClickListener f65947a;

    public DialogInterfaceOnClickListenerC17822d(ATApkDialogClickListener aTApkDialogClickListener) {
        this.f65947a = aTApkDialogClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ATApkDialogClickListener aTApkDialogClickListener = this.f65947a;
        if (aTApkDialogClickListener != null) {
            aTApkDialogClickListener.onButtonClick(2);
        }
        dialogInterface.dismiss();
    }
}
