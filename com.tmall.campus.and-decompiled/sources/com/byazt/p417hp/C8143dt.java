package com.byazt.p417hp;

import android.text.TextUtils;
import com.byazt.ezd.C7727vf;
import com.byazt.p271az.C7082hz;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p309cr.C7415t;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.C7824e;
import com.byazt.p370fm.C7835p;
import com.byazt.p370fm.C7836pw;
import com.byazt.p399gv.C8075y;
import com.byazt.p399gv.C8076z;
import com.byazt.p417hp.AbstractC8142a;
import com.byazt.p427hz.C8196w;
import com.byazt.p505ln.C8811fo;
import com.byazt.p539nd.C9122a;
import com.byazt.p575oy.C9390c;
import com.byazt.p587pl.C9488fo;
import com.byazt.p587pl.InterfaceC9492t;
import com.byazt.p593ps.C9519a;
import com.byazt.p595pw.C9530i;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p649se.AbstractC9899h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p677ti.C10120a;
import com.byazt.p677ti.C10121t;
import com.byazt.p788yf.C10904vf;
import com.byazt.p817zn.C11136po;
import com.byazt.wuj.C10554vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.hp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 100, 71})
public class C8143dt extends AbstractC8142a<List<AbstractC9899h>> {

    /* JADX INFO: renamed from: a */
    public List<Long> f35397a;

    /* JADX INFO: renamed from: t */
    public final int f35398t;

    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public /* bridge */ /* synthetic */ void mo32396vf(C7762a c7762a, List list, List<AbstractC9899h> list2) {
        vf2(c7762a, (List<C7088k>) list, list2);
    }

    public C8143dt(C9122a c9122a, int i) {
        super(c9122a);
        this.f35397a = new CopyOnWriteArrayList();
        this.f35398t = i;
    }

