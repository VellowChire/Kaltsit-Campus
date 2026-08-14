package p007cj.mobile.p013jt.core.nativead;

import android.view.ViewGroup;
import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.common.utils.InterfaceC2334m1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.core.nativead.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2512d implements InterfaceC2334m1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f3810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2517i f3811b;

    public C2512d(C2517i c2517i, ViewGroup viewGroup) {
        this.f3811b = c2517i;
        this.f3810a = viewGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: Exception -> 0x00a7, TryCatch #0 {Exception -> 0x00a7, blocks: (B:3:0x0011, B:5:0x0029, B:7:0x003b, B:12:0x0048, B:14:0x004e, B:15:0x0051, B:17:0x0057, B:19:0x005b, B:20:0x0061, B:22:0x006e, B:30:0x0085, B:32:0x0089, B:34:0x008d, B:36:0x0093, B:25:0x0078, B:27:0x007c, B:29:0x0083, B:37:0x00a0, B:39:0x00a4), top: B:42:0x0011 }] */
    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2334m1
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1533a(boolean z, boolean z2) {
        C2168a.m1335a("onVisibilityChanged -->" + z);
        try {
            Object obj = this.f3811b.f3821B.f3301g;
            HashMap map = C2517i.f3819C;
            boolean zEquals = (map.get(Integer.valueOf(this.f3810a.hashCode())) != null ? (String) map.get(Integer.valueOf(this.f3810a.hashCode())) : obj).equals(obj);
            C2517i c2517i = this.f3811b;
            boolean z3 = z && zEquals;
            c2517i.f3820A = z3;
            C2390k c2390k = c2517i.f3836o;
            if (c2390k != null) {
                c2390k.setAdVisible(z3);
            }
            C2517i c2517i2 = this.f3811b;
            if (!c2517i2.f3820A) {
                C2640h c2640h = c2517i2.f3846y;
                if (c2640h != null) {
                    c2640h.m1810a();
                    return;
                }
                return;
            }
            C2468g0 c2468g0 = c2517i2.f3837p;
            if (c2468g0 != null) {
                C2343q0.m1543a(c2468g0.f3684a, 3);
            }
            C2517i.m1719a(this.f3811b, this.f3810a);
            C2517i c2517i3 = this.f3811b;
            C2640h c2640h2 = c2517i3.f3846y;
            if (c2640h2 != null) {
                c2640h2.m1810a();
                if (!c2517i3.f3846y.f4208c) {
                    c2517i3.f3846y = c2517i3.f3845x ? new C2640h() : null;
                }
            }
            C2640h c2640h3 = c2517i3.f3846y;
            if (c2640h3 == null || c2640h3.f4209d || c2517i3.f3846y.f4208c) {
                return;
            }
            c2517i3.f3846y.m1811a(c2517i3.f3837p, new C2510c(c2517i3));
        } catch (Exception unused) {
        }
    }
}
