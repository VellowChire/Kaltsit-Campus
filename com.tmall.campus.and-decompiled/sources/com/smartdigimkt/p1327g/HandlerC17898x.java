package com.smartdigimkt.p1327g;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: com.smartdigimkt.g.x */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC17898x extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17899y f66176a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC17898x(C17899y c17899y, Looper looper) {
        super(looper);
        this.f66176a = c17899y;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 100) {
            long j = 0;
            for (int i = 0; i < this.f66176a.f66184h.size(); i++) {
                try {
                    j += (long) this.f66176a.f66184h.get(i);
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            }
            C17900z c17900z = this.f66176a.f66187k;
            C17876c0 c17876c0 = c17900z.f66198j;
            if (c17876c0 != null) {
                long j2 = c17900z.f66194f;
                C17878d0 c17878d0 = c17876c0.f66093a;
                C17892r c17892r = c17878d0.f66083a;
                if (c17892r != null) {
                    c17892r.f66144g = j;
                }
                InterfaceC17871a interfaceC17871a = c17878d0.f66096d;
                if (interfaceC17871a != null) {
                    interfaceC17871a.mo76802b(c17892r, j, j2);
                }
            }
            C17899y c17899y = this.f66176a;
            HandlerC17898x handlerC17898x = c17899y.f66186j;
            if (handlerC17898x == null || j > c17899y.f66187k.f66194f) {
                return;
            }
            this.f66176a.f66186j.sendMessageDelayed(handlerC17898x.obtainMessage(100), 500L);
        }
    }
}
