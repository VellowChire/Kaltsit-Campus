package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1448z4.InterfaceC19309d;

/* JADX INFO: renamed from: com.smartdigimkt.r1.m3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18672m3 implements InterfaceC19309d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18680n3 f68648a;

    public C18672m3(C18680n3 c18680n3) {
        this.f68648a = c18680n3;
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77549a() {
    }

    @Override // com.smartdigimkt.p1448z4.InterfaceC19309d
    /* JADX INFO: renamed from: a */
    public final void mo77550a(Bitmap bitmap) {
        this.f68648a.f68659a.f69285m.setVisibility(0);
        this.f68648a.f68659a.f69285m.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f68648a.f68659a.f69285m.setImageBitmap(bitmap);
    }
}
