package com.alibaba.motu.crashreporter;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IUTCrashCaughtListener {
    Map<String, Object> onCrashCaught(Thread thread, Throwable th);
}
