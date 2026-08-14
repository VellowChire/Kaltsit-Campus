package com.smartdigimkt.p1372n2;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;

/* JADX INFO: renamed from: com.smartdigimkt.n2.x */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC18342x implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GeolocationPermissions.Callback f67993a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f67994b;

    public DialogInterfaceOnClickListenerC18342x(String str, GeolocationPermissions.Callback callback) {
        this.f67993a = callback;
        this.f67994b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        GeolocationPermissions.Callback callback = this.f67993a;
        if (callback != null) {
            callback.invoke(this.f67994b, false, false);
        }
    }
}
