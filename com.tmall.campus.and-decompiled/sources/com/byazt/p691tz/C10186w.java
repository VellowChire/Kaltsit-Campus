package com.byazt.p691tz;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.byazt.tz.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, 80})
public class C10186w<V> extends FutureTask<V> implements Comparable<C10186w<V>> {

    /* JADX INFO: renamed from: a */
    public int f46047a;

    /* JADX INFO: renamed from: vf */
    public int f46048vf;

    public C10186w(Callable<V> callable, int i, int i2) {
        super(callable);
        this.f46048vf = i == -1 ? 5 : i;
        this.f46047a = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C10186w c10186w) {
        if (m49745vf() < c10186w.m49745vf()) {
            return 1;
        }
        return m49745vf() > c10186w.m49745vf() ? -1 : 0;
    }

    /* JADX INFO: renamed from: vf */
    public int m49745vf() {
        return this.f46048vf;
    }
}
