package p007cj.mobile;

import android.text.TextUtils;
import p007cj.mobile._kw;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;

/* JADX INFO: loaded from: classes.dex */
public final class _f8 implements _kw.InterfaceC1633_b {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f5 f962_a;

    public _f8(_f5 _f5Var) {
        this.f962_a = _f5Var;
    }

    @Override // p007cj.mobile._kw.InterfaceC1633_b
    /* JADX INFO: renamed from: _a */
    public final void mo661_a(long j, long j2) {
        PtgVideoAdListener ptgVideoAdListener;
        _fg _fgVarM667_a = _fg.m667_a();
        String str = this.f962_a.f938_b;
        _fgVarM667_a.getClass();
        if (TextUtils.isEmpty(str) || (ptgVideoAdListener = _fgVarM667_a.f991_e.get(str)) == null) {
            return;
        }
        ptgVideoAdListener.onVideoProgressUpdate(j, j2);
    }
}
