package com.smartdigimkt.p1396r1;

import android.widget.ImageView;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18606e1 implements InterfaceC19011k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSdkSplashATView f68562a;

    public C18606e1(BaseSdkSplashATView baseSdkSplashATView) {
        this.f68562a = baseSdkSplashATView;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77556a() {
        BaseSdkSplashATView baseSdkSplashATView = this.f68562a;
        baseSdkSplashATView.f69137h0 = true;
        C19221d c19221d = baseSdkSplashATView.f69050n;
        if (c19221d != null) {
            c19221d.m78203b(2);
        }
        if (baseSdkSplashATView.f69170W) {
            baseSdkSplashATView.mo77742a(7, true);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77557a(int i) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77558a(long j) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77560b() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77561b(long j) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: c */
    public final void mo77562c() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: d */
    public final void mo77563d() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: e */
    public final void mo77564e() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: f */
    public final void mo77565f() {
        ImageView imageView = this.f68562a.f69133d0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.f68562a.f69132c0;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: g */
    public final void mo77566g() {
        BaseSdkSplashATView baseSdkSplashATView = this.f68562a;
        if (baseSdkSplashATView.f69038b.f66605r.f66883e != 1) {
            baseSdkSplashATView.mo77723a(1, 3);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77559a(C17633f c17633f) {
        BaseSdkSplashATView baseSdkSplashATView = this.f68562a;
        baseSdkSplashATView.f69137h0 = true;
        C19221d c19221d = baseSdkSplashATView.f69050n;
        if (c19221d != null) {
            c19221d.m78203b(2);
        }
        if (baseSdkSplashATView.f69170W) {
            baseSdkSplashATView.mo77742a(7, true);
        }
        BaseSdkSplashATView baseSdkSplashATView2 = this.f68562a;
        AbstractC19029h.m77915a(baseSdkSplashATView2.f69038b, baseSdkSplashATView2.f69039c, 2, c17633f.m76608a());
    }
}
