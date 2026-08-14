package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12883a {
    /* JADX INFO: renamed from: a */
    public static void m57992a(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver == null || context == null) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e) {
            C12796a.m57642b("ActivityUtil", "unregisterReceiver error:" + e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57993a(Context context, IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        if (intentFilter == null || broadcastReceiver == null || m57994a(context)) {
            return;
        }
        try {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } catch (IllegalArgumentException e) {
            C12796a.m57642b("ActivityUtil", "registerReceiver error:" + e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57994a(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            return false;
        }
        C12796a.m57642b("ActivityUtil", "activity has bean finished, cannot instance:" + activity);
        return true;
    }
}
