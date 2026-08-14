package com.byazt.p655sk;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.UUID;

/* JADX INFO: renamed from: com.byazt.sk.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1658, 63})
public abstract class AbstractRunnableC9942a implements Comparable<AbstractRunnableC9942a>, Runnable {

    /* JADX INFO: renamed from: t */
    public String f44774t;

    /* JADX INFO: renamed from: vf */
    public int f44775vf = 5;

    /* JADX INFO: renamed from: a */
    public String f44773a = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    public AbstractRunnableC9942a(String str) {
        this.f44774t = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m47985vf(int i) {
        this.f44775vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m47983vf() {
        return this.f44775vf;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC9942a abstractRunnableC9942a) {
        if (m47983vf() < abstractRunnableC9942a.m47983vf()) {
            return 1;
        }
        return m47983vf() >= abstractRunnableC9942a.m47983vf() ? -1 : 0;
    }
}
