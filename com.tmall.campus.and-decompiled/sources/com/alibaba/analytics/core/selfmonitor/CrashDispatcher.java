package com.alibaba.analytics.core.selfmonitor;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CrashDispatcher implements Thread.UncaughtExceptionHandler {
    public static CrashDispatcher instance = new CrashDispatcher();
    public Thread.UncaughtExceptionHandler handler;
    public List<CrashListener> mlisteners = Collections.synchronizedList(new ArrayList());

    public static CrashDispatcher getInstance() {
        return instance;
    }

    public void init() {
        this.handler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        for (int i = 0; i < this.mlisteners.size(); i++) {
            try {
                this.mlisteners.get(i).onCrash(thread, th);
            } catch (Throwable unused) {
                uncaughtExceptionHandler = this.handler;
                if (uncaughtExceptionHandler == null) {
                    return;
                }
            }
        }
        uncaughtExceptionHandler = this.handler;
        if (uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public void addCrashListener(CrashListener crashListener) {
        this.mlisteners.add(crashListener);
    }
}
