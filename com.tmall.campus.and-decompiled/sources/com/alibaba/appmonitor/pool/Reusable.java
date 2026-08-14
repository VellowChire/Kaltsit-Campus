package com.alibaba.appmonitor.pool;

/* JADX INFO: loaded from: classes2.dex */
public interface Reusable {
    void clean();

    void fill(Object... objArr);
}
