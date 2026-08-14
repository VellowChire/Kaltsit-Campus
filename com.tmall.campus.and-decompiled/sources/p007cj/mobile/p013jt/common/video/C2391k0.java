package p007cj.mobile.p013jt.common.video;

import android.graphics.Bitmap;
import android.widget.ImageView;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.InterfaceC2315g0;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2391k0 implements InterfaceC2315g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView.ScaleType f3432a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2395m0 f3433b;

    public C2391k0(C2395m0 c2395m0, ImageView.ScaleType scaleType) {
        this.f3433b = c2395m0;
        this.f3432a = scaleType;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1466a(byte[] bArr) {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1465a(Bitmap bitmap) {
        if (bitmap == null) {
            InterfaceC2393l0 interfaceC2393l0 = this.f3433b.f3455h;
            if (interfaceC2393l0 != null) {
                C2168a.m1336a("JuTuiVideoPlayer", "onCoverLoadFail: ");
                ((C2378e) interfaceC2393l0).f3389a.f3428v = true;
                return;
            }
            return;
        }
        ImageView imageView = this.f3433b.f3450c;
        if (imageView != null) {
            ImageView.ScaleType scaleType = this.f3432a;
            if (scaleType != null) {
                imageView.setScaleType(scaleType);
            }
            this.f3433b.f3450c.setImageBitmap(bitmap);
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1464a() {
        InterfaceC2393l0 interfaceC2393l0 = this.f3433b.f3455h;
        if (interfaceC2393l0 != null) {
            C2168a.m1336a("JuTuiVideoPlayer", "onCoverLoadFail: ");
            ((C2378e) interfaceC2393l0).f3389a.f3428v = true;
        }
    }
}
