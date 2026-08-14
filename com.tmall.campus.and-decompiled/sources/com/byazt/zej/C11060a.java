package com.byazt.zej;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zej.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1557, 63})
public class C11060a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationInterstitialFullAdListener f50729vf;

    public C11060a(IMediationInterstitialFullAdListener iMediationInterstitialFullAdListener) {
        this.f50729vf = iMediationInterstitialFullAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50729vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 131101:
                this.f50729vf.onAdShow();
                return null;
            case 131102:
                this.f50729vf.onAdVideoBarClick();
                return null;
            case 131103:
                this.f50729vf.onAdClose();
                return null;
            case 131104:
                this.f50729vf.onVideoComplete();
                return null;
            case 131105:
                this.f50729vf.onSkippedVideo();
                return null;
            case 131106:
                this.f50729vf.onInterstitialFullShowFail(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            case 131107:
                this.f50729vf.onVideoError();
                return null;
            case 131108:
                this.f50729vf.onAdOpened();
                return null;
            case 131109:
                this.f50729vf.onAdLeftApplication();
                return null;
            case 131110:
                this.f50729vf.onRewardVerify((Bundle) valueSetM33661a.objectValue(0, Bundle.class));
                return null;
            default:
                return null;
        }
    }
}
