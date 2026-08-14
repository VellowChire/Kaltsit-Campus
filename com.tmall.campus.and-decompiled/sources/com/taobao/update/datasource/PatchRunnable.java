package com.taobao.update.datasource;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PatchRunnable implements Runnable {
    public UpdateListener updateListener;

    public UpdateListener getUpdateListener() {
        return this.updateListener;
    }

    public PatchRunnable(UpdateListener updateListener) {
        this.updateListener = updateListener;
    }
}
