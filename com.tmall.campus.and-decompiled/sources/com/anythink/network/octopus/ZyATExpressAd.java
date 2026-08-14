package com.anythink.network.octopus;

import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.octopus.p1218ad.NativeAd;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19867a = ZyATExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private NativeAdResponse f19868b;

    /* JADX INFO: renamed from: c */
    private NativeAd f19869c;

    /* JADX INFO: renamed from: d */
    private View f19870d;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATExpressAd$a */
    public class C5486a implements NativeAdEventListener {
        public C5486a() {
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onADExposed() {
            String unused = ZyATExpressAd.this.f19867a;
            ZyATExpressAd.this.notifyAdImpression();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClick() {
            String unused = ZyATExpressAd.this.f19867a;
            ZyATExpressAd.this.notifyAdClicked();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClose() {
            String unused = ZyATExpressAd.this.f19867a;
            ZyATExpressAd.this.notifyAdDislikeClick();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdRenderFailed(int i) {
            String unused = ZyATExpressAd.this.f19867a;
        }
    }

    public ZyATExpressAd(NativeAd nativeAd, NativeAdResponse nativeAdResponse) {
        this.f19869c = nativeAd;
        this.f19868b = nativeAdResponse;
        m16697a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeAd nativeAd = this.f19869c;
        if (nativeAd != null) {
            nativeAd.destroy();
            this.f19869c = null;
        }
        NativeAdResponse nativeAdResponse = this.f19868b;
        if (nativeAdResponse != null) {
            nativeAdResponse.destroy();
            this.f19868b = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.f19870d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.core.api.BaseAd
    public boolean isValid() {
        NativeAd nativeAd = this.f19869c;
        return nativeAd != null ? nativeAd.isValid() : super.isValid();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }

    /* JADX INFO: renamed from: a */
    private void m16697a() {
        try {
            int materialType = this.f19868b.getMaterialType();
            int i = 1;
            if (materialType == 2) {
                this.mAdSourceType = "1";
            } else if (materialType == 1) {
                this.mAdSourceType = "2";
            }
            if (this.f19868b.getInteractionType() != 2) {
                i = 2;
            }
            setNativeInteractionType(i);
            this.f19868b.setNativeAdEventListener(new C5486a());
            this.f19870d = this.f19868b.getNativeView();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
