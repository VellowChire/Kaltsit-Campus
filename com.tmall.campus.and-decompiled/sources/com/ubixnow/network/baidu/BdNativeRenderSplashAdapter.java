package com.ubixnow.network.baidu;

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
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class BdNativeRenderSplashAdapter extends o0000O00 {
    private final String OooOOoo = this.customTag + BdNativeRenderSplashAdapter.class.getSimpleName();
    private UMNSplashParams OooOo0;
    private BdNativeAd OooOo00;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        o0oooo0.setAbsBaseAdapter(this);
        o0oooo0.setBaseAdConfig(this.mBaseAdConfig);
        o0oooo0.adType = "7";
        new BdNativeAd(context, new UMNNativeParams.Builder().setSlotId(this.mBaseAdConfig.OooO00o.OooO0o0).build(), this.mBaseAdConfig.OooO00o.OooO0o0, o0oooo0).loadAd("7", new o0ooOOo() { // from class: com.ubixnow.network.baidu.BdNativeRenderSplashAdapter.2
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter = BdNativeRenderSplashAdapter.this;
                bdNativeRenderSplashAdapter.inflate("百度广告", bdNativeRenderSplashAdapter.OooOo0);
                BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter2 = BdNativeRenderSplashAdapter.this;
                if (bdNativeRenderSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    bdNativeRenderSplashAdapter2.showLog(bdNativeRenderSplashAdapter2.OooOOoo, "price:" + o000o00o.getBiddingEcpm());
                    BdNativeRenderSplashAdapter.this.splashInfo.setBiddingEcpm(o000o00o.getBiddingEcpm());
                }
                if (o000o00o instanceof o0OoOo0) {
                    BdNativeRenderSplashAdapter.this.OooOo00 = (BdNativeAd) ((o0OoOo0) o000o00o).OooO00o.get(0);
                    BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter3 = BdNativeRenderSplashAdapter.this;
                    bdNativeRenderSplashAdapter3.splashInfo.feedbackMaterialBean = o000o00o.feedbackMaterialBean;
                    if (bdNativeRenderSplashAdapter3.OooOo00.getAdType() == "1") {
                        BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter4 = BdNativeRenderSplashAdapter.this;
                        bdNativeRenderSplashAdapter4.OooO0OO = bdNativeRenderSplashAdapter4.OooOo00.getAdMediaView(new Object[0]);
                        BdNativeRenderSplashAdapter.this.loadListener.onAdCacheSuccess(o000o00o);
                    } else {
                        String mainImageUrl = BdNativeRenderSplashAdapter.this.OooOo00.getMainImageUrl();
                        BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter5 = BdNativeRenderSplashAdapter.this;
                        o000000O<UMNCustomSplashAdapter> o000000o = bdNativeRenderSplashAdapter5.splashInfo;
                        o000000o.checkMaterialStatus = o000o00o.checkMaterialStatus;
                        bdNativeRenderSplashAdapter5.loadImg(mainImageUrl, o000000o);
                    }
                    BdNativeRenderSplashAdapter.this.OooOo00.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.network.baidu.BdNativeRenderSplashAdapter.2.1
                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClicked() {
                            if (BdNativeRenderSplashAdapter.this.eventListener != null) {
                                BdNativeRenderSplashAdapter.this.eventListener.onAdClick(BdNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdClose() {
                            if (BdNativeRenderSplashAdapter.this.eventListener != null) {
                                BdNativeRenderSplashAdapter.this.eventListener.onAdDismiss(BdNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }

                        @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                        public void onAdExposure() {
                            if (BdNativeRenderSplashAdapter.this.eventListener != null) {
                                BdNativeRenderSplashAdapter.this.eventListener.onAdShow(BdNativeRenderSplashAdapter.this.splashInfo);
                            }
                        }
                    });
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                BdNativeRenderSplashAdapter.this.onAdDataLoadSuc();
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter = BdNativeRenderSplashAdapter.this;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                bdNativeRenderSplashAdapter.onRenderFail(Integer.parseInt(oooO00o.OooO00o()), oooO00o.OooO0O0());
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter = BdNativeRenderSplashAdapter.this;
                bdNativeRenderSplashAdapter.showLog(bdNativeRenderSplashAdapter.OooOOoo, "onAdFailed: " + errorInfo.msg);
                o000O00 o000o00 = BdNativeRenderSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, errorInfo.platFormCode, errorInfo.platFormMsg).setInfo((Object) BdNativeRenderSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                BdNativeRenderSplashAdapter bdNativeRenderSplashAdapter = BdNativeRenderSplashAdapter.this;
                bdNativeRenderSplashAdapter.showLog(bdNativeRenderSplashAdapter.OooOOoo, "onTimeout");
            }
        }, o0oooo0);
    }

    @Override // com.ubixnow.ooooo.o0000O00, com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            super.destory();
            BdNativeAd bdNativeAd = this.OooOo00;
            if (bdNativeAd != null) {
                bdNativeAd.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        if (this.OooOo00 == null) {
            return false;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0OO(this.OooOOoo, "isValid " + this.OooOo00.isValid());
        }
        return this.OooOo00.isValid();
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooOo0 = (UMNSplashParams) o0000o.OooO0o0;
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            BdInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.baidu.BdNativeRenderSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = BdNativeRenderSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", BdInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) BdNativeRenderSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    BdNativeRenderSplashAdapter.this.loadAd(BaseUtils.getContext());
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, BdInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
    }

    @Override // com.ubixnow.ooooo.o0000O00
    public void regist(ViewGroup viewGroup) {
        try {
            super.regist(viewGroup);
            this.OooOo00.regist(viewGroup, this.OooOOo0);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
