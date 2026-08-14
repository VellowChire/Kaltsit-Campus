package com.meishu.sdk.core.oaid.impl;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.k */
/* JADX INFO: compiled from: NubiaImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16010k implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59996a;

    public C16010k(Context context) {
        this.f59996a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    @SuppressLint({"AnnotateVersionCheck"})
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59996a == null || interfaceC15995a == null) {
            return;
        }
        if (!mo71759a()) {
            ((C16096l) interfaceC15995a).m71925a(new OAIDException("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f59996a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new OAIDException("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string != null && string.length() != 0) {
                ((C16096l) interfaceC15995a).m71926a(string);
                return;
            }
            throw new OAIDException("OAID query failed: " + bundleCall.getString("message"));
        } catch (Exception e) {
            ((C16096l) interfaceC15995a).m71925a(e);
        }
    }
}
