package p007cj.mobile.p013jt.core.p014ui.widget;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.InterfaceC2315g0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2616r0 implements InterfaceC2315g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FrameLayout f4133a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f4134b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2622u0 f4135c;

    public C2616r0(C2622u0 c2622u0, FrameLayout frameLayout, String str) {
        this.f4135c = c2622u0;
        this.f4133a = frameLayout;
        this.f4134b = str;
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1466a(byte[] bArr) {
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1465a(Bitmap bitmap) {
        if (bitmap != null) {
            this.f4133a.setBackground(new BitmapDrawable(this.f4135c.getResources(), bitmap));
        }
    }

    @Override // p007cj.mobile.p013jt.common.utils.InterfaceC2315g0
    /* JADX INFO: renamed from: a */
    public final void mo1464a() {
        C2168a.m1338b("Failed to load background image: " + this.f4134b);
    }
}
