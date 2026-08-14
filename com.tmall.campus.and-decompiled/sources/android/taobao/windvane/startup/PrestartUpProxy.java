package android.taobao.windvane.startup;

import android.content.Context;
import android.taobao.windvane.thread.ThreadPoolProvider;
import android.taobao.windvane.trace.TraceUtils;
import android.taobao.windvane.util.TaoLog;
import com.p1574uc.webview.export.multiprocess.PreStartup;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class PrestartUpProxy {
    public static final AtomicBoolean sHasRun = new AtomicBoolean(false);

    public static void startupAsync(final Context context) {
        if (context != null && sHasRun.compareAndSet(false, true)) {
            ThreadPoolProvider.getThreadPool().execute(new Runnable() { // from class: android.taobao.windvane.startup.PrestartUpProxy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        TraceUtils.beginSection("preStartup");
                        PreStartup.startup(context);
                        TraceUtils.endSection();
                    } catch (Exception e) {
                        TaoLog.m19e("PrestartUpProxy", "startup failed: " + e.getMessage());
                    }
                }
            });
        }
    }
}
