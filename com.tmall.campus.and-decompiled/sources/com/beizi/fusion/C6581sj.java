package com.beizi.fusion;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: com.beizi.fusion.sj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6581sj implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f26381a;

    public C6581sj(Context context) {
        this.f26381a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f26381a == null || interfaceC6391mc == null) {
            return;
        }
        if (!mo19516a()) {
            AbstractC6092bk.m20226a("Only supports Android 10.0 and above for Nubia");
            interfaceC6391mc.mo23004a(new C6738wj("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f26381a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new C6738wj("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new C6738wj("OAID query failed: " + bundleCall.getString("message"));
            }
            AbstractC6092bk.m20226a("OAID query success: " + string);
            interfaceC6391mc.mo23005a(string);
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            interfaceC6391mc.mo23004a(e);
        }
    }
}
