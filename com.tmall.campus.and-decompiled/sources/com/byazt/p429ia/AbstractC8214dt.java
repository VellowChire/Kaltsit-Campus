package com.byazt.p429ia;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.CallSuper;

/* JADX INFO: renamed from: com.byazt.ia.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 71})
public abstract class AbstractC8214dt<P, R> extends AbstractC8210a<P, R> {

    /* JADX INFO: renamed from: a */
    public vf f35879a;

    /* JADX INFO: renamed from: t */
    public C8232w f35880t;

    /* JADX INFO: renamed from: vf */
    public boolean f35881vf = true;

    /* JADX INFO: renamed from: com.byazt.ia.dt$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        AbstractC8214dt mo37291vf();
    }

    /* JADX INFO: renamed from: com.byazt.ia.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo37292vf(Object obj);

        /* JADX INFO: renamed from: vf */
        void mo37293vf(Throwable th);
    }

    /* JADX INFO: renamed from: dt */
    public abstract void mo37283dt();

    /* JADX INFO: renamed from: vf */
    public abstract void mo37287vf(P p, C8232w c8232w) throws Exception;

    @Override // com.byazt.p429ia.AbstractC8210a
    /* JADX INFO: renamed from: vf */
    public /* bridge */ /* synthetic */ String mo37260vf() {
        return super.mo37260vf();
    }

    /* JADX INFO: renamed from: vf */
    public final void m37286vf(R r) {
        if (m37282mj()) {
            this.f35879a.mo37292vf(r);
            m37284i();
        }
    }

    /* JADX INFO: renamed from: vf */
    public final void m37289vf(Throwable th) {
        if (m37282mj()) {
            this.f35879a.mo37293vf(th);
            m37284i();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m37285t() {
        m37289vf((Throwable) null);
    }

    @CallSuper
    /* JADX INFO: renamed from: i */
    public void m37284i() {
        this.f35881vf = false;
        this.f35880t = null;
    }

    /* JADX INFO: renamed from: vf */
    public void m37288vf(P p, C8232w c8232w, vf vfVar) throws Exception {
        this.f35880t = c8232w;
        this.f35879a = vfVar;
        mo37287vf(p, c8232w);
    }

    /* JADX INFO: renamed from: w */
    public void m37290w() {
        mo37283dt();
        m37284i();
    }

    /* JADX INFO: renamed from: mj */
    private boolean m37282mj() {
        if (this.f35881vf) {
            return true;
        }
        C8217g.m37309vf(new IllegalStateException("Jsb async call already finished: " + mo37260vf() + ", hashcode: " + hashCode()));
        return false;
    }
}
