package com.byazt.p491kv;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.gpz.C8044y;
import com.byazt.jbv.C8494a;
import com.byazt.jbv.C8497t;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7114td;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p821zr.C11178a;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9743mj;
import com.byazt.rfk.InterfaceC9740a;

/* JADX INFO: renamed from: com.byazt.kv.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 73})
public class C8720i {

    /* JADX INFO: renamed from: a */
    public C8494a f38678a;

    /* JADX INFO: renamed from: t */
    public C8497t f38679t;

    /* JADX INFO: renamed from: vf */
    public C7088k f38680vf;

    public C8720i(C7088k c7088k, AbstractC8724vf abstractC8724vf) {
        this.f38680vf = c7088k;
        this.f38678a = new C8494a(c7088k, abstractC8724vf);
        this.f38679t = new C8497t(this.f38680vf, abstractC8724vf);
        if (c7088k == null || !C7114td.m28841vf(c7088k)) {
            return;
        }
        C6970w.m26648vf(c7088k, String.valueOf(C11136po.m54514l(c7088k)), C11136po.m54586z(c7088k), C7114td.m28835a(c7088k) ? 1 : 2, C9743mj.m46975vf(c7088k));
        final int iM28836dt = C7114td.m28836dt(this.f38680vf);
        C6970w.m26647vf().m46970vf(C9743mj.m46975vf(c7088k), new AbstractC9741dt.vf() { // from class: com.byazt.kv.i.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8044y) {
                    ((C8044y) interfaceC9740a).f34769t = iM28836dt;
                }
            }
        });
    }

    public C8720i(C7088k c7088k, AbstractC8724vf abstractC8724vf, C7762a c7762a, Context context) {
        this(c7088k, abstractC8724vf);
        this.f38678a.m38923vf(c7762a);
        this.f38678a.m38922vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m40413vf(final ViewGroup viewGroup, final View view) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.post(new Runnable() { // from class: com.byazt.kv.i.2
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                C8720i.this.m40409a(viewGroup, view);
                if (C7114td.m28835a(C8720i.this.f38680vf)) {
                    C6970w.m26641a(C9743mj.m46975vf(C8720i.this.f38680vf));
                    C6970w.m26647vf().m46970vf(C9743mj.m46975vf(C8720i.this.f38680vf), new AbstractC9741dt.vf() { // from class: com.byazt.kv.i.2.1
                        @Override // com.byazt.rfk.AbstractC9741dt.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                            if (interfaceC9740a instanceof C8044y) {
                                C8044y c8044y = (C8044y) interfaceC9740a;
                                c8044y.f34766a = C7114td.m28843y(C8720i.this.f38680vf).mo28098i();
                                c8044y.f34768i = C7114td.m28843y(C8720i.this.f38680vf).mo28097dt();
                            }
                        }
                    });
                    C7088k c7088k = C8720i.this.f38680vf;
                    C8723t.m40421vf(c7088k, C7114td.m28843y(c7088k));
                    z = C7114td.m28843y(C8720i.this.f38680vf).mo28097dt() == 0;
                    C8494a c8494a = C8720i.this.f38678a;
                    ViewGroup viewGroup2 = viewGroup;
                    c8494a.m38917a(viewGroup2, z ? viewGroup2 : view);
                    return;
                }
                if (C7114td.m28839t(C8720i.this.f38680vf)) {
                    C6970w.m26641a(C9743mj.m46975vf(C8720i.this.f38680vf));
                    C6970w.m26647vf().m46970vf(C9743mj.m46975vf(C8720i.this.f38680vf), new AbstractC9741dt.vf() { // from class: com.byazt.kv.i.2.2
                        @Override // com.byazt.rfk.AbstractC9741dt.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                            if (interfaceC9740a instanceof C8044y) {
                                C8044y c8044y = (C8044y) interfaceC9740a;
                                c8044y.f34766a = C7114td.m28838mj(C8720i.this.f38680vf).mo28098i();
                                c8044y.f34768i = C7114td.m28838mj(C8720i.this.f38680vf).mo28097dt();
                            }
                        }
                    });
                    C7088k c7088k2 = C8720i.this.f38680vf;
                    C8723t.m40421vf(c7088k2, C7114td.m28838mj(c7088k2));
                    z = C7114td.m28838mj(C8720i.this.f38680vf).mo28097dt() == 0;
                    C8497t c8497t = C8720i.this.f38679t;
                    ViewGroup viewGroup3 = viewGroup;
                    c8497t.m38858a(viewGroup3, z ? viewGroup3 : view);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40409a(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ("easy_play_tag".equals(childAt.getTag())) {
                    viewGroup.removeView(childAt);
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                View childAt2 = viewGroup2.getChildAt(i2);
                if ("easy_play_tag".equals(childAt2.getTag())) {
                    viewGroup2.removeView(childAt2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8722mj m40412vf() {
        if (C7114td.m28835a(this.f38680vf)) {
            return this.f38678a.mo38860vf();
        }
        if (C7114td.m28839t(this.f38680vf)) {
            return this.f38679t.mo38860vf();
        }
        return new InterfaceC8722mj() { // from class: com.byazt.kv.i.3
            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: a */
            public void mo38862a() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: dt */
            public void mo38863dt() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: i */
            public void mo38864i() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: t */
            public void mo38865t() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38866vf() {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38867vf(int i) {
            }

            @Override // com.byazt.p491kv.InterfaceC8722mj
            /* JADX INFO: renamed from: vf */
            public void mo38868vf(boolean z) {
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public void m40414vf(C11178a c11178a) {
        C8497t c8497t = this.f38679t;
        if (c8497t != null) {
            c8497t.m40392vf(c11178a);
        }
        C8494a c8494a = this.f38678a;
        if (c8494a != null) {
            c8494a.m40392vf(c11178a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40411a() {
        C8494a c8494a = this.f38678a;
        if (c8494a != null) {
            c8494a.m38919i();
        }
        C8497t c8497t = this.f38679t;
        if (c8497t != null) {
            c8497t.m38859t();
        }
    }
}
