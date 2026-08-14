package com.byazt.zjs;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zjs.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 239, 15})
public class C11075t {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f50785vf;

    public C11075t(Function<SparseArray<Object>, Object> function) {
        this.f50785vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public void mo39213vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 221101);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39214vf(long j, long j2, String str, String str2) {
        SparseArray<Object> sparseArray = new SparseArray<>(6);
        sparseArray.put(0, Long.valueOf(j));
        sparseArray.put(1, Long.valueOf(j2));
        sparseArray.put(2, str);
        sparseArray.put(3, str2);
        sparseArray.put(-99999987, 221102);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: a */
    public void mo39211a(long j, long j2, String str, String str2) {
        SparseArray<Object> sparseArray = new SparseArray<>(6);
        sparseArray.put(0, Long.valueOf(j));
        sparseArray.put(1, Long.valueOf(j2));
        sparseArray.put(2, str);
        sparseArray.put(3, str2);
        sparseArray.put(-99999987, 221103);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: t */
    public void mo39212t(long j, long j2, String str, String str2) {
        SparseArray<Object> sparseArray = new SparseArray<>(6);
        sparseArray.put(0, Long.valueOf(j));
        sparseArray.put(1, Long.valueOf(j2));
        sparseArray.put(2, str);
        sparseArray.put(3, str2);
        sparseArray.put(-99999987, 221104);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39215vf(long j, String str, String str2) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, Long.valueOf(j));
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(-99999987, 221105);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void mo39216vf(String str, String str2) {
        SparseArray<Object> sparseArray = new SparseArray<>(4);
        sparseArray.put(0, str);
        sparseArray.put(1, str2);
        sparseArray.put(-99999987, 221106);
        sparseArray.put(-99999985, Void.class);
        this.f50785vf.apply(sparseArray);
    }
}
