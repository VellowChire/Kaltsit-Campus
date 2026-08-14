package com.kwad.sdk.core.threads;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.core.threads.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15159a {
    private static Map<String, WeakReference<a>> aYp = new ConcurrentHashMap();

    /* JADX INFO: renamed from: NR */
    public static synchronized Handler m69238NR() {
        return m69239fp("reportHT").getHandler();
    }

    @NonNull
    /* JADX INFO: renamed from: fp */
    private static a m69239fp(String str) {
        WeakReference<a> weakReference = aYp.get(str);
        if (weakReference == null || weakReference.get() == null) {
            a aVar = new a(str);
            aYp.put(str, new WeakReference<>(aVar));
            return aVar;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.threads.a$a */
    public static class a {
        private HandlerThread aYq;

        /* JADX INFO: renamed from: jk */
        private Handler f59646jk;

        public a(String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                str2 = "ksad-HT";
            } else {
                str2 = "ksad-" + str;
            }
            HandlerThread handlerThread = new HandlerThread(str2);
            this.aYq = handlerThread;
            handlerThread.start();
            this.f59646jk = new Handler(this.aYq.getLooper());
        }

        public final Handler getHandler() {
            return this.f59646jk;
        }
    }
}
