package com.anythink.core.common.p145l.p152e.p153a;

import android.view.View;
import com.anythink.core.api.ATNativeAdCustomRender;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p145l.InterfaceC4824b;

/* JADX INFO: renamed from: com.anythink.core.common.l.e.a.g */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4843g extends ATNativeAdInfo {
    /* JADX INFO: renamed from: a */
    View mo10996a(int i, int i2, ATShakeViewListener aTShakeViewListener);

    /* JADX INFO: renamed from: a */
    BaseAd mo10997a();

    /* JADX INFO: renamed from: a */
    void mo10998a(ATNativeAdCustomRender aTNativeAdCustomRender);

    /* JADX INFO: renamed from: a */
    void mo10999a(ATNativeAdInfo.AdController adController);

    /* JADX INFO: renamed from: a */
    void mo11000a(InterfaceC4824b interfaceC4824b);

    /* JADX INFO: renamed from: b */
    ATBaseAdAdapter mo11001b();

    /* JADX INFO: renamed from: c */
    ATNativeAdInfo.AdPrepareInfo mo11002c();

    /* JADX INFO: renamed from: d */
    ATNativeAdCustomRender mo11003d();
}
