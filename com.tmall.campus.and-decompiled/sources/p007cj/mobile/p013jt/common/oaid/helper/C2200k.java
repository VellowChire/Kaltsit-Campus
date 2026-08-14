package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2200k {

    /* JADX INFO: renamed from: a */
    public final Context f3102a;

    public C2200k(Context context) {
        this.f3102a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m1389a() {
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f3102a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall.getInt("code", -1) == 0) {
                return bundleCall.getString("id");
            }
            bundleCall.getString("message");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
