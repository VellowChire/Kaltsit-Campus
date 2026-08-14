package com.byazt.p657sn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sn.a */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1277, 63})
public class C9949a implements InterfaceC9953vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9953vf f44807a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44808vf;

    public C9949a(InterfaceC9953vf interfaceC9953vf) {
        this.f44807a = interfaceC9953vf;
    }

    public C9949a(Function function) {
        this.f44808vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return this.f44807a.convert(sparseArray.get(1));
    }

    @Override // com.byazt.p657sn.InterfaceC9953vf
    public Object convert(Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, obj);
        return this.f44808vf.apply(sparseArray);
    }
}
