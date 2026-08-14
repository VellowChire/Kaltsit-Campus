package com.byazt.p350em;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.em.a */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 611, 63})
public class C7649a implements InterfaceC7653vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC7653vf f32588a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f32589vf;

    public C7649a(InterfaceC7653vf interfaceC7653vf) {
        this.f32588a = interfaceC7653vf;
    }

    public C7649a(Function function) {
        this.f32589vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int iIntValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (iIntValue == 1) {
            return Float.valueOf(this.f32588a.getLatitude());
        }
        if (iIntValue == 2) {
            return Float.valueOf(this.f32588a.getLongitude());
        }
        if (iIntValue != 3) {
            return null;
        }
        return Long.valueOf(this.f32588a.getLastTime());
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public long getLastTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.f32589vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public float getLatitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Float) this.f32589vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p350em.InterfaceC7653vf
    public float getLongitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Float) this.f32589vf.apply(sparseArray)).floatValue();
    }
}
