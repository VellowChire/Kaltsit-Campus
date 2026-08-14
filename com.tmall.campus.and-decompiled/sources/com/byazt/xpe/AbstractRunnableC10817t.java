package com.byazt.xpe;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xpe.InterfaceC10814a;
import java.util.UUID;

/* JADX INFO: renamed from: com.byazt.xpe.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1005, 15})
public abstract class AbstractRunnableC10817t implements InterfaceC10814a, Comparable<AbstractRunnableC10817t>, Runnable {

    /* JADX INFO: renamed from: vf */
    public InterfaceC10814a.vf f49309vf = InterfaceC10814a.vf.NORMAL;

    /* JADX INFO: renamed from: a */
    public String f49308a = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    /* JADX INFO: renamed from: vf */
    public InterfaceC10814a.vf m52871vf() {
        return this.f49309vf;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC10817t abstractRunnableC10817t) {
        if (m52871vf().m52866vf() < abstractRunnableC10817t.m52871vf().m52866vf()) {
            return 1;
        }
        return m52871vf().m52866vf() > abstractRunnableC10817t.m52871vf().m52866vf() ? -1 : 0;
    }
}
