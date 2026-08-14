package com.byazt.p765xf;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xf.i */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1773, 73})
public class C10699i implements InterfaceC10696dt, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10696dt f48998a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f48999vf;

    public C10699i(InterfaceC10696dt interfaceC10696dt) {
        this.f48998a = interfaceC10696dt;
    }

    public C10699i(Function function) {
        this.f48999vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return Double.valueOf(this.f48998a.getLatitude());
        }
        if (iIntValue != 2) {
            return null;
        }
        return Double.valueOf(this.f48998a.getLongitude());
    }

    @Override // com.byazt.p765xf.InterfaceC10696dt
    public double getLatitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Double) this.f48999vf.apply(sparseArray)).doubleValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10696dt
    public double getLongitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Double) this.f48999vf.apply(sparseArray)).doubleValue();
    }
}
