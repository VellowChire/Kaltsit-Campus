package com.taobao.android.sopatch.common;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class Global {
    private String appVersion;
    private Context context;
    private Executor executor;

    private Global() {
    }

    public static Global instance() {
        return Holder.INSTANCE;
    }

    public Context context() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public String appVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public Executor executor() {
        if (this.executor == null) {
            synchronized (this) {
                try {
                    if (this.executor == null) {
                        this.executor = new InnerExecutor();
                    }
                } finally {
                }
            }
        }
        return this.executor;
    }

    public void setExecutor(Executor executor) {
        if (executor == null) {
            return;
        }
        synchronized (this) {
            try {
                Executor executor2 = this.executor;
                if (executor2 != null && (executor2 instanceof InnerExecutor)) {
                    ((InnerExecutor) executor2).shutdown();
                }
                this.executor = executor;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class Holder {
        private static final Global INSTANCE = new Global();

        private Holder() {
        }
    }

    public static class InnerExecutor implements Executor {
        ThreadPoolExecutor threadPool;

        private InnerExecutor() {
            this.threadPool = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.android.sopatch.common.Global.InnerExecutor.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "sopatch");
                }
            });
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.threadPool.execute(runnable);
        }

        public void shutdown() {
            this.threadPool.shutdown();
        }
    }
}
