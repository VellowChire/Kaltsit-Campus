package com.byazt.p603qd;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1720, 16})
public class C9571vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTDrawFeedAd.DrawVideoListener f42944vf;

    public C9571vf(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.f42944vf = drawVideoListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f42944vf == null) {
            return null;
        }
        switch (C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987)) {
            case 171101:
                this.f42944vf.onClick();
                return null;
            case 171102:
                this.f42944vf.onClickRetry();
                return null;
            default:
                return null;
        }
    }
}
