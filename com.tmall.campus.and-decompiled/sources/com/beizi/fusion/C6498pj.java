package com.beizi.fusion;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.beizi.fusion.pj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6498pj {

    /* JADX INFO: renamed from: a */
    private Context f25783a;

    public C6498pj(Context context) {
        this.f25783a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m23796a() {
        Bundle bundleCall;
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f25783a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
        } catch (Exception unused) {
        }
        if (bundleCall.getInt("code", -1) == 0) {
            return bundleCall.getString("id");
        }
        bundleCall.getString("message");
        return null;
    }
}
