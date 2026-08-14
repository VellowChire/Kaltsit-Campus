package com.ubixnow.ooooo;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: NubiaImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOO0O0o implements oOO0O00O {
    private final Context OooO00o;

    public oOOO0O0o(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    @SuppressLint({"AnnotateVersionCheck"})
    public boolean OooO00o() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        if (!OooO00o()) {
            oOO0O0O0.OooO00o("Only supports Android 10.0 and above for Nubia");
            ooo0o000.OooO00o(new oOO0O0("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.OooO00o.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call("getOAID", null, null);
            contentProviderClientAcquireContentProviderClient.close();
            if (bundleCall == null) {
                throw new oOO0O0("OAID query failed: bundle is null");
            }
            String string = bundleCall.getInt("code", -1) == 0 ? bundleCall.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new oOO0O0("OAID query failed: " + bundleCall.getString("message"));
            }
            oOO0O0O0.OooO00o("OAID query success: " + string);
            ooo0o000.OooO00o(string);
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            ooo0o000.OooO00o(e);
        }
    }
}
