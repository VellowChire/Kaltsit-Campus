package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import cj.mobile.zy.ad.BannerAd;
import cj.mobile.zy.ad.BannerAdListener;
import cj.mobile.zy.ad.InterstitialAd;
import cj.mobile.zy.ad.InterstitialAdListener;
import cj.mobile.zy.ad.LYAd;
import cj.mobile.zy.ad.LYAdSdkController;
import cj.mobile.zy.ad.NativeAd;
import cj.mobile.zy.ad.NativeAdListener;
import cj.mobile.zy.ad.NativeAdResponse;
import cj.mobile.zy.ad.RewardItem;
import cj.mobile.zy.ad.RewardVideoAd;
import cj.mobile.zy.ad.RewardVideoAdListener;
import cj.mobile.zy.ad.SplashAd;
import cj.mobile.zy.ad.SplashAdListener;
import cj.mobile.zy.ad.internal.nativead.NativeAdEventListener;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.octopus.p1218ad.ADBidEvent;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.codeUtil.OctopusCode;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class OctopusSDK {
    public int adType;
    public String adTypeStr;
    public BannerAd bannerAd;
    public View bannerView;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public InterstitialAd interstitialAd;
    public CJInterstitialListener interstitialListener;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public NativeAd nativeAd;
    public View nativeExpressADView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public RewardVideoAd rewardVideoAd;
    public SplashAd splashAd;
    public String userId;
    public final String plat = Common.octopusStr;
    public String lossReason = "1002";
    public int countDownTime = 0;
    public String resId = "";
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.OctopusSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (OctopusSDK.this.isCallBack) {
                return;
            }
            OctopusSDK.this.isCallBack = true;
            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.octopusStr, str, OctopusSDK.this.requestId, "timeOut");
            OctopusSDK.this.listener.onError(Common.octopusStr, str);
        }
    };

    public void biddingFail(int i, String str) {
        BannerAd bannerAd;
        NativeAd nativeAd;
        RewardVideoAd rewardVideoAd;
        InterstitialAd interstitialAd;
        SplashAd splashAd;
        String str2 = str == Common.csjStr ? "CSJ" : str == "gdt" ? "GDT" : str == "ks" ? ADBidEvent.KUAISHOU : str == Common.sigStr ? ADBidEvent.SIGMOB : str == Common.bdStr ? "BAIDU" : str == Common.qumengStr ? ADBidEvent.QUMENG : "OTHER";
        int i2 = this.adType;
        if (i2 == AdType.Splash && (splashAd = this.splashAd) != null) {
            splashAd.sendLossNotice(i, this.lossReason, str2);
            return;
        }
        if (i2 == AdType.Interstitial && (interstitialAd = this.interstitialAd) != null) {
            interstitialAd.sendLossNotice(i, this.lossReason, str2);
            return;
        }
        if (i2 == AdType.Reward && (rewardVideoAd = this.rewardVideoAd) != null) {
            rewardVideoAd.sendLossNotice(i, this.lossReason, str2);
            return;
        }
        if (i2 == AdType.NativeExpress && (nativeAd = this.nativeAd) != null) {
            nativeAd.sendLossNotice(i, this.lossReason, str2);
        } else {
            if (i2 != AdType.Banner || (bannerAd = this.bannerAd) == null) {
                return;
            }
            bannerAd.sendLossNotice(i, this.lossReason, str2);
        }
    }

    public void biddingSuccess(int i) {
        BannerAd bannerAd;
        NativeAd nativeAd;
        RewardVideoAd rewardVideoAd;
        InterstitialAd interstitialAd;
        SplashAd splashAd;
        int i2 = this.adType;
        if (i2 == AdType.Splash && (splashAd = this.splashAd) != null) {
            splashAd.sendWinNotice(i);
            return;
        }
        if (i2 == AdType.Interstitial && (interstitialAd = this.interstitialAd) != null) {
            interstitialAd.sendWinNotice(i);
            return;
        }
        if (i2 == AdType.Reward && (rewardVideoAd = this.rewardVideoAd) != null) {
            rewardVideoAd.sendWinNotice(i);
            return;
        }
        if (i2 == AdType.NativeExpress && (nativeAd = this.nativeAd) != null) {
            nativeAd.sendWinNotice(i);
        } else {
            if (i2 != AdType.Banner || (bannerAd = this.bannerAd) == null) {
                return;
            }
            bannerAd.sendWinNotice(i);
        }
    }

    public void destroyBanner() {
        BannerAd bannerAd = this.bannerAd;
        if (bannerAd != null) {
            bannerAd.destroy();
        }
    }

    public void destroyInterstitial() {
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
    }

    public void destroyNativeExpress() {
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            nativeAd.destroy();
        }
    }

    public void destroyReward() {
        RewardVideoAd rewardVideoAd = this.rewardVideoAd;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
        }
    }

    public void destroySplash() {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressADView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public String getResId() {
        return this.resId;
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.OctopusSDK.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                LYAd.setLimitPersonalAds(Common.offPersonal);
                LYAd.init(context, str, new LYAdSdkController() { // from class: cj.mobile.ad.OctopusSDK.1.1
                    public String getOaid() {
                        return PhoneUtils.getOaid(context);
                    }

                    public boolean isCanUsePhoneState() {
                        return !Common.privacyCompliance;
                    }
                });
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Common.isInitSuccessZY = 1;
                LogUtils.logV("init-zy", "version-" + new OctopusCode().getVersionCode() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }
        });
    }

    public void loadBanner(final Activity activity, final String str, final String str2, final String str3, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str3;
        this.requestId = str2;
        this.context = activity;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "zy-" + str3);
        HttpUtils.httpTaskRequest(Common.octopusStr, str3, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            BannerAd bannerAd = new BannerAd(activity, str3, new BannerAdListener() { // from class: cj.mobile.ad.OctopusSDK.7
                public void onAdFailed(int i) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.octopusStr, str3, str2, Integer.valueOf(i));
                    LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str3 + "-" + i);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.octopusStr, str3);
                    }
                }

                public void onAdLoaded(NativeAdResponse nativeAdResponse) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    if (nativeAdResponse == null) {
                        HttpUtils.httpTaskError(Common.octopusStr, str3, str2, "ad=null");
                        LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str3 + "-ad=null");
                        OctopusSDK.this.lossReason = "1001";
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.octopusStr, str3);
                            return;
                        }
                        return;
                    }
                    if (OctopusSDK.this.isBidding) {
                        int price = nativeAdResponse.getPrice();
                        if (price < OctopusSDK.this.priceCpm) {
                            OctopusSDK.this.lossReason = "1001";
                            HttpUtils.httpTaskError(Common.octopusStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.octopusStr, str3);
                                return;
                            }
                            return;
                        }
                        OctopusSDK.this.priceCpm = price;
                    }
                    OctopusSDK octopusSDK = OctopusSDK.this;
                    octopusSDK.priceCpm = (int) (((double) octopusSDK.priceCpm) * (((double) (10000 - OctopusSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.octopusStr, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, str3, str2, "", OctopusSDK.this.resId);
                    nativeAdResponse.setNativeAdEventListener(new NativeAdEventListener() { // from class: cj.mobile.ad.OctopusSDK.7.1
                        public void onADExposed() {
                            String requestId;
                            try {
                                requestId = OctopusSDK.this.bannerAd.getRequestId();
                            } catch (Exception unused) {
                                requestId = "unknown";
                            }
                            String str5 = requestId;
                            C17867 c17867 = C17867.this;
                            Activity activity2 = activity;
                            String str6 = str;
                            String str7 = str3;
                            int i = OctopusSDK.this.priceCpm;
                            int i2 = OctopusSDK.this.deduct;
                            String str8 = OctopusSDK.this.userId;
                            C17867 c178672 = C17867.this;
                            HttpUtils.httpTaskShow(activity2, str6, Common.octopusStr, str7, i, i2, str8, str2, str5, "", OctopusSDK.this.resId);
                            cJBannerListener.onShow();
                        }

                        public void onAdClick() {
                            C17867 c17867 = C17867.this;
                            HttpUtils.httpTaskClick(activity, str, Common.octopusStr, str3, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str2);
                            cJBannerListener.onClick();
                        }

                        public void onAdClose() {
                            cJBannerListener.onClose();
                        }

                        public void onAdRenderFailed(int i) {
                            cJBannerListener.onClose();
                        }
                    });
                    OctopusSDK.this.bannerView = nativeAdResponse.getNativeView();
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.octopusStr, str3, OctopusSDK.this.priceCpm);
                    }
                }
            });
            this.bannerAd = bannerAd;
            bannerAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.octopusStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "zy-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.octopusStr, str3);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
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
        LogUtils.logV(str4, "zy-" + str2);
        HttpUtils.httpTaskRequest(Common.octopusStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            InterstitialAd interstitialAd = new InterstitialAd(context, str2, new InterstitialAdListener() { // from class: cj.mobile.ad.OctopusSDK.4
                public void onAdCacheLoaded(boolean z) {
                }

                public void onAdClicked() {
                    HttpUtils.httpTaskClick(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                public void onAdClosed() {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                public void onAdFailedToLoad(int i) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.octopusStr, str2, str3, Integer.valueOf(i));
                    LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-" + i);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.octopusStr, str2);
                    }
                }

                public void onAdLoaded() {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    if (OctopusSDK.this.interstitialAd == null) {
                        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "ad=null");
                        LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-ad=null");
                        OctopusSDK.this.lossReason = "1001";
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.octopusStr, str2);
                            return;
                        }
                        return;
                    }
                    if (OctopusSDK.this.isBidding) {
                        int price = OctopusSDK.this.interstitialAd.getPrice();
                        if (price < OctopusSDK.this.priceCpm) {
                            OctopusSDK.this.lossReason = "1001";
                            HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.octopusStr, str2);
                                return;
                            }
                            return;
                        }
                        OctopusSDK.this.priceCpm = price;
                    }
                    OctopusSDK octopusSDK = OctopusSDK.this;
                    octopusSDK.priceCpm = (int) (((double) octopusSDK.priceCpm) * (((double) (10000 - OctopusSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.octopusStr, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, str2, str3, "", OctopusSDK.this.resId);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.octopusStr, str2, OctopusSDK.this.priceCpm);
                    }
                }

                public void onAdShown() {
                    String requestId;
                    try {
                        requestId = OctopusSDK.this.interstitialAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3, requestId, "", OctopusSDK.this.resId);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }
            });
            this.interstitialAd = interstitialAd;
            interstitialAd.openAdInNativeBrowser(true);
            this.interstitialAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "zy-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.octopusStr, str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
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
        LogUtils.logV(str4, "zy-" + str2);
        HttpUtils.httpTaskRequest(Common.octopusStr, str2, str3);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            NativeAd nativeAd = new NativeAd(this.context, str2, new NativeAdListener() { // from class: cj.mobile.ad.OctopusSDK.6
                public void onAdFailed(int i3) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.octopusStr, str2, str3, Integer.valueOf(i3));
                    LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-" + i3);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.octopusStr, str2);
                    }
                }

                public void onAdLoaded(NativeAdResponse nativeAdResponse) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    if (nativeAdResponse == null) {
                        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "ad=null");
                        LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-ad=null");
                        OctopusSDK.this.lossReason = "1001";
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.octopusStr, str2);
                            return;
                        }
                        return;
                    }
                    if (OctopusSDK.this.isBidding) {
                        int price = nativeAdResponse.getPrice();
                        if (price < OctopusSDK.this.priceCpm) {
                            OctopusSDK.this.lossReason = "1001";
                            HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.octopusStr, str2);
                                return;
                            }
                            return;
                        }
                        OctopusSDK.this.priceCpm = price;
                    }
                    OctopusSDK octopusSDK = OctopusSDK.this;
                    octopusSDK.priceCpm = (int) (((double) octopusSDK.priceCpm) * (((double) (10000 - OctopusSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.octopusStr, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, str2, str3, "", OctopusSDK.this.resId);
                    nativeAdResponse.setNativeAdEventListener(new NativeAdEventListener() { // from class: cj.mobile.ad.OctopusSDK.6.1
                        public void onADExposed() {
                            String requestId;
                            try {
                                requestId = OctopusSDK.this.nativeAd.getRequestId();
                            } catch (Exception unused) {
                                requestId = "unknown";
                            }
                            String str5 = requestId;
                            C17856 c17856 = C17856.this;
                            Context context2 = context;
                            String str6 = str;
                            String str7 = str2;
                            int i3 = OctopusSDK.this.priceCpm;
                            int i4 = OctopusSDK.this.deduct;
                            String str8 = OctopusSDK.this.userId;
                            C17856 c178562 = C17856.this;
                            HttpUtils.httpTaskShow(context2, str6, Common.octopusStr, str7, i3, i4, str8, str3, str5, "", OctopusSDK.this.resId);
                            C17856 c178563 = C17856.this;
                            cJNativeExpressListener.onShow(OctopusSDK.this.nativeExpressADView);
                        }

                        public void onAdClick() {
                            C17856 c17856 = C17856.this;
                            HttpUtils.httpTaskClick(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3);
                            C17856 c178562 = C17856.this;
                            cJNativeExpressListener.onClick(OctopusSDK.this.nativeExpressADView);
                        }

                        public void onAdClose() {
                            C17856 c17856 = C17856.this;
                            cJNativeExpressListener.onClose(OctopusSDK.this.nativeExpressADView);
                        }

                        public void onAdRenderFailed(int i3) {
                            C17856 c17856 = C17856.this;
                            cJNativeExpressListener.onClose(OctopusSDK.this.nativeExpressADView);
                        }
                    });
                    OctopusSDK.this.nativeExpressADView = nativeAdResponse.getNativeView();
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.octopusStr, str2, OctopusSDK.this.priceCpm);
                    }
                }
            });
            this.nativeAd = nativeAd;
            nativeAd.openAdInNativeBrowser(true);
            this.nativeAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "zy-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.octopusStr, str2);
        }
    }

    public void loadRewardVideo(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = MediationConstant.RIT_TYPE_REWARD_VIDEO;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "zy-" + str2);
        HttpUtils.httpTaskRequest(Common.octopusStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            RewardVideoAd rewardVideoAd = new RewardVideoAd(context, str2, new RewardVideoAdListener() { // from class: cj.mobile.ad.OctopusSDK.5
                public void onRewardVideoAdClicked() {
                    HttpUtils.httpTaskClick(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClick();
                    }
                }

                public void onRewardVideoAdClosed() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onClose();
                    }
                }

                public void onRewardVideoAdComplete() {
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onVideoEnd();
                    }
                }

                public void onRewardVideoAdFailedToLoad(int i) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.octopusStr, str2, str3, Integer.valueOf(i));
                    LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-" + i);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.octopusStr, str2);
                    }
                }

                public void onRewardVideoAdLoaded() {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    if (OctopusSDK.this.rewardVideoAd == null) {
                        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "ad=null");
                        LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-ad=null");
                        OctopusSDK.this.lossReason = "1001";
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.octopusStr, str2);
                            return;
                        }
                        return;
                    }
                    if (OctopusSDK.this.isBidding) {
                        int price = OctopusSDK.this.rewardVideoAd.getPrice();
                        if (price < OctopusSDK.this.priceCpm) {
                            OctopusSDK.this.lossReason = "1001";
                            HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.octopusStr, str2);
                                return;
                            }
                            return;
                        }
                        OctopusSDK.this.priceCpm = price;
                    }
                    OctopusSDK octopusSDK = OctopusSDK.this;
                    octopusSDK.priceCpm = (int) (((double) octopusSDK.priceCpm) * (((double) (10000 - OctopusSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.octopusStr, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, str2, str3, "", OctopusSDK.this.resId);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.octopusStr, str2, OctopusSDK.this.priceCpm);
                    }
                }

                public void onRewardVideoAdShown() {
                    String requestId;
                    try {
                        requestId = OctopusSDK.this.rewardVideoAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3, requestId, "", OctopusSDK.this.resId);
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onShow();
                        cJRewardListener.onVideoStart();
                    }
                    if (!OctopusSDK.this.isServiceShow || OctopusSDK.this.userId == null || OctopusSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.OctopusSDK.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(str + str3 + jCurrentTimeMillis + OctopusSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C17845 c17845 = C17845.this;
                            httpUtils.httpRewardService(context, jCurrentTimeMillis, str, OctopusSDK.this.userId, OctopusSDK.this.extend, str3, md5);
                        }
                    });
                }

                public void onRewardVideoCached(boolean z) {
                }

                public void onRewarded(RewardItem rewardItem) {
                    if (!OctopusSDK.this.isServiceShow && OctopusSDK.this.userId != null && !OctopusSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, OctopusSDK.this.userId, OctopusSDK.this.extend, str3, Utils.getMD5(str + str3 + jCurrentTimeMillis + OctopusSDK.this.userId + Common.getSecret()));
                    }
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onReward(Utils.getMD5(str3 + Common.getSecret()));
                    }
                }
            });
            this.rewardVideoAd = rewardVideoAd;
            rewardVideoAd.openAdInNativeBrowser(true);
            this.rewardVideoAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "zy-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.octopusStr, str2);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.posId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "zy-" + str2);
        HttpUtils.httpTaskRequest(Common.octopusStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "zy-" + str2 + "-context=null");
            this.lossReason = "1001";
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.octopusStr, str2);
                return;
            }
            return;
        }
        if (Common.isOpenShake) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.splashAd = new SplashAd(context, str2, new SplashAdListener() { // from class: cj.mobile.ad.OctopusSDK.3
                public void onAdCacheLoaded(boolean z) {
                }

                public void onAdClicked() {
                    HttpUtils.httpTaskClick(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                public void onAdClosed() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }

                public void onAdFailedToLoad(int i) {
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.octopusStr, str2, str3, Integer.valueOf(i));
                    LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-" + i);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.octopusStr, str2);
                    }
                }

                public void onAdLoaded() {
                    Object obj;
                    if (OctopusSDK.this.isCallBack) {
                        return;
                    }
                    OctopusSDK.this.isCallBack = true;
                    if (OctopusSDK.this.splashAd == null) {
                        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "ad=null");
                        LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-ad=null");
                        OctopusSDK.this.lossReason = "1001";
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.octopusStr, str2);
                            return;
                        }
                        return;
                    }
                    if (OctopusSDK.this.isBidding) {
                        int price = OctopusSDK.this.splashAd.getPrice();
                        if (price < OctopusSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(OctopusSDK.this.adTypeStr, "zy-" + str2 + "-bidding-eCpm<后台设定");
                            OctopusSDK.this.lossReason = "1001";
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.octopusStr, str2);
                                return;
                            }
                            return;
                        }
                        OctopusSDK.this.priceCpm = price;
                    }
                    Map mediaExtraInfo = OctopusSDK.this.splashAd.getMediaExtraInfo();
                    if (mediaExtraInfo != null && (obj = mediaExtraInfo.get("resId")) != null) {
                        OctopusSDK.this.resId = (String) obj;
                    }
                    OctopusSDK octopusSDK = OctopusSDK.this;
                    octopusSDK.priceCpm = (int) (((double) octopusSDK.priceCpm) * (((double) (10000 - OctopusSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.octopusStr, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, str2, str3, "", OctopusSDK.this.resId);
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.octopusStr, str2, OctopusSDK.this.priceCpm);
                    }
                }

                public void onAdShown() {
                    String requestId;
                    try {
                        requestId = OctopusSDK.this.splashAd.getRequestId();
                    } catch (Exception unused) {
                        requestId = "unknown";
                    }
                    HttpUtils.httpTaskShow(context, str, Common.octopusStr, str2, OctopusSDK.this.priceCpm, OctopusSDK.this.deduct, OctopusSDK.this.userId, str3, requestId, "", OctopusSDK.this.resId);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                public void onAdTick(long j) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.octopusStr, str2, str3, "shake=false,off");
        LogUtils.logV(this.adTypeStr, "zy-" + str2 + "-shake=false,off");
        this.lossReason = "1001";
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.octopusStr, str2);
        }
    }

    public OctopusSDK setCountDownTime(int i) {
        this.countDownTime = i;
        return this;
    }

    public OctopusSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public OctopusSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public OctopusSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public OctopusSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public OctopusSDK setPriceCpm(int i) {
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
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(activity);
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
            int i = this.countDownTime;
            if (i != 0) {
                splashAd.setCountDownTime(i);
            }
            this.splashAd.showAd(viewGroup);
        }
    }
}
