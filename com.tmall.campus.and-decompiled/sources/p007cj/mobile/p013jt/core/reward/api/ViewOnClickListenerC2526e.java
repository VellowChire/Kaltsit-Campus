package p007cj.mobile.p013jt.core.reward.api;

import android.view.View;
import p007cj.mobile.p013jt.core.p014ui.widget.C2590g0;
import p007cj.mobile.p013jt.core.p014ui.widget.C2617s;
import p007cj.mobile.p013jt.core.p014ui.widget.C2622u0;
import p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.api.e */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2526e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2527f f3867a;

    public ViewOnClickListenerC2526e(C2527f c2527f) {
        this.f3867a = c2527f;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C2527f c2527f = this.f3867a;
        InterfaceC2571a interfaceC2571a = c2527f.f3598f;
        if (interfaceC2571a instanceof C2590g0) {
            C2590g0 c2590g0 = (C2590g0) interfaceC2571a;
            View biuBiuView = c2590g0.getBiuBiuView();
            View rewardView = c2590g0.getRewardView();
            if (view.equals(rewardView) && c2590g0.f4070q != 2) {
                C2622u0 c2622u0 = c2590g0.f4060g;
                if (c2622u0 != null && c2622u0.getVisibility() == 0) {
                    c2590g0.f4060g.setVisibility(8);
                }
                C2617s c2617s = c2590g0.f4062i;
                if (c2617s != null) {
                    c2617s.m1797d();
                    return;
                }
                return;
            }
            if (view.equals(biuBiuView) || view.equals(rewardView)) {
                c2590g0.f4068o = true;
                C2622u0 c2622u02 = c2590g0.f4060g;
                if (c2622u02 != null && c2622u02.getVisibility() == 0) {
                    c2590g0.f4060g.setVisibility(8);
                }
            }
        }
        c2527f.f3868i.mo1654g();
    }
}
