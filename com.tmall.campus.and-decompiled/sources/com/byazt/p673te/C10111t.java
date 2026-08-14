package com.byazt.p673te;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p666sx.C10069a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.IMediationNativeTokenInfo;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.te.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1523, 15})
public class C10111t implements IMediationNativeTokenInfo {

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f45583vf;

    public C10111t(Function<SparseArray<Object>, Object> function) {
        this.f45583vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationNativeTokenInfo
    public void loadNativeAdByAdm(String str, TTAdNative.FeedAdListener feedAdListener) {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(0, str);
        sparseArray.put(1, new C10069a(feedAdListener));
        sparseArray.put(-99999987, 270028);
        sparseArray.put(-99999985, Void.class);
        this.f45583vf.apply(sparseArray);
    }
}
