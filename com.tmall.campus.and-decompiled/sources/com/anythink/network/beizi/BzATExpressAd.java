package com.anythink.network.beizi;

import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.beizi.fusion.NativeAd;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BzATExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19250a = BzATExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private NativeAd f19251b;

    /* JADX INFO: renamed from: c */
    private final View f19252c;

    public BzATExpressAd(NativeAd nativeAd, View view) {
        this.f19251b = nativeAd;
        this.f19252c = view;
        m16129a();
    }

    /* JADX INFO: renamed from: a */
    private void m16129a() {
        if (this.f19251b != null) {
            setNetworkInfoMap(BzATInitManager.getInstance().m16138a(this.f19251b.getCustomExtraJsonData(), (Map<String, Object>) null));
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeAd nativeAd = this.f19251b;
        if (nativeAd != null) {
            nativeAd.destroy();
            this.f19251b = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.f19252c;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onResume() {
        NativeAd nativeAd = this.f19251b;
        if (nativeAd != null) {
            nativeAd.resume();
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }
}
