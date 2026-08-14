package com.smartdigimkt.p1309d1;

import android.content.DialogInterface;
import com.smartdigimkt.p1407t.InterfaceC18933m;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.d1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnDismissListenerC17642b implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65441a;

    public DialogInterfaceOnDismissListenerC17642b(DialogC17649i dialogC17649i) {
        this.f65441a = dialogC17649i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogC17649i dialogC17649i = this.f65441a;
        InterfaceC18933m interfaceC18933m = dialogC17649i.f65451d;
        if (interfaceC18933m != null) {
            interfaceC18933m.mo77059a();
        }
        dialogC17649i.f65451d = null;
        dialogC17649i.f65449b = null;
        dialogC17649i.f65450c = null;
        BaseWebView baseWebView = dialogC17649i.f65468u;
        if (baseWebView != null) {
            baseWebView.destroy();
            dialogC17649i.f65468u = null;
        }
    }
}
