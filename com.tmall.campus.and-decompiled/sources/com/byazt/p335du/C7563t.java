package com.byazt.p335du;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.Loader;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.du.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 978, 15})
public class C7563t implements Manager {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f32051vf;

    @Override // com.bykv.p828vk.openvk.api.proto.Manager
    public Bridge getBridge(int i) {
        return null;
    }

    public C7563t(Function<SparseArray<Object>, Object> function) {
        this.f32051vf = function == null ? C7714t.f32899t : function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Manager
    public Loader createLoader(Context context) {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999800);
        sparseArray.put(-998000, context);
        sparseArray.put(-99999985, Function.class);
        return new C7560a((Function) this.f32051vf.apply(sparseArray));
    }

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> m32308vf(int i) {
        SparseArray<Object> sparseArray = new SparseArray<>();
        if (i == 1) {
            i = 999801;
        }
        sparseArray.put(-99999987, Integer.valueOf(i));
        Object objApply = this.f32051vf.apply(sparseArray);
        if (objApply instanceof Function) {
            return (Function) objApply;
        }
        return null;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Manager
    public ValueSet values() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        Object objApply = this.f32051vf.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            return C7714t.m33660vf((SparseArray<Object>) objApply).m33661a();
        }
        return null;
    }
}
