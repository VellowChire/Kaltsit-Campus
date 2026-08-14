package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsContentPage;
import com.kwad.sdk.api.KsCustomController;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.AdnName;
import com.kwad.sdk.api.model.SplashAdExtraData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.listener.CJVideoContentListener;
import p007cj.mobile.listener.CJVideoFlowListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class KSSDK {
    public int adType;
    public String adTypeStr;
    public String appKeyTemp;
    public int biddingErrorCode;
    public String cjPosId;
    public Context context;
    public int deduct;
    public KsDrawAd drawAd;
    public String extend;
    public KsInterstitialAd interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isLandscape;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public KsFullScreenVideoAd mFullScreenVideoAd;
    public KsRewardVideoAd mRewardVideoAd;
    public KsSplashScreenAd mSplashAd;
    public KsNativeAd nativeAd;
    public KsFeedAd nativeExpressAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public View splashView;
    public String userId;
    public View videoFlowView;
    public ViewGroup viewGroup;
    public final String plat = "ks";
    public boolean isVideoSound = true;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.KSSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (KSSDK.this.isCallBack) {
                return;
            }
            KSSDK.this.biddingErrorCode = 0;
            KSSDK.this.isCallBack = true;
            LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str + "----timeOut");
            HttpUtils.httpTaskError("ks", str, KSSDK.this.requestId, "timeOut");
            KSSDK.this.listener.onError("ks", str);
        }
    };

    /* JADX INFO: renamed from: cj.mobile.ad.KSSDK$6 */
    public class C17766 implements KsLoadManager.RewardVideoAdListener {
        public final /* synthetic */ String val$cjPosId;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ NewLoadItemListener val$itemListener;
        public final /* synthetic */ CJRewardListener val$listener;
        public final /* synthetic */ String val$posId;
        public final /* synthetic */ String val$requestId;

        public C17766(String str, String str2, NewLoadItemListener newLoadItemListener, Context context, String str3, CJRewardListener cJRewardListener) {
            this.val$posId = str;
            this.val$requestId = str2;
            this.val$itemListener = newLoadItemListener;
            this.val$context = context;
            this.val$cjPosId = str3;
            this.val$listener = cJRewardListener;
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onError(int i, String str) {
            if (KSSDK.this.isCallBack) {
                return;
            }
            KSSDK.this.isCallBack = true;
            KSSDK.this.biddingErrorCode = 0;
            HttpUtils.httpTaskError("ks", this.val$posId, this.val$requestId, Integer.valueOf(i));
            LogUtils.logV("reward", "ks-" + this.val$posId + "-" + i + "---" + str);
            NewLoadItemListener newLoadItemListener = this.val$itemListener;
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("ks", this.val$posId);
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onRewardVideoAdLoad(@Nullable List<KsRewardVideoAd> list) {
            if (KSSDK.this.isCallBack) {
                return;
            }
            KSSDK.this.isCallBack = true;
            if (list == null || list.size() <= 0) {
                return;
            }
            KSSDK.this.mRewardVideoAd = list.get(0);
            KSSDK.this.biddingErrorCode = 2;
            if (KSSDK.this.isBidding) {
                if (KSSDK.this.mRewardVideoAd.getECPM() < KSSDK.this.priceCpm) {
                    HttpUtils.httpTaskError("ks", this.val$posId, this.val$requestId, "bidding-eCpm<后台设定");
                    LogUtils.logV("reward", "ks-" + this.val$posId + "-bidding-eCpm<后台设定");
                    NewLoadItemListener newLoadItemListener = this.val$itemListener;
                    if (newLoadItemListener != null) {
                        newLoadItemListener.onError("ks", this.val$posId);
                        return;
                    }
                    return;
                }
                KSSDK kssdk = KSSDK.this;
                kssdk.priceCpm = kssdk.mRewardVideoAd.getECPM();
            }
            KSSDK kssdk2 = KSSDK.this;
            kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
            HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, this.val$posId, this.val$requestId, "", "");
            KSSDK.this.mRewardVideoAd.setRewardAdInteractionListener(new KsRewardVideoAd.RewardAdInteractionListener() { // from class: cj.mobile.ad.KSSDK.6.1
                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onAdClicked() {
                    C17766 c17766 = C17766.this;
                    HttpUtils.httpTaskClick(c17766.val$context, c17766.val$cjPosId, "ks", c17766.val$posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, C17766.this.val$requestId);
                    CJRewardListener cJRewardListener = C17766.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClick();
                    }
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onExtraRewardVerify(int i) {
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onPageDismiss() {
                    CJRewardListener cJRewardListener = C17766.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClose();
                    }
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onRewardStepVerify(int i, int i2) {
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onRewardVerify() {
                    if (!KSSDK.this.isServiceShow && KSSDK.this.userId != null && !KSSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(C17766.this.val$cjPosId + C17766.this.val$requestId + jCurrentTimeMillis + KSSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17766 c17766 = C17766.this;
                        httpUtils.httpRewardService(c17766.val$context, jCurrentTimeMillis, c17766.val$cjPosId, KSSDK.this.userId, KSSDK.this.extend, C17766.this.val$requestId, md5);
                    }
                    CJRewardListener cJRewardListener = C17766.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onReward(Utils.getMD5(C17766.this.val$requestId + Common.getSecret()));
                    }
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onRewardVerify(Map<String, Object> map) {
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onVideoPlayEnd() {
                    CJRewardListener cJRewardListener = C17766.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onVideoEnd();
                    }
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onVideoPlayError(int i, int i2) {
                    LogUtils.logV("reward", "ks" + i + "---" + i2);
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onVideoPlayStart() {
                    C17766 c17766 = C17766.this;
                    HttpUtils.httpTaskShow(c17766.val$context, c17766.val$cjPosId, "ks", c17766.val$posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, C17766.this.val$requestId, "", "", "");
                    CJRewardListener cJRewardListener = C17766.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onShow();
                        C17766.this.val$listener.onVideoStart();
                    }
                    if (!KSSDK.this.isServiceShow || KSSDK.this.userId == null || KSSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.KSSDK.6.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(C17766.this.val$cjPosId + C17766.this.val$requestId + jCurrentTimeMillis + KSSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C17766 c177662 = C17766.this;
                            httpUtils.httpRewardService(c177662.val$context, jCurrentTimeMillis, c177662.val$cjPosId, KSSDK.this.userId, KSSDK.this.extend, C17766.this.val$requestId, md5);
                        }
                    });
                }

                @Override // com.kwad.sdk.api.KsRewardVideoAd.RewardAdInteractionListener
                public void onVideoSkipToEnd(long j) {
                }
            });
            NewLoadItemListener newLoadItemListener2 = this.val$itemListener;
            if (newLoadItemListener2 != null) {
                newLoadItemListener2.onLoad("ks", this.val$posId, KSSDK.this.priceCpm);
            }
        }

        @Override // com.kwad.sdk.api.KsLoadManager.RewardVideoAdListener
        public void onRewardVideoResult(@Nullable List<KsRewardVideoAd> list) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBannerListener(final Context context, final String str, final String str2, View view, KsFeedAd ksFeedAd, final CJBannerListener cJBannerListener) {
        ksFeedAd.setAdInteractionListener(new KsFeedAd.AdInteractionListener() { // from class: cj.mobile.ad.KSSDK.10
            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str2, "ks", KSSDK.this.posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str);
                cJBannerListener.onClick();
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, str2, "ks", KSSDK.this.posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str, "", "", "");
                cJBannerListener.onShow();
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDislikeClicked() {
                if (KSSDK.this.viewGroup != null) {
                    KSSDK.this.viewGroup.removeAllViews();
                }
                cJBannerListener.onClose();
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDownloadTipsDialogDismiss() {
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDownloadTipsDialogShow() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(KsNativeAd ksNativeAd) {
        if (ksNativeAd.getAppName() == null || ksNativeAd.getAppName().equals("")) {
            this.renderAdInfo.setTitle(ksNativeAd.getProductName());
        } else {
            this.renderAdInfo.setAppName(ksNativeAd.getAppName());
            this.renderAdInfo.setTitle(ksNativeAd.getAppName());
            this.renderAdInfo.setAppAuthorName(ksNativeAd.getCorporationName());
            this.renderAdInfo.setAppVersionName(ksNativeAd.getAppVersion());
            this.renderAdInfo.setAppIconUrl(ksNativeAd.getAppIconUrl());
        }
        this.renderAdInfo.setDesc(ksNativeAd.getAdDescription());
        ArrayList arrayList = new ArrayList();
        if (ksNativeAd.getImageList() != null) {
            for (int i = 0; i < ksNativeAd.getImageList().size(); i++) {
                arrayList.add(ksNativeAd.getImageList().get(i).getImageUrl());
            }
            this.renderAdInfo.setImgListUrls(arrayList);
            if (ksNativeAd.getImageList().size() > 0) {
                this.renderAdInfo.setImgUrl(ksNativeAd.getImageList().get(0).getImageUrl());
                this.renderAdInfo.setImgWidth(ksNativeAd.getImageList().get(0).getWidth());
                this.renderAdInfo.setImgHeight(ksNativeAd.getImageList().get(0).getHeight());
            }
        }
        this.renderAdInfo.setAdIconUrl(ksNativeAd.getAdSourceLogoUrl(1));
        int materialType = ksNativeAd.getMaterialType();
        if (materialType == 2) {
            this.renderAdInfo.setAdType(1);
        } else if (materialType == 3 || materialType == 5) {
            this.renderAdInfo.setAdType(2);
        } else if (materialType == 1) {
            this.renderAdInfo.setAdType(3);
        }
        this.renderAdInfo.setButtonText(ksNativeAd.getActionDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInformationListener(final Context context, final String str, final String str2, final View view, KsFeedAd ksFeedAd, final CJNativeExpressListener cJNativeExpressListener) {
        ksFeedAd.setAdInteractionListener(new KsFeedAd.AdInteractionListener() { // from class: cj.mobile.ad.KSSDK.8
            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str2, "ks", KSSDK.this.posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str);
                cJNativeExpressListener.onClick(view);
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, str2, "ks", KSSDK.this.posId, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str, "", "", "");
                cJNativeExpressListener.onShow(view);
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDislikeClicked() {
                cJNativeExpressListener.onClose(view);
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDownloadTipsDialogDismiss() {
            }

            @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
            public void onDownloadTipsDialogShow() {
            }
        });
    }

    public void biddingFail(int i, String str) {
        KsFullScreenVideoAd ksFullScreenVideoAd;
        if (this.isBidding) {
            AdExposureFailedReason adExposureFailedReason = new AdExposureFailedReason();
            adExposureFailedReason.winEcpm = i;
            if (!str.equals("ks")) {
                adExposureFailedReason.adnType = 2;
                switch (str) {
                    case "bd":
                        adExposureFailedReason.adnName = "baidu";
                        break;
                    case "csj":
                        adExposureFailedReason.adnName = "chuanshanjia";
                        break;
                    case "gdt":
                        adExposureFailedReason.adnName = AdnName.GUANGDIANTONG;
                        break;
                    default:
                        adExposureFailedReason.adnName = "other";
                        break;
                }
            } else {
                adExposureFailedReason.adnType = 1;
            }
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                KsRewardVideoAd ksRewardVideoAd = this.mRewardVideoAd;
                if (ksRewardVideoAd != null) {
                    ksRewardVideoAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                KsSplashScreenAd ksSplashScreenAd = this.mSplashAd;
                if (ksSplashScreenAd != null) {
                    ksSplashScreenAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 == AdType.VideoFlow) {
                KsDrawAd ksDrawAd = this.drawAd;
                if (ksDrawAd != null) {
                    ksDrawAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress || i2 == AdType.Banner) {
                KsFeedAd ksFeedAd = this.nativeExpressAd;
                if (ksFeedAd != null) {
                    ksFeedAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                KsInterstitialAd ksInterstitialAd = this.interstitialAd;
                if (ksInterstitialAd != null) {
                    ksInterstitialAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 == AdType.RenderNative) {
                KsNativeAd ksNativeAd = this.nativeAd;
                if (ksNativeAd != null) {
                    ksNativeAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
                    return;
                }
                return;
            }
            if (i2 != AdType.FullScreen || (ksFullScreenVideoAd = this.mFullScreenVideoAd) == null) {
                return;
            }
            ksFullScreenVideoAd.reportAdExposureFailed(this.biddingErrorCode, adExposureFailedReason);
        }
    }

    public void biddingSuccess(int i) {
        KsFullScreenVideoAd ksFullScreenVideoAd;
        if (this.isBidding) {
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                KsRewardVideoAd ksRewardVideoAd = this.mRewardVideoAd;
                if (ksRewardVideoAd != null) {
                    ksRewardVideoAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                KsSplashScreenAd ksSplashScreenAd = this.mSplashAd;
                if (ksSplashScreenAd != null) {
                    ksSplashScreenAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                KsInterstitialAd ksInterstitialAd = this.interstitialAd;
                if (ksInterstitialAd != null) {
                    ksInterstitialAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 == AdType.VideoFlow) {
                KsDrawAd ksDrawAd = this.drawAd;
                if (ksDrawAd != null) {
                    ksDrawAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress || i2 == AdType.Banner) {
                KsFeedAd ksFeedAd = this.nativeExpressAd;
                if (ksFeedAd != null) {
                    ksFeedAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 == AdType.RenderNative) {
                KsNativeAd ksNativeAd = this.nativeAd;
                if (ksNativeAd != null) {
                    ksNativeAd.setBidEcpm(this.priceCpm, i);
                    return;
                }
                return;
            }
            if (i2 != AdType.FullScreen || (ksFullScreenVideoAd = this.mFullScreenVideoAd) == null) {
                return;
            }
            ksFullScreenVideoAd.setBidEcpm(this.priceCpm, i);
        }
    }

    public void bindMediaView(Context context, ViewGroup viewGroup, final CJMediaListener cJMediaListener) {
        View videoView = this.nativeAd.getVideoView(context, new KsAdVideoPlayConfig.Builder().videoSoundEnable(this.isVideoSound).build());
        if (videoView != null) {
            if (videoView.getParent() != null) {
                ((ViewGroup) videoView.getParent()).removeView(videoView);
            }
            viewGroup.addView(videoView);
        }
        this.nativeAd.setVideoPlayListener(new KsNativeAd.VideoPlayListener() { // from class: cj.mobile.ad.KSSDK.16
            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayComplete() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoCompleted();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayError(int i, int i2) {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoError(i + "", i2 + "");
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayPause() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoPause();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayReady() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoReady();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayResume() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoResume();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
            public void onVideoPlayStart() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStart();
                }
            }
        });
    }

    public View bindRenderView(final Context context, ViewGroup viewGroup, List<View> list, final String str, final int i, final int i2, final CJRenderListener cJRenderListener) {
        this.nativeAd.registerViewForInteraction(viewGroup, list, new KsNativeAd.AdInteractionListener() { // from class: cj.mobile.ad.KSSDK.15
            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                return false;
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onAdClicked(View view, KsNativeAd ksNativeAd) {
                HttpUtils.httpTaskClick(context, KSSDK.this.cjPosId, "ks", str, i, i2, "", KSSDK.this.requestId);
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onClick();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onAdShow(KsNativeAd ksNativeAd) {
                HttpUtils.httpTaskShow(context, KSSDK.this.cjPosId, "ks", str, i, i2, "", KSSDK.this.requestId, "", "", "");
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onShow();
                }
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onDownloadTipsDialogDismiss() {
            }

            @Override // com.kwad.sdk.api.KsNativeAd.AdInteractionListener
            public void onDownloadTipsDialogShow() {
            }
        });
        return viewGroup;
    }

    public void destroyFullScreen() {
        if (this.mFullScreenVideoAd != null) {
            this.mFullScreenVideoAd = null;
        }
    }

    public void destroyInterstitial() {
        if (this.interstitialAd != null) {
            this.interstitialAd = null;
        }
    }

    public void destroyNativeExpress() {
        if (this.nativeExpressAd != null) {
            this.nativeExpressAd = null;
        }
    }

    public void destroyRenderNative() {
    }

    public void destroyReward() {
        if (this.mRewardVideoAd != null) {
            this.mRewardVideoAd = null;
        }
    }

    public void destroySplash() {
        if (this.splashView != null) {
            this.mSplashAd = null;
            this.splashView = null;
        }
    }

    public void destroyVideoFlow() {
        if (this.drawAd != null) {
            this.drawAd = null;
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public RenderAdInfo getRenderAdInfo() {
        return this.renderAdInfo;
    }

    public KsNativeAd getRenderNativeData() {
        return this.nativeAd;
    }

    public View getVideoFlowView() {
        return this.videoFlowView;
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.KSSDK.1
            @Override // java.lang.Runnable
            public void run() {
                String appId;
                KSSDK.this.offPersonal(Common.offPersonal);
                if (context == null) {
                    LogUtils.logV("init-ks", "context==null");
                    return;
                }
                try {
                    appId = KsAdSDK.getAppId();
                } catch (Exception unused) {
                    appId = "";
                }
                if (KSSDK.this.appKeyTemp != null && !KSSDK.this.appKeyTemp.equals("")) {
                    if (appId == null || !appId.equals(KSSDK.this.appKeyTemp)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        KsAdSDK.init(context.getApplicationContext(), new SdkConfig.Builder().appId(KSSDK.this.appKeyTemp).showNotification(true).customController(new KsCustomController() { // from class: cj.mobile.ad.KSSDK.1.1
                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canReadInstalledPackages() {
                                return Common.isCanUseAppList;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canReadLocation() {
                                return !Common.privacyCompliance;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canUseMacAddress() {
                                return !Common.privacyCompliance;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canUseNetworkState() {
                                return !Common.privacyCompliance;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canUsePhoneState() {
                                return !Common.privacyCompliance;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public boolean canUseStoragePermission() {
                                return !Common.privacyCompliance;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public List<String> getInstalledPackages() {
                                if (!Common.privacyCompliance) {
                                    return null;
                                }
                                ArrayList arrayList = new ArrayList();
                                if (CJMobileAd.getAppList() != null) {
                                    for (int i = 0; i < CJMobileAd.getAppList().size(); i++) {
                                        arrayList.add(CJMobileAd.getAppList().get(i).packageName);
                                    }
                                }
                                return arrayList;
                            }

                            @Override // com.kwad.sdk.api.KsCustomController
                            public String getMacAddress() {
                                return "";
                            }
                        }).build());
                        KsAdSDK.start();
                        Common.isInitSuccessKS = 1;
                        LogUtils.logV("init-ks", "version-" + KsAdSDK.getSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return;
                    }
                    return;
                }
                String str2 = str;
                if (str2 == null || str2.equals("")) {
                    return;
                }
                if (appId == null || !appId.equals(str)) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    KsAdSDK.init(context.getApplicationContext(), new SdkConfig.Builder().appId(str).showNotification(true).customController(new KsCustomController() { // from class: cj.mobile.ad.KSSDK.1.2
                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canReadInstalledPackages() {
                            return Common.isCanUseAppList;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canReadLocation() {
                            return !Common.privacyCompliance;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canUseMacAddress() {
                            return !Common.privacyCompliance;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canUseNetworkState() {
                            return !Common.privacyCompliance;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canUsePhoneState() {
                            return !Common.privacyCompliance;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public boolean canUseStoragePermission() {
                            return !Common.privacyCompliance;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public List<String> getInstalledPackages() {
                            if (!Common.privacyCompliance) {
                                return null;
                            }
                            ArrayList arrayList = new ArrayList();
                            if (CJMobileAd.getAppList() != null) {
                                for (int i = 0; i < CJMobileAd.getAppList().size(); i++) {
                                    arrayList.add(CJMobileAd.getAppList().get(i).packageName);
                                }
                            }
                            return arrayList;
                        }

                        @Override // com.kwad.sdk.api.KsCustomController
                        public String getMacAddress() {
                            return "";
                        }
                    }).build());
                    KsAdSDK.start();
                    Common.KsAppKey = str;
                    Common.isInitSuccessKS = 1;
                    LogUtils.logV("init-ks", "version-" + KsAdSDK.getSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis2));
                }
            }
        });
    }

    public void loadBanner(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str3;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str3);
        HttpUtils.httpTaskRequest("ks", str3, str2);
        if (context == null) {
            HttpUtils.httpTaskError("ks", str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "ks-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("ks", str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        KsScene.Builder builder = new KsScene.Builder(Long.valueOf(str3).longValue());
        if (i != 0) {
            builder.width(i);
        }
        if (i2 != 0) {
            builder.height(i2);
        }
        KsAdSDK.getLoadManager().loadConfigFeedAd(builder.adNum(1).build(), new KsLoadManager.FeedAdListener() { // from class: cj.mobile.ad.KSSDK.9
            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onError(int i3, String str5) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                HttpUtils.httpTaskError("ks", str3, str2, Integer.valueOf(i3));
                LogUtils.logV(KSSDK.this.adTypeStr, "ks" + i3 + "---" + str5);
                newLoadItemListener.onError("ks", str3);
            }

            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onFeedAdLoad(@Nullable List<KsFeedAd> list) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                if (list == null || list.size() == 0) {
                    LogUtils.logV(KSSDK.this.adTypeStr, "ks---list.size()=0");
                    newLoadItemListener.onError("ks", str3);
                    return;
                }
                KSSDK.this.nativeExpressAd = list.get(0);
                if (KSSDK.this.isBidding) {
                    if (KSSDK.this.nativeExpressAd.getECPM() < KSSDK.this.priceCpm) {
                        HttpUtils.httpTaskError("ks", str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("ks", str3);
                            return;
                        }
                        return;
                    }
                    KSSDK kssdk = KSSDK.this;
                    kssdk.priceCpm = kssdk.nativeExpressAd.getECPM();
                }
                KSSDK kssdk2 = KSSDK.this;
                kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str3, str2, "", "");
                KSSDK kssdk3 = KSSDK.this;
                kssdk3.nativeExpressView = kssdk3.nativeExpressAd.getFeedView(context.getApplicationContext());
                KSSDK.this.nativeExpressView.setTag("0");
                KSSDK kssdk4 = KSSDK.this;
                kssdk4.setBannerListener(context, str2, str, kssdk4.nativeExpressView, KSSDK.this.nativeExpressAd, cJBannerListener);
                newLoadItemListener.onLoad("ks", str3, KSSDK.this.priceCpm);
            }
        });
    }

    public void loadFull(final Activity activity, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        init(activity, Common.KsAppKey);
        this.isLandscape = activity.getRequestedOrientation() == 0;
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.context = activity;
        this.adType = AdType.FullScreen;
        this.posId = str2;
        this.adTypeStr = "fullScreen";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str2);
        HttpUtils.httpTaskRequest("ks", str2, str);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            KsAdSDK.getLoadManager().loadFullScreenVideoAd(new KsScene.Builder(Long.valueOf(str2).longValue()).build(), new KsLoadManager.FullScreenVideoAdListener() { // from class: cj.mobile.ad.KSSDK.5
                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public void onError(int i, String str5) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("ks", str2, str, Integer.valueOf(i));
                    LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str2 + "-" + i + "---" + str5);
                    newLoadItemListener.onError("ks", str2);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public void onFullScreenVideoAdLoad(@Nullable List<KsFullScreenVideoAd> list) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str2 + "---list.size()=0");
                        newLoadItemListener.onError("ks", str2);
                        return;
                    }
                    KSSDK.this.mFullScreenVideoAd = list.get(0);
                    KSSDK.this.mFullScreenVideoAd.setFullScreenVideoAdInteractionListener(new KsFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: cj.mobile.ad.KSSDK.5.1
                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onAdClicked() {
                            C17755 c17755 = C17755.this;
                            HttpUtils.httpTaskClick(activity, str3, "ks", str2, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str);
                            cJFullListener.onClick();
                        }

                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onPageDismiss() {
                            cJFullListener.onClose();
                        }

                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onSkippedVideo() {
                        }

                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onVideoPlayEnd() {
                            cJFullListener.onVideoEnd();
                        }

                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onVideoPlayError(int i, int i2) {
                            LogUtils.logV(KSSDK.this.adTypeStr, "ks" + i + "---" + i2);
                            C17755 c17755 = C17755.this;
                            newLoadItemListener.onError("ks", str2);
                        }

                        @Override // com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                        public void onVideoPlayStart() {
                            C17755 c17755 = C17755.this;
                            HttpUtils.httpTaskShow(activity, str3, "ks", str2, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str, "", "", "");
                            cJFullListener.onShow();
                            cJFullListener.onVideoStart();
                        }
                    });
                    if (KSSDK.this.isBidding) {
                        if (KSSDK.this.mFullScreenVideoAd.getECPM() < KSSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("ks", str2, str, "bidding-eCpm<后台设定");
                            LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str2 + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError("ks", str2);
                            return;
                        }
                        KSSDK kssdk = KSSDK.this;
                        kssdk.priceCpm = kssdk.mFullScreenVideoAd.getECPM();
                    }
                    KSSDK kssdk2 = KSSDK.this;
                    kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str2, str, "", "");
                    newLoadItemListener.onLoad("ks", str2, KSSDK.this.priceCpm);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FullScreenVideoAdListener
                public void onFullScreenVideoResult(@Nullable List<KsFullScreenVideoAd> list) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError("ks", str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "ks-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("ks", str2);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.posId = str3;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str3);
        HttpUtils.httpTaskRequest("ks", str3, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            KsAdSDK.getLoadManager().loadInterstitialAd(new KsScene.Builder(Long.valueOf(str3).longValue()).adNum(1).build(), new KsLoadManager.InterstitialAdListener() { // from class: cj.mobile.ad.KSSDK.4
                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public void onError(int i, String str5) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError("ks", str3, str2, Integer.valueOf(i));
                    LogUtils.logV("Interstitial", "ks-" + str3 + "-" + i + "---" + str5);
                    newLoadItemListener.onError("ks", str3);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public void onInterstitialAdLoad(@Nullable List<KsInterstitialAd> list) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "---list.size()=0");
                        newLoadItemListener.onError("ks", str3);
                        return;
                    }
                    KSSDK.this.interstitialAd = list.get(0);
                    if (KSSDK.this.isBidding) {
                        if (KSSDK.this.interstitialAd.getECPM() < KSSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("ks", str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError("ks", str3);
                            return;
                        }
                        KSSDK kssdk = KSSDK.this;
                        kssdk.priceCpm = kssdk.interstitialAd.getECPM();
                    }
                    KSSDK.this.interstitialAd.setAdInteractionListener(new KsInterstitialAd.AdInteractionListener() { // from class: cj.mobile.ad.KSSDK.4.1
                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdClicked() {
                            C17744 c17744 = C17744.this;
                            HttpUtils.httpTaskClick(context, str, "ks", str3, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2);
                            cJInterstitialListener.onClick();
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdClosed() {
                            cJInterstitialListener.onClose();
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdShow() {
                            C17744 c17744 = C17744.this;
                            HttpUtils.httpTaskShow(context, str, "ks", str3, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2, "", "", "");
                            cJInterstitialListener.onShow();
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onPageDismiss() {
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onSkippedAd() {
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayEnd() {
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayError(int i, int i2) {
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayStart() {
                        }
                    });
                    KSSDK kssdk2 = KSSDK.this;
                    kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str3, str2, "", "");
                    newLoadItemListener.onLoad("ks", str3, KSSDK.this.priceCpm);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public void onRequestResult(int i) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError("ks", str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "ks-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("ks", str3);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, int i3, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str3;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str3);
        HttpUtils.httpTaskRequest("ks", str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError("ks", str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "ks-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("ks", str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        KsScene.Builder builder = new KsScene.Builder(Long.valueOf(str3).longValue());
        if (i != 0) {
            builder.width(i);
        }
        if (i2 != 0) {
            builder.height(i2);
        }
        KsAdSDK.getLoadManager().loadConfigFeedAd(builder.adNum(1).build(), new KsLoadManager.FeedAdListener() { // from class: cj.mobile.ad.KSSDK.7
            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onError(int i4, String str5) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                HttpUtils.httpTaskError("ks", str3, str2, Integer.valueOf(i4));
                LogUtils.logV(KSSDK.this.adTypeStr, "ks" + i4 + "---" + str5);
                newLoadItemListener.onError("ks", str3);
            }

            @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
            public void onFeedAdLoad(@Nullable List<KsFeedAd> list) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                if (list == null || list.size() == 0) {
                    LogUtils.logV(KSSDK.this.adTypeStr, "ks---list.size()=0");
                    newLoadItemListener.onError("ks", str3);
                    return;
                }
                KSSDK.this.nativeExpressAd = list.get(0);
                if (KSSDK.this.isBidding) {
                    if (KSSDK.this.nativeExpressAd.getECPM() < KSSDK.this.priceCpm) {
                        HttpUtils.httpTaskError("ks", str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("ks", str3);
                            return;
                        }
                        return;
                    }
                    KSSDK kssdk = KSSDK.this;
                    kssdk.priceCpm = kssdk.nativeExpressAd.getECPM();
                }
                KSSDK kssdk2 = KSSDK.this;
                kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str3, str2, "", "");
                KSSDK kssdk3 = KSSDK.this;
                kssdk3.nativeExpressView = kssdk3.nativeExpressAd.getFeedView(context.getApplicationContext());
                KSSDK.this.nativeExpressView.setTag("0");
                KSSDK kssdk4 = KSSDK.this;
                kssdk4.setInformationListener(context, str2, str, kssdk4.nativeExpressView, KSSDK.this.nativeExpressAd, cJNativeExpressListener);
                newLoadItemListener.onLoad("ks", str3, KSSDK.this.priceCpm);
            }
        });
    }

    public void loadRenderNative(Context context, final String str, final String str2, String str3, CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.posId = str2;
        this.requestId = str;
        this.context = context;
        this.adType = AdType.RenderNative;
        this.adTypeStr = "renderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str2);
        HttpUtils.httpTaskRequest("ks", str2, str);
        if (context != null) {
            this.isCallBack = false;
            KsScene ksSceneBuild = new KsScene.Builder(Long.valueOf(str2).longValue()).build();
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            KsAdSDK.getLoadManager().loadNativeAd(ksSceneBuild, new KsLoadManager.NativeAdListener() { // from class: cj.mobile.ad.KSSDK.14
                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public void onError(int i, String str5) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    KSSDK.this.biddingErrorCode = 0;
                    HttpUtils.httpTaskError("ks", str2, str, Integer.valueOf(i));
                    LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str2 + "-" + i + "---" + str5);
                    newLoadItemListener.onError("ks", str2);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public void onNativeAdLoad(@Nullable List<KsNativeAd> list) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError("ks", str2, str, "size=0");
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks---size=0");
                        newLoadItemListener.onError("ks", str2);
                        return;
                    }
                    KSSDK.this.nativeAd = list.get(0);
                    if (KSSDK.this.nativeAd.getMaterialType() != 2 && KSSDK.this.nativeAd.getMaterialType() != 3 && KSSDK.this.nativeAd.getMaterialType() != 1 && KSSDK.this.nativeAd.getMaterialType() != 5) {
                        HttpUtils.httpTaskError("ks", str2, str, "unknown-type");
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks---unknown-type");
                        newLoadItemListener.onError("ks", str2);
                        return;
                    }
                    if (KSSDK.this.isBidding) {
                        if (KSSDK.this.nativeAd.getECPM() < KSSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("ks", str2, str, "bidding-eCpm<后台设定");
                            LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError("ks", str2);
                                return;
                            }
                            return;
                        }
                        KSSDK kssdk = KSSDK.this;
                        kssdk.priceCpm = kssdk.nativeAd.getECPM();
                    }
                    KSSDK kssdk2 = KSSDK.this;
                    kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str2, str, "", "");
                    KSSDK kssdk3 = KSSDK.this;
                    kssdk3.setBean(kssdk3.nativeAd);
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad("ks", str2, KSSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError("ks", str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "ks-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("ks", str2);
        }
    }

    public void loadReward(Context context, String str, String str2, String str3, CJRewardListener cJRewardListener, NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.posId = str2;
        this.requestId = str;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, "ks-" + str2);
        HttpUtils.httpTaskRequest("ks", str2, str);
        if (context != null) {
            this.isCallBack = false;
            KsScene ksSceneBuild = new KsScene.Builder(Long.valueOf(str2).longValue()).build();
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            KsAdSDK.getLoadManager().loadRewardVideoAd(ksSceneBuild, new C17766(str2, str, newLoadItemListener, context, str3, cJRewardListener));
            return;
        }
        HttpUtils.httpTaskError("ks", str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "ks-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("ks", str2);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        init(context, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.posId = str3;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "ks-" + str3);
        HttpUtils.httpTaskRequest("ks", str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError("ks", str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "ks-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("ks", str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        KsScene.Builder builder = new KsScene.Builder(Long.valueOf(str3).longValue());
        if (!Common.isOpenShake) {
            SplashAdExtraData splashAdExtraData = new SplashAdExtraData();
            splashAdExtraData.setDisableShakeStatus(true);
            splashAdExtraData.setDisableRotateStatus(true);
            builder.setSplashExtraData(splashAdExtraData);
        }
        KsAdSDK.getLoadManager().loadSplashScreenAd(builder.build(), new KsLoadManager.SplashScreenAdListener() { // from class: cj.mobile.ad.KSSDK.3
            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onError(int i, String str5) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                HttpUtils.httpTaskError("ks", str3, str2, Integer.valueOf(i));
                LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "-" + i + "---" + str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError("ks", str3);
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onRequestResult(int i) {
            }

            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onSplashScreenAdLoad(@Nullable KsSplashScreenAd ksSplashScreenAd) {
                if (KSSDK.this.isCallBack) {
                    return;
                }
                KSSDK.this.isCallBack = true;
                if (KSSDK.this.isBidding) {
                    if (ksSplashScreenAd.getECPM() < KSSDK.this.priceCpm) {
                        HttpUtils.httpTaskError("ks", str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(KSSDK.this.adTypeStr, "ks-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("ks", str3);
                            return;
                        }
                        return;
                    }
                    KSSDK.this.priceCpm = ksSplashScreenAd.getECPM();
                }
                KSSDK.this.mSplashAd = ksSplashScreenAd;
                KSSDK kssdk = KSSDK.this;
                kssdk.priceCpm = (int) (((double) kssdk.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str3, str2, "", "");
                KSSDK.this.splashView = ksSplashScreenAd.getView(context.getApplicationContext(), new KsSplashScreenAd.SplashScreenAdInteractionListener() { // from class: cj.mobile.ad.KSSDK.3.1
                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onAdClicked() {
                        C17733 c17733 = C17733.this;
                        HttpUtils.httpTaskClick(context, str, "ks", str3, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2);
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onClick();
                        }
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onAdShowEnd() {
                        cJSplashListener.onClose();
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onAdShowError(int i, String str5) {
                        LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "ks-" + str3 + "-" + i + "---" + str5);
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onError("ks" + i, str5);
                        }
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onAdShowStart() {
                        C17733 c17733 = C17733.this;
                        HttpUtils.httpTaskShow(context, str, "ks", str3, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2, "", "", "");
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onShow();
                        }
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onDownloadTipsDialogCancel() {
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onDownloadTipsDialogDismiss() {
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onDownloadTipsDialogShow() {
                    }

                    @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                    public void onSkippedAd() {
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onClose();
                        }
                    }
                });
                newLoadItemListener.onLoad("ks", str3, KSSDK.this.priceCpm);
            }
        });
    }

    public void loadVideoContent(final Activity activity, String str, final CJVideoContentListener cJVideoContentListener) {
        init(activity, Common.KsAppKey);
        this.posId = str;
        KsContentPage ksContentPageLoadContentPage = KsAdSDK.getLoadManager().loadContentPage(new KsScene.Builder(Long.valueOf(str).longValue()).build());
        ksContentPageLoadContentPage.setAddSubEnable(true);
        ksContentPageLoadContentPage.setPageListener(new KsContentPage.PageListener() { // from class: cj.mobile.ad.KSSDK.11
            public void onPageEnter(KsContentPage.ContentItem contentItem) {
            }

            public void onPageLeave(KsContentPage.ContentItem contentItem) {
            }

            public void onPagePause(KsContentPage.ContentItem contentItem) {
            }

            public void onPageResume(KsContentPage.ContentItem contentItem) {
                KSSDK.this.init(activity, Common.KsAppKey);
            }
        });
        ksContentPageLoadContentPage.setVideoListener(new KsContentPage.VideoListener() { // from class: cj.mobile.ad.KSSDK.12
            public void onVideoPlayCompleted(KsContentPage.ContentItem contentItem) {
                cJVideoContentListener.endVideo(contentItem);
            }

            public void onVideoPlayError(KsContentPage.ContentItem contentItem, int i, int i2) {
            }

            public void onVideoPlayPaused(KsContentPage.ContentItem contentItem) {
                cJVideoContentListener.pauseVideo(contentItem);
            }

            public void onVideoPlayResume(KsContentPage.ContentItem contentItem) {
                cJVideoContentListener.resumeVideo(contentItem);
            }

            public void onVideoPlayStart(KsContentPage.ContentItem contentItem) {
                KSSDK.this.init(activity, Common.KsAppKey);
                cJVideoContentListener.startVideo(contentItem);
            }
        });
        cJVideoContentListener.onLoad(ksContentPageLoadContentPage.getFragment());
    }

    public void loadVideoFlow(final Activity activity, final String str, final String str2, final String str3, final CJVideoFlowListener cJVideoFlowListener, final NewLoadItemListener newLoadItemListener) {
        init(activity, Common.KsAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.posId = str;
        this.requestId = str2;
        this.context = activity;
        this.adType = AdType.VideoFlow;
        this.adTypeStr = "videoFlow";
        String str4 = "videoFlow-load";
        if (this.isBidding) {
            str4 = "videoFlow-load-bidding";
        }
        LogUtils.logV(str4, "ks-" + str);
        HttpUtils.httpTaskRequest("ks", str, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            KsScene ksSceneBuild = new KsScene.Builder(Long.valueOf(str).longValue()).adNum(1).build();
            HttpUtils.httpTaskRequest("ks", str, str2);
            KsAdSDK.getLoadManager().loadDrawAd(ksSceneBuild, new KsLoadManager.DrawAdListener() { // from class: cj.mobile.ad.KSSDK.13
                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public void onDrawAdLoad(@Nullable List<KsDrawAd> list) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError("ks", str, str2, "size=0");
                        LogUtils.logV("VideoFlow", "ks---size=0");
                        newLoadItemListener.onError("ks", str);
                        return;
                    }
                    KSSDK.this.drawAd = list.get(0);
                    if (KSSDK.this.isBidding) {
                        if (KSSDK.this.drawAd.getECPM() < KSSDK.this.priceCpm) {
                            HttpUtils.httpTaskError("ks", str, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV("reward", "ks-" + str + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError("ks", str);
                                return;
                            }
                            return;
                        }
                        KSSDK kssdk = KSSDK.this;
                        kssdk.priceCpm = kssdk.drawAd.getECPM();
                    }
                    KSSDK kssdk2 = KSSDK.this;
                    kssdk2.priceCpm = (int) (((double) kssdk2.priceCpm) * (((double) (10000 - KSSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("ks", KSSDK.this.priceCpm, KSSDK.this.deduct, str, str2, "", "");
                    KSSDK.this.drawAd.setAdInteractionListener(new KsDrawAd.AdInteractionListener() { // from class: cj.mobile.ad.KSSDK.13.1
                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onAdClicked() {
                            C176813 c176813 = C176813.this;
                            HttpUtils.httpTaskClick(activity, str3, "ks", str, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2);
                            C176813 c1768132 = C176813.this;
                            cJVideoFlowListener.onClick(KSSDK.this.drawAd.getDrawView(activity));
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onAdShow() {
                            C176813 c176813 = C176813.this;
                            HttpUtils.httpTaskShow(activity, str3, "ks", str, KSSDK.this.priceCpm, KSSDK.this.deduct, KSSDK.this.userId, str2, "", "", "");
                            C176813 c1768132 = C176813.this;
                            cJVideoFlowListener.onShow(KSSDK.this.drawAd.getDrawView(activity));
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onVideoPlayEnd() {
                            C176813 c176813 = C176813.this;
                            cJVideoFlowListener.onVideoCompleted(KSSDK.this.drawAd.getDrawView(activity));
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onVideoPlayError() {
                            LogUtils.logV("VideoFlow", "ks视频播放错误");
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onVideoPlayPause() {
                            C176813 c176813 = C176813.this;
                            cJVideoFlowListener.onVideoPaused(KSSDK.this.drawAd.getDrawView(activity));
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onVideoPlayResume() {
                            C176813 c176813 = C176813.this;
                            cJVideoFlowListener.onVideoResume(KSSDK.this.drawAd.getDrawView(activity));
                        }

                        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
                        public void onVideoPlayStart() {
                            C176813 c176813 = C176813.this;
                            cJVideoFlowListener.onVideoStart(KSSDK.this.drawAd.getDrawView(activity));
                        }
                    });
                    KSSDK kssdk3 = KSSDK.this;
                    kssdk3.videoFlowView = kssdk3.drawAd.getDrawView(activity.getApplicationContext());
                    newLoadItemListener.onLoad("ks", str, KSSDK.this.priceCpm);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.DrawAdListener
                public void onError(int i, String str5) {
                    if (KSSDK.this.isCallBack) {
                        return;
                    }
                    KSSDK.this.isCallBack = true;
                    KSSDK.this.biddingErrorCode = 0;
                    HttpUtils.httpTaskError("ks", str, str2, Integer.valueOf(i));
                    LogUtils.logV("VideoFlow", "ks-" + str + "-" + i + "---" + str5);
                    newLoadItemListener.onError("ks", str);
                }
            });
            return;
        }
        HttpUtils.httpTaskError("ks", str, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "ks-" + str + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("ks", str);
        }
    }

    public void offPersonal(boolean z) {
        KsAdSDK.setPersonalRecommend(!z);
    }

    public KSSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public KSSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public KSSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public KSSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public KSSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public KSSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public KSSDK settAppKeyTemp(String str) {
        this.appKeyTemp = str;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        this.viewGroup = viewGroup;
        View view = this.nativeExpressView;
        if (view != null) {
            viewGroup.addView(view);
        }
    }

    public void showFullAd(Activity activity) {
        KsFullScreenVideoAd ksFullScreenVideoAd = this.mFullScreenVideoAd;
        if (ksFullScreenVideoAd != null) {
            ksFullScreenVideoAd.showFullScreenVideoAd(activity, new KsVideoPlayConfig.Builder().build());
        }
    }

    public void showInterstitial(Activity activity) {
        if (this.interstitialAd != null) {
            this.interstitialAd.showInterstitialAd(activity, new KsVideoPlayConfig.Builder().videoSoundEnable(this.isVideoSound).build());
        }
    }

    public void showRewardAd(Activity activity) {
        this.isLandscape = activity.getRequestedOrientation() == 0;
        KsRewardVideoAd ksRewardVideoAd = this.mRewardVideoAd;
        if (ksRewardVideoAd != null) {
            ksRewardVideoAd.showRewardVideoAd(activity, new KsVideoPlayConfig.Builder().videoSoundEnable(this.isVideoSound).showLandscape(this.isLandscape).build());
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        if (this.splashView != null) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            if (this.splashView.getParent() != null) {
                ((ViewGroup) this.splashView.getParent()).removeView(this.splashView);
            }
            viewGroup.removeAllViews();
            viewGroup.addView(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            frameLayout.addView(this.splashView);
        }
    }
}
