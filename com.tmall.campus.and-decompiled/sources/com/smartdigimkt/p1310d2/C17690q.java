package com.smartdigimkt.p1310d2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GTCV2InnerCountDownView;

/* JADX INFO: renamed from: com.smartdigimkt.d2.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C17690q implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GTCV2InnerCountDownView f65543a;

    public C17690q(GTCV2InnerCountDownView gTCV2InnerCountDownView) {
        this.f65543a = gTCV2InnerCountDownView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65543a.f69698g;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
