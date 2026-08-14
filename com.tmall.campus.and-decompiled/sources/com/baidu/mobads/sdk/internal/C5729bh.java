package com.baidu.mobads.sdk.internal;

import java.lang.Thread;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bh */
/* JADX INFO: loaded from: classes2.dex */
class C5729bh implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ThreadFactoryC5728bg f21265a;

    public C5729bh(ThreadFactoryC5728bg threadFactoryC5728bg) {
        this.f21265a = threadFactoryC5728bg;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C5719az.m18112h("ThreadPoolFactory").mo18137c("线程名字=" + thread.getName() + "线程crash信息", th);
    }
}
