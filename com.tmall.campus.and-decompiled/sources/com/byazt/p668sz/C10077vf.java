package com.byazt.p668sz;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sz.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 893, 16})
public class C10077vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public static Function<SparseArray<Object>, Object> f45511a;

    /* JADX INFO: renamed from: vf */
    public static volatile C10077vf f45512vf;

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        return null;
    }

    public static void init(Function<SparseArray<Object>, Object> function) {
        f45511a = function;
    }

    public static C10077vf getInstance() {
        if (f45512vf == null) {
            synchronized (C10077vf.class) {
                try {
                    if (f45512vf == null) {
                        f45512vf = new C10077vf();
                    }
                } finally {
                }
            }
        }
        return f45512vf;
    }

    private C10077vf() {
    }

    public void startRequestRit(String str, String str2) {
        if (f45511a != null) {
            C7715vf c7715vfM33669vf = C7715vf.m33669vf();
            c7715vfM33669vf.m33678vf(20000, str);
            c7715vfM33669vf.m33678vf(20001, str2);
            c7715vfM33669vf.m33676vf(-99999987, 10000);
            c7715vfM33669vf.m33677vf(-99999985, Void.class);
            f45511a.apply(c7715vfM33669vf.m33673a().sparseArray());
        }
    }
}
