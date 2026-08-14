package com.ubixnow.network.csj;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.ubixnow.adtype.interstital.api.UMNInterstitalParams;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class CsjInterstitalAdapter extends UMNCustomInterstitalAdapter {
    private final String OooO00o = this.customTag + CsjInitManager.getInstance().getName();
    private TTFullScreenVideoAd OooO0O0;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        this.mParams = (UMNInterstitalParams) this.mBaseAdConfig.OooO0o0;
        TTAdSdk.getAdManager().createAdNative(this.mContext).loadFullScreenVideoAd(new AdSlot.Builder().setCodeId(this.adsSlotid).build(), new TTAdNative.FullScreenVideoAdListener() { // from class: com.ubixnow.network.csj.CsjInterstitalAdapter.2
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
            public void onError(int i, String str) {
                CsjInterstitalAdapter.this.onAdDataLoadFailed(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
            public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "onFullScreenVideoAdLoad");
                CsjInterstitalAdapter.this.OooO0O0 = tTFullScreenVideoAd;
                CsjInterstitalAdapter csjInterstitalAdapter2 = CsjInterstitalAdapter.this;
                if (csjInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    try {
                        csjInterstitalAdapter2.absUbixInfo.csjPriceMethod = "1";
                        int integerValue = CsjInterstitalAdapter.this.getIntegerValue(csjInterstitalAdapter2.OooO0O0.getMediationManager().getBestEcpm().getEcpm());
                        CsjInterstitalAdapter csjInterstitalAdapter3 = CsjInterstitalAdapter.this;
                        csjInterstitalAdapter3.showLog(csjInterstitalAdapter3.OooO00o, "price:" + integerValue);
                        if (integerValue <= 0) {
                            integerValue = (int) CsjUtils.getBestPriceInCacheNew(tTFullScreenVideoAd, CsjInterstitalAdapter.this.absUbixInfo);
                            CsjInterstitalAdapter csjInterstitalAdapter4 = CsjInterstitalAdapter.this;
                            csjInterstitalAdapter4.showLog(csjInterstitalAdapter4.OooO00o, "price1:" + integerValue);
                        }
                        CsjInterstitalAdapter.this.absUbixInfo.setBiddingEcpm(integerValue);
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                }
                CsjInterstitalAdapter.this.onAdDataLoaded();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
            public void onFullScreenVideoCached() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "废弃：onFullScreenVideoCached");
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
            public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "onFullScreenVideoCached");
                try {
                    CsjInterstitalAdapter.this.OooO0O0 = tTFullScreenVideoAd;
                    CsjInterstitalAdapter csjInterstitalAdapter2 = CsjInterstitalAdapter.this;
                    if (csjInterstitalAdapter2.loadListener != null) {
                        if (csjInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            csjInterstitalAdapter2.absUbixInfo.csjPriceMethod = "1";
                            int integerValue = CsjInterstitalAdapter.this.getIntegerValue(csjInterstitalAdapter2.OooO0O0.getMediationManager().getBestEcpm().getEcpm());
                            CsjInterstitalAdapter csjInterstitalAdapter3 = CsjInterstitalAdapter.this;
                            csjInterstitalAdapter3.showLog(csjInterstitalAdapter3.OooO00o, "price:" + integerValue);
                            if (integerValue <= 0) {
                                integerValue = (int) CsjUtils.getBestPriceInCacheNew(tTFullScreenVideoAd, CsjInterstitalAdapter.this.absUbixInfo);
                                CsjInterstitalAdapter csjInterstitalAdapter4 = CsjInterstitalAdapter.this;
                                csjInterstitalAdapter4.showLog(csjInterstitalAdapter4.OooO00o, "price1:" + integerValue);
                            }
                            CsjInterstitalAdapter.this.absUbixInfo.setBiddingEcpm(integerValue);
                        }
                        if (CsjInterstitalAdapter.this.isValid()) {
                            CsjInterstitalAdapter csjInterstitalAdapter5 = CsjInterstitalAdapter.this;
                            csjInterstitalAdapter5.loadListener.onAdCacheSuccess(csjInterstitalAdapter5.absUbixInfo);
                            CsjInterstitalAdapter csjInterstitalAdapter6 = CsjInterstitalAdapter.this;
                            csjInterstitalAdapter6.showLog(csjInterstitalAdapter6.OooO00o, "isValid:" + CsjInterstitalAdapter.this.isValid());
                            return;
                        }
                        CsjInterstitalAdapter csjInterstitalAdapter7 = CsjInterstitalAdapter.this;
                        oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                        csjInterstitalAdapter7.onAdRenderFail(oooO00o.OooO00o(), oooO00o.OooO0O0());
                        CsjInterstitalAdapter csjInterstitalAdapter8 = CsjInterstitalAdapter.this;
                        csjInterstitalAdapter8.showLog(csjInterstitalAdapter8.OooO00o, "onAdRenderFail:" + CsjInterstitalAdapter.this.isValid());
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            TTFullScreenVideoAd tTFullScreenVideoAd = this.OooO0O0;
            if (tTFullScreenVideoAd == null || tTFullScreenVideoAd.getMediationManager() == null) {
                return;
            }
            this.OooO0O0.getMediationManager().destroy();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.OooO0O0;
        return (tTFullScreenVideoAd == null || tTFullScreenVideoAd.getMediationManager() == null || !this.OooO0O0.getMediationManager().isReady()) ? false : true;
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void loadInterstitalAd(Context context, o0000O o0000o) {
        this.mContext = context;
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            CsjInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.csj.CsjInterstitalAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = CsjInterstitalAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", CsjInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) CsjInterstitalAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    CsjInterstitalAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, CsjInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void show(Activity activity) {
        showLog(this.OooO00o, "show ");
        if (activity == null || activity.isFinishing() || this.OooO0O0 == null) {
            return;
        }
        OooO00o();
        this.OooO0O0.showFullScreenVideoAd(activity);
    }

    private void OooO00o() {
        this.OooO0O0.setFullScreenVideoAdInteractionListener(new TTFullScreenVideoAd.FullScreenVideoAdInteractionListener() { // from class: com.ubixnow.network.csj.CsjInterstitalAdapter.3
            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdClose() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "Callback --> FullVideoAd onAdClose");
                if (CsjInterstitalAdapter.this.eventListener != null) {
                    CsjInterstitalAdapter.this.eventListener.onAdDismiss(CsjInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdShow() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "Callback --> FullVideoAd show");
                if (CsjInterstitalAdapter.this.eventListener != null) {
                    CsjInterstitalAdapter.this.eventListener.onAdShow(CsjInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onAdVideoBarClick() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "Callback --> FullVideoAd onAdVideoBarClick");
                if (CsjInterstitalAdapter.this.eventListener != null) {
                    CsjInterstitalAdapter.this.eventListener.onAdClick(CsjInterstitalAdapter.this.absUbixInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onSkippedVideo() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "Callback --> onSkippedVideo");
            }

            @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
            public void onVideoComplete() {
                CsjInterstitalAdapter csjInterstitalAdapter = CsjInterstitalAdapter.this;
                csjInterstitalAdapter.showLog(csjInterstitalAdapter.OooO00o, "Callback --> onVideoComplete");
            }
        });
    }
}
