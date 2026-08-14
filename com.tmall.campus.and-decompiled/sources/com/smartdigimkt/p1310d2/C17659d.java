package com.smartdigimkt.p1310d2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.ChopOnceG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C17659d implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChopOnceG2CV2View f65483a;

    public C17659d(ChopOnceG2CV2View chopOnceG2CV2View) {
        this.f65483a = chopOnceG2CV2View;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65483a.f69661i;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
