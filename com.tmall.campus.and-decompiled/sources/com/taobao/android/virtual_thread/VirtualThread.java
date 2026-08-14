package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.Thread;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VirtualThread extends Thread {
    private VThread vThread;

    public VirtualThread() {
    }

    public VirtualThread(VThread vThread) {
        this.vThread = vThread;
    }

    public VirtualThread(Runnable runnable) {
        super(runnable);
    }

    public VirtualThread(String str) {
        super(str);
    }

    public VirtualThread(Runnable runnable, String str) {
        super(runnable, str);
    }

    public VThread ofVirtual() {
        VThread vThread = new VThread((Thread) this);
        this.vThread = vThread;
        return vThread;
    }

    public VThread reVirtual(Runnable runnable) {
        VThread vThread = new VThread(this, runnable);
        this.vThread = vThread;
        return vThread;
    }

    @Override // java.lang.Thread
    public void start() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            vThread.start();
        } else {
            super.start();
        }
    }

    @Override // java.lang.Thread
    public void interrupt() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            vThread.interrupt();
        } else {
            super.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            return vThread.isInterrupted();
        }
        return super.isInterrupted();
    }

    @Override // java.lang.Thread
    @Nullable
    public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
        return super.getUncaughtExceptionHandler();
    }

    @Override // java.lang.Thread
    public void setUncaughtExceptionHandler(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        super.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        VThread vThread = this.vThread;
        if (vThread != null) {
            vThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
    }

    @Override // java.lang.Thread
    @Nullable
    public ClassLoader getContextClassLoader() {
        return super.getContextClassLoader();
    }

    @Override // java.lang.Thread
    public void setContextClassLoader(@Nullable ClassLoader classLoader) {
        super.setContextClassLoader(classLoader);
        VThread vThread = this.vThread;
        if (vThread != null) {
            vThread.setContextClassLoader(classLoader);
        }
    }

    @Override // java.lang.Thread
    public StackTraceElement[] getStackTrace() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            return vThread.getStackTrace();
        }
        return super.getStackTrace();
    }

    @Override // java.lang.Thread
    public long getId() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            return vThread.getId();
        }
        return super.getId();
    }

    @Override // java.lang.Thread
    public Thread.State getState() {
        VThread vThread = this.vThread;
        if (vThread != null) {
            return vThread.getState();
        }
        return super.getState();
    }

    @Override // java.lang.Thread
    public String toString() {
        return super.toString();
    }

    public static Thread currentVirtualThread() {
        return VThread.currentVirtualThread();
    }

    @NonNull
    public static Thread currentThread() {
        return VThread.currentVirtualThread();
    }

    @NonNull
    public static Thread currentCarrier() {
        return VThread.currentCarrierThread();
    }

    public static boolean isWorkingOn(Thread thread) {
        return VThread.currentVirtualThread() == thread;
    }
}
