package com.p1574uc.webview.base.klog;

import android.os.AsyncTask;
import android.os.Build;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.annotations.Reflection;
import com.p1574uc.webview.base.klog.ILogger;
import com.p1574uc.webview.base.task.C23707b;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class KLogHandler {

    /* JADX INFO: renamed from: com.uc.webview.base.klog.KLogHandler$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class C23704b {

        /* JADX INFO: renamed from: a */
        private static volatile boolean f74113a;

        /* JADX INFO: renamed from: b */
        private static final GlobalSettings.Observer f74114b = new GlobalSettings.Observer() { // from class: com.uc.webview.base.klog.KLogHandler.b.1
            @Override // com.uc.webview.base.GlobalSettings.Observer
            public final void onValueChanged(int i, String str) {
                if (i == 50) {
                    boolean unused = C23704b.f74113a = Boolean.valueOf(str).booleanValue();
                } else if (i == 84) {
                    Log.m81512a(Boolean.valueOf(str).booleanValue());
                }
            }
        };

        static {
            f74113a = GlobalSettings.getBoolValue(50);
            f74113a = true;
            Log.m81512a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81653a(boolean z) {
        boolean unused = C23704b.f74113a = z;
        GlobalSettings.set(50, z);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81654a() {
        return C23704b.f74113a;
    }

    @Reflection
    public static void postLogMessage(long j, int i, int i2, int i3, String str, String str2, Throwable th) {
        m81652a(new C23705a(j, i, i2, i3, str, str2, th));
    }

    /* JADX INFO: renamed from: com.uc.webview.base.klog.KLogHandler$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class RunnableC23703a implements Runnable {

        /* JADX INFO: renamed from: a */
        private static final RunnableC23703a f74110a = new RunnableC23703a();

        /* JADX INFO: renamed from: b */
        private final ConcurrentLinkedQueue<C23705a> f74111b = new ConcurrentLinkedQueue<>();

        /* JADX INFO: renamed from: c */
        private final AtomicBoolean f74112c = new AtomicBoolean(false);

        private RunnableC23703a() {
        }

        /* JADX INFO: renamed from: a */
        public static void m81656a(C23705a c23705a) {
            RunnableC23703a runnableC23703a = f74110a;
            runnableC23703a.f74111b.add(c23705a);
            if (runnableC23703a.f74112c.get()) {
                return;
            }
            runnableC23703a.f74112c.set(true);
            try {
                if (Build.VERSION.SDK_INT < 30) {
                    AsyncTask.SERIAL_EXECUTOR.execute(runnableC23703a);
                } else {
                    C23707b.a.f74128a.m81664a(runnableC23703a);
                }
            } catch (Throwable th) {
                android.util.Log.e("thread", "post to thread pool failed", th);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            do {
                try {
                    C23705a c23705aPoll = this.f74111b.poll();
                    while (c23705aPoll != null) {
                        KLogHandler.m81655b(c23705aPoll);
                        c23705aPoll = this.f74111b.poll();
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            } while (this.f74111b.peek() != null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81652a(C23705a c23705a) {
        if (C23704b.f74113a) {
            RunnableC23703a.m81656a(c23705a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m81655b(C23705a c23705a) {
        ILogger iLogger = ILogger.Instance.get();
        if (iLogger != null) {
            int i = c23705a.f74120f;
            String str = c23705a.f74121g;
            String str2 = "[" + String.valueOf(c23705a.f74119e) + TextNode.PADDING_TEXT + c23705a.f74117c + TextNode.PADDING_TEXT + c23705a.f74118d + "] " + c23705a.f74122h;
            Throwable th = c23705a.f74123i;
            if (i == 1) {
                iLogger.mo13i(str, str2, th);
                return;
            }
            if (i == 2) {
                iLogger.mo14w(str, str2, th);
            } else if (i == 3) {
                iLogger.mo12e(str, str2, th);
            } else {
                iLogger.mo11d(str, str2, th);
            }
        }
    }
}
