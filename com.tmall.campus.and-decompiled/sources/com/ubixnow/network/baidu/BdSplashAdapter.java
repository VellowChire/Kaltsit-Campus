package com.ubixnow.network.baidu;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o00000OO;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class BdSplashAdapter extends UMNCustomSplashAdapter {
    private final String OooO00o = this.customTag + BdSplashAdapter.class.getSimpleName();
    private SplashAd OooO0O0;
    private boolean OooO0OO;
    private long OooO0Oo;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        showLog(this.OooO00o, "start loadAd");
        SplashInteractionListener splashInteractionListener = new SplashInteractionListener() { // from class: com.ubixnow.network.baidu.BdSplashAdapter.2
            @Override // com.baidu.mobads.sdk.api.SplashAdListener
            public void onADLoaded() {
                BdSplashAdapter.this.OooO0OO = true;
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                if (bdSplashAdapter.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    try {
                        bdSplashAdapter.OooO0Oo = bdSplashAdapter.getIntegerValue(bdSplashAdapter.OooO0O0.getECPMLevel());
                        BdSplashAdapter bdSplashAdapter2 = BdSplashAdapter.this;
                        bdSplashAdapter2.showLog(bdSplashAdapter2.OooO00o, "price:" + BdSplashAdapter.this.OooO0Oo);
                        BdSplashAdapter bdSplashAdapter3 = BdSplashAdapter.this;
                        bdSplashAdapter3.splashInfo.setBiddingEcpm((int) bdSplashAdapter3.OooO0Oo);
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                }
                BdSplashAdapter.this.onAdDataLoaded();
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdCacheFailed() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdCacheFailed");
                BdSplashAdapter bdSplashAdapter2 = BdSplashAdapter.this;
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                bdSplashAdapter2.onRenderFail(Integer.parseInt(oooO00o.OooO00o()), oooO00o.OooO0O0());
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdCacheSuccess() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdCacheSuccess " + BdSplashAdapter.this.isValid());
                BdSplashAdapter bdSplashAdapter2 = BdSplashAdapter.this;
                if (bdSplashAdapter2.loadListener != null) {
                    if (!bdSplashAdapter2.isValid()) {
                        BdSplashAdapter.this.splashInfo.checkMaterialStatus = 5;
                    }
                    BdSplashAdapter bdSplashAdapter3 = BdSplashAdapter.this;
                    if (bdSplashAdapter3.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        try {
                            bdSplashAdapter3.OooO0Oo = bdSplashAdapter3.getIntegerValue(bdSplashAdapter3.OooO0O0.getECPMLevel());
                            BdSplashAdapter bdSplashAdapter4 = BdSplashAdapter.this;
                            bdSplashAdapter4.showLog(bdSplashAdapter4.OooO00o, "price:" + BdSplashAdapter.this.OooO0Oo);
                            BdSplashAdapter bdSplashAdapter5 = BdSplashAdapter.this;
                            bdSplashAdapter5.splashInfo.setBiddingEcpm((int) bdSplashAdapter5.OooO0Oo);
                        } catch (Exception e) {
                            oO00o00O.OooO00o(e);
                        }
                    }
                    BdSplashAdapter bdSplashAdapter6 = BdSplashAdapter.this;
                    bdSplashAdapter6.loadListener.onAdCacheSuccess(bdSplashAdapter6.splashInfo);
                }
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdClick() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, IAdInterListener.AdCommandType.AD_CLICK);
                if (BdSplashAdapter.this.eventListener != null) {
                    BdSplashAdapter.this.eventListener.onAdClick(BdSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdDismissed() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdDismissed");
                if (BdSplashAdapter.this.eventListener != null) {
                    BdSplashAdapter.this.eventListener.onAdDismiss(BdSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdExposed() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdExposed");
                if (o0OO000o.OooO00o(BdInitManager.getInstance().getVersion(), "9.35") < 0 || BdSplashAdapter.this.eventListener == null) {
                    return;
                }
                BdSplashAdapter.this.eventListener.onAdShow(BdSplashAdapter.this.splashInfo);
            }

            @Override // com.baidu.mobads.sdk.api.SplashAdListener
            public void onAdFailed(String str) {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdFailed: " + str);
                BdSplashAdapter bdSplashAdapter2 = BdSplashAdapter.this;
                if (bdSplashAdapter2.loadListener != null) {
                    if (!bdSplashAdapter2.OooO0OO) {
                        BdSplashAdapter.this.onAdDataLoadFailed(oO00o00.OooO00o.DATA_FAIL.OooO00o(), str);
                    } else if (BdSplashAdapter.this.eventListener != null) {
                        BdSplashAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, oO00o00.ubix_show_error, str).setInfo((Object) BdSplashAdapter.this.splashInfo));
                    }
                }
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdPresent() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdPresent");
                if (o0OO000o.OooO00o(BdInitManager.getInstance().getVersion(), "9.35") >= 0 || BdSplashAdapter.this.eventListener == null) {
                    return;
                }
                BdSplashAdapter.this.eventListener.onAdShow(BdSplashAdapter.this.splashInfo);
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdSkip() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onAdSkip");
                if (BdSplashAdapter.this.eventListener != null) {
                    BdSplashAdapter bdSplashAdapter2 = BdSplashAdapter.this;
                    bdSplashAdapter2.splashInfo.OooO00o = true;
                    bdSplashAdapter2.eventListener.onAdDismiss(BdSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onLpClosed() {
                BdSplashAdapter bdSplashAdapter = BdSplashAdapter.this;
                bdSplashAdapter.showLog(bdSplashAdapter.OooO00o, "onLpClosed");
            }
        };
        try {
            SplashAd splashAd = new SplashAd(context, this.mBaseAdConfig.OooO00o.OooO0o0, new RequestParameters.Builder().addExtra(SplashAd.KEY_POPDIALOG_DOWNLOAD, "true").build(), splashInteractionListener);
            this.OooO0O0 = splashAd;
            splashAd.setAppSid(this.mBaseAdConfig.OooO00o.OooO0Oo);
            o0000O o0000o = this.mBaseAdConfig;
            if (o0000o.OooO00o.OooOO0O == 1) {
                this.OooO0O0.setBidFloor((int) o0000o.OooO);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        this.OooO0O0.load();
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        oO00o00O.OooO0OO(this.OooO00o, "destory");
        SplashAd splashAd = this.OooO0O0;
        if (splashAd != null) {
            splashAd.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        if (this.OooO0O0 == null) {
            oO00o00O.OooO0OO(this.OooO00o, "mSplashAd == null ");
            return false;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0OO(this.OooO00o, "---isValid " + this.OooO0O0.isReady());
        }
        return this.OooO0O0.isReady();
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            BdInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.baidu.BdSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    oO00o00O.OooO0OO(BdSplashAdapter.this.OooO00o, "initSDK error");
                    o000O00 o000o00 = BdSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", BdInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) BdSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    oO00o00O.OooO0OO(BdSplashAdapter.this.OooO00o, "initSDK success");
                    BdSplashAdapter.this.loadAd(BaseUtils.getContext());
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

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        String str = this.OooO00o;
        StringBuilder sb = new StringBuilder();
        sb.append("prepare showgroup != null:");
        sb.append(viewGroup != null);
        sb.append(" mSplashAd.isReady():");
        sb.append(this.OooO0O0.isReady());
        sb.append(" checkReady:");
        sb.append(isValid());
        showLog(str, sb.toString());
        if (this.OooO0O0 != null && viewGroup != null && isValid()) {
            showLog(this.OooO00o, "show");
            this.OooO0O0.show(viewGroup);
            return;
        }
        showLog(this.OooO00o, "showError mSplashAd != null && group != null");
        o00000OO o00000oo = this.eventListener;
        if (o00000oo != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("展示失败 group:");
            sb2.append(viewGroup == null);
            o00000oo.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, oO00o00.ubix_show_error, sb2.toString()).setInfo((Object) this.splashInfo));
        }
    }
}
