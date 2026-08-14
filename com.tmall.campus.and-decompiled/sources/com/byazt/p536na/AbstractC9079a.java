package com.byazt.p536na;

import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;

/* JADX INFO: renamed from: com.byazt.na.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 63})
public abstract class AbstractC9079a {

    /* JADX INFO: renamed from: a */
    public int f40225a = 0;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f40226dt;

    /* JADX INFO: renamed from: t */
    public boolean f40227t;

    /* JADX INFO: renamed from: vf */
    public final C9080dt f40228vf;

    /* JADX INFO: renamed from: a */
    public abstract long[] mo42562a();

    /* JADX INFO: renamed from: dt */
    public abstract String mo42563dt();

    /* JADX INFO: renamed from: t */
    public abstract boolean mo42566t() throws JSONException;

    /* JADX INFO: renamed from: vf */
    public abstract long mo42567vf();

    public AbstractC9079a(C9080dt c9080dt) {
        this.f40228vf = c9080dt;
    }

    /* JADX INFO: renamed from: i */
    public void m42564i() {
        this.f40227t = true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m42568w() {
        return this.f40227t;
    }

    /* JADX INFO: renamed from: mj */
    public final long m42565mj() {
        long jMo42567vf = mo42567vf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f40226dt) {
            this.f40226dt = false;
            jMo42567vf = 0;
        }
        if (jMo42567vf <= 1000 + jCurrentTimeMillis) {
            try {
                if (mo42566t()) {
                    this.f40225a = 0;
                    jMo42567vf = mo42567vf();
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            } catch (Exception e) {
                C9549fo.m45783a(e);
            }
            long[] jArrMo42562a = mo42562a();
            int i = this.f40225a;
            this.f40225a = i + 1;
            return jArrMo42562a[i % jArrMo42562a.length];
        }
        return jMo42567vf - jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: y */
    public void m42569y() {
        C9549fo.m45786vf("setImmediately, " + mo42563dt());
        this.f40226dt = true;
    }
}
