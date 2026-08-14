package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.f6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18619f6 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SplashEndCardView f68576a;

    public C18619f6(SplashEndCardView splashEndCardView) {
        this.f68576a = splashEndCardView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (bitmap != null) {
            this.f68576a.f69468l.setImageBitmap(bitmap);
        }
    }
}
