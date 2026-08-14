package com.taobao.android.virtual_thread.adapter.task;

import android.os.HandlerThread;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class SharedHandlerThread extends HandlerThread {
    @Override // android.os.HandlerThread
    public boolean quit() {
        return false;
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        return false;
    }

    @Override // java.lang.Thread
    public void start() {
    }

    public SharedHandlerThread(String str) {
        super(str);
        super.start();
    }
}
