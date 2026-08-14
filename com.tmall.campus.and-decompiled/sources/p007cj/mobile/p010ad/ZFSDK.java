package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import cj.mobile.zf.ZFCJAdSdk;
import cj.mobile.zf.ad.bean.AdSize;
import cj.mobile.zf.ad.bean.ZFCJAdInfo;
import cj.mobile.zf.ad.bean.ZFCJInterstitialAdInfo;
import cj.mobile.zf.ad.bean.ZFCJNativeAdInfo;
import cj.mobile.zf.ad.impl.ZFCJInterstitialAd;
import cj.mobile.zf.ad.impl.ZFCJNativeAd;
import cj.mobile.zf.ad.impl.ZFCJSplashAd;
import cj.mobile.zf.ad.listener.DeviceParamsController;
import cj.mobile.zf.ad.listener.ZFCJInterstitialAdListener;
import cj.mobile.zf.ad.listener.ZFCJNativeAdListener;
import cj.mobile.zf.ad.listener.ZFCJSplashAdListener;
import cj.mobile.zf.ad.utils.ZFCJAdUtil;
import cj.mobile.zf.exception.ZFCJAdError;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;

/* JADX INFO: loaded from: classes.dex */
public class ZFSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public ZFCJInterstitialAd interstitialAd;
    public ZFCJInterstitialAdInfo interstitialAdInfo;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isServiceShow;
    public NewLoadItemListener loadItemListener;
    public ZFCJNativeAd nativeAd;
    public FrameLayout nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public ZFCJSplashAd splashAd;
    public FrameLayout splashView;
    public String userId;
    public final String plat = Common.zfStr;
    public String prid = "";
    public boolean isVideoSound = true;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.ZFSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (ZFSDK.this.isCallBack) {
                return;
            }
            ZFSDK.this.isCallBack = true;
            LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.zfStr, str, ZFSDK.this.requestId, "timeOut");
            ZFSDK.this.loadItemListener.onError(Common.zfStr, str);
        }
    };

    public void destroyInterstitial() {
        if (this.interstitialAd != null) {
            this.interstitialAd = null;
        }
        if (this.interstitialAdInfo != null) {
            this.interstitialAdInfo = null;
        }
    }

    public void destroySplash() {
        if (this.splashView != null) {
            this.splashView = null;
        }
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public void init(final Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZFCJAdSdk.getInstance().setDeviceParamsController(new DeviceParamsController() { // from class: cj.mobile.ad.ZFSDK.1
            public String getAndroidId() {
                return PhoneUtils.getAndroidId(context);
            }

            public boolean isCanUsePhoneState() {
                return false;
            }

            public boolean isCanUseWifiState() {
                return !Common.privacyCompliance;
            }
        });
        ZFCJAdSdk.getInstance().initZFCJ(context, str);
        LogUtils.logV("init-zf", "success-version-" + ZFCJAdSdk.getSdkVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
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
        LogUtils.logV(str4, "zf-" + str2);
        HttpUtils.httpTaskRequest(Common.zfStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.zfStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "zf-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.zfStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        if (context instanceof Activity) {
            ZFCJInterstitialAd zFCJInterstitialAd = new ZFCJInterstitialAd((Activity) context);
            this.interstitialAd = zFCJInterstitialAd;
            zFCJInterstitialAd.setZFCJAdId(str2);
            this.interstitialAd.setCloseTime(5000L);
            this.interstitialAd.setZFCJAdListener(new ZFCJInterstitialAdListener() { // from class: cj.mobile.ad.ZFSDK.4
                public void onAdClick(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo, String str5) {
                }

                public void onAdFailed(ZFCJAdError zFCJAdError) {
                    if (ZFSDK.this.isCallBack) {
                        return;
                    }
                    ZFSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.zfStr, str2, str3, zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.zfStr, str2);
                    }
                    LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-" + zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                }

                public void onAdReady(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo) {
                }

                public void onAdClick(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo) {
                    HttpUtils.httpTaskClick(context, str, Common.zfStr, str2, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str3);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                public void onAdClose(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo) {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                public void onAdExpose(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo) {
                    HttpUtils.httpTaskShow(context, str, Common.zfStr, str2, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str3, ZFSDK.this.prid, "", "");
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }

                public void onAdReceive(ZFCJInterstitialAdInfo zFCJInterstitialAdInfo) {
                    if (ZFSDK.this.isCallBack) {
                        return;
                    }
                    ZFSDK.this.isCallBack = true;
                    if (ZFSDK.this.interstitialAd == null) {
                        HttpUtils.httpTaskError(Common.zfStr, str2, str3, "ad=null");
                        LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.zfStr, str2);
                            return;
                        }
                        return;
                    }
                    if (zFCJInterstitialAdInfo == null) {
                        HttpUtils.httpTaskError(Common.zfStr, str2, str3, "adInfo=null");
                        LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-adInfo=null");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.zfStr, str2);
                            return;
                        }
                        return;
                    }
                    ZFSDK.this.interstitialAdInfo = zFCJInterstitialAdInfo;
                    if (ZFSDK.this.isBidding) {
                        if (ZFSDK.this.interstitialAd.getZFCJBidPrice() < ZFSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.zfStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                            if (newLoadItemListener4 != null) {
                                newLoadItemListener4.onError(Common.zfStr, str2);
                                return;
                            }
                            return;
                        }
                        ZFSDK zfsdk = ZFSDK.this;
                        zfsdk.priceCpm = zfsdk.interstitialAd.getZFCJBidPrice();
                    }
                    ZFSDK zfsdk2 = ZFSDK.this;
                    zfsdk2.prid = zfsdk2.interstitialAd.getZFCJReqId();
                    ZFSDK zfsdk3 = ZFSDK.this;
                    zfsdk3.priceCpm = (int) (((double) zfsdk3.priceCpm) * (((double) (10000 - ZFSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.zfStr, ZFSDK.this.priceCpm, ZFSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener5 = newLoadItemListener;
                    if (newLoadItemListener5 != null) {
                        newLoadItemListener5.onLoad(Common.zfStr, str2, ZFSDK.this.priceCpm);
                    }
                }
            });
            this.interstitialAd.loadZFCJAd();
            return;
        }
        HttpUtils.httpTaskError(Common.zfStr, str2, str3, "context no activity");
        LogUtils.logV(this.adTypeStr, "zf-" + str2 + "-context no activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.zfStr, str2);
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
        LogUtils.logV(str4, "zf-" + str2);
        HttpUtils.httpTaskRequest(Common.zfStr, str2, str3);
        if (context == null) {
            HttpUtils.httpTaskError(Common.zfStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "zf-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.zfStr, str2);
                return;
            }
            return;
        }
        if (context instanceof Activity) {
            this.isCallBack = false;
            this.nativeExpressView = new FrameLayout(context);
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            ZFCJNativeAd zFCJNativeAd = new ZFCJNativeAd((Activity) context);
            this.nativeAd = zFCJNativeAd;
            zFCJNativeAd.setZFCJAdId(str2);
            this.nativeAd.setZFCJAdListener(new ZFCJNativeAdListener() { // from class: cj.mobile.ad.ZFSDK.5
                public void onAdClick(ZFCJNativeAdInfo zFCJNativeAdInfo, String str5) {
                }

                public void onAdFailed(ZFCJAdError zFCJAdError) {
                    if (ZFSDK.this.isCallBack) {
                        return;
                    }
                    ZFSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.zfStr, str2, str3, zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.zfStr, str2);
                    }
                    LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-" + zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                }

                public void onAdReceive(List<ZFCJNativeAdInfo> list) {
                    if (ZFSDK.this.isCallBack) {
                        return;
                    }
                    ZFSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError(Common.zfStr, str2, str3, "list=null");
                        LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-list=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.zfStr, str2);
                            return;
                        }
                        return;
                    }
                    ZFCJAdUtil.showZFCJNaiveAd(ZFSDK.this.nativeExpressView, list.get(0));
                    if (ZFSDK.this.isBidding) {
                        if (ZFSDK.this.nativeAd.getZFCJBidPrice() < ZFSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.zfStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.zfStr, str2);
                                return;
                            }
                            return;
                        }
                        try {
                            ZFSDK zfsdk = ZFSDK.this;
                            zfsdk.priceCpm = zfsdk.nativeAd.getZFCJBidPrice();
                        } catch (Exception unused) {
                            ZFSDK.this.priceCpm = 0;
                        }
                    }
                    ZFSDK zfsdk2 = ZFSDK.this;
                    zfsdk2.prid = zfsdk2.nativeAd.getZFCJReqId();
                    ZFSDK zfsdk3 = ZFSDK.this;
                    zfsdk3.priceCpm = (int) (((double) zfsdk3.priceCpm) * (((double) (10000 - ZFSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.zfStr, ZFSDK.this.priceCpm, ZFSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.zfStr, str2, ZFSDK.this.priceCpm);
                    }
                }

                public void onRenderFailed(ZFCJNativeAdInfo zFCJNativeAdInfo, ZFCJAdError zFCJAdError) {
                    if (ZFSDK.this.isCallBack) {
                        return;
                    }
                    ZFSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.zfStr, str2, str3, zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.zfStr, str2);
                    }
                    LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str2 + "-" + zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                }

                public void onAdClick(ZFCJNativeAdInfo zFCJNativeAdInfo) {
                    HttpUtils.httpTaskClick(context, str, Common.zfStr, str2, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str3);
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onClick(ZFSDK.this.nativeExpressView);
                    }
                }

                public void onAdClose(ZFCJNativeAdInfo zFCJNativeAdInfo) {
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onClose(ZFSDK.this.nativeExpressView);
                    }
                }

                public void onAdExpose(ZFCJNativeAdInfo zFCJNativeAdInfo) {
                    HttpUtils.httpTaskShow(context, str, Common.zfStr, str2, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str3, ZFSDK.this.prid, "", "");
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onShow(ZFSDK.this.nativeExpressView);
                    }
                }
            });
            this.nativeAd.loadZFCJAd();
            return;
        }
        HttpUtils.httpTaskError(Common.zfStr, str2, str3, "context no activity");
        LogUtils.logV(this.adTypeStr, "zf-" + str2 + "-context no activity");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.zfStr, str2);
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
        LogUtils.logV(this.adTypeStr + "-load", "zf-" + str3);
        HttpUtils.httpTaskRequest(Common.zfStr, str3, str2);
        if (context == null) {
            HttpUtils.httpTaskError(Common.zfStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "zf-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.zfStr, str3);
                return;
            }
            return;
        }
        if (!Common.isOpenShake) {
            HttpUtils.httpTaskError(Common.zfStr, str3, str2, "shake=false,off");
            LogUtils.logV(this.adTypeStr, "zf-" + str3 + "-shake=false,off");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.zfStr, str3);
                return;
            }
            return;
        }
        if (!(context instanceof Activity)) {
            HttpUtils.httpTaskError(Common.zfStr, str3, str2, "context no activity");
            LogUtils.logV(this.adTypeStr, "zf-" + str3 + "-context no activity");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.zfStr, str3);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        this.splashView = new FrameLayout(context);
        ZFCJSplashAd zFCJSplashAd = new ZFCJSplashAd((Activity) context, this.splashView);
        this.splashAd = zFCJSplashAd;
        zFCJSplashAd.setAdSize(new AdSize(i, i2));
        this.splashAd.setZFCJAdId(str3);
        this.splashAd.setZFCJAdListener(new ZFCJSplashAdListener() { // from class: cj.mobile.ad.ZFSDK.3
            public void onAdClick(ZFCJAdInfo zFCJAdInfo) {
                HttpUtils.httpTaskClick(context, str, Common.zfStr, str3, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str2);
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClick();
                }
            }

            public void onAdClose(ZFCJAdInfo zFCJAdInfo) {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }

            public void onAdExpose(ZFCJAdInfo zFCJAdInfo) {
                HttpUtils.httpTaskShow(context, str, Common.zfStr, str3, ZFSDK.this.priceCpm, ZFSDK.this.deduct, ZFSDK.this.userId, str2, ZFSDK.this.prid, "", "");
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onShow();
                }
            }

            public void onAdFailed(ZFCJAdError zFCJAdError) {
                if (ZFSDK.this.isCallBack) {
                    return;
                }
                ZFSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.zfStr, str3, str2, zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.zfStr, str3);
                }
                LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str3 + "-" + zFCJAdError.errorCode() + "-" + zFCJAdError.errorMsg());
            }

            public void onAdReceive(ZFCJAdInfo zFCJAdInfo) {
                if (ZFSDK.this.isCallBack) {
                    return;
                }
                ZFSDK.this.isCallBack = true;
                if (ZFSDK.this.splashAd == null) {
                    HttpUtils.httpTaskError(Common.zfStr, str3, str2, "ad=null");
                    LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str3 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.zfStr, str3);
                        return;
                    }
                    return;
                }
                if (ZFSDK.this.isBidding) {
                    if (ZFSDK.this.splashAd.getZFCJBidPrice() < ZFSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.zfStr, str3, str2, "bidding-eCpm<后台设定");
                        LogUtils.logV(ZFSDK.this.adTypeStr, "zf-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.zfStr, str3);
                            return;
                        }
                        return;
                    }
                    try {
                        ZFSDK zfsdk = ZFSDK.this;
                        zfsdk.priceCpm = zfsdk.splashAd.getZFCJBidPrice();
                    } catch (Exception unused) {
                        ZFSDK.this.priceCpm = 0;
                    }
                }
                ZFSDK zfsdk2 = ZFSDK.this;
                zfsdk2.prid = zfsdk2.splashAd.getZFCJReqId();
                HttpUtils.httpTaskSuccess(Common.zfStr, ZFSDK.this.priceCpm, ZFSDK.this.deduct, str3, str2, "", "");
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.zfStr, str3, ZFSDK.this.priceCpm);
                }
            }

            public void onAdSkip(ZFCJAdInfo zFCJAdInfo) {
                CJSplashListener cJSplashListener2 = cJSplashListener;
                if (cJSplashListener2 != null) {
                    cJSplashListener2.onClose();
                }
            }

            public void onAdTick(long j) {
            }
        });
        this.splashAd.loadZFCJAd();
    }

    public ZFSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public ZFSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public ZFSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public ZFSDK setIsServiceShow(boolean z) {
        this.isServiceShow = z;
        return this;
    }

    public ZFSDK setIsVideoSound(boolean z) {
        this.isVideoSound = z;
        return this;
    }

    public ZFSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Activity activity) {
        ZFCJInterstitialAdInfo zFCJInterstitialAdInfo = this.interstitialAdInfo;
        if (zFCJInterstitialAdInfo != null) {
            zFCJInterstitialAdInfo.showInterstitial(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        FrameLayout frameLayout = this.splashView;
        if (frameLayout != null) {
            viewGroup.addView(frameLayout);
        }
    }
}
