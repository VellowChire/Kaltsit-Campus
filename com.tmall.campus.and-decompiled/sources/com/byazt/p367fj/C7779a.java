package com.byazt.p367fj;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 937, 63})
public class C7779a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTFeedAd.VideoRewardListener f33258vf;

    public C7779a(TTFeedAd.VideoRewardListener videoRewardListener) {
        this.f33258vf = videoRewardListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f33258vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        if (valueSetM33661a.intValue(-99999987) == 163101) {
            this.f33258vf.onFeedRewardCountDown(valueSetM33661a.intValue(0));
        }
        return null;
    }
}
