package com.ubixnow.network.csj;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationExpressRenderListener;
import com.p1574uc.webview.export.media.MessageID;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CsjNativeExpressAd extends UMNCustomNativeAd {
    private final String OooO00o = "-----" + CsjNativeExpressAd.class.getSimpleName();
    public TTAdNative OooO0O0;
    public TTFeedAd OooO0OO;
    public AdSlot OooO0Oo;
    private o0OoOo0 OooO0o;
    private WeakReference<Context> OooO0o0;
    public Activity OooO0oO;

    public CsjNativeExpressAd(Context context, UMNNativeParams uMNNativeParams, String str) {
        this.OooO0o0 = new WeakReference<>(context);
        if (!uMNNativeParams.cacheAd && (context instanceof Activity)) {
            this.OooO0oO = (Activity) context;
        }
        int i = uMNNativeParams.width;
        int iOooO00o = i > 0 ? o0OO000o.OooO00o(i) : -1;
        int i2 = uMNNativeParams.height;
        int iOooO00o2 = i2 > 0 ? o0OO000o.OooO00o(i2) : 0;
        iOooO00o = iOooO00o <= 0 ? 640 : iOooO00o;
        oO00o00O.OooO00o("pangle express height dp:" + iOooO00o2);
        this.OooO0O0 = TTAdSdk.getAdManager().createAdNative(context.getApplicationContext());
        this.OooO0Oo = new AdSlot.Builder().setCodeId(str).setAdCount(1).setExpressViewAcceptedSize((float) iOooO00o, (float) iOooO00o2).build();
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000OO
    public void destroy() {
        super.destroy();
        showLog(this.OooO00o, "destroy");
        TTFeedAd tTFeedAd = this.OooO0OO;
        if (tTFeedAd != null) {
            tTFeedAd.destroy();
        }
        this.OooO0oO = null;
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public View getAdMediaView(Object... objArr) {
        try {
            return this.OooO0OO.getAdView();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
            return null;
        }
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd
    public String getNativeExpressType() {
        TTFeedAd tTFeedAd = this.OooO0OO;
        return tTFeedAd != null ? (tTFeedAd.getImageMode() == 5 || this.OooO0OO.getImageMode() == 15) ? "1" : "0" : "0";
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public boolean isNativeExpress() {
        return true;
    }

    public void loadAd(final o0OoOo0 o0oooo0, final o000O00 o000o00) {
        this.OooO0o = o0oooo0;
        this.loadListener = o000o00;
        this.OooO0O0.loadFeedAd(this.OooO0Oo, new TTAdNative.FeedAdListener() { // from class: com.ubixnow.network.csj.CsjNativeExpressAd.1
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onError(int i, String str) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, " onError " + str);
                o000O00 o000o002 = o000o00;
                if (o000o002 != null) {
                    o000o002.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) o0oooo0));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.FeedAdListener
            public void onFeedAdLoad(List<TTFeedAd> list) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onNativeExpressAdLoad");
                if (list == null || list.size() <= 0) {
                    return;
                }
                CsjNativeExpressAd.this.OooO0OO = list.get(0);
                try {
                    if (o0oooo0.getBaseAdConfig().OooO00o.OooOO0O == 1) {
                        o0oooo0.csjPriceMethod = "1";
                        int integerValue = CsjNativeExpressAd.this.getIntegerValue(list.get(0).getMediationManager().getBestEcpm().getEcpm());
                        CsjNativeExpressAd csjNativeExpressAd2 = CsjNativeExpressAd.this;
                        csjNativeExpressAd2.showLog(csjNativeExpressAd2.OooO00o, "price:" + integerValue);
                        if (integerValue <= 0) {
                            integerValue = (int) CsjUtils.getBestPriceInCacheNew(CsjNativeExpressAd.this.OooO0OO, o0oooo0);
                            CsjNativeExpressAd csjNativeExpressAd3 = CsjNativeExpressAd.this;
                            csjNativeExpressAd3.showLog(csjNativeExpressAd3.OooO00o, "price1:" + integerValue);
                        }
                        o0oooo0.setBiddingEcpm(integerValue);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
                CsjNativeExpressAd csjNativeExpressAd4 = CsjNativeExpressAd.this;
                csjNativeExpressAd4.onAdDataLoaded(csjNativeExpressAd4.OooO0o);
                if (!CsjNativeExpressAd.this.OooO0OO.getMediationManager().isExpress()) {
                    if (o000o00 != null) {
                        CsjNativeExpressAd.this.OooO0o.nativeException = 3;
                        o000o00.onAdCacheSuccess(CsjNativeExpressAd.this.OooO0o);
                        return;
                    }
                    return;
                }
                CsjNativeExpressAd.this.registSelf();
                ArrayList arrayList = new ArrayList();
                arrayList.add(CsjNativeExpressAd.this);
                o0oooo0.OooO00o = arrayList;
                CsjNativeExpressAd.this.OooO0OO.render();
            }
        });
    }

    @Override // com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd, com.ubixnow.ooooo.o000oOoO
    public void regist(ViewGroup viewGroup, UMNNativeExtraInfo uMNNativeExtraInfo) {
        Activity activity;
        showLog(this.OooO00o, "regist");
        if (viewGroup == null || viewGroup.getContext() == null || !(viewGroup.getContext() instanceof Activity)) {
            WeakReference<Context> weakReference = this.OooO0o0;
            if (weakReference == null || weakReference.get() == null || !(this.OooO0o0.get() instanceof Activity)) {
                activity = this.OooO0oO;
                if (activity == null) {
                    activity = null;
                }
            } else {
                activity = (Activity) this.OooO0o0.get();
            }
        } else {
            activity = (Activity) viewGroup.getContext();
        }
        if (activity != null) {
            showLog(this.OooO00o, "setDislikeCallback");
            this.OooO0OO.setDislikeCallback(activity, new TTAdDislike.DislikeInteractionCallback() { // from class: com.ubixnow.network.csj.CsjNativeExpressAd.4
                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onCancel() {
                    CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                    csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onCancel");
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onSelected(int i, String str, boolean z) {
                    CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                    csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "---onSelected-onDislikeClicked");
                    CsjNativeExpressAd.this.notifyAdDislikeClick();
                }

                @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                public void onShow() {
                    CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                    csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, MessageID.onShow);
                }
            });
        }
    }

    public void registSelf() {
        this.OooO0OO.setExpressRenderListener(new MediationExpressRenderListener() { // from class: com.ubixnow.network.csj.CsjNativeExpressAd.2
            @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationExpressRenderListener
            public void onAdClick() {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onAdClicked");
                CsjNativeExpressAd.this.notifyAdClicked();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationExpressRenderListener
            public void onAdShow() {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onAdShow");
                CsjNativeExpressAd.this.notifyAdExposure();
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationExpressRenderListener
            public void onRenderFail(View view, String str, int i) {
                CsjNativeExpressAd.this.onADRenderFail(i + "", str, CsjNativeExpressAd.this.OooO0o);
            }

            @Override // com.bytedance.sdk.openadsdk.TTNativeAd.ExpressRenderListener
            public void onRenderSuccess(View view, float f, float f2, boolean z) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onRenderSuccess");
                if (CsjNativeExpressAd.this.loadListener != null) {
                    CsjNativeExpressAd.this.loadListener.onAdCacheSuccess(CsjNativeExpressAd.this.OooO0o);
                }
            }
        });
        this.OooO0OO.setVideoAdListener(new TTFeedAd.VideoAdListener() { // from class: com.ubixnow.network.csj.CsjNativeExpressAd.3
            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onProgressUpdate(long j, long j2) {
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdComplete(TTFeedAd tTFeedAd) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoAdComplete");
                CsjNativeExpressAd.this.notifyAdVideoEnd();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdContinuePlay(TTFeedAd tTFeedAd) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoAdContinuePlay");
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdPaused(TTFeedAd tTFeedAd) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoAdPaused");
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoAdStartPlay(TTFeedAd tTFeedAd) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoAdStartPlay");
                CsjNativeExpressAd.this.notifyAdVideoStart();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoError(int i, int i2) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoError");
                CsjNativeExpressAd.this.notifyAdVideoError();
            }

            @Override // com.bytedance.sdk.openadsdk.TTFeedAd.VideoAdListener
            public void onVideoLoad(TTFeedAd tTFeedAd) {
                CsjNativeExpressAd csjNativeExpressAd = CsjNativeExpressAd.this;
                csjNativeExpressAd.showLog(csjNativeExpressAd.OooO00o, "onVideoLoad");
            }
        });
    }
}
