package com.xiaomi.push.service.receivers;

import android.content.Context;

/* JADX INFO: renamed from: com.xiaomi.push.service.receivers.a */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24517a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f78148a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NetworkStatusReceiver f78149a;

    public RunnableC24517a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f78149a = networkStatusReceiver;
        this.f78148a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f78149a.m86332a(this.f78148a);
    }
}
