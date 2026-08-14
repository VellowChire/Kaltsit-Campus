package com.ubixnow.network.csj;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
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
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CsjNativeRenderSplashAdapter extends o0000O00 {
    private final String OooOOoo = this.customTag + CsjNativeRenderSplashAdapter.class.getSimpleName();
    private UMNSplashParams OooOo0;
    private CsjNativeAd OooOo00;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        o0oooo0.setAbsBaseAdapter(this);
        o0oooo0.setBaseAdConfig(this.mBaseAdConfig);
        o0oooo0.adType = "7";
        new CsjNativeAd(context, new UMNNativeParams.Builder().setSlotId(this.mBaseAdConfig.OooO00o.OooO0o0).setHeight(oO00Oo00.OooO00o(this.OooOo0.height)).setWidth(oO00Oo00.OooO00o(this.OooOo0.width)).build(), this.mBaseAdConfig.OooO00o.OooO0o0, o0oooo0).loadAd("7", o0oooo0, new o0ooOOo() { // from class: com.ubixnow.network.csj.CsjNativeRenderSplashAdapter.2
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                List<String> imageUrlList;
                CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter = CsjNativeRenderSplashAdapter.this;
                csjNativeRenderSplashAdapter.inflate("穿山甲广告", csjNativeRenderSplashAdapter.OooOo0);
                CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter2 = CsjNativeRenderSplashAdapter.this;
                if (csjNativeRenderSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    csjNativeRenderSplashAdapter2.showLog(csjNativeRenderSplashAdapter2.OooOOoo, "price:" + o000o00o.getBiddingEcpm());
                    CsjNativeRenderSplashAdapter.this.splashInfo.setBiddingEcpm(o000o00o.getBiddingEcpm());
                }
                if (o000o00o instanceof o0OoOo0) {
                    CsjNativeRenderSplashAdapter.this.OooOo00 = (CsjNativeAd) ((o0OoOo0) o000o00o).OooO00o.get(0);
                    CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter3 = CsjNativeRenderSplashAdapter.this;
                    csjNativeRenderSplashAdapter3.splashInfo.feedbackMaterialBean = o000o00o.feedbackMaterialBean;
                    if (csjNativeRenderSplashAdapter3.OooOo00.getAdType() == "1") {
                        CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter4 = CsjNativeRenderSplashAdapter.this;
                        csjNativeRenderSplashAdapter4.OooO0OO = csjNativeRenderSplashAdapter4.OooOo00.getAdMediaView(new Object[0]);
                        CsjNativeRenderSplashAdapter.this.loadListener.onAdCacheSuccess(o000o00o);
                    } else {
                        String mainImageUrl = CsjNativeRenderSplashAdapter.this.OooOo00.getMainImageUrl();
                        if (TextUtils.isEmpty(mainImageUrl) && (imageUrlList = CsjNativeRenderSplashAdapter.this.OooOo00.getImageUrlList()) != null && imageUrlList.size() > 0) {
                            mainImageUrl = imageUrlList.get(0);
                        }
                        CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter5 = CsjNativeRenderSplashAdapter.this;
                        o000000O<UMNCustomSplashAdapter> o000000o = csjNativeRenderSplashAdapter5.splashInfo;
                        o000000o.checkMaterialStatus = o000o00o.checkMaterialStatus;
                        csjNativeRenderSplashAdapter5.loadImg(mainImageUrl, o000000o);
                    }
                    CsjNativeRenderSplashAdapter.this.OooOo00.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.network.csj.CsjNativeRenderSplashAdapter.2.1
                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClicked() {
                            CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter6 = CsjNativeRenderSplashAdapter.this;
                            csjNativeRenderSplashAdapter6.showLog(csjNativeRenderSplashAdapter6.OooOOoo, "onAdClicked");
                            if (CsjNativeRenderSplashAdapter.this.eventListener != null) {
                                CsjNativeRenderSplashAdapter.this.eventListener.onAdClick(CsjNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClose() {
                            CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter6 = CsjNativeRenderSplashAdapter.this;
                            csjNativeRenderSplashAdapter6.showLog(csjNativeRenderSplashAdapter6.OooOOoo, "onAdClose");
                            if (CsjNativeRenderSplashAdapter.this.eventListener != null) {
                                CsjNativeRenderSplashAdapter.this.eventListener.onAdDismiss(CsjNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdExposure() {
                            CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter6 = CsjNativeRenderSplashAdapter.this;
                            csjNativeRenderSplashAdapter6.showLog(csjNativeRenderSplashAdapter6.OooOOoo, "onAdExposure");
                            if (CsjNativeRenderSplashAdapter.this.eventListener != null) {
                                CsjNativeRenderSplashAdapter.this.eventListener.onAdShow(CsjNativeRenderSplashAdapter.this.splashInfo);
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
                CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter = CsjNativeRenderSplashAdapter.this;
                csjNativeRenderSplashAdapter.showLog(csjNativeRenderSplashAdapter.OooOOoo, "onAdFailed: " + errorInfo.toString());
                o000O00 o000o00 = CsjNativeRenderSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, errorInfo.platFormCode, errorInfo.platFormMsg).setInfo((Object) CsjNativeRenderSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                CsjNativeRenderSplashAdapter csjNativeRenderSplashAdapter = CsjNativeRenderSplashAdapter.this;
                csjNativeRenderSplashAdapter.showLog(csjNativeRenderSplashAdapter.OooOOoo, "onTimeout");
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0000O00, com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            super.destory();
            CsjNativeAd csjNativeAd = this.OooOo00;
            if (csjNativeAd != null) {
                csjNativeAd.destroy();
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
        CsjNativeAd csjNativeAd = this.OooOo00;
        if (csjNativeAd != null) {
            return csjNativeAd.isValid();
        }
        return false;
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooOo0 = (UMNSplashParams) o0000o.OooO0o0;
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            CsjInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.csj.CsjNativeRenderSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = CsjNativeRenderSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", CsjInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) CsjNativeRenderSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    CsjNativeRenderSplashAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, CsjInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            CsjNativeAd csjNativeAd = this.OooOo00;
            if (csjNativeAd != null) {
                csjNativeAd.notifyLoss(o00o00);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            CsjNativeAd csjNativeAd = this.OooOo00;
            if (csjNativeAd != null) {
                csjNativeAd.notifyWin(o00o00);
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
