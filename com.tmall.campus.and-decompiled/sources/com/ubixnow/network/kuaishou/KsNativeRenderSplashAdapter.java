package com.ubixnow.network.kuaishou;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.splash.api.UMNSplashParams;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000000O;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o0000O00;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OOOO00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.o0ooOOo;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KsNativeRenderSplashAdapter extends o0000O00 {
    private final String OooOOoo = this.customTag + KsNativeRenderSplashAdapter.class.getSimpleName();
    private UMNSplashParams OooOo0;
    private KsNativeAd OooOo00;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        o0oooo0.setAbsBaseAdapter(this);
        o0oooo0.setBaseAdConfig(this.mBaseAdConfig);
        o0oooo0.adType = "7";
        o0000O o0000o = this.mBaseAdConfig;
        o0OOOO00 o0oooo00 = o0000o.OooO00o;
        new KsNativeAd(context, o0oooo00.OooO0o0, o0000o.OooOOo0, o0000o.OooOOOO, o0oooo00).loadAd("7", o0oooo0, new o0ooOOo() { // from class: com.ubixnow.network.kuaishou.KsNativeRenderSplashAdapter.2
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                List<String> imageUrlList;
                KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter = KsNativeRenderSplashAdapter.this;
                ksNativeRenderSplashAdapter.inflate("快手广告", ksNativeRenderSplashAdapter.OooOo0);
                KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter2 = KsNativeRenderSplashAdapter.this;
                ksNativeRenderSplashAdapter2.splashInfo.devMaterialInfo = o000o00o.devMaterialInfo;
                if (ksNativeRenderSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    ksNativeRenderSplashAdapter2.showLog(ksNativeRenderSplashAdapter2.OooOOoo, "price:" + o000o00o.getBiddingEcpm());
                    KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter3 = KsNativeRenderSplashAdapter.this;
                    o0000O o0000o2 = ksNativeRenderSplashAdapter3.mBaseAdConfig;
                    if (o0000o2.OooO00o.OooOOo0 == 2) {
                        ksNativeRenderSplashAdapter3.splashInfo.setBiddingEcpm((int) o0000o2.OooOOo);
                    } else {
                        ksNativeRenderSplashAdapter3.splashInfo.setBiddingEcpm(o000o00o.getBiddingEcpm());
                    }
                }
                if (o000o00o instanceof o0OoOo0) {
                    KsNativeRenderSplashAdapter.this.OooOo00 = (KsNativeAd) ((o0OoOo0) o000o00o).OooO00o.get(0);
                    KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter4 = KsNativeRenderSplashAdapter.this;
                    ksNativeRenderSplashAdapter4.splashInfo.feedbackMaterialBean = o000o00o.feedbackMaterialBean;
                    if (ksNativeRenderSplashAdapter4.OooOo00.getAdType() == "1") {
                        KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter5 = KsNativeRenderSplashAdapter.this;
                        ksNativeRenderSplashAdapter5.OooO0OO = ksNativeRenderSplashAdapter5.OooOo00.getAdMediaView(new Object[0]);
                        KsNativeRenderSplashAdapter.this.loadListener.onAdCacheSuccess(o000o00o);
                    } else {
                        String mainImageUrl = KsNativeRenderSplashAdapter.this.OooOo00.getMainImageUrl();
                        if (TextUtils.isEmpty(mainImageUrl) && (imageUrlList = KsNativeRenderSplashAdapter.this.OooOo00.getImageUrlList()) != null && imageUrlList.size() > 0) {
                            mainImageUrl = imageUrlList.get(0);
                        }
                        KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter6 = KsNativeRenderSplashAdapter.this;
                        o000000O<UMNCustomSplashAdapter> o000000o = ksNativeRenderSplashAdapter6.splashInfo;
                        o000000o.checkMaterialStatus = o000o00o.checkMaterialStatus;
                        ksNativeRenderSplashAdapter6.loadImg(mainImageUrl, o000000o);
                    }
                    KsNativeRenderSplashAdapter.this.OooOo00.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.network.kuaishou.KsNativeRenderSplashAdapter.2.1
                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClicked() {
                            KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter7 = KsNativeRenderSplashAdapter.this;
                            ksNativeRenderSplashAdapter7.showLog(ksNativeRenderSplashAdapter7.OooOOoo, "onAdClicked");
                            if (KsNativeRenderSplashAdapter.this.eventListener != null) {
                                KsNativeRenderSplashAdapter.this.eventListener.onAdClick(KsNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClose() {
                            KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter7 = KsNativeRenderSplashAdapter.this;
                            ksNativeRenderSplashAdapter7.showLog(ksNativeRenderSplashAdapter7.OooOOoo, "onAdClose");
                            if (KsNativeRenderSplashAdapter.this.eventListener != null) {
                                KsNativeRenderSplashAdapter.this.eventListener.onAdDismiss(KsNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdExposure() {
                            KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter7 = KsNativeRenderSplashAdapter.this;
                            ksNativeRenderSplashAdapter7.showLog(ksNativeRenderSplashAdapter7.OooOOoo, "onAdExposure");
                            if (KsNativeRenderSplashAdapter.this.eventListener != null) {
                                KsNativeRenderSplashAdapter.this.eventListener.onAdShow(KsNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }
                    });
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter = KsNativeRenderSplashAdapter.this;
                ksNativeRenderSplashAdapter.showLog(ksNativeRenderSplashAdapter.OooOOoo, "onAdFailed: " + errorInfo.toString());
                o000O00 o000o00 = KsNativeRenderSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, errorInfo.platFormCode, errorInfo.platFormMsg).setInfo((Object) KsNativeRenderSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                KsNativeRenderSplashAdapter ksNativeRenderSplashAdapter = KsNativeRenderSplashAdapter.this;
                ksNativeRenderSplashAdapter.showLog(ksNativeRenderSplashAdapter.OooOOoo, "onTimeout");
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0000O00, com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            super.destory();
            KsNativeAd ksNativeAd = this.OooOo00;
            if (ksNativeAd != null) {
                ksNativeAd.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o0000O00
    public ViewGroup getCustomView() {
        return this.OooOo00.getCustomAdContainer();
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void getServerBiddingToken(Context context, o0000O o0000o, Object... objArr) {
        createSplashInfo(o0000o);
        KsInitManager.getInstance().getBiddingToken(context, o0000o, this.splashInfo, this.loadListener);
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooOo0 = (UMNSplashParams) o0000o.OooO0o0;
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            KsInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.kuaishou.KsNativeRenderSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = KsNativeRenderSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", KsInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) KsNativeRenderSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    KsNativeRenderSplashAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, KsInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyClick() {
        try {
            KsNativeAd ksNativeAd = this.OooOo00;
            if (ksNativeAd != null) {
                ksNativeAd.notifyClick();
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            KsNativeAd ksNativeAd = this.OooOo00;
            if (ksNativeAd != null) {
                ksNativeAd.notifyLoss(o00o00);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyShow() {
        try {
            KsNativeAd ksNativeAd = this.OooOo00;
            if (ksNativeAd != null) {
                ksNativeAd.notifyShow();
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            KsNativeAd ksNativeAd = this.OooOo00;
            if (ksNativeAd != null) {
                ksNativeAd.notifyWin(o00o00);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o0000O00
    public void regist(ViewGroup viewGroup) {
        super.regist(viewGroup);
        this.OooOo00.regist(viewGroup, this.OooOOo0);
    }
}
