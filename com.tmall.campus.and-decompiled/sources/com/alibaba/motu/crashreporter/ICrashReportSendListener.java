package com.alibaba.motu.crashreporter;

/* JADX INFO: loaded from: classes2.dex */
public interface ICrashReportSendListener {
    void afterSend(boolean z, CrashReport crashReport);

    void beforeSend(CrashReport crashReport);

    String getName();
}
