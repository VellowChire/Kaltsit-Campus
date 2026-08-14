package p007cj.mobile.p013jt.core.utils;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2349t0;
import p007cj.mobile.p013jt.common.utils.InterfaceC2360z;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.controller.C2416e;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2440p;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2502u;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2637e implements InterfaceC2360z {

    /* JADX INFO: renamed from: a */
    public final C2416e f4195a;

    /* JADX INFO: renamed from: b */
    public final C2413b f4196b;

    /* JADX INFO: renamed from: c */
    public volatile C2502u f4197c;

    /* JADX INFO: renamed from: d */
    public final HashMap f4198d = new HashMap();

    /* JADX INFO: renamed from: e */
    public C2633a f4199e;

    public C2637e(Context context, C2413b c2413b) {
        this.f4195a = new C2416e(context, new C2349t0(Looper.getMainLooper(), this).m1547a());
        this.f4196b = c2413b;
        m1808a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1808a() {
        this.f4198d.put(301, new C2635c(this));
        this.f4198d.put(302, new C2636d(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m1809b(Message message) {
        C2168a.m1335a("load advert fail");
        C2413b c2413b = this.f4196b;
        if (c2413b != null) {
            c2413b.m1626b();
        }
        if (this.f4199e != null) {
            Object obj = message.obj;
            AdError adErrorBuild = obj instanceof C2502u ? ((C2502u) obj).f3785c : null;
            if (adErrorBuild == null) {
                adErrorBuild = new AdError.Builder().fromAdErrorCode(AdErrorCode.NO_FILL).build();
            }
            C2633a c2633a = this.f4199e;
            if (c2633a.f4184a.f4186b) {
                return;
            }
            InterfaceC2426b interfaceC2426b = c2633a.f4184a.f4192h;
            if (interfaceC2426b != null) {
                interfaceC2426b.mo1637a(adErrorBuild);
            }
            c2633a.f4184a.m1807b();
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    public final void isValid() {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2360z
    /* JADX INFO: renamed from: a */
    public final void mo1548a(Message message) {
        InterfaceC2440p interfaceC2440p = (InterfaceC2440p) this.f4198d.get(Integer.valueOf(message.what));
        if (interfaceC2440p != null) {
            interfaceC2440p.mo1659a(message);
            return;
        }
        C2168a.m1344f("Unknown: " + message.what);
    }
}
