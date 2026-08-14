package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class _ni implements _lj {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1522_f f2114_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _nj f2115_b;

    public _ni(_nj _njVar, C1522_f c1522_f) {
        this.f2115_b = _njVar;
        this.f2114_a = c1522_f;
    }

    @Override // p007cj.mobile._lj
    /* JADX INFO: renamed from: _a */
    public final void mo870_a(Bitmap bitmap) {
        _nj _njVar;
        InterfaceC1695_v interfaceC1695_v;
        Exception exc;
        if (bitmap != null) {
            C1522_f c1522_f = this.f2114_a;
            if (c1522_f != null) {
                _nj _njVar2 = this.f2115_b;
                if (_njVar2.f2117_g != null) {
                    _i6 _i6VarM917_a = _lx.m917_a(c1522_f, _njVar2.getWidth(), this.f2115_b.getHeight());
                    this.f2115_b.f2117_g.setLayoutParams(_i6VarM917_a.f1377_a);
                    this.f2115_b.f2117_g.setImageBitmap(bitmap);
                    this.f2115_b.f2117_g.setVisibility(0);
                    if (_i6VarM917_a.f1378_b) {
                        _ax.m426_a(this.f2115_b.getContext(), bitmap, this.f2115_b.f2116_f);
                    }
                }
                InterfaceC1695_v interfaceC1695_v2 = this.f2115_b.f279_c;
                if (interfaceC1695_v2 != null) {
                    interfaceC1695_v2.mo415_a();
                }
                Context context = this.f2115_b.getContext();
                _nj _njVar3 = this.f2115_b;
                _b3.m447_a(context, _njVar3, this.f2114_a, _njVar3.f2116_f, _njVar3.f2120_j, _njVar3.f2118_h, _njVar3.f278_b);
                return;
            }
            _njVar = this.f2115_b;
            interfaceC1695_v = _njVar.f279_c;
            if (interfaceC1695_v == null) {
                return;
            } else {
                exc = new Exception("广告数据为空");
            }
        } else {
            _njVar = this.f2115_b;
            interfaceC1695_v = _njVar.f279_c;
            if (interfaceC1695_v == null) {
                return;
            } else {
                exc = new Exception("图片加载失败");
            }
        }
        interfaceC1695_v.mo416_a(_njVar, PtgErrorCode.SDK_RESOURCE_ERROR, exc);
    }
}
