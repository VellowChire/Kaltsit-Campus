package com.ubixnow.network.jingmei2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.jd.ad.sdk.nativead.JADNativeWidget;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.splash.api.UMNSplashParams;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.C23485R;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000000O;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o0000O00;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.o0ooOOo;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2NativeRenderSplashAdapter extends o0000O00 {
    private final String OooOOoo = this.customTag + getClass().getSimpleName();
    private UMNSplashParams OooOo0;
    private Jd2NativeAd OooOo00;
    private int OooOo0O;
    private View OooOo0o;

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAd(Context context) {
        o0OoOo0 o0oooo0 = new o0OoOo0();
        o0oooo0.setAbsBaseAdapter(this);
        o0oooo0.setBaseAdConfig(this.mBaseAdConfig);
        o0oooo0.adType = "7";
        new Jd2NativeAd(context, new UMNNativeParams.Builder().setWidth(this.OooOo0.width).setHeight(this.OooOo0.height).setSlotId(this.adsSlotid).build(), this.mBaseAdConfig.OooO00o.OooO0o0, o0oooo0).loadSplashAd(o0oooo0, new o0ooOOo() { // from class: com.ubixnow.network.jingmei2.Jd2NativeRenderSplashAdapter.2
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                try {
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter.inflate("京东广告", jd2NativeRenderSplashAdapter.OooOo0);
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter2 = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter2.splashInfo.devMaterialInfo = o000o00o.devMaterialInfo;
                    if (jd2NativeRenderSplashAdapter2.mBaseAdConfig.OooO00o.OooOO0O == 1) {
                        jd2NativeRenderSplashAdapter2.showLog(jd2NativeRenderSplashAdapter2.OooOOoo, "price:" + o000o00o.getBiddingEcpm());
                        Jd2NativeRenderSplashAdapter.this.splashInfo.setBiddingEcpm(o000o00o.getBiddingEcpm());
                    }
                    Jd2NativeRenderSplashAdapter.this.OooOo00 = (Jd2NativeAd) ((o0OoOo0) o000o00o).OooO00o.get(0);
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter3 = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter3.splashInfo.feedbackMaterialBean = o000o00o.feedbackMaterialBean;
                    String str = jd2NativeRenderSplashAdapter3.OooOo00.getImageUrlList().get(0);
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter4 = Jd2NativeRenderSplashAdapter.this;
                    o000000O<UMNCustomSplashAdapter> o000000o = jd2NativeRenderSplashAdapter4.splashInfo;
                    o000000o.checkMaterialStatus = o000o00o.checkMaterialStatus;
                    jd2NativeRenderSplashAdapter4.loadImg(str, o000000o);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                jd2NativeRenderSplashAdapter.showLog(jd2NativeRenderSplashAdapter.OooOOoo, "onAdFailed: " + errorInfo.toString());
                o000O00 o000o00 = Jd2NativeRenderSplashAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_no_ad, oO00o00.ubix_no_ad_msg, errorInfo.platFormCode, errorInfo.platFormMsg).setInfo((Object) Jd2NativeRenderSplashAdapter.this.splashInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                jd2NativeRenderSplashAdapter.showLog(jd2NativeRenderSplashAdapter.OooOOoo, "onTimeout");
            }
        });
    }

    @Override // com.ubixnow.ooooo.o0000O00, com.ubixnow.ooooo.o00O000, com.ubixnow.ooooo.o0O0ooO
    public void destory() {
        try {
            super.destory();
            Jd2NativeAd jd2NativeAd = this.OooOo00;
            if (jd2NativeAd != null) {
                jd2NativeAd.destroy();
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.o0000O00
    public ViewGroup getCustomView() {
        return this.OooOo00.getCustomAdContainer();
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void loadSplashAd(final Context context, o0000O o0000o) {
        createSplashInfo(o0000o);
        this.OooOo0 = (UMNSplashParams) o0000o.OooO0o0;
        showLog(this.OooOOoo, "-----width: " + this.OooOo0.width + TextNode.PADDING_TEXT + this.OooOo0.height);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0)) {
            Jd2InitManager.getInstance().initSDK(BaseUtils.getContext(), o0000o, new o000O() { // from class: com.ubixnow.network.jingmei2.Jd2NativeRenderSplashAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = Jd2NativeRenderSplashAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Jd2InitManager.getInstance();
                        sb.append(Jd2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.onNoAdError(new ErrorInfo("500041", sb.toString()).setInfo((Object) Jd2NativeRenderSplashAdapter.this.splashInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    Jd2NativeRenderSplashAdapter.this.loadAd(context);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            StringBuilder sb = new StringBuilder();
            Jd2InitManager.getInstance();
            sb.append(Jd2InitManager.getName());
            sb.append(oO00o00.ubix_appIdorPlaceIdNull_msg);
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, sb.toString()).setInfo((Object) this.splashInfo));
        }
    }

    @Override // com.ubixnow.ooooo.o00O000
    public void performClick() {
        oO00o00O.OooO0O0(this.OooOOoo, oO00o00O.OooO0OO("e1"));
        OooO0o0();
    }

    @Override // com.ubixnow.ooooo.o0000O00
    public void regist(ViewGroup viewGroup) {
        try {
            showLog(this.OooOOoo, "----group " + viewGroup.getClass().getName());
            OooO00o(this.OooOOO);
            super.regist(viewGroup);
            this.OooOo00.registSplashView(viewGroup, this.OooOOo0);
            this.OooOo00.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.network.jingmei2.Jd2NativeRenderSplashAdapter.3
                @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                public void onAdClicked() {
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter.showLog(jd2NativeRenderSplashAdapter.OooOOoo, "----onAdClicked");
                    if (Jd2NativeRenderSplashAdapter.this.eventListener != null) {
                        Jd2NativeRenderSplashAdapter.this.eventListener.onAdClick(Jd2NativeRenderSplashAdapter.this.splashInfo);
                    }
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                public void onAdClose() {
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter.showLog(jd2NativeRenderSplashAdapter.OooOOoo, "----onAdClose");
                }

                @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                public void onAdExposure() {
                    Jd2NativeRenderSplashAdapter jd2NativeRenderSplashAdapter = Jd2NativeRenderSplashAdapter.this;
                    jd2NativeRenderSplashAdapter.showLog(jd2NativeRenderSplashAdapter.OooOOoo, "----onAdExposure");
                    if (Jd2NativeRenderSplashAdapter.this.eventListener != null) {
                        Jd2NativeRenderSplashAdapter.this.eventListener.onAdShow(Jd2NativeRenderSplashAdapter.this.splashInfo);
                        Jd2NativeRenderSplashAdapter.this.handleJdShake();
                    }
                }
            });
            resetSkip();
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    private void OooO0o0() {
        if (this.OooOo0o != null) {
            showLog(this.OooOOoo, "jdShake");
            this.OooOo0o.performClick();
        }
    }

    private void OooO00o(View view) {
        try {
            this.OooOo0O = this.OooOo00.getEventType();
            showLog(this.OooOOoo, "-----eventType " + this.OooOo0O);
            int i = this.OooOo0O;
            View swipeAnimationView = null;
            if (i == 1) {
                try {
                    Method declaredMethod = JADNativeWidget.class.getDeclaredMethod("getShakeAnimationView", Context.class, String.class);
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                        swipeAnimationView = (View) declaredMethod.invoke(null, view.getContext(), "摇动或点击");
                    }
                } catch (Throwable th) {
                    View shakeAnimationView = JADNativeWidget.getShakeAnimationView(view.getContext());
                    showLog(this.OooOOoo, "-----Throwable " + th.getMessage());
                    swipeAnimationView = shakeAnimationView;
                }
                this.OooOOOO.add(swipeAnimationView);
                this.OooOo0o = swipeAnimationView;
            } else if (i == 2) {
                swipeAnimationView = JADNativeWidget.getSwipeAnimationView(view.getContext());
                try {
                    View viewFindViewById = swipeAnimationView.findViewById(C23485R.id.swipe_liner);
                    viewFindViewById.getLayoutParams().height = oO00Oo00.OooO00o(60.0f);
                    this.OooOOOO.add(viewFindViewById);
                } catch (Throwable unused) {
                }
            }
            if (swipeAnimationView != null) {
                this.OooO0oo.addView(swipeAnimationView);
                view.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) swipeAnimationView.getLayoutParams();
                layoutParams.addRule(14);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = oO00Oo00.OooO00o(90.0f);
                if (this.OooOo0O == 1) {
                    swipeAnimationView.getLayoutParams().width = oO00Oo00.OooO00o(108.0f);
                    swipeAnimationView.getLayoutParams().height = oO00Oo00.OooO00o(108.0f);
                }
            }
        } catch (Exception e) {
            String str = this.OooOOoo;
            StringBuilder sb = new StringBuilder();
            sb.append(view == null);
            sb.append("----addInteractionView ");
            sb.append(e.getMessage());
            showLog(str, sb.toString());
        }
    }
}
