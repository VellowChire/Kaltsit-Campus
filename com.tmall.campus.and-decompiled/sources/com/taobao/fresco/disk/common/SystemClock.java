package com.taobao.fresco.disk.common;

/* JADX INFO: loaded from: classes6.dex */
public class SystemClock implements Clock {
    public static final SystemClock INSTANCE = new SystemClock();

    public static SystemClock get() {
        return INSTANCE;
    }

    @Override // com.taobao.fresco.disk.common.Clock
    public long now() {
        return System.currentTimeMillis();
    }
}
