package com.smartdigimkt.p1325f3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.smartdigimkt.f3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC17865a extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17868d f66063a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC17865a(C17868d c17868d, Looper looper) {
        super(looper);
        this.f66063a = c17868d;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        C17866b[] c17866bArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        C17868d c17868d = this.f66063a;
        while (true) {
            synchronized (c17868d.f66073b) {
                try {
                    size = c17868d.f66075d.size();
                    if (size <= 0) {
                        return;
                    }
                    c17866bArr = new C17866b[size];
                    c17868d.f66075d.toArray(c17866bArr);
                    c17868d.f66075d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                C17866b c17866b = c17866bArr[i];
                int size2 = c17866b.f66065b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C17867c c17867c = (C17867c) c17866b.f66065b.get(i2);
                    if (!c17867c.f66069d) {
                        c17867c.f66067b.onReceive(c17868d.f66072a, c17866b.f66064a);
                    }
                }
            }
        }
    }
}
