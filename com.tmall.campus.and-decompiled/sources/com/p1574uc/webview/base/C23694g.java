package com.p1574uc.webview.base;

import com.p1574uc.webview.base.cyclone.Cpu;

/* JADX INFO: renamed from: com.uc.webview.base.g */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23694g implements AutoCloseable {
    /* JADX INFO: renamed from: a */
    public static C23694g m81571a() {
        if (GlobalSettings.getBoolValue(94)) {
            return new C23694g();
        }
        return null;
    }

    private C23694g() {
        Cpu.setPreferPerformanceCpu();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Cpu.resetCpuAffinity();
    }
}
