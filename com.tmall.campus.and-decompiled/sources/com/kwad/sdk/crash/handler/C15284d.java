package com.kwad.sdk.crash.handler;

import android.content.Context;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.model.message.JavaExceptionMessage;
import com.kwad.sdk.crash.p1143b.C15263a;
import java.lang.Thread;

/* JADX INFO: renamed from: com.kwad.sdk.crash.handler.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15284d implements Thread.UncaughtExceptionHandler {
    private Context context;
    private volatile boolean bez = false;
    private Thread.UncaughtExceptionHandler beA = Thread.getDefaultUncaughtExceptionHandler();

    public C15284d(Context context) {
        this.context = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            if (this.bez) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "SDK捕获 uncaughtException 正在处理 ex=" + th.getMessage());
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.beA;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
            }
            this.bez = true;
            C14994c.m68247d("AnrAndNativeAdExceptionCollector", "thread=" + thread + " ex=" + th.getMessage());
            if (C15263a.m69627v(th)) {
                JavaExceptionMessage javaExceptionMessage = new JavaExceptionMessage();
                javaExceptionMessage.mCrashSource = 1;
                C15283c.m69716Qs().m69718a(th, javaExceptionMessage, this.context);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.beA;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        } catch (Throwable unused) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.beA;
            if (uncaughtExceptionHandler3 != null) {
                uncaughtExceptionHandler3.uncaughtException(thread, th);
            }
        }
    }
}
