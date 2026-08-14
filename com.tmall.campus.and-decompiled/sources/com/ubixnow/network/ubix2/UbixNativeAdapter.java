package com.ubixnow.network.ubix2;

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
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class UbixNativeAdapter extends UMNCustomNativeAdapter {
    private final String OooO00o = this.customTag + getClass().getSimpleName();
    private WeakReference<Context> OooO0O0;
    private o0000O OooO0OO;

    public void loadAd() {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNNativeParams) {
            UMNNativeParams uMNNativeParams = (UMNNativeParams) baseDevConfig;
            if (uMNNativeParams.adStyle == 1) {
                loadNative();
            } else {
                loadExpress(uMNNativeParams);
            }
        }
    }

    @Override // com.ubixnow.ooooo.o0O0ooO
    public void loadCustomAd(Context context, o0000O o0000o, Object... objArr) {
        this.OooO0O0 = new WeakReference<>(context);
        this.OooO0OO = o0000o;
        createNativeInfo(o0000o);
        if (!TextUtils.isEmpty(o0000o.OooO00o.OooO0Oo) && !TextUtils.isEmpty(o0000o.OooO00o.OooO0o0) && objArr != null) {
            Ubix2InitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.ubix2.UbixNativeAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = UbixNativeAdapter.this.loadListener;
                    if (o000o00 != null) {
                        StringBuilder sb = new StringBuilder();
                        Ubix2InitManager.getInstance();
                        sb.append(Ubix2InitManager.getName());
                        sb.append(oO00o00.ubix_initError_msg);
                        sb.append(th.getMessage());
                        o000o00.onNoAdError(new ErrorInfo("500041", sb.toString()).setInfo((Object) UbixNativeAdapter.this.nativeInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    UbixNativeAdapter.this.loadAd();
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            StringBuilder sb = new StringBuilder();
            Ubix2InitManager.getInstance();
            sb.append(Ubix2InitManager.getName());
            sb.append(oO00o00.ubix_appIdorPlaceIdNull_msg);
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, sb.toString()).setInfo((Object) this.nativeInfo));
        }
    }

    public void loadExpress(UMNNativeParams uMNNativeParams) {
        UbixNativeExpressAd ubixNativeExpressAd = new UbixNativeExpressAd(this.OooO0O0.get(), uMNNativeParams, this.OooO0OO.OooO00o.OooO0o0, this.nativeInfo);
        this.customNativeAd = ubixNativeExpressAd;
        ubixNativeExpressAd.loadAd(this.loadListener);
    }

    public void loadNative() {
        UbixNativeAd ubixNativeAd = new UbixNativeAd(this.OooO0O0.get());
        ubixNativeAd.loadAd(this.nativeInfo, this.adsSlotid, this.loadListener);
        this.customNativeAd = ubixNativeAd;
    }
}
