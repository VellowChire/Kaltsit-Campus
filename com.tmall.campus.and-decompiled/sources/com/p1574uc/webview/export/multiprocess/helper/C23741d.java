package com.p1574uc.webview.export.multiprocess.helper;

import android.os.StrictMode;
import java.io.Closeable;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23741d implements Closeable {

    /* JADX INFO: renamed from: a */
    private final StrictMode.ThreadPolicy f74262a;

    /* JADX INFO: renamed from: b */
    private final StrictMode.VmPolicy f74263b;

    private C23741d(StrictMode.ThreadPolicy threadPolicy) {
        this.f74262a = threadPolicy;
        this.f74263b = null;
    }

    private C23741d(StrictMode.ThreadPolicy threadPolicy, byte b) {
        this(threadPolicy);
    }

    /* JADX INFO: renamed from: a */
    public static C23741d m81758a() {
        return new C23741d(StrictMode.allowThreadDiskReads(), (byte) 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        StrictMode.ThreadPolicy threadPolicy = this.f74262a;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        StrictMode.VmPolicy vmPolicy = this.f74263b;
        if (vmPolicy != null) {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }
}
