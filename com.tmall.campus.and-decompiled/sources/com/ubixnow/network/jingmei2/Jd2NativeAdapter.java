package com.ubixnow.network.jingmei2;

import android.content.Context;
import android.text.TextUtils;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAdapter;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import com.ubixnow.ooooo.oO00o00;
import com.ubixnow.ooooo.oO00o00O;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class Jd2NativeAdapter extends UMNCustomNativeAdapter {
    private final String OooO00o = this.customTag + Jd2NativeAdapter.class.getSimpleName();
    public WeakReference<Context> OooO0O0;

    private void OooO00o(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        WeakReference<Context> weakReference = this.OooO0O0;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        new Jd2NativeExpressAd(this.OooO0O0.get(), uMNNativeParams, o0000o.OooO00o.OooO0o0, this.nativeInfo).loadAd(this.OooO0O0.get(), this.nativeInfo, this.loadListener);
    }

    private void OooO0O0(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        new Jd2NativeAd(this.OooO0O0.get(), uMNNativeParams, o0000o.OooO00o.OooO0o0, this.nativeInfo).loadAd(this.nativeInfo, this.loadListener);
    }

    public void loadAd(o0000O o0000o) {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNNativeParams) {
            UMNNativeParams uMNNativeParams = (UMNNativeParams) baseDevConfig;
            oO00o00O.OooO0O0(this.OooO00o, "---adStyle: " + uMNNativeParams.adStyle);
            if (uMNNativeParams.adStyle == 1) {
                OooO0O0(uMNNativeParams, o0000o);
            } else {
                OooO00o(uMNNativeParams, o0000o);
            }
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, final o0000O o0000o, Object... objArr) {
        createNativeInfo(o0000o);
        this.OooO0O0 = new WeakReference<>(context);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && objArr != null) {
            Jd2InitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.jingmei2.Jd2NativeAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = Jd2NativeAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Jd2InitManager.getInstance();
                        sb.append(Jd2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.onNoAdError(new ErrorInfo("500041", sb.toString()).setInfo((Object) Jd2NativeAdapter.this.nativeInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    Jd2NativeAdapter.this.loadAd(o0000o);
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
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, sb.toString()).setInfo((Object) this.nativeInfo));
        }
    }
}
