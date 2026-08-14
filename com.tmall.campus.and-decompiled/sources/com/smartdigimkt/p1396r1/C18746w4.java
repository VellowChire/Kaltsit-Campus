package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.SdkBannerATView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.w4 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18746w4 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RoundImageView f68740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SdkBannerATView f68741b;

    public C18746w4(SdkBannerATView sdkBannerATView, RoundImageView roundImageView) {
        this.f68741b = sdkBannerATView;
        this.f68740a = roundImageView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(this.f68741b.f69039c.f66773e, str)) {
            this.f68740a.setImageBitmap(bitmap);
        }
    }
}
