package com.anythink.network.octopus;

import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.octopus.p1218ad.DrawAd;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.nativead.NativeAdEventListener;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATDrawExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: b */
    private DrawAd f19863b;

    /* JADX INFO: renamed from: c */
    private NativeAdResponse f19864c;

    /* JADX INFO: renamed from: a */
    private final String f19862a = ZyATDrawExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private View f19865d = null;

    /* JADX INFO: renamed from: com.anythink.network.octopus.ZyATDrawExpressAd$a */
    public class C5485a implements NativeAdEventListener {
        public C5485a() {
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onADExposed() {
            String unused = ZyATDrawExpressAd.this.f19862a;
            ZyATDrawExpressAd.this.notifyAdImpression();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClick() {
            String unused = ZyATDrawExpressAd.this.f19862a;
            ZyATDrawExpressAd.this.notifyAdClicked();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdClose() {
            String unused = ZyATDrawExpressAd.this.f19862a;
            ZyATDrawExpressAd.this.notifyAdDislikeClick();
        }

        @Override // com.octopus.p1218ad.internal.nativead.NativeAdEventListener
        public void onAdRenderFailed(int i) {
            String unused = ZyATDrawExpressAd.this.f19862a;
        }
    }

    public ZyATDrawExpressAd(DrawAd drawAd, NativeAdResponse nativeAdResponse) {
        this.f19863b = drawAd;
        this.f19864c = nativeAdResponse;
        m16695a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        DrawAd drawAd = this.f19863b;
        if (drawAd != null) {
            drawAd.destroy();
            this.f19863b = null;
        }
        NativeAdResponse nativeAdResponse = this.f19864c;
        if (nativeAdResponse != null) {
            nativeAdResponse.destroy();
            this.f19864c = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.f19865d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.core.api.BaseAd
    public boolean isValid() {
        DrawAd drawAd = this.f19863b;
        return drawAd != null ? drawAd.isValid() : super.isValid();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }

    /* JADX INFO: renamed from: a */
    private void m16695a() {
        try {
            int materialType = this.f19864c.getMaterialType();
            int i = 1;
            if (materialType == 2) {
                this.mAdSourceType = "1";
            } else if (materialType == 1) {
                this.mAdSourceType = "2";
            }
            if (this.f19864c.getInteractionType() != 2) {
                i = 2;
            }
            setNativeInteractionType(i);
            this.f19864c.setNativeAdEventListener(new C5485a());
            this.f19865d = this.f19864c.getNativeView();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
