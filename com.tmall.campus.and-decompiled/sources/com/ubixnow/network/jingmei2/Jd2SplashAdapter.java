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
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O0o;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2SplashAdapter extends UMNCustomSplashAdapter {
    private JADSplash OooO0O0;
    private View OooO0OO;
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private boolean OooO0Oo = false;
    private boolean OooO0o0 = false;
    private Handler OooO0o = new Handler(Looper.getMainLooper());
    public int OooO0oO = 640;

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
            this.OooO0oO = uMNSplashParams.height;
        } else {
            iOooO0O0 = 360;
        }
        o000O0o o000o0o = o0000o.OooOOOO;
        String str = o000o0o != null ? o000o0o.Oooo0o0 : "";
        oO00o00O.OooO0O0(this.OooO00o, "---width:" + iOooO0O0 + "height:" + this.OooO0oO + " bar: " + iOooO0O02 + zOooO00o);
        if (!TextUtils.isEmpty(str) && str.split("_").length == 3) {
            try {
                i = Integer.parseInt(str.split("_")[2]);
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
                i = 0;
            }
            this.OooO0oO = oO00Oo00.OooO0O0(oO00Oo00.OooO0OO(context)) - i;
            iOooO0O0 = oO00Oo00.OooO0O0(oO00Oo00.OooO0o0(context));
        }
        if (zOooO00o) {
            this.OooO0oO -= iOooO0O02;
        }
        oO00o00O.OooO0O0(this.OooO00o, "width:" + iOooO0O0 + "height:" + this.OooO0oO);
        JADSplash jADSplash = new JADSplash((Activity) context, new JADSlot.Builder().setSlotID(this.mBaseAdConfig.OooO00o.OooO0o0).setSize((float) iOooO0O0, (float) this.OooO0oO).setTolerateTime(5.0f).setSkipTime(5).build());
        this.OooO0O0 = jADSplash;
        jADSplash.loadAd(new JADSplashListener() { // from class: com.ubixnow.network.jingmei2.Jd2SplashAdapter.2
            public void onClick() {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, IAdInterListener.AdCommandType.AD_CLICK);
                if (Jd2SplashAdapter.this.eventListener != null) {
                    Jd2SplashAdapter.this.eventListener.onAdClick(Jd2SplashAdapter.this.splashInfo);
                }
            }

            public void onClose() {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, " onAdDismissed isAdExposure " + Jd2SplashAdapter.this.OooO0o0);
                if (Jd2SplashAdapter.this.eventListener == null || Jd2SplashAdapter.this.OooO0Oo) {
                    return;
                }
                Jd2SplashAdapter.this.OooO0Oo = true;
                Jd2SplashAdapter.this.OooO0o.removeCallbacksAndMessages(null);
                Jd2SplashAdapter.this.eventListener.onAdDismiss(Jd2SplashAdapter.this.splashInfo);
            }

            public void onExposure() {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, "onAdExposure");
                Jd2SplashAdapter.this.OooO0o0 = true;
                if (Jd2SplashAdapter.this.eventListener != null) {
                    Jd2SplashAdapter.this.eventListener.onAdShow(Jd2SplashAdapter.this.splashInfo);
                    Jd2SplashAdapter.this.OooO0o.postDelayed(new Runnable() { // from class: com.ubixnow.network.jingmei2.Jd2SplashAdapter.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Jd2SplashAdapter.this.OooO0Oo) {
                                return;
                            }
                            Jd2SplashAdapter.this.OooO0Oo = true;
                            Jd2SplashAdapter.this.eventListener.onAdDismiss(Jd2SplashAdapter.this.splashInfo);
                        }
                    }, 6000L);
                }
            }

            public void onLoadFailure(int i2, String str2) {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, "onLoadFailure code:" + i2 + " ,msg:" + str2);
                Jd2SplashAdapter jd2SplashAdapter2 = Jd2SplashAdapter.this;
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                sb.append("");
                jd2SplashAdapter2.onAdDataLoadFailed(sb.toString(), str2);
            }

            public void onLoadSuccess() {
                try {
                    Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                    jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, "onLoadSuccess");
                    Jd2SplashAdapter jd2SplashAdapter2 = Jd2SplashAdapter.this;
                    if (jd2SplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1 && jd2SplashAdapter2.OooO0O0.getJADExtra() != null) {
                        Jd2SplashAdapter jd2SplashAdapter3 = Jd2SplashAdapter.this;
                        jd2SplashAdapter3.showLog(jd2SplashAdapter3.OooO00o, "price:" + Jd2SplashAdapter.this.OooO0O0.getJADExtra().getPrice());
                        Jd2SplashAdapter jd2SplashAdapter4 = Jd2SplashAdapter.this;
                        jd2SplashAdapter4.splashInfo.setBiddingEcpm(jd2SplashAdapter4.OooO0O0.getJADExtra().getPrice());
                    }
                    Jd2SplashAdapter.this.onAdDataLoaded();
                } catch (Exception e2) {
                    oO00o00O.OooO00o(e2);
                }
            }

            public void onRenderFailure(int i2, String str2) {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, "onRenderFailure code:" + i2 + " ,msg:" + str2);
                Jd2SplashAdapter.this.onRenderFail(i2, str2);
            }

            public void onRenderSuccess(View view) {
                Jd2SplashAdapter jd2SplashAdapter = Jd2SplashAdapter.this;
                jd2SplashAdapter.showLog(jd2SplashAdapter.OooO00o, "onAdRenderSuccess");
                Jd2SplashAdapter jd2SplashAdapter2 = Jd2SplashAdapter.this;
                if (jd2SplashAdapter2.loadListener != null) {
                    if (jd2SplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1 && jd2SplashAdapter2.OooO0O0.getJADExtra() != null) {
                        Jd2SplashAdapter jd2SplashAdapter3 = Jd2SplashAdapter.this;
                        jd2SplashAdapter3.showLog(jd2SplashAdapter3.OooO00o, "price:" + Jd2SplashAdapter.this.OooO0O0.getJADExtra().getPrice());
                        Jd2SplashAdapter jd2SplashAdapter4 = Jd2SplashAdapter.this;
                        jd2SplashAdapter4.splashInfo.setBiddingEcpm(jd2SplashAdapter4.OooO0O0.getJADExtra().getPrice());
                    }
                    Jd2SplashAdapter.this.OooO0OO = view;
                    Jd2SplashAdapter jd2SplashAdapter5 = Jd2SplashAdapter.this;
                    jd2SplashAdapter5.loadListener.onAdCacheSuccess(jd2SplashAdapter5.splashInfo);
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
            Jd2InitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.jingmei2.Jd2SplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = Jd2SplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", Jd2InitManager.getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) Jd2SplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    Jd2SplashAdapter.this.loadAd(context);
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
}
