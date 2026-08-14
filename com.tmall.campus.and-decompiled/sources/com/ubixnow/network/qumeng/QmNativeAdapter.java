package com.ubixnow.network.qumeng;

import android.content.Context;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.adtype.nativead.custom.UMNCustomNativeAdapter;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.ooooo.o0000O;
import com.ubixnow.ooooo.o000O;
import com.ubixnow.ooooo.o000O00;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class QmNativeAdapter extends UMNCustomNativeAdapter {
    private WeakReference<Context> OooO00o;

    private void OooO00o(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        QmNativeExpressAd qmNativeExpressAd = new QmNativeExpressAd(this.OooO00o.get(), uMNNativeParams, o0000o.OooO00o.OooO0o0, this.nativeInfo);
        this.customNativeAd = qmNativeExpressAd;
        qmNativeExpressAd.loadAd(this.loadListener);
    }

    private void OooO0O0(UMNNativeParams uMNNativeParams, o0000O o0000o) {
        QmNativeAd qmNativeAd = new QmNativeAd(this.OooO00o.get(), "3", o0000o.OooO00o.OooO0o0, this.nativeInfo);
        this.customNativeAd = qmNativeAd;
        qmNativeAd.loadNativeAd(this.loadListener);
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
        this.OooO00o = new WeakReference<>(context);
        QmInitManager.getInstance().initSDK(context, o0000o, new o000O() { // from class: com.ubixnow.network.qumeng.QmNativeAdapter.1
            @Override // com.ubixnow.ooooo.o000O
            public void onError(Throwable th) {
                o000O00 o000o00 = QmNativeAdapter.this.loadListener;
                if (o000o00 != null) {
                    o000o00.onNoAdError(QmInitManager.getErrorInfo(th.getMessage()).setInfo((Object) QmNativeAdapter.this.nativeInfo));
                }
            }

            @Override // com.ubixnow.ooooo.o000O
            public void onSuccess() {
                QmNativeAdapter.this.loadAd(o0000o);
            }
        });
    }
}
