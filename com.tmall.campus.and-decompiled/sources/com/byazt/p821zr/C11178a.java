package com.byazt.p821zr;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zr.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1462, 63})
public class C11178a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f51249vf;

    public C11178a(Function<SparseArray<Object>, Object> function) {
        this.f51249vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void m54857vf(JSONObject jSONObject) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 144101);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.f51249vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m54856vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 144102);
        sparseArray.put(-99999985, JSONObject.class);
        return (JSONObject) this.f51249vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m54854a(JSONObject jSONObject) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 144103);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.f51249vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: t */
    public void m54855t(JSONObject jSONObject) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(-99999987, 144104);
        sparseArray.put(-99999985, Void.class);
        sparseArray.put(0, jSONObject);
        this.f51249vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void m54853a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 144105);
        sparseArray.put(-99999985, Void.class);
        this.f51249vf.apply(sparseArray);
    }
}
