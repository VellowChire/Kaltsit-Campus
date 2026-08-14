package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.SdkBannerATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.v4 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18739v4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SdkBannerATView f68732a;

    public ViewOnClickListenerC18739v4(SdkBannerATView sdkBannerATView) {
        this.f68732a = sdkBannerATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SdkBannerATView sdkBannerATView = this.f68732a;
        View view2 = sdkBannerATView.f69049m;
        if (view2 == null || view2 != view) {
            int i = SdkBannerATView.f69391M;
            sdkBannerATView.mo77723a(1, 2);
        } else {
            int i2 = SdkBannerATView.f69391M;
            sdkBannerATView.mo77723a(1, 1);
        }
    }
}
