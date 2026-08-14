package com.ubixnow.network.qumeng;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.network.qumeng.QmBiddingUtils;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class QmRewardAdapter extends UMNCustomRewardAdapter {
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private IMultiAdObject OooO0O0;

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            showLog(this.OooO00o, "destory");
            IMultiAdObject iMultiAdObject = this.OooO0O0;
            if (iMultiAdObject != null) {
                iMultiAdObject.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void loadAd() {
        showLog(this.OooO00o, "start_loadAd");
        AdRequestParam adRequestParamBuild = new AdRequestParam.Builder().adslotID(this.adsSlotid).adType(4).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: com.ubixnow.network.qumeng.QmRewardAdapter.2
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "onADLoaded");
                QmRewardAdapter qmRewardAdapter2 = QmRewardAdapter.this;
                if (qmRewardAdapter2.loadListener != null) {
                    if (iMultiAdObject != null) {
                        qmRewardAdapter2.OooO0O0 = iMultiAdObject;
                        if (QmRewardAdapter.this.OooO0O0.getImageUrls() != null && QmRewardAdapter.this.OooO0O0.getImageUrls().size() > 0) {
                            QmRewardAdapter qmRewardAdapter3 = QmRewardAdapter.this;
                            qmRewardAdapter3.absUbixInfo.feedbackImgUrl = qmRewardAdapter3.OooO0O0.getImageUrls().get(0);
                        }
                        QmRewardAdapter qmRewardAdapter4 = QmRewardAdapter.this;
                        if (qmRewardAdapter4.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                            qmRewardAdapter4.showLog(qmRewardAdapter4.OooO00o, "price:" + QmRewardAdapter.this.OooO0O0.getECPM());
                            QmRewardAdapter qmRewardAdapter5 = QmRewardAdapter.this;
                            qmRewardAdapter5.absUbixInfo.setBiddingEcpm(qmRewardAdapter5.OooO0O0.getECPM());
                        }
                    } else {
                        qmRewardAdapter2.absUbixInfo.checkMaterialStatus = 7;
                    }
                    QmRewardAdapter qmRewardAdapter6 = QmRewardAdapter.this;
                    qmRewardAdapter6.loadListener.onAdCacheSuccess(qmRewardAdapter6.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "onError msg:" + str);
                o000O00 o000o00 = QmRewardAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, BiddingConst.ADN_ID.OTHER, str).setInfo((Object) QmRewardAdapter.this.absUbixInfo));
                }
            }
        }).build();
        IMultiAdRequest iMultiAdRequestCreateAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (iMultiAdRequestCreateAdRequest != null) {
            iMultiAdRequestCreateAdRequest.invokeADV(adRequestParamBuild);
        }
    }

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void loadRewardAd(Context context, o0000O o0000o) {
        createADInfo(o0000o);
        QmInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.qumeng.QmRewardAdapter.1
            @Override // com.ubixnow.ooooo.o000O
            public void onError(Throwable th) {
                o000O00 o000o00 = QmRewardAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(QmInitManager.getErrorInfo(th.getMessage()).setInfo((Object) QmRewardAdapter.this.absUbixInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O
            public void onSuccess() {
                QmRewardAdapter.this.loadAd();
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

    @Override // com.ubixnow.adtype.reward.custom.UMNCustomRewardAdapter
    public void show(Activity activity) {
        showLog(this.OooO00o, "show ");
        this.OooO0O0.showRewardVideo(activity, new AdRequestParam.ADRewardVideoListener() { // from class: com.ubixnow.network.qumeng.QmRewardAdapter.3
            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onAdClick(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onAdClick: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onAdClick(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onAdClose(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onAdDismiss: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onAdDismiss(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onAdShow(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onVideoPlayStart: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onAdShow(QmRewardAdapter.this.absUbixInfo);
                    QmRewardAdapter.this.eventListener.onVideoPlayStart(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onReward(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onRewardVerify: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onRewardVerify(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onSkippedVideo(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onSkippedVideo: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onVideoSkip(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onVideoComplete(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onVideoPlayComplete: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onVideoPlayComplete(QmRewardAdapter.this.absUbixInfo);
                }
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADRewardVideoListener
            public void onVideoError(Bundle bundle) {
                QmRewardAdapter qmRewardAdapter = QmRewardAdapter.this;
                qmRewardAdapter.showLog(qmRewardAdapter.OooO00o, "--onShowError: ");
                if (QmRewardAdapter.this.eventListener != null) {
                    QmRewardAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_videoshow_error_msg, BiddingConst.ADN_ID.OTHER, "").setInfo((Object) QmRewardAdapter.this.absUbixInfo));
                }
            }
        });
    }
}
