package com.smartdigimkt.p1321f;

import android.content.DialogInterface;
import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;
import com.smartdigimkt.p1327g.C17890p;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17874b0;

/* JADX INFO: renamed from: com.smartdigimkt.f.c */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC17821c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ATApkDialogClickListener f65943a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65944b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17892r f65945c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17824f f65946d;

    public DialogInterfaceOnClickListenerC17821c(C17824f c17824f, ATApkDialogClickListener aTApkDialogClickListener, int i, C17892r c17892r) {
        this.f65946d = c17824f;
        this.f65943a = aTApkDialogClickListener;
        this.f65944b = i;
        this.f65945c = c17892r;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ATApkDialogClickListener aTApkDialogClickListener = this.f65943a;
        if (aTApkDialogClickListener != null) {
            aTApkDialogClickListener.onButtonClick(1);
        }
        dialogInterface.dismiss();
        int i2 = this.f65944b;
        if (i2 == 2) {
            ((C17839u) this.f65946d.f65950a).m76812b(this.f65945c, 3);
        } else if (i2 == 1) {
            InterfaceC17874b0 interfaceC17874b0 = this.f65946d.f65950a;
            C17892r c17892r = this.f65945c;
            C17890p c17890p = ((C17839u) interfaceC17874b0).f66000q;
            if (c17890p != null) {
                c17890p.m76854a(c17892r, 5);
            }
        }
    }
}
