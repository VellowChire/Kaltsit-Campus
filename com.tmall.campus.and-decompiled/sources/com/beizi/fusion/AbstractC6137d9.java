package com.beizi.fusion;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.beizi.fusion.d9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6137d9 {

    /* JADX INFO: renamed from: a */
    private static final Handler f23515a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m20680a(Runnable runnable, long j) {
        f23515a.postDelayed(runnable, j);
    }
}
