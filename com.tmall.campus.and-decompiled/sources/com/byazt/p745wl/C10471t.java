package com.byazt.p745wl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.evl.C7714t;
import com.byazt.p497lc.C8781vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wl.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UMID_NO_NETWORK_INIT, 15})
public class C10471t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final Bridge f47656vf;

    public C10471t(Bridge bridge) {
        this.f47656vf = bridge;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        Object objCall;
        if (sparseArray == null || this.f47656vf == null) {
            return C7714t.f32899t.apply(sparseArray);
        }
        int iIntValue = ((Integer) sparseArray.get(-99999987)).intValue();
        Class cls = (Class) sparseArray.get(-99999985);
        if (iIntValue == -99999977) {
            Bridge bridge = this.f47656vf;
            return (!(bridge instanceof C10468a) || (objCall = bridge.call(-99999977, C7714t.f32900vf, Object.class)) == null) ? this.f47656vf : objCall;
        }
        if (iIntValue == -99999986) {
            ValueSet valueSetValues = this.f47656vf.values();
            if (valueSetValues == null) {
                return null;
            }
            return new C10472vf(valueSetValues);
        }
        return C8781vf.m40776vf(this.f47656vf.call(iIntValue, C8781vf.m40769a(sparseArray), cls));
    }
}
