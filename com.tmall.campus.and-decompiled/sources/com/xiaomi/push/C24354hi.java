package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.hi */
/* JADX INFO: loaded from: classes8.dex */
public class C24354hi implements InterfaceC24389iq<C24354hi, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public List<C24355hj> f76959a;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f76958a = new C24406jg("ClientUploadData");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f76957a = new C24397iy("", (byte) 15, 1);

    /* JADX INFO: renamed from: a */
    public int m85143a() {
        List<C24355hj> list = this.f76959a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24354hi c24354hi) {
        int iM85773a;
        if (!getClass().equals(c24354hi.getClass())) {
            return getClass().getName().compareTo(c24354hi.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85147a()).compareTo(Boolean.valueOf(c24354hi.m85147a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m85147a() || (iM85773a = C24390ir.m85773a(this.f76959a, c24354hi.f76959a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public void m85145a() throws C24402jc {
        if (this.f76959a != null) {
            return;
        }
        throw new C24402jc("Required field 'uploadDataItems' was not present! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a */
    public void m85146a(C24355hj c24355hj) {
        if (this.f76959a == null) {
            this.f76959a = new ArrayList();
        }
        this.f76959a.add(c24355hj);
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: a */
    public void mo84780a(AbstractC24401jb abstractC24401jb) throws C24402jc {
        abstractC24401jb.mo85797a();
        while (true) {
            C24397iy c24397iyMo85793a = abstractC24401jb.mo85793a();
            byte b = c24397iyMo85793a.f77753a;
            if (b == 0) {
                abstractC24401jb.mo85821f();
                m85145a();
                return;
            }
            if (c24397iyMo85793a.f77755a == 1 && b == 15) {
                C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                this.f76959a = new ArrayList(c24398izMo85794a.f77757a);
                for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                    C24355hj c24355hj = new C24355hj();
                    c24355hj.mo84780a(abstractC24401jb);
                    this.f76959a.add(c24355hj);
                }
                abstractC24401jb.mo85824i();
            } else {
                C24404je.m85832a(abstractC24401jb, b);
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85147a() {
        return this.f76959a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85148a(C24354hi c24354hi) {
        if (c24354hi == null) {
            return false;
        }
        boolean zM85147a = m85147a();
        boolean zM85147a2 = c24354hi.m85147a();
        if (zM85147a || zM85147a2) {
            return zM85147a && zM85147a2 && this.f76959a.equals(c24354hi.f76959a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85145a();
        abstractC24401jb.mo85809a(f76958a);
        if (this.f76959a != null) {
            abstractC24401jb.mo85806a(f76957a);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f76959a.size()));
            Iterator<C24355hj> it = this.f76959a.iterator();
            while (it.hasNext()) {
                it.next().mo84786b(abstractC24401jb);
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24354hi)) {
            return m85148a((C24354hi) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ClientUploadData(");
        sb.append("uploadDataItems:");
        List<C24355hj> list = this.f76959a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
