package p007cj.mobile.p013jt.core.utils;

import android.os.Message;
import java.util.ArrayList;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.C2411b;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.controller.C2412a;
import p007cj.mobile.p013jt.core.controller.C2413b;
import p007cj.mobile.p013jt.core.interfaces.AbstractC2437m;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2426b;
import p007cj.mobile.p013jt.core.interfaces.InterfaceC2440p;
import p007cj.mobile.p013jt.core.interstitial.api.C2450h;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.AdErrorCode;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2502u;
import p007cj.mobile.p013jt.core.reward.api.C2528g;
import p007cj.mobile.p013jt.core.splash.api.C2542h;

/* JADX INFO: renamed from: cj.mobile.jt.core.utils.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2635c implements InterfaceC2440p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2637e f4193a;

    public C2635c(C2637e c2637e) {
        this.f4193a = c2637e;
    }

    @Override // p007cj.mobile.p013jt.core.interfaces.InterfaceC2440p
    /* JADX INFO: renamed from: a */
    public final void mo1659a(Message message) {
        AbstractC2437m c2528g;
        C2637e c2637e = this.f4193a;
        C2413b c2413b = c2637e.f4196b;
        if (c2413b != null) {
            c2413b.m1626b();
        }
        if (c2637e.f4197c == null || c2637e.f4197c.f3786d == null || c2637e.f4197c.f3786d.size() <= 0) {
            c2637e.m1809b(message);
            return;
        }
        C2633a c2633a = c2637e.f4199e;
        if (c2633a != null) {
            C2502u c2502u = c2637e.f4197c;
            C2634b c2634b = c2633a.f4184a;
            if (c2634b.f4186b) {
                return;
            }
            if (c2502u == null) {
                InterfaceC2426b interfaceC2426b = c2634b.f4192h;
                if (interfaceC2426b != null) {
                    interfaceC2426b.mo1637a(new AdError.Builder().fromAdErrorCode(AdErrorCode.PARSE_ERROR).build());
                }
                c2634b.m1807b();
                return;
            }
            ArrayList arrayList = c2502u.f3786d;
            C2468g0 c2468g0 = (C2468g0) arrayList.get(0);
            C2412a c2412a = c2634b.f4190f;
            if (c2412a != null) {
                C2411b c2411b = c2634b.f4191g;
                ArrayList arrayList2 = c2412a.f3527a;
                if (arrayList2 == null) {
                    c2412a.f3527a = new ArrayList(arrayList.size());
                } else {
                    arrayList2.clear();
                }
                int i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    C2468g0 c2468g02 = (C2468g0) arrayList.get(i2);
                    JuTuiAdSlot juTuiAdSlot = c2411b.f3526b;
                    int i3 = c2468g02.f3685b.f3641b;
                    if (5 == i3) {
                        c2528g = new C2542h(c2468g02, i, juTuiAdSlot);
                    } else if (2 == i3) {
                        c2528g = new C2450h(c2468g02, i, juTuiAdSlot);
                    } else if (18 == i3) {
                        c2528g = new C2528g(c2468g02, i, juTuiAdSlot);
                    } else {
                        C2168a.m1338b("un support ad type " + c2468g02.f3685b.f3641b);
                        c2528g = null;
                    }
                    if (c2528g != null) {
                        c2528g.f3587k = null;
                        c2412a.f3527a.add(c2528g);
                    }
                    i++;
                }
                C2412a c2412a2 = c2634b.f4190f;
                c2412a2.f3528b = c2468g0;
                InterfaceC2426b interfaceC2426b2 = c2634b.f4192h;
                ArrayList arrayList3 = c2412a2.f3527a;
                C2413b c2413b2 = c2634b.f4188d;
                if (c2413b2 != null) {
                    c2413b2.f3529a.put("fetch_start", Long.valueOf(System.currentTimeMillis()));
                    C2168a.m1335a("开始提取广告");
                }
                if (arrayList3 == null || arrayList3.size() <= 0) {
                    return;
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    if (arrayList3.get(i4) != null) {
                        ((AbstractC2437m) arrayList3.get(i4)).mo1646a(c2634b.f4191g, interfaceC2426b2);
                    }
                }
            }
        }
    }
}
