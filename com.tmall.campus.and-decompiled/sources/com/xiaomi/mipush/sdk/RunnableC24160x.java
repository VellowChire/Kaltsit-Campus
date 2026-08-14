package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.x */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24160x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76031a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f76032a;

    public RunnableC24160x(Context context, Intent intent) {
        this.f76031a = context;
        this.f76032a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f76031a.startService(this.f76032a);
        } catch (Exception e) {
            AbstractC24090b.m83710a(e.getMessage());
        }
    }
}
