package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.ho */
/* JADX INFO: loaded from: classes8.dex */
public class C24360ho implements InterfaceC24389iq<C24360ho, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f77127a;

    /* JADX INFO: renamed from: a */
    public EnumC24357hl f77128a;

    /* JADX INFO: renamed from: a */
    private BitSet f77129a = new BitSet(1);

    /* JADX INFO: renamed from: a */
    public List<C24362hq> f77130a;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77124a = new C24406jg("NormalConfig");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77123a = new C24397iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77125b = new C24397iy("", (byte) 15, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77126c = new C24397iy("", (byte) 8, 3);

    /* JADX INFO: renamed from: a */
    public int m85200a() {
        return this.f77127a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24360ho c24360ho) {
        int iM85770a;
        int iM85773a;
        int iM85768a;
        if (!getClass().equals(c24360ho.getClass())) {
            return getClass().getName().compareTo(c24360ho.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85205a()).compareTo(Boolean.valueOf(c24360ho.m85205a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85205a() && (iM85768a = C24390ir.m85768a(this.f77127a, c24360ho.f77127a)) != 0) {
            return iM85768a;
        }
        int iCompareTo2 = Boolean.valueOf(m85207b()).compareTo(Boolean.valueOf(c24360ho.m85207b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85207b() && (iM85773a = C24390ir.m85773a(this.f77130a, c24360ho.f77130a)) != 0) {
            return iM85773a;
        }
        int iCompareTo3 = Boolean.valueOf(m85208c()).compareTo(Boolean.valueOf(c24360ho.m85208c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m85208c() || (iM85770a = C24390ir.m85770a(this.f77128a, c24360ho.f77128a)) == 0) {
            return 0;
        }
        return iM85770a;
    }

    /* JADX INFO: renamed from: a */
    public EnumC24357hl m85202a() {
        return this.f77128a;
    }

    /* JADX INFO: renamed from: a */
    public void m85203a() throws C24402jc {
        if (this.f77130a != null) {
            return;
        }
        throw new C24402jc("Required field 'configItems' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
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
                break;
            }
            short s = c24397iyMo85793a.f77755a;
            if (s != 1) {
                if (s != 2) {
                    if (s == 3 && b == 8) {
                        this.f77128a = EnumC24357hl.m85186a(abstractC24401jb.mo85790a());
                    } else {
                        C24404je.m85832a(abstractC24401jb, b);
                    }
                } else if (b == 15) {
                    C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                    this.f77130a = new ArrayList(c24398izMo85794a.f77757a);
                    for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                        C24362hq c24362hq = new C24362hq();
                        c24362hq.mo84780a(abstractC24401jb);
                        this.f77130a.add(c24362hq);
                    }
                    abstractC24401jb.mo85824i();
                }
            } else if (b == 8) {
                this.f77127a = abstractC24401jb.mo85790a();
                m85204a(true);
            }
            abstractC24401jb.mo85822g();
        }
        abstractC24401jb.mo85821f();
        if (m85205a()) {
            m85203a();
            return;
        }
        throw new C24402jc("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a */
    public void m85204a(boolean z) {
        this.f77129a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85205a() {
        return this.f77129a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85206a(C24360ho c24360ho) {
        if (c24360ho == null || this.f77127a != c24360ho.f77127a) {
            return false;
        }
        boolean zM85207b = m85207b();
        boolean zM85207b2 = c24360ho.m85207b();
        if ((zM85207b || zM85207b2) && !(zM85207b && zM85207b2 && this.f77130a.equals(c24360ho.f77130a))) {
            return false;
        }
        boolean zM85208c = m85208c();
        boolean zM85208c2 = c24360ho.m85208c();
        if (zM85208c || zM85208c2) {
            return zM85208c && zM85208c2 && this.f77128a.equals(c24360ho.f77128a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85203a();
        abstractC24401jb.mo85809a(f77124a);
        abstractC24401jb.mo85806a(f77123a);
        abstractC24401jb.mo85804a(this.f77127a);
        abstractC24401jb.mo85815b();
        if (this.f77130a != null) {
            abstractC24401jb.mo85806a(f77125b);
            abstractC24401jb.mo85807a(new C24398iz((byte) 12, this.f77130a.size()));
            Iterator<C24362hq> it = this.f77130a.iterator();
            while (it.hasNext()) {
                it.next().mo84786b(abstractC24401jb);
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        if (this.f77128a != null && m85208c()) {
            abstractC24401jb.mo85806a(f77126c);
            abstractC24401jb.mo85804a(this.f77128a.m85187a());
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85207b() {
        return this.f77130a != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85208c() {
        return this.f77128a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24360ho)) {
            return m85206a((C24360ho) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f77127a);
        sb.append(", ");
        sb.append("configItems:");
        List<C24362hq> list = this.f77130a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (m85208c()) {
            sb.append(", ");
            sb.append("type:");
            EnumC24357hl enumC24357hl = this.f77128a;
            if (enumC24357hl == null) {
                sb.append("null");
            } else {
                sb.append(enumC24357hl);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
