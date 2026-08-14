package com.ubixnow.network.ubix2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.AdSize;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.banner.UBiXBannerAdListener;
import com.ubix.ssp.open.banner.UBiXBannerManager;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubixnow.adtype.banner.api.UMNBannerParams;
import com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class UbixBannerAdapter extends UMNCustomBannerAdapter {
    private WeakReference<Context> OooO0O0;
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private UBiXBannerManager OooO0OO = UBiXAdManager.createBannerAd();

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        UBiXBannerManager uBiXBannerManager = this.OooO0OO;
        if (uBiXBannerManager != null) {
            uBiXBannerManager.destroy();
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public View getView() {
        UBiXBannerManager uBiXBannerManager = this.OooO0OO;
        if (uBiXBannerManager != null) {
            return uBiXBannerManager.getBannerView();
        }
        return null;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        try {
            if (this.OooO0OO == null) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid false");
                return false;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0OO.isValid());
            }
            return this.OooO0OO.isValid();
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return true;
        }
    }

    public void loadAd(o0000O o0000o) {
        AdSize adSize;
        this.absUbixInfo.bannerAdapterHashCode = hashCode();
        UMNBannerParams uMNBannerParams = (UMNBannerParams) o0000o.OooO0o0;
        int i = uMNBannerParams.width;
        showLog(this.OooO00o, "---loadAd：mubixSlotId " + uMNBannerParams.slotId + " width: " + i);
        if (i > 0) {
            int i2 = uMNBannerParams.height;
            adSize = i2 == 0 ? new AdSize(i, -2) : new AdSize(i, i2);
        } else {
            adSize = new AdSize(-1, -2);
        }
        this.OooO0OO.loadBannerAd(this.OooO0O0.get(), this.adsSlotid, adSize, new UBiXBannerAdListener() { // from class: com.ubixnow.network.ubix2.UbixBannerAdapter.2
            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdClicked() {
                UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdClicked");
                if (UbixBannerAdapter.this.eventListener != null) {
                    UbixBannerAdapter.this.eventListener.onAdClick(UbixBannerAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdClosed() {
                UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdClosed");
                try {
                    if (UbixBannerAdapter.this.OooO0OO != null && UbixBannerAdapter.this.OooO0OO.getBannerView() != null && UbixBannerAdapter.this.OooO0OO.getBannerView().getParent() != null) {
                        ((ViewGroup) UbixBannerAdapter.this.OooO0OO.getBannerView().getParent()).removeView(UbixBannerAdapter.this.OooO0OO.getBannerView());
                        UbixBannerAdapter.this.OooO0OO.destroy();
                    }
                    if (UbixBannerAdapter.this.eventListener != null) {
                        UbixBannerAdapter.this.eventListener.onAdDismiss(UbixBannerAdapter.this.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdExposeFailed(AdError adError) {
                UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdExposeFailed:" + adError.getErrorMessage());
            }

            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdExposed() {
                UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdExposed");
                if (UbixBannerAdapter.this.eventListener != null) {
                    UbixBannerAdapter.this.eventListener.onAdShow(UbixBannerAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdLoadFailed(AdError adError) {
                UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdLoadFailed: code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMessage());
                o000O00 o000o00 = UbixBannerAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) UbixBannerAdapter.this.absUbixInfo));
                }
            }

            @Override // com.ubix.ssp.open.banner.UBiXBannerAdListener
            public void onAdLoadSucceed() {
                try {
                    UbixBannerAdapter ubixBannerAdapter = UbixBannerAdapter.this;
                    ubixBannerAdapter.showLog(ubixBannerAdapter.OooO00o, "onAdLoadSucceed");
                    UbixBannerAdapter ubixBannerAdapter2 = UbixBannerAdapter.this;
                    ubixBannerAdapter2.hasCallBack = true;
                    if (ubixBannerAdapter2.loadListener != null) {
                        if (ubixBannerAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            ubixBannerAdapter2.showLog(ubixBannerAdapter2.OooO00o, "price:" + UbixBannerAdapter.this.OooO0OO.getPrice());
                            UbixBannerAdapter ubixBannerAdapter3 = UbixBannerAdapter.this;
                            ubixBannerAdapter3.absUbixInfo.setBiddingEcpm((int) ubixBannerAdapter3.OooO0OO.getPrice());
                        }
                        UbixBannerAdapter.this.absUbixInfo.bannerAdapterHashCode = hashCode();
                        UbixBannerAdapter ubixBannerAdapter4 = UbixBannerAdapter.this;
                        ubixBannerAdapter4.absUbixInfo.devMaterialInfo = UbixUtils.getMaterialInfo(ubixBannerAdapter4.OooO0OO);
                        UbixBannerAdapter.this.absUbixInfo.feedbackMaterialBean = new o00O00o0();
                        UbixBannerAdapter ubixBannerAdapter5 = UbixBannerAdapter.this;
                        ubixBannerAdapter5.loadListener.onAdCacheSuccess(ubixBannerAdapter5.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
        this.OooO0OO.loadAd();
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public void loadBannerAd(Context context, final o0000O o0000o) {
        createADInfo(o0000o);
        this.OooO0O0 = new WeakReference<>(context);
        showLog(this.OooO00o, "adsSlotid " + this.adsSlotid);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            Ubix2InitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.UbixBannerAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = UbixBannerAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", Ubix2InitManager.getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) UbixBannerAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    try {
                        UbixBannerAdapter.this.loadAd(o0000o);
                    } catch (Exception e) {
                        o000O00 o000o00 = UbixBannerAdapter.this.loadListener;
                        if (o000o00 != null) {
                            o000o00.onNoAdError(new ErrorInfo("500041", Ubix2InitManager.getName() + oO00o00.ubix_initError_msg + e.getMessage()).setInfo((Object) UbixBannerAdapter.this.absUbixInfo));
                        }
                    }
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, Ubix2InitManager.getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0OO != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO0OO.lossNotice(failInfo);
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
            UBiXBannerManager uBiXBannerManager = this.OooO0OO;
            if (uBiXBannerManager != null) {
                uBiXBannerManager.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public void show(ViewGroup viewGroup) {
        UBiXBannerManager uBiXBannerManager = this.OooO0OO;
        if (uBiXBannerManager == null || viewGroup == null) {
            return;
        }
        viewGroup.addView(uBiXBannerManager.getBannerView());
    }
}
