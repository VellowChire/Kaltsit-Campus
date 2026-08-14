package com.alibaba.motu.crashreporter.ignores;

/* JADX INFO: loaded from: classes2.dex */
public interface UncaughtExceptionIgnore {
    String getName();

    boolean uncaughtExceptionIgnore(Thread thread, Throwable th);
}
