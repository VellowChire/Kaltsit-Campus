package com.byazt.p335du;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Initializer;
import com.bykv.p828vk.openvk.api.proto.Manager;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.du.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 978, 71})
public class C7561dt implements Initializer {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f32050vf;

    public C7561dt(Function<SparseArray<Object>, Object> function) {
        this.f32050vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public void init(Context context, ValueSet valueSet) {
        if (this.f32050vf == null || valueSet == null || context == null) {
            return;
        }
        SparseArray<Object> sparseArray = valueSet.sparseArray();
        sparseArray.put(-99999987, -999001);
        sparseArray.put(-998000, context);
        C9619dt.getAppContext(valueSet.stringValue(261001)).updateInitParams(sparseArray);
        this.f32050vf.apply(sparseArray);
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public boolean isInitSuccess() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999002);
        Function<SparseArray<Object>, Object> function = this.f32050vf;
        if (function == null) {
            return false;
        }
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof Boolean) {
            return ((Boolean) objApply).booleanValue();
        }
        return false;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Initializer
    public Manager getManager() {
        if (this.f32050vf == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -999000);
        return new C7563t((Function) this.f32050vf.apply(sparseArray));
    }
}
