package com.heytap.mcssdk.p840f;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.f */
/* JADX INFO: loaded from: classes4.dex */
public class C12368f {

    /* JADX INFO: renamed from: a */
    public static final ExecutorService f52634a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    public static Handler f52635b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m56009a(Runnable runnable) {
        f52634a.execute(runnable);
    }

    /* JADX INFO: renamed from: b */
    public static void m56010b(Runnable runnable) {
        f52635b.post(runnable);
    }
}
