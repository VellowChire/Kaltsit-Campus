package com.alibaba.motu.crashreporter;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadInfo {
    public final String mThreadName;
    public final int mTid;

    public ThreadInfo(int i, String str) {
        this.mThreadName = str;
        this.mTid = i;
    }

    public String getThreadName() {
        return this.mThreadName;
    }
}
