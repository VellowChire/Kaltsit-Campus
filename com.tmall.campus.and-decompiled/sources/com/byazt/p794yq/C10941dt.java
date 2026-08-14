package com.byazt.p794yq;

import android.util.SparseArray;
import com.byazt.p399gv.C8072t;
import com.byazt.p575oy.C9417w;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11135p;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yq.dt */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 737, 71})
public class C10941dt implements InterfaceC9824t, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            return getDid();
        }
        if (iIntValue == 2) {
            return getOAID(((Boolean) sparseArray.get(1)).booleanValue());
        }
        if (iIntValue != 3) {
            return null;
        }
        return encrypt((byte[]) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public String getDid() {
        return C9417w.m44837vf().m44847t();
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public String getOAID(boolean z) {
        return C11135p.m54462vf(z);
    }

    @Override // com.byazt.p634rp.InterfaceC9824t
    public byte[] encrypt(byte[] bArr, int i) {
        return C8072t.m36184vf(bArr, i);
    }
}
