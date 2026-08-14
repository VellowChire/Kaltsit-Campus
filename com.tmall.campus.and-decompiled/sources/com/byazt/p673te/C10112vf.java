package com.byazt.p673te;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p666sx.C10073vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.mediation.IMediationDrawTokenInfo;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.te.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1523, 16})
public class C10112vf implements IMediationDrawTokenInfo {

    /* JADX INFO: renamed from: vf */
    private final Function<SparseArray<Object>, Object> f45584vf;

    public C10112vf(Function<SparseArray<Object>, Object> function) {
        this.f45584vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationDrawTokenInfo
    public void loadDrawAdByAdm(String str, TTAdNative.DrawFeedAdListener drawFeedAdListener) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 270031);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, str);
        sparseArray.put(1, new C10073vf(drawFeedAdListener));
        this.f45584vf.apply(sparseArray);
    }
}
