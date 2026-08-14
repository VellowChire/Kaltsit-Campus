package com.byazt.p570oq;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p497lc.C8781vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p745wl.C10468a;
import com.byazt.p745wl.C10472vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.Loader;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oq.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 595, 71})
public class C9344dt implements Bridge, Manager {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f41456vf;

    public C9344dt(Function<SparseArray<Object>, Object> function) {
        this.f41456vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Manager
    public Loader createLoader(Context context) {
        if (this.f41456vf == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999800);
        sparseArray.put(-99999985, Function.class);
        sparseArray.put(-998000, context);
        Object objApply = this.f41456vf.apply(sparseArray);
        if (objApply instanceof Function) {
            return new C9345t((Function) objApply);
        }
        return null;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Manager
    public Bridge getBridge(int i) {
        if (this.f41456vf == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        if (i == 1) {
            i = 999801;
        }
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(-99999985, Function.class);
        Object objApply = this.f41456vf.apply(sparseArray);
        if (objApply instanceof Function) {
            return new C10468a((Function) objApply);
        }
        return null;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Bridge
    public ValueSet values() {
        if (this.f41456vf == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = this.f41456vf.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return C8781vf.m40769a((SparseArray<Object>) objApply);
        }
        return null;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (this.f41456vf == null) {
            return null;
        }
        C10472vf c10472vf = new C10472vf(valueSet);
        c10472vf.put(-99999987, Integer.valueOf(i));
        c10472vf.put(-99999985, cls);
        T t = (T) C8781vf.m40770a(this.f41456vf.apply(c10472vf));
        return t != null ? t : (T) C7714t.f32899t.apply(c10472vf);
    }
}
