package com.byazt.p638rt;

import com.byazt.ezd.C7727vf;
import com.byazt.p271az.C7102or;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p772xn.InterfaceC10810y;

/* JADX INFO: renamed from: com.byazt.rt.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2157, 16})
public class C9843vf extends C7727vf {

    /* JADX INFO: renamed from: vf */
    public C7102or f44206vf;

    /* JADX INFO: renamed from: vf */
    private void m47317vf(InterfaceC10800qa interfaceC10800qa) {
        InterfaceC10810y httpTime = interfaceC10800qa.getHttpTime();
        if (httpTime == null || !m47314dt()) {
            return;
        }
        m47316vf(httpTime.getStartRequestTime(), httpTime.getFirstFrameTime());
    }

    /* JADX INFO: renamed from: dt */
    private boolean m47314dt() {
        C7102or c7102or = this.f44206vf;
        return c7102or != null && c7102or.m28642cp();
    }

    /* JADX INFO: renamed from: vf */
    private void m47316vf(long j, long j2) {
        this.f44206vf.m28655h(j2);
        C7102or c7102or = this.f44206vf;
        c7102or.m28652g(j2 - c7102or.m28672ot());
        this.f44206vf.m28686tn(j2 - j);
    }

    /* JADX INFO: renamed from: i */
    private void m47315i() {
        if (m47314dt()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C7102or c7102or = this.f44206vf;
            c7102or.m28700y(jCurrentTimeMillis - c7102or.m28685tn());
            this.f44206vf.m28662ju(jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: t */
    public C7102or m47318t() {
        return this.f44206vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m47319vf(C7102or c7102or) {
        this.f44206vf = c7102or;
    }

    @Override // com.byazt.ezd.C7727vf
    /* JADX INFO: renamed from: vf */
    public void mo33756vf(InterfaceC10800qa interfaceC10800qa, C7727vf.a aVar) {
        m47317vf(interfaceC10800qa);
        super.mo33756vf(interfaceC10800qa, aVar);
    }

    @Override // com.byazt.ezd.C7727vf
    /* JADX INFO: renamed from: vf */
    public void mo33750vf() {
        m47315i();
    }
}
