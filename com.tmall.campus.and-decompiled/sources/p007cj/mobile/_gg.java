package p007cj.mobile;

import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;

/* JADX INFO: loaded from: classes.dex */
public final class _gg implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gh f1153_a;

    public _gg(_gh _ghVar) {
        this.f1153_a = _ghVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        C1522_f c1522_f = this.f1153_a.f1156_c;
        if (c1522_f == null || c1522_f.m655_s()) {
            _gh _ghVar = this.f1153_a;
            _mt.m976_a(_ghVar.f1157_d, _ghVar.f1156_c);
            AtomicBoolean atomicBoolean = this.f1153_a.f1166_m;
            if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true) && (adInteractionListener = this.f1153_a.f1160_g) != null) {
                adInteractionListener.onAdShow();
            }
            _g9 _g9Var = this.f1153_a.f1165_l;
            if (_g9Var != null) {
                ((_dj) _g9Var).m566_a();
            }
        }
    }
}
