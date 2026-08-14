package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.push.h */
/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12706h {

    /* JADX INFO: renamed from: a */
    public ServiceConnection f53551a;

    /* JADX INFO: renamed from: b */
    public Messenger f53552b = null;

    /* JADX INFO: renamed from: a */
    public boolean m57188a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.f53551a = new ServiceConnectionC12705g(this, bundle, applicationContext);
        HMSLog.m57339i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f53551a, 1);
    }
}
