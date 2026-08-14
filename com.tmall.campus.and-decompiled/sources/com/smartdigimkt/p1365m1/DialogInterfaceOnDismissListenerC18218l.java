package com.smartdigimkt.p1365m1;

import android.content.DialogInterface;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.m1.l */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnDismissListenerC18218l implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC18220n f67645a;

    public DialogInterfaceOnDismissListenerC18218l(DialogC18220n dialogC18220n) {
        this.f67645a = dialogC18220n;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f67645a.f67650d.loadDataWithBaseURL(null, "", "text/html", SymbolExpUtil.CHARSET_UTF8, null);
        DialogC18220n dialogC18220n = this.f67645a;
        dialogC18220n.f67649c.removeView(dialogC18220n.f67650d);
        this.f67645a.f67650d.release();
        DialogC18220n dialogC18220n2 = this.f67645a;
        dialogC18220n2.f67650d = null;
        dialogC18220n2.f67652f = null;
    }
}
