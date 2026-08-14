package p007cj.mobile;

import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.C1927_d;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.RunnableC1926_c;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.p011ot.LruDiskUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _na implements _hv {

    /* JADX INFO: renamed from: _a */
    public final _hv f2096_a;

    /* JADX INFO: renamed from: _b */
    public _hu f2097_b;

    public _na(_g7 _g7Var, C1927_d c1927_d) {
        this.f2096_a = _g7Var;
        this.f2097_b = c1927_d;
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _a */
    public final void mo599_a(_hw _hwVar) throws Throwable {
        mo600_b(_hwVar);
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _b */
    public final void mo600_b(_hw _hwVar) throws Throwable {
        String asString = LruDiskUtils.get(PtgAdSdk.getContext()).getAsString(LruDiskUtils.CACHE_CONFIG_KEY);
        if (TextUtils.isEmpty(asString)) {
            _hu _huVar = this.f2097_b;
            if (_huVar != null) {
                C1976_d.m1231_c(new RunnableC1926_c((C1927_d) _huVar));
                this.f2097_b = null;
            }
            _hv _hvVar = this.f2096_a;
            if (_hvVar == null) {
                return;
            }
            _hvVar.mo600_b(new _n9(_hwVar));
            return;
        }
        _cg _cgVar = new _cg();
        _ck _ckVar = new _ck();
        if (!_ckVar.m525_c(asString) || !_cgVar.m508_a(asString, _ckVar)) {
            _hu _huVar2 = this.f2097_b;
            if (_huVar2 != null) {
                C1976_d.m1231_c(new RunnableC1926_c((C1927_d) _huVar2));
                this.f2097_b = null;
            }
            _hv _hvVar2 = this.f2096_a;
            if (_hvVar2 == null) {
                return;
            }
            _hvVar2.mo600_b(new _n9(_hwVar));
            return;
        }
        _hwVar.mo503_a(_cgVar, _ckVar);
        _hu _huVar3 = this.f2097_b;
        if (_huVar3 != null) {
            C1976_d.m1231_c(new RunnableC1926_c((C1927_d) _huVar3));
            this.f2097_b = null;
        }
        _hv _hvVar3 = this.f2096_a;
        if (_hvVar3 == null) {
            return;
        }
        _hvVar3.mo600_b(new _n9(_hwVar));
    }
}
