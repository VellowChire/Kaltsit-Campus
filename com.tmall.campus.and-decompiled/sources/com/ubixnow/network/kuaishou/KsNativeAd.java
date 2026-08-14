package com.ubixnow.network.kuaishou;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsApkDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.NativeAdExtraData;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KsNativeAd extends UMNCustomNativeAd {
    public final String OooO00o;
    public View OooO0O0;
    public String OooO0OO;
    public WeakReference<Context> OooO0Oo;
    public KsScene OooO0o;
    public com.kwad.sdk.api.KsNativeAd OooO0o0;
    private AdExposureFailedReason OooO0oO;
    private String OooO0oo;

    public KsNativeAd(Context context, String str, String str2, o000O0o o000o0o, o0OOOO00 o0oooo00) {
        String str3 = InternalFrame.f52494ID + KsNativeAd.class.getSimpleName();
        this.OooO00o = str3;
        this.OooO0OO = "0";
        this.OooO0Oo = new WeakReference<>(context);
        this.OooO0oo = str;
        showLog(str3, "slotId: " + str);
        KsScene.Builder builderAdNum = new KsScene.Builder(KsInitManager.getKSLongValue(str)).adNum(1);
        if (!TextUtils.isEmpty(str2)) {
            builderAdNum.setBidResponseV2(str2);
        }
        try {
            NativeAdExtraData nativeAdExtraData = new NativeAdExtraData();
            nativeAdExtraData.setShowLiveStatus(o000o0o.Oooo);
            nativeAdExtraData.setShowLiveStyle(o000o0o.OoooO00);
            builderAdNum.setNativeAdExtraData(nativeAdExtraData);
        } catch (Exception e) {
            e.printStackTrace();
        }
        o0OOOO00.OooO00o oooO00o = o0oooo00.OooOOoo;
        if (oooO00o != null && oooO00o.OooO0OO) {
            NativeAdExtraData nativeAdExtraData2 = new NativeAdExtraData();
            nativeAdExtraData2.setEnableShake(true);
            builderAdNum.setNativeAdExtraData(nativeAdExtraData2);
        }
        this.OooO0o = builderAdNum.build();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            this.OooO0O0 = this.OooO0o0.getVideoView(BaseUtils.getContext(), new KsAdVideoPlayConfig.Builder().videoSoundEnable(!((this.configInfo.getBaseAdConfig() == null || this.configInfo.getBaseAdConfig().OooOOOO == null) ? false : this.configInfo.getBaseAdConfig().OooOOOO.Oooo0OO)).build());
            String str = this.OooO00o;
            StringBuilder sb = new StringBuilder();
            sb.append("-----getAdMediaView ");
            sb.append(this.OooO0O0 != null);
            showLog(str, sb.toString());
            return this.OooO0O0;
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public View getShakeView(View view) {
        return getNativeShakeView(BaseUtils.getContext());
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return false;
    }

    public void loadAd(final String str, final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        this.loadListener = o000o00;
        this.configInfo = o0oooo0;
        KsAdSDK.getLoadManager().loadNativeAd(this.OooO0o, new KsLoadManager.NativeAdListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.1
            @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
            public void onError(int i, String str2) {
                KsNativeAd ksNativeAd = KsNativeAd.this;
                ksNativeAd.showLog(ksNativeAd.OooO00o, "native onError code:" + i + ",msg:" + str2);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str2).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
            public void onNativeAdLoad(List<com.kwad.sdk.api.KsNativeAd> list) {
                KsNativeAd ksNativeAd = KsNativeAd.this;
                ksNativeAd.showLog(ksNativeAd.OooO00o, "onNativeAdLoad hashCode " + KsNativeAd.this.configInfo.hashCode());
                if (list == null || list.size() == 0) {
                    o000O00 o000o002 = o000o00;
                    if (o000o002 != null) {
                        o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg).setInfo((Object) o0oooo0));
                        return;
                    }
                    return;
                }
                KsNativeAd.this.OooO0o0 = list.get(0);
                o0oooo0.devMaterialInfo = KsUtils.getNativeInfo(KsNativeAd.this.OooO0o0);
                if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "price:" + KsNativeAd.this.OooO0o0.getECPM());
                    o0oooo0.setBiddingEcpm(KsNativeAd.this.OooO0o0.getECPM());
                }
                KsNativeAd.this.OooO00o();
                ArrayList arrayList = new ArrayList();
                arrayList.add(KsNativeAd.this);
                o0oooo0.OooO00o = arrayList;
                KsNativeAd ksNativeAd3 = KsNativeAd.this;
                ksNativeAd3.loadCallback("1".equals(ksNativeAd3.OooO0OO), str, 3, o0oooo0);
            }
        });
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyClick() {
        try {
            KsBiddingUtils.notifyClick(this.OooO0oo, this.OooO0oO, this.OooO0o0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
        try {
            this.OooO0oO = KsBiddingUtils.notifyLoss(this.OooO0oo, o00o00, this.OooO0o0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyShow() {
        try {
            KsBiddingUtils.notifyShow(this.OooO0oo, this.OooO0oO, this.OooO0o0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
        try {
            KsBiddingUtils.notifyWin(o00o00, this.OooO0o0);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void pauseVideo() {
        try {
            showLog(this.OooO00o, "pauseVideo");
            com.kwad.sdk.api.KsNativeAd ksNativeAd = this.OooO0o0;
            if (ksNativeAd != null) {
                ksNativeAd.pauseVideo();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        Activity activity;
        if (viewGroup == null || viewGroup.getContext() == null || !(viewGroup.getContext() instanceof Activity)) {
            WeakReference<Context> weakReference = this.OooO0Oo;
            activity = (weakReference == null || weakReference.get() == null || !(this.OooO0Oo.get() instanceof Activity)) ? null : (Activity) this.OooO0Oo.get();
        } else {
            activity = (Activity) viewGroup.getContext();
        }
        if (uMNNativeExtraInfo.getClickViewList() != null && activity != null) {
            this.OooO0o0.registerViewForInteraction(activity, viewGroup, uMNNativeExtraInfo.getClickViewList(), new KsNativeAd.AdInteractionListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.2
                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                    return false;
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onAdClicked(View view, com.kwad.sdk.api.KsNativeAd ksNativeAd) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onAdClicked");
                    KsNativeAd.this.notifyAdClicked();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onAdShow(com.kwad.sdk.api.KsNativeAd ksNativeAd) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onAdShow");
                    KsNativeAd.this.notifyAdExposure();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onDownloadTipsDialogDismiss() {
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onDownloadTipsDialogShow() {
                }
            });
            this.OooO0o0.setVideoPlayListener(new KsNativeAd.VideoPlayListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.3
                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayComplete() {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayComplete");
                    KsNativeAd.this.notifyAdVideoEnd();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayError(int i, int i2) {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayError");
                    KsNativeAd.this.notifyAdVideoError();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayPause() {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayPause");
                }

                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayReady() {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayReady");
                }

                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayResume() {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayResume");
                }

                @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
                public void onVideoPlayStart() {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "onVideoPlayStart");
                    KsNativeAd.this.notifyAdVideoStart();
                }
            });
        } else if (uMNNativeExtraInfo.getClickViewList() != null) {
            this.OooO0o0.registerViewForInteraction(viewGroup, uMNNativeExtraInfo.getClickViewList(), new KsNativeAd.AdInteractionListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.4
                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                    return false;
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onAdClicked(View view, com.kwad.sdk.api.KsNativeAd ksNativeAd) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onAdClicked");
                    KsNativeAd.this.notifyAdClicked();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onAdShow(com.kwad.sdk.api.KsNativeAd ksNativeAd) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onAdShow");
                    KsNativeAd.this.notifyAdExposure();
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onDownloadTipsDialogDismiss() {
                }

                @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
                public void onDownloadTipsDialogShow() {
                }
            });
        } else {
            showLog(this.OooO00o, "clickView is null");
        }
        String str = this.OooO00o;
        StringBuilder sb = new StringBuilder();
        sb.append("ksNativeAd is null");
        sb.append(this.OooO0o0 != null);
        showLog(str, sb.toString());
        com.kwad.sdk.api.KsNativeAd ksNativeAd = this.OooO0o0;
        if (ksNativeAd != null) {
            ksNativeAd.setDownloadListener(new KsApkDownloadListener() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.5
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onDownloadFailed() {
                    KsNativeAd.this.apkDownloadFailed();
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onDownloadFinished() {
                    KsNativeAd.this.apkDownloadFinished();
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onDownloadStarted() {
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onIdle() {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onIdle");
                    KsNativeAd.this.apkDownloadIdle();
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onInstalled() {
                    KsNativeAd.this.apkInstall();
                }

                @Override // com.kwad.sdk.api.KsApkDownloadListener
                public void onPaused(int i) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "onPaused");
                    KsNativeAd.this.apkDownloadPaused(i);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public void onProgressUpdate(int i) {
                    KsNativeAd ksNativeAd2 = KsNativeAd.this;
                    ksNativeAd2.showLog(ksNativeAd2.OooO00o, "----onProgressUpdate " + i);
                    KsNativeAd.this.apkDownloadProgressUpdate(i);
                }
            });
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void startVideo() {
        try {
            showLog(this.OooO00o, "startVideo");
            com.kwad.sdk.api.KsNativeAd ksNativeAd = this.OooO0o0;
            if (ksNativeAd != null) {
                ksNativeAd.startVideo();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void stopVideo() {
        try {
            showLog(this.OooO00o, "stopVideo");
            com.kwad.sdk.api.KsNativeAd ksNativeAd = this.OooO0o0;
            if (ksNativeAd != null) {
                ksNativeAd.stopVideo();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o() {
        if (!TextUtils.isEmpty(this.OooO0o0.getAppName())) {
            this.configInfo.feedbackMaterialBean = new o00O00o0(this.OooO0o0.getAdDescription(), this.OooO0o0.getAppName());
        } else {
            this.configInfo.feedbackMaterialBean = new o00O00o0(this.OooO0o0.getAdDescription(), this.OooO0o0.getProductName());
        }
        setTitle(this.OooO0o0.getAppName());
        setAdSource("快手广告");
        setIconImageUrl(this.OooO0o0.getAppIconUrl());
        setAdFrom(this.OooO0o0.getAdSource());
        if (this.OooO0o0.getMaterialType() != 1 && this.OooO0o0.getMaterialType() != 8) {
            this.OooO0OO = "2";
        } else {
            this.OooO0OO = "1";
        }
        setAdType(this.OooO0OO);
        setStarRating(Double.valueOf(this.OooO0o0.getAppScore()));
        setVideoDuration(this.OooO0o0.getVideoDuration() * 1000);
        setDescriptionText(this.OooO0o0.getAdDescription());
        List<KsImage> imageList = this.OooO0o0.getImageList();
        ArrayList arrayList = new ArrayList();
        if (imageList != null && imageList.size() > 0) {
            Iterator<KsImage> it = imageList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getImageUrl());
            }
            setMainImageUrl((String) arrayList.get(0));
            setMainImgHeight(imageList.get(0).getHeight());
            setMainImgWidth(imageList.get(0).getWidth());
        }
        setImageUrlList(arrayList);
        setVideoUrl(this.OooO0o0.getVideoUrl());
        setVideoHeight(this.OooO0o0.getVideoHeight());
        setVideoWidth(this.OooO0o0.getVideoWidth());
        setButtonText(this.OooO0o0.getActionDescription());
        if (this.OooO0o0.getInteractionType() == 1) {
            setNativeInteractionType(1);
        }
        this.downloadAppinfo = new UMNNativeMaterial.DownloadAppinfo() { // from class: com.ubixnow.network.kuaishou.KsNativeAd.6
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppName() {
                return KsNativeAd.this.OooO0o0.getAppName();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppPublisher() {
                return KsNativeAd.this.OooO0o0.getCorporationName();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public long getAppSize() {
                return KsNativeAd.this.OooO0o0.getAppPackageSize();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getAppVersionName() {
                return KsNativeAd.this.OooO0o0.getAppVersion();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getFunctionUrl() {
                try {
                    KsNativeAd ksNativeAd = KsNativeAd.this;
                    ksNativeAd.showLog(ksNativeAd.OooO00o, "getDescriptionUrl:" + KsNativeAd.this.OooO0o0.getIntroductionInfoUrl());
                    Method declaredMethod = com.kwad.sdk.api.KsNativeAd.class.getDeclaredMethod("getIntroductionInfoUrl", new Class[0]);
                    declaredMethod.setAccessible(true);
                    return (String) declaredMethod.invoke(KsNativeAd.this.OooO0o0, new Object[0]);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    return "";
                }
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getPermissionUrl() {
                return KsNativeAd.this.OooO0o0.getPermissionInfoUrl();
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMaterial.DownloadAppinfo
            public String getPrivacyAgreementUrl() {
                return KsNativeAd.this.OooO0o0.getAppPrivacyUrl();
            }
        };
    }
}
