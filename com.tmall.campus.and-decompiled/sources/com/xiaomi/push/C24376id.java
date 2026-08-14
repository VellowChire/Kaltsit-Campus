package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.id */
/* JADX INFO: loaded from: classes8.dex */
public class C24376id implements InterfaceC24389iq<C24376id, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public List<C24360ho> f77438a;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77437a = new C24406jg("XmPushActionNormalConfig");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77436a = new C24397iy("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24376id c24376id) {
        int iM85773a;
        if (!getClass().equals(c24376id.getClass())) {
            return getClass().getName().compareTo(c24376id.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85505a()).compareTo(Boolean.valueOf(c24376id.m85505a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m85505a() || (iM85773a = C24390ir.m85773a(this.f77438a, c24376id.f77438a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public List<C24360ho> m85503a() {
        return this.f77438a;
    }

    /* JADX INFO: renamed from: a */
    public void m85504a() throws C24402jc {
        if (this.f77438a != null) {
            return;
        }
        throw new C24402jc("Required field 'normalConfigs' was not present! Struct: " + toString());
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
                m85504a();
                return;
            }
            if (c24397iyMo85793a.f77755a == 1 && b == 15) {
                C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                this.f77438a = new ArrayList(c24398izMo85794a.f77757a);
                for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                    C24360ho c24360ho = new C24360ho();
                    c24360ho.mo84780a(abstractC24401jb);
                    this.f77438a.add(c24360ho);
                }
                abstractC24401jb.mo85824i();
            } else {
                C24404je.m85832a(abstractC24401jb, b);
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85505a() {
        return this.f77438a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85506a(C24376id c24376id) {
        if (c24376id == null) {
            return false;
        }
        boolean zM85505a = m85505a();
        boolean zM85505a2 = c24376id.m85505a();
        if (zM85505a || zM85505a2) {
            return zM85505a && zM85505a2 && this.f77438a.equals(c24376id.f77438a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85504a();
        abstractC24401jb.mo85809a(f77437a);
        if (this.f77438a != null) {
            abstractC24401jb.mo85806a(f77436a);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f77438a.size()));
            Iterator<C24360ho> it = this.f77438a.iterator();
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
        if (obj != null && (obj instanceof C24376id)) {
            return m85506a((C24376id) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<C24360ho> list = this.f77438a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