    @Override // com.byazt.p417hp.AbstractC8142a
    /* JADX INFO: renamed from: vf */
    public void mo32395vf(final C7762a c7762a, final List<C7088k> list, final AbstractC8142a.vf<List<AbstractC9899h>> vfVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f35397a.add(Long.valueOf(jCurrentTimeMillis));
        final int[] iArr = {0};
        final int[] iArr2 = {list.size()};
        if (C9390c.m44357a().m52441zq() > 0) {
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.hp.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (this) {
                        try {
                            if (C8143dt.this.f35397a.contains(Long.valueOf(jCurrentTimeMillis))) {
                                C8143dt.this.f35397a.remove(Long.valueOf(jCurrentTimeMillis));
                                C8143dt.this.m36763a(c7762a, list, vfVar);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, C9390c.m44357a().m52441zq());
        }
        Iterator<C7088k> it = list.iterator();
        while (it.hasNext()) {
            final long j = jCurrentTimeMillis;
            m36767vf(it.next(), new InterfaceC9492t() { // from class: com.byazt.hp.dt.2
                @Override // com.byazt.p587pl.InterfaceC9492t
                /* JADX INFO: renamed from: vf */
                public void mo30652vf(String str) {
                    synchronized (this) {
                        int[] iArr3 = iArr;
                        int i = iArr3[0] + 1;
                        iArr3[0] = i;
                        C8143dt.this.m36766vf(j, c7762a, (List<C7088k>) list, (AbstractC8142a.vf<List<AbstractC9899h>>) vfVar, i, iArr2[0]);
                    }
                }

                @Override // com.byazt.p587pl.InterfaceC9492t
                /* JADX INFO: renamed from: vf */
                public void mo30651vf() {
                    synchronized (this) {
                        int[] iArr3 = iArr2;
                        int i = iArr3[0] - 1;
                        iArr3[0] = i;
                        C8143dt.this.m36766vf(j, c7762a, (List<C7088k>) list, (AbstractC8142a.vf<List<AbstractC9899h>>) vfVar, iArr[0], i);
                    }
                }
            });
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m36766vf(long j, C7762a c7762a, List<C7088k> list, AbstractC8142a.vf<List<AbstractC9899h>> vfVar, int i, int i2) {
        if (this.f35397a.contains(Long.valueOf(j))) {
            if (C9390c.m44357a().m52250ed() != 1 || i == i2) {
                this.f35397a.remove(Long.valueOf(j));
                m36763a(c7762a, list, vfVar);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m36767vf(C7088k c7088k, InterfaceC9492t interfaceC9492t) {
        if (C7084if.m28070z(c7088k)) {
            C10904vf.m53211vf(c7088k, interfaceC9492t);
            return;
        }
        if (C7084if.m28052fo(c7088k)) {
            C7082hz c7082hzM28068w = C7084if.m28068w(c7088k);
            if (c7082hzM28068w != null) {
                C9488fo.m45374vf(c7082hzM28068w.m28016g(), c7082hzM28068w.m28014fo(), interfaceC9492t);
                return;
            }
            return;
        }
        interfaceC9492t.mo30652vf(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36763a(final C7762a c7762a, final List<C7088k> list, final AbstractC8142a.vf<List<AbstractC9899h>> vfVar) {
        C8075y.m36203t(new Runnable() { // from class: com.byazt.hp.dt.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC9899h abstractC9899hM36764vf = C8143dt.this.m36764vf(c7762a, (C7088k) it.next());
                    if (abstractC9899hM36764vf != null) {
                        arrayList.add(abstractC9899hM36764vf);
                    }
                }
                AbstractC8142a.vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo36759vf(arrayList);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method */
    public void vf2(C7762a c7762a, List<C7088k> list, List<AbstractC9899h> list2) {
        for (int i = 0; i < list2.size(); i++) {
            AbstractC9899h abstractC9899h = list2.get(i);
            C7088k c7088k = list.get(i);
            C9122a c9122a = this.f35375vf;
            if (c9122a != null) {
                c9122a.m42852a().mo46223vf(c7762a, c7088k, (Object) abstractC9899h, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public AbstractC9899h m36764vf(C7762a c7762a, C7088k c7088k) {
        boolean z = C7104ox.m28719lg(c7088k) != null;
        int i = this.f35398t;
        if (i == 1) {
            if (z) {
                return new C10121t(C9390c.getContext(), c7088k, c7762a);
            }
            return new C10120a(C9390c.getContext(), c7088k, c7762a);
        }
        if (i != 5) {
            if (i != 9) {
                return null;
            }
            return new C7824e(C9390c.getContext(), c7088k, c7762a, this.f35398t);
        }
        if (z) {
            return new C7836pw(C9390c.getContext(), c7088k, c7762a, this.f35398t);
        }
        return new C7835p(C9390c.getContext(), c7088k, c7762a, this.f35398t);
    }

    @Override // com.byazt.p417hp.AbstractC8142a, com.byazt.p722vm.AbstractC10343vf
    /* JADX INFO: renamed from: vf */
    public void mo36754vf(int i, C7762a c7762a, C7088k c7088k) {
        int i2;
        if (c7088k == null) {
            return;
        }
        String strM36213i = (c7762a == null || !((i2 = this.f35398t) == 3 || i2 == 4)) ? null : C8076z.m36213i();
        C10554vf.m51543a(c7088k);
        if (c7088k.m28231hb() && c7088k.m28346pv() != null && !c7088k.m28346pv().isEmpty()) {
            for (C7109r c7109r : c7088k.m28346pv()) {
                if (!TextUtils.isEmpty(c7109r.m28759vf())) {
                    C9530i.m45672vf().m45674t().m33754vf(new C9519a(c7109r.m28759vf(), c7109r.m28757mj()), C7727vf.m33748a(), c7109r.m28752a(), c7109r.m28758t(), strM36213i);
                }
            }
        }
        if (TextUtils.isEmpty(C7104ox.m28725vf(c7088k))) {
            return;
        }
        if (C9390c.m44357a().m52248dt(String.valueOf(C11136po.m54514l(c7088k))) && C9390c.m44357a().m52402uz()) {
            C8196w c8196wM28724vf = C7104ox.m28724vf(4, c7088k);
            c8196wM28724vf.putExtra("material_meta", c7088k);
            c8196wM28724vf.putExtra("ad_slot", Integer.valueOf(i));
            C7415t.m31222vf(c8196wM28724vf, (InterfaceC9635fo.vf) null);
        }
    }
}
