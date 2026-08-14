package com.byazt.p691tz;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.tz.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, 120})
public abstract class AbstractRunnableC10183mj implements Comparable<AbstractRunnableC10183mj>, Runnable {

    /* JADX INFO: renamed from: a */
    public String f46034a;

    /* JADX INFO: renamed from: vf */
    public int f46035vf;

    public AbstractRunnableC10183mj(String str, int i) {
        this.f46035vf = 0;
        this.f46035vf = i == 0 ? 5 : i;
        this.f46034a = str;
    }

    public AbstractRunnableC10183mj(String str) {
        this.f46035vf = 5;
        this.f46034a = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m49731vf(int i) {
        this.f46035vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m49729vf() {
        return this.f46035vf;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        if (m49729vf() < abstractRunnableC10183mj.m49729vf()) {
            return 1;
        }
        return m49729vf() >= abstractRunnableC10183mj.m49729vf() ? -1 : 0;
    }
}
