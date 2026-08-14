package com.ubixnow.network.ubix2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.manager.UBiXAdManager;
import com.ubix.ssp.open.video.UBiXRewardVideoAdListener;
import com.ubix.ssp.open.video.UBiXRewardVideoManager;
import com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class UbixRewardAdapter extends UMNCustomRewardAdapter {
    private UBiXRewardVideoManager OooO00o;
    private final String OooO0O0 = this.customTag + getClass().getSimpleName();
    private boolean OooO0OO = false;

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        UBiXRewardVideoManager uBiXRewardVideoManager = this.OooO00o;
        if (uBiXRewardVideoManager != null) {
            uBiXRewardVideoManager.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        if (this.OooO00o == null) {
            oO00o00O.OooO0OO(this.OooO0O0, "isValid false");
            return false;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0OO(this.OooO0O0, "isValid " + this.OooO00o.isValid());
        }
        return this.OooO00o.isValid();
    }

    public void loadAd(o0000O o0000o) {
        showLog(this.OooO0O0, "SlotId:" + this.adsSlotid + " appId:" + o0000o.OooO00o.OooO0Oo);
        UBiXRewardVideoManager uBiXRewardVideoManagerCreateRewardVideoAd = UBiXAdManager.createRewardVideoAd();
        this.OooO00o = uBiXRewardVideoManagerCreateRewardVideoAd;
        uBiXRewardVideoManagerCreateRewardVideoAd.loadRewardVideoAd(BaseUtils.getContext(), this.adsSlotid, new UBiXRewardVideoAdListener() { // from class: com.ubixnow.network.ubix2.UbixRewardAdapter.2
            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onAdClosed() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onAdClosed");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onAdDismiss(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onAdExposed() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "----onAdExposed");
                UbixRewardAdapter.this.OooO0OO = true;
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onAdShow(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onAdLoadSucceed() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "----onAdLoadSucceed");
                UbixRewardAdapter ubixRewardAdapter2 = UbixRewardAdapter.this;
                if (ubixRewardAdapter2.loadListener != null) {
                    if (ubixRewardAdapter2.OooO00o.getParamsReview() != null) {
                        UbixRewardAdapter ubixRewardAdapter3 = UbixRewardAdapter.this;
                        ubixRewardAdapter3.absUbixInfo.feedbackImgUrl = ubixRewardAdapter3.OooO00o.getParamsReview().getUrl();
                    }
                    UbixRewardAdapter ubixRewardAdapter4 = UbixRewardAdapter.this;
                    if (ubixRewardAdapter4.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        ubixRewardAdapter4.showLog(ubixRewardAdapter4.OooO0O0, "price:" + UbixRewardAdapter.this.OooO00o.getPrice());
                        UbixRewardAdapter ubixRewardAdapter5 = UbixRewardAdapter.this;
                        ubixRewardAdapter5.absUbixInfo.setBiddingEcpm((int) ubixRewardAdapter5.OooO00o.getPrice());
                    }
                    UbixRewardAdapter ubixRewardAdapter6 = UbixRewardAdapter.this;
                    ubixRewardAdapter6.absUbixInfo.devMaterialInfo = UbixUtils.getMaterialInfo(ubixRewardAdapter6.OooO00o);
                    UbixRewardAdapter.this.absUbixInfo.feedbackMaterialBean = new o00O00o0();
                    UbixRewardAdapter ubixRewardAdapter7 = UbixRewardAdapter.this;
                    ubixRewardAdapter7.loadListener.onAdCacheSuccess(ubixRewardAdapter7.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onError(AdError adError) {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onAdLoadFailed: code" + adError.getErrorCode() + " msg:" + adError.getErrorMessage());
                UbixRewardAdapter ubixRewardAdapter2 = UbixRewardAdapter.this;
                if (ubixRewardAdapter2.loadListener != null && !ubixRewardAdapter2.OooO0OO) {
                    UbixRewardAdapter.this.loadListener.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) UbixRewardAdapter.this.absUbixInfo));
                }
                if (UbixRewardAdapter.this.eventListener == null || !UbixRewardAdapter.this.OooO0OO) {
                    return;
                }
                UbixRewardAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMessage()).setInfo((Object) UbixRewardAdapter.this.absUbixInfo));
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoCached() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "----onVideoCached");
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoClicked() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onAdClicked");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onAdClick(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoPlayCompleted() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onVideoPlayCompleted");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onVideoPlayComplete(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoPlayStarted() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onVideoPlayStarted");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onVideoPlayStart(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoRewarded() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onVideoRewarded");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onRewardVerify(UbixRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.ubix.ssp.open.video.UBiXRewardVideoAdListener
            public void onVideoSkipped() {
                UbixRewardAdapter ubixRewardAdapter = UbixRewardAdapter.this;
                ubixRewardAdapter.showLog(ubixRewardAdapter.OooO0O0, "onVideoSkipped");
                if (UbixRewardAdapter.this.eventListener != null) {
                    UbixRewardAdapter.this.eventListener.onVideoSkip(UbixRewardAdapter.this.absUbixInfo);
                }
            }
        });
        OooO00o();
        this.OooO00o.loadAd();
    }

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void loadRewardAd(Context context, final o0000O o0000o) {
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            Ubix2InitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.UbixRewardAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = UbixRewardAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", Ubix2InitManager.getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) UbixRewardAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    UbixRewardAdapter.this.loadAd(o0000o);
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
            if (this.OooO00o != null) {
                UBiXAdLossInfo failInfo = Ubix2BiddingUtils.getFailInfo(o00o00);
                this.OooO00o.lossNotice(failInfo);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO0O0, "竞价回传_notifyLoss:" + failInfo.getInfo().toString());
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            UBiXRewardVideoManager uBiXRewardVideoManager = this.OooO00o;
            if (uBiXRewardVideoManager != null) {
                uBiXRewardVideoManager.winNotice(Ubix2BiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO0O0, "竞价回传_notifyWin:" + Ubix2BiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void show(Activity activity) {
        showLog(this.OooO0O0, "onVideoRewarded");
        if (!this.OooO00o.isValid() || activity == null) {
            return;
        }
        this.OooO00o.showRewardVideo(activity);
    }

    private void OooO00o() {
        try {
            if (this.OooO00o != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("sensor_disabled", o0OO000.o000oOoO.OooOOOo ? "0" : "1");
                this.OooO00o.setExtraInfo(map);
            }
        } catch (Throwable unused) {
        }
    }
}
