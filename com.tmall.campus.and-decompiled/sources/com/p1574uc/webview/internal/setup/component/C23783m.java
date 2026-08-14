package com.p1574uc.webview.internal.setup.component;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.m */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23783m {

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.m$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final Handler f74507a;

        static {
            HandlerThread handlerThread = new HandlerThread("U4Pars.WD");
            handlerThread.start();
            f74507a = new Handler(handlerThread.getLooper());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81984a(String str, Runnable runnable, int i) {
        a.f74507a.removeCallbacks(runnable);
        long j = i;
        C23778h.m81924a(str, "%.1f 秒后检测【%s】是否超时（%s）", Float.valueOf(i / 1000.0f), runnable, C23795y.m82057a(j));
        a.f74507a.postDelayed(runnable, j);
    }

    /* JADX INFO: renamed from: a */
    public static void m81983a(String str, Runnable runnable) {
        C23778h.m81924a(str, "Cancel timeChecker(%s)", runnable);
        a.f74507a.removeCallbacks(runnable);
    }
}
