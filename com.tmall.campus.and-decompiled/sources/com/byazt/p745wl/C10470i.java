package com.byazt.p745wl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p497lc.C8781vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9290i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Result;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wl.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UMID_NO_NETWORK_INIT, 73})
public class C10470i implements EventListener {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f47655vf;

    public C10470i(Function<SparseArray<Object>, Object> function) {
        this.f47655vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.EventListener
    public ValueSet onEvent(int i, Result result) {
        if (this.f47655vf == null) {
            return null;
        }
        Object objApply = this.f47655vf.apply(C9289dt.m43885vf().m43888vf(i).m43889vf(-99999979, result != null ? C9290i.m43891vf().m43893vf(result.code()).m43896vf(result.isSuccess()).m43895vf(result.message()).m43894vf(new C10472vf(result.values())).m43892a() : null).m43890vf(SparseArray.class).m43887a());
        if (objApply instanceof SparseArray) {
            return C8781vf.m40769a((SparseArray<Object>) objApply);
        }
        return null;
    }
}
