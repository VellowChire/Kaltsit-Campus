package com.byazt.rly;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9917a;
import com.byazt.p652sh.C9925lg;
import com.byazt.p652sh.C9928vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rly.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1394, 63})
public class C9781a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTAdNative.CSJSplashAdListener f44015vf;

    public C9781a(TTAdNative.CSJSplashAdListener cSJSplashAdListener) {
        this.f44015vf = cSJSplashAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f44015vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 114102:
                this.f44015vf.onSplashLoadSuccess(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 114103:
                this.f44015vf.onSplashLoadFail(new C9928vf(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            case 114104:
                this.f44015vf.onSplashRenderSuccess(new C9917a((Function) valueSetM33661a.objectValue(0, Function.class)));
                return null;
            case 114105:
                this.f44015vf.onSplashRenderFail(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))), new C9928vf(C9925lg.m47917vf(valueSetM33661a.objectValue(1, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
