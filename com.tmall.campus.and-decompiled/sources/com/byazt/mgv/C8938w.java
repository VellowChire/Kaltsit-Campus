package com.byazt.mgv;

import com.byazt.bhf.C7232y;
import com.byazt.p271az.C7084if;
import com.byazt.p307co.InterfaceC7409vf;
import com.byazt.p490kt.C8694a;
import com.byazt.p490kt.C8695dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p704uq.C10254a;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10262y;

/* JADX INFO: renamed from: com.byazt.mgv.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 250, 80})
public class C8938w {

    /* JADX INFO: renamed from: a */
    public C10254a f39644a;

    /* JADX INFO: renamed from: t */
    public InterfaceC8936t<C10262y, C10258mj> f39645t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7409vf f39646vf;

    public C8938w(C10254a c10254a, InterfaceC8936t<C10262y, C10258mj> interfaceC8936t) {
        if (c10254a == null || interfaceC8936t == null) {
            return;
        }
        this.f39644a = c10254a;
        this.f39645t = interfaceC8936t;
        if (c10254a.m50149fo() == 1) {
            this.f39646vf = new C8694a();
        } else {
            this.f39646vf = new C8695dt();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41785vf() {
        return this.f39646vf instanceof C8695dt;
    }

    /* JADX INFO: renamed from: a */
    public void m41784a() {
        C10254a c10254a = this.f39644a;
        if (c10254a == null || this.f39645t == null) {
            return;
        }
        InterfaceC7409vf interfaceC7409vf = this.f39646vf;
        if (interfaceC7409vf instanceof C8694a) {
            interfaceC7409vf.mo31192vf(c10254a, new InterfaceC8936t<C10262y, C10258mj>() { // from class: com.byazt.mgv.w.1
                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29808t(C10262y c10262y) {
                    if (c10262y != null) {
                        c10262y.m50234i(false);
                    }
                    C8938w.this.f39645t.mo29808t(c10262y);
                }

                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29807a(C10262y c10262y) {
                    if (c10262y != null) {
                        c10262y.m50234i(true);
                    }
                    C8938w.this.f39645t.mo29807a(c10262y);
                    C7232y.m29836vf(C8938w.this.f39644a.m50159z());
                }

                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29810vf(C10258mj c10258mj) {
                    C8938w.this.f39645t.mo29810vf(c10258mj);
                }
            });
        } else {
            interfaceC7409vf.mo31192vf(c10254a, new InterfaceC8936t<C10262y, C10258mj>() { // from class: com.byazt.mgv.w.2
                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                public void mo29808t(C10262y c10262y) {
                    if (c10262y != null) {
                        c10262y.m50234i(false);
                    }
                    C8938w.this.f39645t.mo29808t(c10262y);
                }

                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29807a(C10262y c10262y) {
                    if (c10262y != null) {
                        c10262y.m50234i(true);
                    }
                    C8938w.this.f39645t.mo29807a(c10262y);
                }

                @Override // com.byazt.mgv.InterfaceC8936t
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo29810vf(C10258mj c10258mj) {
                    if (C8938w.this.f39644a.m50153l() && C8938w.this.f39644a.mo50210a() != null) {
                        C7084if.m28064vf(C8938w.this.f39644a.mo50210a(), 1);
                    }
                    new C8694a().mo31192vf(C8938w.this.f39644a, C8938w.this.f39645t);
                }
            });
        }
    }
}
