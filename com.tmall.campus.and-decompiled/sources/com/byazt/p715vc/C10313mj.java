package com.byazt.p715vc;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationShakeViewListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vc.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1778, 120})
public class C10313mj implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final MediationShakeViewListener f46887vf;

    public C10313mj(MediationShakeViewListener mediationShakeViewListener) {
        this.f46887vf = mediationShakeViewListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46887vf != null && C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987) == 270012) {
            this.f46887vf.onDismissed();
        }
        return null;
    }
}
