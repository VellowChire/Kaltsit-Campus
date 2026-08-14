package com.ubixnow.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener;
import com.p1274qq.p1275e.comm.util.AdError;
import com.ubixnow.adtype.interstital.api.UMNInterstitalParams;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;

/* JADX INFO: loaded from: classes7.dex */
public class GdtInterstitalAdapter extends UMNCustomInterstitalAdapter {
    private final String OooO00o = this.customTag + GdtInitManager.getInstance().getName();
    private UnifiedInterstitialAD OooO0O0;
    private boolean OooO0OO;
    private o0000O OooO0Oo;

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        showLog(this.OooO00o, "destory");
        UnifiedInterstitialAD unifiedInterstitialAD = this.OooO0O0;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.OooO0O0;
        if (unifiedInterstitialAD != null) {
            return unifiedInterstitialAD.isValid();
        }
        return false;
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void loadInterstitalAd(Context context, o0000O o0000o) {
        this.mContext = context;
        this.OooO0Oo = o0000o;
        showLog(this.OooO00o, "loadInterstitalAd mubixSlotId: " + this.adsSlotid);
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            GdtInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.gdt.GdtInterstitalAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = GdtInterstitalAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", GdtInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) GdtInterstitalAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                    gdtInterstitalAdapter.OooO0OO = gdtInterstitalAdapter.getInterstitialType();
                    if (GdtInterstitalAdapter.this.OooO0OO) {
                        GdtInterstitalAdapter.this.OooO00o();
                    } else {
                        GdtInterstitalAdapter.this.OooO0O0();
                    }
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, GdtInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.OooO0O0;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.sendLossNotification(GdtBiddingUtils.getFailInfo(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + GdtBiddingUtils.getFailInfo(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.OooO0O0;
            if (unifiedInterstitialAD != null) {
                unifiedInterstitialAD.sendWinNotification(GdtBiddingUtils.getSuccMap(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + GdtBiddingUtils.getSuccMap(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void show(Activity activity) {
        UnifiedInterstitialAD unifiedInterstitialAD;
        showLog(this.OooO00o, "show ");
        if (activity == null || activity.isFinishing() || (unifiedInterstitialAD = this.OooO0O0) == null) {
            return;
        }
        this.adFlowStatus = 50;
        if (this.OooO0OO) {
            unifiedInterstitialAD.showFullScreenAD(activity);
        } else {
            unifiedInterstitialAD.show(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0() {
        this.OooO0O0 = new UnifiedInterstitialAD((Activity) this.mContext, this.adsSlotid, new UnifiedInterstitialADListener() { // from class: com.ubixnow.network.gdt.GdtInterstitalAdapter.3
            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADClicked() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADClicked");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdClick(GdtInterstitalAdapter.this.absUbixInfo);
                }
                if ((GdtInterstitalAdapter.this.OooO0Oo.OooO0o0 instanceof UMNInterstitalParams) && ((UMNInterstitalParams) GdtInterstitalAdapter.this.OooO0Oo.OooO0o0).closeAfterClick) {
                    try {
                        GdtInterstitalAdapter.this.OooO0O0.close();
                    } catch (Throwable th) {
                        oO00o00O.OooO00o(th);
                    }
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADClosed() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADClosed");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdDismiss(GdtInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADExposure() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADExposure");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdShow(GdtInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADLeftApplication() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADLeftApplication");
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADOpened() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADOpened");
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADReceive() {
                try {
                    GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                    gdtInterstitalAdapter.adFlowStatus = 10;
                    gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADReceive");
                    GdtInterstitalAdapter gdtInterstitalAdapter2 = GdtInterstitalAdapter.this;
                    if (gdtInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        gdtInterstitalAdapter2.showLog(gdtInterstitalAdapter2.OooO00o, "price:" + GdtInterstitalAdapter.this.OooO0O0.getECPM());
                        GdtInterstitalAdapter gdtInterstitalAdapter3 = GdtInterstitalAdapter.this;
                        gdtInterstitalAdapter3.absUbixInfo.setBiddingEcpm(gdtInterstitalAdapter3.OooO0O0.getECPM());
                    }
                    GdtInterstitalAdapter.this.onAdDataLoaded();
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onNoAD(AdError adError) {
                oO00o00O.OooO0O0(GdtInterstitalAdapter.this.OooO00o, "onNoAD code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMsg());
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                int i = gdtInterstitalAdapter.adFlowStatus;
                if (i < 10 && gdtInterstitalAdapter.loadListener != null) {
                    gdtInterstitalAdapter.onAdDataLoadFailed(adError.getErrorCode(), adError.getErrorMsg());
                    return;
                }
                if (i != 50 || gdtInterstitalAdapter.eventListener == null) {
                    return;
                }
                GdtInterstitalAdapter.this.eventListener.onShowError(new ErrorInfo(adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) GdtInterstitalAdapter.this.absUbixInfo));
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderFail() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onRenderFail");
                GdtInterstitalAdapter gdtInterstitalAdapter2 = GdtInterstitalAdapter.this;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                gdtInterstitalAdapter2.onAdRenderFail(oooO00o.OooO00o(), GdtInitManager.getInstance().getName() + oooO00o.OooO0O0());
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderSuccess() {
                try {
                    GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                    gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onRenderSuccess");
                    GdtInterstitalAdapter gdtInterstitalAdapter2 = GdtInterstitalAdapter.this;
                    if (gdtInterstitalAdapter2.loadListener != null) {
                        if (gdtInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            gdtInterstitalAdapter2.showLog(gdtInterstitalAdapter2.OooO00o, "price:" + GdtInterstitalAdapter.this.OooO0O0.getECPM());
                            GdtInterstitalAdapter gdtInterstitalAdapter3 = GdtInterstitalAdapter.this;
                            gdtInterstitalAdapter3.absUbixInfo.setBiddingEcpm(gdtInterstitalAdapter3.OooO0O0.getECPM());
                        }
                        GdtInterstitalAdapter gdtInterstitalAdapter4 = GdtInterstitalAdapter.this;
                        gdtInterstitalAdapter4.loadListener.onAdCacheSuccess(gdtInterstitalAdapter4.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onVideoCached() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onVideoCached");
            }
        });
        String videoPlayPolicy = getVideoPlayPolicy();
        videoPlayPolicy.hashCode();
        this.OooO0O0.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(!videoPlayPolicy.equals("2") ? !videoPlayPolicy.equals("3") ? 1 : 2 : 0).setAutoPlayMuted(this.isMute).build());
        this.OooO0O0.loadAD();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o() {
        this.OooO0O0 = new UnifiedInterstitialAD((Activity) this.mContext, this.adsSlotid, new UnifiedInterstitialADListener() { // from class: com.ubixnow.network.gdt.GdtInterstitalAdapter.2
            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADClicked() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADClicked");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdClick(GdtInterstitalAdapter.this.absUbixInfo);
                }
                if ((GdtInterstitalAdapter.this.OooO0Oo.OooO0o0 instanceof UMNInterstitalParams) && ((UMNInterstitalParams) GdtInterstitalAdapter.this.OooO0Oo.OooO0o0).closeAfterClick) {
                    try {
                        GdtInterstitalAdapter.this.OooO0O0.close();
                    } catch (Throwable th) {
                        oO00o00O.OooO00o(th);
                    }
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADClosed() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADClosed");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdDismiss(GdtInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADExposure() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADExposure");
                if (GdtInterstitalAdapter.this.eventListener != null) {
                    GdtInterstitalAdapter.this.eventListener.onAdShow(GdtInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADLeftApplication() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADLeftApplication");
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADOpened() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADOpened");
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onADReceive() {
                try {
                    GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                    gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onADReceive");
                    GdtInterstitalAdapter gdtInterstitalAdapter2 = GdtInterstitalAdapter.this;
                    if (gdtInterstitalAdapter2.adFlowStatus >= 30) {
                        return;
                    }
                    gdtInterstitalAdapter2.adFlowStatus = 30;
                    if (gdtInterstitalAdapter2.loadListener != null) {
                        if (gdtInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            gdtInterstitalAdapter2.showLog(gdtInterstitalAdapter2.OooO00o, "price:" + GdtInterstitalAdapter.this.OooO0O0.getECPM());
                            GdtInterstitalAdapter gdtInterstitalAdapter3 = GdtInterstitalAdapter.this;
                            gdtInterstitalAdapter3.absUbixInfo.setBiddingEcpm(gdtInterstitalAdapter3.OooO0O0.getECPM());
                        }
                        GdtInterstitalAdapter gdtInterstitalAdapter4 = GdtInterstitalAdapter.this;
                        gdtInterstitalAdapter4.loadListener.onAdCacheSuccess(gdtInterstitalAdapter4.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onNoAD(AdError adError) {
                oO00o00O.OooO0O0(GdtInterstitalAdapter.this.OooO00o, "onNoAD code:" + adError.getErrorCode() + ",msg:" + adError.getErrorMsg());
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                int i = gdtInterstitalAdapter.adFlowStatus;
                if (i < 30 && gdtInterstitalAdapter.loadListener != null) {
                    gdtInterstitalAdapter.onAdDataLoadFailed(adError.getErrorCode(), adError.getErrorMsg());
                    return;
                }
                if (i != 50 || gdtInterstitalAdapter.eventListener == null) {
                    return;
                }
                GdtInterstitalAdapter.this.eventListener.onShowError(new ErrorInfo(adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) GdtInterstitalAdapter.this.absUbixInfo));
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderFail() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onRenderFail");
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderSuccess() {
                try {
                    GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                    gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onRenderSuccess");
                    GdtInterstitalAdapter gdtInterstitalAdapter2 = GdtInterstitalAdapter.this;
                    if (gdtInterstitalAdapter2.adFlowStatus >= 30) {
                        return;
                    }
                    gdtInterstitalAdapter2.adFlowStatus = 30;
                    if (gdtInterstitalAdapter2.loadListener != null) {
                        if (gdtInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            gdtInterstitalAdapter2.showLog(gdtInterstitalAdapter2.OooO00o, "price:" + GdtInterstitalAdapter.this.OooO0O0.getECPM());
                            GdtInterstitalAdapter gdtInterstitalAdapter3 = GdtInterstitalAdapter.this;
                            gdtInterstitalAdapter3.absUbixInfo.setBiddingEcpm(gdtInterstitalAdapter3.OooO0O0.getECPM());
                        }
                        GdtInterstitalAdapter gdtInterstitalAdapter4 = GdtInterstitalAdapter.this;
                        gdtInterstitalAdapter4.loadListener.onAdCacheSuccess(gdtInterstitalAdapter4.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialADListener
            public void onVideoCached() {
                GdtInterstitalAdapter gdtInterstitalAdapter = GdtInterstitalAdapter.this;
                gdtInterstitalAdapter.showLog(gdtInterstitalAdapter.OooO00o, "onVideoCached");
            }
        });
        String videoPlayPolicy = getVideoPlayPolicy();
        videoPlayPolicy.hashCode();
        this.OooO0O0.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(!videoPlayPolicy.equals("2") ? !videoPlayPolicy.equals("3") ? 1 : 2 : 0).setAutoPlayMuted(this.isMute).build());
        this.OooO0O0.loadFullScreenAD();
    }
}
