package com.smartdigimkt.p1310d2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;

/* JADX INFO: renamed from: com.smartdigimkt.d2.k0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17679k0 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ImageView f65523a;

    public C17679k0(ImageView imageView) {
        this.f65523a = imageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f65523a;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
