package com.byazt.p303cj;

import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.AbstractC10455vf;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.byazt.cj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 63})
public class C7362a {

    /* JADX INFO: renamed from: vf */
    public static final LinkedList<AbstractC10455vf> f31053vf = new LinkedList<>();

    /* JADX INFO: renamed from: a */
    public static final LinkedList<AbstractC10455vf> f31052a = new LinkedList<>();

    /* JADX INFO: renamed from: vf */
    public static void m31042vf(AbstractC10455vf abstractC10455vf) {
        LinkedList<AbstractC10455vf> linkedList = f31053vf;
        synchronized (linkedList) {
            try {
                if (linkedList.size() > 200) {
                    AbstractC10455vf abstractC10455vfPoll = linkedList.poll();
                    C9549fo.m45782a("drop event in cache", null);
                    f31052a.add(abstractC10455vfPoll);
                }
                linkedList.add(abstractC10455vf);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m31041vf() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList<AbstractC10455vf> linkedList3 = f31053vf;
        synchronized (linkedList3) {
            linkedList.addAll(linkedList3);
            LinkedList<AbstractC10455vf> linkedList4 = f31052a;
            linkedList2.addAll(linkedList4);
            linkedList3.clear();
            linkedList4.clear();
        }
        while (!linkedList.isEmpty()) {
            C9080dt.m42573vf((AbstractC10455vf) linkedList.poll());
        }
    }
}
