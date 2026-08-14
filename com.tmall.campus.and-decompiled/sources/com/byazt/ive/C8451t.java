package com.byazt.ive;

import com.byazt.p288bt.InterfaceC7275i;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p299cf.InterfaceC7336a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p315cx.C7450g;
import com.byazt.p354eq.C7680i;
import com.byazt.p354eq.C7686vf;
import com.byazt.p354eq.C7687w;
import com.byazt.p354eq.InterfaceC7679h;
import com.byazt.p354eq.InterfaceC7683lg;
import com.byazt.p420hs.C8155a;
import com.byazt.p551nt.C9234l;
import com.byazt.p551nt.C9235lg;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ive.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 15})
public class C8451t implements InterfaceC7679h {

    /* JADX INFO: renamed from: a */
    public C10105a f37249a;

    /* JADX INFO: renamed from: t */
    public C7450g f37250t;

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f37251vf;

    public C8451t(C7450g c7450g, AbstractC10288t abstractC10288t, C10105a c10105a) {
        this.f37251vf = abstractC10288t;
        this.f37249a = c10105a;
        this.f37250t = c7450g;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: vf */
    public boolean mo27497vf() {
        if (this.f37249a == null || this.f37251vf == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f37251vf);
        C10923w.m53338vf(arrayList, (List<AbstractC10288t>) null, (List<AbstractC10288t>) null, this.f37249a, 0);
        return this.f37251vf.isReady(this.f37249a.mo49178c());
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7337dt> mo27492a() {
        List<C7299a> listM31395fo;
        ArrayList arrayList = new ArrayList();
        C7450g c7450g = this.f37250t;
        if (c7450g != null && (listM31395fo = c7450g.m31395fo()) != null) {
            for (C7299a c7299a : listM31395fo) {
                if (c7299a != null) {
                    arrayList.add(new C7686vf(c7299a));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: t */
    public List<InterfaceC7336a> mo27496t() {
        List<C7302t> listM31415z;
        ArrayList arrayList = new ArrayList();
        C7450g c7450g = this.f37250t;
        if (c7450g != null && (listM31415z = c7450g.m31415z()) != null) {
            for (C7302t c7302t : listM31415z) {
                if (c7302t != null) {
                    arrayList.add(new C7687w(c7302t));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: dt */
    public InterfaceC7336a mo27493dt() {
        C10105a c10105a;
        if (this.f37251vf != null && (c10105a = this.f37249a) != null) {
            if (!c10105a.m49207o() && !C8155a.m36855a().m41508s()) {
                return new C7680i();
            }
            return new C7687w(C9234l.m43532vf(this.f37249a, this.f37251vf, false));
        }
        return new C7680i();
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: i */
    public List<InterfaceC7336a> mo27494i() {
        List<C7302t> listM31400l;
        ArrayList arrayList = new ArrayList();
        C7450g c7450g = this.f37250t;
        if (c7450g != null && (listM31400l = c7450g.m31400l()) != null) {
            for (C7302t c7302t : listM31400l) {
                if (c7302t != null) {
                    arrayList.add(new C7687w(c7302t));
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: w */
    public InterfaceC7336a mo27498w() {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t == null || !abstractC10288t.isHasShowCallback() || C9235lg.m43543vf()) {
            return new C7680i();
        }
        return new C7687w(C9234l.m43532vf(this.f37249a, this.f37251vf, true));
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: mj */
    public boolean mo33309mj() {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            return abstractC10288t.hasDislike();
        }
        return false;
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: vf */
    public void mo33311vf(boolean z) {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            abstractC10288t.setUseCustomVideo(z);
        }
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: vf */
    public void mo33310vf(final InterfaceC7683lg interfaceC7683lg) {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            abstractC10288t.setGmShakeViewListener(new InterfaceC7275i() { // from class: com.byazt.ive.t.1
                @Override // com.byazt.p288bt.InterfaceC7275i
                /* JADX INFO: renamed from: vf */
                public void mo30207vf() {
                    InterfaceC7683lg interfaceC7683lg2 = interfaceC7683lg;
                    if (interfaceC7683lg2 != null) {
                        interfaceC7683lg2.mo33305vf();
                    }
                }
            });
        }
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: y */
    public boolean mo33312y() {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            return abstractC10288t.isExpressAd();
        }
        return false;
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: g */
    public void mo33308g() {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            abstractC10288t.onResume();
        }
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: fo */
    public void mo33307fo() {
        AbstractC10288t abstractC10288t = this.f37251vf;
        if (abstractC10288t != null) {
            abstractC10288t.onPause();
        }
    }
}
