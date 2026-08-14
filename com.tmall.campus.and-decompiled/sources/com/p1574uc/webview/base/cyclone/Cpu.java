package com.p1574uc.webview.base.cyclone;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class Cpu {
    public static int resetCpuAffinity() {
        int i = C23690a.f74078a;
        return i != -1000 ? i : resetCpuAffinityImpl();
    }

    private static native int resetCpuAffinityImpl();

    public static int setPreferEfficiencyCpu() {
        int i = C23690a.f74078a;
        return i != -1000 ? i : setPreferEfficiencyCpuImpl();
    }

    private static native int setPreferEfficiencyCpuImpl();

    public static int setPreferPerformanceCpu() {
        int i = C23690a.f74078a;
        return i != -1000 ? i : setPreferPerformanceCpuImpl();
    }

    private static native int setPreferPerformanceCpuImpl();
}
