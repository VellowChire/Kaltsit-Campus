package p007cj.mobile;

import java.util.Iterator;
import java.util.List;
import p007cj.mobile._kw;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;

/* JADX INFO: loaded from: classes.dex */
public final class _mf implements _kw.InterfaceC1632_a {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _m7 f1951_a;

    public _mf(_m7 _m7Var) {
        this.f1951_a = _m7Var;
    }

    @Override // p007cj.mobile._kw.InterfaceC1632_a
    /* JADX INFO: renamed from: _a */
    public final void mo868_a(int i) {
        if (4 == i) {
            _m1.m922_a().m936_f(this.f1951_a._a4);
            return;
        }
        if (3 != i && 8 == i) {
            _m1 _m1VarM922_a = _m1.m922_a();
            String str = this.f1951_a._a4;
            if (str == null) {
                _m1VarM922_a.getClass();
                return;
            }
            List list = (List) _m1VarM922_a.f1856_c.get(str);
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoResume();
            }
        }
    }
}
