package com.ubixnow.adtype.splash.api;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.ViewGroup;
import com.ubixnow.adtype.splash.custom.UMNCustomSplashAdapter;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000;
import com.ubixnow.ooooo.o00000;
import com.ubixnow.ooooo.o000000O;
import com.ubixnow.ooooo.o00000OO;
import com.ubixnow.ooooo.o0000Ooo;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.oO00Oo00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import com.ubixnow.utils.monitor.data.UbixDataContentProvider;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UMNSplashAd extends o000Oo0 {
    public static final String TAG = "----ubixsplash_dev";
    private String dismissSetting;
    private final o0000Ooo exportCallBack;
    private WeakReference<Activity> mActivityWeakRef;
    private o00000 manager;

    public UMNSplashAd(Activity activity, UMNSplashParams uMNSplashParams, UMNSplashListener uMNSplashListener) {
        this.dismissSetting = "1";
        o0000Ooo o0000ooo = new o0000Ooo();
        this.exportCallBack = o0000ooo;
        if (activity != null) {
            this.mActivityWeakRef = new WeakReference<>(activity);
            if (BaseUtils.getContext() == null) {
                BaseUtils.init(activity.getApplicationContext());
            }
        }
        if (BaseUtils.getContext() == null && uMNSplashListener != null) {
            Log.e(TAG, oO00o00.need_init_code_msg);
            uMNSplashListener.onError(new UMNError(oO00o00.need_init_code, oO00o00.need_init_code_msg));
            return;
        }
        this.devConfig = uMNSplashParams;
        oO00o00O.OooO0OO(TAG, "pub_height:" + uMNSplashParams.height + " RealScreenHeight " + oO00Oo00.OooO0O0(oO00Oo00.OooO0OO(BaseUtils.getContext())) + " slotId: " + uMNSplashParams.slotId);
        o0000ooo.OooOOOO = uMNSplashListener;
        fixParams(BaseUtils.getContext(), uMNSplashParams);
        WeakReference<Activity> weakReference = this.mActivityWeakRef;
        if (weakReference != null) {
            this.manager = new o00000(weakReference.get(), uMNSplashParams);
        } else {
            this.manager = new o00000(BaseUtils.getContext(), uMNSplashParams);
        }
        Map<String, Object> map = uMNSplashParams.map;
        if (map != null && map.get("dismiss_setting") != null) {
            this.dismissSetting = uMNSplashParams.map.get("dismiss_setting").toString();
        }
        this.f73785ad = this.manager.OooO00o(getEcpmInfo());
        this.baseAdManager = this.manager;
    }

    private void fixParams(Context context, UMNSplashParams uMNSplashParams) {
        if (uMNSplashParams.width == 0) {
            uMNSplashParams.width = o0OO000o.OooO00o(oO00Oo00.OooO0o0(context));
        }
        if (uMNSplashParams.height == 0) {
            uMNSplashParams.height = o0OO000o.OooO00o(oO00Oo00.OooO0OO(context));
        }
    }

    public void destroy() {
        oO00o00O.OooO0OO(TAG, "开发者调用destroy方法");
        o00000 o00000Var = this.manager;
        if (o00000Var != null) {
            o00000Var.OooO0o();
        }
    }

    public boolean isValid() {
        oO00o00O.OooO0OO(TAG, "开发者调用isValid方法");
        o00000 o00000Var = this.manager;
        if (o00000Var != null) {
            return o00000Var.OooO0oO();
        }
        return false;
    }

    public void loadAd() {
        if (BaseUtils.getContext() == null) {
            oO00o00O.OooO0O0("加载广告前请,请先确认context 状态");
            UMNSplashListener uMNSplashListener = this.exportCallBack.OooOOOO;
            if (uMNSplashListener != null) {
                uMNSplashListener.onError(new UMNError(o0O0o.OooOOOO, o0O0o.OooOOOo));
                return;
            }
            return;
        }
        if (this.manager.OooO0o0.OooOo00 == 0) {
            if (SystemClock.elapsedRealtime() - UbixDataContentProvider.OooO0O0 > 6000) {
                this.manager.OooO0o0.OooOo00 = 1;
            } else {
                this.manager.OooO0o0.OooOo00 = 2;
            }
        }
        String[] strArrIsCanLoadAd = isCanLoadAd(this.manager.OooO0o0);
        oO00o00O.OooO0Oo("开始请求开屏广告");
        o0000 o0000Var = new o0000() { // from class: com.ubixnow.adtype.splash.api.UMNSplashAd.1
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                oO00o00O.OooO0Oo("onAdCacheSuccess");
                UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), o000o00o);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                oO00o00O.OooO0OO(UMNSplashAd.TAG, "onAdDataLoaded:");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                oO00o00O.OooO0OO(UMNSplashAd.TAG, "onAdRenderFail");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    oO00o00O.OooO0Oo("onNoAdError:code:" + errorInfo.code + " msg:" + errorInfo.msg);
                }
                UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), errorInfo);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                oO00o00O.OooO0O0(UMNSplashAd.TAG, "总超时时间到 达到检测条件");
                UMNSplashAd.this.manager.OooO0o0();
                o000O00O o000o00oOooO00o = UMNSplashAd.this.manager.OooO00o(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                if (o000o00oOooO00o == null) {
                    UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                    return;
                }
                try {
                    UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), (o000O00O) ((UMNCustomSplashAdapter) o000o00oOooO00o.getAbsBaseAdapter()).splashInfo);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_return_error_msg));
                }
            }
        };
        if (strArrIsCanLoadAd != null) {
            o0000Var.onNoAdError(new ErrorInfo(strArrIsCanLoadAd[0], strArrIsCanLoadAd[1]));
        } else {
            this.manager.OooO00o(o0000Var);
        }
    }

    public void release() {
        this.exportCallBack.OooOOOO = null;
    }

    public void show(ViewGroup viewGroup) {
        try {
            oO00o00O.OooO0Oo("SplashAd调用show方法");
            o0000Ooo o0000ooo = this.exportCallBack;
            o00000 o00000Var = this.manager;
            o0000ooo.OooO0OO(o00000Var.OooO0o0, o00000Var.OooO00o().OooOO0O);
            boolean z = true;
            if (this.exportCallBack.OooO00o(1)) {
                boolean z2 = viewGroup != null && viewGroup.isShown() && isValid();
                WeakReference<Activity> weakReference = this.mActivityWeakRef;
                boolean zIsDestroyed = (weakReference == null || weakReference.get() == null) ? false : this.mActivityWeakRef.get().isDestroyed();
                o0000Ooo o0000ooo2 = this.exportCallBack;
                o00000 o00000Var2 = this.manager;
                o0000ooo2.OooO00o(o00000Var2.OooO0o0, o00000Var2.OooO00o().OooOO0O, z2, zIsDestroyed);
            }
            if (viewGroup != null && this.manager != null) {
                if (this.exportCallBack.OooO00o(1) && !this.isShow) {
                    this.isShow = true;
                    this.manager.OooO00o(viewGroup, new o00000OO() { // from class: com.ubixnow.adtype.splash.api.UMNSplashAd.2
                        @Override // com.ubixnow.ooooo.o00000OO
                        public void onAdClick(o000000O o000000o) {
                            oO00o00O.OooO0OO(UMNSplashAd.TAG, "SplashAd onAdClick:");
                            UMNSplashAd.this.manager.OooO00o(true);
                            UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), UMNSplashAd.this.dismissSetting, o000000o);
                        }

                        @Override // com.ubixnow.ooooo.o00000OO
                        public void onAdDismiss(o000000O o000000o) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("SplashAd onAdDismiss: ");
                            sb.append(UMNSplashAd.this.manager != null);
                            oO00o00O.OooO0OO(UMNSplashAd.TAG, sb.toString());
                            if (UMNSplashAd.this.manager != null) {
                                UMNSplashAd.this.manager.OooO0O0(false);
                                UMNSplashAd.this.exportCallBack.OooO00o(UMNSplashAd.this.manager.OooO00o(), o000000o);
                            }
                        }

                        @Override // com.ubixnow.ooooo.o00000OO
                        public void onAdShow(o000000O o000000o) {
                            oO00o00O.OooO0OO(UMNSplashAd.TAG, "SplashAd onAdShow:");
                            if (UMNSplashAd.this.manager != null) {
                                UMNSplashAd.this.manager.OooO0O0(true);
                                UMNSplashAd.this.manager.OooO00o(false);
                                UMNSplashAd.this.exportCallBack.OooO0O0(UMNSplashAd.this.manager.OooO00o(), o000000o);
                            }
                        }

                        @Override // com.ubixnow.ooooo.o00000OO
                        public void onShowError(ErrorInfo errorInfo) {
                            oO00o00O.OooO0OO(UMNSplashAd.TAG, "SplashAd onShowError:");
                            if (UMNSplashAd.this.manager != null) {
                                UMNSplashAd.this.manager.OooO0O0(false);
                                UMNSplashAd.this.exportCallBack.OooO0O0(UMNSplashAd.this.manager.OooO00o(), errorInfo);
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("广告暂未加载成功 ");
                if (this.manager.OooO00o().OooOO0O != null) {
                    z = false;
                }
                sb.append(z);
                oO00o00O.OooO0O0(sb.toString());
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.SHOW_ERROR;
                ErrorInfo errorInfo = new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0());
                errorInfo.object = this.manager.OooO00o().OooOO0O;
                this.exportCallBack.OooO0O0(this.manager.OooO00o(), errorInfo);
                return;
            }
            oO00o00O.OooO0O0("Splash Activity is null or manager is null");
        } catch (Exception e) {
            oO00o00O.OooO0O0("SplashAd show异常 " + e.getMessage());
        }
    }
}
