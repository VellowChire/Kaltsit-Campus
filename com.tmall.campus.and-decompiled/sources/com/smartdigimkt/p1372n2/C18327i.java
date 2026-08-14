package com.smartdigimkt.p1372n2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;

/* JADX INFO: renamed from: com.smartdigimkt.n2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18327i implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18330l f67925a;

    public C18327i(C18330l c18330l) {
        this.f67925a = c18330l;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f67925a.f67929b.f66775g)) {
            this.f67925a.f67932e.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f67925a.f67932e.setImageBitmap(bitmap);
            this.f67925a.f67932e.setVisibility(0);
            this.f67925a.f67932e.post(new RunnableC18326h(this));
        }
    }
}
