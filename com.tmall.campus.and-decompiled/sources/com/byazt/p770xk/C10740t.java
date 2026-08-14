package com.byazt.p770xk;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xk.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 18, 15})
public class C10740t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTNativeAd.ExpressRenderListener f49152vf;

    public C10740t(TTNativeAd.ExpressRenderListener expressRenderListener) {
        this.f49152vf = expressRenderListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f49152vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        if (valueSetM33661a.intValue(-99999987) == 142101) {
            this.f49152vf.onRenderSuccess((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.floatValue(1), valueSetM33661a.floatValue(2), valueSetM33661a.booleanValue(3));
        }
        return null;
    }
}
