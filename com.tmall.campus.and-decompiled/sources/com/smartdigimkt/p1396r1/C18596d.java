package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemCardSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18596d implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AsseblemCardSplashATView f68552a;

    public C18596d(AsseblemCardSplashATView asseblemCardSplashATView) {
        this.f68552a = asseblemCardSplashATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        ImageView imageView = this.f68552a.f69001p0;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
