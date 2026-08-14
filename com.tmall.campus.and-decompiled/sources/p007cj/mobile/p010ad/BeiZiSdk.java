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
import com.beizi.fusion.AdListener;
import com.beizi.fusion.BeiZis;
import com.beizi.fusion.InterstitialAd;
import com.beizi.fusion.InterstitialAdListener;
import com.beizi.fusion.NativeAd;
import com.beizi.fusion.NativeAdListener;
import com.beizi.fusion.SplashAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class BeiZiSdk {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public InterstitialAd interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public NewLoadItemListener listener;
    public NativeAd nativeAd;
    public View nativeExpressView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public SplashAd splashAd;
    public final String plat = "as";
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.BeiZiSdk.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (BeiZiSdk.this.isCallBack) {
                return;
            }
            BeiZiSdk.this.isCallBack = true;
            LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str + "----timeOut");
            HttpUtils.httpTaskError("as", str, BeiZiSdk.this.requestId, "timeOut");
            BeiZiSdk.this.listener.onError("as", str);
        }
    };

    public void destroySplash() {
    }

    public View getNativeExpressView() {
        return this.nativeExpressView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public void getVersionCode() {
        LogUtils.logI("code-as", "version-" + BeiZis.getSdkVersion());
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.BeiZiSdk.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = str;
                Common.beiZiAppKey = str2;
                BeiZis.init(context, str2);
                Common.isInitSuccessBZ = 1;
                BeiZis.setSupportPersonalized(true ^ Common.offPersonal);
                LogUtils.logV("init-as", "version-" + BeiZis.getSdkVersion() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str2;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "as-" + str2);
        HttpUtils.httpTaskRequest("as", str2, str3);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            InterstitialAd interstitialAd = new InterstitialAd(context, str2, new InterstitialAdListener() { // from class: cj.mobile.ad.BeiZiSdk.4
                @Override // com.beizi.fusion.InterstitialAdListener
                public void onAdClick() {
                    HttpUtils.httpTaskClick(context, str, "as", str2, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str3);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                @Override // com.beizi.fusion.InterstitialAdListener
                public void onAdClosed() {
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClose();
                    }
                }

                @Override // com.beizi.fusion.InterstitialAdListener
                public void onAdFailed(int i) {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str2 + "-" + i);
                    HttpUtils.httpTaskError("as", str2, str3, Integer.valueOf(i));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("as", str2);
                    }
                }

                @Override // com.beizi.fusion.InterstitialAdListener
                public void onAdLoaded() {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    if (BeiZiSdk.this.interstitialAd == null) {
                        HttpUtils.httpTaskError("as", str2, str3, "AD=null");
                        LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str2 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("as", str2);
                            return;
                        }
                        return;
                    }
                    if (BeiZiSdk.this.isBidding) {
                        if (BeiZiSdk.this.interstitialAd.getECPM() < BeiZiSdk.this.priceCpm) {
                            HttpUtils.httpTaskError("as", str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str2 + "-" + BeiZiSdk.this.interstitialAd.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("as", str2);
                                return;
                            }
                            return;
                        }
                        BeiZiSdk beiZiSdk = BeiZiSdk.this;
                        beiZiSdk.priceCpm = beiZiSdk.interstitialAd.getECPM();
                    }
                    BeiZiSdk beiZiSdk2 = BeiZiSdk.this;
                    beiZiSdk2.priceCpm = (int) (((double) beiZiSdk2.priceCpm) * (((double) (10000 - BeiZiSdk.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("as", BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("as", str2, BeiZiSdk.this.priceCpm);
                    }
                }

                @Override // com.beizi.fusion.InterstitialAdListener
                public void onAdShown() {
                    HttpUtils.httpTaskShow(context, str, "as", str2, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str3, "", "", "");
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }
            }, C3774b.f5560a);
            this.interstitialAd = interstitialAd;
            interstitialAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError("as", str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "as-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("as", str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "as-" + str3);
        HttpUtils.httpTaskRequest("as", str3, str2);
        if (this.context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            NativeAd nativeAd = new NativeAd(context, str3, new NativeAdListener() { // from class: cj.mobile.ad.BeiZiSdk.5
                @Override // com.beizi.fusion.NativeAdListener
                public void onAdClick() {
                    HttpUtils.httpTaskClick(context, str, "as", str3, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str2);
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onClick(BeiZiSdk.this.nativeExpressView);
                    }
                }

                @Override // com.beizi.fusion.NativeAdListener
                public void onAdClosed() {
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onClose(BeiZiSdk.this.nativeExpressView);
                    }
                }

                @Override // com.beizi.fusion.NativeAdListener
                public void onAdFailed(int i3) {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-" + i3);
                    HttpUtils.httpTaskError("as", str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("as", str3);
                    }
                }

                @Override // com.beizi.fusion.NativeAdListener
                public void onAdLoaded(View view) {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    if (BeiZiSdk.this.nativeAd == null) {
                        HttpUtils.httpTaskError("as", str3, str2, "AD=null");
                        LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("as", str3);
                            return;
                        }
                        return;
                    }
                    if (BeiZiSdk.this.isBidding) {
                        if (BeiZiSdk.this.nativeAd.getECPM() < BeiZiSdk.this.priceCpm) {
                            HttpUtils.httpTaskError("as", str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-" + BeiZiSdk.this.nativeAd.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("as", str3);
                                return;
                            }
                            return;
                        }
                        BeiZiSdk beiZiSdk = BeiZiSdk.this;
                        beiZiSdk.priceCpm = beiZiSdk.nativeAd.getECPM();
                    }
                    BeiZiSdk.this.nativeExpressView = view;
                    BeiZiSdk beiZiSdk2 = BeiZiSdk.this;
                    beiZiSdk2.priceCpm = (int) (((double) beiZiSdk2.priceCpm) * (((double) (10000 - BeiZiSdk.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("as", BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("as", str3, BeiZiSdk.this.priceCpm);
                    }
                }

                @Override // com.beizi.fusion.NativeAdListener
                public void onAdShown() {
                    HttpUtils.httpTaskShow(context, str, "as", str3, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str2, "", "", "");
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onShow(BeiZiSdk.this.nativeExpressView);
                    }
                }

                @Override // com.beizi.fusion.NativeAdListener
                public void onAdClosed(View view) {
                    CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                    if (cJNativeExpressListener2 != null) {
                        cJNativeExpressListener2.onClose(view);
                    }
                }
            }, C3774b.f5560a, 1);
            this.nativeAd = nativeAd;
            nativeAd.loadAd(Utils.px2dip(context, i), 0.0f);
            return;
        }
        HttpUtils.httpTaskError("as", str3, str2, "context=null");
        LogUtils.logV(this.adTypeStr, "as-" + str3 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("as", str3);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.posId = str3;
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "as-" + str3);
        HttpUtils.httpTaskRequest("as", str3, str2);
        if (this.context == null) {
            HttpUtils.httpTaskError("as", str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "as-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError("as", str3);
                return;
            }
            return;
        }
        if (Common.isOpenShake) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str3;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            SplashAd splashAd = new SplashAd(context, null, str3, new AdListener() { // from class: cj.mobile.ad.BeiZiSdk.3
                @Override // com.beizi.fusion.AdListener
                public void onAdClicked() {
                    HttpUtils.httpTaskClick(context, str, "as", str3, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str2);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                @Override // com.beizi.fusion.AdListener
                public void onAdClosed() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }

                @Override // com.beizi.fusion.AdListener
                public void onAdFailedToLoad(int i3) {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-" + i3);
                    HttpUtils.httpTaskError("as", str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError("as", str3);
                    }
                }

                @Override // com.beizi.fusion.AdListener
                public void onAdLoaded() {
                    if (BeiZiSdk.this.isCallBack) {
                        return;
                    }
                    BeiZiSdk.this.isCallBack = true;
                    if (BeiZiSdk.this.splashAd == null) {
                        HttpUtils.httpTaskError("as", str3, str2, "AD=null");
                        LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-AD=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError("as", str3);
                            return;
                        }
                        return;
                    }
                    if (BeiZiSdk.this.isBidding) {
                        if (BeiZiSdk.this.splashAd.getECPM() < BeiZiSdk.this.priceCpm) {
                            HttpUtils.httpTaskError("as", str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(BeiZiSdk.this.adTypeStr, "as-" + str3 + "-" + BeiZiSdk.this.splashAd.getECPM() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError("as", str3);
                                return;
                            }
                            return;
                        }
                        BeiZiSdk beiZiSdk = BeiZiSdk.this;
                        beiZiSdk.priceCpm = beiZiSdk.splashAd.getECPM();
                    }
                    BeiZiSdk beiZiSdk2 = BeiZiSdk.this;
                    beiZiSdk2.priceCpm = (int) (((double) beiZiSdk2.priceCpm) * (((double) (10000 - BeiZiSdk.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess("as", BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, str3, str2, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad("as", str3, BeiZiSdk.this.priceCpm);
                    }
                }

                @Override // com.beizi.fusion.AdListener
                public void onAdShown() {
                    HttpUtils.httpTaskShow(context, str, "as", str3, BeiZiSdk.this.priceCpm, BeiZiSdk.this.deduct, "", str2, "", "", "");
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                @Override // com.beizi.fusion.AdListener
                public void onAdTick(long j) {
                }
            }, C3774b.f5560a);
            this.splashAd = splashAd;
            splashAd.loadAd(Utils.px2dip(context, i), Utils.px2dip(context, i2));
            return;
        }
        HttpUtils.httpTaskError("as", str3, str2, "shake=false,off");
        LogUtils.logV(this.adTypeStr, "as-" + str3 + "-shake=false,off");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError("as", str3);
        }
    }

    public BeiZiSdk setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public BeiZiSdk setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public BeiZiSdk setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Activity activity) {
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.showAd(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        SplashAd splashAd = this.splashAd;
        if (splashAd != null) {
            splashAd.show(viewGroup);
        }
    }
}
