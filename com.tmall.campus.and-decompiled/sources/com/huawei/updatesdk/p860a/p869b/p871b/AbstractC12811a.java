package com.huawei.updatesdk.p860a.p869b.p871b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.b.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12811a extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public abstract void mo57720a(Context context, C12812b c12812b);

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        mo57720a(context, C12812b.m57721a(intent));
    }
}
