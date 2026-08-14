package p007cj.mobile.p010ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.ads.AdParam;
import com.huawei.hms.ads.BiddingInfo;
import com.huawei.hms.ads.BiddingParam;
import com.huawei.hms.ads.HwAds;
import com.huawei.hms.ads.splash.SplashAd;
import com.huawei.hms.ads.splash.SplashAdDisplayListener;
import com.huawei.hms.ads.splash.SplashView;
import com.huawei.hms.ads.splash.listener.SplashListener;
import com.huawei.hms.ads.splash.listener.SplashLoadListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;

/* JADX INFO: loaded from: classes.dex */
public class HWSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String extend;
    public boolean isBidding;
    public boolean isCallBack;
    public NewLoadItemListener listener;
    public String posId;
    public int priceCpm;
    public String requestId;
    public SplashAd splashAd;
    public SplashView splashView;
    public String userId;
    public final String plat = Common.hwStr;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.HWSDK.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (HWSDK.this.isCallBack) {
                return;
            }
            HWSDK.this.isCallBack = true;
            LogUtils.logV(HWSDK.this.adTypeStr, "hw-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.hwStr, str, HWSDK.this.requestId, "timeOut");
            if (HWSDK.this.listener != null) {
                HWSDK.this.listener.onError(Common.hwStr, str);
            }
        }
    };

    private int getScreenOrientation(Context context) {
        return context.getResources().getConfiguration().orientation == 2 ? 0 : 1;
    }

    public void destroySplash() {
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public void init(Context context) {
        HwAds.init(context);
        Common.isInitSuccessHW = 1;
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Splash;
        this.adTypeStr = MediationConstant.RIT_TYPE_SPLASH;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "hw-" + str2);
        HttpUtils.httpTaskRequest(Common.hwStr, str2, str3);
        if (this.context == null) {
            HttpUtils.httpTaskError(Common.hwStr, str2, str3, "context=null");
            LogUtils.logV(this.adTypeStr, "hw-" + str2 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.hwStr, str2);
                return;
            }
            return;
        }
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str2;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        AdParam.Builder builder = new AdParam.Builder();
        builder.addBiddingParamMap(str2, new BiddingParam());
        SplashAd splashAd = new SplashAd(this.context);
        this.splashAd = splashAd;
        splashAd.setAdParam(str2, getScreenOrientation(this.context), builder.build());
        this.splashAd.setAudioFocusType(1);
        this.splashAd.setSplashListener(new SplashListener() { // from class: cj.mobile.ad.HWSDK.2
            public void onAdDismissed() {
                cJSplashListener.onClose();
                LogUtils.logV("splash-hw", "onAdDismissed");
            }

            public void onAdError(int i) {
                cJSplashListener.onClose();
                LogUtils.logV("splash-hw", "onAdError");
            }

            public void onAdShowStart() {
                LogUtils.logV("splash-hw", "onAdShowStart");
            }
        });
        this.splashAd.loadAd(new SplashLoadListener() { // from class: cj.mobile.ad.HWSDK.3
            public void onAdFailed(int i) {
                if (HWSDK.this.isCallBack) {
                    return;
                }
                HWSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.hwStr, str2, str3, Integer.valueOf(i));
                LogUtils.logV(HWSDK.this.adTypeStr, "hw-" + str2 + "-" + i);
                NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                if (newLoadItemListener2 != null) {
                    newLoadItemListener2.onError(Common.hwStr, str2);
                }
            }

            public void onAdLoaded() {
                if (HWSDK.this.isCallBack) {
                    return;
                }
                HWSDK.this.isCallBack = true;
                if (HWSDK.this.splashAd == null) {
                    HttpUtils.httpTaskError(Common.hwStr, str2, str3, "ad=null");
                    LogUtils.logV(HWSDK.this.adTypeStr, "hw-" + str2 + "-ad=null");
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.hwStr, str2);
                        return;
                    }
                    return;
                }
                if (HWSDK.this.isBidding && HWSDK.this.splashAd.getBiddingInfo() != null) {
                    BiddingInfo biddingInfo = HWSDK.this.splashAd.getBiddingInfo();
                    if (biddingInfo.getPrice().floatValue() * 100.0f < HWSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.hwStr, str2, str3, "bidding-eCpm<后台设定");
                        LogUtils.logV(HWSDK.this.adTypeStr, "hw-" + str2 + "-" + biddingInfo.getPrice() + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                        if (newLoadItemListener3 != null) {
                            newLoadItemListener3.onError(Common.hwStr, str2);
                            return;
                        }
                        return;
                    }
                    HWSDK.this.priceCpm = (int) (biddingInfo.getPrice().floatValue() * 100.0f);
                }
                HWSDK hwsdk = HWSDK.this;
                hwsdk.priceCpm = (int) (((double) hwsdk.priceCpm) * (((double) (10000 - HWSDK.this.deduct)) / 10000.0d));
                HttpUtils.httpTaskSuccess(Common.hwStr, HWSDK.this.priceCpm, HWSDK.this.deduct, str2, str3, "", "");
                HWSDK hwsdk2 = HWSDK.this;
                hwsdk2.splashView = hwsdk2.splashAd.getSplashView();
                HWSDK.this.splashView.setAdDisplayListener(new SplashAdDisplayListener() { // from class: cj.mobile.ad.HWSDK.3.1
                    public void onAdClick() {
                        C17333 c17333 = C17333.this;
                        HttpUtils.httpTaskClick(context, str, Common.hwStr, str2, HWSDK.this.priceCpm, HWSDK.this.deduct, HWSDK.this.userId, str3);
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onClick();
                        }
                        LogUtils.logV("splash-hw", IAdInterListener.AdCommandType.AD_CLICK);
                    }

                    public void onAdShowed() {
                        C17333 c17333 = C17333.this;
                        HttpUtils.httpTaskShow(context, str, Common.hwStr, str2, HWSDK.this.priceCpm, HWSDK.this.deduct, HWSDK.this.userId, str3, "", "", "");
                        CJSplashListener cJSplashListener2 = cJSplashListener;
                        if (cJSplashListener2 != null) {
                            cJSplashListener2.onShow();
                        }
                        LogUtils.logV("splash-hw", "onAdShowed");
                    }
                });
                NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                if (newLoadItemListener4 != null) {
                    newLoadItemListener4.onLoad(Common.hwStr, str2, HWSDK.this.priceCpm);
                }
            }
        });
    }

    public HWSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public HWSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public HWSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public HWSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showSplash(ViewGroup viewGroup) {
        if (this.splashAd != null) {
            viewGroup.addView((View) this.splashView, new ViewGroup.LayoutParams(-1, -1));
            this.splashAd.showAd(false);
        }
    }
}
