package p007cj.mobile;

import p007cj.mobile._jg;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _jf extends _jg.AbstractC1611_b<_bg> {

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _ch f1516_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ Error f1517_d;

    /* JADX INFO: renamed from: _e */
    public final /* synthetic */ _jg f1518_e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public _jf(_jg _jgVar, _jg.C1612_c c1612_c, _ch _chVar, _ch _chVar2, Error error) {
        super(c1612_c, _chVar);
        this.f1518_e = _jgVar;
        this.f1516_c = _chVar2;
        this.f1517_d = error;
    }

    @Override // p007cj.mobile._jg.AbstractC1611_b
    /* JADX INFO: renamed from: _a */
    public final void mo813_a() {
        try {
            _jg _jgVar = this.f1518_e;
            _jg.m815_a(_jgVar, _jgVar.f1521_c, this.f1516_c, this, this.f1517_d);
        } catch (Exception e) {
            e.printStackTrace();
            Logger.m1206e("ConcurrentHolder", e.getMessage());
        }
    }
}
