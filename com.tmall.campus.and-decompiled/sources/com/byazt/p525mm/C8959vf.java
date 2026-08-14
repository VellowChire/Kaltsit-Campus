package com.byazt.p525mm;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mm.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2446, 16})
public class C8959vf implements IMediationDislikeCallback {

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f39799vf;

    public C8959vf(Function<SparseArray<Object>, Object> function) {
        this.f39799vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback
    public void onSelected(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 268013);
        sparseArray.put(-99999985, Void.class);
        this.f39799vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback
    public void onCancel() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 268014);
        sparseArray.put(-99999985, Void.class);
        this.f39799vf.apply(sparseArray);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationDislikeCallback
    public void onShow() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999987, 268015);
        sparseArray.put(-99999985, Void.class);
        this.f39799vf.apply(sparseArray);
    }
}
