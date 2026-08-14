package com.byazt.hdp;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9917a;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hdp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 872, 16})
public class C8113vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final CSJSplashAd.SplashAdListener f35081vf;

    public C8113vf(CSJSplashAd.SplashAdListener splashAdListener) {
        this.f35081vf = splashAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f35081vf != null && sparseArray != null) {
            ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
            switch (valueSetM33661a.intValue(-99999987)) {
                case 111101:
                    this.f35081vf.onSplashAdShow(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                    break;
                case 111102:
                    this.f35081vf.onSplashAdClick(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                    break;
                case 111103:
                    this.f35081vf.onSplashAdClose(new C9917a(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))), valueSetM33661a.intValue(1));
                    break;
            }
        }
        return null;
    }
}
