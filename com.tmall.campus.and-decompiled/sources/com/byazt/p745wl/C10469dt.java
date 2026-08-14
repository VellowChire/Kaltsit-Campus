package com.byazt.p745wl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p497lc.C8781vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wl.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UMID_NO_NETWORK_INIT, 71})
public class C10469dt implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public EventListener f47654vf;

    public C10469dt(EventListener eventListener) {
        this.f47654vf = eventListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null || this.f47654vf == null) {
            return null;
        }
        return this.f47654vf.onEvent(((Integer) sparseArray.get(-99999987)).intValue(), C8781vf.m40775vf((SparseArray<Object>) sparseArray.get(-99999979)));
    }
}
