package com.ubixnow.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;
import com.p1274qq.p1275e.comm.util.AdError;
import com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.OooO0o;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class GdtBannerAdapter extends UMNCustomBannerAdapter {
    private final String OooO00o = this.customTag + GdtInitManager.getInstance().getName();
    public WeakReference<Context> OooO0O0;
    private UnifiedBannerView OooO0OO;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd() {
        this.absUbixInfo.bannerAdapterHashCode = hashCode();
        WeakReference<Context> weakReference = this.OooO0O0;
        if (weakReference == null || weakReference.get() == null || !(this.OooO0O0.get() instanceof Activity)) {
            return;
        }
        UnifiedBannerView unifiedBannerView = new UnifiedBannerView((Activity) this.OooO0O0.get(), this.mBaseAdConfig.OooO00o.OooO0o0, new UnifiedBannerADListener() { // from class: com.ubixnow.network.gdt.GdtBannerAdapter.2
            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onADClicked() {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                gdtBannerAdapter.showLog(gdtBannerAdapter.OooO00o, IAdInterListener.AdCommandType.AD_CLICK);
                if (GdtBannerAdapter.this.eventListener != null) {
                    GdtBannerAdapter.this.eventListener.onAdClick(GdtBannerAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onADClosed() {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                gdtBannerAdapter.showLog(gdtBannerAdapter.OooO00o, "onADClosed");
                if (GdtBannerAdapter.this.eventListener != null) {
                    GdtBannerAdapter.this.eventListener.onAdDismiss(GdtBannerAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onADExposure() {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                gdtBannerAdapter.showLog(gdtBannerAdapter.OooO00o, "onADExposure");
                if (GdtBannerAdapter.this.eventListener != null) {
                    GdtBannerAdapter.this.eventListener.onAdShow(GdtBannerAdapter.this.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onADLeftApplication() {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                gdtBannerAdapter.showLog(gdtBannerAdapter.OooO00o, "onADLeftApplication");
            }

            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onADReceive() {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                gdtBannerAdapter.showLog(gdtBannerAdapter.OooO00o, "onADReceive");
                GdtBannerAdapter gdtBannerAdapter2 = GdtBannerAdapter.this;
                gdtBannerAdapter2.hasCallBack = true;
                if (gdtBannerAdapter2.loadListener != null) {
                    if (gdtBannerAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        gdtBannerAdapter2.showLog(gdtBannerAdapter2.OooO00o, "price:" + GdtBannerAdapter.this.OooO0OO.getECPM());
                        GdtBannerAdapter gdtBannerAdapter3 = GdtBannerAdapter.this;
                        gdtBannerAdapter3.absUbixInfo.setBiddingEcpm(gdtBannerAdapter3.OooO0OO.getECPM());
                    }
                    GdtBannerAdapter gdtBannerAdapter4 = GdtBannerAdapter.this;
                    gdtBannerAdapter4.absUbixInfo.bannerAdapterHashCode = gdtBannerAdapter4.hashCode();
                    GdtBannerAdapter gdtBannerAdapter5 = GdtBannerAdapter.this;
                    gdtBannerAdapter5.loadListener.onAdCacheSuccess(gdtBannerAdapter5.absUbixInfo);
                }
            }

            @Override // com.p1274qq.p1275e.ads.banner2.UnifiedBannerADListener
            public void onNoAD(AdError adError) {
                GdtBannerAdapter gdtBannerAdapter = GdtBannerAdapter.this;
                if (!gdtBannerAdapter.hasCallBack) {
                    gdtBannerAdapter.OooO0OO.setRefresh(0);
                    GdtBannerAdapter.this.OooO0OO.destroy();
                }
                GdtBannerAdapter gdtBannerAdapter2 = GdtBannerAdapter.this;
                gdtBannerAdapter2.showLog(gdtBannerAdapter2.OooO00o, "onNoAD: " + adError.getErrorMsg());
                o000O00 o000o00 = GdtBannerAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) GdtBannerAdapter.this.absUbixInfo));
                }
            }
        });
        this.OooO0OO = unifiedBannerView;
        unifiedBannerView.setRefresh(this.bannerRefreshTime);
        this.OooO0OO.loadAD();
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            UnifiedBannerView unifiedBannerView = this.OooO0OO;
            if (unifiedBannerView != null) {
                unifiedBannerView.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public View getView() {
        return this.OooO0OO;
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        UnifiedBannerView unifiedBannerView = this.OooO0OO;
        if (unifiedBannerView != null) {
            return unifiedBannerView.isValid();
        }
        return false;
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
            GdtInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.gdt.GdtBannerAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = GdtBannerAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", GdtInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) GdtBannerAdapter.this.absUbixInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    GdtBannerAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, GdtInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.absUbixInfo));
        }
    }

    @Override // com.ubixnow.adtype.banner.custom.UMNCustomBannerAdapter
    public void show(ViewGroup viewGroup) {
        showLog(this.OooO00o, "prepare show");
        UnifiedBannerView unifiedBannerView = this.OooO0OO;
        if (unifiedBannerView != null && viewGroup != null && unifiedBannerView.isValid()) {
            showLog(this.OooO00o, "show");
            viewGroup.addView(this.OooO0OO, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        showLog(this.OooO00o, "showError");
        OooO0o oooO0o = this.eventListener;
        if (oooO0o != null) {
            oooO0o.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg).setInfo((Object) this.absUbixInfo));
        }
    }
}
