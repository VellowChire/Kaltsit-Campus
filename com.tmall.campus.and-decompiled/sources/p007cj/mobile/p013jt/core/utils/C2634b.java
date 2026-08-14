package p007cj.mobile.p013jt.core.utils;

import android.os.Looper;
import android.os.Message;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2349t0;
import p007cj.mobile.p013jt.common.utils.HandlerC2347s0;
import p007cj.mobile.p013jt.common.utils.InterfaceC2360z;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.controller.C2416e;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2634b implements InterfaceC2360z {

    /* JADX INFO: renamed from: a */
    public volatile boolean f4185a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f4186b;

    /* JADX INFO: renamed from: c */
    public final C2637e f4187c;

    /* JADX INFO: renamed from: d */
    public final C2413b f4188d;

    /* JADX INFO: renamed from: e */
    public final HandlerC2347s0 f4189e = new C2349t0(Looper.getMainLooper(), this).m1547a();

    /* JADX INFO: renamed from: f */
    public final C2412a f4190f;

    /* JADX INFO: renamed from: g */
    public final C2411b f4191g;

    /* JADX INFO: renamed from: h */
    public InterfaceC2426b f4192h;

    public C2634b(C2411b c2411b, C2413b c2413b, C2412a c2412a) {
        this.f4191g = c2411b;
        this.f4188d = c2413b;
        this.f4187c = new C2637e(c2411b.m1623a(), c2413b);
        this.f4190f = c2412a;
    }

    /* JADX INFO: renamed from: a */
    public final void m1806a(InterfaceC2426b interfaceC2426b) {
        JuTuiAdSlot juTuiAdSlot;
        this.f4192h = interfaceC2426b;
        this.f4185a = false;
        this.f4186b = false;
        C2637e c2637e = this.f4187c;
        if (c2637e != null) {
            C2633a c2633a = new C2633a(this);
            JuTuiAdSlot juTuiAdSlot2 = this.f4191g.f3526b;
            c2637e.f4199e = c2633a;
            c2637e.f4197c = new C2502u(juTuiAdSlot2);
            C2413b c2413b = c2637e.f4196b;
            if (c2413b != null) {
                c2413b.f3529a.put("load_start", Long.valueOf(System.currentTimeMillis()));
                C2168a.m1335a("开始加载广告");
            }
            C2416e c2416e = c2637e.f4195a;
            if (c2416e != null) {
                c2416e.m1628a(c2637e.f4197c);
            }
        }
        if (this.f4189e == null || (juTuiAdSlot = this.f4191g.f3526b) == null) {
            return;
        }
        this.f4189e.sendEmptyMessageDelayed(100, juTuiAdSlot.getFetchTime() != 0 ? this.f4191g.f3526b.getFetchTime() : 5000);
    }

    /* JADX INFO: renamed from: b */
    public final void m1807b() {
        HandlerC2347s0 handlerC2347s0 = this.f4189e;
        if (handlerC2347s0 != null) {
            handlerC2347s0.removeCallbacksAndMessages(null);
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    public final void isValid() {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    /* JADX INFO: renamed from: a */
    public final void mo1548a(Message message) {
        if (message.what != 100 || this.f4185a) {
            return;
        }
        this.f4186b = true;
        C2168a.m1335a("has timeout! do not listen ad callback!");
        HandlerC2347s0 handlerC2347s0 = this.f4189e;
        if (handlerC2347s0 != null) {
            handlerC2347s0.removeCallbacksAndMessages(null);
        }
        InterfaceC2426b interfaceC2426b = this.f4192h;
        if (interfaceC2426b != null) {
            interfaceC2426b.mo1637a(new AdError.Builder().fromAdErrorCode(AdErrorCode.TIMEOUT).build());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1805a() {
        C2637e c2637e = this.f4187c;
        if (c2637e != null) {
            c2637e.f4198d.clear();
            if (c2637e.f4197c != null) {
                c2637e.f4197c.f3786d.clear();
            }
        }
        this.f4185a = false;
        this.f4186b = false;
    }
}
