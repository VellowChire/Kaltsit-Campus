package com.byazt.p570oq;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p745wl.C10472vf;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Loader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 595, 15})
public class C9345t implements Loader {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f41457vf;

    public C9345t(Function<SparseArray<Object>, Object> function) {
        this.f41457vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Loader
    public void load(int i, ValueSet valueSet, EventListener eventListener) {
        if (valueSet == null || this.f41457vf == null) {
            return;
        }
        C10472vf c10472vf = new C10472vf(valueSet);
        c10472vf.put(-99999987, Integer.valueOf(i));
        c10472vf.put(-99999982, Integer.valueOf(i));
        this.f41457vf.apply(c10472vf);
    }
}
