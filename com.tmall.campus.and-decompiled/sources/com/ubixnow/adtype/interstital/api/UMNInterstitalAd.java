package com.ubixnow.adtype.interstital.api;

import android.app.Activity;
import android.content.Context;
import com.ubixnow.adtype.interstital.custom.UMNCustomInterstitalAdapter;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.OooOo;
import com.ubixnow.ooooo.OooOo00;
import com.ubixnow.ooooo.Oooo000;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.o00Oo00;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.utils.BaseUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class UMNInterstitalAd extends o000Oo0 {
    public static final String TAG = "----ubixinterstital_dev";
    private final OooOo exportCallBack;
    private WeakReference<Context> mActivityWeakRef;
    private Oooo000 manager;

    public UMNInterstitalAd(Context context, UMNInterstitalParams uMNInterstitalParams, UMNInterstitalListener uMNInterstitalListener) {
        OooOo oooOo = new OooOo();
        this.exportCallBack = oooOo;
        oO00o00O.OooO0OO(TAG, "pub_height:" + uMNInterstitalParams.height + "pub_width:" + uMNInterstitalParams.width + " slotId: " + uMNInterstitalParams.slotId);
        if (context != null) {
            this.mActivityWeakRef = new WeakReference<>(context);
            if (BaseUtils.getContext() == null) {
                BaseUtils.init(context.getApplicationContext());
            }
        }
        this.devConfig = uMNInterstitalParams;
        oooOo.OooOOOO = uMNInterstitalListener;
        WeakReference<Context> weakReference = this.mActivityWeakRef;
        if (weakReference != null) {
            this.manager = new Oooo000(weakReference.get(), uMNInterstitalParams);
        } else {
            this.manager = new Oooo000(context, uMNInterstitalParams);
        }
        this.f73785ad = this.manager.OooO00o(getEcpmInfo());
        this.baseAdManager = this.manager;
    }

    public void destroy() {
        oO00o00O.OooO0OO(TAG, "销毁插屏广告");
        Oooo000 oooo000 = this.manager;
        if (oooo000 != null) {
            oooo000.OooO0o();
        }
    }

    public boolean isValid() {
        oO00o00O.OooO0OO(TAG, "插屏广告是否有效");
        Oooo000 oooo000 = this.manager;
        if (oooo000 != null) {
            return oooo000.OooO0oO();
        }
        return false;
    }

    public void loadAd() {
        if (BaseUtils.getContext() == null) {
            oO00o00O.OooO0O0("加载广告前请,请先确认context 状态");
            this.exportCallBack.OooOOOO.onError(new UMNError(o0O0o.OooOOOO, o0O0o.OooOOOo));
            return;
        }
        String[] strArrIsCanLoadAd = isCanLoadAd(this.manager.OooO0o0);
        oO00o00O.OooO0Oo("开始请求插屏广告 slot_id:" + this.devConfig.slotId);
        o000O00 o000o00 = new o000O00() { // from class: com.ubixnow.adtype.interstital.api.UMNInterstitalAd.1
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                oO00o00O.OooO0Oo("onAdCacheSuccess");
                UMNInterstitalAd.this.exportCallBack.OooO00o(UMNInterstitalAd.this.manager.OooO00o(), o000o00o);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "onAdDataLoaded");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "onAdRenderFail");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    oO00o00O.OooO0Oo("onNoAdError:code:" + errorInfo.code + " msg:" + errorInfo.msg);
                }
                UMNInterstitalAd.this.exportCallBack.OooO00o(UMNInterstitalAd.this.manager.OooO00o(), errorInfo);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                oO00o00O.OooO0O0(UMNInterstitalAd.TAG, "总超时时间到 达到检测条件");
                UMNInterstitalAd.this.manager.OooO0o0();
                o000O00O o000o00oOooO00o = UMNInterstitalAd.this.manager.OooO00o(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                if (o000o00oOooO00o == null) {
                    UMNInterstitalAd.this.exportCallBack.OooO00o(UMNInterstitalAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                    return;
                }
                try {
                    UMNInterstitalAd.this.exportCallBack.OooO00o(UMNInterstitalAd.this.manager.OooO00o(), ((UMNCustomInterstitalAdapter) o000o00oOooO00o.getAbsBaseAdapter()).absUbixInfo);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    UMNInterstitalAd.this.exportCallBack.OooO00o(UMNInterstitalAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_return_error_msg));
                }
            }
        };
        if (strArrIsCanLoadAd != null) {
            o000o00.onNoAdError(new ErrorInfo(strArrIsCanLoadAd[0], strArrIsCanLoadAd[1]));
        } else {
            this.manager.OooO00o(o000o00);
        }
    }

    public void show(final Activity activity) {
        try {
            OooOo oooOo = this.exportCallBack;
            Oooo000 oooo000 = this.manager;
            oooOo.OooO0OO(oooo000.OooO0o0, oooo000.OooO00o().OooOO0O);
            if (this.exportCallBack.OooO00o(1)) {
                boolean z = (activity == null || activity.isFinishing() || !isValid()) ? false : true;
                OooOo oooOo2 = this.exportCallBack;
                Oooo000 oooo0002 = this.manager;
                oooOo2.OooO0O0(oooo0002.OooO0o0, oooo0002.OooO00o().OooOO0O, z);
            }
            if (this.exportCallBack.OooO00o(1) && !this.isShow) {
                oO00o00O.OooO0Oo("插屏广告 调用show方法");
                this.isShow = true;
                this.manager.OooO00o(activity, new OooOo00() { // from class: com.ubixnow.adtype.interstital.api.UMNInterstitalAd.2
                    @Override // com.ubixnow.ooooo.OooOo00
                    public void onAdClick(o000O00O o000o00o) {
                        UMNInterstitalAd.this.manager.OooO00o(true);
                        UMNInterstitalAd.this.exportCallBack.OooO0OO(UMNInterstitalAd.this.manager.OooO00o(), o000o00o);
                        oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "插屏广告 onAdClick");
                    }

                    @Override // com.ubixnow.ooooo.OooOo00
                    public void onAdDismiss(o000O00O o000o00o) {
                        UMNInterstitalAd.this.exportCallBack.OooO0Oo(UMNInterstitalAd.this.manager.OooO00o(), o000o00o);
                        oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "插屏广告 onAdDismiss");
                    }

                    @Override // com.ubixnow.ooooo.OooOo00
                    public void onAdShow(final o000O00O o000o00o) {
                        UMNInterstitalAd.this.manager.OooO00o(false);
                        UMNInterstitalAd.this.exportCallBack.OooO0o0(UMNInterstitalAd.this.manager.OooO00o(), o000o00o);
                        BaseUtils.postDelayed(new Runnable() { // from class: com.ubixnow.adtype.interstital.api.UMNInterstitalAd.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                o00Oo00.OooO00o(activity, o000o00o);
                            }
                        }, 500L);
                        oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "插屏广告 onAdShow");
                    }

                    @Override // com.ubixnow.ooooo.OooOo00
                    public void onShowError(ErrorInfo errorInfo) {
                        UMNInterstitalAd.this.exportCallBack.OooO0O0(UMNInterstitalAd.this.manager.OooO00o(), errorInfo);
                        oO00o00O.OooO0OO(UMNInterstitalAd.TAG, "插屏广告 onShowError");
                    }
                });
            } else {
                oO00o00O.OooO0O0("广告暂未加载成功");
                oO00o00.OooO00o oooO00o = oO00o00.OooO00o.SHOW_ERROR;
                ErrorInfo errorInfo = new ErrorInfo(oooO00o.OooO00o(), oooO00o.OooO0O0());
                errorInfo.object = this.manager.OooO00o().OooOO0O;
                this.exportCallBack.OooO0O0(this.manager.OooO00o(), errorInfo);
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0("插屏广告展示异常：" + e.getMessage());
        }
    }
}
