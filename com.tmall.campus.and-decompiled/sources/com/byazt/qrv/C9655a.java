package com.byazt.qrv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9898g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qrv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1044, 63})
public class C9655a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f43316vf;

    public C9655a(Function<SparseArray<Object>, Object> function) {
        this.f43316vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39224vf(int i, String str) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 172101);
        sparseArray.put(-99999985, Void.class);
        this.f43316vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39225vf(List<AbstractC9898g> list) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, list);
        sparseArray.put(-99999987, 172102);
        sparseArray.put(-99999985, Void.class);
        this.f43316vf.apply(sparseArray);
    }
}
