package com.byazt.p268au;

import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p299cf.InterfaceC7336a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p315cx.C7452ju;
import com.byazt.p354eq.C7680i;
import com.byazt.p354eq.C7686vf;
import com.byazt.p354eq.C7687w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xzp.InterfaceC10869t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.au.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1456, 63})
public class C7050a implements InterfaceC10869t {

    /* JADX INFO: renamed from: vf */
    public C7452ju f28747vf;

    public C7050a(C7452ju c7452ju) {
        this.f28747vf = c7452ju;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: vf */
    public boolean mo27497vf() {
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null) {
            return c7452ju.m31484ot();
        }
        return false;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7337dt> mo27492a() {
        List<C7299a> listM31395fo;
        ArrayList arrayList = new ArrayList();
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null && (listM31395fo = c7452ju.m31395fo()) != null) {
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
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null && (listM31415z = c7452ju.m31415z()) != null) {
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
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null) {
            return new C7687w(c7452ju.m31401lg());
        }
        return new C7680i();
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: i */
    public List<InterfaceC7336a> mo27494i() {
        List<C7302t> listM31400l;
        ArrayList arrayList = new ArrayList();
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null && (listM31400l = c7452ju.m31400l()) != null) {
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
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null) {
            return new C7687w(c7452ju.mo31394f_());
        }
        return new C7680i();
    }

    @Override // com.byazt.xzp.InterfaceC10869t
    /* JADX INFO: renamed from: mj */
    public void mo27495mj() {
        C7452ju c7452ju = this.f28747vf;
        if (c7452ju != null) {
            c7452ju.mo31404t();
        }
    }
}
