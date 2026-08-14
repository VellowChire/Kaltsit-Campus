package com.byazt.p491kv;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.gpz.C8044y;
import com.byazt.jbv.C8499w;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7111sh;
import com.byazt.p271az.C7114td;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.rfk.AbstractC9741dt;
import com.byazt.rfk.C9743mj;
import com.byazt.rfk.InterfaceC9740a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kv.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 88})
public class C8718fo {

    /* JADX INFO: renamed from: a */
    public C7762a f38669a;

    /* JADX INFO: renamed from: dt */
    public Context f38670dt;

    /* JADX INFO: renamed from: i */
    public List<C8499w> f38671i;

    /* JADX INFO: renamed from: t */
    public AbstractC8724vf f38672t;

    /* JADX INFO: renamed from: vf */
    public C7088k f38673vf;

    public C8718fo(C7088k c7088k, AbstractC8724vf abstractC8724vf) {
        this.f38673vf = c7088k;
        this.f38672t = abstractC8724vf;
        this.f38671i = new ArrayList();
        if (c7088k == null || !C7111sh.m28803a(c7088k)) {
            return;
        }
        C6970w.m26648vf(c7088k, String.valueOf(C11136po.m54514l(c7088k)), C11136po.m54586z(c7088k), 3, C9743mj.m46975vf(c7088k));
        final int iM28836dt = C7114td.m28836dt(this.f38673vf);
        C6970w.m26647vf().m46970vf(C9743mj.m46975vf(c7088k), new AbstractC9741dt.vf() { // from class: com.byazt.kv.fo.1
            @Override // com.byazt.rfk.AbstractC9741dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                if (interfaceC9740a instanceof C8044y) {
                    ((C8044y) interfaceC9740a).f34769t = iM28836dt;
                }
            }
        });
    }

    public C8718fo(C7088k c7088k, AbstractC8724vf abstractC8724vf, C7762a c7762a, Context context) {
        this(c7088k, abstractC8724vf);
        this.f38669a = c7762a;
        this.f38670dt = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m40408vf(ViewGroup viewGroup, View view) {
        final List<C7097mq> listM28804vf;
        m40406a(viewGroup, view);
        if (!C7111sh.m28803a(this.f38673vf) || (listM28804vf = C7111sh.m28804vf(this.f38673vf)) == null || listM28804vf.isEmpty()) {
            return;
        }
        C6970w.m26641a(C9743mj.m46975vf(this.f38673vf));
        if (listM28804vf.get(0) != null) {
            C6970w.m26647vf().m46970vf(C9743mj.m46975vf(this.f38673vf), new AbstractC9741dt.vf() { // from class: com.byazt.kv.fo.2
                @Override // com.byazt.rfk.AbstractC9741dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo26597vf(InterfaceC9740a interfaceC9740a) {
                    if (interfaceC9740a instanceof C8044y) {
                        C8044y c8044y = (C8044y) interfaceC9740a;
                        c8044y.f34766a = ((C7097mq) listM28804vf.get(0)).mo28098i();
                        c8044y.f34768i = ((C7097mq) listM28804vf.get(0)).mo28097dt();
                    }
                }
            });
        }
        for (C7097mq c7097mq : listM28804vf) {
            if (c7097mq != null) {
                C8723t.m40421vf(this.f38673vf, c7097mq);
                C8499w c8499w = new C8499w(this.f38673vf, this.f38672t, c7097mq);
                c8499w.m38923vf(this.f38669a);
                c8499w.m38922vf(this.f38670dt);
                c8499w.m38917a(viewGroup, c7097mq.mo28097dt() == 0 ? viewGroup : view);
                this.f38671i.add(c8499w);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40406a(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ("overlay_tag".equals(childAt.getTag())) {
                    viewGroup.removeView(childAt);
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                View childAt2 = viewGroup2.getChildAt(i2);
                if ("overlay_tag".equals(childAt2.getTag())) {
                    viewGroup2.removeView(childAt2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40407vf() {
        for (C8499w c8499w : this.f38671i) {
            if (c8499w != null) {
                c8499w.m38923vf((C7762a) null);
                c8499w.m38922vf((Context) null);
                c8499w.m38919i();
            }
        }
        this.f38671i.clear();
    }
}
