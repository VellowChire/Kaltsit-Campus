package com.byazt.p435ih;

import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.ih.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 602, 71})
public class C8323dt implements C11144vf.a {

    /* JADX INFO: renamed from: a */
    public long f36787a;

    /* JADX INFO: renamed from: t */
    public long f36788t;

    /* JADX INFO: renamed from: vf */
    public long f36789vf;

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppExit() {
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppStart() {
    }

    public C8323dt() {
        C9420y.m44864qa().m44947vf(this);
    }

    /* JADX INFO: renamed from: vf */
    public void m38197vf() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f36787a;
        if (j != 0) {
            this.f36789vf += jCurrentTimeMillis - j;
        }
        this.f36787a = jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    public void m38194a() {
        if (this.f36787a == 0) {
            return;
        }
        this.f36789vf += System.currentTimeMillis() - this.f36787a;
        this.f36787a = 0L;
        this.f36788t = 0L;
    }

    /* JADX INFO: renamed from: vf */
    public long m38196vf(TimeUnit timeUnit) {
        if (timeUnit != null) {
            return timeUnit.convert(this.f36789vf, TimeUnit.MILLISECONDS);
        }
        return this.f36789vf;
    }

    /* JADX INFO: renamed from: t */
    public void m38195t() {
        this.f36787a = 0L;
        this.f36788t = 0L;
        this.f36789vf = 0L;
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppBackground() {
        m38194a();
    }

    @Override // com.byazt.p817zn.C11144vf.a
    public void onAppForeground() {
        m38197vf();
    }
}
