package p007cj.mobile.p013jt.common.utils;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2349t0 implements InterfaceC2360z {

    /* JADX INFO: renamed from: a */
    public final HandlerC2347s0 f3338a;

    public C2349t0() {
        this.f3338a = new HandlerC2347s0(this);
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    /* JADX INFO: renamed from: a */
    public final void mo1548a(Message message) {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    public final void isValid() {
    }

    /* JADX INFO: renamed from: a */
    public final HandlerC2347s0 m1547a() {
        return this.f3338a;
    }

    public C2349t0(InterfaceC2360z interfaceC2360z) {
        this.f3338a = new HandlerC2347s0(interfaceC2360z);
    }

    public C2349t0(Looper looper) {
        this.f3338a = new HandlerC2347s0(looper, this);
    }

    public C2349t0(Looper looper, InterfaceC2360z interfaceC2360z) {
        this.f3338a = new HandlerC2347s0(looper, interfaceC2360z);
    }
}
