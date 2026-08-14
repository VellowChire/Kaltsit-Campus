package com.ubixnow.network.gdt;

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
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.o0ooOOo;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GdtNativeRenderSplashAdapter extends o0000O00 {
    private final String OooOOoo = this.customTag + GdtNativeRenderSplashAdapter.class.getSimpleName();
    private UMNSplashParams OooOo0;
    private GdtNativeAd OooOo00;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        o0oooo0.setAbsBaseAdapter(this);
        o0oooo0.setBaseAdConfig(this.mBaseAdConfig);
        o0oooo0.adType = "7";
        new GdtNativeAd(context, "7", this.mBaseAdConfig.OooO00o.OooO0o0, o0oooo0).loadNativeAd(new o0ooOOo() { // from class: com.ubixnow.network.gdt.GdtNativeRenderSplashAdapter.2
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                List<String> imageUrlList;
                GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter = GdtNativeRenderSplashAdapter.this;
                gdtNativeRenderSplashAdapter.inflate("优量汇广告", gdtNativeRenderSplashAdapter.OooOo0);
                GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter2 = GdtNativeRenderSplashAdapter.this;
                if (gdtNativeRenderSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    gdtNativeRenderSplashAdapter2.showLog(gdtNativeRenderSplashAdapter2.OooOOoo, "price:" + o000o00o.getBiddingEcpm());
                    GdtNativeRenderSplashAdapter.this.splashInfo.setBiddingEcpm(o000o00o.getBiddingEcpm());
                }
                if (o000o00o instanceof o0OoOo0) {
                    GdtNativeRenderSplashAdapter.this.OooOo00 = (GdtNativeAd) ((o0OoOo0) o000o00o).OooO00o.get(0);
                    GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter3 = GdtNativeRenderSplashAdapter.this;
                    gdtNativeRenderSplashAdapter3.splashInfo.feedbackMaterialBean = o000o00o.feedbackMaterialBean;
                    if (gdtNativeRenderSplashAdapter3.OooOo00.getAdType() == "1") {
                        GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter4 = GdtNativeRenderSplashAdapter.this;
                        gdtNativeRenderSplashAdapter4.OooO0OO = gdtNativeRenderSplashAdapter4.OooOo00.getAdMediaView(new Object[0]);
                        GdtNativeRenderSplashAdapter.this.loadListener.onAdCacheSuccess(o000o00o);
                    } else {
                        String mainImageUrl = GdtNativeRenderSplashAdapter.this.OooOo00.getMainImageUrl();
                        if (TextUtils.isEmpty(mainImageUrl) && (imageUrlList = GdtNativeRenderSplashAdapter.this.OooOo00.getImageUrlList()) != null && imageUrlList.size() > 0) {
                            mainImageUrl = imageUrlList.get(0);
                        }
                        GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter5 = GdtNativeRenderSplashAdapter.this;
                        o000000O<UMNCustomSplashAdapter> o000000o = gdtNativeRenderSplashAdapter5.splashInfo;
                        o000000o.checkMaterialStatus = o000o00o.checkMaterialStatus;
                        gdtNativeRenderSplashAdapter5.loadImg(mainImageUrl, o000000o);
                    }
                    GdtNativeRenderSplashAdapter.this.OooOo00.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.network.gdt.GdtNativeRenderSplashAdapter.2.1
                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClicked() {
                            GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter6 = GdtNativeRenderSplashAdapter.this;
                            gdtNativeRenderSplashAdapter6.showLog(gdtNativeRenderSplashAdapter6.OooOOoo, "onAdClicked");
                            if (GdtNativeRenderSplashAdapter.this.eventListener != null) {
                                GdtNativeRenderSplashAdapter.this.eventListener.onAdClick(GdtNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClose() {
                            GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter6 = GdtNativeRenderSplashAdapter.this;
                            gdtNativeRenderSplashAdapter6.showLog(gdtNativeRenderSplashAdapter6.OooOOoo, "onAdClose");
                            if (GdtNativeRenderSplashAdapter.this.eventListener != null) {
                                GdtNativeRenderSplashAdapter.this.eventListener.onAdDismiss(GdtNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdExposure() {
                            GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter6 = GdtNativeRenderSplashAdapter.this;
                            gdtNativeRenderSplashAdapter6.showLog(gdtNativeRenderSplashAdapter6.OooOOoo, "onAdExposure");
                            if (GdtNativeRenderSplashAdapter.this.eventListener != null) {
                                GdtNativeRenderSplashAdapter.this.eventListener.onAdShow(GdtNativeRenderSplashAdapter.this.splashInfo);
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
                GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter = GdtNativeRenderSplashAdapter.this;
                gdtNativeRenderSplashAdapter.showLog(gdtNativeRenderSplashAdapter.OooOOoo, "onAdFailed: " + errorInfo.toString());
                o000O00 o000o00 = GdtNativeRenderSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, errorInfo.platFormCode, errorInfo.platFormMsg).setInfo((Object) GdtNativeRenderSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                GdtNativeRenderSplashAdapter gdtNativeRenderSplashAdapter = GdtNativeRenderSplashAdapter.this;
                gdtNativeRenderSplashAdapter.showLog(gdtNativeRenderSplashAdapter.OooOOoo, "onTimeout");
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0000O00, com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            super.destory();
            GdtNativeAd gdtNativeAd = this.OooOo00;
            if (gdtNativeAd != null) {
                gdtNativeAd.destroy();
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
    public boolean isValid() {
        GdtNativeAd gdtNativeAd = this.OooOo00;
        if (gdtNativeAd != null) {
            return gdtNativeAd.isValid();
        }
        return false;
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooOo0 = (UMNSplashParams) o0000o.OooO0o0;
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            GdtInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.gdt.GdtNativeRenderSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = GdtNativeRenderSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", GdtInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) GdtNativeRenderSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    GdtNativeRenderSplashAdapter.this.loadAd(BaseUtils.getContext());
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, GdtInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            GdtNativeAd gdtNativeAd = this.OooOo00;
            if (gdtNativeAd != null) {
                gdtNativeAd.notifyLoss(o00o00);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            GdtNativeAd gdtNativeAd = this.OooOo00;
            if (gdtNativeAd != null) {
                gdtNativeAd.notifyWin(o00o00);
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
