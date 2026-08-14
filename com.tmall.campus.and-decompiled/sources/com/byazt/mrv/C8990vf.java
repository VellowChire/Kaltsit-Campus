package com.byazt.mrv;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.mrv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2027, 16})
public class C8990vf {

    /* JADX INFO: renamed from: vf */
    public List<C8989t> f39983vf = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public List<C8989t> m42076vf() {
        return this.f39983vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42078vf(Set<String> set) {
        ArrayList arrayList = new ArrayList();
        for (C8989t c8989t : this.f39983vf) {
            if (!set.contains(c8989t.m42064l())) {
                arrayList.add(c8989t);
            }
        }
        this.f39983vf = arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m42077vf(List<C8989t> list) {
        this.f39983vf = list;
    }
}
