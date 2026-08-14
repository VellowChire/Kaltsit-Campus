package com.anythink.network.adx;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.nativead.api.ATNativePrepareExInfo;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeAdListener;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class AdxATNativeAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    SDMNativeAd f19026a;

    /* JADX INFO: renamed from: b */
    Context f19027b;

    /* JADX INFO: renamed from: c */
    boolean f19028c;

    /* JADX INFO: renamed from: d */
    View f19029d;

    /* JADX INFO: renamed from: e */
    Object f19030e;

    /* JADX INFO: renamed from: f */
    private WeakReference<AdxATAdapter> f19031f;

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATNativeAd$a */
    public class C5325a implements SDMNativeAdListener {
        public C5325a() {
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdClick() {
            AdxATNativeAd.this.notifyAdClicked();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdClosed() {
            AdxATNativeAd.this.notifyAdDislikeClick();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onAdShow() {
            AdxATNativeAd.this.notifyAdImpression();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onDeeplinkCallback(boolean z) {
            AdxATNativeAd.this.notifyDeeplinkCallback(z);
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdListener
        public void onShowFailed(AdError adError) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.adx.AdxATNativeAd$b */
    public class C5326b implements SDMNativeAdMediaViewListener {
        public C5326b() {
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onProgressUpdate(long j, long j2) {
            if (AdxATNativeAd.this.getVideoDuration() == 0.0d) {
                AdxATNativeAd.this.setVideoDuration(j2 / 1000.0d);
            }
            AdxATNativeAd.this.notifyAdVideoPlayProgress((int) (j / 1000.0d));
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoAdComplete() {
            AdxATNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoAdStartPlay(long j) {
            AdxATNativeAd.this.setVideoDuration(j / 1000.0d);
            AdxATNativeAd.this.notifyAdVideoStart();
        }

        @Override // com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener
        public void onVideoError(String str, String str2) {
            AdxATNativeAd.this.notifyAdVideoVideoPlayFail(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AdxATNativeAd(Context context, SDMNativeAd sDMNativeAd, AdxATAdapter adxATAdapter) {
        this.f19027b = context.getApplicationContext();
        this.f19026a = sDMNativeAd;
        this.f19031f = new WeakReference<>(adxATAdapter);
        this.f19026a.setListener(new C5325a());
        this.f19028c = sDMNativeAd.isTemplateAd();
        int adType = this.f19026a.getAdType();
        if (adType == 1) {
            this.mAdSourceType = "1";
        } else if (adType == 2) {
            this.mAdSourceType = "2";
        }
        if (this.f19026a.isTemplateAd()) {
            return;
        }
        setAdChoiceIconUrl(this.f19026a.getAdChoiceIconUrl());
        setTitle(this.f19026a.getTitle());
        setDescriptionText(this.f19026a.getDescription());
        setIconImageUrl(this.f19026a.getIcon());
        String mainImageUrl = this.f19026a.getMainImageUrl();
        setMainImageUrl(mainImageUrl);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(mainImageUrl)) {
            arrayList.add(mainImageUrl);
        }
        setImageUrlList(arrayList);
        setCallToActionText(this.f19026a.getCallToAction());
        if (this.f19026a.isDownloadApp()) {
            setAdAppInfo(new AdxAppInfo(this.f19026a));
        }
        int interactionType = this.f19026a.getInteractionType();
        if (interactionType == 1) {
            setNativeInteractionType(1);
        } else if (interactionType == 2 || interactionType == 3) {
            setNativeInteractionType(2);
        } else if (interactionType != 4) {
            if (interactionType == 6 || interactionType == 7) {
                setNativeInteractionType(3);
            }
        }
        setMainImageWidth(this.f19026a.getAdImageWidth());
        setMainImageHeight(this.f19026a.getAdImageHeight());
        setVideoWidth(this.f19026a.getAdVideoWidth());
        setVideoHeight(this.f19026a.getAdVideoHeight());
        setVideoDuration(this.f19026a.getVideoDuration() / 1000.0d);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.unregisterView();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        AdxATAdapter adxATAdapter;
        WeakReference<AdxATAdapter> weakReference = this.f19031f;
        if (weakReference != null && (adxATAdapter = weakReference.get()) != null) {
            adxATAdapter.destory();
            this.f19031f.clear();
        }
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.setListener(null);
            this.f19026a.destroy();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.f19029d == null) {
            this.f19029d = this.f19026a.getMediaView(this.f19027b, new C5326b());
        }
        return this.f19029d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        return this.f19026a.getCustomAdContainer();
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public int getDownloadStatus() {
        int downloadStatus;
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd == null || (downloadStatus = sDMNativeAd.getDownloadStatus()) < 0) {
            return 0;
        }
        return downloadStatus;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19030e;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getShakeView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        return this.f19026a.generateShakeViewContainer();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public double getVideoProgress() {
        return this.f19026a != null ? r0.getVideoCurrentPosition() / 1000.0d : super.getVideoProgress();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return this.f19026a.isTemplateAd();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onPause() {
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.onPause();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onResume() {
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.onResume();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void pauseVideo() {
        this.f19026a.pauseVideo();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.onResume();
        }
        if (this.f19026a != null) {
            this.f19026a.registerAdView(view, aTNativePrepareInfo.getClickViewList(), aTNativePrepareInfo instanceof ATNativePrepareExInfo ? ((ATNativePrepareExInfo) aTNativePrepareInfo).getCreativeClickViewList() : null, aTNativePrepareInfo.getChoiceViewLayoutParams(), aTNativePrepareInfo.getCloseView());
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void resumeVideo() {
        this.f19026a.resumeVideo();
    }

    public void setAdObject(Object obj) {
        this.f19030e = obj;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void setVideoMute(boolean z) {
        super.setVideoMute(z);
        SDMNativeAd sDMNativeAd = this.f19026a;
        if (sDMNativeAd != null) {
            sDMNativeAd.setMute(z);
        }
    }
}
