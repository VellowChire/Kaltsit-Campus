package p007cj.mobile;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class _hj implements _eg {

    /* JADX INFO: renamed from: _a */
    public Context f1321_a;

    public _hj(Context context) {
        this.f1321_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        Bundle bundleCall;
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.f1321_a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : "";
        if (_a4Var != null) {
            _a4Var.mo379_a(string);
        }
    }
}
