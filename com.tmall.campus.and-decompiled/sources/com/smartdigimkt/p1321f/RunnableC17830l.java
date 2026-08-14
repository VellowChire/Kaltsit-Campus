package com.smartdigimkt.p1321f;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.kuaishou.weapon.p887p0.C12995g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.f.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17830l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17831m f65960b;

    public RunnableC17830l(C17831m c17831m, Context context) {
        this.f65960b = c17831m;
        this.f65959a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f65959a.getSystemService("connectivity");
            if (connectivityManager != null) {
                Context context = this.f65959a;
                char[] cArr = AbstractC19247k.f70998a;
                try {
                    if (context.getPackageManager().checkPermission(C12995g.f54641b, context.getPackageName()) == 0) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (AbstractC19247k.m78341g(this.f65959a) && activeNetworkInfo.getType() == 1) {
                            this.f65960b.f65961a.m76813c();
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
