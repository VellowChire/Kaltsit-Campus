package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.hy */
/* JADX INFO: loaded from: classes8.dex */
public class C24370hy implements InterfaceC24389iq<C24370hy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public List<C24359hn> f77361a;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77360a = new C24406jg("XmPushActionCollectData");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77359a = new C24397iy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24370hy c24370hy) {
        int iM85773a;
        if (!getClass().equals(c24370hy.getClass())) {
            return getClass().getName().compareTo(c24370hy.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85386a()).compareTo(Boolean.valueOf(c24370hy.m85386a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m85386a() || (iM85773a = C24390ir.m85773a(this.f77361a, c24370hy.f77361a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public C24370hy m85384a(List<C24359hn> list) {
        this.f77361a = list;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85385a() throws C24402jc {
        if (this.f77361a != null) {
            return;
        }
        throw new C24402jc("Required field 'dataCollectionItems' was not present! Struct: " + toString());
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
                m85385a();
                return;
            }
            if (c24397iyMo85793a.f77755a == 1 && b == 15) {
                C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                this.f77361a = new ArrayList(c24398izMo85794a.f77757a);
                for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                    C24359hn c24359hn = new C24359hn();
                    c24359hn.mo84780a(abstractC24401jb);
                    this.f77361a.add(c24359hn);
                }
                abstractC24401jb.mo85824i();
            } else {
                C24404je.m85832a(abstractC24401jb, b);
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85386a() {
        return this.f77361a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85387a(C24370hy c24370hy) {
        if (c24370hy == null) {
            return false;
        }
        boolean zM85386a = m85386a();
        boolean zM85386a2 = c24370hy.m85386a();
        if (zM85386a || zM85386a2) {
            return zM85386a && zM85386a2 && this.f77361a.equals(c24370hy.f77361a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85385a();
        abstractC24401jb.mo85809a(f77360a);
        if (this.f77361a != null) {
            abstractC24401jb.mo85806a(f77359a);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f77361a.size()));
            Iterator<C24359hn> it = this.f77361a.iterator();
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
        if (obj != null && (obj instanceof C24370hy)) {
            return m85387a((C24370hy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCollectData(");
        sb.append("dataCollectionItems:");
        List<C24359hn> list = this.f77361a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
