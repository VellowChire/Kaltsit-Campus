package com.byazt.zej;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p366fi.C7769a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zej.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1557, 71})
public class C11061dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationPreloadRequestInfo f50730vf;

    public C11061dt(IMediationPreloadRequestInfo iMediationPreloadRequestInfo) {
        this.f50730vf = iMediationPreloadRequestInfo;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50730vf == null) {
            return null;
        }
        switch (C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987)) {
            case 271044:
                return Integer.class.cast(Integer.valueOf(this.f50730vf.getAdType()));
            case 271045:
                SparseArray<Object> sparseArrayM34233vf = C7769a.m34233vf(this.f50730vf.getAdSlot());
                return sparseArrayM34233vf != null ? sparseArrayM34233vf : new SparseArray();
            case 271046:
                return this.f50730vf.getPrimeRitList();
            default:
                return C7714t.f32899t.apply(sparseArray);
        }
    }
}
