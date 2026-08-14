package com.vivo.push;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.m */
/* JADX INFO: compiled from: PushClientThread.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24053m {

    /* JADX INFO: renamed from: a */
    private static final Handler f75762a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private static final HandlerThread f75763b;

    /* JADX INFO: renamed from: c */
    private static final Handler f75764c;

    static {
        HandlerThread handlerThread = new HandlerThread("push_client_thread");
        f75763b = handlerThread;
        handlerThread.start();
        f75764c = new HandlerC24056n(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public static void m83546a(AbstractRunnableC24052l abstractRunnableC24052l) {
        if (abstractRunnableC24052l == null) {
            C24077o.m83632a("PushClientThread", "client thread error, task is null!");
            return;
        }
        int iM83545a = abstractRunnableC24052l.m83545a();
        Message message = new Message();
        message.what = iM83545a;
        message.obj = abstractRunnableC24052l;
        f75764c.sendMessageDelayed(message, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static void m83547a(Runnable runnable) {
        Handler handler = f75764c;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 15000L);
    }

    /* JADX INFO: renamed from: b */
    public static void m83548b(Runnable runnable) {
        f75762a.post(runnable);
    }

    /* JADX INFO: renamed from: c */
    public static void m83549c(Runnable runnable) {
        Handler handler = f75764c;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
