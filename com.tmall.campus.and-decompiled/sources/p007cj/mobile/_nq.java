package p007cj.mobile;

import android.widget.TextView;
import p007cj.mobile._bu;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;

/* JADX INFO: loaded from: classes.dex */
public final class _nq implements _bu.InterfaceC1473_a {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _np f2157_a;

    public _nq(_np _npVar) {
        this.f2157_a = _npVar;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1008_a() {
        _np _npVar = this.f2157_a;
        _npVar.f2129_b = 0L;
        TextView textView = _npVar.f2132_e;
        if (textView != null) {
            textView.setText("");
        }
        _np _npVar2 = this.f2157_a;
        ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(this.f2157_a.f2140_m), (_npVar2.f2128_a - _npVar2.f2129_b) / 1000);
        PtgSplashAd.AdInteractionListener adInteractionListener = this.f2157_a.f2136_i;
        if (adInteractionListener != null) {
            adInteractionListener.onAdTimeOver();
        }
        PtgSplashAd.AdInteractionListener adInteractionListener2 = this.f2157_a.f2136_i;
        if (adInteractionListener2 != null) {
            adInteractionListener2.onDismiss(2);
        }
        this.f2157_a.m1004_a();
    }
}
