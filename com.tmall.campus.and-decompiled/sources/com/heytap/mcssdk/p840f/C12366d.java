package com.heytap.mcssdk.p840f;

import android.content.Context;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.d */
/* JADX INFO: loaded from: classes4.dex */
public class C12366d {
    /* JADX INFO: renamed from: a */
    public static void m56003a(Context context, boolean z) {
        context.getSharedPreferences("shared_msg_sdk", 0).edit().putBoolean("hasDefaultChannelCreated", z).commit();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56004a(Context context) {
        return context.getSharedPreferences("shared_msg_sdk", 0).getBoolean("hasDefaultChannelCreated", false);
    }
}
