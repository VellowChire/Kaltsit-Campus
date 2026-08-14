package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.AsseblemCardSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18580b implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AsseblemCardSplashATView f68536a;

    public C18580b(AsseblemCardSplashATView asseblemCardSplashATView) {
        this.f68536a = asseblemCardSplashATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68536a.f69039c.f66773e)) {
            this.f68536a.f68999n0.setImageBitmap(bitmap);
        }
    }
}
