package com.anythink.core.common.p117d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: renamed from: com.anythink.core.common.d.m */
/* JADX INFO: loaded from: classes2.dex */
public class C4563m {

    /* JADX INFO: renamed from: b */
    private static volatile C4563m f11672b;

    /* JADX INFO: renamed from: a */
    Context f11673a;

    private C4563m(Context context) {
        this.f11673a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C4563m m8141a(Context context) {
        if (f11672b == null) {
            synchronized (C4563m.class) {
                try {
                    if (f11672b == null) {
                        f11672b = new C4563m(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11672b;
    }

    /* JADX INFO: renamed from: a */
    public final void m8143a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.f11673a).registerReceiver(broadcastReceiver, intentFilter);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            LocalBroadcastManager.getInstance(this.f11673a).registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8142a(BroadcastReceiver broadcastReceiver) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.f11673a).unregisterReceiver(broadcastReceiver);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            LocalBroadcastManager.getInstance(this.f11673a).unregisterReceiver(broadcastReceiver);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8144a(Intent intent) {
        try {
            try {
                LocalBroadcastManager.getInstance(this.f11673a).sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            LocalBroadcastManager.getInstance(this.f11673a).sendBroadcast(intent);
        }
    }
}
