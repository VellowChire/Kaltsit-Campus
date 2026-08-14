package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import cn.jy.ad.sdk.AdSdk;
import cn.jy.ad.sdk.jyapi.JyBanner;
import cn.jy.ad.sdk.jyapi.JyInterstitial;
import cn.jy.ad.sdk.jyapi.JyNativeExpress;
import cn.jy.ad.sdk.jyapi.JyRewardVideo;
import cn.jy.ad.sdk.jyapi.JySplash;
import cn.jy.ad.sdk.jycfg.AdCode;
import cn.jy.ad.sdk.jycfg.JyConfig;
import cn.jy.ad.sdk.jycfg.ctr.CustomController;
import cn.jy.ad.sdk.jyinter.JyAdNative;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class JYSDK {
    public int adType;
    public String adTypeStr;
    public JyBanner banner;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public JyInterstitial interstitial;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public JyAdNative jyAdNative;
    public NewLoadItemListener listener;
    public JyNativeExpress nativeExpressAd;
    public String posId;
    public int priceCpm;
    public String requestId;
    public JyRewardVideo rewardVideo;
    public JySplash splash;
    public String userId;
    public final String plat = Common.jyStr;
    public boolean isVideoSound = false;
    public int loss = 1;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.JYSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (JYSDK.this.isCallBack) {
                return;
            }
            JYSDK.this.isCallBack = true;
            JYSDK.this.loss = 2;
            LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.jyStr, str, JYSDK.this.requestId, "timeOut");
            JYSDK.this.listener.onError(Common.jyStr, str);
        }
    };

    /* JADX INFO: renamed from: cj.mobile.ad.JYSDK$5 */
    public class C17615 implements JyAdNative.RewardVideoAdLoadListener {
        public final /* synthetic */ String val$cjPosId;
        public final /* synthetic */ Context val$context;
        public final /* synthetic */ CJRewardListener val$listener;
        public final /* synthetic */ NewLoadItemListener val$loadListener;
        public final /* synthetic */ String val$posId;
        public final /* synthetic */ String val$requestId;

        public C17615(String str, String str2, NewLoadItemListener newLoadItemListener, Context context, String str3, CJRewardListener cJRewardListener) {
            this.val$posId = str;
            this.val$requestId = str2;
            this.val$loadListener = newLoadItemListener;
            this.val$context = context;
            this.val$cjPosId = str3;
            this.val$listener = cJRewardListener;
        }

        public void onError(int i, String str) {
            if (JYSDK.this.isCallBack) {
                return;
            }
            JYSDK.this.loss = 2;
            LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + this.val$posId + "-" + i + "-" + str);
            JYSDK.this.isCallBack = true;
            HttpUtils.httpTaskError(Common.jyStr, this.val$posId, this.val$requestId, Integer.valueOf(i));
            NewLoadItemListener newLoadItemListener = this.val$loadListener;
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.jyStr, this.val$posId);
            }
        }

        public void onRewardVideoAdLoad(JyRewardVideo jyRewardVideo) {
            if (JYSDK.this.isCallBack) {
                return;
            }
            JYSDK.this.isCallBack = true;
            if (jyRewardVideo == null) {
                LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + this.val$posId + "---ad=null");
                HttpUtils.httpTaskError(Common.jyStr, this.val$posId, this.val$requestId, "ad=null");
                this.val$loadListener.onError(Common.jyStr, this.val$posId);
                return;
            }
            JYSDK.this.rewardVideo = jyRewardVideo;
            if (JYSDK.this.isBidding) {
                int ecpm = JYSDK.this.rewardVideo.getEcpm();
                if (ecpm < JYSDK.this.priceCpm) {
                    HttpUtils.httpTaskError(Common.jyStr, this.val$posId, this.val$requestId, "bidding-eCpm<后台设定");
                    LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + this.val$posId + "-bidding-eCpm<后台设定");
                    NewLoadItemListener newLoadItemListener = this.val$loadListener;
                    if (newLoadItemListener != null) {
                        newLoadItemListener.onError(Common.jyStr, this.val$posId);
                        return;
                    }
                    return;
                }
                JYSDK.this.priceCpm = ecpm;
            }
            JYSDK.this.rewardVideo.setAdInteractionListener(new JyRewardVideo.AdInteractionListener() { // from class: cj.mobile.ad.JYSDK.5.1
                public void onAdClicked() {
                    C17615 c17615 = C17615.this;
                    HttpUtils.httpTaskClick(c17615.val$context, c17615.val$cjPosId, Common.jyStr, c17615.val$posId, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, C17615.this.val$requestId);
                    CJRewardListener cJRewardListener = C17615.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClick();
                    }
                }

                public void onAdClose() {
                    CJRewardListener cJRewardListener = C17615.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onClose();
                    }
                }

                public void onAdShow() {
                    Map extraInfo;
                    try {
                        extraInfo = JYSDK.this.rewardVideo.getExtraInfo();
                    } catch (Exception unused) {
                    }
                    String str = extraInfo != null ? (String) extraInfo.get("request_id") : "unknown";
                    C17615 c17615 = C17615.this;
                    HttpUtils.httpTaskShow(c17615.val$context, c17615.val$cjPosId, Common.jyStr, c17615.val$posId, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, C17615.this.val$requestId, str, "", "");
                    CJRewardListener cJRewardListener = C17615.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onShow();
                        C17615.this.val$listener.onVideoStart();
                    }
                    if (!JYSDK.this.isServiceShow || JYSDK.this.userId == null || JYSDK.this.userId.equals("")) {
                        return;
                    }
                    Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.JYSDK.5.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(1000L);
                            } catch (InterruptedException unused2) {
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String md5 = Utils.getMD5(C17615.this.val$cjPosId + C17615.this.val$requestId + jCurrentTimeMillis + JYSDK.this.userId + Common.getSecret());
                            HttpUtils httpUtils = new HttpUtils();
                            C17615 c176152 = C17615.this;
                            httpUtils.httpRewardService(c176152.val$context, jCurrentTimeMillis, c176152.val$cjPosId, JYSDK.this.userId, JYSDK.this.extend, C17615.this.val$requestId, md5);
                        }
                    });
                }

                public void onReward(String str) {
                    if (!JYSDK.this.isServiceShow && JYSDK.this.userId != null && !JYSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(C17615.this.val$cjPosId + C17615.this.val$requestId + jCurrentTimeMillis + JYSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17615 c17615 = C17615.this;
                        httpUtils.httpRewardService(c17615.val$context, jCurrentTimeMillis, c17615.val$cjPosId, JYSDK.this.userId, JYSDK.this.extend, C17615.this.val$requestId, md5);
                    }
                    CJRewardListener cJRewardListener = C17615.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onReward(Utils.getMD5(C17615.this.val$requestId + Common.getSecret()));
                    }
                }

                public void onVideoComplete() {
                    CJRewardListener cJRewardListener = C17615.this.val$listener;
                    if (cJRewardListener != null) {
                        cJRewardListener.onVideoEnd();
                    }
                }
            });
            JYSDK jysdk = JYSDK.this;
            jysdk.priceCpm = (int) (((double) jysdk.priceCpm) * (((double) (10000 - JYSDK.this.deduct)) / 10000.0d));
            HttpUtils.httpTaskSuccess(Common.jyStr, JYSDK.this.priceCpm, JYSDK.this.deduct, this.val$posId, this.val$requestId, "", "");
            NewLoadItemListener newLoadItemListener2 = this.val$loadListener;
            if (newLoadItemListener2 != null) {
                newLoadItemListener2.onLoad(Common.jyStr, this.val$posId, JYSDK.this.priceCpm);
            }
        }
    }

    public void biddingFail(int i, String str) {
        JyBanner jyBanner;
        if (this.isBidding) {
            HashMap map = new HashMap();
            map.put("winPrice", Integer.valueOf(i));
            map.put("lossReason", Integer.valueOf(this.loss));
            map.put("adnId", Integer.valueOf(str.equals("ks") ? 4 : str.equals(Common.csjStr) ? 3 : str.equals("gdt") ? 2 : str.equals(Common.bdStr) ? 5 : str.equals(Common.sigStr) ? 11 : 0));
            int i2 = this.adType;
            if (i2 == AdType.Splash) {
                JySplash jySplash = this.splash;
                if (jySplash != null) {
                    jySplash.reportBiddingFail(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                JyInterstitial jyInterstitial = this.interstitial;
                if (jyInterstitial != null) {
                    jyInterstitial.reportBiddingFail(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Reward) {
                JyRewardVideo jyRewardVideo = this.rewardVideo;
                if (jyRewardVideo != null) {
                    jyRewardVideo.reportBiddingFail(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                JyNativeExpress jyNativeExpress = this.nativeExpressAd;
                if (jyNativeExpress != null) {
                    jyNativeExpress.reportBiddingFail(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.Banner || (jyBanner = this.banner) == null) {
                return;
            }
            jyBanner.reportBiddingFail(map);
        }
    }

    public void biddingSuccess(int i) {
        JyBanner jyBanner;
        if (this.isBidding) {
            HashMap map = new HashMap();
            map.put("lossPrice", Integer.valueOf(i));
            int i2 = this.adType;
            if (i2 == AdType.Splash) {
                JySplash jySplash = this.splash;
                if (jySplash != null) {
                    jySplash.reportBiddingSuccess(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Interstitial) {
                JyInterstitial jyInterstitial = this.interstitial;
                if (jyInterstitial != null) {
                    jyInterstitial.reportBiddingSuccess(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Reward) {
                JyRewardVideo jyRewardVideo = this.rewardVideo;
                if (jyRewardVideo != null) {
                    jyRewardVideo.reportBiddingSuccess(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.NativeExpress) {
                JyNativeExpress jyNativeExpress = this.nativeExpressAd;
                if (jyNativeExpress != null) {
                    jyNativeExpress.reportBiddingSuccess(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.Banner || (jyBanner = this.banner) == null) {
                return;
            }
            jyBanner.reportBiddingSuccess(map);
        }
    }

    public void destroyBanner() {
        JyBanner jyBanner = this.banner;
        if (jyBanner != null) {
            jyBanner.destroy();
        }
    }

    public void destroyInterstitial() {
        JyInterstitial jyInterstitial = this.interstitial;
        if (jyInterstitial != null) {
            jyInterstitial.destroy();
        }
    }

    public void destroyNativeExpress() {
        JyNativeExpress jyNativeExpress = this.nativeExpressAd;
        if (jyNativeExpress != null) {
            jyNativeExpress.destroy();
        }
    }

    public void destroySplash() {
        JySplash jySplash = this.splash;
        if (jySplash != null) {
            jySplash.destroy();
        }
    }

    public View getNativeExpressView() {
        JyNativeExpress jyNativeExpress = this.nativeExpressAd;
        if (jyNativeExpress != null) {
            return jyNativeExpress.getAdView();
        }
        return null;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.JYSDK.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = !Common.isOpenShake ? "0" : "1";
                HashMap map = new HashMap();
                map.put("shakable", str2);
                AdSdk.init(context, new JyConfig.Builder().appId(str).limitPersonalAds(Common.offPersonal).setExtraUserData(map).customController(new CustomController() { // from class: cj.mobile.ad.JYSDK.1.1
                    public String getImei() {
                        return PhoneUtils.getImei(context);
                    }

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

                    public String getOaid() {
                        return PhoneUtils.getOaid(context);
                    }

                    public boolean isCanReadInstalledPackages() {
                        return Common.isCanUseAppList;
                    }

                    public boolean isCanUseLocation() {
                        return !Common.privacyCompliance;
                    }

                    public boolean isCanUseOaid() {
                        return Common.isCanGetOaid;
                    }
                }).build());
                AdSdk.start(new AdSdk.Callback() { // from class: cj.mobile.ad.JYSDK.1.2
                    public void onFail(int i, String str3) {
                        Common.isInitSuccessJY = 2;
                    }

                    public void onSuccess() {
                        Common.isInitSuccessJY = 1;
                    }
                });
                LogUtils.logV("init-qy", "version-" + AdSdk.getAdManager().getSdkVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public boolean isBidding() {
        return this.isBidding;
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
        LogUtils.logV(str4, "jy-" + str3);
        HttpUtils.httpTaskRequest(Common.jyStr, str3, str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.jyAdNative = AdSdk.getAdManager().createAdNative(this.context);
            this.jyAdNative.loadBannerAd(new AdCode.Builder().setCodeId(str3).setExpressViewAcceptedSize(Utils.px2dip(context, i), 0.0f).setMute(!this.isVideoSound).build(), new JyAdNative.BannerAdLoadListener() { // from class: cj.mobile.ad.JYSDK.6
                public void onBannerAdLoad(JyBanner jyBanner) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.isCallBack = true;
                    if (jyBanner == null) {
                        LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "---ad=null");
                        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "ad=null");
                        newLoadItemListener.onError(Common.jyStr, str3);
                        return;
                    }
                    JYSDK.this.banner = jyBanner;
                    if (JYSDK.this.isBidding) {
                        int ecpm = jyBanner.getEcpm();
                        if (ecpm < JYSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jyStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.jyStr, str3);
                                return;
                            }
                            return;
                        }
                        JYSDK.this.priceCpm = ecpm;
                    }
                    JYSDK.this.banner.setAdInteractionListener(new JyBanner.AdInteractionListener() { // from class: cj.mobile.ad.JYSDK.6.1
                        public void onAdClicked() {
                            CJBannerListener cJBannerListener2 = cJBannerListener;
                            if (cJBannerListener2 != null) {
                                cJBannerListener2.onClick();
                            }
                            C17626 c17626 = C17626.this;
                            HttpUtils.httpTaskClick(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2);
                        }

                        public void onAdClose() {
                            CJBannerListener cJBannerListener2 = cJBannerListener;
                            if (cJBannerListener2 != null) {
                                cJBannerListener2.onClose();
                            }
                        }

                        public void onAdShow() {
                            Map extraInfo;
                            CJBannerListener cJBannerListener2 = cJBannerListener;
                            if (cJBannerListener2 != null) {
                                cJBannerListener2.onShow();
                            }
                            try {
                                extraInfo = JYSDK.this.banner.getExtraInfo();
                            } catch (Exception unused) {
                            }
                            String str5 = extraInfo != null ? (String) extraInfo.get("request_id") : "unknown";
                            String str6 = str5;
                            C17626 c17626 = C17626.this;
                            HttpUtils.httpTaskShow(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2, str6, "", "");
                        }
                    });
                    JYSDK jysdk = JYSDK.this;
                    jysdk.priceCpm = (int) (((double) jysdk.priceCpm) * (((double) (10000 - JYSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jyStr, JYSDK.this.priceCpm, JYSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.jyStr, str3, JYSDK.this.priceCpm);
                    }
                }

                public void onError(int i3, String str5) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.loss = 2;
                    LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "-" + i3 + "-" + str5);
                    JYSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jyStr, str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jyStr, str3);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "jy-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jyStr, str3);
        }
    }

    public void loadInterstitial(Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.posId = str2;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "jy-" + str2);
        HttpUtils.httpTaskRequest(Common.jyStr, str2, str3);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.jyAdNative = AdSdk.getAdManager().createAdNative(this.context);
            this.jyAdNative.loadInterstitialAd(new AdCode.Builder().setCodeId(str2).setMute(!this.isVideoSound).build(), new JyAdNative.InterstitialAdLoadListener() { // from class: cj.mobile.ad.JYSDK.4
                public void onError(int i, String str5) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.loss = 2;
                    JYSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jyStr, str2, str3, Integer.valueOf(i));
                    LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str2 + "-" + i + "---" + str5);
                    newLoadItemListener.onError(Common.jyStr, str2);
                }

                public void onInterstitialAdLoad(JyInterstitial jyInterstitial) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.isCallBack = true;
                    if (jyInterstitial == null) {
                        LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str2 + "---ad=null");
                        HttpUtils.httpTaskError(Common.jyStr, str2, str3, "ad=null");
                        newLoadItemListener.onError(Common.jyStr, str2);
                        return;
                    }
                    JYSDK.this.interstitial = jyInterstitial;
                    if (JYSDK.this.isBidding) {
                        int ecpm = JYSDK.this.interstitial.getEcpm();
                        if (ecpm < JYSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jyStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(MediationConstant.RIT_TYPE_INTERSTITIAL, "jy-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.jyStr, str2);
                                return;
                            }
                            return;
                        }
                        JYSDK.this.priceCpm = ecpm;
                    }
                    JYSDK.this.interstitial.setAdInteractionListener(new JyInterstitial.AdInteractionListener() { // from class: cj.mobile.ad.JYSDK.4.1
                        public void onAdClicked() {
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClick();
                            }
                            Context context2 = JYSDK.this.context;
                            C17604 c17604 = C17604.this;
                            HttpUtils.httpTaskClick(context2, str, Common.jyStr, str2, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str3);
                        }

                        public void onAdClose() {
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onClose();
                            }
                        }

                        public void onAdShow() {
                            Map extraInfo;
                            CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                            if (cJInterstitialListener2 != null) {
                                cJInterstitialListener2.onShow();
                            }
                            try {
                                extraInfo = JYSDK.this.interstitial.getExtraInfo();
                            } catch (Exception unused) {
                            }
                            String str5 = extraInfo != null ? (String) extraInfo.get("request_id") : "unknown";
                            String str6 = str5;
                            Context context2 = JYSDK.this.context;
                            C17604 c17604 = C17604.this;
                            HttpUtils.httpTaskShow(context2, str, Common.jyStr, str2, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str3, str6, "", "");
                        }
                    });
                    JYSDK jysdk = JYSDK.this;
                    jysdk.priceCpm = (int) (((double) jysdk.priceCpm) * (((double) (10000 - JYSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jyStr, JYSDK.this.priceCpm, JYSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.jyStr, str2, JYSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.jyStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jy-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jyStr, str2);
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
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "jy-" + str3);
        HttpUtils.httpTaskRequest(Common.jyStr, str3, str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.jyAdNative = AdSdk.getAdManager().createAdNative(context);
            this.jyAdNative.loadNativeExpressAd(new AdCode.Builder().setCodeId(str3).setExpressViewAcceptedSize(Utils.px2dip(context, i), 0.0f).setMute(!this.isVideoSound).build(), new JyAdNative.NativeExpressAdLoadListener() { // from class: cj.mobile.ad.JYSDK.7
                public void onError(int i3, String str5) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "jy-" + str3 + "-" + i3 + "-" + str5);
                    JYSDK.this.isCallBack = true;
                    JYSDK.this.loss = 2;
                    HttpUtils.httpTaskError(Common.jyStr, str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jyStr, str3);
                    }
                }

                public void onNativeExpressAdLoad(List<JyNativeExpress> list) {
                    if (list != null && list.size() != 0) {
                        JYSDK.this.nativeExpressAd = list.get(0);
                        JYSDK.this.nativeExpressAd.setRenderListener(new JyNativeExpress.RenderListener() { // from class: cj.mobile.ad.JYSDK.7.1
                            public void onRenderFail(View view, int i3, String str5) {
                                if (JYSDK.this.isCallBack) {
                                    return;
                                }
                                JYSDK.this.isCallBack = true;
                                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "jy-" + str3 + "-" + i3 + "-" + str5);
                                JYSDK.this.isCallBack = true;
                                C17637 c17637 = C17637.this;
                                HttpUtils.httpTaskError(Common.jyStr, str3, str2, Integer.valueOf(i3));
                                C17637 c176372 = C17637.this;
                                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                if (newLoadItemListener2 != null) {
                                    newLoadItemListener2.onError(Common.jyStr, str3);
                                }
                            }

                            public void onRenderSuccess(View view, float f, float f2) {
                                if (JYSDK.this.isCallBack) {
                                    return;
                                }
                                JYSDK.this.isCallBack = true;
                                if (JYSDK.this.isBidding) {
                                    int ecpm = JYSDK.this.nativeExpressAd.getEcpm();
                                    if (ecpm < JYSDK.this.priceCpm) {
                                        C17637 c17637 = C17637.this;
                                        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "bidding-eCpm<后台设定");
                                        LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "-bidding-eCpm<后台设定");
                                        C17637 c176372 = C17637.this;
                                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                        if (newLoadItemListener2 != null) {
                                            newLoadItemListener2.onError(Common.jyStr, str3);
                                            return;
                                        }
                                        return;
                                    }
                                    JYSDK.this.priceCpm = ecpm;
                                }
                                JYSDK jysdk = JYSDK.this;
                                jysdk.priceCpm = (int) (((double) jysdk.priceCpm) * (((double) (10000 - JYSDK.this.deduct)) / 10000.0d));
                                int i3 = JYSDK.this.priceCpm;
                                int i4 = JYSDK.this.deduct;
                                C17637 c176373 = C17637.this;
                                HttpUtils.httpTaskSuccess(Common.jyStr, i3, i4, str3, str2, "", "");
                                C17637 c176374 = C17637.this;
                                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                                if (newLoadItemListener3 != null) {
                                    newLoadItemListener3.onLoad(Common.jyStr, str3, JYSDK.this.priceCpm);
                                }
                            }
                        });
                        JYSDK.this.nativeExpressAd.setAdInteractionListener(new JyNativeExpress.AdInteractionListener() { // from class: cj.mobile.ad.JYSDK.7.2
                            public void onAdClicked() {
                                C17637 c17637 = C17637.this;
                                HttpUtils.httpTaskClick(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2);
                                C17637 c176372 = C17637.this;
                                cJNativeExpressListener.onClick(JYSDK.this.nativeExpressAd.getAdView());
                            }

                            public void onAdClose() {
                                C17637 c17637 = C17637.this;
                                cJNativeExpressListener.onClose(JYSDK.this.nativeExpressAd.getAdView());
                            }

                            public void onAdShow() {
                                Map extraInfo;
                                try {
                                    extraInfo = JYSDK.this.nativeExpressAd.getExtraInfo();
                                } catch (Exception unused) {
                                }
                                String str5 = extraInfo != null ? (String) extraInfo.get("request_id") : "unknown";
                                C17637 c17637 = C17637.this;
                                HttpUtils.httpTaskShow(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2, str5, "", "");
                                C17637 c176372 = C17637.this;
                                cJNativeExpressListener.onShow(JYSDK.this.nativeExpressAd.getAdView());
                            }
                        });
                        JYSDK.this.nativeExpressAd.render();
                        return;
                    }
                    LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "---list.size()=0");
                    HttpUtils.httpTaskError(Common.jyStr, str3, str2, "list=null");
                    newLoadItemListener.onError(Common.jyStr, str3);
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "jy-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jyStr, str3);
        }
    }

    public void loadReward(Context context, String str, String str2, String str3, CJRewardListener cJRewardListener, NewLoadItemListener newLoadItemListener) {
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
        LogUtils.logV(str4, "jy-" + str2);
        HttpUtils.httpTaskRequest(Common.jyStr, str2, str3);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.jyAdNative = AdSdk.getAdManager().createAdNative(this.context);
            this.jyAdNative.loadRewardVideoAd(new AdCode.Builder().setCodeId(str2).setMute(!this.isVideoSound).build(), new C17615(str2, str3, newLoadItemListener, context, str, cJRewardListener));
            return;
        }
        HttpUtils.httpTaskError(Common.jyStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jy-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jyStr, str2);
        }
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
        LogUtils.logV(str4, "jy-" + str3);
        HttpUtils.httpTaskRequest(Common.jyStr, str3, str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            this.jyAdNative = AdSdk.getAdManager().createAdNative(context);
            this.jyAdNative.loadSplashAd(new AdCode.Builder().setCodeId(str3).setImgAcceptedSize(i, i2).build(), new JyAdNative.SplashAdLoadListener() { // from class: cj.mobile.ad.JYSDK.3
                public void onError(int i3, String str5) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.loss = 2;
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "jy-" + str3 + "-" + i3 + "-" + str5);
                    JYSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jyStr, str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jyStr, str3);
                    }
                }

                public void onSplashAdLoad(JySplash jySplash) {
                    if (JYSDK.this.isCallBack) {
                        return;
                    }
                    JYSDK.this.isCallBack = true;
                    if (jySplash == null) {
                        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "AD=null");
                        LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.jyStr, str3);
                            return;
                        }
                        return;
                    }
                    JYSDK.this.splash = jySplash;
                    if (JYSDK.this.isBidding) {
                        int ecpm = jySplash.getEcpm();
                        if (ecpm < JYSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jyStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(JYSDK.this.adTypeStr, "jy-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.jyStr, str3);
                                return;
                            }
                            return;
                        }
                        JYSDK.this.priceCpm = ecpm;
                    }
                    JYSDK.this.splash.setAdInteractionListener(new JySplash.AdInteractionListener() { // from class: cj.mobile.ad.JYSDK.3.1
                        public void onAdClicked() {
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClick();
                            }
                            C17593 c17593 = C17593.this;
                            HttpUtils.httpTaskClick(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2);
                        }

                        public void onAdClose() {
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onClose();
                            }
                        }

                        public void onAdExposure() {
                            Map extraInfo;
                            CJSplashListener cJSplashListener2 = cJSplashListener;
                            if (cJSplashListener2 != null) {
                                cJSplashListener2.onShow();
                            }
                            try {
                                extraInfo = JYSDK.this.splash.getExtraInfo();
                            } catch (Exception unused) {
                            }
                            String str5 = extraInfo != null ? (String) extraInfo.get("request_id") : "unknown";
                            String str6 = str5;
                            C17593 c17593 = C17593.this;
                            HttpUtils.httpTaskShow(context, str, Common.jyStr, str3, JYSDK.this.priceCpm, JYSDK.this.deduct, JYSDK.this.userId, str2, str6, "", "");
                        }

                        public void onAdShow() {
                        }
                    });
                    JYSDK jysdk = JYSDK.this;
                    jysdk.priceCpm = (int) (((double) jysdk.priceCpm) * (((double) (10000 - JYSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jyStr, JYSDK.this.priceCpm, JYSDK.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.jyStr, str3, JYSDK.this.priceCpm);
                    }
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.jyStr, str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "jy-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jyStr, str3);
        }
    }

    public JYSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public JYSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public JYSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public JYSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public JYSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public JYSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        if (this.banner != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.banner.getAdView());
        }
    }

    public void showInterstitial(Activity activity) {
        JyInterstitial jyInterstitial = this.interstitial;
        if (jyInterstitial != null) {
            jyInterstitial.showAd(activity);
        }
    }

    public void showReward(Activity activity) {
        JyRewardVideo jyRewardVideo = this.rewardVideo;
        if (jyRewardVideo != null) {
            jyRewardVideo.showAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        JySplash jySplash = this.splash;
        if (jySplash != null) {
            jySplash.showAd(viewGroup);
        }
    }
}
