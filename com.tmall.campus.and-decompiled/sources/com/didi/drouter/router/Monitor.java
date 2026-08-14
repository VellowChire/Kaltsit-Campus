package com.didi.drouter.router;

import android.os.Handler;
import android.os.HandlerThread;
import com.didi.drouter.utils.RouterExecutor;
import com.didi.drouter.utils.RouterLogger;

/* JADX INFO: loaded from: classes4.dex */
public class Monitor {
    public static Handler timeoutHandler;

    public static void startMonitor(final Request request, final Result result) {
        long j = request.holdTimeout;
        if (j > 0) {
            check();
            RouterLogger.getCoreLogger().m55696d("monitor for request \"%s\" start, count down \"%sms\"", request.getNumber(), Long.valueOf(j));
            timeoutHandler.postDelayed(new Runnable() { // from class: com.didi.drouter.router.Monitor$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Monitor.lambda$startMonitor$1(request);
                }
            }, j);
        }
    }

    public static /* synthetic */ void lambda$startMonitor$1(final Request request) {
        RouterExecutor.submit(new Runnable() { // from class: com.didi.drouter.router.Monitor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ResultAgent.release(request, "timeout");
            }
        });
    }

    public static void check() {
        if (timeoutHandler == null) {
            synchronized (Monitor.class) {
                try {
                    if (timeoutHandler == null) {
                        HandlerThread handlerThread = new HandlerThread("timeout-monitor-thread");
                        handlerThread.start();
                        timeoutHandler = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }
}
