package com.ubixnow.adtype.nativead.api;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAd;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import com.ubixnow.ooooo.o000O0;
import com.ubixnow.ooooo.o00O00OO;
import com.ubixnow.ooooo.o00oO0o;
import com.ubixnow.ooooo.o0OoOo0;
import com.ubixnow.ooooo.oO00o00O;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class UMNNativeAdBean {
    private o000O0 mAd;
    public UMNCustomNativeAd mBaseNativeAd;
    private o0OoOo0 mInnerNativeInfo;
    private boolean mIsDestroyed;
    public UMNNativeAdView mNativeView;
    private boolean mWrong;
    public int renderType;
    public HashMap<String, String> extraMap = new HashMap<>();
    public o00oO0o exportEventCallBack = new o00oO0o();
    private boolean isRegister = false;
    public View.OnClickListener mDefaultCloseViewListener = new View.OnClickListener() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAdBean.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UMNCustomNativeAd uMNCustomNativeAd = UMNNativeAdBean.this.mBaseNativeAd;
            if (uMNCustomNativeAd != null) {
                uMNCustomNativeAd.notifyAdDislikeClick();
            }
        }
    };

    public UMNNativeAdBean(o000O0 o000o0, o0OoOo0 o0oooo0) {
        this.mBaseNativeAd = o0oooo0.OooO00o.get(0);
        this.renderType = o0oooo0.renderType;
        this.mAd = o000o0;
        this.mInnerNativeInfo = o0oooo0;
    }

    private void bindListener(UMNNativeExtraInfo uMNNativeExtraInfo) {
        View closeView;
        if (this.mBaseNativeAd.checkHasCloseViewListener() || uMNNativeExtraInfo == null || (closeView = uMNNativeExtraInfo.getCloseView()) == null) {
            return;
        }
        closeView.setOnClickListener(this.mDefaultCloseViewListener);
    }

    private void renderViewToWindow(View view) {
        ViewGroup customAdContainer = this.mBaseNativeAd.getCustomAdContainer();
        if (customAdContainer != null) {
            customAdContainer.addView(view);
        }
        this.mBaseNativeAd.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAdBean.1
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdClicked() {
                UMNNativeAdBean.this.reportFeedbackEvent(true);
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO00o(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdClose() {
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0O0(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdExposure() {
                UMNNativeAdBean.this.reportFeedbackEvent(false);
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0OO(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }
        });
        this.mBaseNativeAd.setNativeMediaListener(new UMNNativeMediaListener() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAdBean.2
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
            public void onVideoEnd() {
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0Oo(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
            public void onVideoError() {
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0o0(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
            public void onVideoStart() {
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0o(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }
        });
        StringBuilder sb = new StringBuilder();
        sb.append(" mNativeView ");
        sb.append(customAdContainer == null);
        oO00o00O.OooO0O0("-----renderViewToWindow", sb.toString());
        if (customAdContainer != null) {
            view = customAdContainer;
        }
        if (this.mNativeView != null) {
            if (this.mInnerNativeInfo.getBaseAdConfig().OooO00o.OooOOoo == null || !this.mInnerNativeInfo.getBaseAdConfig().OooO00o.OooOOoo.OooO0OO) {
                this.mNativeView.renderView(view, this.mInnerNativeInfo, null);
            } else {
                UMNNativeAdView uMNNativeAdView = this.mNativeView;
                uMNNativeAdView.renderView(view, this.mInnerNativeInfo, this.mBaseNativeAd.getShakeView(uMNNativeAdView));
            }
        }
    }

    private void renderViewToWindowForGdt(View view, ViewGroup viewGroup) {
        ViewGroup customAdContainer;
        if (viewGroup != null) {
            this.mBaseNativeAd.transferContainer(viewGroup);
            customAdContainer = null;
        } else {
            customAdContainer = this.mBaseNativeAd.getCustomAdContainer();
            if (customAdContainer != null) {
                customAdContainer.addView(view);
            }
        }
        this.mBaseNativeAd.setNativeEventListener(new UMNNativeEventListener() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAdBean.3
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdClicked() {
                UMNNativeAdBean.this.reportFeedbackEvent(true);
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO00o(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdClose() {
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0O0(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
            public void onAdExposure() {
                UMNNativeAdBean.this.reportFeedbackEvent(false);
                UMNNativeAdBean uMNNativeAdBean = UMNNativeAdBean.this;
                uMNNativeAdBean.exportEventCallBack.OooO0OO(uMNNativeAdBean.mAd, UMNNativeAdBean.this.mInnerNativeInfo);
            }
        });
        if (customAdContainer != null) {
            view = customAdContainer;
        }
        if (this.mNativeView != null) {
            oO00o00O.OooO0O0("-----renderViewToWindow", " mNativeView ");
            if (this.mInnerNativeInfo.getBaseAdConfig().OooO00o.OooOOoo == null || !this.mInnerNativeInfo.getBaseAdConfig().OooO00o.OooOOoo.OooO0OO) {
                this.mNativeView.renderView(view, this.mInnerNativeInfo, viewGroup, null);
            } else {
                UMNNativeAdView uMNNativeAdView = this.mNativeView;
                uMNNativeAdView.renderView(view, this.mInnerNativeInfo, viewGroup, this.mBaseNativeAd.getShakeView(uMNNativeAdView));
            }
        }
    }

    public synchronized void clear(UMNNativeAdView uMNNativeAdView) {
        try {
            if (this.mIsDestroyed) {
                return;
            }
            if (this.mNativeView != null) {
                this.mNativeView = null;
            }
            this.mBaseNativeAd.clear(uMNNativeAdView);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void destory() {
        if (this.mIsDestroyed) {
            return;
        }
        clear(this.mNativeView);
        this.mIsDestroyed = true;
        this.mDefaultCloseViewListener = null;
        this.mNativeView = null;
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd != null) {
            uMNCustomNativeAd.destroy();
        }
    }

    public UMNNativeMaterial getMaterial() {
        return this.mBaseNativeAd.getMaterial();
    }

    public String getNativeExpressType() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        return uMNCustomNativeAd != null ? uMNCustomNativeAd.getNativeExpressType() : "0";
    }

    public boolean isNativeExpress() {
        return this.renderType == 2;
    }

    public boolean isValid() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd != null) {
            return uMNCustomNativeAd.isValid();
        }
        return false;
    }

    public void onPause() {
        UMNCustomNativeAd uMNCustomNativeAd;
        if (this.mIsDestroyed || (uMNCustomNativeAd = this.mBaseNativeAd) == null) {
            return;
        }
        uMNCustomNativeAd.onPause();
    }

    public void onResume() {
        UMNCustomNativeAd uMNCustomNativeAd;
        if (this.mIsDestroyed || (uMNCustomNativeAd = this.mBaseNativeAd) == null) {
            return;
        }
        uMNCustomNativeAd.onResume();
    }

    public void pauseVideo() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd == null || this.mIsDestroyed) {
            return;
        }
        uMNCustomNativeAd.pauseVideo();
    }

    public void register(UMNNativeAdView uMNNativeAdView, UMNNativeExtraInfo uMNNativeExtraInfo) {
        try {
            o00oO0o o00oo0o = this.exportEventCallBack;
            if (o00oo0o != null && !this.isRegister) {
                this.isRegister = true;
                o00oo0o.OooO0OO(this.mAd.OooOOo, this.mInnerNativeInfo);
                this.exportEventCallBack.OooO0O0(this.mAd.OooOOo, this.mInnerNativeInfo, true);
            }
            if (this.mWrong) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(uMNNativeAdView);
            if (uMNNativeAdView != null) {
                if (uMNNativeExtraInfo == null) {
                    uMNNativeExtraInfo = new UMNNativeExtraInfo();
                    uMNNativeExtraInfo.setClickViewList(arrayList);
                } else if (uMNNativeExtraInfo.getClickViewList() == null) {
                    uMNNativeExtraInfo.setClickViewList(arrayList);
                }
                this.mBaseNativeAd.regist(uMNNativeAdView, uMNNativeExtraInfo);
                bindListener(uMNNativeExtraInfo);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public synchronized void renderView(UMNNativeAdView uMNNativeAdView, View view) {
        try {
            this.mNativeView = uMNNativeAdView;
            uMNNativeAdView.removeAllViews();
            if (this.renderType == 2) {
                view = this.mBaseNativeAd.getAdMediaView(this.mNativeView);
            } else {
                this.mBaseNativeAd.setRootView((ViewGroup) view);
            }
            if (view != null) {
                renderViewToWindow(view);
            } else {
                this.mWrong = true;
                Log.e(oO00o00O.OooO0O0, "请确定渲染方式后，检验是否设置了View");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void reportFeedbackEvent(boolean z) {
        try {
            o000O0 o000o0 = this.mAd;
            if (o000o0 != null) {
                for (o00O00OO o00o00oo : o000o0.OooOo00) {
                    if (z) {
                        o00o00oo.OooO0O0(this.mAd.OooO00o);
                    } else {
                        o00o00oo.OooO00o(this.mAd.OooO00o);
                    }
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    public void resumeVideo() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd == null || this.mIsDestroyed) {
            return;
        }
        uMNCustomNativeAd.resumeVideo();
    }

    public void setNativeEventListener(UMNNativeEventListener uMNNativeEventListener) {
        this.exportEventCallBack.OooOOOO = uMNNativeEventListener;
    }

    public void setNativeMediaListener(UMNNativeMediaListener uMNNativeMediaListener) {
        this.exportEventCallBack.OooOOOo = uMNNativeMediaListener;
    }

    public void setVideoMute(boolean z) {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd == null || this.mIsDestroyed) {
            return;
        }
        uMNCustomNativeAd.setVideoMute(z);
    }

    public void startVideo() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd == null || this.mIsDestroyed) {
            return;
        }
        uMNCustomNativeAd.startVideo();
    }

    public void stopVideo() {
        UMNCustomNativeAd uMNCustomNativeAd = this.mBaseNativeAd;
        if (uMNCustomNativeAd == null || this.mIsDestroyed) {
            return;
        }
        uMNCustomNativeAd.stopVideo();
    }

    public synchronized void renderView(UMNNativeAdView uMNNativeAdView, View view, ViewGroup viewGroup) {
        try {
            this.mNativeView = uMNNativeAdView;
            if (this.renderType == 2) {
                view = this.mBaseNativeAd.getAdMediaView(uMNNativeAdView);
            } else {
                this.mBaseNativeAd.setRootView(viewGroup);
            }
            if (view == null) {
                this.mWrong = true;
                Log.e(oO00o00O.OooO0O0, "请确定渲染方式后，检验是否设置了View");
            } else {
                renderViewToWindowForGdt(view, viewGroup);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
