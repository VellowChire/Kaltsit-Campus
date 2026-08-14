package p007cj.mobile.p010ad;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bumptech.glide.Glide;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.constants.RenderAdInfo;
import p007cj.mobile.listener.CJInterstitialListener;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.mobile.listener.CJRenderListener;
import p007cj.mobile.listener.CJSplashListener;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.JuTuiInitConfig;
import p007cj.mobile.p013jt.core.JuTuiPrivacyController;
import p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialAd;
import p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.IJuTuiBiddingAdData;
import p007cj.mobile.p013jt.core.nativead.JuTuiNativeAd;
import p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdData;
import p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdLoadListener;
import p007cj.mobile.p013jt.core.nativead.NativeAdEventListener;
import p007cj.mobile.p013jt.core.splash.JuTuiSplashAd;
import p007cj.mobile.p013jt.core.splash.JuTuiSplashListener;
import p007cj.mobile.p015wm.appsdkdex.WMAdSdk;
import p007cj.mobile.utils.AdType;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.mobile.utils.NewLoadItemListener;
import p007cj.mobile.utils.PhoneUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class JTSDK {
    public int adType;
    public String adTypeStr;
    public IJuTuiBiddingAdData biddingAdData;
    public CJSplashListener cjListener;
    public String cjPosId;
    public Context context;
    public JuTuiNativeAdData data;
    public int deduct;
    public JuTuiInterstitialAd interstitialAd;
    public boolean isBidding;
    public boolean isCallBack;
    public boolean isError;
    public NewLoadItemListener listener;
    public JuTuiNativeAd nativeAd;
    public FrameLayout nativeView;
    public String posId;
    public int priceCpm;
    public String requestId;
    public JuTuiSplashAd splashAd;
    public final String plat = Common.jtStr;
    public RenderAdInfo renderAdInfo = new RenderAdInfo();
    public IJuTuiBiddingAdData.LOSS_REASON biddingFailCode = IJuTuiBiddingAdData.LOSS_REASON.OTHER;
    public Handler handler = new Handler(Looper.getMainLooper()) { // from class: cj.mobile.ad.JTSDK.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            String str = (String) message.obj;
            if (JTSDK.this.isCallBack) {
                return;
            }
            JTSDK.this.isError = true;
            JTSDK.this.isCallBack = true;
            LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str + "----timeOut");
            HttpUtils.httpTaskError(Common.jtStr, str, JTSDK.this.requestId, "timeOut");
            if (JTSDK.this.listener != null) {
                JTSDK.this.listener.onError(Common.jtStr, str);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void setBean(JuTuiNativeAdData juTuiNativeAdData) {
        this.renderAdInfo.setTitle(juTuiNativeAdData.getTitle());
        this.renderAdInfo.setDesc(juTuiNativeAdData.getDescription());
        this.renderAdInfo.setImgListUrls(juTuiNativeAdData.getImgUrls());
        this.renderAdInfo.setImgUrl(juTuiNativeAdData.getImgUrl());
        this.renderAdInfo.setAdIconUrl("https://static.wxcjgg.cn/assets/images/logo/plat_logo/ly_jt_icon.png");
        LogUtils.logI("jt-native-type", juTuiNativeAdData.getAdMaterialType() + "");
        if (juTuiNativeAdData.getImgUrls() == null || juTuiNativeAdData.getImgUrls().size() <= 1) {
            this.renderAdInfo.setAdType(1);
        } else {
            this.renderAdInfo.setAdType(2);
        }
        this.renderAdInfo.setButtonText("去查看");
        if (juTuiNativeAdData.getAppInformation() != null) {
            this.renderAdInfo.setAppAuthorName(juTuiNativeAdData.getAppInformation().getPublisher());
            this.renderAdInfo.setAppVersionName(juTuiNativeAdData.getAppInformation().getAppVersion());
        }
        this.renderAdInfo.setAppName(juTuiNativeAdData.getAppName());
        this.renderAdInfo.setAppIconUrl(juTuiNativeAdData.getLogoUrl());
    }

    public void biddingFail(int i, String str) {
        IJuTuiBiddingAdData iJuTuiBiddingAdData = this.biddingAdData;
        if (iJuTuiBiddingAdData == null || !this.isBidding) {
            return;
        }
        iJuTuiBiddingAdData.notifyLoss(i, this.biddingFailCode, str);
    }

    public void biddingSuccess(int i) {
        IJuTuiBiddingAdData iJuTuiBiddingAdData = this.biddingAdData;
        if (iJuTuiBiddingAdData == null || !this.isBidding) {
            return;
        }
        iJuTuiBiddingAdData.notifyWin(i);
    }

    public void bindNativeView(final Context context, final String str, final String str2, final String str3, int i, int i2, JuTuiNativeAdData juTuiNativeAdData, String str4, final CJNativeExpressListener cJNativeExpressListener) {
        View viewInflate;
        double d;
        double d2;
        int i3;
        final String str5;
        String imgUrl;
        if (context == null) {
            return;
        }
        if (str4 == null || !str4.equals("2")) {
            viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.ly_jt_native_view_lr, (ViewGroup) null);
            if (i2 == 0) {
                d = i;
                d2 = 0.25d;
                i3 = (int) (d * d2);
            }
            i3 = i2;
        } else {
            viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.ly_jt_native_view_big_img, (ViewGroup) null);
            if (i2 == 0) {
                d = i;
                d2 = 0.5625d;
                i3 = (int) (d * d2);
            }
            i3 = i2;
        }
        View view = viewInflate;
        this.nativeView = new FrameLayout(context);
        this.nativeView.setLayoutParams(new ViewGroup.LayoutParams(i, i3));
        this.nativeView.addView(view);
        view.getLayoutParams().width = -1;
        view.getLayoutParams().height = -1;
        ImageView imageView = (ImageView) view.findViewById(C1244R.id.iv_ly_jt_con);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C1244R.id.rl_image);
        TextView textView = (TextView) view.findViewById(C1244R.id.tv_desc);
        ImageView imageView2 = (ImageView) view.findViewById(C1244R.id.iv_close);
        View shakeView = juTuiNativeAdData.getShakeView(context);
        if (shakeView != null) {
            if (shakeView.getParent() != null) {
                ((ViewGroup) shakeView.getParent()).removeView(shakeView);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            relativeLayout.addView(shakeView, layoutParams);
        }
        if (juTuiNativeAdData.getImgUrl() != null && !juTuiNativeAdData.getImgUrl().equals("")) {
            imgUrl = juTuiNativeAdData.getImgUrl();
        } else {
            if (juTuiNativeAdData.getImgUrls() == null || juTuiNativeAdData.getImgUrls().size() == 0) {
                str5 = "";
                Glide.with(context).load(str5).into(imageView);
                textView.setText(juTuiNativeAdData.getTitle() + "\n" + juTuiNativeAdData.getDescription());
                juTuiNativeAdData.setNativeAdEventListener(new NativeAdEventListener() { // from class: cj.mobile.ad.JTSDK.7
                    @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
                    public void onAdClicked() {
                        HttpUtils.httpTaskClick(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3);
                        CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                        if (cJNativeExpressListener2 != null) {
                            cJNativeExpressListener2.onClick(JTSDK.this.nativeView);
                        }
                    }

                    @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
                    public void onAdClose() {
                    }

                    @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
                    public void onAdExposed() {
                        HttpUtils.httpTaskShow(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3, "", str5, "");
                        CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                        if (cJNativeExpressListener2 != null) {
                            cJNativeExpressListener2.onShow(JTSDK.this.nativeView);
                        }
                    }

                    @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
                    public void onShowError(AdError adError) {
                    }
                });
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.JTSDK.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        cJNativeExpressListener.onClose(JTSDK.this.nativeView);
                        JTSDK.this.nativeView = null;
                    }
                });
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                juTuiNativeAdData.bindAdToView(context, this.nativeView, arrayList, null);
            }
            imgUrl = juTuiNativeAdData.getImgUrls().get(0);
        }
        str5 = imgUrl;
        Glide.with(context).load(str5).into(imageView);
        textView.setText(juTuiNativeAdData.getTitle() + "\n" + juTuiNativeAdData.getDescription());
        juTuiNativeAdData.setNativeAdEventListener(new NativeAdEventListener() { // from class: cj.mobile.ad.JTSDK.7
            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3);
                CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                if (cJNativeExpressListener2 != null) {
                    cJNativeExpressListener2.onClick(JTSDK.this.nativeView);
                }
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdClose() {
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3, "", str5, "");
                CJNativeExpressListener cJNativeExpressListener2 = cJNativeExpressListener;
                if (cJNativeExpressListener2 != null) {
                    cJNativeExpressListener2.onShow(JTSDK.this.nativeView);
                }
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onShowError(AdError adError) {
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.JTSDK.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                cJNativeExpressListener.onClose(JTSDK.this.nativeView);
                JTSDK.this.nativeView = null;
            }
        });
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        juTuiNativeAdData.bindAdToView(context, this.nativeView, arrayList2, null);
    }

    public View bindRenderView(final Context context, ViewGroup viewGroup, List<View> list, final String str, final int i, final int i2, final CJRenderListener cJRenderListener) {
        this.data.setNativeAdEventListener(new NativeAdEventListener() { // from class: cj.mobile.ad.JTSDK.10
            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdClicked() {
                HttpUtils.httpTaskClick(context, JTSDK.this.cjPosId, Common.jtStr, str, i, i2, "", JTSDK.this.requestId);
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onClick();
                }
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdClose() {
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onAdExposed() {
                HttpUtils.httpTaskShow(context, JTSDK.this.cjPosId, Common.jtStr, str, i, i2, "", JTSDK.this.requestId, "", "", "");
                CJRenderListener cJRenderListener2 = cJRenderListener;
                if (cJRenderListener2 != null) {
                    cJRenderListener2.onShow();
                }
            }

            @Override // p007cj.mobile.p013jt.core.nativead.NativeAdEventListener
            public void onShowError(AdError adError) {
            }
        });
        this.data.bindAdToView(context, viewGroup, list, null);
        return viewGroup;
    }

    public void destroyInterstitial() {
        JuTuiInterstitialAd juTuiInterstitialAd = this.interstitialAd;
        if (juTuiInterstitialAd != null) {
            juTuiInterstitialAd.destroy();
        }
    }

    public void destroyRenderNative() {
        JuTuiNativeAd juTuiNativeAd = this.nativeAd;
        if (juTuiNativeAd != null) {
            juTuiNativeAd.destroy();
        }
    }

    public void destroySplash() {
        JuTuiSplashAd juTuiSplashAd = this.splashAd;
        if (juTuiSplashAd != null) {
            juTuiSplashAd.destroy();
        }
    }

    public View getNativeExpressView() {
        return this.nativeView;
    }

    public int getPriceCpm() {
        return this.priceCpm;
    }

    public RenderAdInfo getRenderAdInfo() {
        return this.renderAdInfo;
    }

    public void init(final Context context, final String str, final String str2) {
        Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.JTSDK.1
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JuTuiAdSdk.getInstance().init(context, new JuTuiInitConfig.Builder().setEnable(true).setAppId(str).setToken(str2).setNeedPersonalRecommend(true ^ Common.offPersonal).setPrivateController(new JuTuiPrivacyController() { // from class: cj.mobile.ad.JTSDK.1.1
                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public String getAndroidId() {
                        return PhoneUtils.getAndroidId(context);
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public String getOaid() {
                        return PhoneUtils.getOaid(context);
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanGetAppList() {
                        return Common.isCanUseAppList;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanGetMacAddress() {
                        return !Common.privacyCompliance;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanGetOaid() {
                        try {
                            boolean z = WMAdSdk.dexq;
                            return false;
                        } catch (Exception unused) {
                            return Common.isCanGetOaid;
                        }
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanUseAndroidId() {
                        return false;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanUseLocation() {
                        return !Common.privacyCompliance;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanUsePhoneState() {
                        return !Common.privacyCompliance;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanUseWifiState() {
                        return !Common.privacyCompliance;
                    }

                    @Override // p007cj.mobile.p013jt.core.JuTuiPrivacyController
                    public boolean isCanUseWriteExternal() {
                        return !Common.privacyCompliance;
                    }
                }).build());
                LogUtils.logV("init-jt", "success-version-" + JuTuiAdSdk.getVersionName() + SymbolExpUtil.SYMBOL_COLON + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public void loadInterstitial(final Context context, final String str, final String str2, final String str3, final CJInterstitialListener cJInterstitialListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.jtStr, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = MediationConstant.RIT_TYPE_INTERSTITIAL;
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "jt-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            JuTuiInterstitialAd juTuiInterstitialAd = new JuTuiInterstitialAd(context, new JuTuiAdSlot.Builder().setSlotId(str2).setAdType(2).setFetchTime(3000).build(), new JuTuiInterstitialListener() { // from class: cj.mobile.ad.JTSDK.5
                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdClicked() {
                    HttpUtils.httpTaskClick(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3);
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdDismissed() {
                    cJInterstitialListener.onClose();
                    JTSDK.this.destroyInterstitial();
                }

                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener
                public void onAdLoaded(IJuTuiBiddingAdData iJuTuiBiddingAdData) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    if (iJuTuiBiddingAdData == null) {
                        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "ad=null");
                        LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.jtStr, str2);
                            return;
                        }
                        return;
                    }
                    JTSDK.this.biddingAdData = iJuTuiBiddingAdData;
                    if (JTSDK.this.isBidding) {
                        if (iJuTuiBiddingAdData.getEcpm() < JTSDK.this.priceCpm) {
                            JTSDK.this.biddingFailCode = IJuTuiBiddingAdData.LOSS_REASON.PRICE_FILTER;
                            HttpUtils.httpTaskError(Common.jtStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + iJuTuiBiddingAdData.getEcpm() + "-bidding-eCpm<后台设定");
                            newLoadItemListener.onError(Common.jtStr, str2);
                            return;
                        }
                        JTSDK.this.priceCpm = (int) iJuTuiBiddingAdData.getEcpm();
                    }
                    JTSDK jtsdk = JTSDK.this;
                    jtsdk.priceCpm = (int) (((double) jtsdk.priceCpm) * (((double) (10000 - JTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jtStr, JTSDK.this.priceCpm, JTSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                    if (newLoadItemListener3 != null) {
                        newLoadItemListener3.onLoad(Common.jtStr, str2, JTSDK.this.priceCpm);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdPresent() {
                    HttpUtils.httpTaskShow(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3, "", "", "");
                    CJInterstitialListener cJInterstitialListener2 = cJInterstitialListener;
                    if (cJInterstitialListener2 != null) {
                        cJInterstitialListener2.onShow();
                    }
                }

                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener
                public void onNoAd(AdError adError) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jtStr, str2, str3, Integer.valueOf(adError.getCode()));
                    LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + adError.getCode() + "---" + adError.getMessage());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jtStr, str2);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.interstitial.JuTuiInterstitialListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onShowError(AdError adError) {
                }
            });
            this.interstitialAd = juTuiInterstitialAd;
            juTuiInterstitialAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jtStr, str2);
        }
    }

    public void loadNativeExpress(final Context context, final String str, final String str2, final String str3, final int i, final int i2, final String str4, final CJNativeExpressListener cJNativeExpressListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.jtStr, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = "NativeExpress";
        String str5 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str5 = str5 + "-bidding";
        }
        LogUtils.logV(str5, "jt-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            JuTuiNativeAd juTuiNativeAd = new JuTuiNativeAd(context, new JuTuiAdSlot.Builder().setSlotId(str2).setMaxAdNum(1).setAdType(1).setFetchTime(3000).build(), new JuTuiNativeAdLoadListener() { // from class: cj.mobile.ad.JTSDK.6
                @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdLoadListener
                public void onAdLoadFail(AdError adError) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jtStr, str2, str3, Integer.valueOf(adError.getCode()));
                    LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + adError.getCode() + "---" + adError.getMessage());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jtStr, str2);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdLoadListener
                public void onAdLoadSuccess(List<JuTuiNativeAdData> list) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "list=null");
                        LogUtils.logV(JTSDK.this.adTypeStr, "jt---list=null");
                        newLoadItemListener.onError(Common.jtStr, str2);
                        return;
                    }
                    JTSDK.this.data = list.get(0);
                    JTSDK jtsdk = JTSDK.this;
                    jtsdk.biddingAdData = jtsdk.data;
                    if (JTSDK.this.isBidding) {
                        if (JTSDK.this.data.getEcpm() < JTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jtStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.jtStr, str2);
                                return;
                            }
                            return;
                        }
                        JTSDK jtsdk2 = JTSDK.this;
                        jtsdk2.priceCpm = (int) jtsdk2.data.getEcpm();
                    }
                    JTSDK jtsdk3 = JTSDK.this;
                    jtsdk3.priceCpm = (int) (((double) jtsdk3.priceCpm) * (((double) (10000 - JTSDK.this.deduct)) / 10000.0d));
                    JTSDK jtsdk4 = JTSDK.this;
                    jtsdk4.bindNativeView(context, str, str2, str3, i, i2, jtsdk4.data, str4, cJNativeExpressListener);
                    HttpUtils.httpTaskSuccess(Common.jtStr, JTSDK.this.priceCpm, JTSDK.this.deduct, str2, str3, "", "");
                    newLoadItemListener.onLoad(Common.jtStr, str2, JTSDK.this.priceCpm);
                }
            });
            this.nativeAd = juTuiNativeAd;
            juTuiNativeAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jtStr, str2);
        }
    }

    public void loadRenderNative(Context context, String str, final String str2, final String str3, CJRenderListener cJRenderListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.jtStr, str2, str3);
        this.listener = newLoadItemListener;
        this.cjPosId = str;
        this.requestId = str3;
        this.posId = str2;
        this.context = context;
        this.adType = AdType.Interstitial;
        this.adTypeStr = "RenderNative";
        String str4 = this.adTypeStr + "-load";
        if (this.isBidding) {
            str4 = str4 + "-bidding";
        }
        LogUtils.logV(str4, "jt-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            JuTuiNativeAd juTuiNativeAd = new JuTuiNativeAd(context, new JuTuiAdSlot.Builder().setSlotId(str2).setMaxAdNum(1).setAdType(1).setFetchTime(3000).build(), new JuTuiNativeAdLoadListener() { // from class: cj.mobile.ad.JTSDK.9
                @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdLoadListener
                public void onAdLoadFail(AdError adError) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jtStr, str2, str3, Integer.valueOf(adError.getCode()));
                    LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + adError.getCode() + "---" + adError.getMessage());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jtStr, str2);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.nativead.JuTuiNativeAdLoadListener
                public void onAdLoadSuccess(List<JuTuiNativeAdData> list) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    if (list == null || list.size() == 0) {
                        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "list=null");
                        LogUtils.logV(JTSDK.this.adTypeStr, "jt---list=null");
                        newLoadItemListener.onError(Common.jtStr, str2);
                        return;
                    }
                    JTSDK.this.data = list.get(0);
                    JTSDK jtsdk = JTSDK.this;
                    jtsdk.biddingAdData = jtsdk.data;
                    if (JTSDK.this.isBidding) {
                        if (JTSDK.this.data.getEcpm() < JTSDK.this.priceCpm) {
                            HttpUtils.httpTaskError(Common.jtStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                            if (newLoadItemListener2 != null) {
                                newLoadItemListener2.onError(Common.jtStr, str2);
                                return;
                            }
                            return;
                        }
                        JTSDK jtsdk2 = JTSDK.this;
                        jtsdk2.priceCpm = (int) jtsdk2.data.getEcpm();
                    }
                    JTSDK jtsdk3 = JTSDK.this;
                    jtsdk3.priceCpm = (int) (((double) jtsdk3.priceCpm) * (((double) (10000 - JTSDK.this.deduct)) / 10000.0d));
                    JTSDK jtsdk4 = JTSDK.this;
                    jtsdk4.setBean(jtsdk4.data);
                    HttpUtils.httpTaskSuccess(Common.jtStr, JTSDK.this.priceCpm, JTSDK.this.deduct, str2, str3, "", "");
                    newLoadItemListener.onLoad(Common.jtStr, str2, JTSDK.this.priceCpm);
                }
            });
            this.nativeAd = juTuiNativeAd;
            juTuiNativeAd.loadAd();
            return;
        }
        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jtStr, str2);
        }
    }

    public void loadSplash(final Context context, final String str, final String str2, final String str3, int i, int i2, final CJSplashListener cJSplashListener, final NewLoadItemListener newLoadItemListener) {
        HttpUtils.httpTaskRequest(Common.jtStr, str2, str3);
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
        LogUtils.logV(str4, "jt-" + str2);
        if (context != null) {
            this.isCallBack = false;
            Message message = new Message();
            message.obj = str2;
            this.handler.sendMessageDelayed(message, C3774b.f5560a);
            final JuTuiAdSlot juTuiAdSlotBuild = new JuTuiAdSlot.Builder().setSlotId(str2).setAdType(5).setHeight(i2).setWidth(i).setShakeAble(Common.isOpenShake).setFetchTime(3000).build();
            final JuTuiSplashListener juTuiSplashListener = new JuTuiSplashListener() { // from class: cj.mobile.ad.JTSDK.3
                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdClicked() {
                    HttpUtils.httpTaskClick(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3);
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onClick();
                    }
                }

                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdDismissed() {
                    cJSplashListener.onClose();
                    JTSDK.this.destroySplash();
                }

                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener
                public void onAdLoaded(IJuTuiBiddingAdData iJuTuiBiddingAdData) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    if (iJuTuiBiddingAdData == null) {
                        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "ad=null");
                        LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-ad=null");
                        NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                        if (newLoadItemListener2 != null) {
                            newLoadItemListener2.onError(Common.jtStr, str2);
                            return;
                        }
                        return;
                    }
                    JTSDK.this.biddingAdData = iJuTuiBiddingAdData;
                    if (JTSDK.this.isBidding) {
                        if (iJuTuiBiddingAdData.getEcpm() < JTSDK.this.priceCpm) {
                            JTSDK.this.biddingFailCode = IJuTuiBiddingAdData.LOSS_REASON.PRICE_FILTER;
                            HttpUtils.httpTaskError(Common.jtStr, str2, str3, "bidding-eCpm<后台设定");
                            LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + iJuTuiBiddingAdData.getEcpm() + "-bidding-eCpm<后台设定");
                            NewLoadItemListener newLoadItemListener3 = newLoadItemListener;
                            if (newLoadItemListener3 != null) {
                                newLoadItemListener3.onError(Common.jtStr, str2);
                                return;
                            }
                            return;
                        }
                        JTSDK.this.priceCpm = (int) iJuTuiBiddingAdData.getEcpm();
                    }
                    JTSDK jtsdk = JTSDK.this;
                    jtsdk.priceCpm = (int) (((double) jtsdk.priceCpm) * (((double) (10000 - JTSDK.this.deduct)) / 10000.0d));
                    HttpUtils.httpTaskSuccess(Common.jtStr, JTSDK.this.priceCpm, JTSDK.this.deduct, str2, str3, "", "");
                    NewLoadItemListener newLoadItemListener4 = newLoadItemListener;
                    if (newLoadItemListener4 != null) {
                        newLoadItemListener4.onLoad(Common.jtStr, str2, JTSDK.this.priceCpm);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onAdPresent() {
                    HttpUtils.httpTaskShow(context, str, Common.jtStr, str2, JTSDK.this.priceCpm, JTSDK.this.deduct, "", str3, "", "", "");
                    CJSplashListener cJSplashListener2 = cJSplashListener;
                    if (cJSplashListener2 != null) {
                        cJSplashListener2.onShow();
                    }
                }

                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener
                public void onNoAd(AdError adError) {
                    if (JTSDK.this.isCallBack) {
                        return;
                    }
                    JTSDK.this.isCallBack = true;
                    HttpUtils.httpTaskError(Common.jtStr, str2, str3, Integer.valueOf(adError.getCode()));
                    LogUtils.logV(JTSDK.this.adTypeStr, "jt-" + str2 + "-" + adError.getCode() + "---" + adError.getMessage());
                    NewLoadItemListener newLoadItemListener2 = newLoadItemListener;
                    if (newLoadItemListener2 != null) {
                        newLoadItemListener2.onError(Common.jtStr, str2);
                    }
                }

                @Override // p007cj.mobile.p013jt.core.splash.JuTuiSplashListener, p007cj.mobile.p013jt.core.interfaces.InterfaceC2439o
                public void onShowError(AdError adError) {
                }
            };
            Common.fixedThreadPool.execute(new Runnable() { // from class: cj.mobile.ad.JTSDK.4
                @Override // java.lang.Runnable
                public void run() {
                    while (!JuTuiAdSdk.isInitComplete()) {
                        try {
                            Thread.sleep(50L);
                        } catch (InterruptedException unused) {
                        }
                    }
                    JTSDK.this.handler.post(new Runnable() { // from class: cj.mobile.ad.JTSDK.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Message message2 = new Message();
                            RunnableC17514 runnableC17514 = RunnableC17514.this;
                            message2.obj = str2;
                            JTSDK.this.handler.sendMessageDelayed(message2, C3774b.f5560a);
                            RunnableC17514 runnableC175142 = RunnableC17514.this;
                            JTSDK.this.splashAd = new JuTuiSplashAd(context, juTuiAdSlotBuild, juTuiSplashListener);
                            JTSDK.this.splashAd.loadAd();
                        }
                    });
                }
            });
            return;
        }
        HttpUtils.httpTaskError(Common.jtStr, str2, str3, "context=null");
        LogUtils.logV(this.adTypeStr, "jt-" + str2 + "-context=null");
        if (newLoadItemListener != null) {
            newLoadItemListener.onError(Common.jtStr, str2);
        }
    }

    public JTSDK setDeduct(int i) {
        this.deduct = i;
        return this;
    }

    public JTSDK setIsBidding(boolean z) {
        this.isBidding = z;
        return this;
    }

    public JTSDK setPriceCpm(int i) {
        this.priceCpm = i;
        return this;
    }

    public void showInterstitial(Activity activity) {
        JuTuiInterstitialAd juTuiInterstitialAd = this.interstitialAd;
        if (juTuiInterstitialAd != null) {
            juTuiInterstitialAd.show(activity);
        }
    }

    public void showSplash(ViewGroup viewGroup) {
        JuTuiSplashAd juTuiSplashAd = this.splashAd;
        if (juTuiSplashAd != null) {
            juTuiSplashAd.show(viewGroup);
        }
    }
}
