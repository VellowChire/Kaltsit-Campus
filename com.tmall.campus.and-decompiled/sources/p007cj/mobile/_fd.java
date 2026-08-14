package p007cj.mobile;

import android.text.TextUtils;
import android.view.View;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;

/* JADX INFO: loaded from: classes.dex */
public final class _fd implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ View f980_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _fe f981_b;

    public _fd(_fe _feVar, View view) {
        this.f981_b = _feVar;
        this.f980_a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PtgInteractionAd.AdInteractionListener adInteractionListener;
        _mt.m976_a(this.f980_a, this.f981_b.f984_c.f969_d);
        if (this.f981_b.f984_c.f974_i.compareAndSet(false, true)) {
            _fg _fgVarM667_a = _fg.m667_a();
            String str = this.f981_b.f984_c.f968_c;
            _fgVarM667_a.getClass();
            if (!TextUtils.isEmpty(str) && (adInteractionListener = _fgVarM667_a.f990_d.get(str)) != null) {
                adInteractionListener.onAdShow();
            }
        }
        _fe _feVar = this.f981_b;
        _ja _jaVar = _feVar.f984_c.f972_g;
        if (_jaVar != null) {
            _jaVar.m808_a(_feVar.f983_b);
        }
    }
}
