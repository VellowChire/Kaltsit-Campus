package com.meizu.cloud.pushsdk.p1195d.p1203f;

import com.meizu.cloud.pushinternal.DebugLogger;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.f.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16651c {

    /* JADX INFO: renamed from: a */
    public static int f62025a;

    /* JADX INFO: renamed from: a */
    public static String m72920a() {
        return Thread.currentThread().getName();
    }

    /* JADX INFO: renamed from: a */
    public static String m72921a(String str) {
        return "PushTracker->" + str;
    }

    /* JADX INFO: renamed from: a */
    public static String m72922a(String str, Object... objArr) {
        return m72920a() + "|" + String.format(str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m72923a(EnumC16650b enumC16650b) {
        f62025a = enumC16650b.m72919a();
    }

    /* JADX INFO: renamed from: a */
    public static void m72924a(String str, String str2, Object... objArr) {
        if (f62025a >= EnumC16650b.ERROR.m72919a()) {
            DebugLogger.m72305e(m72921a(str), m72922a(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m72925b(String str, String str2, Object... objArr) {
        if (f62025a >= EnumC16650b.DEBUG.m72919a()) {
            DebugLogger.m72304d(m72921a(str), m72922a(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m72926c(String str, String str2, Object... objArr) {
        if (f62025a >= EnumC16650b.VERBOSE.m72919a()) {
            DebugLogger.m72307i(m72921a(str), m72922a(str2, objArr));
        }
    }
}
