package com.meishu.sdk.platform.gdt.image;

import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15915a;
import com.meishu.sdk.core.utils.LogUtil;
import com.p1274qq.p1275e.ads.nativ.NativeADEventListener;
import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeAdEventListenerImpl implements NativeADEventListener {
    private static final String TAG = "GDTNativeAdEventListene";
    private GDTImageAdDataAdapter adDataAdapter;
    private InterfaceC15915a nativeADEventListener;

    public GDTNativeAdEventListenerImpl(GDTImageAdDataAdapter gDTImageAdDataAdapter, InterfaceC15915a interfaceC15915a) {
        this.adDataAdapter = gDTImageAdDataAdapter;
        this.nativeADEventListener = interfaceC15915a;
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADClicked() {
        InterfaceC15915a interfaceC15915a = this.nativeADEventListener;
        if (interfaceC15915a != null) {
            interfaceC15915a.onAdClicked();
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADError(AdError adError) {
        StringBuilder sbM71655a = C15897a.m71655a("onADError, code: ");
        sbM71655a.append(adError.getErrorCode());
        sbM71655a.append(", msg: ");
        sbM71655a.append(adError.getErrorMsg());
        LogUtil.m71802e(TAG, sbM71655a.toString());
        if (this.adDataAdapter.getAdListener() != null) {
            this.adDataAdapter.getAdListener().onNoAD(adError);
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADExposed() {
        if (this.adDataAdapter.getAdListener() != null) {
            this.adDataAdapter.getAdListener().onAdExposure();
        }
    }

    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public void onADStatusChanged() {
        LogUtil.m71801d(TAG, "onADStatusChanged: ");
    }
}
