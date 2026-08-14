package com.kwad.sdk.core.p1113e.p1114a;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15022g {
    private Context mContext;

    public C15022g(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        String string;
        string = "";
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall != null) {
                string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : "";
                C14994c.m68254i("NubiaDeviceIDHelper", "getOAID oaid:" + string + "faledMsg:" + bundleCall.getString("message"));
            }
        } catch (Exception e) {
            C14994c.m68254i("NubiaDeviceIDHelper", "getOAID fail");
            C14994c.printStackTraceOnly(e);
        }
        return string;
    }
}
