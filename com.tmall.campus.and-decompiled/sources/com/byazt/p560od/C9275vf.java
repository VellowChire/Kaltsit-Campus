package com.byazt.p560od;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.od.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1925, 16})
public class C9275vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTRewardVideoAd.RewardAdInteractionListener f41184vf;

    public C9275vf(TTRewardVideoAd.RewardAdInteractionListener rewardAdInteractionListener) {
        this.f41184vf = rewardAdInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f41184vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 121101:
                this.f41184vf.onAdShow();
                return null;
            case 121102:
                this.f41184vf.onAdVideoBarClick();
                return null;
            case 121103:
                this.f41184vf.onAdClose();
                return null;
            case 121104:
                this.f41184vf.onVideoComplete();
                return null;
            case 121105:
                this.f41184vf.onVideoError();
                return null;
            case 121106:
                this.f41184vf.onRewardVerify(valueSetM33661a.booleanValue(0), valueSetM33661a.intValue(1), valueSetM33661a.stringValue(2), valueSetM33661a.intValue(3), valueSetM33661a.stringValue(4));
                return null;
            case 121107:
                this.f41184vf.onRewardArrived(valueSetM33661a.booleanValue(0), valueSetM33661a.intValue(1), (Bundle) valueSetM33661a.objectValue(2, Bundle.class));
                return null;
            case 121108:
                this.f41184vf.onSkippedVideo();
                return null;
            default:
                return null;
        }
    }
}
