package com.byazt.p555nx;

import android.util.SparseArray;
import com.byazt.p555nx.C9259vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.nx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 466, 63})
public class C9255a implements C9259vf.vf {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f41069vf;

    public C9255a(Function<SparseArray<Object>, Object> function) {
        this.f41069vf = function;
    }

    @Override // com.byazt.p555nx.C9259vf.vf
    /* JADX INFO: renamed from: vf */
    public void mo43680vf() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 0);
        Function<SparseArray<Object>, Object> function = this.f41069vf;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    @Override // com.byazt.p555nx.C9259vf.vf
    /* JADX INFO: renamed from: a */
    public void mo43679a() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 1);
        Function<SparseArray<Object>, Object> function = this.f41069vf;
        if (function != null) {
            function.apply(sparseArray);
        }
    }
}
