package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.sigmob.windad.OnInitializationListener;
import com.sigmob.windad.OnStartListener;
import com.sigmob.windad.Splash.WindSplashAD;
import com.sigmob.windad.Splash.WindSplashADListener;
import com.sigmob.windad.Splash.WindSplashAdRequest;
import com.sigmob.windad.WindAdBiddingLossReason;
import com.sigmob.windad.WindAdError;
import com.sigmob.windad.WindAdOptions;
import com.sigmob.windad.WindAds;
import com.sigmob.windad.WindCustomController;
import com.sigmob.windad.newInterstitial.WindNewInterstitialAd;
import com.sigmob.windad.newInterstitial.WindNewInterstitialAdListener;
import com.sigmob.windad.newInterstitial.WindNewInterstitialAdRequest;
import com.sigmob.windad.rewardVideo.WindRewardAdRequest;
import com.sigmob.windad.rewardVideo.WindRewardInfo;
import com.sigmob.windad.rewardVideo.WindRewardVideoAd;
import com.sigmob.windad.rewardVideo.WindRewardVideoAdListener;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class SigMobSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public WindNewInterstitialAd fullScreenAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isError;
    public boolean isServiceShow;
    public NewLoadItemListener listener;
    public String posId;
    public int priceCpm;
    public String requestId;
    public WindSplashAD splashAd;
    public String userId;
    public WindNewInterstitialAd windNewInterstitialAd;
    public WindRewardVideoAd windRewardedVideoAd;
    public final String plat = Common.sigStr;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.SigMobSDK.6
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (SigMobSDK.this.isCallBack) {
                return;
            }
            SigMobSDK.this.isError = true;
            SigMobSDK.this.isCallBack = true;
            LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.sigStr, str, SigMobSDK.this.requestId, "timeOut");
            SigMobSDK.this.listener.onError(Common.sigStr, str);
        }
    };

    public void biddingFail(int i, String str) {
        HashMap map;
        WindNewInterstitialAd windNewInterstitialAd;
        if (this.isBidding) {
            map = new HashMap();
            map.put("AUCTION_PRICE", Integer.valueOf(i));
            str.hashCode();
            switch (str) {
                case "bd":
                    map.put("ADN_ID", "5");
                    break;
                case "ks":
                    map.put("ADN_ID", "4");
                    break;
                case "csj":
                    map.put("ADN_ID", "2");
                    break;
                case "gdt":
                    map.put("ADN_ID", "3");
                    break;
                case "sig":
                    map.put("ADN_ID", "1");
                    break;
                default:
                    map.put("ADN_ID", "10001");
                    break;
            }
            if (this.isError) {
                map.put("LOSS_REASON", WindAdBiddingLossReason.LOSS_REASON_RETURN_ERROR);
            } else {
                map.put("LOSS_REASON", WindAdBiddingLossReason.LOSS_REASON_LOW_PRICE);
            }
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                WindRewardVideoAd windRewardVideoAd = this.windRewardedVideoAd;
                if (windRewardVideoAd != null) {
                    windRewardVideoAd.sendLossNotificationWithInfo(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                WindSplashAD windSplashAD = this.splashAd;
                if (windSplashAD != null) {
                    windSplashAD.sendLossNotificationWithInfo(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.Interstitial || (windNewInterstitialAd = this.fullScreenAd) == null) {
                return;
            }
            windNewInterstitialAd.sendLossNotificationWithInfo(map);
        }
    }

    public void biddingSuccess(int i) {
        WindNewInterstitialAd windNewInterstitialAd;
        if (this.isBidding) {
            HashMap map = new HashMap();
            map.put("AUCTION_PRICE", Integer.valueOf(this.priceCpm));
            map.put("HIGHEST_LOSS_PRICE", Integer.valueOf(i));
            int i2 = this.adType;
            if (i2 == AdType.Reward) {
                WindRewardVideoAd windRewardVideoAd = this.windRewardedVideoAd;
                if (windRewardVideoAd != null) {
                    windRewardVideoAd.sendWinNotificationWithInfo(map);
                    return;
                }
                return;
            }
            if (i2 == AdType.Splash) {
                WindSplashAD windSplashAD = this.splashAd;
                if (windSplashAD != null) {
                    windSplashAD.sendWinNotificationWithInfo(map);
                    return;
                }
                return;
            }
            if (i2 != AdType.Interstitial || (windNewInterstitialAd = this.fullScreenAd) == null) {
                return;
            }
            windNewInterstitialAd.sendWinNotificationWithInfo(map);
        }
    }

    public void destroyFullScreen() {
        WindNewInterstitialAd windNewInterstitialAd = this.fullScreenAd;
        if (windNewInterstitialAd != null) {
            windNewInterstitialAd.destroy();
        }
    }

    public void destroyInterstitial() {
        WindNewInterstitialAd windNewInterstitialAd = this.windNewInterstitialAd;
        if (windNewInterstitialAd != null) {
            windNewInterstitialAd.destroy();
        }
    }

    public void destroyReward() {
        WindRewardVideoAd windRewardVideoAd = this.windRewardedVideoAd;
        if (windRewardVideoAd != null) {
            windRewardVideoAd.destroy();
        }
    }

    public void destroySplash() {
        WindSplashAD windSplashAD = this.splashAd;
        if (windSplashAD != null) {
            windSplashAD.destroy();
        }
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public void init(final Context context, final String str, final String str2) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.SigMobSDK.1
            @Override // java.lang.Runnable
            public void run() {
                SigMobSDK.this.offPersonal(Common.offPersonal);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                WindAds windAdsSharedAds = WindAds.sharedAds();
                WindAdOptions windAdOptions = new WindAdOptions(str, str2);
                windAdOptions.setCustomController(new WindCustomController() { // from class: cj.mobile.ad.SigMobSDK.1.1
                    public String getDevImei() {
                        return Common.imei;
                    }

                    public String getDevOaid() {
                        return Common.oaid;
                    }

                    public boolean isCanUseAndroidId() {
                        return !Common.privacyCompliance;
                    }

                    public boolean isCanUseAppList() {
                        return Common.isCanUseAppList;
                    }

                    public boolean isCanUseLocation() {
                        return !Common.privacyCompliance;
                    }

                    public boolean isCanUsePhoneState() {
                        return !Common.privacyCompliance;
                    }
                });
                windAdsSharedAds.setDebugEnable(true);
                windAdsSharedAds.init(context, windAdOptions, new OnInitializationListener() { // from class: cj.mobile.ad.SigMobSDK.1.2
                    public void onInitializationFail(String str3) {
                    }

                    public void onInitializationSuccess() {
                        Common.isLoadSIG = true;
                    }
                });
                windAdsSharedAds.start(new OnStartListener() { // from class: cj.mobile.ad.SigMobSDK.1.3
                    public void onStartFail(String str3) {
                    }

                    public void onStartSuccess() {
                        Common.isInitSuccessSIG = 1;
                        LogUtils.logV("init-sig", "version-" + WindAds.getVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                });
            }
        });
    }

    public void loadFullScreen(final Activity activity, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        updateKey();
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.context = activity;
        this.posId = str2;
        this.adType = AdType.FullScreen;
        this.adTypeStr = "fullScreen";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "sig-" + str2);
        HttpUtils.httpTaskRequest(Common.sigStr, str2, str);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            WindNewInterstitialAd windNewInterstitialAd = new WindNewInterstitialAd(new WindNewInterstitialAdRequest(str2, "", (Map) null));
            this.fullScreenAd = windNewInterstitialAd;
            windNewInterstitialAd.setWindNewInterstitialAdListener(new WindNewInterstitialAdListener() { // from class: cj.mobile.ad.SigMobSDK.4
                public void onInterstitialAdClicked(String str5) {
                    HttpUtils.httpTaskClick(activity, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str);
                    cJFullListener.onClick();
                }

                public void onInterstitialAdClosed(String str5) {
                    cJFullListener.onClose();
                }

                public void onInterstitialAdLoadError(WindAdError windAdError, String str5) {
                    if (SigMobSDK.this.isCallBack) {
                        return;
                    }
                    SigMobSDK.this.isError = true;
                    SigMobSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.sigStr, str2, str, Integer.valueOf(windAdError.getErrorCode()));
                    LogUtils.logV(SigMobSDK.this.adTypeStr, Common.sigStr + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                    newLoadItemListener.onError(Common.sigStr, str2);
                }

                public void onInterstitialAdLoadSuccess(String str5) {
                    if (SigMobSDK.this.isCallBack) {
                        return;
                    }
                    SigMobSDK.this.isError = false;
                    SigMobSDK.this.isCallBack = true;
                    if (SigMobSDK.this.fullScreenAd == null) {
                        HttpUtils.httpTaskError(Common.sigStr, str2, str, "AD=null");
                        LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.sigStr, str2);
                            return;
                        }
                        return;
                    }
                    if (SigMobSDK.this.isBidding && SigMobSDK.this.fullScreenAd.getEcpm() != null) {
                        int i = Integer.parseInt(SigMobSDK.this.fullScreenAd.getEcpm());
                        if (i < SigMobSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.sigStr, str2, str, "bidding-eCpm<后台设定");
                            LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.sigStr, str2);
                                return;
                            }
                            return;
                        }
                        SigMobSDK.this.priceCpm = i;
                    }
                    SigMobSDK sigMobSDK = SigMobSDK.this;
                    sigMobSDK.priceCpm = (int) (((double) sigMobSDK.priceCpm) * (((double) (10000 - SigMobSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.sigStr, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, str2, str, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.sigStr, str2, SigMobSDK.this.priceCpm);
                    }
                }

                public void onInterstitialAdPreLoadFail(String str5) {
                }

                public void onInterstitialAdPreLoadSuccess(String str5) {
                }

                public void onInterstitialAdShow(String str5) {
                    HttpUtils.httpTaskShow(activity, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str, "", "", "");
                    cJFullListener.onShow();
                    cJFullListener.onVideoStart();
                }

                public void onInterstitialAdShowError(WindAdError windAdError, String str5) {
                    if (SigMobSDK.this.isCallBack) {
                        return;
                    }
                    SigMobSDK.this.isError = true;
                    SigMobSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.sigStr, str2, str, Integer.valueOf(windAdError.getErrorCode()));
                    LogUtils.logV(SigMobSDK.this.adTypeStr, Common.sigStr + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                    newLoadItemListener.onError(Common.sigStr, str2);
                }
            });
            this.fullScreenAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.sigStr, str2, str, "context=null");
        LogUtils.logV(this.adTypeStr, "sig-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.sigStr, str2);
        }
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        updateKey();
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "sig-" + str2);
        HttpUtils.httpTaskRequest(Common.sigStr, str2, str);
        if (context == null) {
            HttpUtils.httpTaskError(Common.sigStr, str2, str, "context=null");
            LogUtils.logV(this.adTypeStr, "sig-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.sigStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        WindNewInterstitialAd windNewInterstitialAd = new WindNewInterstitialAd(new WindNewInterstitialAdRequest(str2, "", (Map) null));
        this.windNewInterstitialAd = windNewInterstitialAd;
        windNewInterstitialAd.setWindNewInterstitialAdListener(new WindNewInterstitialAdListener() { // from class: cj.mobile.ad.SigMobSDK.7
            public void onInterstitialAdClicked(String str5) {
                HttpUtils.httpTaskClick(context, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str);
                cJInterstitialListener.onClick();
            }

            public void onInterstitialAdClosed(String str5) {
                cJInterstitialListener.onClose();
            }

            public void onInterstitialAdLoadError(WindAdError windAdError, String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isError = true;
                SigMobSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.sigStr, str2, str, Integer.valueOf(windAdError.getErrorCode()));
                LogUtils.logV("reward", "sig-" + str2 + "-" + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                newLoadItemListener.onError(Common.sigStr, str2);
            }

            public void onInterstitialAdLoadSuccess(String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isCallBack = true;
                SigMobSDK.this.isError = false;
                if (SigMobSDK.this.windNewInterstitialAd == null) {
                    HttpUtils.httpTaskError(Common.sigStr, str2, str, "AD=null");
                    LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.sigStr, str2);
                        return;
                    }
                    return;
                }
                if (SigMobSDK.this.isBidding && SigMobSDK.this.windNewInterstitialAd.getEcpm() != null) {
                    int i = Integer.parseInt(SigMobSDK.this.windNewInterstitialAd.getEcpm());
                    if (i < SigMobSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.sigStr, str2, str, "bidding-eCpm<后台设定");
                        LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.sigStr, str2);
                            return;
                        }
                        return;
                    }
                    SigMobSDK.this.priceCpm = i;
                }
                SigMobSDK sigMobSDK = SigMobSDK.this;
                sigMobSDK.priceCpm = (int) (((double) sigMobSDK.priceCpm) * (((double) (10000 - SigMobSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.sigStr, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, str2, str, "", "");
                newLoadItemListener.onLoad(Common.sigStr, str2, SigMobSDK.this.priceCpm);
            }

            public void onInterstitialAdPreLoadFail(String str5) {
            }

            public void onInterstitialAdPreLoadSuccess(String str5) {
            }

            public void onInterstitialAdShow(String str5) {
                HttpUtils.httpTaskShow(context, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str, "", "", "");
                cJInterstitialListener.onShow();
            }

            public void onInterstitialAdShowError(WindAdError windAdError, String str5) {
            }
        });
        if (this.isBidding) {
            this.windNewInterstitialAd.setBidFloor(this.priceCpm);
        }
        this.windNewInterstitialAd.loadAd();
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        updateKey();
        this.listener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        this.posId = str2;
        String str4 = "reward-load";
        if (this.isBidding) {
            str4 = "reward-load-bidding";
        }
        LogUtils.logV(str4, "sig-" + str2);
        HttpUtils.httpTaskRequest(Common.sigStr, str2, str);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.sigStr, str2, str, "context=null");
            LogUtils.logV(this.adTypeStr, "sig-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.sigStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        WindRewardVideoAd windRewardVideoAd = new WindRewardVideoAd(new WindRewardAdRequest(str2, "", (Map) null));
        this.windRewardedVideoAd = windRewardVideoAd;
        windRewardVideoAd.setWindRewardVideoAdListener(new WindRewardVideoAdListener() { // from class: cj.mobile.ad.SigMobSDK.5
            public void onRewardAdClicked(String str5) {
                HttpUtils.httpTaskClick(context, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str);
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClick();
                }
            }

            public void onRewardAdClosed(String str5) {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClose();
                }
            }

            public void onRewardAdLoadError(WindAdError windAdError, String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isError = true;
                SigMobSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.sigStr, str2, str, Integer.valueOf(windAdError.getErrorCode()));
                LogUtils.logV("reward", "sig-" + str2 + "-" + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.sigStr, str2);
                }
            }

            public void onRewardAdLoadSuccess(String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isCallBack = true;
                SigMobSDK.this.isError = false;
                if (SigMobSDK.this.windRewardedVideoAd == null) {
                    HttpUtils.httpTaskError(Common.sigStr, str2, str, "AD=null");
                    LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.sigStr, str2);
                        return;
                    }
                    return;
                }
                if (SigMobSDK.this.isBidding && SigMobSDK.this.windRewardedVideoAd.getEcpm() != null) {
                    int i = Integer.parseInt(SigMobSDK.this.windRewardedVideoAd.getEcpm());
                    if (i < SigMobSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.sigStr, str2, str, "bidding-eCpm<后台设定");
                        LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.sigStr, str2);
                            return;
                        }
                        return;
                    }
                    SigMobSDK.this.priceCpm = i;
                }
                SigMobSDK sigMobSDK = SigMobSDK.this;
                sigMobSDK.priceCpm = (int) (((double) sigMobSDK.priceCpm) * (((double) (10000 - SigMobSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.sigStr, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, str2, str, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.sigStr, str2, SigMobSDK.this.priceCpm);
                }
            }

            public void onRewardAdPlayEnd(String str5) {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoEnd();
                }
            }

            public void onRewardAdPlayError(WindAdError windAdError, String str5) {
                HttpUtils.httpTaskError(Common.sigStr, str2, str, Integer.valueOf(windAdError.getErrorCode()));
                LogUtils.logV("reward", Common.sigStr + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.sigStr, str2);
                }
            }

            public void onRewardAdPlayStart(String str5) {
                HttpUtils.httpTaskShow(context, str3, Common.sigStr, str2, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str, "", "", "");
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onShow();
                    cJRewardListener.onVideoStart();
                }
                if (!SigMobSDK.this.isServiceShow || SigMobSDK.this.userId == null || SigMobSDK.this.userId.equals("")) {
                    return;
                }
                Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.SigMobSDK.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(str3 + str + jCurrentTimeMillis + SigMobSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C18145 c18145 = C18145.this;
                        httpUtils.httpRewardService(context, jCurrentTimeMillis, str3, SigMobSDK.this.userId, SigMobSDK.this.extend, str, md5);
                    }
                });
            }

            public void onRewardAdPreLoadFail(String str5) {
            }

            public void onRewardAdPreLoadSuccess(String str5) {
            }

            public void onRewardAdRewarded(WindRewardInfo windRewardInfo, String str5) {
                if (!SigMobSDK.this.isServiceShow && SigMobSDK.this.userId != null && !SigMobSDK.this.userId.equals("")) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str3, SigMobSDK.this.userId, SigMobSDK.this.extend, str, Utils.getMD5(str3 + str + jCurrentTimeMillis + SigMobSDK.this.userId + Common.getSecret()));
                }
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onReward(Utils.getMD5(str + Common.getSecret()));
                }
            }
        });
        if (this.isBidding) {
            this.windRewardedVideoAd.setBidFloor(this.priceCpm);
        }
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.windRewardedVideoAd.loadAd();
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        updateKey();
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.posId = str3;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "sig-" + str3);
        HttpUtils.httpTaskRequest(Common.sigStr, str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.sigStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "sig-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.sigStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        WindSplashAdRequest windSplashAdRequest = new WindSplashAdRequest(str3, "", (Map) null);
        windSplashAdRequest.setDisableAutoHideAd(false);
        windSplashAdRequest.setFetchDelay(3000);
        WindSplashAD windSplashAD = new WindSplashAD(windSplashAdRequest, new WindSplashADListener() { // from class: cj.mobile.ad.SigMobSDK.3
            public void onSplashAdClick(String str5) {
                HttpUtils.httpTaskClick(context, str, Common.sigStr, str3, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str2);
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClick();
                }
            }

            public void onSplashAdClose(String str5) {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }

            public void onSplashAdLoadFail(WindAdError windAdError, String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isError = true;
                SigMobSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.sigStr, str3, str2, Integer.valueOf(windAdError.getErrorCode()));
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "sig-" + str3 + "-" + windAdError.getErrorCode() + "---" + windAdError.getMessage());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.sigStr, str3);
                }
            }

            public void onSplashAdLoadSuccess(String str5) {
                if (SigMobSDK.this.isCallBack) {
                    return;
                }
                SigMobSDK.this.isError = false;
                SigMobSDK.this.isCallBack = true;
                if (SigMobSDK.this.splashAd == null) {
                    HttpUtils.httpTaskError(Common.sigStr, str3, str2, "AD=null");
                    LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str3 + "-AD=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.sigStr, str3);
                        return;
                    }
                    return;
                }
                if (SigMobSDK.this.isBidding && SigMobSDK.this.splashAd.getEcpm() != null) {
                    int i = Integer.parseInt(SigMobSDK.this.splashAd.getEcpm());
                    if (i < SigMobSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.sigStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(SigMobSDK.this.adTypeStr, "sig-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.sigStr, str3);
                            return;
                        }
                        return;
                    }
                    SigMobSDK.this.priceCpm = i;
                }
                SigMobSDK sigMobSDK = SigMobSDK.this;
                sigMobSDK.priceCpm = (int) (((double) sigMobSDK.priceCpm) * (((double) (10000 - SigMobSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.sigStr, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, str3, str2, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.sigStr, str3, SigMobSDK.this.priceCpm);
                }
            }

            public void onSplashAdShow(String str5) {
                HttpUtils.httpTaskShow(context, str, Common.sigStr, str3, SigMobSDK.this.priceCpm, SigMobSDK.this.deduct, SigMobSDK.this.userId, str2, "", "", "");
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onShow();
                }
            }

            public void onSplashAdShowError(WindAdError windAdError, String str5) {
                HttpUtils.httpTaskError(Common.sigStr, str3, str2, Integer.valueOf(windAdError.getErrorCode()));
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "sig-" + str3 + "-" + windAdError.getErrorCode() + "---" + windAdError.getMessage());
            }

            public void onSplashAdSkip(String str5) {
            }
        });
        this.splashAd = windSplashAD;
        if (this.isBidding) {
            windSplashAD.setBidFloor(this.priceCpm);
        }
        this.splashAd.loadAd();
    }

    public void offPersonal(boolean z) {
        WindAds.sharedAds().setPersonalizedAdvertisingOn(!z);
    }

    public SigMobSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public SigMobSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public SigMobSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public SigMobSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public SigMobSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showFullScreen(Activity activity) {
        WindNewInterstitialAd windNewInterstitialAd = this.fullScreenAd;
        if (windNewInterstitialAd != null) {
            windNewInterstitialAd.show((HashMap) null);
        }
    }

    public void showInterstitial(Activity activity) {
        WindNewInterstitialAd windNewInterstitialAd = this.windNewInterstitialAd;
        if (windNewInterstitialAd != null) {
            windNewInterstitialAd.show((HashMap) null);
        }
    }

    public void showRewardAd(Activity activity) {
        WindRewardVideoAd windRewardVideoAd = this.windRewardedVideoAd;
        if (windRewardVideoAd != null) {
            windRewardVideoAd.show((HashMap) null);
        }
    }

    public void showSpalsh(ViewGroup viewGroup) {
        WindSplashAD windSplashAD = this.splashAd;
        if (windSplashAD != null) {
            windSplashAD.show(viewGroup);
        }
    }

    public void updateKey() {
        String str = Common.sigAppKey;
        if (str == null || str.equals("") || WindAds.sharedAds().getAppId() == null || WindAds.sharedAds().getAppId().equals(Common.sigAppKey)) {
            return;
        }
        try {
            WindAdOptions windAdOptions = new WindAdOptions(Common.sigAppKey, Common.sigToken);
            windAdOptions.setCustomController(new WindCustomController() { // from class: cj.mobile.ad.SigMobSDK.2
                public boolean isCanUseAndroidId() {
                    return !Common.privacyCompliance;
                }

                public boolean isCanUseAppList() {
                    return Common.isCanUseAppList;
                }

                public boolean isCanUseLocation() {
                    return !Common.privacyCompliance;
                }

                public boolean isCanUsePhoneState() {
                    return !Common.privacyCompliance;
                }
            });
            for (Field field : WindAds.sharedAds().getClass().getDeclaredFields()) {
                if (field.getGenericType().equals(WindAdOptions.class)) {
                    field.setAccessible(true);
                    field.set(WindAds.sharedAds(), windAdOptions);
                }
            }
        } catch (IllegalAccessException unused) {
        }
    }
}
