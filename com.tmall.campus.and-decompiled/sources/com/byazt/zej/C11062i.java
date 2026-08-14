package com.byazt.zej;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationAppDialogClickListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zej.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1557, 73})
public class C11062i implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final MediationAppDialogClickListener f50731vf;

    public C11062i(MediationAppDialogClickListener mediationAppDialogClickListener) {
        this.f50731vf = mediationAppDialogClickListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50731vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        if (valueSetM33661a.intValue(-99999987) == 270025) {
            this.f50731vf.onButtonClick(valueSetM33661a.intValue(0));
        }
        return null;
    }
}
