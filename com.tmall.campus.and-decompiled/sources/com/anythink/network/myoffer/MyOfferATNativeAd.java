package com.anythink.network.myoffer;

import android.content.Context;
import android.view.View;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;

/* JADX INFO: loaded from: classes2.dex */
public class MyOfferATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    SDMNativeAd f19819a;

    /* JADX INFO: renamed from: b */
    Context f19820b;

    /* JADX INFO: renamed from: c */
    View f19821c;

    /* JADX INFO: renamed from: com.anythink.network.myoffer.MyOfferATNativeAd$a */
    public class C5476a implements SDMNativeAdListener {
        public C5476a() {
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdClick() {
            MyOfferATNativeAd.this.notifyAdClicked();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdClosed() {
            MyOfferATNativeAd.this.notifyAdDislikeClick();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdShow() {
            MyOfferATNativeAd.this.notifyAdImpression();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onDeeplinkCallback(boolean z) {
            MyOfferATNativeAd.this.notifyDeeplinkCallback(z);
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onShowFailed(AdError adError) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MyOfferATNativeAd(Context context, SDMNativeAd sDMNativeAd) {
        this.f19820b = context.getApplicationContext();
        this.f19819a = sDMNativeAd;
        sDMNativeAd.setListener(new C5476a());
        setAdChoiceIconUrl(this.f19819a.getAdChoiceIconUrl());
        setTitle(this.f19819a.getTitle());
        setDescriptionText(this.f19819a.getDescription());
        setIconImageUrl(this.f19819a.getIcon());
        setMainImageUrl(this.f19819a.getMainImageUrl());
        setCallToActionText(this.f19819a.getCallToAction());
        int interactionType = sDMNativeAd.getInteractionType();
        if (interactionType == 1) {
            setNativeInteractionType(1);
        } else if (interactionType == 2 || interactionType == 3) {
            setNativeInteractionType(2);
        } else if (interactionType != 4) {
            if (interactionType == 6 || interactionType == 7) {
                setNativeInteractionType(3);
            }
        }
        setMainImageWidth(this.f19819a.getAdImageWidth());
        setMainImageHeight(this.f19819a.getAdImageHeight());
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        SDMNativeAd sDMNativeAd = this.f19819a;
        if (sDMNativeAd != null) {
            sDMNativeAd.unregisterView();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        SDMNativeAd sDMNativeAd = this.f19819a;
        if (sDMNativeAd != null) {
            sDMNativeAd.setListener(null);
            this.f19819a.destroy();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.f19821c == null) {
            this.f19821c = this.f19819a.getMediaView(this.f19820b, null);
        }
        return this.f19821c;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadStatus() {
        int downloadStatus;
        SDMNativeAd sDMNativeAd = this.f19819a;
        if (sDMNativeAd == null || (downloadStatus = sDMNativeAd.getDownloadStatus()) < 0) {
            return 0;
        }
        return downloadStatus;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (this.f19819a != null) {
            this.f19819a.registerAdView(view, aTNativePrepareInfo.getClickViewList(), aTNativePrepareInfo instanceof ATNativePrepareExInfo ? ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList() : null, null, null);
        }
    }
}
