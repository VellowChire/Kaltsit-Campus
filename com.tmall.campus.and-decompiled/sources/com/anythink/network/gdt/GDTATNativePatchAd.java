package com.anythink.network.gdt;

import android.content.Context;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATNativePatchAd extends GDTATNativeAd {
    public GDTATNativePatchAd(Context context, NativeUnifiedADData nativeUnifiedADData, int i, int i2, int i3, boolean z) {
        super(context, nativeUnifiedADData, i, i2, i3, z);
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.IATThirdPartyMaterial
    public int getNativeType() {
        return 2;
    }
}
