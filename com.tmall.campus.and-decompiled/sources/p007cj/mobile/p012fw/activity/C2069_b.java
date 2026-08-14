package p007cj.mobile.p012fw.activity;

import android.graphics.Bitmap;
import p007cj.mobile.C1522_f;
import p007cj.mobile._fg;
import p007cj.mobile._lj;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;

/* JADX INFO: renamed from: cj.mobile.fw.activity._b */
/* JADX INFO: loaded from: classes.dex */
public final class C2069_b implements _lj {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1522_f f2761_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ PtgInteractionPortraitActivity.InterfaceC2063_c f2762_b;

    public C2069_b(C1522_f c1522_f, C2068_a c2068_a) {
        this.f2761_a = c1522_f;
        this.f2762_b = c2068_a;
    }

    @Override // p007cj.mobile._lj
    /* JADX INFO: renamed from: _a */
    public final void mo870_a(Bitmap bitmap) {
        PtgInteractionPortraitActivity.InterfaceC2063_c interfaceC2063_c;
        if (this.f2761_a.m656_t()) {
            interfaceC2063_c = this.f2762_b;
            if (interfaceC2063_c == null) {
                return;
            }
        } else {
            if (bitmap == null) {
                PtgInteractionPortraitActivity.InterfaceC2063_c interfaceC2063_c2 = this.f2762_b;
                if (interfaceC2063_c2 != null) {
                    C2068_a c2068_a = (C2068_a) interfaceC2063_c2;
                    if (c2068_a.f2759_b != null) {
                        _fg.m667_a().m669_a(String.valueOf(c2068_a.f2759_b.hashCode()), "资源加载异常");
                        _fg.m667_a().m668_a(String.valueOf(c2068_a.f2759_b.hashCode()));
                        return;
                    }
                    return;
                }
                return;
            }
            interfaceC2063_c = this.f2762_b;
            if (interfaceC2063_c == null) {
                return;
            }
        }
        ((C2068_a) interfaceC2063_c).m1245_a();
    }
}
