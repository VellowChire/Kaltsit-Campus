package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18622g1 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSdkSplashATView f68582a;

    public C18622g1(BaseSdkSplashATView baseSdkSplashATView) {
        this.f68582a = baseSdkSplashATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68582a.f69039c.f66774f)) {
            ImageView imageView = this.f68582a.f69133d0;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            this.f68582a.f69132c0.setImageBitmap(bitmap);
        }
    }
}
