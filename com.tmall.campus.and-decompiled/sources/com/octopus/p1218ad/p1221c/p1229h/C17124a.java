package com.octopus.p1218ad.p1221c.p1229h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.octopus.p1218ad.p1221c.p1229h.C17130g;
import com.octopus.p1218ad.p1221c.p1229h.InterfaceC17126c;

/* JADX INFO: renamed from: com.octopus.ad.c.h.a */
/* JADX INFO: compiled from: GetHeytapOpenId.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17124a {

    /* JADX INFO: renamed from: a */
    public InterfaceC17126c f62896a = null;

    /* JADX INFO: renamed from: b */
    public String f62897b = null;

    /* JADX INFO: renamed from: c */
    public String f62898c = null;

    /* JADX INFO: renamed from: d */
    public Object f62899d = new Object();

    /* JADX INFO: renamed from: e */
    public ServiceConnection f62900e = new ServiceConnectionC17127d(this);

    /* JADX INFO: renamed from: com.octopus.ad.c.h.a$a */
    /* JADX INFO: compiled from: GetHeytapOpenId.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C17124a f62902a = new C17124a(null);
    }

    public C17124a(ServiceConnectionC17127d serviceConnectionC17127d) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m74199a(Context context) {
        boolean z = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 0);
            if (Build.VERSION.SDK_INT < 28 ? !(packageInfo == null || packageInfo.versionCode < 1) : !(packageInfo == null || packageInfo.getLongVersionCode() < 1)) {
                z = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final String m74198a(Context context, String str) {
        if (TextUtils.isEmpty(this.f62897b)) {
            this.f62897b = context.getPackageName();
        }
        String strMo74202a = null;
        if (TextUtils.isEmpty(this.f62898c)) {
            this.f62898c = new C17130g(new C17130g.a() { // from class: com.octopus.ad.c.h.a.1
                @Override // com.octopus.p1218ad.p1221c.p1229h.C17130g.a
                /* JADX INFO: renamed from: a */
                public String mo74201a(String str2, String str3, String str4) {
                    return str3;
                }
            }).m74211a(context, null);
        }
        try {
            strMo74202a = ((InterfaceC17126c.a.C26210a) this.f62896a).mo74202a(this.f62897b, this.f62898c, str);
        } catch (RemoteException unused) {
        }
        return TextUtils.isEmpty(strMo74202a) ? "" : strMo74202a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m74200b(Context context, String str) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalStateException("Cannot run on MainThread");
            }
            if (this.f62896a == null) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
                intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
                if (context.bindService(intent, this.f62900e, 1)) {
                    synchronized (this.f62899d) {
                        try {
                            this.f62899d.wait(C3774b.f5560a);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
                if (this.f62896a == null) {
                    return "";
                }
            }
            return m74198a(context, str);
        } catch (Throwable th) {
            throw th;
        }
    }
}
