package com.byazt.p533my;

import com.byazt.p432ie.C8273i;
import com.byazt.p432ie.C8278y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.byazt.my.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 15})
public class RunnableC9034t<P, R> implements Runnable {

    /* JADX INFO: renamed from: a */
    public R f40154a;

    /* JADX INFO: renamed from: dt */
    public SoftReference<vf<P, R>> f40155dt;

    /* JADX INFO: renamed from: i */
    public RunnableC9034t<?, P> f40156i;

    /* JADX INFO: renamed from: t */
    public int f40157t;

    /* JADX INFO: renamed from: vf */
    public P f40158vf;

    /* JADX INFO: renamed from: w */
    public RunnableC9034t<R, ?> f40159w;

    /* JADX INFO: renamed from: com.byazt.my.t$vf */
    public interface vf<PARAM, RESULT> {
        /* JADX INFO: renamed from: vf */
        RESULT mo35210vf(PARAM param);
    }

    private RunnableC9034t(int i, vf<P, R> vfVar, P p) {
        this.f40157t = i;
        this.f40155dt = new SoftReference<>(vfVar);
        this.f40158vf = p;
    }

    /* JADX INFO: renamed from: vf */
    public static <P, R> RunnableC9034t<P, R> m42435vf(vf<P, R> vfVar, P p) {
        return new RunnableC9034t<>(2, vfVar, p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public <NR> RunnableC9034t<R, NR> m42436vf(int i, vf<R, NR> vfVar) {
        RunnableC9034t runnableC9034t = (RunnableC9034t<R, ?>) new RunnableC9034t(i, vfVar, null);
        this.f40159w = runnableC9034t;
        runnableC9034t.f40156i = this;
        return runnableC9034t;
    }

    /* JADX INFO: renamed from: vf */
    public <NR> RunnableC9034t<R, NR> m42437vf(vf<R, NR> vfVar) {
        return m42436vf(0, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m42438vf() {
        RunnableC9034t<?, P> runnableC9034t = this.f40156i;
        if (runnableC9034t != null) {
            runnableC9034t.m42438vf();
        } else {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC9034t<?, P> runnableC9034t;
        if (this.f40157t == 0 && !C9031ju.m42391a()) {
            C8278y.m37832vf().m37835a().post(this);
            return;
        }
        if (this.f40157t == 1 && C9031ju.m42391a()) {
            C8273i.m37763vf().m37771vf(this);
            return;
        }
        if (this.f40157t == 2 && C9031ju.m42391a()) {
            C8273i.m37763vf().m37765a(this);
            return;
        }
        if (this.f40158vf == null && (runnableC9034t = this.f40156i) != null) {
            this.f40158vf = runnableC9034t.m42434a();
        }
        vf<P, R> vfVar = this.f40155dt.get();
        if (vfVar == null) {
            return;
        }
        this.f40154a = vfVar.mo35210vf(this.f40158vf);
        RunnableC9034t<R, ?> runnableC9034t2 = this.f40159w;
        if (runnableC9034t2 != null) {
            runnableC9034t2.run();
        }
    }

    /* JADX INFO: renamed from: a */
    private R m42434a() {
        return this.f40154a;
    }
}
