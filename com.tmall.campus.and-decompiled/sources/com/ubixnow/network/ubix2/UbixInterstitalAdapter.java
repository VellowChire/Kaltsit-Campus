package com.ubixnow.network.ubix2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener;
import com.ubix.ssp.open.interstitial.UBiXInterstitialManager;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class UbixInterstitalAdapter extends UMNCustomInterstitalAdapter {
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private UBiXInterstitialManager OooO0O0;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        showLog(this.OooO00o, "SlotId:" + this.adsSlotid);
        UBiXInterstitialManager uBiXInterstitialManagerCreateInterstitialAd = UBiXAdManager.createInterstitialAd();
        this.OooO0O0 = uBiXInterstitialManagerCreateInterstitialAd;
        uBiXInterstitialManagerCreateInterstitialAd.loadInterstitialAd(this.mContext, this.adsSlotid, new UBiXInterstitialAdListener() { // from class: com.ubixnow.network.ubix2.UbixInterstitalAdapter.2
            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdClicked() {
                UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdClicked");
                if (UbixInterstitalAdapter.this.eventListener != null) {
                    UbixInterstitalAdapter.this.eventListener.onAdClick(UbixInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdClosed() {
                UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdClosed");
                if (UbixInterstitalAdapter.this.eventListener != null) {
                    UbixInterstitalAdapter.this.eventListener.onAdDismiss(UbixInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdExposeFailed(AdError adError) {
                UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdExposeFailed: ");
                if (UbixInterstitalAdapter.this.eventListener == null || adError == null) {
                    return;
                }
                UbixInterstitalAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) UbixInterstitalAdapter.this.absUbixInfo));
            }

            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdExposed() {
                UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdExposed");
                if (UbixInterstitalAdapter.this.eventListener != null) {
                    UbixInterstitalAdapter.this.eventListener.onAdShow(UbixInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdLoadFailed(AdError adError) {
                UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdLoadFailed: code" + adError.getErrorCode() + " msg:" + adError.getErrorMessage());
                o000O00 o000o00 = UbixInterstitalAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) UbixInterstitalAdapter.this.absUbixInfo));
                }
            }

            @Override // com.ubix.ssp.open.interstitial.UBiXInterstitialAdListener
            public void onAdLoadSucceed() {
                try {
                    UbixInterstitalAdapter ubixInterstitalAdapter = UbixInterstitalAdapter.this;
                    ubixInterstitalAdapter.showLog(ubixInterstitalAdapter.OooO00o, "onAdLoadSucceed");
                    if (UbixInterstitalAdapter.this.OooO0O0.getParamsReview() != null) {
                        UbixInterstitalAdapter ubixInterstitalAdapter2 = UbixInterstitalAdapter.this;
                        ubixInterstitalAdapter2.absUbixInfo.feedbackImgUrl = ubixInterstitalAdapter2.OooO0O0.getParamsReview().getUrl();
                    }
                    UbixInterstitalAdapter ubixInterstitalAdapter3 = UbixInterstitalAdapter.this;
                    if (ubixInterstitalAdapter3.loadListener != null) {
                        if (ubixInterstitalAdapter3.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            ubixInterstitalAdapter3.showLog(ubixInterstitalAdapter3.OooO00o, "price:" + UbixInterstitalAdapter.this.OooO0O0.getPrice());
                            UbixInterstitalAdapter ubixInterstitalAdapter4 = UbixInterstitalAdapter.this;
                            ubixInterstitalAdapter4.absUbixInfo.setBiddingEcpm((int) ubixInterstitalAdapter4.OooO0O0.getPrice());
                        }
                        UbixInterstitalAdapter ubixInterstitalAdapter5 = UbixInterstitalAdapter.this;
                        ubixInterstitalAdapter5.absUbixInfo.devMaterialInfo = UbixUtils.getMaterialInfo(ubixInterstitalAdapter5.OooO0O0);
                        UbixInterstitalAdapter.this.absUbixInfo.feedbackMaterialBean = new o00O00o0();
                        UbixInterstitalAdapter ubixInterstitalAdapter6 = UbixInterstitalAdapter.this;
                        ubixInterstitalAdapter6.loadListener.onAdCacheSuccess(ubixInterstitalAdapter6.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
        OooO00o();
        this.OooO0O0.loadAd();
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        UBiXInterstitialManager uBiXInterstitialManager = this.OooO0O0;
        if (uBiXInterstitialManager != null) {
            uBiXInterstitialManager.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        try {
            if (this.OooO0O0 == null) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid false");
                return false;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0O0.isValid());
            }
            return this.OooO0O0.isValid();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return true;
        }
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void loadInterstitalAd(Context context, o0000O o0000o) {
        this.mContext = context;
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            Ubix2InitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.UbixInterstitalAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = UbixInterstitalAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Ubix2InitManager.getInstance();
                        sb.append(Ubix2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.onNoAdError(new ErrorInfo("500041", sb.toString()).setInfo((Object) UbixInterstitalAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    UbixInterstitalAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            StringBuilder sb = new StringBuilder();
            Ubix2InitManager.getInstance();
            sb.append(Ubix2InitManager.getName());
            sb.append(oO00o00.ubix_appIdorPlaceIdNull_msg);
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, sb.toString()).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0O0 != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO0O0.lossNotice(failInfo);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + failInfo.getInfo().toString());
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            UBiXInterstitialManager uBiXInterstitialManager = this.OooO0O0;
            if (uBiXInterstitialManager != null) {
                uBiXInterstitialManager.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void show(Activity activity) {
        UBiXInterstitialManager uBiXInterstitialManager = this.OooO0O0;
        if (uBiXInterstitialManager == null || activity == null) {
            return;
        }
        uBiXInterstitialManager.showAd(activity);
    }

    private void OooO00o() {
        try {
            if (this.OooO0O0 != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("sensor_disabled", o0OO000.o000oOoO.OooOOOo ? "0" : "1");
                this.OooO0O0.setExtraInfo(map);
            }
        } catch (Throwable unused) {
        }
    }
}
