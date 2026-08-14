package com.ubixnow.network.pangle;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.p212d.p214b.C5255e;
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

/* JADX INFO: loaded from: classes8.dex */
public class PangleSplashAdapter extends UMNCustomSplashAdapter {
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
        TTAdSdk.getAdManager().createAdNative(context).loadSplashAd(new AdSlot.Builder().setCodeId(this.mBaseAdConfig.OooO00o.OooO0o0).setImageAcceptedSize(o0OO000o.OooO00o(this.OooO0OO), o0OO000o.OooO00o(this.OooO0Oo)).build(), new TTAdNative.CSJSplashAdListener() { // from class: com.ubixnow.network.pangle.PangleSplashAdapter.2
            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadFail(CSJAdError cSJAdError) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashLoadFail:code:" + cSJAdError.getCode() + "  msg:" + cSJAdError.getMsg());
                PangleSplashAdapter pangleSplashAdapter2 = PangleSplashAdapter.this;
                StringBuilder sb = new StringBuilder();
                sb.append(cSJAdError.getCode());
                sb.append("");
                pangleSplashAdapter2.onAdDataLoadFailed(sb.toString(), cSJAdError.getMsg());
            }

            public void onSplashLoadSuccess() {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashLoadSuccess");
                PangleSplashAdapter.this.onAdDataLoaded();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderFail(CSJSplashAd cSJSplashAd, CSJAdError cSJAdError) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashRenderFail:code:" + cSJAdError.getCode() + "  msg:" + cSJAdError.getMsg());
                PangleSplashAdapter.this.onRenderFail(cSJAdError.getCode(), cSJAdError.getMsg());
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashRenderSuccess(CSJSplashAd cSJSplashAd) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashRenderSuccess");
                PangleSplashAdapter.this.OooO0o = cSJSplashAd;
                PangleSplashAdapter pangleSplashAdapter2 = PangleSplashAdapter.this;
                pangleSplashAdapter2.OooO00o(pangleSplashAdapter2.OooO0o);
                try {
                    PangleSplashAdapter pangleSplashAdapter3 = PangleSplashAdapter.this;
                    pangleSplashAdapter3.OooO0O0 = pangleSplashAdapter3.OooO0o.getSplashView();
                    PangleSplashAdapter pangleSplashAdapter4 = PangleSplashAdapter.this;
                    o000O00 o000o00 = pangleSplashAdapter4.loadListener;
                    if (o000o00 != null) {
                        o000o00.onAdCacheSuccess(pangleSplashAdapter4.splashInfo);
                    }
                    PangleSplashAdapter pangleSplashAdapter5 = PangleSplashAdapter.this;
                    pangleSplashAdapter5.OooO0O0(pangleSplashAdapter5.OooO0o);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.TTAdNative.CSJSplashAdListener
            public void onSplashLoadSuccess(CSJSplashAd cSJSplashAd) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashLoadSuccess1");
                PangleSplashAdapter.this.OooO00o(cSJSplashAd);
                PangleSplashAdapter.this.onAdDataLoaded();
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
            PangleInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.pangle.PangleSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                    pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "init error：" + th.getMessage());
                    o000O00 o000o00 = PangleSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", PangleInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) PangleSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    try {
                        PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                        pangleSplashAdapter.OooO0o0 = o000O0o.OooO00o(pangleSplashAdapter.mBaseAdConfig.OooO00o.OooOOO0);
                    } catch (Exception e) {
                        oO00o00O.OooO00o(e);
                    }
                    PangleSplashAdapter pangleSplashAdapter2 = PangleSplashAdapter.this;
                    pangleSplashAdapter2.showLog(pangleSplashAdapter2.OooO00o, "--------loadAd:isSplashPlus " + PangleSplashAdapter.this.OooO0o0 + TextNode.PADDING_TEXT + PangleSplashAdapter.this.adsSlotid);
                    PangleSplashAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, PangleInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        showLog(this.OooO00o, "---prepare show");
        View view = this.OooO0O0;
        if (view == null || viewGroup == null) {
            return;
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(CSJSplashAd cSJSplashAd) {
        cSJSplashAd.setSplashAdListener(new CSJSplashAd.SplashAdListener() { // from class: com.ubixnow.network.pangle.PangleSplashAdapter.3
            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClick(CSJSplashAd cSJSplashAd2) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onSplashAdClick");
                if (PangleSplashAdapter.this.eventListener != null) {
                    PangleSplashAdapter.this.eventListener.onAdClick(PangleSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdClose(CSJSplashAd cSJSplashAd2, int i) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onAdDismiss");
                if (PangleSplashAdapter.this.eventListener != null) {
                    PangleSplashAdapter.this.eventListener.onAdDismiss(PangleSplashAdapter.this.splashInfo);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.CSJSplashAd.SplashAdListener
            public void onSplashAdShow(CSJSplashAd cSJSplashAd2) {
                PangleSplashAdapter pangleSplashAdapter = PangleSplashAdapter.this;
                pangleSplashAdapter.showLog(pangleSplashAdapter.OooO00o, "onADExposure");
                if (PangleSplashAdapter.this.eventListener != null) {
                    PangleSplashAdapter.this.eventListener.onAdShow(PangleSplashAdapter.this.splashInfo);
                }
            }
        });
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
        try {
            if (this.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                Object obj = cSJSplashAd.getMediaExtraInfo().get(C5255e.a.f18114h);
                int iIntValue = obj instanceof Number ? ((Number) obj).intValue() : 0;
                showLog(this.OooO00o, "price:" + iIntValue);
                this.splashInfo.setBiddingEcpm(iIntValue);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }
}
