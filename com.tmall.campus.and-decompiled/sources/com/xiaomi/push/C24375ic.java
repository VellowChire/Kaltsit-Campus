package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.ic */
/* JADX INFO: loaded from: classes8.dex */
public class C24375ic implements InterfaceC24389iq<C24375ic, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public List<C24362hq> f77435a;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77434a = new C24406jg("XmPushActionCustomConfig");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77433a = new C24397iy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24375ic c24375ic) {
        int iM85773a;
        if (!getClass().equals(c24375ic.getClass())) {
            return getClass().getName().compareTo(c24375ic.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85500a()).compareTo(Boolean.valueOf(c24375ic.m85500a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m85500a() || (iM85773a = C24390ir.m85773a(this.f77435a, c24375ic.f77435a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public List<C24362hq> m85498a() {
        return this.f77435a;
    }

    /* JADX INFO: renamed from: a */
    public void m85499a() throws C24402jc {
        if (this.f77435a != null) {
            return;
        }
        throw new C24402jc("Required field 'customConfigs' was not present! Struct: " + toString());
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
                m85499a();
                return;
            }
            if (c24397iyMo85793a.f77755a == 1 && b == 15) {
                C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                this.f77435a = new ArrayList(c24398izMo85794a.f77757a);
                for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                    C24362hq c24362hq = new C24362hq();
                    c24362hq.mo84780a(abstractC24401jb);
                    this.f77435a.add(c24362hq);
                }
                abstractC24401jb.mo85824i();
            } else {
                C24404je.m85832a(abstractC24401jb, b);
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85500a() {
        return this.f77435a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85501a(C24375ic c24375ic) {
        if (c24375ic == null) {
            return false;
        }
        boolean zM85500a = m85500a();
        boolean zM85500a2 = c24375ic.m85500a();
        if (zM85500a || zM85500a2) {
            return zM85500a && zM85500a2 && this.f77435a.equals(c24375ic.f77435a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85499a();
        abstractC24401jb.mo85809a(f77434a);
        if (this.f77435a != null) {
            abstractC24401jb.mo85806a(f77433a);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f77435a.size()));
            Iterator<C24362hq> it = this.f77435a.iterator();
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
        if (obj != null && (obj instanceof C24375ic)) {
            return m85501a((C24375ic) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<C24362hq> list = this.f77435a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
