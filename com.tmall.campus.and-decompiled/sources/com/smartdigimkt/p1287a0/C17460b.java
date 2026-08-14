package com.smartdigimkt.p1287a0;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;

/* JADX INFO: renamed from: com.smartdigimkt.a0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17460b implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f64978a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17465g f64979b;

    public C17460b(C17465g c17465g, Context context) {
        this.f64979b = c17465g;
        this.f64978a = context;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f64979b.f64986b;
        if (imageView == null || this.f64978a == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }
}
