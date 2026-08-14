package p007cj.mobile;

import android.text.TextUtils;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _fb implements _kz {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f5 f965_a;

    public _fb(_f5 _f5Var) {
        this.f965_a = _f5Var;
    }

    @Override // p007cj.mobile._kz
    public final void onVideoPause() {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f965_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoPause();
    }

    @Override // p007cj.mobile._kz
    public final void onVideoResume() {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f965_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoResume();
    }

    @Override // p007cj.mobile._kz
    public final void onVideoStart() {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f965_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoStart();
    }
}
