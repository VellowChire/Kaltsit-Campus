package com.byazt.p715vc;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p816zm.C11100vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationNativeToBannerListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vc.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1778, 15})
public class C10314t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationNativeToBannerListener f46888vf;

    public C10314t(IMediationNativeToBannerListener iMediationNativeToBannerListener) {
        this.f46888vf = iMediationNativeToBannerListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46888vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        if (valueSetM33661a.intValue(-99999987) != 266013) {
            return null;
        }
        return this.f46888vf.getMediationBannerViewFromNativeAd(new C11100vf(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
    }
}
