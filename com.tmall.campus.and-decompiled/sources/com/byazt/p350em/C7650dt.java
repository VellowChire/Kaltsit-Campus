package com.byazt.p350em;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.em.dt */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 611, 71})
public class C7650dt implements InterfaceC7652t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC7652t f32590a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f32591vf;

    public C7650dt(InterfaceC7652t interfaceC7652t) {
        this.f32590a = interfaceC7652t;
    }

    public C7650dt(Function function) {
        this.f32591vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        this.f32590a.onNetworkChanged((Context) sparseArray.get(1), (Intent) sparseArray.get(2), ((Boolean) sparseArray.get(3)).booleanValue(), ((Integer) sparseArray.get(4)).intValue());
        return null;
    }

    @Override // com.byazt.p350em.InterfaceC7652t
    public void onNetworkChanged(Context context, Intent intent, boolean z, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, intent);
        sparseArray.put(3, Boolean.valueOf(z));
        sparseArray.put(4, Integer.valueOf(i));
        this.f32591vf.apply(sparseArray);
    }
}
