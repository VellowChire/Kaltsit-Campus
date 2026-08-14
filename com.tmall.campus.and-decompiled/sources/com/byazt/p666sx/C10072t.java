package com.byazt.p666sx;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9919fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sx.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2240, 15})
public class C10072t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdNative.FullScreenVideoAdListener f45496vf;

    public C10072t(TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        this.f45496vf = fullScreenVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f45496vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 132101:
                this.f45496vf.onError(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            case 132102:
                this.f45496vf.onFullScreenVideoAdLoad(new C9919fo((Function) valueSetM33661a.objectValue(0, Function.class)));
                return null;
            case 132103:
                this.f45496vf.onFullScreenVideoCached(new C9919fo((Function) valueSetM33661a.objectValue(0, Function.class)));
                return null;
            case 132104:
                this.f45496vf.onFullScreenVideoCached();
                return null;
            default:
                return null;
        }
    }
}
