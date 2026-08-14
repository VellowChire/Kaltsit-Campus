package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qp.dt */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, 71})
public class C9634dt implements InterfaceC9642t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9642t f43273a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43274vf;

    public C9634dt(InterfaceC9642t interfaceC9642t) {
        this.f43273a = interfaceC9642t;
    }

    public C9634dt(Function function) {
        this.f43274vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return Integer.valueOf(this.f43273a.getCode());
            case 2:
                this.f43273a.setCode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 3:
                return Integer.valueOf(this.f43273a.getExtraCode());
            case 4:
                this.f43273a.setExtraCode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 5:
                return this.f43273a.getMsg();
            case 6:
                this.f43273a.setMsg((String) sparseArray.get(1));
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public int getCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Integer) this.f43274vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public int getExtraCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.f43274vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public String getMsg() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f43274vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setCode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43274vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setExtraCode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43274vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9642t
    public void setMsg(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        this.f43274vf.apply(sparseArray);
    }
}
