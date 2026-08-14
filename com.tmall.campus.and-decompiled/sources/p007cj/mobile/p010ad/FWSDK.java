package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.adsdk.lib.interf.PtgCustomController;
import p007cj.mobile.adsdk.lib.interf.PtgInteractionAd;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.PtgImageInfo;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class FWSDK {
    public int adType;
    public String adTypeStr;
    public PtgNativeExpressAd bannerAd;
    public View bannerView;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String desc;
    public String extend;
    public String imageUrl;
    public PtgInteractionAd interactionAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener loadItemListener;
    public PtgNativeExpressAd nativeExpressAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public String resId;
    public PtgRewardVideoAd rewardVideoAd;
    public PtgSplashAd splashAd;
    public String title;
    public String userId;
    public final String plat = Common.fwStr;
    public boolean isVideoSound = true;
    public String lossReason = "1002";
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.FWSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (FWSDK.this.isCallBack) {
                return;
            }
            FWSDK.this.isCallBack = true;
            FWSDK.this.lossReason = "1003";
            LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.fwStr, str, FWSDK.this.requestId, "timeOut");
            FWSDK.this.loadItemListener.onError(Common.fwStr, str);
        }
    };

    /* JADX INFO: renamed from: cj.mobile.ad.FWSDK$7 */
    public class C17287 implements PtgAdNative.RewardVideoAdListener {
        public final /* synthetic */ String val$cjPosId;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ CJRewardListener val$listener;
        public final /* synthetic */ NewLoadItemListener val$loadListener;
        public final /* synthetic */ String val$posId;
        public final /* synthetic */ String val$requestId;

        public C17287(String str, String str2, NewLoadItemListener newLoadItemListener, Context context, String str3, CJRewardListener cJRewardListener) {
            this.val$posId = str;
            this.val$requestId = str2;
            this.val$loadListener = newLoadItemListener;
            this.val$context = context;
            this.val$cjPosId = str3;
            this.val$listener = cJRewardListener;
        }

        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public void onError(AdError adError) {
            if (FWSDK.this.isCallBack) {
                return;
            }
            FWSDK.this.isCallBack = true;
            FWSDK.this.lossReason = "1005";
            HttpUtils.httpTaskError(Common.fwStr, this.val$posId, this.val$requestId, Integer.valueOf(adError.getErrorCode()));
            NewLoadItemListener newLoadItemListener = this.val$loadListener;
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.fwStr, this.val$posId);
            }
            LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + this.val$posId + "-" + adError.getErrorCode() + "-" + adError.getMessage());
        }

        @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.RewardVideoAdListener
        public void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
            List<PtgImageInfo> imageList;
            if (FWSDK.this.isCallBack) {
                return;
            }
            FWSDK.this.isCallBack = true;
            if (ptgRewardVideoAd == null) {
                HttpUtils.httpTaskError(Common.fwStr, this.val$posId, this.val$requestId, "ad=null");
                LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + this.val$posId + "-ad=null");
                NewLoadItemListener newLoadItemListener = this.val$loadListener;
                if (newLoadItemListener != null) {
                    newLoadItemListener.onError(Common.fwStr, this.val$posId);
                    return;
                }
                return;
            }
            FWSDK.this.rewardVideoAd = ptgRewardVideoAd;
            if (FWSDK.this.isBidding) {
                if (ptgRewardVideoAd.getEcpm() < FWSDK.this.priceCpm) {
                    HttpUtils.httpTaskError(Common.fwStr, this.val$posId, this.val$requestId, "bidding-eCpm<后台设定");
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + this.val$posId + "-bidding-eCpm<后台设定");
                    NewLoadItemListener newLoadItemListener2 = this.val$loadListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, this.val$posId);
                        return;
                    }
                    return;
                }
                FWSDK.this.lossReason = "1001";
                try {
                    FWSDK.this.priceCpm = (int) ptgRewardVideoAd.getEcpm();
                } catch (Exception unused) {
                    FWSDK.this.priceCpm = 0;
                }
            }
            ptgRewardVideoAd.setRewardAdInteractionListener(new PtgRewardVideoAd.RewardAdInteractionListener() { // from class: cj.mobile.ad.FWSDK.7.1
                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onAdClose() {
                    CJRewardListener cJRewardListener = C17287.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClose();
                    }
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onAdShow() {
                    C17287 c17287 = C17287.this;
                    Context context = c17287.val$context;
                    String str = c17287.val$cjPosId;
                    String str2 = c17287.val$posId;
                    int i = FWSDK.this.priceCpm;
                    int i2 = FWSDK.this.deduct;
                    String str3 = FWSDK.this.userId;
                    C17287 c172872 = C17287.this;
                    HttpUtils.httpTaskShow(context, str, Common.fwStr, str2, i, i2, str3, c172872.val$requestId, "", FWSDK.this.imageUrl, FWSDK.this.resId);
                    CJRewardListener cJRewardListener = C17287.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onShow();
                        C17287.this.val$listener.onVideoStart();
                    }
                    if (!FWSDK.this.isServiceShow || FWSDK.this.userId == null || FWSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.FWSDK.7.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(C17287.this.val$cjPosId + C17287.this.val$requestId + jCurrentTimeMillis + FWSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C17287 c172873 = C17287.this;
                            httpUtils.httpRewardService(c172873.val$context, jCurrentTimeMillis, c172873.val$cjPosId, FWSDK.this.userId, FWSDK.this.extend, C17287.this.val$requestId, md5);
                        }
                    });
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onAdVideoBarClick() {
                    C17287 c17287 = C17287.this;
                    HttpUtils.httpTaskClick(c17287.val$context, c17287.val$cjPosId, Common.fwStr, c17287.val$posId, FWSDK.this.priceCpm, FWSDK.this.deduct, FWSDK.this.userId, C17287.this.val$requestId);
                    CJRewardListener cJRewardListener = C17287.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClick();
                    }
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onRenderError(AdError adError) {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onRewardVerify(boolean z, Bundle bundle) {
                    if (!FWSDK.this.isServiceShow && FWSDK.this.userId != null && !FWSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(C17287.this.val$cjPosId + C17287.this.val$requestId + jCurrentTimeMillis + FWSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17287 c17287 = C17287.this;
                        httpUtils.httpRewardService(c17287.val$context, jCurrentTimeMillis, c17287.val$cjPosId, FWSDK.this.userId, FWSDK.this.extend, C17287.this.val$requestId, md5);
                    }
                    CJRewardListener cJRewardListener = C17287.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onReward(Utils.getMD5(C17287.this.val$requestId + Common.getSecret()));
                    }
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onSkippedVideo() {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoComplete() {
                    CJRewardListener cJRewardListener = C17287.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onVideoEnd();
                    }
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoError(int i, String str) {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoPause() {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoProgressUpdate(long j, long j2) {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoResume() {
                }

                @Override // cj.mobile.adsdk.lib.interf.PtgRewardVideoAd.RewardAdInteractionListener
                public void onVideoStart() {
                }
            });
            FWSDK fwsdk = FWSDK.this;
            fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
            if (FWSDK.this.rewardVideoAd.getAdvertData() != null && (imageList = FWSDK.this.rewardVideoAd.getAdvertData().getImageList()) != null && imageList.size() > 0) {
                FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                FWSDK fwsdk2 = FWSDK.this;
                fwsdk2.title = fwsdk2.rewardVideoAd.getAdvertData().getTitle();
                FWSDK fwsdk3 = FWSDK.this;
                fwsdk3.desc = fwsdk3.rewardVideoAd.getAdvertData().getDesc();
                FWSDK.this.resId = FWSDK.this.rewardVideoAd.getAdvertData().getAid() + "";
            }
            HttpUtils.httpTaskSuccess(Common.fwStr, FWSDK.this.priceCpm, FWSDK.this.deduct, this.val$posId, this.val$requestId, FWSDK.this.imageUrl, FWSDK.this.resId);
            NewLoadItemListener newLoadItemListener3 = this.val$loadListener;
            if (newLoadItemListener3 != null) {
                newLoadItemListener3.onLoad(Common.fwStr, this.val$posId, FWSDK.this.priceCpm);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(PtgNativeExpressAd ptgNativeExpressAd) {
        this.renderAdInfo.setTitle(ptgNativeExpressAd.getAdvertData().getTitle());
        this.renderAdInfo.setDesc(ptgNativeExpressAd.getAdvertData().getDesc());
        this.renderAdInfo.setImgHeight(ptgNativeExpressAd.getAdvertData().getHeight());
        this.renderAdInfo.setImgWidth(ptgNativeExpressAd.getAdvertData().getWidth());
        if (ptgNativeExpressAd.getAdvertData().getImageList() != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < ptgNativeExpressAd.getAdvertData().getImageList().size(); i++) {
                arrayList.add(ptgNativeExpressAd.getAdvertData().getImageList().get(i).getImageUrl());
            }
            this.renderAdInfo.setImgListUrls(arrayList);
            if (ptgNativeExpressAd.getAdvertData().getImageList().size() > 0) {
                this.renderAdInfo.setImgUrl(ptgNativeExpressAd.getAdvertData().getImageList().get(0).getImageUrl());
            }
        }
        this.renderAdInfo.setAdIconUrl(ptgNativeExpressAd.getAdvertData().getLogo());
        if (ptgNativeExpressAd.isVideo()) {
            this.renderAdInfo.setAdType(3);
        } else if (ptgNativeExpressAd.getAdvertData().getImageList() == null || ptgNativeExpressAd.getAdvertData().getImageList().size() <= 1) {
            this.renderAdInfo.setAdType(1);
        } else {
            this.renderAdInfo.setAdType(2);
        }
        if (ptgNativeExpressAd.getAdvertData().getAction() == 0) {
            this.renderAdInfo.setButtonText("下载");
        } else {
            this.renderAdInfo.setButtonText("去查看");
        }
        this.renderAdInfo.setButtonText(ptgNativeExpressAd.getAdvertData().getButtonText());
        if (ptgNativeExpressAd.getAdvertData().getApp() != null) {
            this.renderAdInfo.setAppName(ptgNativeExpressAd.getAdvertData().getApp().getName());
            this.renderAdInfo.setAppAuthorName(ptgNativeExpressAd.getAdvertData().getApp().getDevelopers());
            this.renderAdInfo.setAppVersionName(ptgNativeExpressAd.getAdvertData().getApp().getAppVersion());
            this.renderAdInfo.setAppIconUrl(ptgNativeExpressAd.getAdvertData().getApp().getIcon_url());
        }
    }

    public void biddingFail(int i) {
        PtgInteractionAd ptgInteractionAd;
        PtgSplashAd ptgSplashAd;
        AdBidLossReason adBidLossReason = new AdBidLossReason();
        adBidLossReason.setLossCode(this.lossReason);
        adBidLossReason.setWinAdnId(BiddingConst.ADN_ID.LOSE_TO_OTHER_ADN);
        adBidLossReason.setWinPrice(i);
        int i2 = this.adType;
        if (i2 == AdType.Splash && (ptgSplashAd = this.splashAd) != null) {
            ptgSplashAd.notifyBidLoss(adBidLossReason);
        } else {
            if (i2 != AdType.Interstitial || (ptgInteractionAd = this.interactionAd) == null) {
                return;
            }
            ptgInteractionAd.notifyBidLoss(adBidLossReason);
        }
    }

    public void biddingSuccess(int i, int i2) {
        PtgNativeExpressAd ptgNativeExpressAd;
        PtgNativeExpressAd ptgNativeExpressAd2;
        PtgRewardVideoAd ptgRewardVideoAd;
        PtgInteractionAd ptgInteractionAd;
        PtgSplashAd ptgSplashAd;
        int i3 = this.adType;
        if (i3 == AdType.Splash && (ptgSplashAd = this.splashAd) != null) {
            ptgSplashAd.notifyBidWin(i, i2);
            return;
        }
        if (i3 == AdType.Interstitial && (ptgInteractionAd = this.interactionAd) != null) {
            ptgInteractionAd.notifyBidWin(i, i2);
            return;
        }
        if ((i3 == AdType.RenderNative || i3 == AdType.NativeExpress) && (ptgNativeExpressAd = this.nativeExpressAd) != null) {
            ptgNativeExpressAd.notifyBidWin(i, i2);
            return;
        }
        if (i3 == AdType.Reward && (ptgRewardVideoAd = this.rewardVideoAd) != null) {
            ptgRewardVideoAd.notifyBidWin(i, i2);
        } else {
            if (i3 != AdType.Banner || (ptgNativeExpressAd2 = this.bannerAd) == null) {
                return;
            }
            ptgNativeExpressAd2.notifyBidWin(i, i2);
        }
    }

    public void bindMediaView(ViewGroup viewGroup, final CJMediaListener cJMediaListener) {
        View mediaView = this.nativeExpressAd.getMediaView();
        if (mediaView != null) {
            if (mediaView.getParent() != null) {
                ((ViewGroup) mediaView.getParent()).removeView(mediaView);
            }
            viewGroup.addView(mediaView);
        }
        this.nativeExpressAd.setVideoAdListener(new PtgVideoAdListener() { // from class: cj.mobile.ad.FWSDK.10
            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoComplete() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoCompleted();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoError(int i, String str) {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoError(i + "", str);
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoPause() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoPause();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoProgressUpdate(long j, long j2) {
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoResume() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoResume();
                }
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgVideoAdListener
            public void onVideoStart() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStart();
                }
            }
        });
        this.nativeExpressAd.startVideo();
    }

    public View bindRenderView(final Context context, ViewGroup viewGroup, List<View> list, final String str, final int i, final int i2, final CJRenderListener cJRenderListener) {
        this.nativeExpressAd.registerAdvertViews(viewGroup, list, null, null);
        this.nativeExpressAd.setExpressInteractionListener(new PtgNativeExpressAd.AdInteractionListener() { // from class: cj.mobile.ad.FWSDK.9
            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, FWSDK.this.cjPosId, Common.fwStr, str, i, i2, "", FWSDK.this.requestId);
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onClick();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public void onAdDismiss() {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, FWSDK.this.cjPosId, Common.fwStr, str, i, i2, "", FWSDK.this.requestId, "", "", "");
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onShow();
                }
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(AdError adError) {
            }

            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view) {
            }
        });
        this.nativeExpressAd.render();
        return viewGroup;
    }

    public void destroyInterstitial() {
        PtgInteractionAd ptgInteractionAd = this.interactionAd;
        if (ptgInteractionAd != null) {
            ptgInteractionAd.destroy();
        }
    }

    public void destroyRenderNative() {
        PtgNativeExpressAd ptgNativeExpressAd = this.nativeExpressAd;
        if (ptgNativeExpressAd != null) {
            ptgNativeExpressAd.destroy();
        }
    }

    public void destroySplash() {
        PtgSplashAd ptgSplashAd = this.splashAd;
        if (ptgSplashAd != null) {
            ptgSplashAd.destroy();
        }
    }

    public String getDesc() {
        return this.desc;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public RenderAdInfo getRenderAdInfo() {
        return this.renderAdInfo;
    }

    public String getResId() {
        return this.resId;
    }

    public String getTitle() {
        return this.title;
    }

    public void init(Context context, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PtgAdSdk.init(context, new PtgSDKConfig.Builder().setMediaId(str).setSdkLogo(C1244R.mipmap.ly_fw_icon).setMediaSecret(str2).setPtgCustomController(new PtgCustomController() { // from class: cj.mobile.ad.FWSDK.1
            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public String getMediaAndroidId() {
                return Common.androidId;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public String getMediaDeviceImei() {
                return Common.imei;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public String getMediaDeviceOaId() {
                return Common.oaid;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public boolean isAllowSDKInstallList() {
                return Common.isCanUseAppList;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public boolean isAllowSDKObtainAndroidId() {
                return !Common.privacyCompliance;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public boolean isAllowSDKObtainLocation() {
                return !Common.privacyCompliance;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public boolean isAllowSDKObtainOaId() {
                return Common.isCanGetOaid;
            }

            @Override // p007cj.mobile.adsdk.lib.interf.PtgCustomController
            public boolean isAllowSDKObtainWifiState() {
                return !Common.privacyCompliance;
            }
        }).build());
        LogUtils.logV("init-fw", "success-version-" + new PtgSDKConfig().getSdkVersionName() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
        PtgAdSdk.setSensorStatus(Common.isOpenShake);
    }

    public void loadBanner(final Context context, final String str, final String str2, final String str3, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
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
        LogUtils.logV(str4, "fw-" + str3);
        HttpUtils.httpTaskRequest(Common.fwStr, str3, str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadBannerExpressAd(context, new AdSlot.Builder().setPtgSlotId(str3).setPlayMuted(!this.isVideoSound).build(), new PtgAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.FWSDK.6
                @Override // p007cj.mobile.adsdk.lib.interf.Error
                public void onError(AdError adError) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1005";
                    HttpUtils.httpTaskError(Common.fwStr, str3, str2, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str3);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(final PtgNativeExpressAd ptgNativeExpressAd) {
                    if (ptgNativeExpressAd != null) {
                        FWSDK.this.bannerAd = ptgNativeExpressAd;
                        FWSDK.this.bannerAd.setExpressInteractionListener(new PtgNativeExpressAd.AdInteractionListener() { // from class: cj.mobile.ad.FWSDK.6.1
                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdClicked() {
                                C17276 c17276 = C17276.this;
                                HttpUtils.httpTaskClick(context, str, Common.fwStr, str3, FWSDK.this.priceCpm, FWSDK.this.deduct, FWSDK.this.userId, str2);
                                CJBannerListener cJBannerListener2 = cJBannerListener;
                                if (cJBannerListener2 != null) {
                                    cJBannerListener2.onClick();
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdDismiss() {
                                CJBannerListener cJBannerListener2 = cJBannerListener;
                                if (cJBannerListener2 != null) {
                                    cJBannerListener2.onClose();
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdShow() {
                                C17276 c17276 = C17276.this;
                                Context context2 = context;
                                String str5 = str;
                                String str6 = str3;
                                int i = FWSDK.this.priceCpm;
                                int i2 = FWSDK.this.deduct;
                                String str7 = FWSDK.this.userId;
                                C17276 c172762 = C17276.this;
                                HttpUtils.httpTaskShow(context2, str5, Common.fwStr, str6, i, i2, str7, str2, "", FWSDK.this.imageUrl, FWSDK.this.resId);
                                CJBannerListener cJBannerListener2 = cJBannerListener;
                                if (cJBannerListener2 != null) {
                                    cJBannerListener2.onShow();
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onRenderFail(AdError adError) {
                                if (FWSDK.this.isCallBack) {
                                    return;
                                }
                                FWSDK.this.isCallBack = true;
                                FWSDK.this.lossReason = "1005";
                                C17276 c17276 = C17276.this;
                                HttpUtils.httpTaskError(Common.fwStr, str3, str2, Integer.valueOf(adError.getErrorCode()));
                                C17276 c172762 = C17276.this;
                                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                if (newLoadItemListener2 != null) {
                                    newLoadItemListener2.onError(Common.fwStr, str3);
                                }
                                LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onRenderSuccess(View view) {
                                List<PtgImageInfo> imageList;
                                if (FWSDK.this.isCallBack) {
                                    return;
                                }
                                FWSDK.this.isCallBack = true;
                                if (ptgNativeExpressAd == null) {
                                    C17276 c17276 = C17276.this;
                                    HttpUtils.httpTaskError(Common.fwStr, str3, str2, "ad=null");
                                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-ad=null");
                                    C17276 c172762 = C17276.this;
                                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                    if (newLoadItemListener2 != null) {
                                        newLoadItemListener2.onError(Common.fwStr, str3);
                                        return;
                                    }
                                    return;
                                }
                                if (FWSDK.this.isBidding) {
                                    if (ptgNativeExpressAd.getEcpm() < FWSDK.this.priceCpm) {
                                        C17276 c172763 = C17276.this;
                                        HttpUtils.httpTaskError(Common.fwStr, str3, str2, "bidding-eCpm<后台设定");
                                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-bidding-eCpm<后台设定");
                                        C17276 c172764 = C17276.this;
                                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                                        if (newLoadItemListener3 != null) {
                                            newLoadItemListener3.onError(Common.fwStr, str3);
                                            return;
                                        }
                                        return;
                                    }
                                    FWSDK.this.lossReason = "1001";
                                    try {
                                        FWSDK.this.priceCpm = (int) ptgNativeExpressAd.getEcpm();
                                    } catch (Exception unused) {
                                        FWSDK.this.priceCpm = 0;
                                    }
                                }
                                FWSDK.this.bannerView = view;
                                FWSDK fwsdk = FWSDK.this;
                                fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
                                if (FWSDK.this.bannerAd.getAdvertData() != null && (imageList = FWSDK.this.bannerAd.getAdvertData().getImageList()) != null && imageList.size() > 0) {
                                    FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                                    FWSDK fwsdk2 = FWSDK.this;
                                    fwsdk2.title = fwsdk2.splashAd.getAdvertData().getTitle();
                                    FWSDK fwsdk3 = FWSDK.this;
                                    fwsdk3.desc = fwsdk3.splashAd.getAdvertData().getDesc();
                                    FWSDK.this.resId = FWSDK.this.splashAd.getAdvertData().getAid() + "";
                                }
                                int i = FWSDK.this.priceCpm;
                                int i2 = FWSDK.this.deduct;
                                C17276 c172765 = C17276.this;
                                HttpUtils.httpTaskSuccess(Common.fwStr, i, i2, str3, str2, FWSDK.this.imageUrl, FWSDK.this.resId);
                                C17276 c172766 = C17276.this;
                                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                                if (newLoadItemListener4 != null) {
                                    newLoadItemListener4.onLoad(Common.fwStr, str3, FWSDK.this.priceCpm);
                                }
                            }
                        });
                        FWSDK.this.nativeExpressAd.render();
                        return;
                    }
                    HttpUtils.httpTaskError(Common.fwStr, str3, str2, "ad=null");
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str3);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str3);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "fw-" + str2);
        HttpUtils.httpTaskRequest(Common.fwStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadInteractionExpressAd(context, new AdSlot.Builder().setPtgSlotId(str2).setPlayMuted(!this.isVideoSound).build(), new PtgAdNative.InteractionExpressAdListener() { // from class: cj.mobile.ad.FWSDK.4
                @Override // p007cj.mobile.adsdk.lib.interf.Error
                public void onError(AdError adError) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1005";
                    HttpUtils.httpTaskError(Common.fwStr, str2, str3, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str2);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.InteractionExpressAdListener
                public void onInteractionAdLoad(PtgInteractionAd ptgInteractionAd) {
                    List<PtgImageInfo> imageList;
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    if (ptgInteractionAd == null) {
                        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "ad=null");
                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.fwStr, str2);
                            return;
                        }
                        return;
                    }
                    FWSDK.this.interactionAd = ptgInteractionAd;
                    if (FWSDK.this.isBidding) {
                        if (ptgInteractionAd.getEcpm() < FWSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.fwStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.fwStr, str2);
                                return;
                            }
                            return;
                        }
                        FWSDK.this.lossReason = "1001";
                        try {
                            FWSDK.this.priceCpm = (int) ptgInteractionAd.getEcpm();
                        } catch (Exception unused) {
                            FWSDK.this.priceCpm = 0;
                        }
                    }
                    FWSDK.this.interactionAd.setAdInteractionListener(new PtgInteractionAd.AdInteractionListener() { // from class: cj.mobile.ad.FWSDK.4.1
                        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
                        public void onAdClicked() {
                            C17254 c17254 = C17254.this;
                            HttpUtils.httpTaskClick(context, str, Common.fwStr, str2, FWSDK.this.priceCpm, FWSDK.this.deduct, FWSDK.this.userId, str3);
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClick();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
                        public void onAdDismiss() {
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClose();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
                        public void onAdShow() {
                            C17254 c17254 = C17254.this;
                            Context context2 = context;
                            String str5 = str;
                            String str6 = str2;
                            int i = FWSDK.this.priceCpm;
                            int i2 = FWSDK.this.deduct;
                            String str7 = FWSDK.this.userId;
                            C17254 c172542 = C17254.this;
                            HttpUtils.httpTaskShow(context2, str5, Common.fwStr, str6, i, i2, str7, str3, "", FWSDK.this.imageUrl, FWSDK.this.resId);
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onShow();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgInteractionAd.AdInteractionListener
                        public void onRenderError(AdError adError) {
                        }
                    });
                    FWSDK fwsdk = FWSDK.this;
                    fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
                    if (FWSDK.this.interactionAd.getAdvertData() != null && (imageList = FWSDK.this.interactionAd.getAdvertData().getImageList()) != null && imageList.size() > 0) {
                        FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                        FWSDK fwsdk2 = FWSDK.this;
                        fwsdk2.title = fwsdk2.interactionAd.getAdvertData().getTitle();
                        FWSDK fwsdk3 = FWSDK.this;
                        fwsdk3.desc = fwsdk3.interactionAd.getAdvertData().getDesc();
                        FWSDK.this.resId = FWSDK.this.interactionAd.getAdvertData().getAid() + "";
                    }
                    HttpUtils.httpTaskSuccess(Common.fwStr, FWSDK.this.priceCpm, FWSDK.this.deduct, str2, str3, FWSDK.this.imageUrl, FWSDK.this.resId);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.fwStr, str2, FWSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "fw-" + str2);
        HttpUtils.httpTaskRequest(Common.fwStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadNativeExpressAd(context, new AdSlot.Builder().setPtgSlotId(str2).setPlayMuted(!this.isVideoSound).setSelfRender(false).build(), new PtgAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.FWSDK.5
                @Override // p007cj.mobile.adsdk.lib.interf.Error
                public void onError(AdError adError) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1005";
                    HttpUtils.httpTaskError(Common.fwStr, str2, str3, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str2);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(final PtgNativeExpressAd ptgNativeExpressAd) {
                    if (ptgNativeExpressAd != null) {
                        FWSDK.this.nativeExpressAd = ptgNativeExpressAd;
                        FWSDK.this.nativeExpressAd.setExpressInteractionListener(new PtgNativeExpressAd.AdInteractionListener() { // from class: cj.mobile.ad.FWSDK.5.1
                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdClicked() {
                                C17265 c17265 = C17265.this;
                                HttpUtils.httpTaskClick(context, str, Common.fwStr, str2, FWSDK.this.priceCpm, FWSDK.this.deduct, FWSDK.this.userId, str3);
                                C17265 c172652 = C17265.this;
                                CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                                if (cJNativeExpressListener2 != null) {
                                    cJNativeExpressListener2.onClick(FWSDK.this.nativeExpressView);
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdDismiss() {
                                C17265 c17265 = C17265.this;
                                CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                                if (cJNativeExpressListener2 != null) {
                                    cJNativeExpressListener2.onClose(FWSDK.this.nativeExpressView);
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onAdShow() {
                                C17265 c17265 = C17265.this;
                                Context context2 = context;
                                String str5 = str;
                                String str6 = str2;
                                int i3 = FWSDK.this.priceCpm;
                                int i4 = FWSDK.this.deduct;
                                String str7 = FWSDK.this.userId;
                                C17265 c172652 = C17265.this;
                                HttpUtils.httpTaskShow(context2, str5, Common.fwStr, str6, i3, i4, str7, str3, "", FWSDK.this.imageUrl, FWSDK.this.resId);
                                C17265 c172653 = C17265.this;
                                CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                                if (cJNativeExpressListener2 != null) {
                                    cJNativeExpressListener2.onShow(FWSDK.this.nativeExpressView);
                                }
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onRenderFail(AdError adError) {
                                if (FWSDK.this.isCallBack) {
                                    return;
                                }
                                FWSDK.this.isCallBack = true;
                                FWSDK.this.lossReason = "1005";
                                C17265 c17265 = C17265.this;
                                HttpUtils.httpTaskError(Common.fwStr, str2, str3, Integer.valueOf(adError.getErrorCode()));
                                C17265 c172652 = C17265.this;
                                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                if (newLoadItemListener2 != null) {
                                    newLoadItemListener2.onError(Common.fwStr, str2);
                                }
                                LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                            }

                            @Override // cj.mobile.adsdk.lib.interf.PtgNativeExpressAd.ExpressAdInteractionListener
                            public void onRenderSuccess(View view) {
                                List<PtgImageInfo> imageList;
                                if (FWSDK.this.isCallBack) {
                                    return;
                                }
                                FWSDK.this.isCallBack = true;
                                if (ptgNativeExpressAd == null) {
                                    C17265 c17265 = C17265.this;
                                    HttpUtils.httpTaskError(Common.fwStr, str2, str3, "ad=null");
                                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-ad=null");
                                    C17265 c172652 = C17265.this;
                                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                    if (newLoadItemListener2 != null) {
                                        newLoadItemListener2.onError(Common.fwStr, str2);
                                        return;
                                    }
                                    return;
                                }
                                if (FWSDK.this.isBidding) {
                                    if (ptgNativeExpressAd.getEcpm() < FWSDK.this.priceCpm) {
                                        C17265 c172653 = C17265.this;
                                        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "bidding-eCpm<后台设定");
                                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-bidding-eCpm<后台设定");
                                        C17265 c172654 = C17265.this;
                                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                                        if (newLoadItemListener3 != null) {
                                            newLoadItemListener3.onError(Common.fwStr, str2);
                                            return;
                                        }
                                        return;
                                    }
                                    FWSDK.this.lossReason = "1001";
                                    try {
                                        FWSDK.this.priceCpm = (int) ptgNativeExpressAd.getEcpm();
                                    } catch (Exception unused) {
                                        FWSDK.this.priceCpm = 0;
                                    }
                                }
                                FWSDK.this.nativeExpressView = view;
                                FWSDK fwsdk = FWSDK.this;
                                fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
                                if (FWSDK.this.nativeExpressAd.getAdvertData() != null && (imageList = FWSDK.this.nativeExpressAd.getAdvertData().getImageList()) != null && imageList.size() > 0) {
                                    FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                                    FWSDK fwsdk2 = FWSDK.this;
                                    fwsdk2.title = fwsdk2.nativeExpressAd.getAdvertData().getTitle();
                                    FWSDK fwsdk3 = FWSDK.this;
                                    fwsdk3.desc = fwsdk3.nativeExpressAd.getAdvertData().getDesc();
                                    FWSDK.this.resId = FWSDK.this.nativeExpressAd.getAdvertData().getAid() + "";
                                }
                                int i3 = FWSDK.this.priceCpm;
                                int i4 = FWSDK.this.deduct;
                                C17265 c172655 = C17265.this;
                                HttpUtils.httpTaskSuccess(Common.fwStr, i3, i4, str2, str3, FWSDK.this.imageUrl, FWSDK.this.resId);
                                C17265 c172656 = C17265.this;
                                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                                if (newLoadItemListener4 != null) {
                                    newLoadItemListener4.onLoad(Common.fwStr, str2, FWSDK.this.priceCpm);
                                }
                            }
                        });
                        FWSDK.this.nativeExpressAd.render();
                        return;
                    }
                    HttpUtils.httpTaskError(Common.fwStr, str2, str3, "ad=null");
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str2);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str2);
        }
    }

    public void loadRenderNative(Context context, String str, final String str2, final String str3, CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.RenderNative;
        this.adTypeStr = "renderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "fw-" + str2);
        HttpUtils.httpTaskRequest(Common.fwStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadNativeExpressAd(context, new AdSlot.Builder().setPtgSlotId(str2).setPlayMuted(!this.isVideoSound).setSelfRender(true).build(), new PtgAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.FWSDK.8
                @Override // p007cj.mobile.adsdk.lib.interf.Error
                public void onError(AdError adError) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1005";
                    HttpUtils.httpTaskError(Common.fwStr, str2, str3, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str2);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    if (ptgNativeExpressAd == null) {
                        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "ad=null");
                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.fwStr, str2);
                            return;
                        }
                        return;
                    }
                    FWSDK.this.nativeExpressAd = ptgNativeExpressAd;
                    if (!FWSDK.this.nativeExpressAd.isSelfRender() || FWSDK.this.nativeExpressAd.getAdvertData() == null) {
                        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "ad-no-render|getAdvertData=null");
                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-ad-no-render|getAdvertData=null");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.fwStr, str2);
                            return;
                        }
                        return;
                    }
                    if (FWSDK.this.isBidding) {
                        if (ptgNativeExpressAd.getEcpm() < FWSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.fwStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                            if (newLoadItemListener4 != null) {
                                newLoadItemListener4.onError(Common.fwStr, str2);
                                return;
                            }
                            return;
                        }
                        FWSDK.this.lossReason = "1001";
                        try {
                            FWSDK.this.priceCpm = (int) ptgNativeExpressAd.getEcpm();
                        } catch (Exception unused) {
                            FWSDK.this.priceCpm = 0;
                        }
                    }
                    FWSDK fwsdk = FWSDK.this;
                    fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
                    if (FWSDK.this.nativeExpressAd.getAdvertData() != null) {
                        FWSDK fwsdk2 = FWSDK.this;
                        fwsdk2.setBean(fwsdk2.nativeExpressAd);
                        List<PtgImageInfo> imageList = FWSDK.this.nativeExpressAd.getAdvertData().getImageList();
                        if (imageList != null && imageList.size() > 0) {
                            FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                            FWSDK fwsdk3 = FWSDK.this;
                            fwsdk3.title = fwsdk3.nativeExpressAd.getAdvertData().getTitle();
                            FWSDK fwsdk4 = FWSDK.this;
                            fwsdk4.desc = fwsdk4.nativeExpressAd.getAdvertData().getDesc();
                            FWSDK.this.resId = FWSDK.this.nativeExpressAd.getAdvertData().getAid() + "";
                        }
                    }
                    HttpUtils.httpTaskSuccess(Common.fwStr, FWSDK.this.priceCpm, FWSDK.this.deduct, str2, str3, FWSDK.this.imageUrl, FWSDK.this.resId);
                    NewLoadItemListener newLoadItemListener5 = newLoadItemListener;
                    if (newLoadItemListener5 != null) {
                        newLoadItemListener5.onLoad(Common.fwStr, str2, FWSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str2);
        }
    }

    public void loadReward(Context context, String str, String str2, String str3, CJRewardListener cJRewardListener, NewLoadItemListener newLoadItemListener) {
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "fw-" + str2);
        HttpUtils.httpTaskRequest(Common.fwStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadRewardVideoAd(context, new AdSlot.Builder().setPtgSlotId(str2).setPlayMuted(!this.isVideoSound).build(), new C17287(str2, str3, newLoadItemListener, context, str, cJRewardListener));
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str2);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        LogUtils.logV(this.adTypeStr + "-load", "fw-" + str3);
        HttpUtils.httpTaskRequest(Common.fwStr, str3, str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            PtgAdSdk.get().loadSplashAd(context, new AdSlot.Builder().setPtgSlotId(str3).setExpressViewAcceptedDpSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).build(), new PtgAdNative.SplashAdListener() { // from class: cj.mobile.ad.FWSDK.3
                @Override // p007cj.mobile.adsdk.lib.interf.Error
                public void onError(AdError adError) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1004";
                    HttpUtils.httpTaskError(Common.fwStr, str3, str2, Integer.valueOf(adError.getErrorCode()));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str3);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-" + adError.getErrorCode() + "-" + adError.getMessage());
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
                public void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    if (ptgSplashAd == null) {
                        HttpUtils.httpTaskError(Common.fwStr, str3, str2, "ad=null");
                        LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.fwStr, str3);
                            return;
                        }
                        return;
                    }
                    FWSDK.this.splashAd = ptgSplashAd;
                    if (FWSDK.this.isBidding) {
                        if (ptgSplashAd.getEcpm() < FWSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.fwStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.fwStr, str3);
                                return;
                            }
                            return;
                        }
                        FWSDK.this.lossReason = "1001";
                        try {
                            FWSDK.this.priceCpm = (int) ptgSplashAd.getEcpm();
                        } catch (Exception unused) {
                            FWSDK.this.priceCpm = 0;
                        }
                    }
                    FWSDK fwsdk = FWSDK.this;
                    fwsdk.priceCpm = (int) (((double) fwsdk.priceCpm) * (((double) (10000 - FWSDK.this.deduct)) / 10000.0d));
                    if (FWSDK.this.splashAd.getAdvertData() != null) {
                        List<PtgImageInfo> imageList = FWSDK.this.splashAd.getAdvertData().getImageList();
                        if (imageList != null && imageList.size() > 0) {
                            FWSDK.this.imageUrl = imageList.get(0).getImageUrl();
                        }
                        FWSDK fwsdk2 = FWSDK.this;
                        fwsdk2.title = fwsdk2.splashAd.getAdvertData().getTitle();
                        FWSDK fwsdk3 = FWSDK.this;
                        fwsdk3.desc = fwsdk3.splashAd.getAdvertData().getDesc();
                        FWSDK fwsdk4 = FWSDK.this;
                        fwsdk4.resId = fwsdk4.splashAd.getAdvertData().getMaterialId();
                    }
                    HttpUtils.httpTaskSuccess(Common.fwStr, FWSDK.this.priceCpm, FWSDK.this.deduct, str3, str2, FWSDK.this.imageUrl, FWSDK.this.resId);
                    FWSDK.this.splashAd.setSplashInteractionListener(new PtgSplashAd.AdInteractionListener() { // from class: cj.mobile.ad.FWSDK.3.1
                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onAdClicked() {
                            C17243 c17243 = C17243.this;
                            HttpUtils.httpTaskClick(context, str, Common.fwStr, str3, FWSDK.this.priceCpm, FWSDK.this.deduct, FWSDK.this.userId, str2);
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClick();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onAdShow() {
                            C17243 c17243 = C17243.this;
                            Context context2 = context;
                            String str4 = str;
                            String str5 = str3;
                            int i3 = FWSDK.this.priceCpm;
                            int i4 = FWSDK.this.deduct;
                            String str6 = FWSDK.this.userId;
                            C17243 c172432 = C17243.this;
                            HttpUtils.httpTaskShow(context2, str4, Common.fwStr, str5, i3, i4, str6, str2, "", FWSDK.this.imageUrl, FWSDK.this.resId);
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onShow();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onAdSkip() {
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClose();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onAdTimeOver() {
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClose();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onDismiss(int i3) {
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onRenderError(AdError adError) {
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClose();
                            }
                        }

                        @Override // cj.mobile.adsdk.lib.interf.PtgSplashAd.AdInteractionListener
                        public void onRenderSuccess() {
                        }
                    });
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.fwStr, str3, FWSDK.this.priceCpm);
                    }
                }

                @Override // cj.mobile.adsdk.lib.provider.PtgAdNative.SplashAdListener
                public void onTimeout() {
                    if (FWSDK.this.isCallBack) {
                        return;
                    }
                    FWSDK.this.isCallBack = true;
                    FWSDK.this.lossReason = "1003";
                    HttpUtils.httpTaskError(Common.fwStr, str3, str2, "ad-timeOut");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.fwStr, str3);
                    }
                    LogUtils.logV(FWSDK.this.adTypeStr, "fw-" + str3 + "-ad-timeOut");
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.fwStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "fw-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.fwStr, str3);
        }
    }

    public FWSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public FWSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public FWSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public FWSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public FWSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public FWSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        View view = this.bannerView;
        if (view != null) {
            viewGroup.addView(view);
        }
    }

    public void showInterstitial(Activity activity) {
        PtgInteractionAd ptgInteractionAd = this.interactionAd;
        if (ptgInteractionAd != null) {
            ptgInteractionAd.showInteractionAd(activity);
        }
    }

    public void showReward(Activity activity) {
        PtgRewardVideoAd ptgRewardVideoAd = this.rewardVideoAd;
        if (ptgRewardVideoAd != null) {
            ptgRewardVideoAd.showRewardVideoAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        PtgSplashAd ptgSplashAd = this.splashAd;
        if (ptgSplashAd != null) {
            ptgSplashAd.showAd(viewGroup);
        }
    }
}
