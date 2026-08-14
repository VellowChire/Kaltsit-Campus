package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2229r implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3144a;

    public C2229r(Context context) {
        this.f3144a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3144a != null) {
            if (!mo1369a()) {
                c2355w0.mo1366a(new C2188c("Only supports Android 10.0 and above for Nubia"));
                return;
            }
            try {
                ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f3144a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
                if (contentProviderClientAcquireContentProviderClient != null) {
                    Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
                    contentProviderClientAcquireContentProviderClient.close();
                    if (bundleCall == null) {
                        throw new C2188c("OAID query failed: bundle is null");
                    }
                    String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
                    if (string != null && string.length() != 0) {
                        c2355w0.mo1367a(string);
                    } else {
                        throw new C2188c("OAID query failed: " + bundleCall.getString("message"));
                    }
                }
            } catch (Exception e) {
                c2355w0.mo1366a(e);
            }
        }
    }
}
