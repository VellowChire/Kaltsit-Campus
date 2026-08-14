package com.byazt.hdp;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9917a;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hdp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 872, 63})
public class C8112a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final CSJSplashAd.SplashCardListener f35080vf;

    public C8112a(CSJSplashAd.SplashCardListener splashCardListener) {
        this.f35080vf = splashCardListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f35080vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 112102:
                this.f35080vf.onSplashCardClick();
                return null;
            case 112103:
                this.f35080vf.onSplashCardClose();
                return null;
            case 121201:
                this.f35080vf.onSplashCardReadyToShow(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
