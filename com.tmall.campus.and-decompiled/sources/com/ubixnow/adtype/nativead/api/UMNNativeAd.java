package com.ubixnow.adtype.nativead.api;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAdapter;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O00O;
import com.ubixnow.ooooo.o000Oo0;
import com.ubixnow.ooooo.o00O0O;
import com.ubixnow.ooooo.o0O0o;
import com.ubixnow.ooooo.o0oOOo;
import com.ubixnow.ooooo.o0ooOOo;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oo000o;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class UMNNativeAd extends o000Oo0 {
    public static final String TAG = "----ubixnative_in";
    private oo000o exportCallBack = new oo000o();
    private o00O0O manager;
    private UMNNativeParams nativeParams;

    public UMNNativeAd(Context context, UMNNativeParams uMNNativeParams, UMNNativeListener uMNNativeListener) {
        oO00o00O.OooO0OO(TAG, "pub_height:" + uMNNativeParams.height + "pub_width:" + uMNNativeParams.width + " slotId: " + uMNNativeParams.slotId);
        this.exportCallBack.OooOOOO = uMNNativeListener;
        this.nativeParams = uMNNativeParams;
        this.devConfig = uMNNativeParams;
        if (context != null && BaseUtils.getContext() == null) {
            BaseUtils.init(context.getApplicationContext());
        }
        if (context == null || !(context instanceof Activity)) {
            this.manager = new o00O0O(BaseUtils.getContext(), uMNNativeParams);
        } else {
            this.manager = new o00O0O(context, uMNNativeParams);
        }
        this.f73785ad = this.manager.OooO00o(getEcpmInfo());
        this.baseAdManager = this.manager;
    }

    public void destroy() {
        oO00o00O.OooO0OO(TAG, "NativeAd 开发者调用destroy方法");
        o00O0O o00o0o = this.manager;
        if (o00o0o != null) {
            o00o0o.OooO0OO();
        }
    }

    public boolean isValid() {
        oO00o00O.OooO0OO(TAG, "NativeAd 开发者调用isValid方法");
        o00O0O o00o0o = this.manager;
        if (o00o0o != null) {
            return o00o0o.OooO0oO();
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
        oO00o00O.OooO0Oo("开始请求信息流广告 slot_id:" + this.nativeParams.slotId);
        o0ooOOo o0ooooo = new o0ooOOo() { // from class: com.ubixnow.adtype.nativead.api.UMNNativeAd.1
            @Override // com.ubixnow.ooooo.o000O00
            public void onAdCacheSuccess(o000O00O o000o00o) {
                o000o00o.renderType = UMNNativeAd.this.nativeParams.adStyle;
                oO00o00O.OooO0Oo("NativeAd onAdCacheSuccess");
                UMNNativeAd.this.exportCallBack.OooO00o(UMNNativeAd.this.manager.OooO00o(), o000o00o);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdDataLoaded(o000O00O o000o00o) {
                oO00o00O.OooO0OO(UMNNativeAd.TAG, "NativeAd onAdDataLoaded:");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onAdRenderFail(ErrorInfo errorInfo) {
                oO00o00O.OooO0O0(UMNNativeAd.TAG, "NativeAd onAdRenderFail");
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onNoAdError(ErrorInfo errorInfo) {
                if (errorInfo != null) {
                    oO00o00O.OooO0Oo("NativeAd onNoAdError code:" + errorInfo.code + " msg:" + errorInfo.msg);
                }
                UMNNativeAd.this.exportCallBack.OooO00o(UMNNativeAd.this.manager.OooO00o(), errorInfo);
            }

            @Override // com.ubixnow.ooooo.o000O00
            public void onTimeout() {
                oO00o00O.OooO0O0(UMNNativeAd.TAG, "总超时时间到 达到检测条件");
                UMNNativeAd.this.manager.OooO0o0();
                o000O00O o000o00oOooO00o = UMNNativeAd.this.manager.OooO00o(new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                if (o000o00oOooO00o == null) {
                    UMNNativeAd.this.exportCallBack.OooO00o(UMNNativeAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000oO, oO00o00.ubix_request_timeout_msg));
                    return;
                }
                try {
                    ((UMNCustomNativeAdapter) o000o00oOooO00o.getAbsBaseAdapter()).nativeInfo.renderType = UMNNativeAd.this.nativeParams.adStyle;
                    UMNNativeAd.this.exportCallBack.OooO00o(UMNNativeAd.this.manager.OooO00o(), ((UMNCustomNativeAdapter) o000o00oOooO00o.getAbsBaseAdapter()).nativeInfo);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    UMNNativeAd.this.exportCallBack.OooO00o(UMNNativeAd.this.manager.OooO00o(), new ErrorInfo(o0O0o.o0000O0O, oO00o00.ubix_return_error_msg));
                }
            }
        };
        if (strArrIsCanLoadAd != null) {
            o0ooooo.onNoAdError(new ErrorInfo(strArrIsCanLoadAd[0], strArrIsCanLoadAd[1]));
            return;
        }
        UMNNativeParams uMNNativeParams = this.nativeParams;
        int i = uMNNativeParams.adStyle;
        if (i == 2 || i == 1) {
            this.manager.OooO00o(o0ooooo, uMNNativeParams);
            return;
        }
        HashMap map = new HashMap();
        map.put(o0O0o.o000o000, o0O0o.OooOoO0);
        map.put(o0O0o.o000OOo0, this.manager.OooO0o0.OooO0oO);
        map.put(o0O0o.o0OoO0o, this.manager.OooO0o0.OooO00o);
        if (!TextUtils.isEmpty(this.manager.OooO0o0.OooOo0O)) {
            map.put(o0O0o.o00Oo000, this.manager.OooO0o0.OooOo0O + "");
        }
        if (!TextUtils.isEmpty(this.manager.OooO0o0.OooOo0o)) {
            map.put(o0O0o.o00Oo00, this.manager.OooO0o0.OooOo0o + "");
        }
        map.put("ad_type", this.manager.OooO0o0.OooO0O0);
        String str = "渲染方式不存在,设置的渲染方式为：" + this.nativeParams.adStyle;
        map.put(o0O0o.o000o0O0, str);
        o0oOOo.OooO00o(o0O0o.OooOOO, map);
        o0ooooo.onNoAdError(new ErrorInfo(o0O0o.OooOoO0, str));
    }
}
