package com.anythink.network.lingye;

import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import p007cj.mobile.CJNativeExpress;

/* JADX INFO: loaded from: classes2.dex */
public class LyATExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19633a = LyATExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private CJNativeExpress f19634b;

    /* JADX INFO: renamed from: c */
    private final View f19635c;

    public LyATExpressAd(CJNativeExpress cJNativeExpress, View view) {
        this.f19634b = cJNativeExpress;
        this.f19635c = view;
        m16496a();
    }

    /* JADX INFO: renamed from: a */
    private void m16496a() {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        CJNativeExpress cJNativeExpress = this.f19634b;
        if (cJNativeExpress != null) {
            cJNativeExpress.destroy();
            this.f19634b = null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.f19635c;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void onResume() {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }
}
