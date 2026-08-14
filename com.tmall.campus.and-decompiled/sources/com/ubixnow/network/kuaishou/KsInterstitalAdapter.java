package com.ubixnow.network.kuaishou;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KsInterstitalAdapter extends UMNCustomInterstitalAdapter {
    private final String OooO00o = this.customTag + KsInitManager.getInstance().getName();
    private KsInterstitialAd OooO0O0;
    private o0000O OooO0OO;
    private AdExposureFailedReason OooO0Oo;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        KsScene ksSceneBuild = new KsScene.Builder(KsInitManager.getKSLongValue(this.adsSlotid)).adNum(1).build();
        showLog(this.OooO00o, "mubixSlotId：" + this.adsSlotid);
        KsAdSDK.getLoadManager().loadInterstitialAd(ksSceneBuild, new KsLoadManager.InterstitialAdListener() { // from class: com.ubixnow.network.kuaishou.KsInterstitalAdapter.2
            @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
            public void onError(int i, String str) {
                KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "onError: code" + i + " msg:" + str);
                o000O00 o000o00 = KsInterstitalAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) KsInterstitalAdapter.this.absUbixInfo));
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
            public void onInterstitialAdLoad(List<KsInterstitialAd> list) {
                try {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "onInterstitialAdLoad " + list.size());
                    KsInterstitalAdapter.this.OooO0O0 = list.get(0);
                    KsInterstitalAdapter.this.OooO0O0.getECPM();
                    KsInterstitalAdapter ksInterstitalAdapter2 = KsInterstitalAdapter.this;
                    if (ksInterstitalAdapter2.loadListener != null) {
                        if (ksInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            ksInterstitalAdapter2.showLog(ksInterstitalAdapter2.OooO00o, "price:" + KsInterstitalAdapter.this.OooO0O0.getECPM());
                            KsInterstitalAdapter ksInterstitalAdapter3 = KsInterstitalAdapter.this;
                            ksInterstitalAdapter3.absUbixInfo.setBiddingEcpm(ksInterstitalAdapter3.OooO0O0.getECPM());
                            KsInterstitalAdapter.this.onAdDataLoaded();
                        }
                        KsInterstitalAdapter ksInterstitalAdapter4 = KsInterstitalAdapter.this;
                        ksInterstitalAdapter4.loadListener.onAdCacheSuccess(ksInterstitalAdapter4.absUbixInfo);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
            public void onRequestResult(int i) {
                KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "onRequestResult ");
                KsInterstitalAdapter ksInterstitalAdapter2 = KsInterstitalAdapter.this;
                if (ksInterstitalAdapter2.mBaseAdConfig.OooO00o.OooOO0O != 1) {
                    ksInterstitalAdapter2.onAdDataLoaded();
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
    }

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void loadInterstitalAd(Context context, o0000O o0000o) {
        this.mContext = context;
        this.OooO0OO = o0000o;
        createADInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(this.adsSlotid)) {
            KsInitManager.getInstance().initSDK(context.getApplicationContext(), o0000o, new o000O() { // from class: com.ubixnow.network.kuaishou.KsInterstitalAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = KsInterstitalAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", KsInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) KsInterstitalAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    KsInterstitalAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, KsInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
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

    @Override // com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter
    public void show(Activity activity) {
        OooO00o(activity, new KsVideoPlayConfig.Builder().videoSoundEnable(!this.isMute).build());
    }

    private void OooO00o(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        KsInterstitialAd ksInterstitialAd = this.OooO0O0;
        if (ksInterstitialAd != null) {
            ksInterstitialAd.setAdInteractionListener(new KsInterstitialAd.AdInteractionListener() { // from class: com.ubixnow.network.kuaishou.KsInterstitalAdapter.3
                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onAdClicked() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    String str = ksInterstitalAdapter.OooO00o;
                    StringBuilder sb = new StringBuilder();
                    sb.append("--onAdClicked: ");
                    sb.append(KsInterstitalAdapter.this.eventListener != null);
                    ksInterstitalAdapter.showLog(str, sb.toString());
                    if (KsInterstitalAdapter.this.eventListener != null) {
                        KsInterstitalAdapter.this.eventListener.onAdClick(KsInterstitalAdapter.this.absUbixInfo);
                    }
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onAdClosed() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "--onAdClosed: ");
                    if (KsInterstitalAdapter.this.eventListener != null) {
                        KsInterstitalAdapter.this.eventListener.onAdDismiss(KsInterstitalAdapter.this.absUbixInfo);
                    }
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onAdShow() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    String str = ksInterstitalAdapter.OooO00o;
                    StringBuilder sb = new StringBuilder();
                    sb.append("--onAdShow: ");
                    sb.append(KsInterstitalAdapter.this.eventListener != null);
                    ksInterstitalAdapter.showLog(str, sb.toString());
                    if (KsInterstitalAdapter.this.eventListener != null) {
                        KsInterstitalAdapter.this.eventListener.onAdShow(KsInterstitalAdapter.this.absUbixInfo);
                    }
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onPageDismiss() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "--onPageDismiss: ");
                    if (KsInterstitalAdapter.this.eventListener != null) {
                        KsInterstitalAdapter.this.eventListener.onAdDismiss(KsInterstitalAdapter.this.absUbixInfo);
                    }
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onSkippedAd() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "--onSkippedAd: ");
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onVideoPlayEnd() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "--onVideoPlayEnd: ");
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onVideoPlayError(int i, int i2) {
                    if (KsInterstitalAdapter.this.eventListener != null) {
                        KsInterstitalAdapter.this.eventListener.onShowError(new ErrorInfo(i + "", i2 + "").setInfo((Object) KsInterstitalAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                public void onVideoPlayStart() {
                    KsInterstitalAdapter ksInterstitalAdapter = KsInterstitalAdapter.this;
                    ksInterstitalAdapter.showLog(ksInterstitalAdapter.OooO00o, "--onVideoPlayStart: ");
                }
            });
            this.OooO0O0.showInterstitialAd(activity, ksVideoPlayConfig);
        }
    }
}
