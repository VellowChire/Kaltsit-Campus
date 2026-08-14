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
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hxad.sdk.HXSDK;
import com.hxad.sdk.ad.interstitial.HXInterstitialAd;
import com.hxad.sdk.ad.interstitial.inner.HXInterstitialListener;
import com.hxad.sdk.ad.nativead.HXNativeAd;
import com.hxad.sdk.ad.nativead.inner.HXNativeAdData;
import com.hxad.sdk.ad.nativead.inner.HXNativeAdInteractionListener;
import com.hxad.sdk.ad.nativead.inner.HXNativeAdListener;
import com.hxad.sdk.ad.rewardvideo.HXRewardVideoAd;
import com.hxad.sdk.ad.rewardvideo.inner.HXRewardVideoListener;
import com.hxad.sdk.ad.splash.HXSplashAd;
import com.hxad.sdk.ad.splash.inner.HXSplashListener;
import com.hxad.sdk.config.HXInitConfig;
import com.hxad.sdk.config.HXPrivacyConfig;
import com.hxad.sdk.config.HXRequestConfig;
import com.hxad.sdk.model.HXErrorInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p010ad.codeUtil.HuiXCode;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class HuiXSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener loadItemListener;
    public int lossReason;
    public HXInterstitialAd mHXInterstitialAd;
    public HXNativeAd mHXNativeAd;
    public HXRewardVideoAd mHXRewardVideoAd;
    public HXSplashAd mHXSplashAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public String userId;
    public final String plat = Common.hxStr;
    public boolean isVideoSound = true;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.HuiXSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (HuiXSDK.this.isCallBack) {
                return;
            }
            HuiXSDK.this.isCallBack = true;
            HuiXSDK.this.lossReason = 2;
            LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.hxStr, str, HuiXSDK.this.requestId, "timeOut");
            HuiXSDK.this.loadItemListener.onError(Common.hxStr, str);
        }
    };

    public void biddingFail(int i, String str) {
        HXInterstitialAd hXInterstitialAd;
        HXSplashAd hXSplashAd;
        HashMap map = new HashMap();
        map.put("winPrice", Integer.valueOf(i));
        map.put("lossReason", Integer.valueOf(this.lossReason));
        int i2 = this.adType;
        if (i2 == AdType.Splash && (hXSplashAd = this.mHXSplashAd) != null) {
            hXSplashAd.sendLossNotice(map);
        } else {
            if (i2 != AdType.Interstitial || (hXInterstitialAd = this.mHXInterstitialAd) == null) {
                return;
            }
            hXInterstitialAd.sendLossNotice(map);
        }
    }

    public void biddingSuccess(int i) {
        HXInterstitialAd hXInterstitialAd;
        HXSplashAd hXSplashAd;
        HashMap map = new HashMap();
        map.put("winPrice", Integer.valueOf(i));
        int i2 = this.adType;
        if (i2 == AdType.Splash && (hXSplashAd = this.mHXSplashAd) != null) {
            hXSplashAd.sendWinNotice(map);
        } else {
            if (i2 != AdType.Interstitial || (hXInterstitialAd = this.mHXInterstitialAd) == null) {
                return;
            }
            hXInterstitialAd.sendWinNotice(map);
        }
    }

    public void destroyInterstitial() {
        HXInterstitialAd hXInterstitialAd = this.mHXInterstitialAd;
        if (hXInterstitialAd != null) {
            hXInterstitialAd.destroy();
        }
    }

    public void destroyNativeExpress() {
        HXNativeAd hXNativeAd = this.mHXNativeAd;
        if (hXNativeAd != null) {
            hXNativeAd.destroy();
        }
    }

    public void destroyReward() {
        HXRewardVideoAd hXRewardVideoAd = this.mHXRewardVideoAd;
        if (hXRewardVideoAd != null) {
            hXRewardVideoAd.destroy();
        }
    }

    public void destroySplash() {
        HXSplashAd hXSplashAd = this.mHXSplashAd;
        if (hXSplashAd != null) {
            hXSplashAd.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public void init(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HXInitConfig.Builder builder = new HXInitConfig.Builder();
        builder.setAppId(str);
        builder.setPrivacyConfig(new HXPrivacyConfig() { // from class: cj.mobile.ad.HuiXSDK.1
            public boolean canUseAppList() {
                return Common.isCanUseAppList;
            }

            public boolean canUseLocation() {
                return !Common.privacyCompliance;
            }

            public boolean canUseMacAddress() {
                return !Common.privacyCompliance;
            }

            public boolean canUseSensor() {
                return Common.isOpenShake;
            }

            public boolean canUseWifiState() {
                return !Common.privacyCompliance;
            }

            public int getPersonalizedState() {
                return Common.offPersonal ? 1 : 0;
            }
        });
        HXSDK.init(context, builder.build());
        LogUtils.logV("init-hx", "success-version-" + new HuiXCode().getVersionCode() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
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
        LogUtils.logV(str4, "hx-" + str2);
        HttpUtils.httpTaskRequest(Common.hxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.hxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "hx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hxStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HXRequestConfig.Builder builder = new HXRequestConfig.Builder();
        builder.setSpaceId(str2);
        builder.setTimeout(3000);
        HXInterstitialAd hXInterstitialAd = new HXInterstitialAd(context, builder.build(), new HXInterstitialListener() { // from class: cj.mobile.ad.HuiXSDK.4
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3);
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

            public void onAdExposeFailed(HXErrorInfo hXErrorInfo) {
            }

            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3, "", "", "");
                CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                if (cJInterstitialListener2 != null) {
                    cJInterstitialListener2.onShow();
                }
            }

            public void onAdLoadFailed(HXErrorInfo hXErrorInfo) {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.hxStr, str2, str3, hXErrorInfo.getCode());
                LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-" + hXErrorInfo.getCode() + "--" + hXErrorInfo.getMessage());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.hxStr, str2);
                }
            }

            public void onAdLoadSucceed() {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                if (HuiXSDK.this.mHXInterstitialAd == null) {
                    HttpUtils.httpTaskError(Common.hxStr, str2, str3, "ad=null");
                    LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.hxStr, str2);
                        return;
                    }
                    return;
                }
                if (HuiXSDK.this.isBidding) {
                    int ecpm = HuiXSDK.this.mHXInterstitialAd.getEcpm();
                    if (ecpm < HuiXSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.hxStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.hxStr, str2);
                            return;
                        }
                        return;
                    }
                    HuiXSDK.this.priceCpm = ecpm;
                }
                HuiXSDK huiXSDK = HuiXSDK.this;
                huiXSDK.priceCpm = (int) (((double) huiXSDK.priceCpm) * (((double) (10000 - HuiXSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.hxStr, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, str2, str3, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.hxStr, str2, HuiXSDK.this.priceCpm);
                }
            }
        });
        this.mHXInterstitialAd = hXInterstitialAd;
        hXInterstitialAd.loadAd();
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "hx-" + str2);
        HttpUtils.httpTaskRequest(Common.hxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.hxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "hx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hxStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HXRequestConfig.Builder builder = new HXRequestConfig.Builder();
        builder.setSpaceId(str2);
        builder.setTimeout(3000);
        builder.setWidth(i);
        builder.setHeight(i2);
        HXNativeAd hXNativeAd = new HXNativeAd(context, builder.build(), new HXNativeAdListener() { // from class: cj.mobile.ad.HuiXSDK.5
            public void onAdLoadFailed(HXErrorInfo hXErrorInfo) {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.hxStr, str2, str3, hXErrorInfo.getCode());
                LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + hXErrorInfo.getCode() + "---" + hXErrorInfo.getMessage());
                newLoadItemListener.onError(Common.hxStr, str2);
            }

            public void onAdLoadSucceed(List<HXNativeAdData> list) {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                if (list == null || list.size() == 0) {
                    LogUtils.logV(HuiXSDK.this.adTypeStr, "hx---list.size()=0");
                    HuiXSDK.this.isCallBack = true;
                    newLoadItemListener.onError(Common.hxStr, str2);
                } else {
                    HXNativeAdData hXNativeAdData = list.get(0);
                    hXNativeAdData.setInteractionListener(new HXNativeAdInteractionListener() { // from class: cj.mobile.ad.HuiXSDK.5.1
                        public void onAdClicked() {
                            C17405 c17405 = C17405.this;
                            HttpUtils.httpTaskClick(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3);
                            C17405 c174052 = C17405.this;
                            cJNativeExpressListener.onClick(HuiXSDK.this.nativeExpressView);
                        }

                        public void onAdClosed() {
                            C17405 c17405 = C17405.this;
                            cJNativeExpressListener.onClose(HuiXSDK.this.nativeExpressView);
                        }

                        public void onAdExposed() {
                            C17405 c17405 = C17405.this;
                            HttpUtils.httpTaskShow(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3, "", "", "");
                            C17405 c174052 = C17405.this;
                            cJNativeExpressListener.onShow(HuiXSDK.this.nativeExpressView);
                        }

                        public void onAdExposedFailed() {
                        }

                        public void onRenderFail(HXErrorInfo hXErrorInfo) {
                            if (HuiXSDK.this.isCallBack) {
                                return;
                            }
                            HuiXSDK.this.isCallBack = true;
                            C17405 c17405 = C17405.this;
                            HttpUtils.httpTaskError(Common.hxStr, str2, str3, hXErrorInfo.getCode());
                            LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + hXErrorInfo.getCode() + "---" + hXErrorInfo.getMessage());
                            C17405 c174052 = C17405.this;
                            newLoadItemListener.onError(Common.hxStr, str2);
                        }

                        public void onRenderSuccess(View view, float f, float f2) {
                            if (HuiXSDK.this.isCallBack) {
                                return;
                            }
                            HuiXSDK.this.isCallBack = true;
                            if (HuiXSDK.this.mHXNativeAd == null) {
                                C17405 c17405 = C17405.this;
                                HttpUtils.httpTaskError(Common.hxStr, str2, str3, "ad=null");
                                LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-ad=null");
                                C17405 c174052 = C17405.this;
                                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                                if (newLoadItemListener2 != null) {
                                    newLoadItemListener2.onError(Common.hxStr, str2);
                                    return;
                                }
                                return;
                            }
                            if (HuiXSDK.this.isBidding) {
                                int ecpm = HuiXSDK.this.mHXNativeAd.getEcpm();
                                if (ecpm < HuiXSDK.this.priceCpm) {
                                    C17405 c174053 = C17405.this;
                                    HttpUtils.httpTaskError(Common.hxStr, str2, str3, "bidding-eCpm<后台设定");
                                    LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-bidding-eCpm<后台设定");
                                    C17405 c174054 = C17405.this;
                                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                                    if (newLoadItemListener3 != null) {
                                        newLoadItemListener3.onError(Common.hxStr, str2);
                                        return;
                                    }
                                    return;
                                }
                                HuiXSDK.this.priceCpm = ecpm;
                            }
                            HuiXSDK.this.nativeExpressView = view;
                            HuiXSDK huiXSDK = HuiXSDK.this;
                            huiXSDK.priceCpm = (int) (((double) huiXSDK.priceCpm) * (((double) (10000 - HuiXSDK.this.deduct)) / 10000.0d));
                            int i3 = HuiXSDK.this.priceCpm;
                            int i4 = HuiXSDK.this.deduct;
                            C17405 c174055 = C17405.this;
                            HttpUtils.httpTaskSuccess(Common.hxStr, i3, i4, str2, str3, "", "");
                            C17405 c174056 = C17405.this;
                            newLoadItemListener.onLoad(Common.hxStr, str2, HuiXSDK.this.priceCpm);
                        }
                    });
                    hXNativeAdData.render();
                }
            }
        });
        this.mHXNativeAd = hXNativeAd;
        hXNativeAd.loadAd();
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "hx-" + str2);
        HttpUtils.httpTaskRequest(Common.hxStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.hxStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "hx-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hxStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HXRequestConfig.Builder builder = new HXRequestConfig.Builder();
        builder.setSpaceId(str2);
        builder.setTimeout(3000);
        HXRewardVideoAd hXRewardVideoAd = new HXRewardVideoAd(context, builder.build(), new HXRewardVideoListener() { // from class: cj.mobile.ad.HuiXSDK.6
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3);
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClick();
                }
            }

            public void onAdClosed() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClose();
                }
            }

            public void onAdExposeFailed(HXErrorInfo hXErrorInfo) {
            }

            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.hxStr, str2, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str3, "", "", "");
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onShow();
                    cJRewardListener.onVideoStart();
                }
                if (!HuiXSDK.this.isServiceShow || HuiXSDK.this.userId == null || HuiXSDK.this.userId.equals("")) {
                    return;
                }
                Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.HuiXSDK.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(str + str3 + jCurrentTimeMillis + HuiXSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C17416 c17416 = C17416.this;
                        httpUtils.httpRewardService(context, jCurrentTimeMillis, str, HuiXSDK.this.userId, HuiXSDK.this.extend, str3, md5);
                    }
                });
            }

            public void onAdLoadFailed(HXErrorInfo hXErrorInfo) {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.hxStr, str2, str3, hXErrorInfo.getCode());
                LogUtils.logV("reward", "hx-" + str2 + "-" + hXErrorInfo.getCode() + "---" + hXErrorInfo.getMessage());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.hxStr, str2);
                }
            }

            public void onAdLoadSucceed() {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                if (HuiXSDK.this.mHXRewardVideoAd == null) {
                    HttpUtils.httpTaskError(Common.hxStr, str2, str3, "ad=null");
                    LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.hxStr, str2);
                        return;
                    }
                    return;
                }
                if (HuiXSDK.this.isBidding) {
                    if (HuiXSDK.this.mHXRewardVideoAd.getEcpm() < HuiXSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.hxStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV("reward", "hx-" + str2 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.hxStr, str2);
                            return;
                        }
                        return;
                    }
                    HuiXSDK huiXSDK = HuiXSDK.this;
                    huiXSDK.priceCpm = huiXSDK.mHXRewardVideoAd.getEcpm();
                }
                HuiXSDK huiXSDK2 = HuiXSDK.this;
                huiXSDK2.priceCpm = (int) (((double) huiXSDK2.priceCpm) * (((double) (10000 - HuiXSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.hxStr, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, str2, str3, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.hxStr, str2, HuiXSDK.this.priceCpm);
                }
            }

            public void onReward(boolean z, int i, Map<String, Object> map) {
                if (!HuiXSDK.this.isServiceShow && HuiXSDK.this.userId != null && !HuiXSDK.this.userId.equals("")) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, HuiXSDK.this.userId, HuiXSDK.this.extend, str3, Utils.getMD5(str + str3 + jCurrentTimeMillis + HuiXSDK.this.userId + Common.getSecret()));
                }
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onReward(Utils.getMD5(str3 + Common.getSecret()));
                }
            }

            public void onVideoComplete() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoEnd();
                }
            }

            public void onVideoError() {
            }
        });
        this.mHXRewardVideoAd = hXRewardVideoAd;
        hXRewardVideoAd.loadAd();
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.loadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        LogUtils.logV(this.adTypeStr + "-load", "hx-" + str3);
        HttpUtils.httpTaskRequest(Common.hxStr, str3, str2);
        if (context == null) {
            HttpUtils.httpTaskError(Common.hxStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "hx-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hxStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HXRequestConfig.Builder builder = new HXRequestConfig.Builder();
        builder.setSpaceId(str3);
        builder.setTimeout(3000);
        builder.setWidth(i);
        builder.setHeight(i2);
        HXSplashAd hXSplashAd = new HXSplashAd(context, builder.build(), new HXSplashListener() { // from class: cj.mobile.ad.HuiXSDK.3
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str, Common.hxStr, str3, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str2);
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

            public void onAdExposeFailed(HXErrorInfo hXErrorInfo) {
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "hx-" + str3 + "-" + hXErrorInfo.getCode() + "-" + hXErrorInfo.getMessage());
            }

            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.hxStr, str3, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, HuiXSDK.this.userId, str2, "", "", "");
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onShow();
                }
            }

            public void onAdLoadFailed(HXErrorInfo hXErrorInfo) {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                HuiXSDK.this.lossReason = 0;
                HttpUtils.httpTaskError(Common.hxStr, str3, str2, hXErrorInfo.getCode());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.hxStr, str3);
                }
                LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "hx-" + str3 + "-" + hXErrorInfo.getCode() + "-" + hXErrorInfo.getMessage());
            }

            public void onAdLoadSucceed() {
                if (HuiXSDK.this.isCallBack) {
                    return;
                }
                HuiXSDK.this.isCallBack = true;
                if (HuiXSDK.this.mHXSplashAd == null) {
                    HttpUtils.httpTaskError(Common.hxStr, str3, str2, "ad=null");
                    LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str3 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.hxStr, str3);
                        return;
                    }
                    return;
                }
                if (HuiXSDK.this.isBidding) {
                    if (HuiXSDK.this.mHXSplashAd.getEcpm() < HuiXSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.hxStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(HuiXSDK.this.adTypeStr, "hx-" + str3 + "-" + HuiXSDK.this.mHXSplashAd.getEcpm() + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.hxStr, str3);
                            return;
                        }
                        return;
                    }
                    HuiXSDK.this.lossReason = 1;
                    HuiXSDK huiXSDK = HuiXSDK.this;
                    huiXSDK.priceCpm = huiXSDK.mHXSplashAd.getEcpm();
                }
                HuiXSDK huiXSDK2 = HuiXSDK.this;
                huiXSDK2.priceCpm = (int) (((double) huiXSDK2.priceCpm) * (((double) (10000 - HuiXSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.hxStr, HuiXSDK.this.priceCpm, HuiXSDK.this.deduct, str3, str2, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.hxStr, str3, HuiXSDK.this.priceCpm);
                }
            }

            public void onAdSkipped() {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }
        });
        this.mHXSplashAd = hXSplashAd;
        hXSplashAd.loadAd();
    }

    public HuiXSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public HuiXSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public HuiXSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public HuiXSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public HuiXSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Context context) {
        HXInterstitialAd hXInterstitialAd = this.mHXInterstitialAd;
        if (hXInterstitialAd != null) {
            hXInterstitialAd.showAd(context);
        }
    }

    public void showReward(Activity activity) {
        HXRewardVideoAd hXRewardVideoAd = this.mHXRewardVideoAd;
        if (hXRewardVideoAd != null) {
            hXRewardVideoAd.showAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        HXSplashAd hXSplashAd = this.mHXSplashAd;
        if (hXSplashAd != null) {
            hXSplashAd.showAd(viewGroup);
        }
    }
}
