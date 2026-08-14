package com.ubixnow.network.csj;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.splash.api.UMNSplashParams;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.api.UMNAdConstant;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class CsjSplashAdapter extends UMNCustomSplashAdapter {
    private View OooO0O0;
    private int OooO0OO;
    private int OooO0Oo;
    private CSJSplashAd OooO0o;
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private boolean OooO0o0 = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        OooO00o();
        showLog(this.OooO00o, "width:" + this.OooO0OO + "height:" + this.OooO0Oo);
        TTAdSdk.getAdManager().createAdNative(context).loadSplashAd(new AdSlot.Builder().setCodeId(this.mBaseAdConfig.OooO00o.OooO0o0).setImageAcceptedSize(o0OO000o.OooO00o(this.OooO0OO), o0OO000o.OooO00o(this.OooO0Oo)).build(), new TTAdNative.CSJSplashAdListener() { // from class: com.ubixnow.network.csj.CsjSplashAdapter.2
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadFail(CSJAdError cSJAdError) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashLoadFail:code:" + cSJAdError.getCode() + "  msg:" + cSJAdError.getMsg());
                CsjSplashAdapter csjSplashAdapter2 = CsjSplashAdapter.this;
                StringBuilder sb = new StringBuilder();
                sb.append(cSJAdError.getCode());
                sb.append("");
                csjSplashAdapter2.onAdDataLoadFailed(sb.toString(), cSJAdError.getMsg());
            }

            public void onSplashLoadSuccess() {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashLoadSuccess");
                CsjSplashAdapter.this.onAdDataLoaded();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderFail(CSJSplashAd cSJSplashAd, CSJAdError cSJAdError) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashRenderFail:code:" + cSJAdError.getCode() + "  msg:" + cSJAdError.getMsg());
                CsjSplashAdapter.this.onRenderFail(cSJAdError.getCode(), cSJAdError.getMsg());
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderSuccess(CSJSplashAd cSJSplashAd) {
                o000O00 o000o00;
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashRenderSuccess");
                CsjSplashAdapter.this.OooO0o = cSJSplashAd;
                if (cSJSplashAd == null && (o000o00 = CsjSplashAdapter.this.loadListener) != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, oO00o00.ubix_timeout, "请求超时").setInfo((Object) CsjSplashAdapter.this.splashInfo));
                    return;
                }
                try {
                    CsjSplashAdapter csjSplashAdapter2 = CsjSplashAdapter.this;
                    if (csjSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        csjSplashAdapter2.splashInfo.csjPriceMethod = "1";
                        int integerValue = CsjSplashAdapter.this.getIntegerValue(cSJSplashAd.getMediationManager().getBestEcpm().getEcpm());
                        CsjSplashAdapter csjSplashAdapter3 = CsjSplashAdapter.this;
                        csjSplashAdapter3.showLog(csjSplashAdapter3.OooO00o, "price:" + integerValue);
                        if (integerValue <= 0) {
                            integerValue = (int) CsjUtils.getBestPriceInCacheNew(cSJSplashAd, CsjSplashAdapter.this.splashInfo);
                            CsjSplashAdapter csjSplashAdapter4 = CsjSplashAdapter.this;
                            csjSplashAdapter4.showLog(csjSplashAdapter4.OooO00o, "price1:" + integerValue);
                        }
                        CsjSplashAdapter.this.splashInfo.setBiddingEcpm(integerValue);
                    }
                    CsjSplashAdapter csjSplashAdapter5 = CsjSplashAdapter.this;
                    o000O00 o000o002 = csjSplashAdapter5.loadListener;
                    if (o000o002 != null) {
                        o000o002.onAdCacheSuccess(csjSplashAdapter5.splashInfo);
                    }
                    CsjSplashAdapter.this.OooO00o(cSJSplashAd);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadSuccess(CSJSplashAd cSJSplashAd) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashLoadSuccess1");
                CsjSplashAdapter csjSplashAdapter2 = CsjSplashAdapter.this;
                if (csjSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    csjSplashAdapter2.splashInfo.csjPriceMethod = "1";
                    int integerValue = CsjSplashAdapter.this.getIntegerValue(cSJSplashAd.getMediationManager().getBestEcpm().getEcpm());
                    CsjSplashAdapter csjSplashAdapter3 = CsjSplashAdapter.this;
                    csjSplashAdapter3.showLog(csjSplashAdapter3.OooO00o, "price:" + integerValue);
                    if (integerValue <= 0) {
                        integerValue = (int) CsjUtils.getBestPriceInCacheNew(cSJSplashAd, CsjSplashAdapter.this.splashInfo);
                        CsjSplashAdapter csjSplashAdapter4 = CsjSplashAdapter.this;
                        csjSplashAdapter4.showLog(csjSplashAdapter4.OooO00o, "price1:" + integerValue);
                    }
                    CsjSplashAdapter.this.splashInfo.setBiddingEcpm(integerValue);
                }
                CsjSplashAdapter.this.onAdDataLoaded();
            }
        }, 5000);
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            CSJSplashAd cSJSplashAd = this.OooO0o;
            if (cSJSplashAd == null || cSJSplashAd.getMediationManager() == null) {
                return;
            }
            this.OooO0o.getMediationManager().destroy();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            CsjInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.csj.CsjSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                    csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "init error：" + th.getMessage());
                    o000O00 o000o00 = CsjSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", CsjInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) CsjSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    try {
                        CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                        csjSplashAdapter.OooO0o0 = o000O0o.OooO00o(csjSplashAdapter.mBaseAdConfig.OooO00o.OooOOO0);
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                    CsjSplashAdapter csjSplashAdapter2 = CsjSplashAdapter.this;
                    csjSplashAdapter2.showLog(csjSplashAdapter2.OooO00o, "--------loadAd:isSplashPlus " + CsjSplashAdapter.this.OooO0o0 + TextNode.PADDING_TEXT + CsjSplashAdapter.this.adsSlotid);
                    CsjSplashAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, CsjInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        this.OooO0O0 = this.OooO0o.getSplashView();
        showLog(this.OooO00o, "---prepare show");
        View view = this.OooO0O0;
        if (view == null || viewGroup == null) {
            return;
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    private void OooO00o() {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNSplashParams) {
            UMNSplashParams uMNSplashParams = (UMNSplashParams) baseDevConfig;
            this.OooO0OO = uMNSplashParams.width;
            this.OooO0Oo = uMNSplashParams.height;
            Map<String, Object> map = uMNSplashParams.map;
            if (map != null) {
                try {
                    if (map.containsKey(UMNAdConstant.PangleConstant.PANGLE_WIDTH)) {
                        this.OooO0OO = Integer.parseInt(uMNSplashParams.map.get(UMNAdConstant.PangleConstant.PANGLE_WIDTH).toString());
                        this.OooO0Oo = Integer.parseInt(uMNSplashParams.map.get(UMNAdConstant.PangleConstant.PANGLE_HEIGHT).toString());
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(CSJSplashAd cSJSplashAd) {
        cSJSplashAd.setSplashAdListener(new CSJSplashAd.SplashAdListener() { // from class: com.ubixnow.network.csj.CsjSplashAdapter.3
            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClick(CSJSplashAd cSJSplashAd2) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onSplashAdClick");
                if (CsjSplashAdapter.this.eventListener != null) {
                    CsjSplashAdapter.this.eventListener.onAdClick(CsjSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClose(CSJSplashAd cSJSplashAd2, int i) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onAdDismiss");
                if (CsjSplashAdapter.this.eventListener != null) {
                    CsjSplashAdapter.this.eventListener.onAdDismiss(CsjSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdShow(CSJSplashAd cSJSplashAd2) {
                CsjSplashAdapter csjSplashAdapter = CsjSplashAdapter.this;
                csjSplashAdapter.showLog(csjSplashAdapter.OooO00o, "onADExposure");
                if (CsjSplashAdapter.this.eventListener != null) {
                    CsjSplashAdapter.this.eventListener.onAdShow(CsjSplashAdapter.this.splashInfo);
                }
            }
        });
    }
}
