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
import com.anythink.banner.api.ATBannerExListener;
import com.anythink.banner.api.ATBannerView;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.interstitial.api.ATInterstitial;
import com.anythink.interstitial.api.ATInterstitialListener;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeAdView;
import com.anythink.nativead.api.ATNativeDislikeListener;
import com.anythink.nativead.api.ATNativeEventExListener;
import com.anythink.nativead.api.ATNativeNetworkListener;
import com.anythink.nativead.api.NativeAd;
import com.anythink.rewardvideo.api.ATRewardVideoAd;
import com.anythink.rewardvideo.api.ATRewardVideoListener;
import com.anythink.splashad.api.ATSplashAd;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashAdListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.codeUtil.TaKuCode;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class TaKuSDK {
    public int adType;
    public String adTypeStr;
    public ATNative atNative;
    public ATBannerView bannerView;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public ATInterstitial interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public NativeAd nativeAd;
    public ATNativeAdView nativeAdView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public ATRewardVideoAd rewardVideoAd;
    public ATSplashAd splashAd;
    public String userId;
    public final String plat = Common.tkStr;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.TaKuSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (TaKuSDK.this.isCallBack) {
                return;
            }
            TaKuSDK.this.isCallBack = true;
            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.tkStr, str, TaKuSDK.this.requestId, "timeOut");
            TaKuSDK.this.listener.onError(Common.tkStr, str);
        }
    };

    public void destroy() {
    }

    public void destroyBanner() {
        ATBannerView aTBannerView = this.bannerView;
        if (aTBannerView != null) {
            aTBannerView.destroy();
        }
    }

    public void destroyInterstitial() {
    }

    public void destroyNativeExpress() {
        ATNativeAdView aTNativeAdView = this.nativeAdView;
        if (aTNativeAdView != null) {
            aTNativeAdView.destory();
        }
    }

    public void destroyReward() {
    }

    public View getNativeExpressView() {
        return this.nativeAdView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public void init(final Context context, final String str, final String str2) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TaKuSDK.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Common.privacyCompliance) {
                    ATSDK.deniedUploadDeviceInfo("mac", "wifi_name");
                }
                ATSDK.init(context, str, str2);
                if (Common.offPersonal) {
                    ATSDK.setPersonalizedAdStatus(2);
                }
                Common.isInitSuccessTK = 1;
                LogUtils.logV("init-tk", "version-" + new TaKuCode().getVersionCode() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public boolean isBidding() {
        return this.isBidding;
    }

    public void loadBanner(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.tkStr, str3, str2);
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
        LogUtils.logV(str4, "tk-" + str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.tkStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        ATBannerView aTBannerView = new ATBannerView(context);
        this.bannerView = aTBannerView;
        aTBannerView.setPlacementId(str3);
        this.bannerView.setLayoutParams(new ViewGroup.LayoutParams(i, i2 == 0 ? (int) (i / 6.4f) : i2));
        this.bannerView.setBannerAdListener(new ATBannerExListener() { // from class: cj.mobile.ad.TaKuSDK.7
            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerAutoRefreshFail(AdError adError) {
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerAutoRefreshed(ATAdInfo aTAdInfo) {
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerClicked(ATAdInfo aTAdInfo) {
                CJBannerListener cJBannerListener2 = cJBannerListener;
                if (cJBannerListener2 != null) {
                    cJBannerListener2.onClick();
                }
                HttpUtils.httpTaskClick(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2);
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerClose(ATAdInfo aTAdInfo) {
                CJBannerListener cJBannerListener2 = cJBannerListener;
                if (cJBannerListener2 != null) {
                    cJBannerListener2.onClose();
                }
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerFailed(AdError adError) {
                if (TaKuSDK.this.isCallBack) {
                    return;
                }
                LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-" + adError.getCode());
                TaKuSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.tkStr, str3, str2, adError.getCode());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.tkStr, str3);
                }
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerLoaded() {
                if (TaKuSDK.this.isCallBack) {
                    return;
                }
                TaKuSDK.this.isCallBack = true;
                if (TaKuSDK.this.isBidding && TaKuSDK.this.bannerView.checkAdStatus() != null && TaKuSDK.this.bannerView.checkAdStatus().getATTopAdInfo() != null) {
                    int ecpm = (int) TaKuSDK.this.bannerView.checkAdStatus().getATTopAdInfo().getEcpm(ATAdConst.CURRENCY.RMB_CENT);
                    if (ecpm < TaKuSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.tkStr, str3);
                            return;
                        }
                        return;
                    }
                    TaKuSDK.this.priceCpm = ecpm;
                }
                TaKuSDK taKuSDK = TaKuSDK.this;
                taKuSDK.priceCpm = (int) (((double) taKuSDK.priceCpm) * (((double) (10000 - TaKuSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.tkStr, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, str3, str2, "", "");
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.tkStr, str3, TaKuSDK.this.priceCpm);
                }
            }

            @Override // com.anythink.banner.api.ATBannerListener
            public void onBannerShow(ATAdInfo aTAdInfo) {
                CJBannerListener cJBannerListener2 = cJBannerListener;
                if (cJBannerListener2 != null) {
                    cJBannerListener2.onShow();
                }
                HttpUtils.httpTaskShow(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2, "", "", "");
            }

            @Override // com.anythink.banner.api.ATBannerExListener
            public void onDeeplinkCallback(boolean z, ATAdInfo aTAdInfo, boolean z2) {
            }

            @Override // com.anythink.banner.api.ATBannerExListener
            public void onDownloadConfirm(Context context2, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            }
        });
        this.bannerView.loadAd();
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        HttpUtils.httpTaskRequest(Common.tkStr, str3, str2);
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "tk-" + str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            ATInterstitial aTInterstitial = new ATInterstitial(context, str3);
            this.interstitialAd = aTInterstitial;
            aTInterstitial.setAdListener(new ATInterstitialListener() { // from class: cj.mobile.ad.TaKuSDK.4
                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdClicked(ATAdInfo aTAdInfo) {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                    HttpUtils.httpTaskClick(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2);
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdClose(ATAdInfo aTAdInfo) {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdLoadFail(AdError adError) {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-" + adError.getCode() + "-" + adError.getDesc());
                    TaKuSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.tkStr, str3, str2, adError.getCode());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tkStr, str3);
                    }
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdLoaded() {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    TaKuSDK.this.isCallBack = true;
                    if (TaKuSDK.this.isBidding && TaKuSDK.this.interstitialAd.checkAdStatus() != null && TaKuSDK.this.interstitialAd.checkAdStatus().getATTopAdInfo() != null) {
                        int ecpm = (int) TaKuSDK.this.interstitialAd.checkAdStatus().getATTopAdInfo().getEcpm(ATAdConst.CURRENCY.RMB_CENT);
                        if (ecpm < TaKuSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.tkStr, str3);
                                return;
                            }
                            return;
                        }
                        TaKuSDK.this.priceCpm = ecpm;
                    }
                    TaKuSDK taKuSDK = TaKuSDK.this;
                    taKuSDK.priceCpm = (int) (((double) taKuSDK.priceCpm) * (((double) (10000 - TaKuSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.tkStr, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.tkStr, str3, TaKuSDK.this.priceCpm);
                    }
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdShow(ATAdInfo aTAdInfo) {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                    HttpUtils.httpTaskShow(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2, "", "", "");
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdVideoEnd(ATAdInfo aTAdInfo) {
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdVideoError(AdError adError) {
                }

                @Override // com.anythink.interstitial.api.ATInterstitialListener
                public void onInterstitialAdVideoStart(ATAdInfo aTAdInfo) {
                }
            });
            this.interstitialAd.load();
            return;
        }
        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.tkStr, str3);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        HttpUtils.httpTaskRequest(Common.tkStr, str3, str2);
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "tk-" + str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.tkStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.atNative = new ATNative(context, str3, new ATNativeNetworkListener() { // from class: cj.mobile.ad.TaKuSDK.6
            @Override // com.anythink.nativead.api.ATNativeNetworkListener
            public void onNativeAdLoadFail(AdError adError) {
                if (TaKuSDK.this.isCallBack) {
                    return;
                }
                TaKuSDK.this.isCallBack = true;
                LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-" + adError.getCode() + "-" + adError.getDesc());
                HttpUtils.httpTaskError(Common.tkStr, str3, str2, adError.getCode());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.tkStr, str3);
                }
            }

            @Override // com.anythink.nativead.api.ATNativeNetworkListener
            public void onNativeAdLoaded() {
                if (TaKuSDK.this.isCallBack) {
                    return;
                }
                TaKuSDK.this.isCallBack = true;
                TaKuSDK taKuSDK = TaKuSDK.this;
                taKuSDK.nativeAd = taKuSDK.atNative.getNativeAd();
                if (TaKuSDK.this.nativeAd == null) {
                    LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-nativeAd=null");
                    HttpUtils.httpTaskError(Common.tkStr, str3, str2, "nativeAd=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tkStr, str3);
                        return;
                    }
                    return;
                }
                if (TaKuSDK.this.isBidding && TaKuSDK.this.nativeAd.getAdInfo() != null) {
                    int ecpm = (int) TaKuSDK.this.nativeAd.getAdInfo().getEcpm(ATAdConst.CURRENCY.RMB_CENT);
                    if (ecpm < TaKuSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.tkStr, str3);
                            return;
                        }
                        return;
                    }
                    TaKuSDK.this.priceCpm = ecpm;
                }
                TaKuSDK taKuSDK2 = TaKuSDK.this;
                taKuSDK2.priceCpm = (int) (((double) taKuSDK2.priceCpm) * (((double) (10000 - TaKuSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.tkStr, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, str3, str2, "", "");
                TaKuSDK.this.nativeAd.setNativeEventListener(new ATNativeEventExListener() { // from class: cj.mobile.ad.TaKuSDK.6.1
                    @Override // com.anythink.nativead.api.ATNativeEventListener
                    public void onAdClicked(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
                        CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                        if (cJNativeExpressListener2 != null) {
                            cJNativeExpressListener2.onClick(aTNativeAdView);
                        }
                        C18526 c18526 = C18526.this;
                        HttpUtils.httpTaskClick(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2);
                    }

                    @Override // com.anythink.nativead.api.ATNativeEventListener
                    public void onAdImpressed(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
                        CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                        if (cJNativeExpressListener2 != null) {
                            cJNativeExpressListener2.onShow(aTNativeAdView);
                        }
                        C18526 c18526 = C18526.this;
                        HttpUtils.httpTaskShow(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2, "", "", "");
                    }

                    @Override // com.anythink.nativead.api.ATNativeEventListener
                    public void onAdVideoEnd(ATNativeAdView aTNativeAdView) {
                    }

                    @Override // com.anythink.nativead.api.ATNativeEventListener
                    public void onAdVideoProgress(ATNativeAdView aTNativeAdView, int i3) {
                    }

                    @Override // com.anythink.nativead.api.ATNativeEventListener
                    public void onAdVideoStart(ATNativeAdView aTNativeAdView) {
                    }

                    @Override // com.anythink.nativead.api.ATNativeEventExListener
                    public void onDeeplinkCallback(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo, boolean z) {
                    }
                });
                TaKuSDK.this.nativeAd.setDislikeCallbackListener(new ATNativeDislikeListener() { // from class: cj.mobile.ad.TaKuSDK.6.2
                    @Override // com.anythink.nativead.api.ATNativeDislikeListener
                    public void onAdCloseButtonClick(ATNativeAdView aTNativeAdView, ATAdInfo aTAdInfo) {
                        CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                        if (cJNativeExpressListener2 != null) {
                            cJNativeExpressListener2.onClose(aTNativeAdView);
                        }
                    }
                });
                TaKuSDK.this.nativeAdView = new ATNativeAdView(context);
                TaKuSDK.this.nativeAd.renderAdContainer(TaKuSDK.this.nativeAdView, null);
                TaKuSDK.this.nativeAd.prepare(TaKuSDK.this.nativeAdView, null);
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.tkStr, str3, TaKuSDK.this.priceCpm);
                }
            }
        });
        HashMap map = new HashMap();
        map.put(ATAdConst.KEY.AD_WIDTH, Integer.valueOf(i));
        map.put(ATAdConst.KEY.AD_HEIGHT, Integer.valueOf(i2));
        this.atNative.setLocalExtra(map);
        this.atNative.makeAdRequest();
    }

    public void loadRewardVideo(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        HttpUtils.httpTaskRequest(Common.tkStr, str3, str2);
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "tk-" + str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, 3500L);
            ATRewardVideoAd aTRewardVideoAd = new ATRewardVideoAd(context, str3);
            this.rewardVideoAd = aTRewardVideoAd;
            aTRewardVideoAd.setAdListener(new ATRewardVideoListener() { // from class: cj.mobile.ad.TaKuSDK.5
                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onReward(ATAdInfo aTAdInfo) {
                    if (!TaKuSDK.this.isServiceShow && TaKuSDK.this.userId != null && !TaKuSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, TaKuSDK.this.userId, TaKuSDK.this.extend, str2, Utils.getMD5(str + str2 + jCurrentTimeMillis + TaKuSDK.this.userId + Common.getSecret()));
                    }
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onReward(Utils.getMD5(str2 + Common.getSecret()));
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdClosed(ATAdInfo aTAdInfo) {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClose();
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdFailed(AdError adError) {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    TaKuSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.tkStr, str3, str2, adError.getCode());
                    LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-" + adError.getDesc() + "-" + adError.getDesc());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tkStr, str3);
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdLoaded() {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    TaKuSDK.this.isCallBack = true;
                    if (TaKuSDK.this.isBidding && TaKuSDK.this.rewardVideoAd.checkAdStatus() != null && TaKuSDK.this.rewardVideoAd.checkAdStatus().getATTopAdInfo() != null) {
                        int ecpm = (int) TaKuSDK.this.rewardVideoAd.checkAdStatus().getATTopAdInfo().getEcpm(ATAdConst.CURRENCY.RMB_CENT);
                        if (ecpm < TaKuSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.tkStr, str3);
                                return;
                            }
                            return;
                        }
                        TaKuSDK.this.priceCpm = ecpm;
                    }
                    TaKuSDK taKuSDK = TaKuSDK.this;
                    taKuSDK.priceCpm = (int) (((double) taKuSDK.priceCpm) * (((double) (10000 - TaKuSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.tkStr, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.tkStr, str3, TaKuSDK.this.priceCpm);
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdPlayClicked(ATAdInfo aTAdInfo) {
                    HttpUtils.httpTaskClick(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClick();
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdPlayEnd(ATAdInfo aTAdInfo) {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onVideoEnd();
                    }
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdPlayFailed(AdError adError, ATAdInfo aTAdInfo) {
                }

                @Override // com.anythink.rewardvideo.api.ATRewardVideoListener
                public void onRewardedVideoAdPlayStart(ATAdInfo aTAdInfo) {
                    HttpUtils.httpTaskShow(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2, "", "", "");
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onShow();
                        cJRewardListener.onVideoStart();
                    }
                    if (!TaKuSDK.this.isServiceShow || TaKuSDK.this.userId == null || TaKuSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TaKuSDK.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(str + str2 + jCurrentTimeMillis + TaKuSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C18515 c18515 = C18515.this;
                            httpUtils.httpRewardService(context, jCurrentTimeMillis, str, TaKuSDK.this.userId, TaKuSDK.this.extend, str2, md5);
                        }
                    });
                }
            });
            this.rewardVideoAd.load();
            return;
        }
        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.tkStr, str3);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        HttpUtils.httpTaskRequest(Common.tkStr, str3, str2);
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "tk-" + str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.tkStr, str3);
                return;
            }
            return;
        }
        if (Common.isOpenShake) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            ATSplashAd aTSplashAd = new ATSplashAd(context, str3, new ATSplashAdListener() { // from class: cj.mobile.ad.TaKuSDK.3
                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdClick(ATAdInfo aTAdInfo) {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                    HttpUtils.httpTaskClick(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2);
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdDismiss(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo) {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoadTimeout() {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-TimeOut");
                    TaKuSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.tkStr, str3, str2, "TimeOut");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tkStr, str3);
                    }
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoaded(boolean z) {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    TaKuSDK.this.isCallBack = true;
                    if (TaKuSDK.this.splashAd == null) {
                        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "splashAd=null");
                        LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-splashAd=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.tkStr, str3);
                            return;
                        }
                        return;
                    }
                    if (TaKuSDK.this.isBidding) {
                        ATAdStatusInfo aTAdStatusInfoCheckAdStatus = TaKuSDK.this.splashAd.checkAdStatus();
                        if (aTAdStatusInfoCheckAdStatus == null) {
                            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "adStatusInfo=null");
                            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-adStatusInfo=null");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.tkStr, str3);
                                return;
                            }
                            return;
                        }
                        ATAdInfo aTTopAdInfo = aTAdStatusInfoCheckAdStatus.getATTopAdInfo();
                        if (aTTopAdInfo == null) {
                            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "adinfo=null");
                            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-adinfo=null");
                            NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                            if (newLoadItemListener4 != null) {
                                newLoadItemListener4.onError(Common.tkStr, str3);
                                return;
                            }
                            return;
                        }
                        int ecpm = (int) aTTopAdInfo.getEcpm(ATAdConst.CURRENCY.RMB_CENT);
                        if (ecpm < TaKuSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.tkStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener5 = newLoadItemListener;
                            if (newLoadItemListener5 != null) {
                                newLoadItemListener5.onError(Common.tkStr, str3);
                                return;
                            }
                            return;
                        }
                        TaKuSDK.this.priceCpm = ecpm;
                    }
                    TaKuSDK taKuSDK = TaKuSDK.this;
                    taKuSDK.priceCpm = (int) (((double) taKuSDK.priceCpm) * (((double) (10000 - TaKuSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.tkStr, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener6 = newLoadItemListener;
                    if (newLoadItemListener6 != null) {
                        newLoadItemListener6.onLoad(Common.tkStr, str3, TaKuSDK.this.priceCpm);
                    }
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdShow(ATAdInfo aTAdInfo) {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                    HttpUtils.httpTaskShow(context, str, Common.tkStr, str3, TaKuSDK.this.priceCpm, TaKuSDK.this.deduct, TaKuSDK.this.userId, str2, "", "", "");
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onNoAdError(AdError adError) {
                    if (TaKuSDK.this.isCallBack) {
                        return;
                    }
                    LogUtils.logV(TaKuSDK.this.adTypeStr, "tk-" + str3 + "-" + adError.getCode() + "-" + adError.getDesc());
                    TaKuSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.tkStr, str3, str2, adError.getCode());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.tkStr, str3);
                    }
                }
            }, 3000);
            this.splashAd = aTSplashAd;
            aTSplashAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.tkStr, str3, str2, "shake=false,off");
        LogUtils.logV(this.adTypeStr, "tk-" + str3 + "-shake=false,off");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.tkStr, str3);
        }
    }

    public TaKuSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public TaKuSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public TaKuSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public TaKuSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public TaKuSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        ATBannerView aTBannerView = this.bannerView;
        if (aTBannerView != null) {
            viewGroup.addView(aTBannerView);
        }
    }

    public void showInterstitial(Activity activity) {
        ATInterstitial aTInterstitial = this.interstitialAd;
        if (aTInterstitial != null) {
            aTInterstitial.show(activity);
        }
    }

    public void showReward(Activity activity) {
        ATRewardVideoAd aTRewardVideoAd = this.rewardVideoAd;
        if (aTRewardVideoAd != null) {
            aTRewardVideoAd.show(activity);
        }
    }

    public void showSplash(Activity activity, ViewGroup viewGroup) {
        ATSplashAd aTSplashAd = this.splashAd;
        if (aTSplashAd != null) {
            aTSplashAd.show(activity, viewGroup);
        }
    }
}
