package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.h */
/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12684h {

    /* JADX INFO: renamed from: a */
    public ServiceConnection f53463a;

    /* JADX INFO: renamed from: b */
    public Messenger f53464b = null;

    /* JADX INFO: renamed from: a */
    public boolean m57106a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.f53463a = new ServiceConnectionC12683g(this, bundle, applicationContext);
        HMSLog.m57339i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f53463a, 1);
    }
}
