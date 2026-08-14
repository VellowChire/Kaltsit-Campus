package com.byazt.zjs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zjs.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 239, 63})
public class C11074a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f50784vf;

    public C11074a(Function<SparseArray<Object>, Object> function) {
        this.f50784vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m54026vf(int i, Map map) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, map);
        sparseArray.put(-99999987, 100101);
        sparseArray.put(-99999985, Void.class);
        this.f50784vf.apply(sparseArray);
    }
}
