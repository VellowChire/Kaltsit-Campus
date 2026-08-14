package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.b6 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18587b6 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureSplashATView f68543a;

    public C18587b6(SinglePictureSplashATView singlePictureSplashATView) {
        this.f68543a = singlePictureSplashATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68543a.f69039c.f66774f)) {
            SinglePictureSplashATView singlePictureSplashATView = this.f68543a;
            WrapRoundImageView wrapRoundImageView = (WrapRoundImageView) singlePictureSplashATView.findViewById(AbstractC19247k.m78322a(singlePictureSplashATView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
            SinglePictureSplashATView singlePictureSplashATView2 = this.f68543a;
            RoundImageView roundImageView = (RoundImageView) singlePictureSplashATView2.findViewById(AbstractC19247k.m78322a(singlePictureSplashATView2.getContext(), "myoffer_splash_bg", "id"));
            wrapRoundImageView.setVisibility(0);
            if (this.f68543a.f69038b.f66605r.f66795A == 2) {
                wrapRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                wrapRoundImageView.setImageBitmap(bitmap);
            } else {
                wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                wrapRoundImageView.post(new RunnableC18768z5(this, wrapRoundImageView, bitmap));
            }
            if (roundImageView != null) {
                C19202e.m78157a().m78165c(new RunnableC19308c(this.f68543a.getContext(), bitmap, new C18579a6(roundImageView)));
            }
        }
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
        String str2 = this.f68543a.f69037a;
    }
}
