package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.kuaishou.weapon.p887p0.C12995g;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cr */
/* JADX INFO: loaded from: classes2.dex */
public class C5772cr {

    /* JADX INFO: renamed from: a */
    private static volatile C5772cr f21508a;

    private C5772cr() {
    }

    /* JADX INFO: renamed from: a */
    public static C5772cr m18419a() {
        if (f21508a == null) {
            synchronized (C5772cr.class) {
                try {
                    if (f21508a == null) {
                        f21508a = new C5772cr();
                    }
                } finally {
                }
            }
        }
        return f21508a;
    }

    /* JADX INFO: renamed from: a */
    public Boolean m18421a(Context context) {
        try {
            boolean z = false;
            if (C5735bn.m18234a(context).m18245a() < 29) {
                NetworkInfo networkInfoM18422b = m18422b(context);
                if (networkInfoM18422b != null && networkInfoM18422b.isConnected() && networkInfoM18422b.getType() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            NetworkCapabilities networkCapabilitiesM18420c = m18420c(context);
            if (networkCapabilitiesM18420c != null && networkCapabilitiesM18420c.hasCapability(12) && networkCapabilitiesM18420c.hasCapability(16) && networkCapabilitiesM18420c.hasTransport(1)) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: b */
    public NetworkInfo m18422b(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext.checkCallingOrSelfPermission(C12995g.f54641b) == 0) {
                return ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private NetworkCapabilities m18420c(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext.checkCallingOrSelfPermission(C12995g.f54641b) != 0) {
                return null;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
            return connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        } catch (Throwable unused) {
            return null;
        }
    }
}
