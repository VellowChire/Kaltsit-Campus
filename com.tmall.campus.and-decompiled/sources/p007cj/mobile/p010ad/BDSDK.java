package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.api.AdSettings;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.baidu.mobads.sdk.api.BDDialogParams;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.listener.CJInterstitialListener;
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

/* JADX INFO: loaded from: classes.dex */
public class BDSDK {
    public int adType;
    public String adTypeStr;
    public String biddingErrorType;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public FullScreenVideoAd fullScreenVideoAd;
    public ExpressInterstitialAd interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public ExpressResponse nativeExpressAd;
    public View nativeExpressView;
    public NativeResponse nativeResponse;
    public String posId;
    public int priceCpm;
    public String requestId;
    public RewardVideoAd rewardVideoAd;
    public SplashAd splashAd;
    public String userId;
    public ViewGroup viewGroup;
    public final String plat = Common.bdStr;
    public boolean isVideoSound = true;
    public String isContendAppKey = "";
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.BDSDK.6
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (BDSDK.this.isCallBack) {
                return;
            }
            BDSDK.this.isCallBack = true;
            BDSDK.this.biddingErrorType = "100";
            LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.bdStr, str, BDSDK.this.requestId, "timeOut");
            BDSDK.this.listener.onError(Common.bdStr, str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public BDAdConfig getConfig(Context context, String str) {
        BDAdConfig.Builder dialogParams = new BDAdConfig.Builder().setAppsid(str).setCloseShake(!Common.isOpenShake).setDialogParams(new BDDialogParams.Builder().setDlDialogType(0).setDlDialogAnimStyle(0).build());
        if (!Common.isCanUseAppList) {
            dialogParams.putExtraParam("pk_change_rc", "false").putExtraParam("mi_market_rc", "false");
        }
        return dialogParams.build(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderBannerResponses(final Context context, final String str, final String str2, final CJBannerListener cJBannerListener, ExpressResponse expressResponse) {
        expressResponse.setInteractionListener(new ExpressResponse.ExpressInteractionListener() { // from class: cj.mobile.ad.BDSDK.13
            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, str, Common.bdStr, BDSDK.this.posId, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2);
                cJBannerListener.onClick();
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.bdStr, BDSDK.this.posId, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2, "", "", "");
                cJBannerListener.onShow();
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderFail(View view, String str3, int i) {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderSuccess(View view, float f, float f2) {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdUnionClick() {
            }
        });
        expressResponse.setAdDislikeListener(new ExpressResponse.ExpressDislikeListener() { // from class: cj.mobile.ad.BDSDK.14
            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeItemClick(String str3) {
                if (BDSDK.this.viewGroup != null) {
                    BDSDK.this.viewGroup.removeAllViews();
                }
                cJBannerListener.onClose();
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeWindowClose() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeWindowShow() {
            }
        });
        expressResponse.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderExpressResponses(final Context context, final String str, final String str2, final CJNativeExpressListener cJNativeExpressListener, final ExpressResponse expressResponse) {
        expressResponse.setInteractionListener(new ExpressResponse.ExpressInteractionListener() { // from class: cj.mobile.ad.BDSDK.10
            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, str, Common.bdStr, BDSDK.this.posId, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2);
                cJNativeExpressListener.onClick(expressResponse.getExpressAdView());
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.bdStr, BDSDK.this.posId, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2, "", "", "");
                cJNativeExpressListener.onShow(expressResponse.getExpressAdView());
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderFail(View view, String str3, int i) {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdRenderSuccess(View view, float f, float f2) {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressInteractionListener
            public void onAdUnionClick() {
            }
        });
        expressResponse.setAdDislikeListener(new ExpressResponse.ExpressDislikeListener() { // from class: cj.mobile.ad.BDSDK.11
            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeItemClick(String str3) {
                cJNativeExpressListener.onClose(expressResponse.getExpressAdView());
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeWindowClose() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressResponse.ExpressDislikeListener
            public void onDislikeWindowShow() {
            }
        });
        expressResponse.render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(NativeResponse nativeResponse) {
        this.renderAdInfo.setTitle(nativeResponse.getTitle());
        this.renderAdInfo.setDesc(nativeResponse.getDesc());
        this.renderAdInfo.setImgListUrls(nativeResponse.getMultiPicUrls());
        this.renderAdInfo.setImgUrl(nativeResponse.getImageUrl());
        this.renderAdInfo.setAdIconUrl(nativeResponse.getAdLogoUrl());
        this.renderAdInfo.setImgWidth(nativeResponse.getMainPicWidth());
        this.renderAdInfo.setImgHeight(nativeResponse.getMainPicHeight());
        if (nativeResponse.getMaterialType() == NativeResponse.MaterialType.NORMAL) {
            if (nativeResponse.getMultiPicUrls() == null || nativeResponse.getMultiPicUrls().size() <= 1) {
                this.renderAdInfo.setAdType(1);
            } else {
                this.renderAdInfo.setAdType(2);
            }
        } else if (nativeResponse.getMaterialType() == NativeResponse.MaterialType.VIDEO) {
            this.renderAdInfo.setAdType(3);
        }
        if (nativeResponse.getAdActionType() == 2) {
            this.renderAdInfo.setButtonText("下载");
        } else if (nativeResponse.getAdActionType() == 1) {
            this.renderAdInfo.setButtonText("去查看");
        } else if (nativeResponse.getAdActionType() == 3) {
            this.renderAdInfo.setButtonText("打开");
        }
        this.renderAdInfo.setAppName(nativeResponse.getBrandName());
        this.renderAdInfo.setAppAuthorName(nativeResponse.getPublisher());
        this.renderAdInfo.setAppVersionName(nativeResponse.getAppVersion());
        this.renderAdInfo.setAppIconUrl(nativeResponse.getIconUrl());
    }

    public void biddingFail(int i) {
        NativeResponse nativeResponse;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("ecpm", Integer.valueOf(i));
        linkedHashMap.put("reason", this.biddingErrorType);
        BiddingListener biddingListener = new BiddingListener() { // from class: cj.mobile.ad.BDSDK.4
            @Override // com.baidu.mobads.sdk.api.BiddingListener
            public void onBiddingResult(boolean z, String str, HashMap<String, Object> map) {
            }
        };
        if (this.isBidding) {
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                RewardVideoAd rewardVideoAd = this.rewardVideoAd;
                if (rewardVideoAd != null) {
                    rewardVideoAd.biddingFail(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                SplashAd splashAd = this.splashAd;
                if (splashAd != null) {
                    splashAd.biddingFail(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                ExpressInterstitialAd expressInterstitialAd = this.interstitialAd;
                if (expressInterstitialAd != null) {
                    expressInterstitialAd.biddingFail(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                ExpressResponse expressResponse = this.nativeExpressAd;
                if (expressResponse != null) {
                    expressResponse.biddingFail(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.FullScreen) {
                FullScreenVideoAd fullScreenVideoAd = this.fullScreenVideoAd;
                if (fullScreenVideoAd != null) {
                    fullScreenVideoAd.biddingFail(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 != AdType.RenderNative || (nativeResponse = this.nativeResponse) == null) {
                return;
            }
            nativeResponse.biddingFail(linkedHashMap, biddingListener);
        }
    }

    public void biddingSuccess(int i) {
        NativeResponse nativeResponse;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("ecpm", Integer.valueOf(i));
        BiddingListener biddingListener = new BiddingListener() { // from class: cj.mobile.ad.BDSDK.5
            @Override // com.baidu.mobads.sdk.api.BiddingListener
            public void onBiddingResult(boolean z, String str, HashMap<String, Object> map) {
            }
        };
        if (this.isBidding) {
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                RewardVideoAd rewardVideoAd = this.rewardVideoAd;
                if (rewardVideoAd != null) {
                    rewardVideoAd.biddingSuccess(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                SplashAd splashAd = this.splashAd;
                if (splashAd != null) {
                    splashAd.biddingSuccess(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                ExpressInterstitialAd expressInterstitialAd = this.interstitialAd;
                if (expressInterstitialAd != null) {
                    expressInterstitialAd.biddingSuccess(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                ExpressResponse expressResponse = this.nativeExpressAd;
                if (expressResponse != null) {
                    expressResponse.biddingSuccess(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 == AdType.FullScreen) {
                FullScreenVideoAd fullScreenVideoAd = this.fullScreenVideoAd;
                if (fullScreenVideoAd != null) {
                    fullScreenVideoAd.biddingSuccess(linkedHashMap, biddingListener);
                    return;
                }
                return;
            }
            if (i2 != AdType.RenderNative || (nativeResponse = this.nativeResponse) == null) {
                return;
            }
            nativeResponse.biddingSuccess(linkedHashMap, biddingListener);
        }
    }

    public View bindRenderView(final Context context, View view, List<View> list, final String str, final int i, final int i2, final CJRenderListener cJRenderListener) {
        this.nativeResponse.registerViewForInteraction(view, list, null, new NativeResponse.AdInteractionListener() { // from class: cj.mobile.ad.BDSDK.16
            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void adActReward(int i3) {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void adActRewardSuccess() {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposed() {
                HttpUtils.httpTaskShow(context, BDSDK.this.cjPosId, Common.bdStr, str, i, i2, "", BDSDK.this.requestId, "", "", "");
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onShow();
                }
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposureFailed(int i3) {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADStatusChanged() {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, BDSDK.this.cjPosId, Common.bdStr, str, i, i2, "", BDSDK.this.requestId);
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onClick();
                }
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdUnionClick() {
            }
        });
        return view;
    }

    public void destroyFullScreen() {
        if (this.fullScreenVideoAd != null) {
            this.fullScreenVideoAd = null;
        }
    }

    public void destroyInterstitial() {
        ExpressInterstitialAd expressInterstitialAd = this.interstitialAd;
        if (expressInterstitialAd != null) {
            expressInterstitialAd.destroy();
        }
    }

    public void destroyNativeExpress() {
        if (this.nativeExpressAd != null) {
            this.nativeExpressAd = null;
        }
    }

    public void destroyReward() {
        if (this.rewardVideoAd != null) {
            this.rewardVideoAd = null;
        }
    }

    public void destroySplash() {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.destroy();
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

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.BDSDK.1
            @Override // java.lang.Runnable
            public void run() {
                BDSDK.this.privacyCompliance(Common.privacyCompliance);
                BDSDK.this.isCanUseAppList(Common.isCanUseAppList);
                BDSDK.this.offPersonal(Common.offPersonal);
                long jCurrentTimeMillis = System.currentTimeMillis();
                BDAdConfig config = BDSDK.this.getConfig(context, str);
                Common.bdAppKey = str;
                config.init();
                Common.isInitSuccessBD = 1;
                LogUtils.logV("init-bd", "version-" + AdSettings.getSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public boolean isBidding() {
        return this.isBidding;
    }

    public void isCanUseAppList(boolean z) {
        MobadsPermissionSettings.setPermissionAppList(z);
    }

    public void loadBanner(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "bd-" + str3);
        HttpUtils.httpTaskRequest(Common.bdStr, str3, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.biddingErrorType = "203";
            BaiduNativeManager baiduNativeManager = new BaiduNativeManager(context, str3);
            RequestParameters requestParametersBuild = new RequestParameters.Builder().downloadAppConfirmPolicy(1).build();
            baiduNativeManager.setAppSid(Common.bdAppKey);
            baiduNativeManager.loadExpressAd(requestParametersBuild, new BaiduNativeManager.ExpressAdListener() { // from class: cj.mobile.ad.BDSDK.12
                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onLpClosed() {
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNativeFail(int i3, String str5, ExpressResponse expressResponse) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.bdStr, str3, str2, Integer.valueOf(i3));
                    LogUtils.logV(BDSDK.this.adTypeStr, Common.bdStr + i3 + "---" + str5);
                    newLoadItemListener.onError(Common.bdStr, str3);
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNativeLoad(List<ExpressResponse> list) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    BDSDK.this.nativeExpressAd = list.get(0);
                    if (BDSDK.this.isBidding && BDSDK.this.nativeExpressAd.getECPMLevel() != null && !BDSDK.this.nativeExpressAd.getECPMLevel().equals("")) {
                        int i3 = Integer.parseInt(BDSDK.this.nativeExpressAd.getECPMLevel());
                        if (i3 < BDSDK.this.priceCpm) {
                            BDSDK.this.biddingErrorType = "202";
                            HttpUtils.httpTaskError(Common.bdStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.bdStr, str3);
                                return;
                            }
                            return;
                        }
                        BDSDK.this.priceCpm = i3;
                    }
                    BDSDK bdsdk = BDSDK.this;
                    bdsdk.renderBannerResponses(context, str, str2, cJBannerListener, bdsdk.nativeExpressAd);
                    BDSDK bdsdk2 = BDSDK.this;
                    bdsdk2.nativeExpressView = bdsdk2.nativeExpressAd.getExpressAdView();
                    BDSDK bdsdk3 = BDSDK.this;
                    bdsdk3.priceCpm = (int) (((double) bdsdk3.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.bdStr, str3, BDSDK.this.priceCpm);
                    }
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNoAd(int i3, String str5, ExpressResponse expressResponse) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.bdStr, str3, str2, Integer.valueOf(i3));
                    LogUtils.logV(BDSDK.this.adTypeStr, Common.bdStr + i3 + "---" + str5);
                    newLoadItemListener.onError(Common.bdStr, str3);
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onVideoDownloadFailed() {
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onVideoDownloadSuccess() {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.bdStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "bd-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.bdStr, str3);
        }
    }

    public void loadFull(final Context context, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.FullScreen;
        this.adTypeStr = "fullScreen";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "bd-" + str2);
        HttpUtils.httpTaskRequest(Common.bdStr, str2, str);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.biddingErrorType = "203";
            FullScreenVideoAd fullScreenVideoAd = new FullScreenVideoAd(context, str2, new FullScreenVideoAd.FullScreenVideoAdListener() { // from class: cj.mobile.ad.BDSDK.8
                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdClick() {
                    HttpUtils.httpTaskClick(context, str3, Common.bdStr, str2, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str);
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onClick();
                    }
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdClose(float f) {
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onClose();
                    }
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdFailed(String str5) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.bdStr, str2, str, str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.bdStr, str2);
                    }
                    LogUtils.logV("full", "bd---" + str5);
                }

                @Override // com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdLoaded() {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    if (BDSDK.this.fullScreenVideoAd == null) {
                        HttpUtils.httpTaskError(Common.bdStr, str2, str, "AD=null");
                        LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.bdStr, str2);
                            return;
                        }
                        return;
                    }
                    if (BDSDK.this.isBidding && BDSDK.this.fullScreenVideoAd.getECPMLevel() != null && !BDSDK.this.fullScreenVideoAd.getECPMLevel().equals("")) {
                        int i = Integer.parseInt(BDSDK.this.fullScreenVideoAd.getECPMLevel());
                        if (i < BDSDK.this.priceCpm) {
                            BDSDK.this.biddingErrorType = "202";
                            HttpUtils.httpTaskError(Common.bdStr, str2, str, "bidding-eCpm<后台设定");
                            LogUtils.logV("fullScreen", "bd-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.bdStr, str2);
                                return;
                            }
                            return;
                        }
                        BDSDK.this.priceCpm = i;
                    }
                    BDSDK bdsdk = BDSDK.this;
                    bdsdk.priceCpm = (int) (((double) bdsdk.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str2, str, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.bdStr, str2, BDSDK.this.priceCpm);
                    }
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdShow() {
                    HttpUtils.httpTaskShow(context, str3, Common.bdStr, str2, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str, "", "", "");
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onShow();
                    }
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onAdSkip(float f) {
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onVideoDownloadFailed() {
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void onVideoDownloadSuccess() {
                }

                @Override // com.baidu.mobads.sdk.api.FullScreenVideoAd.FullScreenVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
                public void playCompletion() {
                    CJFullListener cJFullListener2 = cJFullListener;
                    if (cJFullListener2 != null) {
                        cJFullListener2.onVideoEnd();
                    }
                }
            });
            this.fullScreenVideoAd = fullScreenVideoAd;
            fullScreenVideoAd.setAppSid(Common.bdAppKey);
            this.fullScreenVideoAd.load();
            return;
        }
        HttpUtils.httpTaskError(Common.bdStr, str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "bd-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.bdStr, str2);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str2;
        this.posId = str;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "bd-" + str);
        HttpUtils.httpTaskRequest(Common.bdStr, str, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.bdStr, str, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "bd-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.bdStr, str);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorType = "203";
        ExpressInterstitialAd expressInterstitialAd = new ExpressInterstitialAd(context, str);
        this.interstitialAd = expressInterstitialAd;
        expressInterstitialAd.setLoadListener(new ExpressInterstitialListener() { // from class: cj.mobile.ad.BDSDK.7
            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onADExposed() {
                HttpUtils.httpTaskShow(context, str3, Common.bdStr, str, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2, "", "", "");
                CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                if (cJInterstitialListener2 != null) {
                    cJInterstitialListener2.onShow();
                }
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onADExposureFailed() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onADLoaded() {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                if (BDSDK.this.interstitialAd == null) {
                    HttpUtils.httpTaskError(Common.bdStr, str, str2, "AD=null");
                    LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.bdStr, str);
                        return;
                    }
                    return;
                }
                if (BDSDK.this.isBidding && BDSDK.this.interstitialAd.getECPMLevel() != null && !BDSDK.this.interstitialAd.getECPMLevel().equals("")) {
                    int i = Integer.parseInt(BDSDK.this.interstitialAd.getECPMLevel());
                    if (i < BDSDK.this.priceCpm) {
                        BDSDK.this.biddingErrorType = "202";
                        HttpUtils.httpTaskError(Common.bdStr, str, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "bd-" + str + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.bdStr, str);
                            return;
                        }
                        return;
                    }
                    BDSDK.this.priceCpm = i;
                }
                BDSDK bdsdk = BDSDK.this;
                bdsdk.priceCpm = (int) (((double) bdsdk.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str, str2, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.bdStr, str, BDSDK.this.priceCpm);
                }
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onAdCacheFailed() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onAdCacheSuccess() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, str3, Common.bdStr, str, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2);
                CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                if (cJInterstitialListener2 != null) {
                    cJInterstitialListener2.onClick();
                }
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onAdClose() {
                CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                if (cJInterstitialListener2 != null) {
                    cJInterstitialListener2.onClose();
                }
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onAdFailed(int i, String str5) {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.bdStr, str, str2, Integer.valueOf(i));
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.bdStr, str);
                }
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "bd-" + str + "-" + i + "---" + str5);
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onLpClosed() {
            }

            @Override // com.baidu.mobads.sdk.api.ExpressInterstitialListener
            public void onNoAd(int i, String str5) {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.bdStr, str, str2, Integer.valueOf(i));
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.bdStr, str);
                }
                LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "bd-" + str + "-" + i + "---" + str5);
            }
        });
        this.interstitialAd.setAppSid(Common.bdAppKey);
        this.interstitialAd.load();
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "bd-" + str3);
        HttpUtils.httpTaskRequest(Common.bdStr, str3, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.biddingErrorType = "203";
            BaiduNativeManager baiduNativeManager = new BaiduNativeManager(context, str3);
            RequestParameters requestParametersBuild = new RequestParameters.Builder().downloadAppConfirmPolicy(1).build();
            baiduNativeManager.setAppSid(Common.bdAppKey);
            baiduNativeManager.loadExpressAd(requestParametersBuild, new BaiduNativeManager.ExpressAdListener() { // from class: cj.mobile.ad.BDSDK.9
                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onLpClosed() {
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNativeFail(int i, String str5, ExpressResponse expressResponse) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.bdStr, str3, str2, Integer.valueOf(i));
                    LogUtils.logV("NativeExpress", Common.bdStr + i + "---" + str5);
                    newLoadItemListener.onError(Common.bdStr, str3);
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNativeLoad(List<ExpressResponse> list) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    BDSDK.this.nativeExpressAd = list.get(0);
                    if (BDSDK.this.isBidding && BDSDK.this.nativeExpressAd.getECPMLevel() != null && !BDSDK.this.nativeExpressAd.getECPMLevel().equals("")) {
                        int i = Integer.parseInt(BDSDK.this.nativeExpressAd.getECPMLevel());
                        if (i < BDSDK.this.priceCpm) {
                            BDSDK.this.biddingErrorType = "202";
                            HttpUtils.httpTaskError(Common.bdStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.bdStr, str3);
                                return;
                            }
                            return;
                        }
                        BDSDK.this.priceCpm = i;
                    }
                    BDSDK bdsdk = BDSDK.this;
                    bdsdk.renderExpressResponses(context, str, str2, cJNativeExpressListener, bdsdk.nativeExpressAd);
                    BDSDK bdsdk2 = BDSDK.this;
                    bdsdk2.nativeExpressView = bdsdk2.nativeExpressAd.getExpressAdView();
                    BDSDK bdsdk3 = BDSDK.this;
                    bdsdk3.priceCpm = (int) (((double) bdsdk3.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.bdStr, str3, BDSDK.this.priceCpm);
                    }
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onNoAd(int i, String str5, ExpressResponse expressResponse) {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.bdStr, str3, str2, Integer.valueOf(i));
                    LogUtils.logV("NativeExpress", Common.bdStr + i + "---" + str5);
                    newLoadItemListener.onError(Common.bdStr, str3);
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onVideoDownloadFailed() {
                }

                @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.ExpressAdListener
                public void onVideoDownloadSuccess() {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.bdStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "bd-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.bdStr, str3);
        }
    }

    public void loadRenderNative(Context context, String str, final String str2, final String str3, CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        update(context, Common.bdAppKey);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.RenderNative;
        this.adTypeStr = "renderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "bd-" + str2);
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorType = "203";
        BaiduNativeManager baiduNativeManager = new BaiduNativeManager(context, str2);
        RequestParameters requestParametersBuild = new RequestParameters.Builder().downloadAppConfirmPolicy(1).build();
        HttpUtils.httpTaskRequest(Common.bdStr, str2, str3);
        baiduNativeManager.loadFeedAd(requestParametersBuild, new BaiduNativeManager.FeedAdListener() { // from class: cj.mobile.ad.BDSDK.15
            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onLpClosed() {
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onNativeFail(int i, String str5, NativeResponse nativeResponse) {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.bdStr, str2, str3, Integer.valueOf(i));
                LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + i + "---" + str5);
                newLoadItemListener.onError(Common.bdStr, str2);
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onNativeLoad(List<NativeResponse> list) {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                BDSDK.this.nativeResponse = list.get(0);
                if (BDSDK.this.nativeResponse == null) {
                    HttpUtils.httpTaskError(Common.bdStr, str2, str3, "ad=null");
                    LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.bdStr, str2);
                        return;
                    }
                    return;
                }
                if (BDSDK.this.nativeResponse.getMaterialType() != NativeResponse.MaterialType.NORMAL) {
                    HttpUtils.httpTaskError(Common.bdStr, str2, str3, "adType!=NORMAL--" + BDSDK.this.nativeResponse.getMaterialType());
                    LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + "-adType!=NORMAL--" + BDSDK.this.nativeResponse.getMaterialType());
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onError(Common.bdStr, str2);
                        return;
                    }
                    return;
                }
                if (BDSDK.this.isBidding && BDSDK.this.nativeResponse.getECPMLevel() != null && !BDSDK.this.nativeResponse.getECPMLevel().equals("")) {
                    int i = Integer.parseInt(BDSDK.this.nativeResponse.getECPMLevel());
                    if (i < BDSDK.this.priceCpm) {
                        BDSDK.this.biddingErrorType = "202";
                        HttpUtils.httpTaskError(Common.bdStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                        if (newLoadItemListener4 != null) {
                            newLoadItemListener4.onError(Common.bdStr, str2);
                            return;
                        }
                        return;
                    }
                    BDSDK.this.priceCpm = i;
                }
                BDSDK bdsdk = BDSDK.this;
                bdsdk.priceCpm = (int) (((double) bdsdk.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str2, str3, "", "");
                BDSDK bdsdk2 = BDSDK.this;
                bdsdk2.setBean(bdsdk2.nativeResponse);
                NewLoadItemListener newLoadItemListener5 = newLoadItemListener;
                if (newLoadItemListener5 != null) {
                    newLoadItemListener5.onLoad(Common.bdStr, str2, BDSDK.this.priceCpm);
                }
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onNoAd(int i, String str5, NativeResponse nativeResponse) {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.bdStr, str2, str3, Integer.valueOf(i));
                LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str2 + i + "---" + str5);
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onVideoDownloadFailed() {
            }

            @Override // com.baidu.mobads.sdk.api.BaiduNativeManager.FeedAdListener
            public void onVideoDownloadSuccess() {
            }
        });
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.bdStr, str, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str3;
        this.posId = str;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, "bd-" + str);
        if (context == null) {
            HttpUtils.httpTaskError(Common.bdStr, str, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "bd-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.bdStr, str);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.biddingErrorType = "203";
        RewardVideoAd rewardVideoAd = new RewardVideoAd(context, str, new RewardVideoAd.RewardVideoAdListener() { // from class: cj.mobile.ad.BDSDK.3
            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdClick() {
                HttpUtils.httpTaskClick(context, str2, Common.bdStr, str, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str3);
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClick();
                }
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdClose(float f) {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClose();
                }
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdFailed(String str5) {
                LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "-" + str5);
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                BDSDK.this.biddingErrorType = "201";
                HttpUtils.httpTaskError(Common.bdStr, str, str3, str5);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.bdStr, str);
                }
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdLoaded() {
                if (BDSDK.this.isCallBack) {
                    return;
                }
                BDSDK.this.isCallBack = true;
                if (BDSDK.this.rewardVideoAd == null) {
                    HttpUtils.httpTaskError(Common.bdStr, str, str3, "AD=null");
                    LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.bdStr, str);
                        return;
                    }
                    return;
                }
                if (BDSDK.this.isBidding && BDSDK.this.rewardVideoAd.getECPMLevel() != null && !BDSDK.this.rewardVideoAd.getECPMLevel().equals("")) {
                    int i = Integer.parseInt(BDSDK.this.rewardVideoAd.getECPMLevel());
                    if (i < BDSDK.this.priceCpm) {
                        BDSDK.this.biddingErrorType = "202";
                        HttpUtils.httpTaskError(Common.bdStr, str, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV("reward", "bd-" + str + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.bdStr, str);
                            return;
                        }
                        return;
                    }
                    BDSDK.this.priceCpm = i;
                }
                BDSDK bdsdk = BDSDK.this;
                bdsdk.priceCpm = (int) (((double) bdsdk.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str, str3, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.bdStr, str, BDSDK.this.priceCpm);
                }
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, str2, Common.bdStr, str, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str3, "", "", "");
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onShow();
                    cJRewardListener.onVideoStart();
                }
                if (!BDSDK.this.isServiceShow || BDSDK.this.userId == null || BDSDK.this.userId.equals("")) {
                    return;
                }
                Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.BDSDK.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(str2 + str3 + jCurrentTimeMillis + BDSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17093 c17093 = C17093.this;
                        httpUtils.httpRewardService(context, jCurrentTimeMillis, str2, BDSDK.this.userId, BDSDK.this.extend, str3, md5);
                    }
                });
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onAdSkip(float f) {
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener
            public void onRewardVerify(boolean z, Map<String, Object> map) {
                if (!BDSDK.this.isServiceShow && BDSDK.this.userId != null && !BDSDK.this.userId.equals("")) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str2, BDSDK.this.userId, BDSDK.this.extend, str3, Utils.getMD5(str2 + str3 + jCurrentTimeMillis + BDSDK.this.userId + Common.getSecret()));
                }
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onReward(Utils.getMD5(str3 + Common.getSecret()));
                }
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onVideoDownloadFailed() {
                LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "-onVideoDownloadFailed");
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void onVideoDownloadSuccess() {
                LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str + "-onVideoDownloadSuccess");
            }

            @Override // com.baidu.mobads.sdk.api.RewardVideoAd.RewardVideoAdListener, com.baidu.mobads.sdk.api.ScreenVideoAdListener
            public void playCompletion() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoEnd();
                }
            }
        });
        this.rewardVideoAd = rewardVideoAd;
        rewardVideoAd.setDownloadAppConfirmPolicy(3);
        this.rewardVideoAd.setAppSid(Common.bdAppKey);
        this.rewardVideoAd.load();
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        HttpUtils.httpTaskRequest(Common.bdStr, str3, str2);
        LogUtils.logV(str4, "bd-" + str3);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.biddingErrorType = "203";
            SplashAd splashAd = new SplashAd(context, str3, new RequestParameters.Builder().setHeight(Utils.px2dip(context, i2)).setWidth(Utils.px2dip(context, i)).addExtra(SplashAd.KEY_FETCHAD, "false").addExtra(SplashAd.KEY_POPDIALOG_DOWNLOAD, "true").build(), new SplashInteractionListener() { // from class: cj.mobile.ad.BDSDK.2
                @Override // com.baidu.mobads.sdk.api.SplashAdListener
                public void onADLoaded() {
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    if (BDSDK.this.splashAd == null) {
                        HttpUtils.httpTaskError(Common.bdStr, str3, str2, "AD=null");
                        LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str3 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.bdStr, str3);
                            return;
                        }
                        return;
                    }
                    if (BDSDK.this.isBidding && BDSDK.this.splashAd.getECPMLevel() != null && !BDSDK.this.splashAd.getECPMLevel().equals("")) {
                        int i3 = Integer.parseInt(BDSDK.this.splashAd.getECPMLevel());
                        if (i3 < BDSDK.this.priceCpm) {
                            BDSDK.this.biddingErrorType = "202";
                            HttpUtils.httpTaskError(Common.bdStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(BDSDK.this.adTypeStr, "bd-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.bdStr, str3);
                                return;
                            }
                            return;
                        }
                        BDSDK.this.priceCpm = i3;
                    }
                    BDSDK bdsdk = BDSDK.this;
                    bdsdk.priceCpm = (int) (((double) bdsdk.priceCpm) * (((double) (10000 - BDSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.bdStr, BDSDK.this.priceCpm, BDSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.bdStr, str3, BDSDK.this.priceCpm);
                    }
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdCacheFailed() {
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdCacheSuccess() {
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdClick() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                    HttpUtils.httpTaskClick(context, str, Common.bdStr, str3, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2);
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdDismissed() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdExposed() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                    HttpUtils.httpTaskShow(context, str, Common.bdStr, str3, BDSDK.this.priceCpm, BDSDK.this.deduct, BDSDK.this.userId, str2, "", "", "");
                }

                @Override // com.baidu.mobads.sdk.api.SplashAdListener
                public void onAdFailed(String str5) {
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "bd-" + str3 + "-" + str5);
                    if (BDSDK.this.isCallBack) {
                        return;
                    }
                    BDSDK.this.isCallBack = true;
                    BDSDK.this.biddingErrorType = "201";
                    HttpUtils.httpTaskError(Common.bdStr, str3, str2, str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.bdStr, str3);
                    }
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdPresent() {
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onAdSkip() {
                }

                @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
                public void onLpClosed() {
                }
            });
            this.splashAd = splashAd;
            splashAd.setAppSid(Common.bdAppKey);
            this.splashAd.load();
            return;
        }
        HttpUtils.httpTaskError(Common.bdStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "bd-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.bdStr, str3);
        }
    }

    public void offPersonal(boolean z) {
        MobadsPermissionSettings.setLimitPersonalAds(z);
    }

    public void privacyCompliance(boolean z) {
        boolean z2 = !z;
        MobadsPermissionSettings.setPermissionReadDeviceID(z2);
        MobadsPermissionSettings.setPermissionLocation(z2);
        MobadsPermissionSettings.setPermissionStorage(z2);
        MobadsPermissionSettings.setPermissionAppUpdate(z2);
        MobadsPermissionSettings.setPermissionRunningApp(z2);
    }

    public BDSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public BDSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public BDSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public BDSDK setIsContendAppKey(String str) {
        this.isContendAppKey = str;
        return this;
    }

    public BDSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public BDSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public BDSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        this.viewGroup = viewGroup;
        View view = this.nativeExpressView;
        if (view != null) {
            viewGroup.addView(view);
        }
    }

    public void showFull() {
        FullScreenVideoAd fullScreenVideoAd = this.fullScreenVideoAd;
        if (fullScreenVideoAd != null) {
            fullScreenVideoAd.show();
        }
    }

    public void showInterstitial(Activity activity) {
        ExpressInterstitialAd expressInterstitialAd = this.interstitialAd;
        if (expressInterstitialAd != null) {
            expressInterstitialAd.show(activity);
        }
    }

    public void showReward(Activity activity) {
        RewardVideoAd rewardVideoAd = this.rewardVideoAd;
        if (rewardVideoAd != null) {
            rewardVideoAd.show(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.show(viewGroup);
        } else {
            LogUtils.logV(this.adTypeStr, "bd-ad=null");
        }
    }

    public void update(Context context, String str) {
        String str2 = this.isContendAppKey;
        if (str2 == null || !str2.equals("contend")) {
            return;
        }
        MobadsPermissionSettings.setPermissionReadDeviceID(true);
        new BDAdConfig.Builder().setAppsid(str).setDialogParams(new BDDialogParams.Builder().setDlDialogType(0).setDlDialogAnimStyle(0).build()).build(context).init();
        LogUtils.logV("update-bd", "version-" + AdSettings.getSDKVersion());
    }
}
