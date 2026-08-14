package com.smartdigimkt.p1336h2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;

/* JADX INFO: renamed from: com.smartdigimkt.h2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18009a implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f66582a;

    public C18009a(ImageView imageView) {
        this.f66582a = imageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f66582a;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
