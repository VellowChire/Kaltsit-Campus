package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.io */
/* JADX INFO: loaded from: classes8.dex */
public class C24387io implements InterfaceC24389iq<C24387io, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77721a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77722a;

    /* JADX INFO: renamed from: a */
    public String f77723a;

    /* JADX INFO: renamed from: a */
    private BitSet f77724a = new BitSet(1);

    /* JADX INFO: renamed from: b */
    public String f77725b;

    /* JADX INFO: renamed from: c */
    public String f77726c;

    /* JADX INFO: renamed from: d */
    public String f77727d;

    /* JADX INFO: renamed from: e */
    public String f77728e;

    /* JADX INFO: renamed from: f */
    public String f77729f;

    /* JADX INFO: renamed from: g */
    public String f77730g;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77712a = new C24406jg("XmPushActionUnSubscriptionResult");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77711a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77713b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77714c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77715d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77716e = new C24397iy("", (byte) 10, 6);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77717f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77718g = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77719h = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77720i = new C24397iy("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24387io c24387io) {
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85769a;
        int iM85771a5;
        int iM85771a6;
        int iM85770a;
        int iM85771a7;
        if (!getClass().equals(c24387io.getClass())) {
            return getClass().getName().compareTo(c24387io.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85752a()).compareTo(Boolean.valueOf(c24387io.m85752a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85752a() && (iM85771a7 = C24390ir.m85771a(this.f77723a, c24387io.f77723a)) != 0) {
            return iM85771a7;
        }
        int iCompareTo2 = Boolean.valueOf(m85755b()).compareTo(Boolean.valueOf(c24387io.m85755b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85755b() && (iM85770a = C24390ir.m85770a(this.f77722a, c24387io.f77722a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85757c()).compareTo(Boolean.valueOf(c24387io.m85757c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85757c() && (iM85771a6 = C24390ir.m85771a(this.f77725b, c24387io.f77725b)) != 0) {
            return iM85771a6;
        }
        int iCompareTo4 = Boolean.valueOf(m85758d()).compareTo(Boolean.valueOf(c24387io.m85758d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85758d() && (iM85771a5 = C24390ir.m85771a(this.f77726c, c24387io.f77726c)) != 0) {
            return iM85771a5;
        }
        int iCompareTo5 = Boolean.valueOf(m85759e()).compareTo(Boolean.valueOf(c24387io.m85759e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85759e() && (iM85769a = C24390ir.m85769a(this.f77721a, c24387io.f77721a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85760f()).compareTo(Boolean.valueOf(c24387io.m85760f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85760f() && (iM85771a4 = C24390ir.m85771a(this.f77727d, c24387io.f77727d)) != 0) {
            return iM85771a4;
        }
        int iCompareTo7 = Boolean.valueOf(m85761g()).compareTo(Boolean.valueOf(c24387io.m85761g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85761g() && (iM85771a3 = C24390ir.m85771a(this.f77728e, c24387io.f77728e)) != 0) {
            return iM85771a3;
        }
        int iCompareTo8 = Boolean.valueOf(m85762h()).compareTo(Boolean.valueOf(c24387io.m85762h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85762h() && (iM85771a2 = C24390ir.m85771a(this.f77729f, c24387io.f77729f)) != 0) {
            return iM85771a2;
        }
        int iCompareTo9 = Boolean.valueOf(m85763i()).compareTo(Boolean.valueOf(c24387io.m85763i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m85763i() || (iM85771a = C24390ir.m85771a(this.f77730g, c24387io.f77730g)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public String m85749a() {
        return this.f77725b;
    }

    /* JADX INFO: renamed from: a */
    public void m85750a() throws C24402jc {
        if (this.f77725b != null) {
            return;
        }
        throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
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
                m85750a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77723a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77722a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77725b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77726c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 10) {
                        this.f77721a = abstractC24401jb.mo85792a();
                        m85751a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77727d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77728e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77729f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77730g = abstractC24401jb.mo85798a();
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
    public void m85751a(boolean z) {
        this.f77724a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85752a() {
        return this.f77723a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85753a(C24387io c24387io) {
        if (c24387io == null) {
            return false;
        }
        boolean zM85752a = m85752a();
        boolean zM85752a2 = c24387io.m85752a();
        if ((zM85752a || zM85752a2) && !(zM85752a && zM85752a2 && this.f77723a.equals(c24387io.f77723a))) {
            return false;
        }
        boolean zM85755b = m85755b();
        boolean zM85755b2 = c24387io.m85755b();
        if ((zM85755b || zM85755b2) && !(zM85755b && zM85755b2 && this.f77722a.m85309a(c24387io.f77722a))) {
            return false;
        }
        boolean zM85757c = m85757c();
        boolean zM85757c2 = c24387io.m85757c();
        if ((zM85757c || zM85757c2) && !(zM85757c && zM85757c2 && this.f77725b.equals(c24387io.f77725b))) {
            return false;
        }
        boolean zM85758d = m85758d();
        boolean zM85758d2 = c24387io.m85758d();
        if ((zM85758d || zM85758d2) && !(zM85758d && zM85758d2 && this.f77726c.equals(c24387io.f77726c))) {
            return false;
        }
        boolean zM85759e = m85759e();
        boolean zM85759e2 = c24387io.m85759e();
        if ((zM85759e || zM85759e2) && !(zM85759e && zM85759e2 && this.f77721a == c24387io.f77721a)) {
            return false;
        }
        boolean zM85760f = m85760f();
        boolean zM85760f2 = c24387io.m85760f();
        if ((zM85760f || zM85760f2) && !(zM85760f && zM85760f2 && this.f77727d.equals(c24387io.f77727d))) {
            return false;
        }
        boolean zM85761g = m85761g();
        boolean zM85761g2 = c24387io.m85761g();
        if ((zM85761g || zM85761g2) && !(zM85761g && zM85761g2 && this.f77728e.equals(c24387io.f77728e))) {
            return false;
        }
        boolean zM85762h = m85762h();
        boolean zM85762h2 = c24387io.m85762h();
        if ((zM85762h || zM85762h2) && !(zM85762h && zM85762h2 && this.f77729f.equals(c24387io.f77729f))) {
            return false;
        }
        boolean zM85763i = m85763i();
        boolean zM85763i2 = c24387io.m85763i();
        if (zM85763i || zM85763i2) {
            return zM85763i && zM85763i2 && this.f77730g.equals(c24387io.f77730g);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m85754b() {
        return this.f77728e;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85750a();
        abstractC24401jb.mo85809a(f77712a);
        if (this.f77723a != null && m85752a()) {
            abstractC24401jb.mo85806a(f77711a);
            abstractC24401jb.mo85810a(this.f77723a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77722a != null && m85755b()) {
            abstractC24401jb.mo85806a(f77713b);
            this.f77722a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77725b != null) {
            abstractC24401jb.mo85806a(f77714c);
            abstractC24401jb.mo85810a(this.f77725b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77726c != null && m85758d()) {
            abstractC24401jb.mo85806a(f77715d);
            abstractC24401jb.mo85810a(this.f77726c);
            abstractC24401jb.mo85815b();
        }
        if (m85759e()) {
            abstractC24401jb.mo85806a(f77716e);
            abstractC24401jb.mo85805a(this.f77721a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77727d != null && m85760f()) {
            abstractC24401jb.mo85806a(f77717f);
            abstractC24401jb.mo85810a(this.f77727d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77728e != null && m85761g()) {
            abstractC24401jb.mo85806a(f77718g);
            abstractC24401jb.mo85810a(this.f77728e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77729f != null && m85762h()) {
            abstractC24401jb.mo85806a(f77719h);
            abstractC24401jb.mo85810a(this.f77729f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77730g != null && m85763i()) {
            abstractC24401jb.mo85806a(f77720i);
            abstractC24401jb.mo85810a(this.f77730g);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85755b() {
        return this.f77722a != null;
    }

    /* JADX INFO: renamed from: c */
    public String m85756c() {
        return this.f77730g;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85757c() {
        return this.f77725b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85758d() {
        return this.f77726c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85759e() {
        return this.f77724a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24387io)) {
            return m85753a((C24387io) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85760f() {
        return this.f77727d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85761g() {
        return this.f77728e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85762h() {
        return this.f77729f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85763i() {
        return this.f77730g != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        if (m85752a()) {
            sb.append("debug:");
            String str2 = this.f77723a;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85755b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77725b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            if (m85758d()) {
                sb.append(", ");
                sb.append("appId:");
                String str3 = this.f77726c;
                if (str3 == null) {
                    sb.append("null");
                } else {
                    sb.append(str3);
                }
            }
            if (m85759e()) {
                sb.append(", ");
                sb.append("errorCode:");
                sb.append(this.f77721a);
            }
            if (m85760f()) {
                sb.append(", ");
                sb.append("reason:");
                String str4 = this.f77727d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85761g()) {
                sb.append(", ");
                sb.append("topic:");
                String str5 = this.f77728e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85762h()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77729f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85763i()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77730g;
                if (str7 == null) {
                    sb.append("null");
                } else {
                    sb.append(str7);
                }
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77722a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77725b;
        if (str != null) {
        }
        if (m85758d()) {
        }
        if (m85759e()) {
        }
        if (m85760f()) {
        }
        if (m85761g()) {
        }
        if (m85762h()) {
        }
        if (m85763i()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
