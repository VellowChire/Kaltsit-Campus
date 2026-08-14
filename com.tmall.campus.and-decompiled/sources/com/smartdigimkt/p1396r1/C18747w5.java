package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.smartdigimkt.p1385p3.InterfaceC18477l;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1448z4.RunnableC19308c;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.w5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18747w5 implements InterfaceC18477l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68742a;

    public C18747w5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68742a = singlePictureBottomSlideSplashATView;
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76464a(String str) {
    }

    @Override // com.smartdigimkt.p1385p3.InterfaceC18477l
    /* JADX INFO: renamed from: a */
    public final void mo76465a(String str, Bitmap bitmap) {
        if (TextUtils.equals(str, this.f68742a.f69039c.f66774f)) {
            SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView = this.f68742a;
            WrapRoundImageView wrapRoundImageView = (WrapRoundImageView) singlePictureBottomSlideSplashATView.findViewById(AbstractC19247k.m78322a(singlePictureBottomSlideSplashATView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
            SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView2 = this.f68742a;
            RoundImageView roundImageView = (RoundImageView) singlePictureBottomSlideSplashATView2.findViewById(AbstractC19247k.m78322a(singlePictureBottomSlideSplashATView2.getContext(), "myoffer_splash_bg", "id"));
            wrapRoundImageView.setVisibility(0);
            if (this.f68742a.f69038b.f66605r.f66795A == 2) {
                wrapRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                wrapRoundImageView.setImageBitmap(bitmap);
            } else {
                wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                wrapRoundImageView.post(new RunnableC18733u5(this, wrapRoundImageView, bitmap));
            }
            if (roundImageView != null) {
                C19202e.m78157a().m78165c(new RunnableC19308c(this.f68742a.getContext(), bitmap, new C18740v5(roundImageView)));
            }
        }
    }
}
