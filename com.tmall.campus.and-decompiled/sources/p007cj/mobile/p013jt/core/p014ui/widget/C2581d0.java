package p007cj.mobile.p013jt.core.p014ui.widget;

import android.widget.TextView;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2497p;
import p007cj.mobile.p013jt.core.modle.InterfaceC2507z;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2581d0 implements InterfaceC2609o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2468g0 f4032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2590g0 f4033b;

    public C2581d0(C2590g0 c2590g0, C2468g0 c2468g0) {
        this.f4033b = c2590g0;
        this.f4032a = c2468g0;
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2609o
    /* JADX INFO: renamed from: a */
    public final void mo1770a(int i, boolean z) {
        C2590g0 c2590g0 = this.f4033b;
        C2468g0 c2468g0 = this.f4032a;
        if (z) {
            InterfaceC2507z interfaceC2507z = c2590g0.f4063j.f3663g;
            if (interfaceC2507z != null) {
                interfaceC2507z.mo1662a(2);
                return;
            }
            return;
        }
        C2497p c2497p = c2590g0.f4075b.f3686c.f3772u;
        if (c2497p == null || c2497p.f3744a != 1) {
            return;
        }
        C2497p c2497p2 = c2468g0.f3686c.f3772u;
        if (i >= ((int) (c2497p2.f3746c * 1000.0f))) {
            c2590g0.f4062i.m1799f();
            int i2 = (int) (c2497p2.f3745b * 1000.0f);
            c2590g0.f4065l = i2;
            c2590g0.f4062i.setDuration(i2);
            C2607n c2607n = c2590g0.f4061h;
            int iMax = Math.max(0, i2 / 1000);
            TextView textView = c2607n.f4105i;
            if (textView != null) {
                textView.setText(String.format("仅剩%d秒，即可成功领取奖励", Integer.valueOf(iMax)));
            }
            TextView textView2 = c2607n.f4104h;
            if (textView2 != null) {
                textView2.setText(String.valueOf(iMax));
            }
            c2590g0.f4062i.setTextFormatter(new C2584e0(i2));
            C2622u0 c2622u0 = c2590g0.f4060g;
            if (c2622u0 != null) {
                c2622u0.setVisibility(8);
                TextView textView3 = c2590g0.f4060g.f4163a;
                if (textView3 != null) {
                    textView3.setText("领取奖励");
                }
                c2590g0.f4070q = 2;
            }
            C2607n c2607n2 = c2590g0.f4061h;
            if (c2607n2 != null && c2607n2.getVisibility() == 8) {
                c2590g0.f4061h.setVisibility(0);
            }
            if (c2590g0.f4069p) {
                return;
            }
            c2590g0.f4069p = true;
            C2167f.m1329a().f3050d.remove(c2590g0);
            C2167f.m1329a().f3051e = c2590g0;
        }
    }
}
