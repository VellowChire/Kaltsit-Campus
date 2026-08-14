package com.byazt.zej;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9925lg;
import com.byazt.p673te.C10111t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.IMediationNativeAdTokenCallback;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zej.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1557, 15})
public class C11063t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationNativeAdTokenCallback f50732vf;

    public C11063t(IMediationNativeAdTokenCallback iMediationNativeAdTokenCallback) {
        this.f50732vf = iMediationNativeAdTokenCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50732vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 270026:
                this.f50732vf.onAdTokenLoaded(valueSetM33661a.stringValue(0), new C10111t(C9925lg.m47917vf(valueSetM33661a.objectValue(1, Object.class))));
                return null;
            case 270027:
                this.f50732vf.onAdTokenLoadedFail(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
