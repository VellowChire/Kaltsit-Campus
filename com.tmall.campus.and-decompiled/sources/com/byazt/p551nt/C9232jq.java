package com.byazt.p551nt;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nt.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 181})
public class C9232jq {

    /* JADX INFO: renamed from: vf */
    public static Map<Integer, Integer> f41036vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static Integer m43527vf(int i) {
        Integer num = f41036vf.get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        Integer numValueOf = Integer.valueOf(i);
        f41036vf.put(Integer.valueOf(i), numValueOf);
        return numValueOf;
    }
}
