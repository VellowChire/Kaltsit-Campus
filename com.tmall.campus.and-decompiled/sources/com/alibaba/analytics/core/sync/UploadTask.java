package com.alibaba.analytics.core.sync;

/* JADX INFO: loaded from: classes2.dex */
public class UploadTask implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        UploadQueueMgr.getInstance().add("i");
    }
}
