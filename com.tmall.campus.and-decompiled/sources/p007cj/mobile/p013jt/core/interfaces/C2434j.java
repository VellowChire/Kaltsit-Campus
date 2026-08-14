package p007cj.mobile.p013jt.core.interfaces;

import android.graphics.Bitmap;
import p007cj.mobile.p013jt.common.utils.InterfaceC2315g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.interfaces.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2434j implements InterfaceC2315g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2437m f3573a;

    public C2434j(AbstractC2437m abstractC2437m) {
        this.f3573a = abstractC2437m;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1465a(Bitmap bitmap) {
        if (bitmap != null) {
            this.f3573a.m1651d();
        } else {
            this.f3573a.m1650c();
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1466a(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            this.f3573a.m1651d();
        } else {
            this.f3573a.m1650c();
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1464a() {
        this.f3573a.m1650c();
    }
}
