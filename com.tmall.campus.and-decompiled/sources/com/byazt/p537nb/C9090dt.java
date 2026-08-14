package com.byazt.p537nb;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nb.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 71})
public class C9090dt {

    /* JADX INFO: renamed from: vf */
    public static Map<String, C9086a> f40291vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m42606vf(List<C9086a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (C9086a c9086a : list) {
            if (c9086a != null) {
                f40291vf.put(c9086a.m42601vf(), c9086a);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9086a m42605vf(String str) {
        return f40291vf.get(str);
    }
}
