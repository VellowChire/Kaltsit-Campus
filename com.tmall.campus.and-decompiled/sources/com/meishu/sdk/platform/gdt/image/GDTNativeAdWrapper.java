package com.meishu.sdk.platform.gdt.image;

import android.content.Context;
import com.meishu.sdk.core.p1175ad.image.InterfaceC15916b;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedAD;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeAdWrapper {
    private NativeUnifiedAD nativeUnifiedAD;

    public GDTNativeAdWrapper(Context context, String str, String str2, InterfaceC15916b interfaceC15916b) {
        this.nativeUnifiedAD = new NativeUnifiedAD(context, str2, new GDTNativeAdListenerImpl(interfaceC15916b));
    }

    public void loadData() {
        this.nativeUnifiedAD.loadData(1);
    }
}
