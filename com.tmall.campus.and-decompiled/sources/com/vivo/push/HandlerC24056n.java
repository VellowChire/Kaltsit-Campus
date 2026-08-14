package com.vivo.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.n */
/* JADX INFO: compiled from: PushClientThread.java */
/* JADX INFO: loaded from: classes8.dex */
final class HandlerC24056n extends Handler {
    public HandlerC24056n(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj = message.obj;
        if (obj instanceof AbstractRunnableC24052l) {
            AbstractRunnableC24052l abstractRunnableC24052l = (AbstractRunnableC24052l) obj;
            C24077o.m83643c("PushClientThread", "PushClientThread-handleMessage, task = ".concat(String.valueOf(abstractRunnableC24052l)));
            abstractRunnableC24052l.run();
        }
    }
}
