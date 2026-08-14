package com.byazt.p807zd;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zd.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 177, 15})
public class C11056t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public final TTNativeExpressAd.ExpressVideoAdListener f50709a;

    /* JADX INFO: renamed from: vf */
    public final ValueSet f50710vf = C7714t.f32900vf;

    public C11056t(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.f50709a = expressVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50709a == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 152101:
                this.f50709a.onVideoLoad();
                return null;
            case 152102:
                this.f50709a.onVideoError(valueSetM33661a.intValue(0), valueSetM33661a.intValue(1));
                return null;
            case 152103:
                this.f50709a.onVideoAdStartPlay();
                return null;
            case 152104:
                this.f50709a.onVideoAdPaused();
                return null;
            case 152105:
                this.f50709a.onVideoAdContinuePlay();
                return null;
            case 152106:
                this.f50709a.onProgressUpdate(valueSetM33661a.longValue(0), valueSetM33661a.longValue(1));
                return null;
            case 152107:
                this.f50709a.onVideoAdComplete();
                return null;
            case 152108:
                this.f50709a.onClickRetry();
                return null;
            default:
                return null;
        }
    }
}
