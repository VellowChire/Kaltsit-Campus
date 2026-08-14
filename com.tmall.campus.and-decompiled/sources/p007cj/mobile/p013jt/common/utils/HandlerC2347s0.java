package p007cj.mobile.p013jt.common.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC2347s0 extends Handler {

    /* JADX INFO: renamed from: a */
    public final WeakReference f3335a;

    public HandlerC2347s0(InterfaceC2360z interfaceC2360z) {
        this.f3335a = new WeakReference(interfaceC2360z);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        WeakReference weakReference = this.f3335a;
        InterfaceC2360z interfaceC2360z = weakReference != null ? (InterfaceC2360z) weakReference.get() : null;
        if (interfaceC2360z != null) {
            interfaceC2360z.isValid();
            interfaceC2360z.mo1548a(message);
        }
    }

    public HandlerC2347s0(Looper looper, InterfaceC2360z interfaceC2360z) {
        super(looper);
        this.f3335a = new WeakReference(interfaceC2360z);
    }
}
