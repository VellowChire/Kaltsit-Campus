package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18627g6 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68588a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SplashEndCardView f68589b;

    public C18627g6(SplashEndCardView splashEndCardView, String str) {
        this.f68589b = splashEndCardView;
        this.f68588a = str;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68588a)) {
            this.f68589b.f69462f.setImageBitmap(bitmap);
        }
    }
}
