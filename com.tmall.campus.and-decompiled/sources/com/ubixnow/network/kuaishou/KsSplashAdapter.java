package com.ubixnow.network.kuaishou;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.SplashAdExtraData;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;

/* JADX INFO: loaded from: classes8.dex */
public class KsSplashAdapter extends UMNCustomSplashAdapter {
    private final String OooO00o = this.customTag + KsInitManager.getInstance().getName();
    private KsSplashScreenAd OooO0O0;
    private Context OooO0OO;
    private AdExposureFailedReason OooO0Oo;
    private View OooO0o0;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        showLog(this.OooO00o, "start loadAd");
        KsScene.Builder builderAdNum = new KsScene.Builder(KsInitManager.getKSLongValue(this.mBaseAdConfig.OooO00o.OooO0o0)).adNum(1);
        SplashAdExtraData splashAdExtraData = new SplashAdExtraData();
        splashAdExtraData.setDisableShakeStatus(!o0OO000.o000oOoO.OooOOOo);
        splashAdExtraData.setDisableRotateStatus(true ^ o0OO000.o000oOoO.OooOOOo);
        builderAdNum.setSplashExtraData(splashAdExtraData);
        if (!TextUtils.isEmpty(this.mBaseAdConfig.OooOOo0)) {
            builderAdNum.setBidResponse(this.mBaseAdConfig.OooOOo0);
        }
        KsAdSDK.getLoadManager().loadSplashScreenAd(builderAdNum.build(), new KsLoadManager.SplashScreenAdListener() { // from class: com.ubixnow.network.kuaishou.KsSplashAdapter.2
            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onError(int i, String str) {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onError: code" + i + " msg:" + str);
                KsSplashAdapter ksSplashAdapter2 = KsSplashAdapter.this;
                if (ksSplashAdapter2.adFlowStatus == 10) {
                    ksSplashAdapter2.onRenderFail(i, str);
                    return;
                }
                ksSplashAdapter2.onAdDataLoadFailed(i + "", str);
            }

            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onRequestResult(int i) {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onRequestResult");
                KsSplashAdapter ksSplashAdapter2 = KsSplashAdapter.this;
                ksSplashAdapter2.adFlowStatus = 10;
                if (ksSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O != 1) {
                    ksSplashAdapter2.onAdDataLoaded();
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
            public void onSplashScreenAdLoad(KsSplashScreenAd ksSplashScreenAd) {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onSplashScreenAdLoad");
                KsSplashAdapter.this.OooO0O0 = ksSplashScreenAd;
                try {
                    KsSplashAdapter ksSplashAdapter2 = KsSplashAdapter.this;
                    if (ksSplashAdapter2.loadListener != null) {
                        if (ksSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            ksSplashAdapter2.showLog(ksSplashAdapter2.OooO00o, "price:" + KsSplashAdapter.this.OooO0O0.getECPM());
                            KsSplashAdapter ksSplashAdapter3 = KsSplashAdapter.this;
                            o0000O o0000o = ksSplashAdapter3.mBaseAdConfig;
                            if (o0000o.OooO00o.OooOOo0 == 2) {
                                ksSplashAdapter3.splashInfo.setBiddingEcpm((int) o0000o.OooOOo);
                            } else {
                                ksSplashAdapter3.splashInfo.setBiddingEcpm(ksSplashAdapter3.OooO0O0.getECPM());
                            }
                            KsSplashAdapter.this.onAdDataLoaded();
                        }
                        KsSplashAdapter ksSplashAdapter4 = KsSplashAdapter.this;
                        ksSplashAdapter4.splashInfo.devMaterialInfo = KsUtils.getMaterialInfo(ksSplashAdapter4.OooO0O0);
                        KsSplashAdapter ksSplashAdapter5 = KsSplashAdapter.this;
                        ksSplashAdapter5.loadListener.onAdCacheSuccess(ksSplashAdapter5.splashInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        showLog(this.OooO00o, "destroy");
        try {
            View view = this.OooO0o0;
            if (view != null && view.getParent() != null) {
                ((ViewGroup) this.OooO0o0.getParent()).removeAllViews();
            }
            this.OooO0o0 = null;
        } catch (Exception unused) {
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void getServerBiddingToken(Context context, o0000O o0000o, Object... objArr) {
        this.OooO0OO = context.getApplicationContext();
        createSplashInfo(o0000o);
        KsInitManager.getInstance().getBiddingToken(context, o0000o, this.splashInfo, this.loadListener);
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, o0000O o0000o) {
        this.OooO0OO = context.getApplicationContext();
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            KsInitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.kuaishou.KsSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = KsSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", KsInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) KsSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    KsSplashAdapter.this.loadAd();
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
            KsBiddingUtils.notifyClick(this.adsSlotid, this.OooO0Oo, this.OooO0O0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            this.OooO0Oo = KsBiddingUtils.notifyLoss(this.adsSlotid, o00o00, this.OooO0O0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyShow() {
        try {
            KsBiddingUtils.notifyShow(this.adsSlotid, this.OooO0Oo, this.OooO0O0);
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            KsBiddingUtils.notifyWin(o00o00, this.OooO0O0);
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        Context context;
        showLog(this.OooO00o, "show");
        KsSplashScreenAd ksSplashScreenAd = this.OooO0O0;
        if (ksSplashScreenAd == null || viewGroup == null || (context = this.OooO0OO) == null) {
            return;
        }
        View view = ksSplashScreenAd.getView(context, new KsSplashScreenAd.SplashScreenAdInteractionListener() { // from class: com.ubixnow.network.kuaishou.KsSplashAdapter.3
            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onAdClicked() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onAdClicked");
                if (KsSplashAdapter.this.eventListener != null) {
                    KsSplashAdapter.this.eventListener.onAdClick(KsSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onAdShowEnd() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onAdShowEnd");
                if (KsSplashAdapter.this.eventListener != null) {
                    KsSplashAdapter ksSplashAdapter2 = KsSplashAdapter.this;
                    ksSplashAdapter2.splashInfo.OooO00o = false;
                    ksSplashAdapter2.eventListener.onAdDismiss(KsSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onAdShowError(int i, String str) {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onAdShowError code:" + i + " msg:" + str);
                if (KsSplashAdapter.this.eventListener != null) {
                    KsSplashAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, i + "", str).setInfo((Object) KsSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onAdShowStart() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onAdShowStart");
                if (KsSplashAdapter.this.eventListener != null) {
                    KsSplashAdapter.this.eventListener.onAdShow(KsSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onDownloadTipsDialogCancel() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onDownloadTipsDialogCancel");
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onDownloadTipsDialogDismiss() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onDownloadTipsDialogDismiss");
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onDownloadTipsDialogShow() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onDownloadTipsDialogShow");
            }

            @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
            public void onSkippedAd() {
                KsSplashAdapter ksSplashAdapter = KsSplashAdapter.this;
                ksSplashAdapter.showLog(ksSplashAdapter.OooO00o, "onSkippedAd");
                if (KsSplashAdapter.this.eventListener != null) {
                    KsSplashAdapter ksSplashAdapter2 = KsSplashAdapter.this;
                    ksSplashAdapter2.splashInfo.OooO00o = true;
                    ksSplashAdapter2.eventListener.onAdDismiss(KsSplashAdapter.this.splashInfo);
                }
            }
        });
        this.OooO0o0 = view;
        if (view != null) {
            try {
                viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            } catch (Throwable th) {
                oO00o00O.OooO00o(th);
            }
        }
    }
}
