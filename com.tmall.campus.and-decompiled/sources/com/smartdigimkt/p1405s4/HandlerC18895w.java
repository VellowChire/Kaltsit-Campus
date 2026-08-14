package com.smartdigimkt.p1405s4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.smartdigimkt.s4.w */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC18895w extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18898z f68949a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC18895w(C18898z c18898z, Looper looper) {
        super(looper);
        this.f68949a = c18898z;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f68949a.f68967L.execute(new RunnableC18894v(this));
        } else {
            if (i != 2) {
                return;
            }
            C18898z c18898z = this.f68949a;
            c18898z.f68915p.execute(new RunnableC18893u(c18898z));
        }
    }
}
