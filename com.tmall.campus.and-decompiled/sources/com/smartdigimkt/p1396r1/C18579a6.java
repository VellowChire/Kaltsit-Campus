package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.p1448z4.InterfaceC19309d;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.a6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18579a6 implements InterfaceC19309d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RoundImageView f68535a;

    public C18579a6(RoundImageView roundImageView) {
        this.f68535a = roundImageView;
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77549a() {
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77550a(Bitmap bitmap) {
        this.f68535a.setVisibility(0);
        this.f68535a.setImageBitmap(bitmap);
    }
}
