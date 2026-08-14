package com.p1580ut.mini.crashhandler;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface IUTCrashCaughtListener {
    Map<String, Object> onCrashCaught(Thread thread, Throwable th);
}
