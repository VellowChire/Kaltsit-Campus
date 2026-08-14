package p007cj.mobile;

import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;

/* JADX INFO: loaded from: classes.dex */
public final class _gk implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gl f1175_a;

    public _gk(_gl _glVar) {
        this.f1175_a = _glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgNativeExpressAd.AdInteractionListener adInteractionListener;
        C1522_f c1522_f = this.f1175_a.f1178_c;
        if (c1522_f == null || c1522_f.m655_s()) {
            _gl _glVar = this.f1175_a;
            _mt.m976_a(_glVar.f1179_d, _glVar.f1178_c);
            AtomicBoolean atomicBoolean = this.f1175_a.f1190_o;
            if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true) && (adInteractionListener = this.f1175_a.f1184_i) != null) {
                adInteractionListener.onAdShow();
            }
            _g9 _g9Var = this.f1175_a.f1189_n;
            if (_g9Var != null) {
                ((_dj) _g9Var).m566_a();
            }
        }
    }
}
