package com.smartdigimkt.p1342i2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;

/* JADX INFO: renamed from: com.smartdigimkt.i2.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18064h implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f66722a;

    public C18064h(ImageView imageView) {
        this.f66722a = imageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f66722a;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
