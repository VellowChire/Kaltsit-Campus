package com.xiaomi.push;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.ai */
/* JADX INFO: loaded from: classes8.dex */
public class C24172ai {
    /* JADX INFO: renamed from: a */
    public static boolean m84026a(Context context) {
        try {
            return ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m84027b(Context context) {
        Intent intentRegisterReceiver = null;
        try {
            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
        }
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }
}
