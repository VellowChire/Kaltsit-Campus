package com.ubixnow.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.p1274qq.p1275e.ads.splash.SplashAD;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.p1274qq.p1275e.comm.util.AdError;
import com.qq.e.ads.splash.SplashADZoomOutListener;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class GdtSplashAdapter extends UMNCustomSplashAdapter {
    private boolean OooO0O0;
    private SplashAD OooO0OO;
    private Context OooO0Oo;
    private ViewGroup OooO0o0;
    private final String OooO00o = this.customTag + GdtInitManager.getInstance().getName();
    private boolean OooO0o = false;
    private SplashADZoomOutListener OooO0oO = new SplashADZoomOutListener() { // from class: com.ubixnow.network.gdt.GdtSplashAdapter.2
        public boolean isSupportZoomOut() {
            oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "isSupportZoomOut");
            return GdtSplashAdapter.this.OooO0o;
        }

        public void onADClicked() {
            GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
            gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "onADClicked");
            if (GdtSplashAdapter.this.eventListener != null) {
                GdtSplashAdapter.this.eventListener.onAdClick(GdtSplashAdapter.this.splashInfo);
            }
        }

        public void onADDismissed() {
            oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "onADDismissed");
            if (GdtSplashAdapter.this.eventListener != null) {
                GdtSplashAdapter.this.eventListener.onAdDismiss(GdtSplashAdapter.this.splashInfo);
            }
        }

        public void onADExposure() {
            GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
            gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "onADExposure");
            if (GdtSplashAdapter.this.eventListener != null) {
                GdtSplashAdapter.this.eventListener.onAdShow(GdtSplashAdapter.this.splashInfo);
            }
        }

        public void onADLoaded(long j) {
            GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
            gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "onADLoaded");
            GdtSplashAdapter.this.OooO0O0 = true;
            GdtSplashAdapter gdtSplashAdapter2 = GdtSplashAdapter.this;
            if (gdtSplashAdapter2.loadListener != null) {
                if (gdtSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                    gdtSplashAdapter2.showLog(gdtSplashAdapter2.OooO00o, "price:" + GdtSplashAdapter.this.OooO0OO.getECPM());
                    GdtSplashAdapter gdtSplashAdapter3 = GdtSplashAdapter.this;
                    gdtSplashAdapter3.splashInfo.setBiddingEcpm(gdtSplashAdapter3.OooO0OO.getECPM());
                }
                GdtSplashAdapter gdtSplashAdapter4 = GdtSplashAdapter.this;
                gdtSplashAdapter4.loadListener.onAdCacheSuccess(gdtSplashAdapter4.splashInfo);
            }
        }

        public void onADPresent() {
            oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "onADPresent");
        }

        public void onADTick(long j) {
            GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
            gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "onADTick");
        }

        public void onNoAD(AdError adError) {
            GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
            gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "-----onAdFailed: " + adError.getErrorMsg());
            GdtSplashAdapter gdtSplashAdapter2 = GdtSplashAdapter.this;
            if (gdtSplashAdapter2.loadListener != null) {
                if (!gdtSplashAdapter2.OooO0O0) {
                    GdtSplashAdapter.this.loadListener.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) GdtSplashAdapter.this.splashInfo));
                    return;
                }
                if (GdtSplashAdapter.this.eventListener != null) {
                    GdtSplashAdapter.this.eventListener.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_show_error_msg, adError.getErrorCode() + "", adError.getErrorMsg()).setInfo((Object) GdtSplashAdapter.this.splashInfo));
                }
            }
        }

        public void onZoomOut() {
            try {
                GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
                gdtSplashAdapter.showLog(gdtSplashAdapter.OooO00o, "----onZoomOut");
                SplashZoomOutManager.getInstance(GdtSplashAdapter.this.OooO0Oo).setSplashInfo(GdtSplashAdapter.this.OooO0OO, GdtSplashAdapter.this.OooO0o0.getChildAt(0), ((Activity) GdtSplashAdapter.this.OooO0Oo).getWindow().getDecorView());
            } catch (Exception e) {
                if (e.getMessage() != null) {
                    oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "onZoomOut error" + e.getMessage());
                }
            }
        }

        public void onZoomOutPlayFinish() {
            oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "onZoomOutPlayFinish");
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        try {
            this.OooO0o = o000O0o.OooO00o(this.mBaseAdConfig.OooO00o.OooOOO0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        showLog(this.OooO00o, "------loadAd--mubixExt: " + this.OooO0o);
        this.OooO0OO = new SplashAD(context, this.mBaseAdConfig.OooO00o.OooO0o0, this.OooO0oO);
        HashMap map = new HashMap();
        map.put("shakable", o0OO000.o000oOoO.OooOOOo ? "1" : "0");
        GlobalSetting.setExtraUserData(map);
        this.OooO0OO.fetchAdOnly();
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        oO00o00O.OooO0OO(this.OooO00o, "destory");
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public boolean isValid() {
        if (this.OooO0OO == null) {
            oO00o00O.OooO0OO(this.OooO00o, "isValid false");
            return false;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0OO(this.OooO00o, "isValid " + this.OooO0OO.isValid());
        }
        return this.OooO0OO.isValid();
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooO0Oo = context;
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            GdtInitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.gdt.GdtSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "initSDK error");
                    o000O00 o000o00 = GdtSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", GdtInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) GdtSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    oO00o00O.OooO0OO(GdtSplashAdapter.this.OooO00o, "initSDK success");
                    GdtSplashAdapter gdtSplashAdapter = GdtSplashAdapter.this;
                    gdtSplashAdapter.loadAd(gdtSplashAdapter.OooO0Oo);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, GdtInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyLoss(o00O00 o00o00) {
        try {
            SplashAD splashAD = this.OooO0OO;
            if (splashAD != null) {
                splashAD.sendLossNotification(GdtBiddingUtils.getFailInfo(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyLoss:" + GdtBiddingUtils.getFailInfo(o00o00));
                }
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    @Override // com.ubixnow.ooooo.o00oOoo
    public void notifyWin(o00O00 o00o00) {
        try {
            SplashAD splashAD = this.OooO0OO;
            if (splashAD != null) {
                splashAD.sendWinNotification(GdtBiddingUtils.getSuccMap(o00o00));
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0OO(this.OooO00o, "竞价回传_notifyWin:" + GdtBiddingUtils.getSuccMap(o00o00));
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        showLog(this.OooO00o, "prepare show");
        if (this.OooO0OO == null || viewGroup == null) {
            return;
        }
        showLog(this.OooO00o, "show");
        this.OooO0o0 = viewGroup;
        this.OooO0OO.showAd(viewGroup);
    }
}
