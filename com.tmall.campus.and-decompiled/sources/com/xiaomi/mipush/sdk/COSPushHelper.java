package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: loaded from: classes8.dex */
public class COSPushHelper {

    /* JADX INFO: renamed from: a */
    public static long f75903a = 0;

    /* JADX INFO: renamed from: a */
    public static volatile boolean f75904a = false;

    public static void doInNetworkChange(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j = f75903a;
            if (j <= 0 || j + 300000 <= jElapsedRealtime) {
                f75903a = jElapsedRealtime;
                registerCOSAssemblePush(context);
            }
        }
    }

    public static boolean getNeedRegister() {
        return f75904a;
    }

    public static void registerCOSAssemblePush(Context context) {
        AbstractPushManager abstractPushManagerM83960a = C24142f.m83957a(context).m83960a(EnumC24141e.ASSEMBLE_PUSH_COS);
        if (abstractPushManagerM83960a != null) {
            AbstractC24090b.m83710a("ASSEMBLE_PUSH :  register cos when network change!");
            abstractPushManagerM83960a.register();
        }
    }
}
