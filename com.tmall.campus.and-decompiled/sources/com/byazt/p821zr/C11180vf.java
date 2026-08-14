package com.byazt.p821zr;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.p649se.AbstractC9901ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zr.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1462, 16})
public class C11180vf {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f51251vf;

    public C11180vf(Function<SparseArray<Object>, Object> function) {
        this.f51251vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo32410vf(View view, AbstractC9901ju abstractC9901ju) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, abstractC9901ju);
        sparseArray.put(-99999987, 141101);
        sparseArray.put(-99999985, Void.class);
        this.f51251vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo32409a(View view, AbstractC9901ju abstractC9901ju) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, view);
        sparseArray.put(1, abstractC9901ju);
        sparseArray.put(-99999987, 141102);
        sparseArray.put(-99999985, Void.class);
        this.f51251vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo32411vf(AbstractC9901ju abstractC9901ju) {
        SparseArray<Object> sparseArray = new SparseArray<>(3);
        sparseArray.put(0, abstractC9901ju);
        sparseArray.put(-99999987, 141103);
        sparseArray.put(-99999985, Void.class);
        this.f51251vf.apply(sparseArray);
    }
}
