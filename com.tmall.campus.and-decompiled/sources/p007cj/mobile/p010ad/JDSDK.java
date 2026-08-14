package p007cj.mobile.p010ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.jd.ad.sdk.bl.initsdk.JADPrivateController;
import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import com.jd.ad.sdk.bl.initsdk.JADYunSdkConfig;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.feed.JADFeed;
import com.jd.ad.sdk.feed.JADFeedListener;
import com.jd.ad.sdk.splash.JADSplash;
import com.jd.ad.sdk.splash.JADSplashListener;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.mobile.utils.Utils;

/* JADX INFO: loaded from: classes.dex */
public class JDSDK {
    public int adType;
    public String adTypeStr;
    public String cjPosId;
    public Context context;
    public int deduct;
    public String desc;
    public String extend;
    public String imageUrl;
    public boolean isBidding;
    public boolean isCallBack;
    public NewLoadItemListener listener;
    public JADFeed nativeExpress;
    public View nativeView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public JADSplash splash;
    public View splashView;
    public String title;
    public String userId;
    public final String plat = Common.jdStr;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.JDSDK.3
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (JDSDK.this.isCallBack) {
                return;
            }
            JDSDK.this.isCallBack = true;
            LogUtils.logV(JDSDK.this.adTypeStr, "jd-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.jdStr, str, JDSDK.this.requestId, "timeOut");
            JDSDK.this.listener.onError(Common.jdStr, str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public JADYunSdkConfig getConfig(final Context context, String str) {
        return new JADYunSdkConfig.Builder().setAppId(str).setPrivateController(new JADPrivateController() { // from class: cj.mobile.ad.JDSDK.2
            public String getOaid() {
                return PhoneUtils.getOaid(context);
            }

            public boolean isCanUseIP() {
                return !Common.privacyCompliance;
            }

            public boolean isCanUseLocation() {
                return !Common.privacyCompliance;
            }
        }).build();
    }

    public void destroyNativeExpress() {
        if (this.nativeExpress != null) {
            this.splash.destroy();
        }
        this.nativeExpress = null;
        if (this.nativeView != null) {
            this.nativeView = null;
        }
    }

    public void destroySplash() {
        JADSplash jADSplash = this.splash;
        if (jADSplash != null) {
            jADSplash.destroy();
        }
        this.splash = null;
        if (this.splashView != null) {
            this.splashView = null;
        }
    }

    public String getDesc() {
        return this.desc;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public View getNativeExpressView() {
        return this.nativeView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVersionCode() {
        return JADYunSdk.getSDKVersion();
    }

    public void init(final Context context, final String str) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.JDSDK.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Context context2 = context;
                JADYunSdk.init(context2, JDSDK.this.getConfig(context2, str));
                LogUtils.logV("init-jd", "version-" + JDSDK.this.getVersionCode() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        this.listener = newLoadItemListener;
        this.cjPosId = str2;
        this.requestId = str;
        this.posId = str3;
        this.context = context;
        this.adType = AdType.NativeExpress;
        this.adTypeStr = "nativeExpress";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "jd-" + str3);
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HttpUtils.httpTaskRequest(Common.jdStr, str3, str);
        JADFeed jADFeed = new JADFeed(context, new JADSlot.Builder().setSlotID(str3).setSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).setCloseButtonHidden(false).build());
        this.nativeExpress = jADFeed;
        jADFeed.loadAd(new JADFeedListener() { // from class: cj.mobile.ad.JDSDK.5
            public void onClick() {
                cJNativeExpressListener.onClick(JDSDK.this.nativeView);
                HttpUtils.httpTaskClick(context, str2, Common.jdStr, str3, JDSDK.this.priceCpm, JDSDK.this.deduct, "", str);
            }

            public void onClose() {
                cJNativeExpressListener.onClose(JDSDK.this.nativeView);
            }

            public void onExposure() {
                HttpUtils.httpTaskShow(JDSDK.this.context, str2, Common.jdStr, str3, JDSDK.this.priceCpm, JDSDK.this.deduct, JDSDK.this.userId, str, "", JDSDK.this.imageUrl, "");
                cJNativeExpressListener.onShow(JDSDK.this.nativeView);
            }

            public void onLoadFailure(int i3, String str5) {
                if (JDSDK.this.isCallBack) {
                    return;
                }
                JDSDK.this.isCallBack = true;
                HttpUtils.httpTaskError(Common.jdStr, str3, str, Integer.valueOf(i3));
                LogUtils.logV("NativeExpress", Common.jdStr + i3 + "---" + str5);
                newLoadItemListener.onError(Common.jdStr, str3);
            }

            public void onLoadSuccess() {
            }

            public void onRenderFailure(int i3, String str5) {
            }

            public void onRenderSuccess(View view) {
                if (JDSDK.this.isCallBack) {
                    return;
                }
                JDSDK.this.isCallBack = true;
                JDSDK.this.nativeView = view;
                if (JDSDK.this.isBidding && JDSDK.this.nativeExpress.getExtra() != null) {
                    int price = JDSDK.this.nativeExpress.getExtra().getPrice();
                    if (price < JDSDK.this.priceCpm) {
                        HttpUtils.httpTaskError(Common.jdStr, str3, str, "bidding-eCpm<后台设定");
                        LogUtils.logV("reward", "jd-" + str3 + "-bidding-eCpm<后台设定");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.jdStr, str3);
                            return;
                        }
                        return;
                    }
                    JDSDK.this.priceCpm = price;
                }
                JDSDK jdsdk = JDSDK.this;
                jdsdk.priceCpm = (int) (((double) jdsdk.priceCpm) * (((double) (10000 - JDSDK.this.deduct)) / 10000.0d));
                if (JDSDK.this.nativeExpress.getJADMaterialData() != null && JDSDK.this.nativeExpress.getJADMaterialData().getImageUrls() != null && JDSDK.this.nativeExpress.getJADMaterialData().getImageUrls().size() > 0) {
                    JDSDK jdsdk2 = JDSDK.this;
                    jdsdk2.imageUrl = (String) jdsdk2.nativeExpress.getJADMaterialData().getImageUrls().get(0);
                    JDSDK jdsdk3 = JDSDK.this;
                    jdsdk3.title = jdsdk3.nativeExpress.getJADMaterialData().getTitle();
                    JDSDK jdsdk4 = JDSDK.this;
                    jdsdk4.desc = jdsdk4.nativeExpress.getJADMaterialData().getDescription();
                }
                HttpUtils.httpTaskSuccess(Common.jdStr, JDSDK.this.priceCpm, JDSDK.this.deduct, str3, str, JDSDK.this.imageUrl, "");
                NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                if (newLoadItemListener3 != null) {
                    newLoadItemListener3.onLoad(Common.jdStr, str3, JDSDK.this.priceCpm);
                }
            }
        });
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
        LogUtils.logV(str4, "jd-" + str3);
        this.isCallBack = false;
        Message message = new Message();
        message.obj = str3;
        this.handler.sendMessageDelayed(message, C3774b.f5560a);
        HttpUtils.httpTaskRequest(Common.jdStr, str3, str2);
        if (this.context != null) {
            JADSplash jADSplash = new JADSplash(context, new JADSlot.Builder().setSlotID(str3).setSize(Utils.px2dip(context, i), Utils.px2dip(context, i2)).setTolerateTime(3000.0f).setSkipTime(5).setSkipButtonHidden(false).build());
            this.splash = jADSplash;
            jADSplash.loadAd(new JADSplashListener() { // from class: cj.mobile.ad.JDSDK.4
                public void onClick() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                    HttpUtils.httpTaskClick(context, str, Common.jdStr, str3, JDSDK.this.priceCpm, JDSDK.this.deduct, "", str2);
                }

                public void onClose() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClose();
                    }
                }

                public void onExposure() {
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                    HttpUtils.httpTaskShow(JDSDK.this.context, str, Common.jdStr, str3, JDSDK.this.priceCpm, JDSDK.this.deduct, JDSDK.this.userId, str2, "", JDSDK.this.imageUrl, "");
                }

                public void onLoadFailure(int i3, String str5) {
                    if (JDSDK.this.isCallBack) {
                        return;
                    }
                    LogUtils.logV(MediationConstant.RIT_TYPE_SPLASH, "jd-" + str3 + "-" + i3 + "-" + str5);
                    JDSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jdStr, str3, str2, Integer.valueOf(i3));
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jdStr, str3);
                    }
                }

                public void onLoadSuccess() {
                }

                public void onRenderFailure(int i3, String str5) {
                }

                public void onRenderSuccess(View view) {
                    if (JDSDK.this.isCallBack) {
                        return;
                    }
                    JDSDK.this.isCallBack = true;
                    JDSDK.this.splashView = view;
                    if (JDSDK.this.isBidding && JDSDK.this.splash != null && JDSDK.this.splash.getJADExtra() != null) {
                        int price = JDSDK.this.splash.getJADExtra().getPrice();
                        if (price < JDSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jdStr, str3, str2, "bidding-eCpm<后台设定");
                            LogUtils.logV(JDSDK.this.adTypeStr, "jd-" + str3 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.jdStr, str3);
                                return;
                            }
                            return;
                        }
                        JDSDK.this.priceCpm = price;
                    }
                    if (JDSDK.this.splash.getJADMaterialData() != null && JDSDK.this.splash.getJADMaterialData().getImageUrls() != null && JDSDK.this.splash.getJADMaterialData().getImageUrls().size() > 0) {
                        JDSDK jdsdk = JDSDK.this;
                        jdsdk.imageUrl = (String) jdsdk.splash.getJADMaterialData().getImageUrls().get(0);
                        JDSDK jdsdk2 = JDSDK.this;
                        jdsdk2.title = jdsdk2.splash.getJADMaterialData().getTitle();
                        JDSDK jdsdk3 = JDSDK.this;
                        jdsdk3.desc = jdsdk3.splash.getJADMaterialData().getDescription();
                    }
                    JDSDK jdsdk4 = JDSDK.this;
                    jdsdk4.priceCpm = (int) (((double) jdsdk4.priceCpm) * (((double) (10000 - JDSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jdStr, JDSDK.this.priceCpm, JDSDK.this.deduct, str3, str2, JDSDK.this.imageUrl, "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.jdStr, str3, JDSDK.this.priceCpm);
                    }
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onLoad();
                    }
                }
            });
        } else {
            if (this.isCallBack) {
                return;
            }
            this.isCallBack = true;
            HttpUtils.httpTaskError(Common.jdStr, str3, str2, "context=null");
            LogUtils.logV(this.adTypeStr, "jd-" + str3 + "-context=null");
            if (newLoadItemListener != null) {
                newLoadItemListener.onError(Common.jdStr, str3);
            }
        }
    }

    public JDSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public JDSDK setInfo(String str, String str2) {
        this.userId = str;
        this.extend = str2;
        return this;
    }

    public JDSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public JDSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showSplash(ViewGroup viewGroup) {
        View view = this.splashView;
        if (view != null) {
            viewGroup.addView(view);
        }
    }
}
