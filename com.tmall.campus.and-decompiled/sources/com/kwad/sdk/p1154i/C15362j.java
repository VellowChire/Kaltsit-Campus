package com.kwad.sdk.p1154i;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.sdk.i.j */
/* JADX INFO: loaded from: classes5.dex */
final class C15362j {
    private static final AtomicInteger biN = new AtomicInteger(1);
    private static final ExecutorService biO = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.sdk.i.j.1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(Thread.currentThread().getThreadGroup(), runnable, "ksad-lm-thread-" + C15362j.biN.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }
    });
    private static final Handler bgW = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: Sa */
    public static void m70033Sa() {
    }

    /* JADX INFO: renamed from: Sb */
    public static void m70034Sb() {
    }

    /* JADX INFO: renamed from: a */
    public static void m70036a(AbstractRunnableC15366n abstractRunnableC15366n) {
        biO.execute(abstractRunnableC15366n);
    }

    /* JADX INFO: renamed from: m */
    public static double m70040m(double d) {
        return new BigDecimal(Double.toString(1.0d)).divide(new BigDecimal(Double.toString(d)), 0, RoundingMode.HALF_UP).doubleValue();
    }

    /* JADX INFO: renamed from: R */
    public static boolean m70032R(@Nullable List<?> list) {
        return list == null || list.isEmpty();
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void closeQuietly(URLConnection uRLConnection) {
        try {
            if (uRLConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnection).disconnect();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: an */
    public static void m70037an(String str, String str2) {
        Log.d(m70039ha(str), m70038eJ(str2));
    }

    /* JADX INFO: renamed from: ha */
    private static String m70039ha(String str) {
        return "KSAd_LM_" + str;
    }

    /* JADX INFO: renamed from: eJ */
    private static String m70038eJ(String str) {
        return str + TextNode.PADDING_TEXT + m70031DH();
    }

    /* JADX INFO: renamed from: DH */
    private static String m70031DH() {
        return "";
    }
}
