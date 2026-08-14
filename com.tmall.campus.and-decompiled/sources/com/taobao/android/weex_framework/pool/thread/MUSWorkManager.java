package com.taobao.android.weex_framework.pool.thread;

import androidx.annotation.MainThread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@MainThread
public class MUSWorkManager {
    private static final int MAX_THREAD_COUNT = 4;
    private static final String THREAD_NAME = "Weex_";
    private final AtomicInteger[] threadPayload;
    private final HandlerThreadEx[] threads;

    public MUSWorkManager() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        iAvailableProcessors = iAvailableProcessors > 4 ? 4 : iAvailableProcessors;
        iAvailableProcessors = iAvailableProcessors < 1 ? 1 : iAvailableProcessors;
        this.threads = new HandlerThreadEx[iAvailableProcessors];
        this.threadPayload = new AtomicInteger[iAvailableProcessors];
        for (int i = 0; i < iAvailableProcessors; i++) {
            this.threadPayload[i] = new AtomicInteger();
        }
    }

    public HandlerThreadEx acquireThread() {
        int i = 0;
        int i2 = this.threadPayload[0].get();
        int length = this.threadPayload.length;
        for (int i3 = 1; i3 < length; i3++) {
            int i4 = this.threadPayload[i3].get();
            if (i4 < i2) {
                i = i3;
                i2 = i4;
            }
        }
        this.threadPayload[i].incrementAndGet();
        return ensureThread(i);
    }

    public HandlerThreadEx acquireGlobalSingleThread() {
        this.threadPayload[0].incrementAndGet();
        return ensureThread(0);
    }

    public void releaseThread(HandlerThreadEx handlerThreadEx) {
        int threadId = handlerThreadEx.getThreadId();
        if (threadId >= 0) {
            AtomicInteger[] atomicIntegerArr = this.threadPayload;
            if (threadId >= atomicIntegerArr.length) {
                return;
            }
            atomicIntegerArr[threadId].decrementAndGet();
        }
    }

    public HandlerThreadEx ensureThread(int i) {
        AtomicInteger[] atomicIntegerArr = this.threadPayload;
        if (i >= atomicIntegerArr.length) {
            i %= atomicIntegerArr.length;
        }
        synchronized (atomicIntegerArr[i]) {
            try {
                HandlerThreadEx handlerThreadEx = this.threads[i];
                if (handlerThreadEx != null) {
                    return handlerThreadEx;
                }
                HandlerThreadEx handlerThreadEx2 = new HandlerThreadEx(THREAD_NAME + i);
                handlerThreadEx2.setThreadId(i);
                this.threads[i] = handlerThreadEx2;
                return handlerThreadEx2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void preInitThread() {
        for (int i = 0; i < this.threads.length; i++) {
            ensureThread(i);
        }
    }

    @MainThread
    public static MUSWorkManager getInstance() {
        return Holder.INSTANCE;
    }

    public static final class Holder {
        private static final MUSWorkManager INSTANCE = new MUSWorkManager();

        private Holder() {
        }
    }
}
