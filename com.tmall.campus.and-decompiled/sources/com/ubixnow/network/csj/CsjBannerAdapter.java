package com.ubixnow.network.csj;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.banner.api.UMNBannerParams;
import com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter;
import com.ubixnow.core.api.UMNAdConstant;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class CsjBannerAdapter extends UMNCustomBannerAdapter {
    private final String OooO00o = this.customTag + CsjInitManager.getInstance().getName();
    private WeakReference<Context> OooO0O0;
    private int OooO0OO;
    private int OooO0Oo;
    private View OooO0o;
    private TTNativeExpressAd OooO0o0;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        this.absUbixInfo.bannerAdapterHashCode = hashCode();
        OooO00o();
        showLog(this.OooO00o, "--------loadAd width: " + this.OooO0OO + TextNode.PADDING_TEXT + oO00Oo00.OooO0o0(this.OooO0O0.get()));
        TTAdSdk.getAdManager().createAdNative(this.OooO0O0.get()).loadBannerExpressAd(new AdSlot.Builder().setCodeId(this.mBaseAdConfig.OooO00o.OooO0o0).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize((float) this.OooO0OO, (float) this.OooO0Oo).build(), new TTAdNative.NativeExpressAdListener() { // from class: com.ubixnow.network.csj.CsjBannerAdapter.2
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onError(int i, String str) {
                CsjBannerAdapter csjBannerAdapter = CsjBannerAdapter.this;
                csjBannerAdapter.showLog(csjBannerAdapter.OooO00o, "onError code:" + i + " msg:" + str);
                o000O00 o000o00 = CsjBannerAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, i + "", str).setInfo((Object) CsjBannerAdapter.this.absUbixInfo));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
            public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
                CsjBannerAdapter csjBannerAdapter = CsjBannerAdapter.this;
                csjBannerAdapter.showLog(csjBannerAdapter.OooO00o, "onNativeExpressAdLoad");
                if (list == null || list.size() <= 0) {
                    o000O00 o000o00 = CsjBannerAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg).setInfo((Object) CsjBannerAdapter.this.absUbixInfo));
                        CsjBannerAdapter csjBannerAdapter2 = CsjBannerAdapter.this;
                        csjBannerAdapter2.showLog(csjBannerAdapter2.OooO00o, "onNoAdError");
                        return;
                    }
                    return;
                }
                CsjBannerAdapter.this.OooO0o0 = list.get(0);
                CsjBannerAdapter csjBannerAdapter3 = CsjBannerAdapter.this;
                if (csjBannerAdapter3.bannerRefreshTime != 0) {
                    csjBannerAdapter3.OooO0o0.setSlideIntervalTime(CsjBannerAdapter.this.bannerRefreshTime);
                }
                try {
                    CsjBannerAdapter csjBannerAdapter4 = CsjBannerAdapter.this;
                    if (csjBannerAdapter4.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        csjBannerAdapter4.absUbixInfo.csjPriceMethod = "1";
                        int integerValue = CsjBannerAdapter.this.getIntegerValue(list.get(0).getMediationManager().getBestEcpm().getEcpm());
                        CsjBannerAdapter csjBannerAdapter5 = CsjBannerAdapter.this;
                        csjBannerAdapter5.showLog(csjBannerAdapter5.OooO00o, "price:" + integerValue);
                        if (integerValue <= 0) {
                            integerValue = (int) CsjUtils.getBestPriceInCacheNew(CsjBannerAdapter.this.OooO0o0, CsjBannerAdapter.this.absUbixInfo);
                            CsjBannerAdapter csjBannerAdapter6 = CsjBannerAdapter.this;
                            csjBannerAdapter6.showLog(csjBannerAdapter6.OooO00o, "price1:" + integerValue);
                        }
                        CsjBannerAdapter.this.absUbixInfo.setBiddingEcpm(integerValue);
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
                CsjBannerAdapter csjBannerAdapter7 = CsjBannerAdapter.this;
                o000O00 o000o002 = csjBannerAdapter7.loadListener;
                if (o000o002 != null) {
                    o000o002.onAdDataLoaded(csjBannerAdapter7.absUbixInfo);
                }
                CsjBannerAdapter csjBannerAdapter8 = CsjBannerAdapter.this;
                csjBannerAdapter8.OooO0o = csjBannerAdapter8.OooO0o0.getExpressAdView();
                if (CsjBannerAdapter.this.OooO0O0.get() != null && (CsjBannerAdapter.this.OooO0O0.get() instanceof Activity)) {
                    CsjBannerAdapter.this.OooO0o0.setDislikeCallback((Activity) CsjBannerAdapter.this.OooO0O0.get(), new TTAdDislike.DislikeInteractionCallback() { // from class: com.ubixnow.network.csj.CsjBannerAdapter.2.1
                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onCancel() {
                            CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                            csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, "onCancel");
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onSelected(int i, String str, boolean z) {
                            CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                            csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, "onADClosed");
                            if (CsjBannerAdapter.this.eventListener != null) {
                                CsjBannerAdapter.this.eventListener.onAdDismiss(CsjBannerAdapter.this.absUbixInfo);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
                        public void onShow() {
                            CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                            csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, MessageID.onShow);
                        }
                    });
                }
                CsjBannerAdapter.this.OooO0o0.setExpressInteractionListener(new TTNativeExpressAd.ExpressAdInteractionListener() { // from class: com.ubixnow.network.csj.CsjBannerAdapter.2.2
                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onAdClicked(View view, int i) {
                        CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                        csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, IAdInterListener.AdCommandType.AD_CLICK);
                        if (CsjBannerAdapter.this.eventListener != null) {
                            CsjBannerAdapter.this.eventListener.onAdClick(CsjBannerAdapter.this.absUbixInfo);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onAdShow(View view, int i) {
                        CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                        csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, "onAdShow");
                        if (CsjBannerAdapter.this.eventListener != null) {
                            CsjBannerAdapter.this.eventListener.onAdShow(CsjBannerAdapter.this.absUbixInfo);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onRenderFail(View view, String str, int i) {
                        CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                        csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, "onRenderFail:聚合不支持:错误信息:" + str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
                    public void onRenderSuccess(View view, float f, float f2) {
                        CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                        csjBannerAdapter9.showLog(csjBannerAdapter9.OooO00o, "onRenderSuccess:聚合不支持");
                    }
                });
                if (CsjBannerAdapter.this.isValid()) {
                    CsjBannerAdapter csjBannerAdapter9 = CsjBannerAdapter.this;
                    o000O00 o000o003 = csjBannerAdapter9.loadListener;
                    if (o000o003 != null) {
                        o000o003.onAdCacheSuccess(csjBannerAdapter9.absUbixInfo);
                        CsjBannerAdapter csjBannerAdapter10 = CsjBannerAdapter.this;
                        csjBannerAdapter10.showLog(csjBannerAdapter10.OooO00o, "onAdCacheSuccess");
                        return;
                    }
                    return;
                }
                CsjBannerAdapter csjBannerAdapter11 = CsjBannerAdapter.this;
                if (csjBannerAdapter11.loadListener != null) {
                    oO00o00.OooO00o oooO00o = oO00o00.OooO00o.RENDER_FAIL;
                    csjBannerAdapter11.renderFail(oooO00o.OooO00o(), oooO00o.OooO0O0());
                    CsjBannerAdapter csjBannerAdapter12 = CsjBannerAdapter.this;
                    csjBannerAdapter12.showLog(csjBannerAdapter12.OooO00o, "renderFail" + CsjBannerAdapter.this.isValid());
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        TTNativeExpressAd tTNativeExpressAd = this.OooO0o0;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public View getView() {
        return this.OooO0o;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        return (this.OooO0o0 == null || this.OooO0o == null) ? false : true;
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public void loadBannerAd(Context context, o0000O o0000o) {
        createADInfo(o0000o);
        int bannerRefreshTime = parseBannerRefreshTime(o0000o.OooO00o.OooOOO0);
        this.bannerRefreshTime = bannerRefreshTime;
        if (bannerRefreshTime <= -1) {
            this.bannerRefreshTime = 0;
        }
        this.OooO0O0 = new WeakReference<>(context);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            CsjInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.csj.CsjBannerAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = CsjBannerAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", CsjInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) CsjBannerAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    CsjBannerAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, CsjInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter, com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public void show(ViewGroup viewGroup) {
        showLog(this.OooO00o, "prepare show");
        if (viewGroup == null || this.OooO0o == null) {
            return;
        }
        showLog(this.OooO00o, "show");
        viewGroup.addView(this.OooO0o, new ViewGroup.LayoutParams(-1, -1));
    }

    private void OooO00o() {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNBannerParams) {
            UMNBannerParams uMNBannerParams = (UMNBannerParams) baseDevConfig;
            this.OooO0OO = uMNBannerParams.width;
            this.OooO0Oo = uMNBannerParams.height;
            Map<String, Object> map = uMNBannerParams.map;
            if (map != null) {
                try {
                    if (map.containsKey(UMNAdConstant.PangleConstant.PANGLE_WIDTH)) {
                        this.OooO0OO = Integer.parseInt(uMNBannerParams.map.get(UMNAdConstant.PangleConstant.PANGLE_WIDTH).toString());
                        this.OooO0Oo = Integer.parseInt(uMNBannerParams.map.get(UMNAdConstant.PangleConstant.PANGLE_HEIGHT).toString());
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        }
    }
}
