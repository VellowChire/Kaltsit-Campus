package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.l */
/* JADX INFO: loaded from: classes7.dex */
class C23287l implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72716a;

    public C23287l(Context context) {
        this.f72716a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72716a == null || interfaceC23271c == null) {
            return;
        }
        if (!mo79849a()) {
            C23274f.m79850a("Only supports Android 10.0 and above for Nubia");
            interfaceC23271c.mo79839a(new C23273e("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f72716a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new C23273e("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new C23273e("OAID query failed: " + bundleCall.getString("message"));
            }
            C23274f.m79850a("OAID query success: " + string);
            interfaceC23271c.mo79840a(string);
        } catch (Exception e) {
            C23274f.m79850a(e);
            interfaceC23271c.mo79839a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    @SuppressLint({"AnnotateVersionCheck"})
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        return Build.VERSION.SDK_INT >= 29;
    }
}
