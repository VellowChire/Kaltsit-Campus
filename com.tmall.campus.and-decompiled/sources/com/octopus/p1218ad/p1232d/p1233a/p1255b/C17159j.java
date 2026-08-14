package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.j */
/* JADX INFO: compiled from: NubiaImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17159j implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63049a;

    public C17159j(Context context) {
        this.f63049a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    @SuppressLint({"AnnotateVersionCheck"})
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63049a == null || interfaceC17166c == null) {
            return;
        }
        if (!mo74393a()) {
            C17169f.m74406a("Only supports Android 10.0 and above for Nubia");
            interfaceC17166c.mo74331a(new C17168e("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f63049a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new C17168e("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new C17168e("OAID query failed: " + bundleCall.getString("message"));
            }
            C17169f.m74406a("OAID query success: " + string);
            interfaceC17166c.mo74332a(string);
        } catch (Exception e) {
            C17169f.m74406a(e);
            interfaceC17166c.mo74331a(e);
        }
    }
}
