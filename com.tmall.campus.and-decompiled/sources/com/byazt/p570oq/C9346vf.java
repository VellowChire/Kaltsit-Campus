package com.byazt.p570oq;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p745wl.C10472vf;
import com.bykv.p828vk.openvk.api.proto.Initializer;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 595, 16})
public class C9346vf implements Initializer {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f41458vf;

    public C9346vf(Function<SparseArray<Object>, Object> function) {
        this.f41458vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public void init(Context context, ValueSet valueSet) {
        C10472vf c10472vf = new C10472vf(valueSet);
        c10472vf.put(-99999987, -999001);
        c10472vf.put(-99999985, Void.class);
        c10472vf.put(-998000, context);
        Function<SparseArray<Object>, Object> function = this.f41458vf;
        if (function != null) {
            function.apply(c10472vf);
        }
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public boolean isInitSuccess() {
        if (this.f41458vf != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, -999002);
            sparseArray.put(-99999985, Boolean.TYPE);
            Object objApply = this.f41458vf.apply(sparseArray);
            if (objApply != null && ((Boolean) objApply).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public Manager getManager() {
        if (this.f41458vf == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999000);
        sparseArray.put(-99999985, Function.class);
        Object objApply = this.f41458vf.apply(sparseArray);
        if (objApply instanceof Function) {
            return new C9344dt((Function) objApply);
        }
        return null;
    }
}
