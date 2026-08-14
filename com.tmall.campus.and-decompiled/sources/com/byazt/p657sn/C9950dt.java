package com.byazt.p657sn;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sn.dt */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1277, 71})
public class C9950dt implements InterfaceC9952t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9952t f44809a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44810vf;

    public C9950dt(InterfaceC9952t interfaceC9952t) {
        this.f44809a = interfaceC9952t;
    }

    public C9950dt(Function function) {
        this.f44810vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            return this.f44809a.encrypt((String) sparseArray.get(1));
        }
        if (iIntValue == 2) {
            return this.f44809a.decrypt((String) sparseArray.get(1));
        }
        if (iIntValue != 3) {
            return null;
        }
        return Integer.valueOf(this.f44809a.type());
    }

    @Override // com.byazt.p657sn.InterfaceC9952t
    public String decrypt(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return (String) this.f44810vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceC9952t
    public String encrypt(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        return (String) this.f44810vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceC9952t
    public int type() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f44810vf.apply(sparseArray)).intValue();
    }
}
