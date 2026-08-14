package com.byazt.p786yd;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 73})
public class C10883i {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f49481vf;

    public C10883i(Function<SparseArray<Object>, Object> function) {
        this.f49481vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public int m53098vf() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 271044);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.f49481vf.apply(sparseArray)).intValue();
    }

    /* JADX INFO: renamed from: vf */
    public C10885vf m53099vf(String str) {
        Object objApply = this.f49481vf.apply(C9289dt.m43885vf().m43888vf(271045).m43890vf(SparseArray.class).m43887a());
        if (objApply instanceof SparseArray) {
            return new C10885vf((SparseArray) objApply, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m53097a() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 271046);
        sparseArray.put(-99999985, List.class);
        return (List) this.f49481vf.apply(sparseArray);
    }
}
