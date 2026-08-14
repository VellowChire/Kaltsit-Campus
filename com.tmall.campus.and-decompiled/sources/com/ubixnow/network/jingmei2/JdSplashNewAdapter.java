package com.ubixnow.network.jingmei2;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.splash.JADSplash;
import com.jd.ad.sdk.splash.JADSplashListener;
import com.ubixnow.adtype.splash.api.UMNSplashParams;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o00000OO;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class JdSplashNewAdapter extends UMNCustomSplashAdapter {
    private JADSplash OooO0O0;
    private View OooO0OO;
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private Handler OooO0Oo = new Handler(Looper.getMainLooper());
    public int OooO0o0 = 640;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        int iOooO0O0;
        int i;
        int iOooO0O02 = oO00Oo00.OooO0O0(oO00Oo00.OooO0O0(context));
        boolean zOooO00o = oO00Oo00.OooO00o(context);
        o0000O o0000o = this.mBaseAdConfig;
        BaseDevConfig baseDevConfig = o0000o.OooO0o0;
        if (baseDevConfig instanceof UMNSplashParams) {
            UMNSplashParams uMNSplashParams = (UMNSplashParams) baseDevConfig;
            iOooO0O0 = uMNSplashParams.width;
            this.OooO0o0 = uMNSplashParams.height;
        } else {
            iOooO0O0 = 360;
        }
        o000O0o o000o0o = o0000o.OooOOOO;
        String str = o000o0o != null ? o000o0o.Oooo0o0 : "";
        oO00o00O.OooO0O0(this.OooO00o, "---width:" + iOooO0O0 + "height:" + this.OooO0o0 + " bar: " + iOooO0O02 + zOooO00o);
        if (!TextUtils.isEmpty(str) && str.split("_").length == 3) {
            try {
                i = Integer.parseInt(str.split("_")[2]);
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
                i = 0;
            }
            this.OooO0o0 = oO00Oo00.OooO0O0(oO00Oo00.OooO0OO(context)) - i;
            iOooO0O0 = oO00Oo00.OooO0O0(oO00Oo00.OooO0o0(context));
        }
        if (zOooO00o) {
            this.OooO0o0 -= iOooO0O02;
        }
        oO00o00O.OooO0O0(this.OooO00o, "width:" + iOooO0O0 + "height:" + this.OooO0o0);
        JADSplash jADSplash = new JADSplash((Activity) context, new JADSlot.Builder().setSlotID(this.mBaseAdConfig.OooO00o.OooO0o0).setSize((float) iOooO0O0, (float) this.OooO0o0).setTolerateTime(5.0f).setSkipTime(5).build());
        this.OooO0O0 = jADSplash;
        jADSplash.loadAd(new JADSplashListener() { // from class: com.ubixnow.network.jingmei2.JdSplashNewAdapter.2
            public void onClick() {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, IAdInterListener.AdCommandType.AD_CLICK);
                if (JdSplashNewAdapter.this.eventListener != null) {
                    JdSplashNewAdapter.this.eventListener.onAdClick(JdSplashNewAdapter.this.splashInfo);
                }
            }

            public void onClose() {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, "onClose ");
                JdSplashNewAdapter.this.OooO00o(false);
            }

            public void onExposure() {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, "onAdExposure");
                if (JdSplashNewAdapter.this.eventListener != null) {
                    JdSplashNewAdapter jdSplashNewAdapter2 = JdSplashNewAdapter.this;
                    if (jdSplashNewAdapter2.adFlowStatus != 70) {
                        jdSplashNewAdapter2.adFlowStatus = 60;
                        jdSplashNewAdapter2.eventListener.onAdShow(JdSplashNewAdapter.this.splashInfo);
                        JdSplashNewAdapter.this.OooO0Oo.postDelayed(new Runnable() { // from class: com.ubixnow.network.jingmei2.JdSplashNewAdapter.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                JdSplashNewAdapter.this.OooO00o(true);
                            }
                        }, 6000L);
                    }
                }
            }

            public void onLoadFailure(int i2, String str2) {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, "onLoadFailure code:" + i2 + " ,msg:" + str2);
                JdSplashNewAdapter jdSplashNewAdapter2 = JdSplashNewAdapter.this;
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                sb.append("");
                jdSplashNewAdapter2.onAdDataLoadFailed(sb.toString(), str2);
            }

            public void onLoadSuccess() {
                try {
                    JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                    if (jdSplashNewAdapter.mBaseAdConfig.OooO00o.OooOO0O == 1 && jdSplashNewAdapter.OooO0O0.getJADExtra() != null) {
                        JdSplashNewAdapter jdSplashNewAdapter2 = JdSplashNewAdapter.this;
                        jdSplashNewAdapter2.showLog(jdSplashNewAdapter2.OooO00o, "price:" + JdSplashNewAdapter.this.OooO0O0.getJADExtra().getPrice());
                        JdSplashNewAdapter jdSplashNewAdapter3 = JdSplashNewAdapter.this;
                        jdSplashNewAdapter3.splashInfo.setBiddingEcpm(jdSplashNewAdapter3.OooO0O0.getJADExtra().getPrice());
                    }
                    JdSplashNewAdapter.this.onAdDataLoaded();
                } catch (Exception e2) {
                    oO00o00O.OooO00o(e2);
                }
            }

            public void onRenderFailure(int i2, String str2) {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, "onRenderFailure code:" + i2 + " ,msg:" + str2);
                JdSplashNewAdapter.this.onRenderFail(i2, str2);
            }

            public void onRenderSuccess(View view) {
                JdSplashNewAdapter jdSplashNewAdapter = JdSplashNewAdapter.this;
                jdSplashNewAdapter.showLog(jdSplashNewAdapter.OooO00o, "onAdRenderSuccess");
                JdSplashNewAdapter jdSplashNewAdapter2 = JdSplashNewAdapter.this;
                if (jdSplashNewAdapter2.loadListener != null) {
                    if (jdSplashNewAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1 && jdSplashNewAdapter2.OooO0O0.getJADExtra() != null) {
                        JdSplashNewAdapter jdSplashNewAdapter3 = JdSplashNewAdapter.this;
                        jdSplashNewAdapter3.showLog(jdSplashNewAdapter3.OooO00o, "price:" + JdSplashNewAdapter.this.OooO0O0.getJADExtra().getPrice());
                        JdSplashNewAdapter jdSplashNewAdapter4 = JdSplashNewAdapter.this;
                        jdSplashNewAdapter4.splashInfo.setBiddingEcpm(jdSplashNewAdapter4.OooO0O0.getJADExtra().getPrice());
                    }
                    JdSplashNewAdapter.this.OooO0OO = view;
                    JdSplashNewAdapter jdSplashNewAdapter5 = JdSplashNewAdapter.this;
                    jdSplashNewAdapter5.adFlowStatus = 30;
                    jdSplashNewAdapter5.OooO00o();
                }
            }
        });
    }

    @Override // com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        JADSplash jADSplash = this.OooO0O0;
        if (jADSplash != null) {
            jADSplash.destroy();
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            Jd2InitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.jingmei2.JdSplashNewAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = JdSplashNewAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", Jd2InitManager.getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) JdSplashNewAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    JdSplashNewAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, Jd2InitManager.getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void show(ViewGroup viewGroup) {
        View view;
        try {
            if (this.OooO0O0 == null || (view = this.OooO0OO) == null) {
                return;
            }
            viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private void OooO0O0() {
        o00000OO o00000oo = this.eventListener;
        if (o00000oo != null) {
            this.adFlowStatus = 70;
            o00000oo.onShowError(new ErrorInfo(oO00o00.ubix_show_error, oO00o00.ubix_videoshow_error_msg));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o() {
        o000O00 o000o00 = this.loadListener;
        if (o000o00 == null || this.adFlowStatus != 30) {
            return;
        }
        o000o00.onAdCacheSuccess(this.splashInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(boolean z) {
        if (this.eventListener == null || this.adFlowStatus == 80) {
            return;
        }
        this.adFlowStatus = 80;
        this.OooO0Oo.removeCallbacksAndMessages(null);
        if (z) {
            this.OooO0O0.removeSplashView();
        }
        this.eventListener.onAdDismiss(this.splashInfo);
    }
}
