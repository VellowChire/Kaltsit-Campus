package com.taobao.login4android.qrcode;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class NoLeakHandler extends Handler {
    private WeakReference<Handler.Callback> mCallback;
    private boolean mIsValid = true;

    public NoLeakHandler(Handler.Callback callback) {
        this.mCallback = new WeakReference<>(callback);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Handler.Callback callback;
        WeakReference<Handler.Callback> weakReference = this.mCallback;
        if (weakReference == null || (callback = weakReference.get()) == null || !this.mIsValid) {
            return;
        }
        callback.handleMessage(message);
    }

    public void setValid(boolean z) {
        this.mIsValid = z;
    }
}
