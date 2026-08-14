package com.anythink.core.common.inner.mixad.p130c;

import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.BaseAd;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4715a implements ATNativeAdInfo.AdController {

    /* JADX INFO: renamed from: a */
    private BaseAd f13959a;

    public C4715a(BaseAd baseAd) {
        this.f13959a = baseAd;
    }

    @Override // com.anythink.core.api.ATNativeAdInfo.AdController
    public final void resumeVideo() {
        BaseAd baseAd = this.f13959a;
        if (baseAd != null) {
            baseAd.resumeVideo();
        }
    }

    @Override // com.anythink.core.api.ATNativeAdInfo.AdController
    public final void pauseVideo() {
        BaseAd baseAd = this.f13959a;
        if (baseAd != null) {
            baseAd.pauseVideo();
        }
    }

    @Override // com.anythink.core.api.ATNativeAdInfo.AdController
    public final void setVideoMute(boolean z) {
        BaseAd baseAd = this.f13959a;
        if (baseAd != null) {
            baseAd.setVideoMute(z);
        }
    }
}
