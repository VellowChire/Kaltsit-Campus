package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.hq */
/* JADX INFO: loaded from: classes8.dex */
public class C24362hq implements InterfaceC24389iq<C24362hq, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f77196a;

    /* JADX INFO: renamed from: a */
    public long f77197a;

    /* JADX INFO: renamed from: a */
    public String f77198a;

    /* JADX INFO: renamed from: a */
    private BitSet f77199a = new BitSet(6);

    /* JADX INFO: renamed from: a */
    public boolean f77200a;

    /* JADX INFO: renamed from: b */
    public int f77201b;

    /* JADX INFO: renamed from: b */
    public boolean f77202b;

    /* JADX INFO: renamed from: c */
    public int f77203c;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77189a = new C24406jg("OnlineConfigItem");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77188a = new C24397iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77190b = new C24397iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77191c = new C24397iy("", (byte) 2, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77192d = new C24397iy("", (byte) 8, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77193e = new C24397iy("", (byte) 10, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77194f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77195g = new C24397iy("", (byte) 2, 7);

    /* JADX INFO: renamed from: a */
    public int m85209a() {
        return this.f77196a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24362hq c24362hq) {
        int iM85777a;
        int iM85771a;
        int iM85769a;
        int iM85768a;
        int iM85777a2;
        int iM85768a2;
        int iM85768a3;
        if (!getClass().equals(c24362hq.getClass())) {
            return getClass().getName().compareTo(c24362hq.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85215a()).compareTo(Boolean.valueOf(c24362hq.m85215a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85215a() && (iM85768a3 = C24390ir.m85768a(this.f77196a, c24362hq.f77196a)) != 0) {
            return iM85768a3;
        }
        int iCompareTo2 = Boolean.valueOf(m85219b()).compareTo(Boolean.valueOf(c24362hq.m85219b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85219b() && (iM85768a2 = C24390ir.m85768a(this.f77201b, c24362hq.f77201b)) != 0) {
            return iM85768a2;
        }
        int iCompareTo3 = Boolean.valueOf(m85222c()).compareTo(Boolean.valueOf(c24362hq.m85222c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85222c() && (iM85777a2 = C24390ir.m85777a(this.f77200a, c24362hq.f77200a)) != 0) {
            return iM85777a2;
        }
        int iCompareTo4 = Boolean.valueOf(m85224d()).compareTo(Boolean.valueOf(c24362hq.m85224d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85224d() && (iM85768a = C24390ir.m85768a(this.f77203c, c24362hq.f77203c)) != 0) {
            return iM85768a;
        }
        int iCompareTo5 = Boolean.valueOf(m85226e()).compareTo(Boolean.valueOf(c24362hq.m85226e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85226e() && (iM85769a = C24390ir.m85769a(this.f77197a, c24362hq.f77197a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85228f()).compareTo(Boolean.valueOf(c24362hq.m85228f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85228f() && (iM85771a = C24390ir.m85771a(this.f77198a, c24362hq.f77198a)) != 0) {
            return iM85771a;
        }
        int iCompareTo7 = Boolean.valueOf(m85230h()).compareTo(Boolean.valueOf(c24362hq.m85230h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!m85230h() || (iM85777a = C24390ir.m85777a(this.f77202b, c24362hq.f77202b)) == 0) {
            return 0;
        }
        return iM85777a;
    }

    /* JADX INFO: renamed from: a */
    public long m85211a() {
        return this.f77197a;
    }

    /* JADX INFO: renamed from: a */
    public String m85212a() {
        return this.f77198a;
    }

    /* JADX INFO: renamed from: a */
    public void m85213a() {
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: a */
    public void mo84780a(AbstractC24401jb abstractC24401jb) {
        abstractC24401jb.mo85797a();
        while (true) {
            C24397iy c24397iyMo85793a = abstractC24401jb.mo85793a();
            byte b = c24397iyMo85793a.f77753a;
            if (b == 0) {
                abstractC24401jb.mo85821f();
                m85213a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 8) {
                        this.f77196a = abstractC24401jb.mo85790a();
                        m85214a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 8) {
                        this.f77201b = abstractC24401jb.mo85790a();
                        m85218b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 2) {
                        this.f77200a = abstractC24401jb.mo85814a();
                        m85221c(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 8) {
                        this.f77203c = abstractC24401jb.mo85790a();
                        m85223d(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 10) {
                        this.f77197a = abstractC24401jb.mo85792a();
                        m85225e(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77198a = abstractC24401jb.mo85798a();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 2) {
                        this.f77202b = abstractC24401jb.mo85814a();
                        m85227f(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85214a(boolean z) {
        this.f77199a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85215a() {
        return this.f77199a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85216a(C24362hq c24362hq) {
        if (c24362hq == null) {
            return false;
        }
        boolean zM85215a = m85215a();
        boolean zM85215a2 = c24362hq.m85215a();
        if ((zM85215a || zM85215a2) && !(zM85215a && zM85215a2 && this.f77196a == c24362hq.f77196a)) {
            return false;
        }
        boolean zM85219b = m85219b();
        boolean zM85219b2 = c24362hq.m85219b();
        if ((zM85219b || zM85219b2) && !(zM85219b && zM85219b2 && this.f77201b == c24362hq.f77201b)) {
            return false;
        }
        boolean zM85222c = m85222c();
        boolean zM85222c2 = c24362hq.m85222c();
        if ((zM85222c || zM85222c2) && !(zM85222c && zM85222c2 && this.f77200a == c24362hq.f77200a)) {
            return false;
        }
        boolean zM85224d = m85224d();
        boolean zM85224d2 = c24362hq.m85224d();
        if ((zM85224d || zM85224d2) && !(zM85224d && zM85224d2 && this.f77203c == c24362hq.f77203c)) {
            return false;
        }
        boolean zM85226e = m85226e();
        boolean zM85226e2 = c24362hq.m85226e();
        if ((zM85226e || zM85226e2) && !(zM85226e && zM85226e2 && this.f77197a == c24362hq.f77197a)) {
            return false;
        }
        boolean zM85228f = m85228f();
        boolean zM85228f2 = c24362hq.m85228f();
        if ((zM85228f || zM85228f2) && !(zM85228f && zM85228f2 && this.f77198a.equals(c24362hq.f77198a))) {
            return false;
        }
        boolean zM85230h = m85230h();
        boolean zM85230h2 = c24362hq.m85230h();
        if (zM85230h || zM85230h2) {
            return zM85230h && zM85230h2 && this.f77202b == c24362hq.f77202b;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m85217b() {
        return this.f77201b;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m85213a();
        abstractC24401jb.mo85809a(f77189a);
        if (m85215a()) {
            abstractC24401jb.mo85806a(f77188a);
            abstractC24401jb.mo85804a(this.f77196a);
            abstractC24401jb.mo85815b();
        }
        if (m85219b()) {
            abstractC24401jb.mo85806a(f77190b);
            abstractC24401jb.mo85804a(this.f77201b);
            abstractC24401jb.mo85815b();
        }
        if (m85222c()) {
            abstractC24401jb.mo85806a(f77191c);
            abstractC24401jb.mo85813a(this.f77200a);
            abstractC24401jb.mo85815b();
        }
        if (m85224d()) {
            abstractC24401jb.mo85806a(f77192d);
            abstractC24401jb.mo85804a(this.f77203c);
            abstractC24401jb.mo85815b();
        }
        if (m85226e()) {
            abstractC24401jb.mo85806a(f77193e);
            abstractC24401jb.mo85805a(this.f77197a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77198a != null && m85228f()) {
            abstractC24401jb.mo85806a(f77194f);
            abstractC24401jb.mo85810a(this.f77198a);
            abstractC24401jb.mo85815b();
        }
        if (m85230h()) {
            abstractC24401jb.mo85806a(f77195g);
            abstractC24401jb.mo85813a(this.f77202b);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85218b(boolean z) {
        this.f77199a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85219b() {
        return this.f77199a.get(1);
    }

    /* JADX INFO: renamed from: c */
    public int m85220c() {
        return this.f77203c;
    }

    /* JADX INFO: renamed from: c */
    public void m85221c(boolean z) {
        this.f77199a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85222c() {
        return this.f77199a.get(2);
    }

    /* JADX INFO: renamed from: d */
    public void m85223d(boolean z) {
        this.f77199a.set(3, z);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85224d() {
        return this.f77199a.get(3);
    }

    /* JADX INFO: renamed from: e */
    public void m85225e(boolean z) {
        this.f77199a.set(4, z);
    }

    /* JADX INFO: renamed from: e */
    public boolean m85226e() {
        return this.f77199a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24362hq)) {
            return m85216a((C24362hq) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m85227f(boolean z) {
        this.f77199a.set(5, z);
    }

    /* JADX INFO: renamed from: f */
    public boolean m85228f() {
        return this.f77198a != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85229g() {
        return this.f77202b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85230h() {
        return this.f77199a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m85215a()) {
            sb.append("key:");
            sb.append(this.f77196a);
            z = false;
        } else {
            z = true;
        }
        if (m85219b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f77201b);
            z = false;
        }
        if (m85222c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f77200a);
            z = false;
        }
        if (m85224d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f77203c);
            z = false;
        }
        if (m85226e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f77197a);
            z = false;
        }
        if (m85228f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f77198a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        } else {
            z2 = z;
        }
        if (m85230h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f77202b);
        }
        sb.append(")");
        return sb.toString();
    }
}
