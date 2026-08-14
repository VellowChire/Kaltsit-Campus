package com.beizi.fusion;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: com.beizi.fusion.rj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6553rj implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f26113a;

    public C6553rj(Context context) {
        this.f26113a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f26113a == null || interfaceC6363lc == null) {
            return;
        }
        if (!mo19443a()) {
            AbstractC6007ak.m19535a("Only supports Android 10.0 and above for Nubia");
            interfaceC6363lc.mo22725a(new C6665vj("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f26113a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new C6665vj("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new C6665vj("OAID query failed: " + bundleCall.getString("message"));
            }
            AbstractC6007ak.m19535a("OAID query success: " + string);
            interfaceC6363lc.mo22726a(string);
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            interfaceC6363lc.mo22725a(e);
        }
    }
}
