package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.ey */
/* JADX INFO: loaded from: classes8.dex */
public class C24289ey implements InterfaceC24389iq<C24289ey, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public String f76614a;

    /* JADX INFO: renamed from: a */
    public List<C24288ex> f76615a;

    /* JADX INFO: renamed from: b */
    public String f76616b;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f76611a = new C24406jg("StatsEvents");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f76610a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f76612b = new C24397iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f76613c = new C24397iy("", (byte) 15, 3);

    public C24289ey() {
    }

    public C24289ey(String str, List<C24288ex> list) {
        this();
        this.f76614a = str;
        this.f76615a = list;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24289ey c24289ey) {
        int iM85773a;
        int iM85771a;
        int iM85771a2;
        if (!getClass().equals(c24289ey.getClass())) {
            return getClass().getName().compareTo(c24289ey.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m84808a()).compareTo(Boolean.valueOf(c24289ey.m84808a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m84808a() && (iM85771a2 = C24390ir.m85771a(this.f76614a, c24289ey.f76614a)) != 0) {
            return iM85771a2;
        }
        int iCompareTo2 = Boolean.valueOf(m84810b()).compareTo(Boolean.valueOf(c24289ey.m84810b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m84810b() && (iM85771a = C24390ir.m85771a(this.f76616b, c24289ey.f76616b)) != 0) {
            return iM85771a;
        }
        int iCompareTo3 = Boolean.valueOf(m84811c()).compareTo(Boolean.valueOf(c24289ey.m84811c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m84811c() || (iM85773a = C24390ir.m85773a(this.f76615a, c24289ey.f76615a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public C24289ey m84806a(String str) {
        this.f76616b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m84807a() throws C24402jc {
        if (this.f76614a == null) {
            throw new C24402jc("Required field 'uuid' was not present! Struct: " + toString());
        }
        if (this.f76615a != null) {
            return;
        }
        throw new C24402jc("Required field 'events' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo84780a(AbstractC24401jb abstractC24401jb) throws C24402jc {
        abstractC24401jb.mo85797a();
        while (true) {
            C24397iy c24397iyMo85793a = abstractC24401jb.mo85793a();
            byte b = c24397iyMo85793a.f77753a;
            if (b == 0) {
                abstractC24401jb.mo85821f();
                m84807a();
                return;
            }
            short s = c24397iyMo85793a.f77755a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 15) {
                        C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                        this.f76615a = new ArrayList(c24398izMo85794a.f77757a);
                        for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                            C24288ex c24288ex = new C24288ex();
                            c24288ex.mo84780a(abstractC24401jb);
                            this.f76615a.add(c24288ex);
                        }
                        abstractC24401jb.mo85824i();
                    } else {
                        C24404je.m85832a(abstractC24401jb, b);
                    }
                } else if (b == 11) {
                    this.f76616b = abstractC24401jb.mo85798a();
                }
            } else if (b == 11) {
                this.f76614a = abstractC24401jb.mo85798a();
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m84808a() {
        return this.f76614a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84809a(C24289ey c24289ey) {
        if (c24289ey == null) {
            return false;
        }
        boolean zM84808a = m84808a();
        boolean zM84808a2 = c24289ey.m84808a();
        if ((zM84808a || zM84808a2) && !(zM84808a && zM84808a2 && this.f76614a.equals(c24289ey.f76614a))) {
            return false;
        }
        boolean zM84810b = m84810b();
        boolean zM84810b2 = c24289ey.m84810b();
        if ((zM84810b || zM84810b2) && !(zM84810b && zM84810b2 && this.f76616b.equals(c24289ey.f76616b))) {
            return false;
        }
        boolean zM84811c = m84811c();
        boolean zM84811c2 = c24289ey.m84811c();
        if (zM84811c || zM84811c2) {
            return zM84811c && zM84811c2 && this.f76615a.equals(c24289ey.f76615a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m84807a();
        abstractC24401jb.mo85809a(f76611a);
        if (this.f76614a != null) {
            abstractC24401jb.mo85806a(f76610a);
            abstractC24401jb.mo85810a(this.f76614a);
            abstractC24401jb.mo85815b();
        }
        if (this.f76616b != null && m84810b()) {
            abstractC24401jb.mo85806a(f76612b);
            abstractC24401jb.mo85810a(this.f76616b);
            abstractC24401jb.mo85815b();
        }
        if (this.f76615a != null) {
            abstractC24401jb.mo85806a(f76613c);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f76615a.size()));
            Iterator<C24288ex> it = this.f76615a.iterator();
            while (it.hasNext()) {
                it.next().mo84786b(abstractC24401jb);
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m84810b() {
        return this.f76616b != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m84811c() {
        return this.f76615a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24289ey)) {
            return m84809a((C24289ey) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvents(");
        sb.append("uuid:");
        String str = this.f76614a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m84810b()) {
            sb.append(", ");
            sb.append("operator:");
            String str2 = this.f76616b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("events:");
        List<C24288ex> list = this.f76615a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
