package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.av */
/* JADX INFO: loaded from: classes8.dex */
public class C24185av {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f76103a = false;

    /* JADX INFO: renamed from: a */
    public static void m84085a(Class<?> cls, Context context) {
        if (f76103a) {
            return;
        }
        try {
            f76103a = true;
            cls.getDeclaredMethod("InitEntry", Context.class).invoke(cls, context);
        } catch (Throwable th) {
            AbstractC24090b.m83710a("mdid:load lib error " + th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84086a(Context context) {
        try {
            Class<?> clsM86352a = C24526t.m86352a(context, "com.bun.miitmdid.core.JLibrary");
            if (clsM86352a == null) {
                return false;
            }
            m84085a(clsM86352a, context);
            return true;
        } catch (Throwable th) {
            AbstractC24090b.m83710a("mdid:check error " + th);
            return false;
        }
    }
}
