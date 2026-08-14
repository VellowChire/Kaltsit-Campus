package com.meishu.sdk.platform.gdt.media;

import android.content.Context;
import com.meishu.sdk.core.p1175ad.media.InterfaceC15921a;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedAD;

/* JADX INFO: loaded from: classes5.dex */
public class GDTNativeMediaAdWrapper {
    private NativeUnifiedAD nativeMediaAd;

    public GDTNativeMediaAdWrapper(Context context, String str, String str2, InterfaceC15921a interfaceC15921a) {
        this.nativeMediaAd = new NativeUnifiedAD(context, str2, new GDTNativeAdListenerImpl(interfaceC15921a));
    }

    public void loadAD() {
        this.nativeMediaAd.loadData(1);
    }
}
