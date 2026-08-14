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
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJMediaListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.codeUtil.WangMCode;
import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;
import p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController;
import p007cj.mobile.p015wm.appsdkdex.ads.WMAdInterstitial;
import p007cj.mobile.p015wm.appsdkdex.ads.WMAdNativeExpress;
import p007cj.mobile.p015wm.appsdkdex.ads.WMAdNativePot;
import p007cj.mobile.p015wm.appsdkdex.ads.WMAdRewardVideo;
import p007cj.mobile.p015wm.appsdkdex.ads.WMAdSplashad;
import p007cj.mobile.p015wm.common.Ilistener.XAdInterstitialListener;
import p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener;
import p007cj.mobile.p015wm.common.Ilistener.XAdNativePotListener;
import p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener;
import p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener;
import p007cj.mobile.p015wm.common.bean.WMAdSlot;
import p007cj.mobile.p015wm.common.nativepot.AdBaseInfo;
import p007cj.mobile.p015wm.common.nativepot.NativeWMResponse;
import p007cj.mobile.p015wm.common.nativepot.WMVideoListener;
import p007cj.mobile.p015wm.common.nativepot.WMVideoOption;
import p007cj.mobile.p015wm.common.utils.DeviceIdentifierHelper;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class WangMSDK {
    public int adType;
    public String adTypeStr;
    public View bannerView;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public WMAdInterstitial interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isError;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public WMAdNativePot nativeAd;
    public WMAdNativeExpress nativeExpressAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public NativeWMResponse response;
    public WMAdRewardVideo rewardVideoAd;
    public WMAdSplashad splashAd;
    public String userId;
    public String plat = Common.wmStr;
    public boolean isVideoSound = true;
    public String resId = "";
    public String title = "";
    public String desc = "";
    public String imageUrl = "";
    public int countDownTime = 0;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.WangMSDK.4
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 111) {
                return;
            }
            String str = (String) message.obj;
            if (WangMSDK.this.isCallBack) {
                return;
            }
            WangMSDK.this.isError = true;
            WangMSDK.this.isCallBack = true;
            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str + "----timeOut");
            HttpUtils.httpTaskError(WangMSDK.this.plat, str, WangMSDK.this.requestId, "timeOut");
            if (WangMSDK.this.listener != null) {
                WangMSDK.this.listener.onError(WangMSDK.this.plat, str);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(AdBaseInfo adBaseInfo) {
        this.renderAdInfo.setTitle(adBaseInfo.getTitle());
        this.renderAdInfo.setDesc(adBaseInfo.getDesc());
        this.renderAdInfo.setImgListUrls(adBaseInfo.getImageUrls());
        this.renderAdInfo.setImgUrl(adBaseInfo.getImageUrl());
        this.renderAdInfo.setAdIconUrl(adBaseInfo.getAdLogoUrl());
        this.renderAdInfo.setImgWidth(adBaseInfo.getPictureWidth());
        this.renderAdInfo.setImgHeight(adBaseInfo.getPictureHeight());
        if (adBaseInfo.getMaterialType() == AdBaseInfo.MaterialType.NORMAL) {
            if (adBaseInfo.getImageUrls() == null || adBaseInfo.getImageUrls().size() <= 1) {
                this.renderAdInfo.setAdType(1);
            } else {
                this.renderAdInfo.setAdType(2);
            }
        } else if (adBaseInfo.getMaterialType() == AdBaseInfo.MaterialType.VIDEO) {
            this.renderAdInfo.setAdType(3);
        }
        if (adBaseInfo.getInteractionType() == AdBaseInfo.InteractionType.DOWNLOAD) {
            this.renderAdInfo.setButtonText("下载");
        } else {
            this.renderAdInfo.setButtonText("去查看");
        }
        if (adBaseInfo.getDownloadAppInfo() != null) {
            this.renderAdInfo.setAppName(adBaseInfo.getDownloadAppInfo().getAppName());
            this.renderAdInfo.setAppAuthorName(adBaseInfo.getDownloadAppInfo().getAppDeveloper());
            this.renderAdInfo.setAppVersionName(adBaseInfo.getDownloadAppInfo().getAppVersion());
            this.renderAdInfo.setAppIconUrl(adBaseInfo.getDownloadAppInfo().getAppIconUrl());
        }
    }

    public void biddingSuccess() {
        WMAdNativePot wMAdNativePot;
        if (this.isBidding) {
            int i = this.adType;
            if (i == AdType.Reward) {
                WMAdRewardVideo wMAdRewardVideo = this.rewardVideoAd;
                if (wMAdRewardVideo != null) {
                    wMAdRewardVideo.sendWinNotificationWithInfo(null);
                    return;
                }
                return;
            }
            if (i == AdType.Splash) {
                WMAdSplashad wMAdSplashad = this.splashAd;
                if (wMAdSplashad != null) {
                    wMAdSplashad.sendWinNotificationWithInfo(null);
                    return;
                }
                return;
            }
            if (i == AdType.Interstitial) {
                WMAdInterstitial wMAdInterstitial = this.interstitialAd;
                if (wMAdInterstitial != null) {
                    wMAdInterstitial.sendWinNotificationWithInfo(null);
                    return;
                }
                return;
            }
            if (i == AdType.NativeExpress) {
                WMAdNativeExpress wMAdNativeExpress = this.nativeExpressAd;
                if (wMAdNativeExpress != null) {
                    wMAdNativeExpress.sendWinNotificationWithInfo(null);
                    return;
                }
                return;
            }
            if (i != AdType.RenderNative || (wMAdNativePot = this.nativeAd) == null) {
                return;
            }
            wMAdNativePot.sendWinNotificationWithInfo(null);
        }
    }

    public void bindMediaView(Context context, ViewGroup viewGroup, final CJMediaListener cJMediaListener) {
        WMVideoOption wMVideoOption = new WMVideoOption();
        wMVideoOption.setAutoPlay(true);
        wMVideoOption.setSilence(true ^ this.isVideoSound);
        viewGroup.addView(this.response.buildVideoView(wMVideoOption, new WMVideoListener() { // from class: cj.mobile.ad.WangMSDK.11
            @Override // p007cj.mobile.p015wm.common.nativepot.WMVideoListener
            public void onComplete() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoCompleted();
                }
            }

            @Override // p007cj.mobile.p015wm.common.nativepot.WMVideoListener
            public void onError(String str) {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoError("", str);
                }
            }

            @Override // p007cj.mobile.p015wm.common.nativepot.WMVideoListener
            public void onStart() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStart();
                }
            }

            @Override // p007cj.mobile.p015wm.common.nativepot.WMVideoListener
            public void onStop() {
                CJMediaListener cJMediaListener2 = cJMediaListener;
                if (cJMediaListener2 != null) {
                    cJMediaListener2.onVideoStop();
                }
            }
        }).getVideoView());
    }

    public View bindRenderView(Context context, View view, List<View> list, String str, int i, int i2, CJRenderListener cJRenderListener) {
        ViewGroup viewGroupBuildContainer = this.response.buildContainer();
        this.response.bindToAdContainer(viewGroupBuildContainer, view);
        this.response.registerClickableViews(list);
        this.response.notifyAdViewShow();
        return viewGroupBuildContainer;
    }

    public void destroyInterstitial() {
        WMAdInterstitial wMAdInterstitial = this.interstitialAd;
        if (wMAdInterstitial != null) {
            wMAdInterstitial.destroy();
        }
    }

    public void destroyNativeExpress() {
        WMAdNativeExpress wMAdNativeExpress = this.nativeExpressAd;
        if (wMAdNativeExpress != null) {
            wMAdNativeExpress.destroy();
        }
    }

    public void destroyRenderNative() {
        WMAdNativePot wMAdNativePot = this.nativeAd;
        if (wMAdNativePot != null) {
            wMAdNativePot.destroy();
        }
    }

    public void destroyReward() {
        WMAdRewardVideo wMAdRewardVideo = this.rewardVideoAd;
        if (wMAdRewardVideo != null) {
            wMAdRewardVideo.destroy();
        }
    }

    public void destroySplash() {
        this.handler.postDelayed(new Runnable() { // from class: cj.mobile.ad.WangMSDK.1
            @Override // java.lang.Runnable
            public void run() {
                if (WangMSDK.this.splashAd != null) {
                    WangMSDK.this.splashAd.destroy();
                }
            }
        }, 1000L);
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

    public String getOaid(Context context) {
        String oaid;
        try {
            oaid = DeviceIdentifierHelper.getOaid(context);
        } catch (Exception e) {
            e = e;
            oaid = "";
        }
        try {
            LogUtils.logI("wm-getoaid", "get-" + oaid);
        } catch (Exception e2) {
            e = e2;
            LogUtils.logI("wm-getoaid", e.getMessage());
        }
        return oaid;
    }

    public int getPriceCpm() {
        return this.priceCpm;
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
        final long jCurrentTimeMillis = System.currentTimeMillis();
        new WMAdSdk.Builder().setToken(str2).setkey(str).enablePersonalized(!Common.offPersonal).enableSensor(Common.isOpenShake).setPrivateController(new WMCustomPrivateController() { // from class: cj.mobile.ad.WangMSDK.2
            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public String getDevOaid() {
                return Common.oaid;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUseAppList() {
                return Common.isCanUseAppList;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUseBootId() {
                return !Common.privacyCompliance;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUseLocation() {
                return !Common.privacyCompliance;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUseOaid() {
                return Common.isCanGetOaid;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUsePhoneState() {
                return !Common.privacyCompliance;
            }

            @Override // p007cj.mobile.p015wm.appsdkdex.WMCustomPrivateController
            public boolean isCanUseWifiState() {
                return !Common.privacyCompliance;
            }
        }).build(context).init(new WMAdSdk.IInitCallback() { // from class: cj.mobile.ad.WangMSDK.3
            @Override // cj.mobile.wm.appsdkdex.WMAdSdk.IInitCallback
            public void onFail(String str3) {
                Common.isInitSuccessWM = 2;
                LogUtils.logV("init-wm", "error-" + str3 + "-version-" + new WangMCode().getVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }

            @Override // cj.mobile.wm.appsdkdex.WMAdSdk.IInitCallback
            public void onSuccess() {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Common.isInitSuccessWM = 1;
                LogUtils.logV("init-wm", "success-version-" + new WangMCode().getVersion() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }
        });
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        HttpUtils.httpTaskRequest(this.plat, str2, str3);
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, this.plat + "-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            WMAdInterstitial wMAdInterstitial = new WMAdInterstitial(new WMAdSlot.Builder().setSlotId(str2).setMuted(!this.isVideoSound).builder(), new XAdInterstitialListener() { // from class: cj.mobile.ad.WangMSDK.7
                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdInterstitialListener
                public void onAdClose() {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadFail(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadSuccess() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdRequest() {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    if (WangMSDK.this.interstitialAd == null) {
                        HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "ad=null");
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                            return;
                        }
                        return;
                    }
                    if (WangMSDK.this.isBidding) {
                        if (WangMSDK.this.interstitialAd.getECPM() < WangMSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-" + WangMSDK.this.interstitialAd.getECPM() + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError(WangMSDK.this.plat, str2);
                            return;
                        }
                        WangMSDK wangMSDK = WangMSDK.this;
                        wangMSDK.priceCpm = wangMSDK.interstitialAd.getECPM();
                    }
                    WangMSDK wangMSDK2 = WangMSDK.this;
                    wangMSDK2.priceCpm = (int) (((double) wangMSDK2.priceCpm) * (((double) (10000 - WangMSDK.this.deduct)) / 10000.0d));
                    if (WangMSDK.this.interstitialAd.getAdInfo() != null) {
                        Object obj = WangMSDK.this.interstitialAd.getAdInfo().get("crid");
                        Object obj2 = WangMSDK.this.interstitialAd.getAdInfo().get("adTitle");
                        Object obj3 = WangMSDK.this.interstitialAd.getAdInfo().get("AdDescription");
                        Object obj4 = WangMSDK.this.interstitialAd.getAdInfo().get("materialUrls");
                        if (obj != null) {
                            WangMSDK.this.resId = obj.toString();
                        }
                        if (obj2 != null) {
                            WangMSDK.this.title = obj2.toString();
                        }
                        if (obj3 != null) {
                            WangMSDK.this.desc = obj3.toString();
                        }
                        if (obj4 != null) {
                            WangMSDK.this.imageUrl = obj4.toString();
                        }
                    }
                    HttpUtils.httpTaskSuccess(WangMSDK.this.plat, WangMSDK.this.priceCpm, WangMSDK.this.deduct, str2, str3, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(WangMSDK.this.plat, str2, WangMSDK.this.priceCpm);
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onClick() {
                    HttpUtils.httpTaskClick(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onExposure() {
                    String requestId;
                    try {
                        requestId = WangMSDK.this.interstitialAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3, requestId, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdInterstitialListener
                public void onExposureFailed(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onNoAd(String str5) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                    }
                    LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, WangMSDK.this.plat + "-" + str2 + "-" + str5);
                }
            });
            this.interstitialAd = wMAdInterstitial;
            wMAdInterstitial.load();
            return;
        }
        HttpUtils.httpTaskError(this.plat, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(this.plat, str2, str3);
        this.listener = newLoadItemListener;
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
        LogUtils.logV(str4, this.plat + "-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.nativeExpressAd = new WMAdNativeExpress(new WMAdSlot.Builder().setSlotId(str2).setMuted(!this.isVideoSound).setAdSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).builder(), new XAdNativeExpressListener() { // from class: cj.mobile.ad.WangMSDK.9
                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener
                public void onADIsVideo(boolean z) {
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener
                public void onAdClose() {
                    cJNativeExpressListener.onClose(WangMSDK.this.nativeExpressView);
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadFail(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadSuccess() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdRequest() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onClick() {
                    HttpUtils.httpTaskClick(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3);
                    cJNativeExpressListener.onClick(WangMSDK.this.nativeExpressView);
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onExposure() {
                    String requestId;
                    try {
                        requestId = WangMSDK.this.nativeExpressAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3, requestId, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    cJNativeExpressListener.onShow(WangMSDK.this.nativeExpressView);
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onNoAd(String str5) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, str5);
                    LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "---" + str5);
                    newLoadItemListener.onError(WangMSDK.this.plat, str2);
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener
                public void onRenderFailed(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdNativeExpressListener
                public void onRenderSuccess(View view, int i3, int i4) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    if (view == null) {
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "---list.size()=0");
                        newLoadItemListener.onError(WangMSDK.this.plat, str2);
                        return;
                    }
                    WangMSDK.this.nativeExpressView = view;
                    if (WangMSDK.this.isBidding) {
                        if (WangMSDK.this.nativeExpressAd.getECPM() < WangMSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                                return;
                            }
                            return;
                        }
                        WangMSDK wangMSDK = WangMSDK.this;
                        wangMSDK.priceCpm = wangMSDK.nativeExpressAd.getECPM();
                    }
                    WangMSDK wangMSDK2 = WangMSDK.this;
                    wangMSDK2.priceCpm = (int) (((double) wangMSDK2.priceCpm) * (((double) (10000 - WangMSDK.this.deduct)) / 10000.0d));
                    if (WangMSDK.this.nativeExpressAd.getAdInfo() != null) {
                        Object obj = WangMSDK.this.nativeExpressAd.getAdInfo().get("crid");
                        Object obj2 = WangMSDK.this.nativeExpressAd.getAdInfo().get("adTitle");
                        Object obj3 = WangMSDK.this.nativeExpressAd.getAdInfo().get("AdDescription");
                        Object obj4 = WangMSDK.this.nativeExpressAd.getAdInfo().get("materialUrls");
                        if (obj != null) {
                            WangMSDK.this.resId = obj.toString();
                        }
                        if (obj2 != null) {
                            WangMSDK.this.title = obj2.toString();
                        }
                        if (obj3 != null) {
                            WangMSDK.this.desc = obj3.toString();
                        }
                        if (obj4 != null) {
                            WangMSDK.this.imageUrl = obj4.toString();
                        }
                    }
                    HttpUtils.httpTaskSuccess(WangMSDK.this.plat, WangMSDK.this.priceCpm, WangMSDK.this.deduct, str2, str3, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    newLoadItemListener.onLoad(WangMSDK.this.plat, str2, WangMSDK.this.priceCpm);
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str2);
        }
    }

    public void loadRenderNative(final Context context, final String str, final String str2, final String str3, final CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(this.plat, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "RenderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, this.plat + "-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            WMAdNativePot wMAdNativePot = new WMAdNativePot(new WMAdSlot.Builder().setSlotId(str2).setMuted(!this.isVideoSound).builder(), new XAdNativePotListener() { // from class: cj.mobile.ad.WangMSDK.10
                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadFail(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadSuccess() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdRequest() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onClick() {
                    HttpUtils.httpTaskClick(context, str, WangMSDK.this.plat, str, WangMSDK.this.priceCpm, WangMSDK.this.deduct, "", str3);
                    CJRenderListener cJRenderListener2 = cJRenderListener;
                    if (cJRenderListener2 != null) {
                        cJRenderListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onExposure() {
                    String requestId;
                    try {
                        requestId = WangMSDK.this.nativeAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3, requestId, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    cJRenderListener.onShow();
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdNativePotListener
                public void onNativePresent(NativeWMResponse nativeWMResponse) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    if (nativeWMResponse == null) {
                        HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "nativeWMResponse=null");
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "---nativeWMResponse=null");
                        newLoadItemListener.onError(WangMSDK.this.plat, str2);
                        return;
                    }
                    if (nativeWMResponse.getBaseInfo() != null && nativeWMResponse.getBaseInfo().getMaterialType() == AdBaseInfo.MaterialType.HTML) {
                        HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "BaseInfo=null|Type=html");
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "---BaseInfo=null|Type=html");
                        newLoadItemListener.onError(WangMSDK.this.plat, str2);
                        return;
                    }
                    WangMSDK.this.response = nativeWMResponse;
                    if (WangMSDK.this.isBidding) {
                        if (WangMSDK.this.nativeAd.getECPM() < WangMSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                                return;
                            }
                            return;
                        }
                        WangMSDK wangMSDK = WangMSDK.this;
                        wangMSDK.priceCpm = wangMSDK.nativeAd.getECPM();
                    }
                    WangMSDK wangMSDK2 = WangMSDK.this;
                    wangMSDK2.priceCpm = (int) (((double) wangMSDK2.priceCpm) * (((double) (10000 - WangMSDK.this.deduct)) / 10000.0d));
                    if (nativeWMResponse.getBaseInfo() != null) {
                        WangMSDK.this.resId = nativeWMResponse.getBaseInfo().getCrid();
                        WangMSDK.this.title = nativeWMResponse.getBaseInfo().getTitle();
                        WangMSDK.this.desc = nativeWMResponse.getBaseInfo().getDesc();
                        WangMSDK.this.imageUrl = nativeWMResponse.getBaseInfo().getImageUrl();
                        WangMSDK wangMSDK3 = WangMSDK.this;
                        wangMSDK3.setBean(wangMSDK3.response.getBaseInfo());
                    }
                    HttpUtils.httpTaskSuccess(WangMSDK.this.plat, WangMSDK.this.priceCpm, WangMSDK.this.deduct, str2, str3, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    newLoadItemListener.onLoad(WangMSDK.this.plat, str2, WangMSDK.this.priceCpm);
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onNoAd(String str5) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, str5);
                    LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "---" + str5);
                    newLoadItemListener.onError(WangMSDK.this.plat, str2);
                }
            });
            this.nativeAd = wMAdNativePot;
            wMAdNativePot.loadAd();
            return;
        }
        HttpUtils.httpTaskError(this.plat, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str2);
        }
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(this.plat, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, this.plat + "-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            WMAdRewardVideo wMAdRewardVideo = new WMAdRewardVideo(new WMAdSlot.Builder().setSlotId(str2).setMuted(!this.isVideoSound).setOrientation(2).builder(), new XAdRewardVideoListener() { // from class: cj.mobile.ad.WangMSDK.8
                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onAdClose() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClose();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadFail(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadSuccess() {
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onAdLoad() {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    if (WangMSDK.this.rewardVideoAd == null) {
                        HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "AD=null");
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                            return;
                        }
                        return;
                    }
                    if (WangMSDK.this.isBidding) {
                        if (WangMSDK.this.rewardVideoAd.getECPM() < WangMSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-" + WangMSDK.this.rewardVideoAd.getECPM() + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError(WangMSDK.this.plat, str2);
                            return;
                        }
                        WangMSDK wangMSDK = WangMSDK.this;
                        wangMSDK.priceCpm = wangMSDK.rewardVideoAd.getECPM();
                    }
                    WangMSDK wangMSDK2 = WangMSDK.this;
                    wangMSDK2.priceCpm = (int) (((double) wangMSDK2.priceCpm) * (((double) (10000 - WangMSDK.this.deduct)) / 10000.0d));
                    if (WangMSDK.this.rewardVideoAd.getAdInfo() != null) {
                        Object obj = WangMSDK.this.rewardVideoAd.getAdInfo().get("crid");
                        Object obj2 = WangMSDK.this.rewardVideoAd.getAdInfo().get("adTitle");
                        Object obj3 = WangMSDK.this.rewardVideoAd.getAdInfo().get("AdDescription");
                        Object obj4 = WangMSDK.this.rewardVideoAd.getAdInfo().get("materialUrls");
                        if (obj != null) {
                            WangMSDK.this.resId = obj.toString();
                        }
                        if (obj2 != null) {
                            WangMSDK.this.title = obj2.toString();
                        }
                        if (obj3 != null) {
                            WangMSDK.this.desc = obj3.toString();
                        }
                        if (obj4 != null) {
                            WangMSDK.this.imageUrl = obj4.toString();
                        }
                    }
                    HttpUtils.httpTaskSuccess(WangMSDK.this.plat, WangMSDK.this.priceCpm, WangMSDK.this.deduct, str2, str3, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(WangMSDK.this.plat, str2, WangMSDK.this.priceCpm);
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdRequest() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onClick() {
                    HttpUtils.httpTaskClick(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onExposure() {
                    String requestId;
                    try {
                        requestId = WangMSDK.this.rewardVideoAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3, requestId, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onShow();
                        cJRewardListener.onVideoStart();
                    }
                    if (!WangMSDK.this.isServiceShow || WangMSDK.this.userId == null || WangMSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.WangMSDK.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(str + str3 + jCurrentTimeMillis + WangMSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C18848 c18848 = C18848.this;
                            httpUtils.httpRewardService(context, jCurrentTimeMillis, str, WangMSDK.this.userId, WangMSDK.this.extend, str3, md5);
                        }
                    });
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onExposureFailed(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onNoAd(String str5) {
                    LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-" + str5);
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onRewarded(boolean z, Bundle bundle) {
                    if (!WangMSDK.this.isServiceShow && WangMSDK.this.userId != null && !WangMSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, WangMSDK.this.userId, WangMSDK.this.extend, str3, Utils.getMD5(str + str3 + jCurrentTimeMillis + WangMSDK.this.userId + Common.getSecret()));
                    }
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onReward(Utils.getMD5(str3 + Common.getSecret()));
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onVideoComplete() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onVideoEnd();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdRewardVideoListener
                public void onVideoError(String str5) {
                }
            });
            this.rewardVideoAd = wMAdRewardVideo;
            wMAdRewardVideo.load();
            return;
        }
        HttpUtils.httpTaskError(this.plat, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str2);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final int i, final int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(this.plat, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        this.isCallBack = false;
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.WangMSDK.5
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessWM == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str2;
                WangMSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                WangMSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.WangMSDK.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC18815 runnableC18815 = RunnableC18815.this;
                        WangMSDK.this.loadSplashTemp(context, str, str2, str3, i, i2, cJSplashListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadSplashTemp(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, this.plat + "-" + str2);
        if (Common.isInitSuccessWM == 2) {
            if (this.isCallBack) {
                return;
            }
            this.isCallBack = true;
            HttpUtils.httpTaskError(this.plat, str2, str3, "初始化失败");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-初始化失败");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str2);
                return;
            }
            return;
        }
        if (context != null) {
            WMAdSlot wMAdSlotBuilder = new WMAdSlot.Builder().setSlotId(str2).setAdSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).setCountDownDuration(this.countDownTime).builder();
            WMAdSplashad wMAdSplashad = new WMAdSplashad();
            this.splashAd = wMAdSplashad;
            wMAdSplashad.load(wMAdSlotBuilder, new XAdSplashListener() { // from class: cj.mobile.ad.WangMSDK.6
                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener
                public void onAdDismissed() {
                    cJSplashListener.onClose();
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadFail(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdDownloadSuccess() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onAdRequest() {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    if (WangMSDK.this.splashAd == null) {
                        HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "ad=null");
                        LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                            return;
                        }
                        return;
                    }
                    if (WangMSDK.this.isBidding) {
                        if (WangMSDK.this.splashAd.getECPM() < WangMSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-" + WangMSDK.this.splashAd.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(WangMSDK.this.plat, str2);
                                return;
                            }
                            return;
                        }
                        WangMSDK wangMSDK = WangMSDK.this;
                        wangMSDK.priceCpm = wangMSDK.splashAd.getECPM();
                    }
                    if (WangMSDK.this.splashAd.getAdInfo() != null) {
                        Map adInfo = WangMSDK.this.splashAd.getAdInfo();
                        Object obj = adInfo.get("crid");
                        Object obj2 = adInfo.get("adTitle");
                        Object obj3 = adInfo.get("AdDescription");
                        Object obj4 = adInfo.get("materialUrls");
                        if (obj != null) {
                            WangMSDK.this.resId = obj.toString();
                        }
                        if (obj2 != null) {
                            WangMSDK.this.title = obj2.toString();
                        }
                        if (obj3 != null) {
                            WangMSDK.this.desc = obj3.toString();
                        }
                        if (obj4 != null) {
                            WangMSDK.this.imageUrl = obj4.toString();
                        }
                    }
                    WangMSDK wangMSDK2 = WangMSDK.this;
                    wangMSDK2.priceCpm = (int) (((double) wangMSDK2.priceCpm) * (((double) (10000 - WangMSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(WangMSDK.this.plat, WangMSDK.this.priceCpm, WangMSDK.this.deduct, str2, str3, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(WangMSDK.this.plat, str2, WangMSDK.this.priceCpm);
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener
                public void onAdZoomOut() {
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener
                public void onAdZoomOutClick() {
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener
                public void onAdZoomOutDismissed() {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onClick() {
                    HttpUtils.httpTaskClick(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onExposure() {
                    String requestId;
                    try {
                        requestId = WangMSDK.this.splashAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, WangMSDK.this.plat, str2, WangMSDK.this.priceCpm, WangMSDK.this.deduct, WangMSDK.this.userId, str3, requestId, WangMSDK.this.imageUrl, WangMSDK.this.resId);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                @Override // p007cj.mobile.p015wm.common.Ilistener.XAdSplashListener
                public void onExposureFailed(String str5) {
                }

                @Override // p007cj.mobile.p015wm.common.Ibase.XAdBaseListener
                public void onNoAd(String str5) {
                    if (WangMSDK.this.isCallBack) {
                        return;
                    }
                    WangMSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(WangMSDK.this.plat, str2, str3, str5);
                    LogUtils.logV(WangMSDK.this.adTypeStr, WangMSDK.this.plat + "-" + str2 + "-" + str5);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(WangMSDK.this.plat, str2);
                    }
                }
            });
            return;
        }
        if (this.isCallBack) {
            return;
        }
        this.isCallBack = true;
        HttpUtils.httpTaskError(this.plat, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str2);
        }
    }

    public WangMSDK setCountDownTime(int i) {
        this.countDownTime = i;
        return this;
    }

    public WangMSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public WangMSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public WangMSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public WangMSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public WangMSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public WangMSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Activity activity) {
        WMAdInterstitial wMAdInterstitial = this.interstitialAd;
        if (wMAdInterstitial != null) {
            wMAdInterstitial.show(activity);
        }
    }

    public void showReward(Activity activity) {
        WMAdRewardVideo wMAdRewardVideo = this.rewardVideoAd;
        if (wMAdRewardVideo != null) {
            wMAdRewardVideo.show(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        WMAdSplashad wMAdSplashad = this.splashAd;
        if (wMAdSplashad != null) {
            wMAdSplashad.show(viewGroup);
        }
    }
}
