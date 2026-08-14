package com.alibaba.sdk.android.oss.network;

import okhttp3.Call;

/* JADX INFO: loaded from: classes2.dex */
public class CancellationHandler {
    public volatile Call call;
    public volatile boolean isCancelled;

    public void cancel() {
        if (this.call != null) {
            this.call.cancel();
        }
        this.isCancelled = true;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public void setCall(Call call) {
        this.call = call;
    }
}
