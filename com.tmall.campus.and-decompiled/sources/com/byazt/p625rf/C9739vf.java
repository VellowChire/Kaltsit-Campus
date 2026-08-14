package com.byazt.p625rf;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rf.vf */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1305, 16})
public class C9739vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public final TTFullScreenVideoAd.FullScreenVideoAdInteractionListener f43810a;

    /* JADX INFO: renamed from: vf */
    public ValueSet f43811vf = C7714t.f32900vf;

    public C9739vf(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.f43810a = fullScreenVideoAdInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f43810a == null) {
            return null;
        }
        switch (C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987)) {
            case 131101:
                this.f43810a.onAdShow();
                return null;
            case 131102:
                this.f43810a.onAdVideoBarClick();
                return null;
            case 131103:
                this.f43810a.onAdClose();
                return null;
            case 131104:
                this.f43810a.onVideoComplete();
                return null;
            case 131105:
                this.f43810a.onSkippedVideo();
                return null;
            default:
                return null;
        }
    }
}
