package com.byazt.fim;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.p639ru.AbstractC9847vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.fim.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 596, 63})
public class C7773a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f33252vf;

    public C7773a(Function<SparseArray<Object>, Object> function) {
        this.f33252vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public View m34263vf(AbstractC9847vf abstractC9847vf) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9847vf);
        sparseArray.put(-99999987, 266013);
        sparseArray.put(-99999985, View.class);
        return (View) this.f33252vf.apply(sparseArray);
    }
}
