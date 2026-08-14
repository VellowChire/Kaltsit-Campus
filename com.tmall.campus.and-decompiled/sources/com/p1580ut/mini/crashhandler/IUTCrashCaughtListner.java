package com.p1580ut.mini.crashhandler;

import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface IUTCrashCaughtListner {
    Map<String, String> onCrashCaught(Thread thread, Throwable th);
}
