package com.ubixnow.network.qumeng;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.network.qumeng.QmBiddingUtils;
import com.ubixnow.ooooo.o00000OO;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;

/* JADX INFO: loaded from: classes8.dex */
public class QmSplashAdapter extends UMNCustomSplashAdapter {
    private final String OooO00o = this.customTag + QmInitManager.getInstance().getName();
    private IMultiAdObject OooO0O0;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        showLog(this.OooO00o, "start_loadAd，默认超时5s");
        Bundle bundle = new Bundle();
        bundle.putInt("countdown_time", 5);
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.mBaseAdConfig.OooO00o.OooO0o0).adType(6).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: com.ubixnow.network.qumeng.QmSplashAdapter.2
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onADLoaded ");
                QmSplashAdapter qmSplashAdapter2 = QmSplashAdapter.this;
                if (qmSplashAdapter2.loadListener != null) {
                    if (iMultiAdObject != null) {
                        qmSplashAdapter2.OooO0O0 = iMultiAdObject;
                        if (iMultiAdObject.getImageUrls() != null && iMultiAdObject.getImageUrls().size() > 0) {
                            QmSplashAdapter.this.splashInfo.feedbackImgUrl = iMultiAdObject.getImageUrls().get(0);
                        }
                        QmSplashAdapter qmSplashAdapter3 = QmSplashAdapter.this;
                        if (qmSplashAdapter3.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            qmSplashAdapter3.showLog(qmSplashAdapter3.OooO00o, "price:" + iMultiAdObject.getECPM());
                            QmSplashAdapter.this.splashInfo.setBiddingEcpm(iMultiAdObject.getECPM());
                        }
                    } else {
                        qmSplashAdapter2.splashInfo.checkMaterialStatus = 7;
                    }
                    QmSplashAdapter qmSplashAdapter4 = QmSplashAdapter.this;
                    qmSplashAdapter4.loadListener.onAdCacheSuccess(qmSplashAdapter4.splashInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str) {
                QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onError: code msg:" + str);
                o000O00 o000o00 = QmSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, str).setInfo((Object) QmSplashAdapter.this.splashInfo));
                }
            }
        }).extraBundle(bundle).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        if (oO00o00O.OooO00o) {
            showLog(this.OooO00o, "destory");
        }
        try {
            IMultiAdObject iMultiAdObject = this.OooO0O0;
            if (iMultiAdObject != null) {
                iMultiAdObject.destroy();
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        QmInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.qumeng.QmSplashAdapter.1
            @Override // com.ubixnow.ooooo.o000O
            public void onError(Throwable th) {
                o000O00 o000o00 = QmSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(QmInitManager.getErrorInfo(th.getMessage()).setInfo((Object) QmSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O
            public void onSuccess() {
                QmSplashAdapter.this.loadAd(context);
            }
        });
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0O0 != null) {
                QmBiddingUtils.QmBiddingFeedbackBean failInfo = QmBiddingUtils.getFailInfo(o00o00);
                this.OooO0O0.lossNotice(failInfo.OooO00o, failInfo.OooO0O0, failInfo.OooO0OO);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:胜出者价格:" + failInfo.OooO00o + "  竞价失败原因:" + failInfo.OooO0O0 + "  胜出者:" + failInfo.OooO0OO);
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            IMultiAdObject iMultiAdObject = this.OooO0O0;
            if (iMultiAdObject != null) {
                iMultiAdObject.winNotice(QmBiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + QmBiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        showLog(this.OooO00o, "prepare show");
        if (this.OooO0O0 != null && viewGroup != null) {
            showLog(this.OooO00o, "show");
            this.OooO0O0.showSplashView(viewGroup, new IMultiAdObject.SplashEventListener() { // from class: com.ubixnow.network.qumeng.QmSplashAdapter.3
                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObClicked() {
                    QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                    qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onAdClicked");
                    if (QmSplashAdapter.this.eventListener != null) {
                        QmSplashAdapter.this.eventListener.onAdClick(QmSplashAdapter.this.splashInfo);
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObShow() {
                    QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                    qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onObShow");
                    if (QmSplashAdapter.this.eventListener != null) {
                        QmSplashAdapter.this.eventListener.onAdShow(QmSplashAdapter.this.splashInfo);
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObSkip() {
                    QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                    qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onObSkip");
                    if (QmSplashAdapter.this.eventListener != null) {
                        QmSplashAdapter qmSplashAdapter2 = QmSplashAdapter.this;
                        qmSplashAdapter2.splashInfo.OooO00o = true;
                        qmSplashAdapter2.eventListener.onAdDismiss(QmSplashAdapter.this.splashInfo);
                    }
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.SplashEventListener
                public void onObTimeOver() {
                    QmSplashAdapter qmSplashAdapter = QmSplashAdapter.this;
                    qmSplashAdapter.showLog(qmSplashAdapter.OooO00o, "onObTimeOver");
                    if (QmSplashAdapter.this.eventListener != null) {
                        QmSplashAdapter qmSplashAdapter2 = QmSplashAdapter.this;
                        qmSplashAdapter2.splashInfo.OooO00o = false;
                        qmSplashAdapter2.eventListener.onAdDismiss(QmSplashAdapter.this.splashInfo);
                    }
                }
            });
            return;
        }
        showLog(this.OooO00o, "showError");
        o00000OO o00000oo = this.eventListener;
        if (o00000oo != null) {
            o00000oo.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg).setInfo((Object) this.splashInfo));
        }
    }
}
