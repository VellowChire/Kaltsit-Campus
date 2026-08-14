package com.smartdigimkt.p1372n2;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;

/* JADX INFO: renamed from: com.smartdigimkt.n2.y */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC18343y implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GeolocationPermissions.Callback f67995a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f67996b;

    public DialogInterfaceOnClickListenerC18343y(String str, GeolocationPermissions.Callback callback) {
        this.f67995a = callback;
        this.f67996b = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        GeolocationPermissions.Callback callback = this.f67995a;
        if (callback != null) {
            callback.invoke(this.f67996b, true, false);
        }
    }
}
