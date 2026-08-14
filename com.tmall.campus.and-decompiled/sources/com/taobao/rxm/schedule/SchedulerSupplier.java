package com.taobao.rxm.schedule;

/* JADX INFO: loaded from: classes6.dex */
public interface SchedulerSupplier {
    Scheduler forCpuBound();

    Scheduler forDecode();

    Scheduler forUiThread();
}
