package com.smartdigimkt.p1369n;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.smartdigimkt.n.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C18296x {

    /* JADX INFO: renamed from: a */
    public final Context f67866a;

    public C18296x(Context context) {
        this.f67866a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m77331a() {
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f67866a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            return (bundleCall == null || bundleCall.getInt("code", -1) != 0) ? "" : bundleCall.getString("id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}
