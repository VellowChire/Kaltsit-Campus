package p007cj.mobile.p013jt.common.video;

import android.view.View;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2387i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2395m0 f3402a;

    public ViewOnClickListenerC2387i0(C2395m0 c2395m0) {
        this.f3402a = c2395m0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C2395m0 c2395m0 = this.f3402a;
        boolean z = !c2395m0.f3452e;
        c2395m0.f3452e = z;
        if (z) {
            c2395m0.f3448a.setVisibility(8);
        } else {
            c2395m0.f3448a.setVisibility(0);
        }
        C2395m0 c2395m02 = this.f3402a;
        InterfaceC2393l0 interfaceC2393l0 = c2395m02.f3455h;
        if (interfaceC2393l0 != null) {
            boolean z2 = c2395m02.f3452e;
            C2378e c2378e = (C2378e) interfaceC2393l0;
            C2168a.m1336a("JuTuiVideoPlayer", "Control overlay play/pause clicked: " + z2);
            if (z2) {
                c2378e.f3389a.m1598g();
            } else {
                c2378e.f3389a.m1596e();
            }
        }
    }
}
