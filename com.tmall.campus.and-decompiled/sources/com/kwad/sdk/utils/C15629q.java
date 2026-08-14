package com.kwad.sdk.utils;

/* JADX INFO: renamed from: com.kwad.sdk.utils.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15629q {
    public static long boL;
    public static long sLaunchTime;

    /* JADX INFO: renamed from: a */
    public static String m71412a(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
    }

    public static void setLaunchTime(long j) {
        sLaunchTime = j;
    }

    public static void setInitStartTime(long j) {
        boL = j;
    }

    /* JADX INFO: renamed from: UD */
    public static long m71411UD() {
        return boL - sLaunchTime;
    }
}
