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
import com.anythink.core.p212d.p214b.C5255e;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJBannerListener;
import p007cj.mobile.listener.CJFullListener;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRewardListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.listener.CJVideoFlowListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class TTSDK {
    public int adType;
    public String adTypeStr;
    public TTNativeExpressAd bannerAd;
    public View bannerView;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public TTFullScreenVideoAd fullScreenVideoAd;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.TTSDK.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (TTSDK.this.isCallBack) {
                return;
            }
            TTSDK.this.isCallBack = true;
            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str + "----timeOut");
            HttpUtils.httpTaskError(TTSDK.this.plat, str, TTSDK.this.requestId, "timeOut");
            TTSDK.this.newLoadItemListener.onError(TTSDK.this.plat, str);
        }
    };
    public TTNativeExpressAd information;
    public TTFullScreenVideoAd interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public View nativeExpressView;
    public NewLoadItemListener newLoadItemListener;
    public String plat;
    public String posId;
    public int priceCpm;
    public String requestId;
    public TTRewardVideoAd ttRewardVideoAd;
    public CSJSplashAd ttSplashAd;
    public String userId;
    public TTNativeExpressAd videoFlowAd;
    public View videoFlowView;

    public TTSDK() {
        if (Common.isGroMore) {
            this.plat = Common.GroM;
        } else {
            this.plat = Common.csjStr;
        }
    }

    private void bindBannerDislike(final Activity activity, final TTNativeExpressAd tTNativeExpressAd, final CJBannerListener cJBannerListener) {
        tTNativeExpressAd.setDislikeCallback(activity, new TTAdDislike.DislikeInteractionCallback() { // from class: cj.mobile.ad.TTSDK.10
            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onCancel() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onSelected(int i, String str, boolean z) {
                activity.runOnUiThread(new Runnable() { // from class: cj.mobile.ad.TTSDK.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TTSDK.this.bannerView.getParent() != null) {
                            ((ViewGroup) TTSDK.this.bannerView.getParent()).removeView(TTSDK.this.bannerView);
                        }
                        cJBannerListener.onClose();
                        tTNativeExpressAd.destroy();
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
            public void onShow() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindBannerListener(final Activity activity, final TTNativeExpressAd tTNativeExpressAd, final String str, final String str2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        tTNativeExpressAd.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: cj.mobile.ad.TTSDK.9
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
                HttpUtils.httpTaskClick(activity, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str);
                cJBannerListener.onClick();
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
                HttpUtils.httpTaskShow(activity, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str, "", "", "");
                cJBannerListener.onShow();
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str3, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                Map<String, Object> mediaExtraInfo;
                Object obj;
                TTSDK.this.bannerAd = tTNativeExpressAd;
                TTSDK.this.bannerView = tTNativeExpressAd.getExpressAdView();
                if (TTSDK.this.isBidding) {
                    try {
                        mediaExtraInfo = TTSDK.this.bannerAd.getMediaExtraInfo();
                    } catch (Exception unused) {
                    }
                    int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                    if (iIntValue < TTSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(TTSDK.this.plat, TTSDK.this.posId, str, "bidding-eCpm<后台设定");
                        LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + TTSDK.this.posId + "-" + iIntValue + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(TTSDK.this.plat, TTSDK.this.posId);
                            return;
                        }
                        return;
                    }
                    TTSDK.this.priceCpm = iIntValue;
                }
                newLoadItemListener.onLoad(TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm);
            }
        });
        bindBannerDislike(activity, tTNativeExpressAd, cJBannerListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindFullListener(final Activity activity, final String str, final String str2, TTFullScreenVideoAd tTFullScreenVideoAd, final CJFullListener cJFullListener) {
        tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(new TTFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: cj.mobile.ad.TTSDK.16
            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdClose() {
                cJFullListener.onClose();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(activity, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str, "", "", "");
                cJFullListener.onShow();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdVideoBarClick() {
                HttpUtils.httpTaskClick(activity, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str);
                cJFullListener.onClick();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onSkippedVideo() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onVideoComplete() {
                cJFullListener.onVideoEnd();
            }
        });
    }

    private void bindInformationDislike(Context context, String str, String str2, final TTNativeExpressAd tTNativeExpressAd, final CJNativeExpressListener cJNativeExpressListener) {
        if (context instanceof Activity) {
            tTNativeExpressAd.setDislikeCallback((Activity) context, new TTAdDislike.DislikeInteractionCallback() { // from class: cj.mobile.ad.TTSDK.23
                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onCancel() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onSelected(int i, String str3, boolean z) {
                    cJNativeExpressListener.onClose(tTNativeExpressAd.getExpressAdView());
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onShow() {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindInformationListener(final Context context, final String str, final String str2, final TTNativeExpressAd tTNativeExpressAd, final NewLoadItemListener newLoadItemListener, final CJNativeExpressListener cJNativeExpressListener) {
        tTNativeExpressAd.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: cj.mobile.ad.TTSDK.22
            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdClicked(View view, int i) {
                HttpUtils.httpTaskClick(context, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str);
                cJNativeExpressListener.onClick(tTNativeExpressAd.getExpressAdView());
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onAdShow(View view, int i) {
                HttpUtils.httpTaskShow(context, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str, "", "", "");
                cJNativeExpressListener.onShow(tTNativeExpressAd.getExpressAdView());
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderFail(View view, String str3, int i) {
                LogUtils.logV("NativeExpress", TTSDK.this.plat + i + "---" + str3);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
            public void onRenderSuccess(View view, float f, float f2) {
                Map<String, Object> mediaExtraInfo;
                Object obj;
                if (TTSDK.this.isCallBack) {
                    return;
                }
                TTSDK.this.isCallBack = true;
                if (TTSDK.this.isBidding) {
                    try {
                        mediaExtraInfo = tTNativeExpressAd.getMediaExtraInfo();
                    } catch (Exception unused) {
                    }
                    int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                    if (iIntValue < TTSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(TTSDK.this.plat, TTSDK.this.posId, str, "bidding-eCpm<后台设定");
                        LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + TTSDK.this.posId + "-" + iIntValue + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(TTSDK.this.plat, TTSDK.this.posId);
                            return;
                        }
                        return;
                    }
                    TTSDK.this.priceCpm = iIntValue;
                }
                TTSDK ttsdk = TTSDK.this;
                ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.posId, str, "", "");
                newLoadItemListener.onLoad(TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm);
            }
        });
        bindInformationDislike(context, str, str2, tTNativeExpressAd, cJNativeExpressListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindInsertListener(final Context context, final String str, final String str2, TTFullScreenVideoAd tTFullScreenVideoAd, final CJInterstitialListener cJInterstitialListener, NewLoadItemListener newLoadItemListener) {
        tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(new TTFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: cj.mobile.ad.TTSDK.13
            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdClose() {
                cJInterstitialListener.onClose();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, str, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2, "", "", "");
                cJInterstitialListener.onShow();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdVideoBarClick() {
                HttpUtils.httpTaskClick(context, str, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2);
                cJInterstitialListener.onClick();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onSkippedVideo() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onVideoComplete() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindRewardVideo(final Context context, final String str, final String str2, TTRewardVideoAd tTRewardVideoAd, final CJRewardListener cJRewardListener) {
        tTRewardVideoAd.setRewardAdInteractionListener(new TTRewardVideoAd.RewardAdInteractionListener() { // from class: cj.mobile.ad.TTSDK.19
            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdClose() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClose();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdShow() {
                HttpUtils.httpTaskShow(context, str, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2, "", "", "");
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onShow();
                    cJRewardListener.onVideoStart();
                }
                if (!TTSDK.this.isServiceShow || TTSDK.this.userId == null || TTSDK.this.userId.equals("")) {
                    return;
                }
                Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.19.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        String md5 = Utils.getMD5(str + str2 + jCurrentTimeMillis + TTSDK.this.userId + Common.getSecret());
                        HttpUtils httpUtils = new HttpUtils();
                        C183219 c183219 = C183219.this;
                        httpUtils.httpRewardService(context, jCurrentTimeMillis, str, TTSDK.this.userId, TTSDK.this.extend, str2, md5);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onAdVideoBarClick() {
                HttpUtils.httpTaskClick(context, str, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2);
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onRewardArrived(boolean z, int i, Bundle bundle) {
                if (z) {
                    if (!TTSDK.this.isServiceShow && TTSDK.this.userId != null && !TTSDK.this.userId.equals("")) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        new HttpUtils().httpRewardService(context, jCurrentTimeMillis, str, TTSDK.this.userId, TTSDK.this.extend, str2, Utils.getMD5(str + str2 + jCurrentTimeMillis + TTSDK.this.userId + Common.getSecret()));
                    }
                    CJRewardListener cJRewardListener2 = cJRewardListener;
                    if (cJRewardListener2 != null) {
                        cJRewardListener2.onReward(Utils.getMD5(str2 + Common.getSecret()));
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onRewardVerify(boolean z, int i, String str3, int i2, String str4) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onSkippedVideo() {
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onVideoComplete() {
                CJRewardListener cJRewardListener2 = cJRewardListener;
                if (cJRewardListener2 != null) {
                    cJRewardListener2.onVideoEnd();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
            public void onVideoError() {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindSplashListener(final Context context, CSJSplashAd cSJSplashAd, final String str, final String str2, final CJSplashListener cJSplashListener) {
        cSJSplashAd.setSplashAdListener(new CSJSplashAd.SplashAdListener() { // from class: cj.mobile.ad.TTSDK.6
            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClick(CSJSplashAd cSJSplashAd2) {
                HttpUtils.httpTaskClick(context, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str);
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClose(CSJSplashAd cSJSplashAd2, int i) {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdShow(CSJSplashAd cSJSplashAd2) {
                HttpUtils.httpTaskShow(context, str2, TTSDK.this.plat, TTSDK.this.posId, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str, "", "", "");
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onShow();
                }
            }
        });
    }

    private TTAdConfig getTTAdConfig(String str) {
        String str2 = Common.offPersonal ? "0" : "1";
        return new TTAdConfig.Builder().appId(str).useMediation(Common.isGroMore).data("[{\"name\":\"personal_ads_type\",\"value\":\"" + str2 + "\"}]").allowShowNotify(true).supportMultiProcess(false).customController(new TTCustomController() { // from class: cj.mobile.ad.TTSDK.3
            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean alist() {
                return Common.isCanUseAppList;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseAndroidId() {
                return !Common.privacyCompliance;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseLocation() {
                return !Common.privacyCompliance;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUsePhoneState() {
                return !Common.privacyCompliance;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public boolean isCanUseWifiState() {
                return !Common.privacyCompliance;
            }

            @Override // com.bytedance.sdk.openadsdk.TTCustomController
            public Map<String, Object> userPrivacyConfig() {
                HashMap map = new HashMap();
                if (!Common.isOpenShake) {
                    map.put("motion_info", "0");
                }
                return map;
            }
        }).build();
    }

    public void destroyBanner() {
        TTNativeExpressAd tTNativeExpressAd = this.bannerAd;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
        }
    }

    public void destroyFullScreen() {
        if (this.fullScreenVideoAd != null) {
            this.fullScreenVideoAd = null;
        }
    }

    public void destroyInformation() {
        TTNativeExpressAd tTNativeExpressAd = this.information;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
        }
    }

    public void destroyInterstitial() {
        LogUtils.logV(this.adTypeStr, this.plat + "-" + this.posId + "-destroy");
        if (this.interstitialAd != null) {
            this.interstitialAd = null;
        }
    }

    public void destroyReward() {
        if (this.ttRewardVideoAd != null) {
            this.ttRewardVideoAd = null;
        }
    }

    public void destroySplash() {
        if (this.ttSplashAd != null) {
            this.ttSplashAd = null;
        }
    }

    public void destroyVideoFlow() {
        TTNativeExpressAd tTNativeExpressAd = this.videoFlowAd;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public View getVideoFlowView() {
        return this.videoFlowView;
    }

    public void init(Context context, String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TTAdSdk.init(context, getTTAdConfig(str));
        Common.ttAppKey = str;
        TTAdSdk.start(new TTAdSdk.Callback() { // from class: cj.mobile.ad.TTSDK.2
            @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
            public void fail(int i, String str2) {
                Common.isInitSuccessCSJ = 2;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LogUtils.logV("init-" + TTSDK.this.plat, "version-" + i + "-" + str2 + "-" + TTAdSdk.getAdManager().getSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdSdk.InitCallback
            public void success() {
                Common.isInitSuccessCSJ = 1;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LogUtils.logV("init-" + TTSDK.this.plat, "version-" + TTAdSdk.getAdManager().getSDKVersion() + SymbolExpUtil.SYMBOL_COLON + (jCurrentTimeMillis2 - jCurrentTimeMillis));
            }
        });
    }

    public void loadBanner(final Activity activity, final String str, final String str2, final String str3, final int i, final int i2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.7
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str3;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC18447 runnableC18447 = RunnableC18447.this;
                        TTSDK.this.loadBannerTemp(activity, str, str2, str3, i, i2, cJBannerListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadBannerTemp(final Activity activity, final String str, final String str2, final String str3, int i, int i2, final CJBannerListener cJBannerListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = activity;
        this.adType = AdType.Banner;
        this.adTypeStr = "banner";
        String str4 = this.adTypeStr + "-load";
        HttpUtils.httpTaskRequest(this.plat, str3, str2);
        LogUtils.logV(str4, this.plat + "-" + str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str3).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize(Utils.px2dip(activity, i), Utils.px2dip(activity, i2)).setAdLoadType(TTAdLoadType.PRELOAD).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(activity);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadBannerExpressAd(adSlotBuild, new TTAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.TTSDK.8
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onError(int i3, String str5) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, Integer.valueOf(i3));
                    LogUtils.logV("banner", TTSDK.this.plat + i3 + "---" + str5);
                    newLoadItemListener.onError(TTSDK.this.plat, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str3, str2, "", "");
                    TTSDK.this.bindBannerListener(activity, list.get(0), str2, str, cJBannerListener, newLoadItemListener);
                    list.get(0).render();
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str3, str2, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str3);
        }
    }

    public void loadFull(final Activity activity, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.14
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.14.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC182714 runnableC182714 = RunnableC182714.this;
                        TTSDK.this.loadFullTemp(activity, str, str2, str3, cJFullListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.11
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str3;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC182411 runnableC182411 = RunnableC182411.this;
                        TTSDK.this.loadInterstitialTemp(context, str, str2, str3, cJInterstitialListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final int i, final int i2, final int i3, final String str3, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.20
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str3;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.20.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC183420 runnableC183420 = RunnableC183420.this;
                        TTSDK.this.loadNativeExpressTemp(context, str, str2, i, i2, i3, str3, cJNativeExpressListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadNativeExpressTemp(final Context context, final String str, final String str2, int i, int i2, int i3, final String str3, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        LogUtils.logV(this.adTypeStr + "-load", this.plat + "-" + str3);
        HttpUtils.httpTaskRequest(this.plat, str3, str);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str3, str, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.posId = str3;
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str3).setSupportDeepLink(true).setExpressViewAcceptedSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).setImageAcceptedSize(640, 320).setAdCount(1).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(context);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadNativeExpressAd(adSlotBuild, new TTAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.TTSDK.21
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onError(int i4, String str4) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str3, str, Integer.valueOf(i4));
                    LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + i4 + "---" + str4);
                    newLoadItemListener.onError(TTSDK.this.plat, str3);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    if (list == null || list.size() == 0) {
                        LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "---list.size()=0");
                        TTSDK.this.isCallBack = true;
                        newLoadItemListener.onError(TTSDK.this.plat, str3);
                        return;
                    }
                    TTSDK.this.bindInformationListener(context, str, str2, list.get(0), newLoadItemListener, cJNativeExpressListener);
                    list.get(0).render();
                    list.get(0).getExpressAdView().setTag("0");
                    TTSDK.this.nativeExpressView = list.get(0).getExpressAdView();
                    TTSDK.this.information = list.get(0);
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str3, str, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str3);
        }
    }

    public void loadReward(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.17
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.17.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC183017 runnableC183017 = RunnableC183017.this;
                        TTSDK.this.loadRewardTemp(context, str, str2, str3, cJRewardListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadRewardTemp(final Context context, final String str, final String str2, final String str3, final CJRewardListener cJRewardListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Reward;
        this.adTypeStr = "reward";
        LogUtils.logV(this.adTypeStr + "-load", this.plat + "-" + str);
        HttpUtils.httpTaskRequest(this.plat, str, str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str, str3, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setExpressViewAcceptedSize(Utils.px2dip(context, Common.width), Utils.px2dip(context, Common.height)).setOrientation(1).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(context);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadRewardVideoAd(adSlotBuild, new TTAdNative.RewardVideoAdListener() { // from class: cj.mobile.ad.TTSDK.18
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onError(int i, String str4) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str, str3, Integer.valueOf(i));
                    LogUtils.logV("reward", TTSDK.this.plat + "-" + str + "-" + i + "---" + str4);
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(TTSDK.this.plat, str);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
                    Map<String, Object> mediaExtraInfo;
                    Object obj;
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    TTSDK.this.ttRewardVideoAd = tTRewardVideoAd;
                    if (TTSDK.this.isBidding) {
                        try {
                            mediaExtraInfo = TTSDK.this.ttRewardVideoAd.getMediaExtraInfo();
                        } catch (Exception unused) {
                        }
                        int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                        if (iIntValue < TTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(TTSDK.this.plat, str, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str + "-" + iIntValue + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(TTSDK.this.plat, str);
                                return;
                            }
                            return;
                        }
                        TTSDK.this.priceCpm = iIntValue;
                    }
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str, str3, "", "");
                    TTSDK.this.bindRewardVideo(context, str2, str3, tTRewardVideoAd, cJRewardListener);
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(TTSDK.this.plat, str, TTSDK.this.priceCpm);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
                public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str, str3, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final int i, final int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.4
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str3;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC18414 runnableC18414 = RunnableC18414.this;
                        TTSDK.this.loadSplashTemp(context, str, str2, str3, i, i2, cJSplashListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadSplashTemp(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        LogUtils.logV(this.adTypeStr + "-load", this.plat + "-" + str3);
        HttpUtils.httpTaskRequest(this.plat, str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str3).setSupportDeepLink(true).setImageAcceptedSize(i, i2).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(context);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadSplashAd(adSlotBuild, new TTAdNative.CSJSplashAdListener() { // from class: cj.mobile.ad.TTSDK.5
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
                public void onSplashLoadFail(CSJAdError cSJAdError) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, Integer.valueOf(cSJAdError.getCode()));
                    if (TTSDK.this.newLoadItemListener != null) {
                        TTSDK.this.newLoadItemListener.onError(TTSDK.this.plat, str3);
                    }
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, TTSDK.this.plat + "-" + str3 + "-" + cSJAdError.getCode() + "---" + cSJAdError.getMsg());
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
                public void onSplashLoadSuccess(CSJSplashAd cSJSplashAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
                public void onSplashRenderFail(CSJSplashAd cSJSplashAd, CSJAdError cSJAdError) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, Integer.valueOf(cSJAdError.getCode()));
                    if (TTSDK.this.newLoadItemListener != null) {
                        TTSDK.this.newLoadItemListener.onError(TTSDK.this.plat, str3);
                    }
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, TTSDK.this.plat + "-" + str3 + "-" + cSJAdError.getCode() + "---" + cSJAdError.getMsg());
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
                public void onSplashRenderSuccess(CSJSplashAd cSJSplashAd) {
                    Map<String, Object> mediaExtraInfo;
                    Object obj;
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    if (cSJSplashAd == null) {
                        HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, "ad=null");
                        LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, TTSDK.this.plat + "ad=null---");
                        if (TTSDK.this.newLoadItemListener != null) {
                            TTSDK.this.newLoadItemListener.onError(TTSDK.this.plat, str3);
                            return;
                        }
                        return;
                    }
                    if (TTSDK.this.isBidding) {
                        try {
                            mediaExtraInfo = cSJSplashAd.getMediaExtraInfo();
                        } catch (Exception unused) {
                        }
                        int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                        if (iIntValue < TTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str3 + "-" + iIntValue + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(TTSDK.this.plat, str3);
                                return;
                            }
                            return;
                        }
                        TTSDK.this.priceCpm = iIntValue;
                    }
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str3, str2, "", "");
                    TTSDK.this.ttSplashAd = cSJSplashAd;
                    TTSDK.this.newLoadItemListener.onLoad(TTSDK.this.plat, str3, TTSDK.this.priceCpm);
                    TTSDK.this.bindSplashListener(context, cSJSplashAd, str2, str, cJSplashListener);
                }
            }, 1000);
            return;
        }
        HttpUtils.httpTaskError(this.plat, str3, str2, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str3);
        }
    }

    public void loadVideoFlow(final Activity activity, final String str, final String str2, final String str3, final int i, final int i2, final CJVideoFlowListener cJVideoFlowListener, final NewLoadItemListener newLoadItemListener) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.TTSDK.24
            @Override // java.lang.Runnable
            public void run() {
                while (Common.isInitSuccessCSJ == 0) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
                Message message = new Message();
                message.obj = str;
                TTSDK.this.handler.sendMessageDelayed(message, C3774b.f5560a);
                TTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.TTSDK.24.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC183824 runnableC183824 = RunnableC183824.this;
                        TTSDK.this.loadVideoFlowTemp(activity, str, str2, str3, i, i2, cJVideoFlowListener, newLoadItemListener);
                    }
                });
            }
        });
    }

    public void loadVideoFlowTemp(final Activity activity, final String str, final String str2, final String str3, int i, int i2, final CJVideoFlowListener cJVideoFlowListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str3;
        this.requestId = str2;
        this.context = activity;
        this.adType = AdType.VideoFlow;
        this.adTypeStr = "videoFlow";
        HttpUtils.httpTaskRequest(this.plat, str, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str, str2, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setExpressViewAcceptedSize(Utils.px2dip(activity, i), Utils.px2dip(activity, i2)).setAdCount(1).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(activity);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadExpressDrawFeedAd(adSlotBuild, new TTAdNative.NativeExpressAdListener() { // from class: cj.mobile.ad.TTSDK.25
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onError(int i3, String str4) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str, str2, Integer.valueOf(i3));
                    LogUtils.logV("VideoFlow", TTSDK.this.plat + "-" + str + "-" + i3 + "---" + str4);
                    newLoadItemListener.onError(TTSDK.this.plat, str);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
                public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                    Object obj;
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError(TTSDK.this.plat, str, str2, "size=0");
                        LogUtils.logV("VideoFlow", TTSDK.this.plat + "---size=0");
                        newLoadItemListener.onError(TTSDK.this.plat, str);
                        return;
                    }
                    int iIntValue = 0;
                    TTSDK.this.videoFlowAd = list.get(0);
                    if (TTSDK.this.isBidding) {
                        try {
                            Map<String, Object> mediaExtraInfo = TTSDK.this.videoFlowAd.getMediaExtraInfo();
                            if (mediaExtraInfo != null && (obj = mediaExtraInfo.get(C5255e.a.f18114h)) != null && (obj instanceof Integer)) {
                                iIntValue = Integer.valueOf(obj.toString()).intValue();
                            }
                        } catch (Exception unused) {
                        }
                        if (iIntValue < TTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(TTSDK.this.plat, str, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str + "-" + iIntValue + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(TTSDK.this.plat, str);
                                return;
                            }
                            return;
                        }
                        TTSDK.this.priceCpm = iIntValue;
                    }
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str, str2, "", "");
                    TTSDK ttsdk2 = TTSDK.this;
                    ttsdk2.videoFlowView = ttsdk2.videoFlowAd.getExpressAdView();
                    TTSDK.this.videoFlowAd.setVideoAdListener(new TTNativeExpressAd.ExpressVideoAdListener() { // from class: cj.mobile.ad.TTSDK.25.1
                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onClickRetry() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onProgressUpdate(long j, long j2) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoAdComplete() {
                            C183925 c183925 = C183925.this;
                            cJVideoFlowListener.onVideoCompleted(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoAdContinuePlay() {
                            C183925 c183925 = C183925.this;
                            cJVideoFlowListener.onVideoResume(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoAdPaused() {
                            C183925 c183925 = C183925.this;
                            cJVideoFlowListener.onVideoPaused(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoAdStartPlay() {
                            C183925 c183925 = C183925.this;
                            cJVideoFlowListener.onVideoStart(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoError(int i3, int i4) {
                            LogUtils.logV("VideoFlow", TTSDK.this.plat + i3 + "--" + i4);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressVideoAdListener
                        public void onVideoLoad() {
                        }
                    });
                    TTSDK.this.videoFlowAd.setCanInterruptVideoPlay(true);
                    TTSDK.this.videoFlowAd.setExpressInteractionListener(new TTNativeExpressAd.AdInteractionListener() { // from class: cj.mobile.ad.TTSDK.25.2
                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdClicked(View view, int i3) {
                            C183925 c183925 = C183925.this;
                            Activity activity2 = activity;
                            String str4 = str3;
                            String str5 = TTSDK.this.plat;
                            C183925 c1839252 = C183925.this;
                            HttpUtils.httpTaskClick(activity2, str4, str5, str, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2);
                            C183925 c1839253 = C183925.this;
                            cJVideoFlowListener.onClick(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.AdInteractionListener
                        public void onAdDismiss() {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onAdShow(View view, int i3) {
                            C183925 c183925 = C183925.this;
                            Activity activity2 = activity;
                            String str4 = str3;
                            String str5 = TTSDK.this.plat;
                            C183925 c1839252 = C183925.this;
                            HttpUtils.httpTaskShow(activity2, str4, str5, str, TTSDK.this.priceCpm, TTSDK.this.deduct, TTSDK.this.userId, str2, "", "", "");
                            C183925 c1839253 = C183925.this;
                            cJVideoFlowListener.onShow(TTSDK.this.videoFlowView);
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderFail(View view, String str4, int i3) {
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                        public void onRenderSuccess(View view, float f, float f2) {
                        }
                    });
                    TTSDK.this.videoFlowAd.render();
                    newLoadItemListener.onLoad(TTSDK.this.plat, str, TTSDK.this.priceCpm);
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str, str2, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str);
        }
    }

    public TTSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public TTSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public TTSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public TTSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public TTSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showBanner(ViewGroup viewGroup) {
        if (this.bannerView != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.bannerView);
        }
    }

    public void showFullScreen(Activity activity) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.fullScreenVideoAd;
        if (tTFullScreenVideoAd != null) {
            tTFullScreenVideoAd.showFullScreenVideoAd(activity);
        }
    }

    public void showInterstitial(Activity activity) {
        LogUtils.logV(this.adTypeStr, this.plat + "-" + this.posId + "-showInterstitial");
        TTFullScreenVideoAd tTFullScreenVideoAd = this.interstitialAd;
        if (tTFullScreenVideoAd != null) {
            tTFullScreenVideoAd.showFullScreenVideoAd(activity);
            return;
        }
        LogUtils.logV(this.adTypeStr, this.plat + "-" + this.posId + "-interstitialAd=null");
    }

    public void showRewardAd(Activity activity) {
        TTRewardVideoAd tTRewardVideoAd = this.ttRewardVideoAd;
        if (tTRewardVideoAd != null) {
            tTRewardVideoAd.showRewardVideoAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        if (this.ttSplashAd != null) {
            viewGroup.removeAllViews();
            viewGroup.addView(this.ttSplashAd.getSplashView());
        }
    }

    public void loadFullTemp(final Activity activity, final String str, final String str2, final String str3, final CJFullListener cJFullListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str3;
        this.context = activity;
        this.adType = AdType.FullScreen;
        this.adTypeStr = "fullScreen";
        LogUtils.logV(this.adTypeStr + "-load", this.plat + "-" + str);
        HttpUtils.httpTaskRequest(this.plat, str, str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str, str3, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str).setAdLoadType(TTAdLoadType.LOAD).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(activity);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadFullScreenVideoAd(adSlotBuild, new TTAdNative.FullScreenVideoAdListener() { // from class: cj.mobile.ad.TTSDK.15
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onError(int i, String str4) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(TTSDK.this.plat, str, str3, Integer.valueOf(i));
                    LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + i + "---" + str4);
                    newLoadItemListener.onError(TTSDK.this.plat, str);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
                    Map<String, Object> mediaExtraInfo;
                    Object obj;
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    TTSDK.this.fullScreenVideoAd = tTFullScreenVideoAd;
                    if (TTSDK.this.isBidding) {
                        try {
                            mediaExtraInfo = TTSDK.this.fullScreenVideoAd.getMediaExtraInfo();
                        } catch (Exception unused) {
                        }
                        int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                        if (iIntValue < TTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(TTSDK.this.plat, str, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str + "-" + iIntValue + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(TTSDK.this.plat, str);
                                return;
                            }
                            return;
                        }
                        TTSDK.this.priceCpm = iIntValue;
                    }
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str, str3, "", "");
                    newLoadItemListener.onLoad(TTSDK.this.plat, str, TTSDK.this.priceCpm);
                    TTSDK.this.bindFullListener(activity, str3, str2, tTFullScreenVideoAd, cJFullListener);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str, str3, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str);
        }
    }

    public void loadInterstitialTemp(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.newLoadItemListener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        LogUtils.logV(this.adTypeStr + "-load", this.plat + "-" + str3);
        HttpUtils.httpTaskRequest(this.plat, str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError(this.plat, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(this.plat, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(str3).setAdLoadType(TTAdLoadType.LOAD).build();
        TTAdNative tTAdNativeCreateAdNative = TTAdSdk.getAdManager().createAdNative(context);
        if (tTAdNativeCreateAdNative != null) {
            tTAdNativeCreateAdNative.loadFullScreenVideoAd(adSlotBuild, new TTAdNative.FullScreenVideoAdListener() { // from class: cj.mobile.ad.TTSDK.12
                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onError(int i, String str4) {
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    newLoadItemListener.onError(TTSDK.this.plat, str3);
                    LogUtils.logV("Interstitial", TTSDK.this.plat + "-" + str3 + "-" + i + "---" + str4);
                    HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, Integer.valueOf(i));
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
                    Map<String, Object> mediaExtraInfo;
                    Object obj;
                    if (TTSDK.this.isCallBack) {
                        return;
                    }
                    TTSDK.this.isCallBack = true;
                    TTSDK.this.interstitialAd = tTFullScreenVideoAd;
                    if (TTSDK.this.isBidding) {
                        try {
                            mediaExtraInfo = TTSDK.this.interstitialAd.getMediaExtraInfo();
                        } catch (Exception unused) {
                        }
                        int iIntValue = (mediaExtraInfo == null || (obj = mediaExtraInfo.get(C5255e.a.f18114h)) == null || !(obj instanceof Integer)) ? 0 : Integer.valueOf(obj.toString()).intValue();
                        if (iIntValue < TTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(TTSDK.this.plat, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(TTSDK.this.adTypeStr, TTSDK.this.plat + "-" + str3 + "-" + iIntValue + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(TTSDK.this.plat, str3);
                                return;
                            }
                            return;
                        }
                        TTSDK.this.priceCpm = iIntValue;
                    }
                    TTSDK ttsdk = TTSDK.this;
                    ttsdk.priceCpm = (int) (((double) ttsdk.priceCpm) * (((double) (10000 - TTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(TTSDK.this.plat, TTSDK.this.priceCpm, TTSDK.this.deduct, str3, str2, "", "");
                    TTSDK.this.bindInsertListener(context, str, str2, tTFullScreenVideoAd, cJInterstitialListener, newLoadItemListener);
                    newLoadItemListener.onLoad(TTSDK.this.plat, str3, TTSDK.this.priceCpm);
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoCached() {
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
                public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
                }
            });
            return;
        }
        HttpUtils.httpTaskError(this.plat, str3, str2, "ttAdNative=null");
        LogUtils.logV(this.adTypeStr, this.plat + "-" + str3 + "-ttAdNative=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(this.plat, str3);
        }
    }
}
