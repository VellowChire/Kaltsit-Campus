package com.ubixnow.network.qumeng;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.network.qumeng.QmBiddingUtils;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes8.dex */
public class QmNativeExpressAd extends UMNCustomNativeAd {
    private static final String OooO00o = InternalFrame.f52494ID + QmNativeExpressAd.class.getSimpleName();
    public AdRequestParam OooO0O0;
    public IMultiAdRequest OooO0OO;
    public IMultiAdObject OooO0Oo;
    private WeakReference<Context> OooO0o0;

    public QmNativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str, final o0OoOo0 o0oooo0) {
        this.OooO0o0 = new WeakReference<>(context);
        showLog(OooO00o, "---QmNativeExpressAd: " + str);
        this.OooO0OO = AiClkAdManager.getInstance().createAdRequest();
        this.OooO0O0 = new AdRequestParam.Builder().adslotID(str).adCount(1).adType(3).adLoadListener(new AdRequestParam.ADLoadListener() { // from class: com.ubixnow.network.qumeng.QmNativeExpressAd.1
            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onADLoaded(IMultiAdObject iMultiAdObject) {
                QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---onADLoaded: ");
                ArrayList arrayList = new ArrayList();
                arrayList.add(QmNativeExpressAd.this);
                o0OoOo0 o0oooo02 = o0oooo0;
                o0oooo02.OooO00o = arrayList;
                if (iMultiAdObject != null) {
                    QmNativeExpressAd.this.OooO0Oo = iMultiAdObject;
                    if (o0oooo02.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                        QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "price:" + iMultiAdObject.getECPM());
                        o0oooo0.setBiddingEcpm(iMultiAdObject.getECPM());
                    }
                    if (QmNativeExpressAd.this.OooO0Oo.getImageUrls() != null && QmNativeExpressAd.this.OooO0Oo.getImageUrls().size() > 0) {
                        QmNativeExpressAd qmNativeExpressAd = QmNativeExpressAd.this;
                        qmNativeExpressAd.setMainImageUrl(qmNativeExpressAd.OooO0Oo.getImageUrls().get(0));
                    }
                } else {
                    o0oooo02.checkMaterialStatus = 7;
                }
                QmNativeExpressAd.this.loadListener.onAdCacheSuccess(o0oooo0);
            }

            @Override // com.qumeng.advlib.core.AdRequestParam.ADLoadListener
            public void onAdFailed(String str2) {
                QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---onAdFailed: " + str2);
                if (QmNativeExpressAd.this.loadListener != null) {
                    QmNativeExpressAd.this.loadListener.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, BiddingConst.ADN_ID.OTHER, str2).setInfo((Object) o0oooo0));
                }
            }
        }).build();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        try {
            IMultiAdObject iMultiAdObject = this.OooO0Oo;
            if (iMultiAdObject != null) {
                iMultiAdObject.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getAdMediaView(Object... objArr) {
        FrameLayout frameLayout;
        showLog(OooO00o, "---getAdMediaView: ");
        if (objArr == null || objArr.length <= 0) {
            WeakReference<Context> weakReference = this.OooO0o0;
            frameLayout = (weakReference == null || weakReference.get() == null) ? new FrameLayout(BaseUtils.getContext()) : new FrameLayout(this.OooO0o0.get());
        } else {
            Object obj = objArr[0];
            if ((obj instanceof ViewGroup) && (((ViewGroup) obj).getContext() instanceof Activity)) {
                frameLayout = new FrameLayout(((ViewGroup) objArr[0]).getContext());
            }
        }
        if (objArr != null && objArr.length > 0 && (objArr[0] instanceof ViewGroup)) {
            this.OooO0Oo.bindView(frameLayout, new IMultiAdObject.ADEventListener() { // from class: com.ubixnow.network.qumeng.QmNativeExpressAd.2
                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onADExposed() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---QmNativeExpressAd: onADExposed ");
                    QmNativeExpressAd.this.notifyAdExposure();
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onAdClick() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---QmNativeExpressAd: onAdClick ");
                    QmNativeExpressAd.this.notifyAdClicked();
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.ADEventListener
                public void onAdFailed(String str) {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---QmNativeExpressAd: onAdFailed " + str);
                }
            });
            this.OooO0Oo.setADStateListener(new IMultiAdObject.ADStateListener() { // from class: com.ubixnow.network.qumeng.QmNativeExpressAd.3
                @Override // com.qumeng.advlib.core.IMultiAdObject.ADStateListener
                public void onAdEvent(int i, Bundle bundle) {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "---QmNativeExpressAd: onAdClose " + i);
                    if (i == 2) {
                        QmNativeExpressAd.this.notifyAdDislikeClick();
                    }
                }
            });
            this.OooO0Oo.setOnMediaStateListener(new IMultiAdObject.MediaStateListener() { // from class: com.ubixnow.network.qumeng.QmNativeExpressAd.4
                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoCompleted() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoCompleted");
                    QmNativeExpressAd.this.notifyAdVideoEnd();
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoPause() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoPause");
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoReady() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoReady");
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoResume() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoResume");
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoStart() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoStart");
                    QmNativeExpressAd.this.notifyAdVideoStart();
                }

                @Override // com.qumeng.advlib.core.IMultiAdObject.MediaStateListener
                public void onVideoStop() {
                    QmNativeExpressAd.this.showLog(QmNativeExpressAd.OooO00o, "onVideoStop");
                }
            });
        }
        return frameLayout;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public String getNativeExpressType() {
        IMultiAdObject iMultiAdObject = this.OooO0Oo;
        if (iMultiAdObject == null) {
            return "0";
        }
        int videoDuration = iMultiAdObject.getVideoDuration();
        showLog(OooO00o, "---getNativeExpressType: " + videoDuration);
        return videoDuration > 0 ? "1" : "2";
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public boolean isValid() {
        return true;
    }

    public void loadAd(o000O00 o000o00) {
        AdRequestParam adRequestParam;
        this.loadListener = o000o00;
        String str = OooO00o;
        StringBuilder sb = new StringBuilder();
        sb.append("---QmNativeExpressAd: loadAd ");
        sb.append(this.OooO0OO != null);
        showLog(str, sb.toString());
        IMultiAdRequest iMultiAdRequest = this.OooO0OO;
        if (iMultiAdRequest == null || (adRequestParam = this.OooO0O0) == null) {
            return;
        }
        iMultiAdRequest.invokeADV(adRequestParam);
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyLoss(o00O00 o00o00) {
        try {
            if (this.OooO0Oo != null) {
                QmBiddingUtils.QmBiddingFeedbackBean failInfo = QmBiddingUtils.getFailInfo(o00o00);
                this.OooO0Oo.lossNotice(failInfo.OooO00o, failInfo.OooO0O0, failInfo.OooO0OO);
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(OooO00o, "竞价回传_notifyLoss:胜出者价格:" + failInfo.OooO00o + "  竞价失败原因:" + failInfo.OooO0O0 + "  胜出者:" + failInfo.OooO0OO);
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o000OO
    public void notifyWin(o00O00 o00o00) {
        try {
            IMultiAdObject iMultiAdObject = this.OooO0Oo;
            if (iMultiAdObject != null) {
                iMultiAdObject.winNotice(QmBiddingUtils.getSecondPrice(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(OooO00o, "竞价回传_notifyWin:" + QmBiddingUtils.getSecondPrice(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }
}
