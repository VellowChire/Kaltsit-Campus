package com.meishu.sdk.core.safe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: loaded from: classes5.dex */
public class SafeBroadcastReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public void mo71691a(Context context, Intent intent) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            mo71691a(context, intent);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }
}
