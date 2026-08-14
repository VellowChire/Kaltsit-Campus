package p007cj.mobile;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import p007cj.mobile._b9;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _b7 implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _b9 f342_a;

    public _b7(_b9 _b9Var) {
        this.f342_a = _b9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f342_a.dismiss();
        _b9.InterfaceC1466_a interfaceC1466_a = this.f342_a.f349_h;
        if (interfaceC1466_a != null) {
            _mb _mbVar = (_mb) interfaceC1466_a;
            _m1 _m1VarM922_a = _m1.m922_a();
            String str = _mbVar.f1946_c._a4;
            if (str == null) {
                _m1VarM922_a.getClass();
            } else {
                List list = (List) _m1VarM922_a.f1856_c.get(str);
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onSkippedVideo();
                    }
                }
            }
            ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(_mbVar.f1946_c.f1905_b), _mbVar.f1944_a);
            _mbVar.f1946_c.getClass();
            _m5 _m5Var = _mbVar.f1945_b;
            if (_m5Var != null) {
                PtgRewardVideoPortraitActivity.this.mo1239_a();
            }
        }
    }
}
