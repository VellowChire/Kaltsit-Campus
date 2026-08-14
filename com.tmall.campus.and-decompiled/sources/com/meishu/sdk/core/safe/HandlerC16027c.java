package com.meishu.sdk.core.safe;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.meishu.sdk.core.exception.C15971a;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.c */
/* JADX INFO: compiled from: SafeHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public class HandlerC16027c extends Handler {
    public HandlerC16027c() {
    }

    /* JADX INFO: renamed from: a */
    public void mo71779a(Message message) {
        super.handleMessage(message);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            mo71779a(message);
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }

    public HandlerC16027c(Looper looper) {
        super(looper);
    }
}
