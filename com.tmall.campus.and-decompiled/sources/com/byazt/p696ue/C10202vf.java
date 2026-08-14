package com.byazt.p696ue;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.ue.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1448, 16})
public class C10202vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdDislike.DislikeInteractionCallback f46138vf;

    public C10202vf(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        this.f46138vf = dislikeInteractionCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46138vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 244101:
                this.f46138vf.onShow();
                return null;
            case 244102:
                this.f46138vf.onSelected(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1), valueSetM33661a.booleanValue(2));
                return null;
            case 244103:
                this.f46138vf.onCancel();
                return null;
            default:
                return null;
        }
    }
}
