package p007cj.mobile;

import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _ff implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _fc f985_a;

    public _ff(_fc _fcVar) {
        this.f985_a = _fcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgInteractionAd.AdInteractionListener adInteractionListener;
        _fc _fcVar = this.f985_a;
        if (C1973_a.m1215_a(_fcVar.f969_d, _fcVar.f974_i)) {
            _fg _fgVarM667_a = _fg.m667_a();
            String str = this.f985_a.f968_c;
            _fgVarM667_a.getClass();
            if (TextUtils.isEmpty(str) || (adInteractionListener = _fgVarM667_a.f990_d.get(str)) == null) {
                return;
            }
            adInteractionListener.onAdShow();
        }
    }
}
