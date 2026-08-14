package com.byazt.p335du;

import android.util.SparseArray;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.EventListener;
import com.bykv.p828vk.openvk.api.proto.Loader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.du.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 978, 63})
public class C7560a implements Loader {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Void> f32049vf;

    public C7560a(Function<SparseArray<Object>, Void> function) {
        this.f32049vf = function;
    }

    @Override // com.bykv.p828vk.openvk.api.proto.Loader
    public void load(int i, ValueSet valueSet, EventListener eventListener) {
        if (this.f32049vf != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            if (valueSet != null) {
                sparseArray = valueSet.sparseArray();
            }
            sparseArray.put(-99999982, Integer.valueOf(i));
            sparseArray.put(-99999985, Void.class);
            this.f32049vf.apply(sparseArray);
        }
    }
}
