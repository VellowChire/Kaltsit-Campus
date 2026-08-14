package com.octopus.p1218ad.p1232d;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.octopus.ad.d.e */
/* JADX INFO: compiled from: HandlerUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17183e {

    /* JADX INFO: renamed from: a */
    private static final Handler f63089a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m74517a(Runnable runnable, long j) {
        f63089a.postDelayed(runnable, j);
    }
}
