package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: loaded from: classes8.dex */
public class FTOSPushHelper {

    /* JADX INFO: renamed from: a */
    public static long f75905a = 0;

    /* JADX INFO: renamed from: a */
    public static volatile boolean f75906a = false;

    /* JADX INFO: renamed from: a */
    public static void m83778a(Context context) {
        AbstractPushManager abstractPushManagerM83960a = C24142f.m83957a(context).m83960a(EnumC24141e.ASSEMBLE_PUSH_FTOS);
        if (abstractPushManagerM83960a != null) {
            AbstractC24090b.m83710a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            abstractPushManagerM83960a.register();
        }
    }

    public static void doInNetworkChange(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j = f75905a;
            if (j <= 0 || j + 300000 <= jElapsedRealtime) {
                f75905a = jElapsedRealtime;
                m83778a(context);
            }
        }
    }

    public static boolean getNeedRegister() {
        return f75906a;
    }
}
