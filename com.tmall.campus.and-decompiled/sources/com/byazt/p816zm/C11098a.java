package com.byazt.p816zm;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p715vc.C10310a;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationAdDislike;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zm.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1135, 63})
public class C11098a implements MediationAdDislike {

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f50877vf;

    public C11098a(Function<SparseArray<Object>, Object> function) {
        this.f50877vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationAdDislike
    public void showDislikeDialog() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 270032);
        sparseArray.put(-99999985, Void.class);
        this.f50877vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.MediationAdDislike
    public void setDislikeCallback(IMediationDislikeCallback iMediationDislikeCallback) {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 270033);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, new C10310a(iMediationDislikeCallback));
        this.f50877vf.apply(sparseArray);
    }
}
