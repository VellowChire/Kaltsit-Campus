package com.clj.fastble.callback;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BleBaseCallback {
    public Handler handler;
    public String key;

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public void setHandler(Handler handler) {
        this.handler = handler;
    }
}
