package com.byazt.p569op;

import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p299cf.InterfaceC7336a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p315cx.C7458y;
import com.byazt.p354eq.C7680i;
import com.byazt.p354eq.C7686vf;
import com.byazt.p354eq.C7687w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xzp.InterfaceC10869t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.op.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, 63})
public class C9324a implements InterfaceC10869t {

    /* JADX INFO: renamed from: vf */
    public C7458y f41311vf;

    public C9324a(C7458y c7458y) {
        this.f41311vf = c7458y;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: vf */
    public boolean mo27497vf() {
        C7458y c7458y = this.f41311vf;
        if (c7458y != null) {
            return c7458y.m31451td();
        }
        return false;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7337dt> mo27492a() {
        List<C7299a> listM31395fo;
        ArrayList arrayList = new ArrayList();
        C7458y c7458y = this.f41311vf;
        if (c7458y != null && (listM31395fo = c7458y.m31395fo()) != null) {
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
        C7458y c7458y = this.f41311vf;
        if (c7458y != null && (listM31415z = c7458y.m31415z()) != null) {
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
        C7458y c7458y = this.f41311vf;
        if (c7458y != null) {
            return new C7687w(c7458y.m31401lg());
        }
        return new C7680i();
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: i */
    public List<InterfaceC7336a> mo27494i() {
        List<C7302t> listM31400l;
        ArrayList arrayList = new ArrayList();
        C7458y c7458y = this.f41311vf;
        if (c7458y != null && (listM31400l = c7458y.m31400l()) != null) {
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
        C7458y c7458y = this.f41311vf;
        if (c7458y != null) {
            return new C7687w(c7458y.mo31394f_());
        }
        return new C7680i();
    }

    @Override // com.byazt.xzp.InterfaceC10869t
    /* JADX INFO: renamed from: mj */
    public void mo27495mj() {
        C7458y c7458y = this.f41311vf;
        if (c7458y != null) {
            c7458y.mo31404t();
        }
    }
}
