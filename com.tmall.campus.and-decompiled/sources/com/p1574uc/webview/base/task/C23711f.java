package com.p1574uc.webview.base.task;

import android.os.Handler;
import android.os.HandlerThread;
import com.p1574uc.webview.base.Log;

/* JADX INFO: renamed from: com.uc.webview.base.task.f */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23711f {

    /* JADX INFO: renamed from: a */
    public HandlerThread f74154a;

    /* JADX INFO: renamed from: b */
    public Handler f74155b;

    /* JADX INFO: renamed from: a */
    public static final String m81688a(String str) {
        return "u4sdk-".concat(String.valueOf(str));
    }

    public C23711f(String str) {
        HandlerThread handlerThread = new HandlerThread(str, 0);
        this.f74154a = handlerThread;
        handlerThread.start();
        this.f74155b = new Handler(this.f74154a.getLooper());
        Log.m81515d("Task.trd", "create: ".concat(String.valueOf(str)));
    }

    public final void finalize() throws Throwable {
        this.f74154a.quit();
    }
}
