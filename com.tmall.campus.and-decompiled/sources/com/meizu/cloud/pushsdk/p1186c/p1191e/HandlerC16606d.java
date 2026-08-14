package com.meizu.cloud.pushsdk.p1186c.p1191e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.meizu.cloud.pushsdk.p1186c.p1190d.InterfaceC16602a;
import com.meizu.cloud.pushsdk.p1186c.p1192f.C16607a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.e.d */
/* JADX INFO: loaded from: classes5.dex */
public class HandlerC16606d extends Handler {

    /* JADX INFO: renamed from: a */
    public final WeakReference<InterfaceC16602a> f61825a;

    public HandlerC16606d(InterfaceC16602a interfaceC16602a) {
        super(Looper.getMainLooper());
        this.f61825a = new WeakReference<>(interfaceC16602a);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        InterfaceC16602a interfaceC16602a = this.f61825a.get();
        if (message.what != 1) {
            super.handleMessage(message);
        } else if (interfaceC16602a != null) {
            C16607a c16607a = (C16607a) message.obj;
            interfaceC16602a.mo72479a(c16607a.f61826a, c16607a.f61827b);
        }
    }
}
