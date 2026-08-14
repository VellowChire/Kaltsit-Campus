package com.byazt.swg;

import android.util.SparseArray;
import com.ali.user.open.core.model.SystemMessageConstants;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.swg.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SystemMessageConstants.JS_BRIDGE_METHOD_NOT_FOUND, 16})
public class C10068vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f45492vf;

    public C10068vf(Function<SparseArray<Object>, Object> function) {
        this.f45492vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m49040vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 171102);
        sparseArray.put(-99999985, Void.class);
        this.f45492vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m49039a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 171101);
        sparseArray.put(-99999985, Void.class);
        this.f45492vf.apply(sparseArray);
    }
}
