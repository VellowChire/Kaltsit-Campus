package com.anythink.odopt.p222a.p223a;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5565n {

    /* JADX INFO: renamed from: a */
    private Context f20255a;

    public C5565n(Context context) {
        this.f20255a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m17110a() {
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f20255a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null || bundleCall.getInt("code", -1) != 0) {
                return "";
            }
            return bundleCall.getString("id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}
