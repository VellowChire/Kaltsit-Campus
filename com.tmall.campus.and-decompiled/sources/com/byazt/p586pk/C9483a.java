package com.byazt.p586pk;

import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7302t;
import com.byazt.p299cf.InterfaceC7336a;
import com.byazt.p299cf.InterfaceC7337dt;
import com.byazt.p315cx.C7459z;
import com.byazt.p354eq.C7680i;
import com.byazt.p354eq.C7686vf;
import com.byazt.p354eq.C7687w;
import com.byazt.p354eq.InterfaceC7679h;
import com.byazt.p354eq.InterfaceC7683lg;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.pk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1036, 63})
public class C9483a implements InterfaceC7679h {

    /* JADX INFO: renamed from: vf */
    public C7459z f42360vf;

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: mj */
    public boolean mo33309mj() {
        return false;
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: vf */
    public void mo33310vf(InterfaceC7683lg interfaceC7683lg) {
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: vf */
    public void mo33311vf(boolean z) {
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: y */
    public boolean mo33312y() {
        return false;
    }

    public C9483a(C7459z c7459z) {
        this.f42360vf = c7459z;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: vf */
    public boolean mo27497vf() {
        C7459z c7459z = this.f42360vf;
        if (c7459z != null) {
            return c7459z.m31634dt();
        }
        return false;
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7337dt> mo27492a() {
        List<C7299a> listM31655y;
        ArrayList arrayList = new ArrayList();
        C7459z c7459z = this.f42360vf;
        if (c7459z != null && (listM31655y = c7459z.m31655y()) != null) {
            for (C7299a c7299a : listM31655y) {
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
        List<C7302t> listM31636g;
        ArrayList arrayList = new ArrayList();
        C7459z c7459z = this.f42360vf;
        if (c7459z != null && (listM31636g = c7459z.m31636g()) != null) {
            for (C7302t c7302t : listM31636g) {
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
        C7459z c7459z = this.f42360vf;
        if (c7459z != null) {
            return new C7687w(c7459z.m31635fo());
        }
        return new C7680i();
    }

    @Override // com.byazt.p299cf.InterfaceC7339t
    /* JADX INFO: renamed from: i */
    public List<InterfaceC7336a> mo27494i() {
        List<C7302t> listM31656z;
        ArrayList arrayList = new ArrayList();
        C7459z c7459z = this.f42360vf;
        if (c7459z != null && (listM31656z = c7459z.m31656z()) != null) {
            for (C7302t c7302t : listM31656z) {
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
        C7459z c7459z = this.f42360vf;
        if (c7459z != null) {
            return new C7687w(c7459z.m31640l());
        }
        return new C7680i();
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: g */
    public void mo33308g() {
        C7459z c7459z = this.f42360vf;
        if (c7459z != null) {
            c7459z.m31644vf();
        }
    }

    @Override // com.byazt.p354eq.InterfaceC7679h
    /* JADX INFO: renamed from: fo */
    public void mo33307fo() {
        C7459z c7459z = this.f42360vf;
        if (c7459z != null) {
            c7459z.m31633a();
        }
    }
}
