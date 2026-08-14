package com.byazt.p770xk;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9924l;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xk.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 18, 16})
public class C10741vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public final TTNativeAd.AdInteractionListener f49153a;

    /* JADX INFO: renamed from: vf */
    public final ValueSet f49154vf = C7714t.f32900vf;

    public C10741vf(TTNativeAd.AdInteractionListener adInteractionListener) {
        this.f49153a = adInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f49153a == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 141101:
                this.f49153a.onAdClicked((View) valueSetM33661a.objectValue(0, View.class), new C9924l(C9925lg.m47917vf(valueSetM33661a.objectValue(1, Object.class))));
                return null;
            case 141102:
                this.f49153a.onAdCreativeClick((View) valueSetM33661a.objectValue(0, View.class), new C9924l(C9925lg.m47917vf(valueSetM33661a.objectValue(1, Object.class))));
                return null;
            case 141103:
                this.f49153a.onAdShow(new C9924l(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
