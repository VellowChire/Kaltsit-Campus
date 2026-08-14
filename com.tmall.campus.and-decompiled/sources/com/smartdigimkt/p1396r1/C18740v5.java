package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.p1448z4.InterfaceC19309d;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.v5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18740v5 implements InterfaceC19309d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RoundImageView f68733a;

    public C18740v5(RoundImageView roundImageView) {
        this.f68733a = roundImageView;
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77549a() {
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77550a(Bitmap bitmap) {
        this.f68733a.setVisibility(0);
        this.f68733a.setImageBitmap(bitmap);
    }
}
