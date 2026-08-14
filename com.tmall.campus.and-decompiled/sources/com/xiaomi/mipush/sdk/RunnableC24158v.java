package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.v */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24158v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76028a;

    public RunnableC24158v(Context context) {
        this.f76028a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageInfo packageInfo = this.f76028a.getPackageManager().getPackageInfo(this.f76028a.getPackageName(), 4612);
            C24157u.m84003c(this.f76028a);
            C24157u.m84005d(this.f76028a, packageInfo);
            C24157u.m84004c(this.f76028a, packageInfo);
        } catch (Throwable th) {
            Log.e("ManifestChecker", "", th);
        }
    }
}
