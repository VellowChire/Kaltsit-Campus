package com.byazt.p525mm;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9925lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationAdDislike;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mm.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2446, 63})
public class C8958a implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final MediationAdDislike f39798vf;

    public C8958a(MediationAdDislike mediationAdDislike) {
        this.f39798vf = mediationAdDislike;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f39798vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 270032:
                this.f39798vf.showDislikeDialog();
                return null;
            case 270033:
                this.f39798vf.setDislikeCallback(new C8959vf(C9925lg.m47917vf(valueSetM33661a.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
