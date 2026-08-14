package com.byazt.p610qo;

import android.util.SparseArray;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p657sn.C9949a;
import com.byazt.p657sn.InterfaceC9953vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.mj */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 120})
public class C9625mj implements InterfaceC9818p, Function {

    /* JADX INFO: renamed from: vf */
    public final SparseArray<Object> f43232vf = new SparseArray<>();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            return getData(((Integer) sparseArray.get(1)).intValue());
        }
        if (iIntValue == 2) {
            Object obj2 = sparseArray.get(1);
            setData(((Integer) obj2).intValue(), sparseArray.get(2));
            return null;
        }
        if (iIntValue == 3) {
            Object obj3 = sparseArray.get(1);
            Object c9949a = sparseArray.get(2);
            if (c9949a != null) {
                c9949a = new C9949a((Function) c9949a);
            }
            return getData(((Integer) obj3).intValue(), (InterfaceC9953vf) c9949a);
        }
        if (iIntValue != 4) {
            return null;
        }
        Object obj4 = sparseArray.get(1);
        Object obj5 = sparseArray.get(2);
        Object c9949a2 = sparseArray.get(3);
        if (c9949a2 != null) {
            c9949a2 = new C9949a((Function) c9949a2);
        }
        setData(((Integer) obj4).intValue(), obj5, (InterfaceC9953vf) c9949a2);
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public synchronized Object getData(int i) {
        return this.f43232vf.get(i);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public synchronized void setData(int i, Object obj) {
        this.f43232vf.put(i, obj);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public synchronized Object getData(int i, InterfaceC9953vf interfaceC9953vf) {
        Object obj = this.f43232vf.get(i);
        if (interfaceC9953vf == null) {
            return obj;
        }
        if (obj == null) {
            return null;
        }
        return interfaceC9953vf.convert(obj);
    }

    @Override // com.byazt.p634rp.InterfaceC9818p
    public synchronized void setData(int i, Object obj, InterfaceC9953vf interfaceC9953vf) {
        if (interfaceC9953vf == null) {
            this.f43232vf.put(i, obj);
        } else {
            if (obj != null) {
                this.f43232vf.put(i, interfaceC9953vf.convert(obj));
            }
        }
    }
}
