package com.smartdigimkt.p1289a2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.a2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17481o implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SecondEndCardView f65016a;

    public C17481o(SecondEndCardView secondEndCardView) {
        this.f65016a = secondEndCardView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65016a.f69647c;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
