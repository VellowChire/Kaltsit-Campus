package com.smartdigimkt.p1315e0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.e0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC17759i extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17763k f65683a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC17759i(C17763k c17763k, Looper looper) {
        super(looper);
        this.f65683a = c17763k;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C17763k c17763k = this.f65683a;
        c17763k.getClass();
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                C17755g c17755g = (C17755g) message.obj;
                Iterator it = c17763k.f65714g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC17748c0) it.next()).mo76657a(c17755g);
                }
                return;
            }
            C17744a0 c17744a0 = (C17744a0) message.obj;
            if (c17763k.f65722o.equals(c17744a0)) {
                return;
            }
            c17763k.f65722o = c17744a0;
            Iterator it2 = c17763k.f65714g.iterator();
            while (it2.hasNext()) {
                ((InterfaceC17748c0) it2.next()).mo76650b();
            }
            return;
        }
        C17782z c17782z = (C17782z) message.obj;
        int i2 = message.arg1;
        int i3 = message.arg2;
        boolean z = i3 != -1;
        int i4 = c17763k.f65719l - i2;
        c17763k.f65719l = i4;
        if (i4 == 0) {
            C17782z c17782zM76767a = c17782z.f65847d == -9223372036854775807L ? c17782z.m76767a(c17782z.f65846c, 0L, c17782z.f65848e) : c17782z;
            if ((!c17763k.f65723p.f65844a.m76713c() || c17763k.f65720m) && c17782zM76767a.f65844a.m76713c()) {
                c17763k.f65725r = 0;
                c17763k.f65724q = 0;
                c17763k.f65726s = 0L;
            }
            int i5 = c17763k.f65720m ? 0 : 2;
            boolean z2 = c17763k.f65721n;
            c17763k.f65720m = false;
            c17763k.f65721n = false;
            c17763k.m76698a(c17782zM76767a, z, i3, i5, z2, false);
        }
    }
}
