package com.byazt.p715vc;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1778, 63})
public class C10310a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationDislikeCallback f46884vf;

    public C10310a(IMediationDislikeCallback iMediationDislikeCallback) {
        this.f46884vf = iMediationDislikeCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46884vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 268013:
                this.f46884vf.onSelected(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            case 268014:
                this.f46884vf.onCancel();
                return null;
            case 268015:
                this.f46884vf.onShow();
                return null;
            default:
                return null;
        }
    }
}
