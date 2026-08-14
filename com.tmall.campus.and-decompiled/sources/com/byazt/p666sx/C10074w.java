package com.byazt.p666sx;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9921h;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sx.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2240, 80})
public class C10074w implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdNative.RewardVideoAdListener f45498vf;

    public C10074w(TTAdNative.RewardVideoAdListener rewardVideoAdListener) {
        this.f45498vf = rewardVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        ValueSet valueSetM33661a;
        if (this.f45498vf != null && (valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a()) != null) {
            switch (valueSetM33661a.intValue(-99999987)) {
                case 124101:
                    this.f45498vf.onError(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                    break;
                case 124102:
                    this.f45498vf.onRewardVideoAdLoad(new C9921h(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                    break;
                case 124103:
                    this.f45498vf.onRewardVideoCached(new C9921h(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                    break;
                case 124104:
                    this.f45498vf.onRewardVideoCached();
                    break;
            }
        }
        return null;
    }
}
