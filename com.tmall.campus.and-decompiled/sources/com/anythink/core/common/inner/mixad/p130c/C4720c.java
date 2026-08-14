package com.anythink.core.common.inner.mixad.p130c;

import android.view.View;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.IATThirdPartyMaterial;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p145l.InterfaceC4824b;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4720c implements InterfaceC4843g {

    /* JADX INFO: renamed from: a */
    private final BaseAd f14004a;

    /* JADX INFO: renamed from: b */
    private IATThirdPartyMaterial f14005b;

    /* JADX INFO: renamed from: c */
    private ATNativeAdInfo.AdPrepareInfo f14006c;

    /* JADX INFO: renamed from: d */
    private ATNativeAdInfo.AdController f14007d;

    /* JADX INFO: renamed from: e */
    private ATNativeAdCustomRender f14008e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4824b f14009f;

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: b */
    public final ATBaseAdAdapter mo11001b() {
        return null;
    }

    public C4720c(BaseAd baseAd) {
        this.f14004a = baseAd;
    }

    @Override // com.anythink.core.api.ATNativeAdInfo
    public final IATThirdPartyMaterial getAdMaterial() {
        BaseAd baseAd = this.f14004a;
        if (baseAd == null) {
            return null;
        }
        if (this.f14005b == null) {
            this.f14005b = new C4721d(baseAd, this);
        }
        return this.f14005b;
    }

    @Override // com.anythink.core.api.ATNativeAdInfo
    public final void prepare(ATNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        this.f14006c = adPrepareInfo;
    }

    @Override // com.anythink.core.api.ATNativeAdInfo
    public final ATNativeAdInfo.AdController getAdController() {
        return this.f14007d;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: a */
    public final void mo10999a(ATNativeAdInfo.AdController adController) {
        this.f14007d = adController;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: a */
    public final BaseAd mo10997a() {
        return this.f14004a;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: c */
    public final ATNativeAdInfo.AdPrepareInfo mo11002c() {
        return this.f14006c;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: d */
    public final ATNativeAdCustomRender mo11003d() {
        return this.f14008e;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: a */
    public final void mo10998a(ATNativeAdCustomRender aTNativeAdCustomRender) {
        this.f14008e = aTNativeAdCustomRender;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: a */
    public final void mo11000a(InterfaceC4824b interfaceC4824b) {
        this.f14009f = interfaceC4824b;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4843g
    /* JADX INFO: renamed from: a */
    public final View mo10996a(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        View shakeView;
        BaseAd baseAd = this.f14004a;
        if (baseAd != null && (shakeView = baseAd.getShakeView(i, i2, aTShakeViewListener)) != null) {
            return shakeView;
        }
        InterfaceC4824b interfaceC4824b = this.f14009f;
        if (interfaceC4824b == null) {
            return null;
        }
        Object objMo11026a = interfaceC4824b.mo11026a(i, i2, aTShakeViewListener);
        if (objMo11026a instanceof View) {
            return (View) objMo11026a;
        }
        return null;
    }
}
