package com.smartdigimkt.p1318e3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: renamed from: com.smartdigimkt.e3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17794a {

    /* JADX INFO: renamed from: b */
    public static volatile C17794a f65890b;

    /* JADX INFO: renamed from: a */
    public final Context f65891a;

    public C17794a(Context context) {
        this.f65891a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17794a m76777a(Context context) {
        if (f65890b == null) {
            synchronized (C17794a.class) {
                try {
                    if (f65890b == null) {
                        f65890b = new C17794a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f65890b;
    }

    /* JADX INFO: renamed from: a */
    public final void m76778a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.f65891a).registerReceiver(broadcastReceiver, intentFilter);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            LocalBroadcastManager.getInstance(this.f65891a).registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76779a(Intent intent) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.f65891a).sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            LocalBroadcastManager.getInstance(this.f65891a).sendBroadcast(intent);
        }
    }
}
