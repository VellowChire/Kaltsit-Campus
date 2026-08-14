package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ak */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24126ak implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f75944a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f75945a;

    public RunnableC24126ak(Context context, Intent intent) {
        this.f75944a = context;
        this.f75945a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        PushMessageHandler.m83819b(this.f75944a, this.f75945a);
    }
}
