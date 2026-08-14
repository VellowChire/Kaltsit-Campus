package com.byazt.xft;

import com.byazt.p253ac.InterfaceC6960vf;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8831vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wft.C10436a;

/* JADX INFO: renamed from: com.byazt.xft.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1919, 71})
public class C10707dt {

    /* JADX INFO: renamed from: i */
    public static C10707dt f49008i = new C10707dt();

    /* JADX INFO: renamed from: a */
    public int f49009a;

    /* JADX INFO: renamed from: dt */
    public volatile InterfaceC6960vf f49010dt;

    /* JADX INFO: renamed from: t */
    public int f49011t;

    /* JADX INFO: renamed from: vf */
    public C7088k f49012vf;

    /* JADX INFO: renamed from: vf */
    public static C10707dt m52517vf() {
        return f49008i;
    }

    /* JADX INFO: renamed from: a */
    private boolean m52515a() {
        this.f49010dt = C10436a.f47462vf;
        return this.f49010dt != null;
    }

    /* JADX INFO: renamed from: vf */
    public C10707dt m52520vf(C7088k c7088k) {
        if (m52515a()) {
            this.f49012vf = c7088k;
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C10707dt m52519vf(int i) {
        if (m52515a()) {
            this.f49009a = i;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C10707dt m52518a(int i) {
        if (m52515a()) {
            this.f49011t = i;
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m52521vf(Thread thread, Throwable th) {
        String str;
        if (m52515a()) {
            if (thread == null) {
                str = "";
            } else {
                str = thread.getName() + "-" + thread.getId();
            }
            this.f49010dt.mo26517vf(str, "-------fatal----------");
            this.f49010dt.mo26517vf(str, "last show rit:" + this.f49011t);
            this.f49010dt.mo26517vf(str, "last show adtype:" + this.f49009a);
            this.f49010dt.mo26517vf(str, m52516t());
            this.f49010dt.mo26519vf(str, th);
            this.f49010dt.mo26517vf(str, "-------finish----------");
            C10436a.f47462vf.m50947vf().mo36511vf();
        }
    }

    /* JADX INFO: renamed from: t */
    private String m52516t() {
        C7088k c7088k = this.f49012vf;
        if (c7088k != null) {
            return C8831vf.m41167vf(c7088k.m28288ll()).toString();
        }
        return "";
    }
}
