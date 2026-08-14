package com.byazt.p745wl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.evl.C7714t;
import com.byazt.p497lc.C8781vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wl.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UMID_NO_NETWORK_INIT, 63})
public class C10468a implements Bridge {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f47653vf;

    public C10468a(Function<SparseArray<Object>, Object> function) {
        this.f47653vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Bridge
    public ValueSet values() {
        Function<SparseArray<Object>, Object> function = this.f47653vf;
        if (function != null) {
            return C8781vf.m40769a(C8781vf.m40774vf(function));
        }
        return null;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999977) {
            if (this.f47653vf instanceof C10471t) {
                T t = (T) this.f47653vf.apply(C9289dt.m43885vf().m43888vf(-99999977).m43890vf(Bridge.class).m43887a());
                if (t instanceof Bridge) {
                    return t;
                }
            }
            return (T) this.f47653vf;
        }
        if (this.f47653vf == null) {
            return null;
        }
        C10472vf c10472vf = new C10472vf(valueSet);
        c10472vf.put(-99999987, Integer.valueOf(i));
        c10472vf.put(-99999985, cls);
        T t2 = (T) C8781vf.m40770a(this.f47653vf.apply(c10472vf));
        return t2 != null ? t2 : (T) C7714t.f32899t.apply(c10472vf);
    }
}
