package com.ubixnow.network.baidu;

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

/* JADX INFO: loaded from: classes7.dex */
public class BdNativeAdapter extends UMNCustomNativeAdapter {
    private final String OooO00o = this.customTag + BdNativeAdapter.class.getName();
    public WeakReference<Context> OooO0O0;

    private void OooO00o(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        BdNativeExpressAd bdNativeExpressAd = new BdNativeExpressAd(this.OooO0O0.get(), uMNNativeParams, o0000o.OooO00o.OooO0o0, this.nativeInfo);
        this.customNativeAd = bdNativeExpressAd;
        bdNativeExpressAd.loadAd(this.nativeInfo, this.loadListener);
    }

    private void OooO0O0(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        BdNativeAd bdNativeAd = new BdNativeAd(this.OooO0O0.get(), uMNNativeParams, o0000o.OooO00o.OooO0o0, this.nativeInfo);
        this.customNativeAd = bdNativeAd;
        bdNativeAd.loadAd("3", this.loadListener, this.nativeInfo);
    }

    public void loadAd(o0000O o0000o) {
        BaseDevConfig baseDevConfig = this.mBaseAdConfig.OooO0o0;
        if (baseDevConfig instanceof UMNNativeParams) {
            UMNNativeParams uMNNativeParams = (UMNNativeParams) baseDevConfig;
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
            BdInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.baidu.BdNativeAdapter.1
                @Override // com.ubixnow.ooooo.o000O
                public void onError(Throwable th) {
                    o000O00 o000o00 = BdNativeAdapter.this.loadListener;
                    if (o000o00 != null) {
                        o000o00.onNoAdError(new ErrorInfo("500041", BdInitManager.getInstance().getName() + oO00o00.ubix_initError_msg + th.getMessage()).setInfo((Object) BdNativeAdapter.this.nativeInfo));
                    }
                }

                @Override // com.ubixnow.ooooo.o000O
                public void onSuccess() {
                    BdNativeAdapter.this.loadAd(o0000o);
                }
            });
            return;
        }
        o000O00 o000o00 = this.loadListener;
        if (o000o00 != null) {
            o000o00.onNoAdError(new ErrorInfo(oO00o00.ubix_appIdorPlaceIdNull, BdInitManager.getInstance().getName() + oO00o00.ubix_appIdorPlaceIdNull_msg).setInfo((Object) this.nativeInfo));
        }
    }
}
