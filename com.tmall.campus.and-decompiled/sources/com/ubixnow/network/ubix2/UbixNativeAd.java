package com.ubixnow.network.ubix2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXImage;
import com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener;
import com.ubix.ssp.open.nativee.UBiXNativeAdListener;
import com.ubix.ssp.open.nativee.UBiXNativeInteractionListener;
import com.ubix.ssp.open.nativee.UBiXNativeManager;
import com.ubix.ssp.open.nativee.UBiXNativeVideoListener;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.common.p1573ui.UMNFrameLayout;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class UbixNativeAd extends UMNCustomNativeAd {
    private NativeAd OooO0OO;
    public final String OooO00o = InternalFrame.f52494ID + getClass().getSimpleName();
    private UBiXNativeManager OooO0O0 = UBiXAdManager.createNativeAd();
    private View OooO0Oo = null;

    public UbixNativeAd(Context context) {
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            if (this.OooO0Oo == null && this.OooO0OO.getCreativeType() == 3) {
                if (this.configInfo.getBaseAdConfig().OooOOOO != null) {
                    this.OooO0OO.setVideoMute(this.configInfo.getBaseAdConfig().OooOOOO.Oooo0OO);
                }
                View mediaView = this.OooO0OO.getMediaView();
                this.OooO0Oo = mediaView;
                return mediaView;
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        return this.OooO0Oo;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return false;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public boolean isValid() {
        try {
            if (this.OooO0OO == null) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid false");
                return false;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0OO.isValid());
            }
            return this.OooO0OO.isValid();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return true;
        }
    }

    public void loadAd(final o0OoOo0 o0oooo0, String str, final o000O00 o000o00) {
        showLog(this.OooO00o, "-----load " + str);
        this.loadListener = o000o00;
        this.configInfo = o0oooo0;
        this.OooO0O0.loadNativeAd(BaseUtils.getContext(), str, new UBiXNativeAdListener() { // from class: com.ubixnow.network.ubix2.UbixNativeAd.1
            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdListener
            public void onAdLoadFailed(AdError adError) {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "native onError code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMessage());
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdListener
            public void onAdLoadSucceed(List<NativeAd> list) {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onNativeAdLoad hashCode " + UbixNativeAd.this.configInfo.hashCode());
                if (list == null || list.size() == 0) {
                    o000O00 o000o002 = o000o00;
                    if (o000o002 != null) {
                        o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg).setInfo((Object) o0oooo0));
                        return;
                    }
                    return;
                }
                UbixNativeAd.this.OooO0OO = list.get(0);
                o0oooo0.devMaterialInfo = UbixUtils.getMaterialInfo(UbixNativeAd.this.OooO0OO);
                if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    UbixNativeAd ubixNativeAd2 = UbixNativeAd.this;
                    ubixNativeAd2.showLog(ubixNativeAd2.OooO00o, "price:" + UbixNativeAd.this.OooO0OO.getPrice());
                    o0oooo0.setBiddingEcpm((int) UbixNativeAd.this.OooO0OO.getPrice());
                }
                UbixNativeAd ubixNativeAd3 = UbixNativeAd.this;
                ubixNativeAd3.OooO00o(ubixNativeAd3.OooO0OO);
                ArrayList arrayList = new ArrayList();
                arrayList.add(UbixNativeAd.this);
                o0oooo0.OooO00o = arrayList;
                UbixNativeAd.this.loadCallback(false, "3", 5);
            }
        });
        OooO00o();
        this.OooO0O0.loadAd();
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0OO != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO0OO.lossNotice(failInfo);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + failInfo.getInfo().toString());
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
        try {
            NativeAd nativeAd = this.OooO0OO;
            if (nativeAd != null) {
                nativeAd.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void pauseVideo() {
        showLog(this.OooO00o, "pauseVideo");
        try {
            NativeAd nativeAd = this.OooO0OO;
            if (nativeAd != null) {
                nativeAd.pauseVideo();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (uMNNativeExtraInfo.getClickViewList() != null) {
            arrayList.addAll(uMNNativeExtraInfo.getClickViewList());
        }
        if (uMNNativeExtraInfo.getCloseView() != null) {
            arrayList2.add(uMNNativeExtraInfo.getCloseView());
        }
        if (viewGroup.getChildAt(0) instanceof UMNFrameLayout) {
            viewGroup = (UMNFrameLayout) viewGroup.getChildAt(0);
        }
        this.OooO0OO.registerViews(viewGroup, uMNNativeExtraInfo.getClickViewList(), uMNNativeExtraInfo.getCloseView(), new UBiXNativeInteractionListener() { // from class: com.ubixnow.network.ubix2.UbixNativeAd.2
            @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
            public void onAdClicked(View view) {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "click");
                UbixNativeAd.this.notifyAdClicked();
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
            public void onAdClosed() {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onAdClosed");
                UbixNativeAd.this.notifyAdDislikeClick();
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
            public void onAdExposeFailed(AdError adError) {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onAdExposeFailed:" + adError.getErrorMessage());
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeInteractionListener
            public void onAdExposed() {
                UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onAdExposed");
                UbixNativeAd.this.notifyAdExposure();
            }
        });
        try {
            this.OooO0OO.startVideo();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        this.OooO0OO.setDownloadListener(new UBiXNativeAdDownloadListener() { // from class: com.ubixnow.network.ubix2.UbixNativeAd.3
            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloadFailed(AdError adError) {
                UbixNativeAd.this.apkDownloadFailed();
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloadFinished(String str) {
                UbixNativeAd.this.apkDownloadFinished();
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloadPaused(int i) {
                UbixNativeAd.this.apkDownloadPaused(i);
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloadResume(int i) {
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloadStarted() {
            }

            @Override // com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener
            public void onDownloading(int i) {
                UbixNativeAd.this.apkDownloadProgressUpdate(i);
            }
        });
        try {
            this.OooO0OO.setVideoListener(new UBiXNativeVideoListener() { // from class: com.ubixnow.network.ubix2.UbixNativeAd.4
                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoComplete() {
                    UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                    ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onVideoComplete");
                    UbixNativeAd.this.notifyAdVideoEnd();
                }

                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoError(AdError adError) {
                    UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                    ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onVideoError");
                    UbixNativeAd.this.notifyAdVideoError();
                }

                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoPause() {
                    UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                    ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onVideoPause");
                }

                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoProgressUpdate(long j, long j2) {
                }

                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoResume() {
                    UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                    ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onVideoResume");
                }

                @Override // com.ubix.ssp.open.nativee.UBiXNativeVideoListener
                public void onVideoStart() {
                    UbixNativeAd ubixNativeAd = UbixNativeAd.this;
                    ubixNativeAd.showLog(ubixNativeAd.OooO00o, "onVideoStart");
                    UbixNativeAd.this.notifyAdVideoStart();
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void setVideoMute(boolean z) {
        try {
            NativeAd nativeAd = this.OooO0OO;
            if (nativeAd != null) {
                nativeAd.setVideoMute(z);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void startVideo() {
        showLog(this.OooO00o, "startVideo");
        try {
            NativeAd nativeAd = this.OooO0OO;
            if (nativeAd != null) {
                nativeAd.startVideo();
            }
        } catch (Throwable unused) {
        }
    }

    private void OooO00o() {
        try {
            if (this.OooO0O0 != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("sensor_disabled", o0OO000.o000oOoO.OooOOOo ? "0" : "1");
                this.OooO0O0.setExtraInfo(map);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(final NativeAd nativeAd) {
        this.configInfo.feedbackMaterialBean = new o00O00o0(nativeAd.getTitle(), nativeAd.getAppName());
        setTitle(nativeAd.getTitle());
        setAdSource("UBiX广告");
        setAdFrom(nativeAd.getAdSource());
        try {
            setAdType(nativeAd.getCreativeType() == 3 ? "1" : "2");
            setVideoDuration((int) nativeAd.getVideoDuration());
            setIconImageUrl(nativeAd.getAppIcon());
        } catch (Exception unused) {
            setAdType("2");
        }
        setDescriptionText(nativeAd.getDesc());
        ArrayList arrayList = new ArrayList();
        setMainImageUrl(nativeAd.getImageUrl());
        if (nativeAd.getCustomizeVideo() != null) {
            setVideoUrl(nativeAd.getCustomizeVideo().getVideoUrl());
        }
        setButtonText(nativeAd.getActionButtonText());
        if (nativeAd.getImageList() != null && !nativeAd.getImageList().isEmpty()) {
            Iterator<UBiXImage> it = nativeAd.getImageList().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getUrl());
            }
            setMainImgHeight(nativeAd.getImageList().get(0).getHeight());
            setMainImgWidth(nativeAd.getImageList().get(0).getWidth());
            if (TextUtils.isEmpty(nativeAd.getImageUrl())) {
                setMainImageUrl(nativeAd.getImageList().get(0).getUrl());
            }
        }
        setImageUrlList(arrayList);
        if (nativeAd.getImageList() != null) {
            showLog(this.OooO00o, "------setAdData getImageList size" + nativeAd.getImageList().size());
        }
        showLog(this.OooO00o, "------setAdData " + nativeAd.getTitle() + "ImageUrl: " + nativeAd.getImageUrl());
        if (nativeAd.isDownloadAd()) {
            setNativeInteractionType(1);
        }
        this.downloadAppinfo = new UMNNativeMaterial.DownloadAppinfo() { // from class: com.ubixnow.network.ubix2.UbixNativeAd.5
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppName() {
                return nativeAd.getAppName();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppPublisher() {
                return nativeAd.getAppPublisher();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public long getAppSize() {
                try {
                    Method declaredMethod = NativeAd.class.getDeclaredMethod("getAppDownloadSize", new Class[0]);
                    declaredMethod.setAccessible(true);
                    return ((Long) declaredMethod.invoke(nativeAd, new Object[0])).longValue();
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    return 0L;
                }
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppVersionName() {
                return nativeAd.getAppVersion();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getFunctionUrl() {
                try {
                    Method declaredMethod = NativeAd.class.getDeclaredMethod("getAppIntroduceLink", new Class[0]);
                    declaredMethod.setAccessible(true);
                    return (String) declaredMethod.invoke(nativeAd, new Object[0]);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    return "";
                }
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getPermissionUrl() {
                return nativeAd.getAppPermissionLink();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getPrivacyAgreementUrl() {
                return nativeAd.getAppPrivacyLink();
            }
        };
    }
}
