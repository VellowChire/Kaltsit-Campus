package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.ex */
/* JADX INFO: loaded from: classes8.dex */
public class C24288ex implements InterfaceC24389iq<C24288ex, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public byte f76599a;

    /* JADX INFO: renamed from: a */
    public int f76600a;

    /* JADX INFO: renamed from: a */
    public String f76601a;

    /* JADX INFO: renamed from: a */
    private BitSet f76602a = new BitSet(6);

    /* JADX INFO: renamed from: b */
    public int f76603b;

    /* JADX INFO: renamed from: b */
    public String f76604b;

    /* JADX INFO: renamed from: c */
    public int f76605c;

    /* JADX INFO: renamed from: c */
    public String f76606c;

    /* JADX INFO: renamed from: d */
    public int f76607d;

    /* JADX INFO: renamed from: d */
    public String f76608d;

    /* JADX INFO: renamed from: e */
    public int f76609e;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f76589a = new C24406jg("StatsEvent");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f76588a = new C24397iy("", (byte) 3, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f76590b = new C24397iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f76591c = new C24397iy("", (byte) 8, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f76592d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f76593e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f76594f = new C24397iy("", (byte) 8, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f76595g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f76596h = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f76597i = new C24397iy("", (byte) 8, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f76598j = new C24397iy("", (byte) 8, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24288ex c24288ex) {
        int iM85768a;
        int iM85768a2;
        int iM85771a;
        int iM85771a2;
        int iM85768a3;
        int iM85771a3;
        int iM85771a4;
        int iM85768a4;
        int iM85768a5;
        int iM85767a;
        if (!getClass().equals(c24288ex.getClass())) {
            return getClass().getName().compareTo(c24288ex.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m84782a()).compareTo(Boolean.valueOf(c24288ex.m84782a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m84782a() && (iM85767a = C24390ir.m85767a(this.f76599a, c24288ex.f76599a)) != 0) {
            return iM85767a;
        }
        int iCompareTo2 = Boolean.valueOf(m84788b()).compareTo(Boolean.valueOf(c24288ex.m84788b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m84788b() && (iM85768a5 = C24390ir.m85768a(this.f76600a, c24288ex.f76600a)) != 0) {
            return iM85768a5;
        }
        int iCompareTo3 = Boolean.valueOf(m84792c()).compareTo(Boolean.valueOf(c24288ex.m84792c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m84792c() && (iM85768a4 = C24390ir.m85768a(this.f76603b, c24288ex.f76603b)) != 0) {
            return iM85768a4;
        }
        int iCompareTo4 = Boolean.valueOf(m84796d()).compareTo(Boolean.valueOf(c24288ex.m84796d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m84796d() && (iM85771a4 = C24390ir.m85771a(this.f76601a, c24288ex.f76601a)) != 0) {
            return iM85771a4;
        }
        int iCompareTo5 = Boolean.valueOf(m84798e()).compareTo(Boolean.valueOf(c24288ex.m84798e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m84798e() && (iM85771a3 = C24390ir.m85771a(this.f76604b, c24288ex.f76604b)) != 0) {
            return iM85771a3;
        }
        int iCompareTo6 = Boolean.valueOf(m84800f()).compareTo(Boolean.valueOf(c24288ex.m84800f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m84800f() && (iM85768a3 = C24390ir.m85768a(this.f76605c, c24288ex.f76605c)) != 0) {
            return iM85768a3;
        }
        int iCompareTo7 = Boolean.valueOf(m84801g()).compareTo(Boolean.valueOf(c24288ex.m84801g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m84801g() && (iM85771a2 = C24390ir.m85771a(this.f76606c, c24288ex.f76606c)) != 0) {
            return iM85771a2;
        }
        int iCompareTo8 = Boolean.valueOf(m84802h()).compareTo(Boolean.valueOf(c24288ex.m84802h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m84802h() && (iM85771a = C24390ir.m85771a(this.f76608d, c24288ex.f76608d)) != 0) {
            return iM85771a;
        }
        int iCompareTo9 = Boolean.valueOf(m84803i()).compareTo(Boolean.valueOf(c24288ex.m84803i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m84803i() && (iM85768a2 = C24390ir.m85768a(this.f76607d, c24288ex.f76607d)) != 0) {
            return iM85768a2;
        }
        int iCompareTo10 = Boolean.valueOf(m84804j()).compareTo(Boolean.valueOf(c24288ex.m84804j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m84804j() || (iM85768a = C24390ir.m85768a(this.f76609e, c24288ex.f76609e)) == 0) {
            return 0;
        }
        return iM85768a;
    }

    /* JADX INFO: renamed from: a */
    public C24288ex m84776a(byte b) {
        this.f76599a = b;
        m84781a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24288ex m84777a(int i) {
        this.f76600a = i;
        m84787b(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24288ex m84778a(String str) {
        this.f76601a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m84779a() throws C24402jc {
        if (this.f76601a != null) {
            return;
        }
        throw new C24402jc("Required field 'connpt' was not present! Struct: " + toString());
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
                if (!m84782a()) {
                    throw new C24402jc("Required field 'chid' was not found in serialized data! Struct: " + toString());
                }
                if (!m84788b()) {
                    throw new C24402jc("Required field 'type' was not found in serialized data! Struct: " + toString());
                }
                if (m84792c()) {
                    m84779a();
                    return;
                }
                throw new C24402jc("Required field 'value' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 3) {
                        this.f76599a = abstractC24401jb.mo85788a();
                        m84781a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 8) {
                        this.f76600a = abstractC24401jb.mo85790a();
                        m84787b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 8) {
                        this.f76603b = abstractC24401jb.mo85790a();
                        m84791c(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f76601a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f76604b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 8) {
                        this.f76605c = abstractC24401jb.mo85790a();
                        m84795d(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f76606c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f76608d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 8) {
                        this.f76607d = abstractC24401jb.mo85790a();
                        m84797e(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 8) {
                        this.f76609e = abstractC24401jb.mo85790a();
                        m84799f(true);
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
    public void m84781a(boolean z) {
        this.f76602a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84782a() {
        return this.f76602a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84783a(C24288ex c24288ex) {
        if (c24288ex == null || this.f76599a != c24288ex.f76599a || this.f76600a != c24288ex.f76600a || this.f76603b != c24288ex.f76603b) {
            return false;
        }
        boolean zM84796d = m84796d();
        boolean zM84796d2 = c24288ex.m84796d();
        if ((zM84796d || zM84796d2) && !(zM84796d && zM84796d2 && this.f76601a.equals(c24288ex.f76601a))) {
            return false;
        }
        boolean zM84798e = m84798e();
        boolean zM84798e2 = c24288ex.m84798e();
        if ((zM84798e || zM84798e2) && !(zM84798e && zM84798e2 && this.f76604b.equals(c24288ex.f76604b))) {
            return false;
        }
        boolean zM84800f = m84800f();
        boolean zM84800f2 = c24288ex.m84800f();
        if ((zM84800f || zM84800f2) && !(zM84800f && zM84800f2 && this.f76605c == c24288ex.f76605c)) {
            return false;
        }
        boolean zM84801g = m84801g();
        boolean zM84801g2 = c24288ex.m84801g();
        if ((zM84801g || zM84801g2) && !(zM84801g && zM84801g2 && this.f76606c.equals(c24288ex.f76606c))) {
            return false;
        }
        boolean zM84802h = m84802h();
        boolean zM84802h2 = c24288ex.m84802h();
        if ((zM84802h || zM84802h2) && !(zM84802h && zM84802h2 && this.f76608d.equals(c24288ex.f76608d))) {
            return false;
        }
        boolean zM84803i = m84803i();
        boolean zM84803i2 = c24288ex.m84803i();
        if ((zM84803i || zM84803i2) && !(zM84803i && zM84803i2 && this.f76607d == c24288ex.f76607d)) {
            return false;
        }
        boolean zM84804j = m84804j();
        boolean zM84804j2 = c24288ex.m84804j();
        if (zM84804j || zM84804j2) {
            return zM84804j && zM84804j2 && this.f76609e == c24288ex.f76609e;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24288ex m84784b(int i) {
        this.f76603b = i;
        m84791c(true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C24288ex m84785b(String str) {
        this.f76604b = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m84779a();
        abstractC24401jb.mo85809a(f76589a);
        abstractC24401jb.mo85806a(f76588a);
        abstractC24401jb.mo85803a(this.f76599a);
        abstractC24401jb.mo85815b();
        abstractC24401jb.mo85806a(f76590b);
        abstractC24401jb.mo85804a(this.f76600a);
        abstractC24401jb.mo85815b();
        abstractC24401jb.mo85806a(f76591c);
        abstractC24401jb.mo85804a(this.f76603b);
        abstractC24401jb.mo85815b();
        if (this.f76601a != null) {
            abstractC24401jb.mo85806a(f76592d);
            abstractC24401jb.mo85810a(this.f76601a);
            abstractC24401jb.mo85815b();
        }
        if (this.f76604b != null && m84798e()) {
            abstractC24401jb.mo85806a(f76593e);
            abstractC24401jb.mo85810a(this.f76604b);
            abstractC24401jb.mo85815b();
        }
        if (m84800f()) {
            abstractC24401jb.mo85806a(f76594f);
            abstractC24401jb.mo85804a(this.f76605c);
            abstractC24401jb.mo85815b();
        }
        if (this.f76606c != null && m84801g()) {
            abstractC24401jb.mo85806a(f76595g);
            abstractC24401jb.mo85810a(this.f76606c);
            abstractC24401jb.mo85815b();
        }
        if (this.f76608d != null && m84802h()) {
            abstractC24401jb.mo85806a(f76596h);
            abstractC24401jb.mo85810a(this.f76608d);
            abstractC24401jb.mo85815b();
        }
        if (m84803i()) {
            abstractC24401jb.mo85806a(f76597i);
            abstractC24401jb.mo85804a(this.f76607d);
            abstractC24401jb.mo85815b();
        }
        if (m84804j()) {
            abstractC24401jb.mo85806a(f76598j);
            abstractC24401jb.mo85804a(this.f76609e);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m84787b(boolean z) {
        this.f76602a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m84788b() {
        return this.f76602a.get(1);
    }

    /* JADX INFO: renamed from: c */
    public C24288ex m84789c(int i) {
        this.f76605c = i;
        m84795d(true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C24288ex m84790c(String str) {
        this.f76606c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m84791c(boolean z) {
        this.f76602a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m84792c() {
        return this.f76602a.get(2);
    }

    /* JADX INFO: renamed from: d */
    public C24288ex m84793d(int i) {
        this.f76607d = i;
        m84797e(true);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C24288ex m84794d(String str) {
        this.f76608d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m84795d(boolean z) {
        this.f76602a.set(3, z);
    }

    /* JADX INFO: renamed from: d */
    public boolean m84796d() {
        return this.f76601a != null;
    }

    /* JADX INFO: renamed from: e */
    public void m84797e(boolean z) {
        this.f76602a.set(4, z);
    }

    /* JADX INFO: renamed from: e */
    public boolean m84798e() {
        return this.f76604b != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24288ex)) {
            return m84783a((C24288ex) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m84799f(boolean z) {
        this.f76602a.set(5, z);
    }

    /* JADX INFO: renamed from: f */
    public boolean m84800f() {
        return this.f76602a.get(3);
    }

    /* JADX INFO: renamed from: g */
    public boolean m84801g() {
        return this.f76606c != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m84802h() {
        return this.f76608d != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m84803i() {
        return this.f76602a.get(4);
    }

    /* JADX INFO: renamed from: j */
    public boolean m84804j() {
        return this.f76602a.get(5);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StatsEvent(");
        sb.append("chid:");
        sb.append((int) this.f76599a);
        sb.append(", ");
        sb.append("type:");
        sb.append(this.f76600a);
        sb.append(", ");
        sb.append("value:");
        sb.append(this.f76603b);
        sb.append(", ");
        sb.append("connpt:");
        String str = this.f76601a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m84798e()) {
            sb.append(", ");
            sb.append("host:");
            String str2 = this.f76604b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m84800f()) {
            sb.append(", ");
            sb.append("subvalue:");
            sb.append(this.f76605c);
        }
        if (m84801g()) {
            sb.append(", ");
            sb.append("annotation:");
            String str3 = this.f76606c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (m84802h()) {
            sb.append(", ");
            sb.append("user:");
            String str4 = this.f76608d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m84803i()) {
            sb.append(", ");
            sb.append("time:");
            sb.append(this.f76607d);
        }
        if (m84804j()) {
            sb.append(", ");
            sb.append("clientIp:");
            sb.append(this.f76609e);
        }
        sb.append(")");
        return sb.toString();
    }
}
