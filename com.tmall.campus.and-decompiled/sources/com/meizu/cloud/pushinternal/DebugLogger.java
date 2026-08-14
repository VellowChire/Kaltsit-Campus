package com.meizu.cloud.pushinternal;

import android.content.Context;
import com.meizu.cloud.pushsdk.p1182b.C16578g;

/* JADX INFO: loaded from: classes5.dex */
public class DebugLogger {
    public static boolean debug = false;

    /* JADX INFO: renamed from: d */
    public static void m72304d(String str, String str2) {
        C16578g.m72441b().mo72399a(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m72305e(String str, String str2) {
        C16578g.m72441b().mo72408d(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m72306e(String str, String str2, Throwable th) {
        C16578g.m72441b().mo72400a(str, str2, th);
    }

    public static void flush() {
        C16578g.m72441b().mo72401a(false);
    }

    /* JADX INFO: renamed from: i */
    public static void m72307i(String str, String str2) {
        C16578g.m72441b().mo72404b(str, str2);
    }

    public static void init(Context context) {
        C16578g.m72441b().m72442a(context);
    }

    public static void init(Context context, String str) {
        C16578g.m72441b().m72443a(context, str);
    }

    public static boolean isDebuggable() {
        return C16578g.m72441b().mo72402a();
    }

    public static void switchDebug(boolean z) {
        C16578g.m72441b().mo72405b(z);
    }

    /* JADX INFO: renamed from: w */
    public static void m72308w(String str, String str2) {
        C16578g.m72441b().mo72407c(str, str2);
    }
}
