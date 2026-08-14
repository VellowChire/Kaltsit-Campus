package com.alibaba.analytics.core.store;

/* JADX INFO: loaded from: classes2.dex */
public interface ILogChangeListener {
    void onDelete(long j, long j2);

    void onInsert(long j, long j2);
}
