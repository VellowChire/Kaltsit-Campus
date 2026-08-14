package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.hr */
/* JADX INFO: loaded from: classes8.dex */
public class C24363hr implements InterfaceC24389iq<C24363hr, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77223a;

    /* JADX INFO: renamed from: a */
    public C24364hs f77224a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77225a;

    /* JADX INFO: renamed from: a */
    public String f77226a;

    /* JADX INFO: renamed from: a */
    private BitSet f77227a = new BitSet(4);

    /* JADX INFO: renamed from: a */
    public boolean f77228a = false;

    /* JADX INFO: renamed from: b */
    public long f77229b;

    /* JADX INFO: renamed from: b */
    public String f77230b;

    /* JADX INFO: renamed from: c */
    public long f77231c;

    /* JADX INFO: renamed from: c */
    public String f77232c;

    /* JADX INFO: renamed from: d */
    public String f77233d;

    /* JADX INFO: renamed from: e */
    public String f77234e;

    /* JADX INFO: renamed from: f */
    public String f77235f;

    /* JADX INFO: renamed from: g */
    public String f77236g;

    /* JADX INFO: renamed from: h */
    public String f77237h;

    /* JADX INFO: renamed from: i */
    public String f77238i;

    /* JADX INFO: renamed from: j */
    public String f77239j;

    /* JADX INFO: renamed from: k */
    public String f77240k;

    /* JADX INFO: renamed from: l */
    public String f77241l;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77205a = new C24406jg("PushMessage");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77204a = new C24397iy("", (byte) 12, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77206b = new C24397iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77207c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77208d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77209e = new C24397iy("", (byte) 10, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77210f = new C24397iy("", (byte) 10, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77211g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77212h = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77213i = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77214j = new C24397iy("", (byte) 11, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77215k = new C24397iy("", (byte) 11, 11);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77216l = new C24397iy("", (byte) 12, 12);

    /* JADX INFO: renamed from: m */
    private static final C24397iy f77217m = new C24397iy("", (byte) 11, 13);

    /* JADX INFO: renamed from: n */
    private static final C24397iy f77218n = new C24397iy("", (byte) 2, 14);

    /* JADX INFO: renamed from: o */
    private static final C24397iy f77219o = new C24397iy("", (byte) 11, 15);

    /* JADX INFO: renamed from: p */
    private static final C24397iy f77220p = new C24397iy("", (byte) 10, 16);

    /* JADX INFO: renamed from: q */
    private static final C24397iy f77221q = new C24397iy("", (byte) 11, 20);

    /* JADX INFO: renamed from: r */
    private static final C24397iy f77222r = new C24397iy("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24363hr c24363hr) {
        int iM85771a;
        int iM85771a2;
        int iM85769a;
        int iM85771a3;
        int iM85777a;
        int iM85771a4;
        int iM85770a;
        int iM85771a5;
        int iM85771a6;
        int iM85771a7;
        int iM85771a8;
        int iM85771a9;
        int iM85769a2;
        int iM85769a3;
        int iM85771a10;
        int iM85771a11;
        int iM85771a12;
        int iM85770a2;
        if (!getClass().equals(c24363hr.getClass())) {
            return getClass().getName().compareTo(c24363hr.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85236a()).compareTo(Boolean.valueOf(c24363hr.m85236a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85236a() && (iM85770a2 = C24390ir.m85770a(this.f77225a, c24363hr.f77225a)) != 0) {
            return iM85770a2;
        }
        int iCompareTo2 = Boolean.valueOf(m85240b()).compareTo(Boolean.valueOf(c24363hr.m85240b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85240b() && (iM85771a12 = C24390ir.m85771a(this.f77226a, c24363hr.f77226a)) != 0) {
            return iM85771a12;
        }
        int iCompareTo3 = Boolean.valueOf(m85243c()).compareTo(Boolean.valueOf(c24363hr.m85243c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85243c() && (iM85771a11 = C24390ir.m85771a(this.f77230b, c24363hr.f77230b)) != 0) {
            return iM85771a11;
        }
        int iCompareTo4 = Boolean.valueOf(m85245d()).compareTo(Boolean.valueOf(c24363hr.m85245d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85245d() && (iM85771a10 = C24390ir.m85771a(this.f77232c, c24363hr.f77232c)) != 0) {
            return iM85771a10;
        }
        int iCompareTo5 = Boolean.valueOf(m85246e()).compareTo(Boolean.valueOf(c24363hr.m85246e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85246e() && (iM85769a3 = C24390ir.m85769a(this.f77223a, c24363hr.f77223a)) != 0) {
            return iM85769a3;
        }
        int iCompareTo6 = Boolean.valueOf(m85247f()).compareTo(Boolean.valueOf(c24363hr.m85247f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85247f() && (iM85769a2 = C24390ir.m85769a(this.f77229b, c24363hr.f77229b)) != 0) {
            return iM85769a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85248g()).compareTo(Boolean.valueOf(c24363hr.m85248g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85248g() && (iM85771a9 = C24390ir.m85771a(this.f77233d, c24363hr.f77233d)) != 0) {
            return iM85771a9;
        }
        int iCompareTo8 = Boolean.valueOf(m85249h()).compareTo(Boolean.valueOf(c24363hr.m85249h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85249h() && (iM85771a8 = C24390ir.m85771a(this.f77234e, c24363hr.f77234e)) != 0) {
            return iM85771a8;
        }
        int iCompareTo9 = Boolean.valueOf(m85250i()).compareTo(Boolean.valueOf(c24363hr.m85250i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85250i() && (iM85771a7 = C24390ir.m85771a(this.f77235f, c24363hr.f77235f)) != 0) {
            return iM85771a7;
        }
        int iCompareTo10 = Boolean.valueOf(m85251j()).compareTo(Boolean.valueOf(c24363hr.m85251j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85251j() && (iM85771a6 = C24390ir.m85771a(this.f77236g, c24363hr.f77236g)) != 0) {
            return iM85771a6;
        }
        int iCompareTo11 = Boolean.valueOf(m85252k()).compareTo(Boolean.valueOf(c24363hr.m85252k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85252k() && (iM85771a5 = C24390ir.m85771a(this.f77237h, c24363hr.f77237h)) != 0) {
            return iM85771a5;
        }
        int iCompareTo12 = Boolean.valueOf(m85253l()).compareTo(Boolean.valueOf(c24363hr.m85253l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m85253l() && (iM85770a = C24390ir.m85770a(this.f77224a, c24363hr.f77224a)) != 0) {
            return iM85770a;
        }
        int iCompareTo13 = Boolean.valueOf(m85254m()).compareTo(Boolean.valueOf(c24363hr.m85254m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m85254m() && (iM85771a4 = C24390ir.m85771a(this.f77238i, c24363hr.f77238i)) != 0) {
            return iM85771a4;
        }
        int iCompareTo14 = Boolean.valueOf(m85255n()).compareTo(Boolean.valueOf(c24363hr.m85255n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m85255n() && (iM85777a = C24390ir.m85777a(this.f77228a, c24363hr.f77228a)) != 0) {
            return iM85777a;
        }
        int iCompareTo15 = Boolean.valueOf(m85256o()).compareTo(Boolean.valueOf(c24363hr.m85256o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m85256o() && (iM85771a3 = C24390ir.m85771a(this.f77239j, c24363hr.f77239j)) != 0) {
            return iM85771a3;
        }
        int iCompareTo16 = Boolean.valueOf(m85257p()).compareTo(Boolean.valueOf(c24363hr.m85257p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m85257p() && (iM85769a = C24390ir.m85769a(this.f77231c, c24363hr.f77231c)) != 0) {
            return iM85769a;
        }
        int iCompareTo17 = Boolean.valueOf(m85258q()).compareTo(Boolean.valueOf(c24363hr.m85258q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m85258q() && (iM85771a2 = C24390ir.m85771a(this.f77240k, c24363hr.f77240k)) != 0) {
            return iM85771a2;
        }
        int iCompareTo18 = Boolean.valueOf(m85259r()).compareTo(Boolean.valueOf(c24363hr.m85259r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!m85259r() || (iM85771a = C24390ir.m85771a(this.f77241l, c24363hr.f77241l)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public long m85232a() {
        return this.f77223a;
    }

    /* JADX INFO: renamed from: a */
    public String m85233a() {
        return this.f77226a;
    }

    /* JADX INFO: renamed from: a */
    public void m85234a() throws C24402jc {
        if (this.f77226a == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77230b == null) {
            throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f77232c != null) {
            return;
        }
        throw new C24402jc("Required field 'payload' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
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
                m85234a();
                return;
            }
            short s = c24397iyMo85793a.f77755a;
            if (s != 20) {
                if (s != 21) {
                    switch (s) {
                        case 1:
                            if (b == 12) {
                                C24366hu c24366hu = new C24366hu();
                                this.f77225a = c24366hu;
                                c24366hu.mo84780a(abstractC24401jb);
                                continue;
                            }
                            break;
                        case 2:
                            if (b == 11) {
                                this.f77226a = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 3:
                            if (b == 11) {
                                this.f77230b = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 4:
                            if (b == 11) {
                                this.f77232c = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 5:
                            if (b == 10) {
                                this.f77223a = abstractC24401jb.mo85792a();
                                m85235a(true);
                                continue;
                            }
                            break;
                        case 6:
                            if (b == 10) {
                                this.f77229b = abstractC24401jb.mo85792a();
                                m85239b(true);
                                continue;
                            }
                            break;
                        case 7:
                            if (b == 11) {
                                this.f77233d = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 8:
                            if (b == 11) {
                                this.f77234e = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 9:
                            if (b == 11) {
                                this.f77235f = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 10:
                            if (b == 11) {
                                this.f77236g = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 11:
                            if (b == 11) {
                                this.f77237h = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 12:
                            if (b == 12) {
                                C24364hs c24364hs = new C24364hs();
                                this.f77224a = c24364hs;
                                c24364hs.mo84780a(abstractC24401jb);
                                continue;
                            }
                            break;
                        case 13:
                            if (b == 11) {
                                this.f77238i = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 14:
                            if (b == 2) {
                                this.f77228a = abstractC24401jb.mo85814a();
                                m85242c(true);
                            }
                            break;
                        case 15:
                            if (b == 11) {
                                this.f77239j = abstractC24401jb.mo85798a();
                                continue;
                            }
                            break;
                        case 16:
                            if (b == 10) {
                                this.f77231c = abstractC24401jb.mo85792a();
                                m85244d(true);
                                continue;
                            }
                            break;
                    }
                    C24404je.m85832a(abstractC24401jb, b);
                } else if (b == 11) {
                    this.f77241l = abstractC24401jb.mo85798a();
                } else {
                    C24404je.m85832a(abstractC24401jb, b);
                }
            } else if (b == 11) {
                this.f77240k = abstractC24401jb.mo85798a();
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85235a(boolean z) {
        this.f77227a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85236a() {
        return this.f77225a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85237a(C24363hr c24363hr) {
        if (c24363hr == null) {
            return false;
        }
        boolean zM85236a = m85236a();
        boolean zM85236a2 = c24363hr.m85236a();
        if ((zM85236a || zM85236a2) && !(zM85236a && zM85236a2 && this.f77225a.m85309a(c24363hr.f77225a))) {
            return false;
        }
        boolean zM85240b = m85240b();
        boolean zM85240b2 = c24363hr.m85240b();
        if ((zM85240b || zM85240b2) && !(zM85240b && zM85240b2 && this.f77226a.equals(c24363hr.f77226a))) {
            return false;
        }
        boolean zM85243c = m85243c();
        boolean zM85243c2 = c24363hr.m85243c();
        if ((zM85243c || zM85243c2) && !(zM85243c && zM85243c2 && this.f77230b.equals(c24363hr.f77230b))) {
            return false;
        }
        boolean zM85245d = m85245d();
        boolean zM85245d2 = c24363hr.m85245d();
        if ((zM85245d || zM85245d2) && !(zM85245d && zM85245d2 && this.f77232c.equals(c24363hr.f77232c))) {
            return false;
        }
        boolean zM85246e = m85246e();
        boolean zM85246e2 = c24363hr.m85246e();
        if ((zM85246e || zM85246e2) && !(zM85246e && zM85246e2 && this.f77223a == c24363hr.f77223a)) {
            return false;
        }
        boolean zM85247f = m85247f();
        boolean zM85247f2 = c24363hr.m85247f();
        if ((zM85247f || zM85247f2) && !(zM85247f && zM85247f2 && this.f77229b == c24363hr.f77229b)) {
            return false;
        }
        boolean zM85248g = m85248g();
        boolean zM85248g2 = c24363hr.m85248g();
        if ((zM85248g || zM85248g2) && !(zM85248g && zM85248g2 && this.f77233d.equals(c24363hr.f77233d))) {
            return false;
        }
        boolean zM85249h = m85249h();
        boolean zM85249h2 = c24363hr.m85249h();
        if ((zM85249h || zM85249h2) && !(zM85249h && zM85249h2 && this.f77234e.equals(c24363hr.f77234e))) {
            return false;
        }
        boolean zM85250i = m85250i();
        boolean zM85250i2 = c24363hr.m85250i();
        if ((zM85250i || zM85250i2) && !(zM85250i && zM85250i2 && this.f77235f.equals(c24363hr.f77235f))) {
            return false;
        }
        boolean zM85251j = m85251j();
        boolean zM85251j2 = c24363hr.m85251j();
        if ((zM85251j || zM85251j2) && !(zM85251j && zM85251j2 && this.f77236g.equals(c24363hr.f77236g))) {
            return false;
        }
        boolean zM85252k = m85252k();
        boolean zM85252k2 = c24363hr.m85252k();
        if ((zM85252k || zM85252k2) && !(zM85252k && zM85252k2 && this.f77237h.equals(c24363hr.f77237h))) {
            return false;
        }
        boolean zM85253l = m85253l();
        boolean zM85253l2 = c24363hr.m85253l();
        if ((zM85253l || zM85253l2) && !(zM85253l && zM85253l2 && this.f77224a.m85273a(c24363hr.f77224a))) {
            return false;
        }
        boolean zM85254m = m85254m();
        boolean zM85254m2 = c24363hr.m85254m();
        if ((zM85254m || zM85254m2) && !(zM85254m && zM85254m2 && this.f77238i.equals(c24363hr.f77238i))) {
            return false;
        }
        boolean zM85255n = m85255n();
        boolean zM85255n2 = c24363hr.m85255n();
        if ((zM85255n || zM85255n2) && !(zM85255n && zM85255n2 && this.f77228a == c24363hr.f77228a)) {
            return false;
        }
        boolean zM85256o = m85256o();
        boolean zM85256o2 = c24363hr.m85256o();
        if ((zM85256o || zM85256o2) && !(zM85256o && zM85256o2 && this.f77239j.equals(c24363hr.f77239j))) {
            return false;
        }
        boolean zM85257p = m85257p();
        boolean zM85257p2 = c24363hr.m85257p();
        if ((zM85257p || zM85257p2) && !(zM85257p && zM85257p2 && this.f77231c == c24363hr.f77231c)) {
            return false;
        }
        boolean zM85258q = m85258q();
        boolean zM85258q2 = c24363hr.m85258q();
        if ((zM85258q || zM85258q2) && !(zM85258q && zM85258q2 && this.f77240k.equals(c24363hr.f77240k))) {
            return false;
        }
        boolean zM85259r = m85259r();
        boolean zM85259r2 = c24363hr.m85259r();
        if (zM85259r || zM85259r2) {
            return zM85259r && zM85259r2 && this.f77241l.equals(c24363hr.f77241l);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m85238b() {
        return this.f77230b;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85234a();
        abstractC24401jb.mo85809a(f77205a);
        if (this.f77225a != null && m85236a()) {
            abstractC24401jb.mo85806a(f77204a);
            this.f77225a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77226a != null) {
            abstractC24401jb.mo85806a(f77206b);
            abstractC24401jb.mo85810a(this.f77226a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77230b != null) {
            abstractC24401jb.mo85806a(f77207c);
            abstractC24401jb.mo85810a(this.f77230b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77232c != null) {
            abstractC24401jb.mo85806a(f77208d);
            abstractC24401jb.mo85810a(this.f77232c);
            abstractC24401jb.mo85815b();
        }
        if (m85246e()) {
            abstractC24401jb.mo85806a(f77209e);
            abstractC24401jb.mo85805a(this.f77223a);
            abstractC24401jb.mo85815b();
        }
        if (m85247f()) {
            abstractC24401jb.mo85806a(f77210f);
            abstractC24401jb.mo85805a(this.f77229b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77233d != null && m85248g()) {
            abstractC24401jb.mo85806a(f77211g);
            abstractC24401jb.mo85810a(this.f77233d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77234e != null && m85249h()) {
            abstractC24401jb.mo85806a(f77212h);
            abstractC24401jb.mo85810a(this.f77234e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77235f != null && m85250i()) {
            abstractC24401jb.mo85806a(f77213i);
            abstractC24401jb.mo85810a(this.f77235f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77236g != null && m85251j()) {
            abstractC24401jb.mo85806a(f77214j);
            abstractC24401jb.mo85810a(this.f77236g);
            abstractC24401jb.mo85815b();
        }
        if (this.f77237h != null && m85252k()) {
            abstractC24401jb.mo85806a(f77215k);
            abstractC24401jb.mo85810a(this.f77237h);
            abstractC24401jb.mo85815b();
        }
        if (this.f77224a != null && m85253l()) {
            abstractC24401jb.mo85806a(f77216l);
            this.f77224a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77238i != null && m85254m()) {
            abstractC24401jb.mo85806a(f77217m);
            abstractC24401jb.mo85810a(this.f77238i);
            abstractC24401jb.mo85815b();
        }
        if (m85255n()) {
            abstractC24401jb.mo85806a(f77218n);
            abstractC24401jb.mo85813a(this.f77228a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77239j != null && m85256o()) {
            abstractC24401jb.mo85806a(f77219o);
            abstractC24401jb.mo85810a(this.f77239j);
            abstractC24401jb.mo85815b();
        }
        if (m85257p()) {
            abstractC24401jb.mo85806a(f77220p);
            abstractC24401jb.mo85805a(this.f77231c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77240k != null && m85258q()) {
            abstractC24401jb.mo85806a(f77221q);
            abstractC24401jb.mo85810a(this.f77240k);
            abstractC24401jb.mo85815b();
        }
        if (this.f77241l != null && m85259r()) {
            abstractC24401jb.mo85806a(f77222r);
            abstractC24401jb.mo85810a(this.f77241l);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85239b(boolean z) {
        this.f77227a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85240b() {
        return this.f77226a != null;
    }

    /* JADX INFO: renamed from: c */
    public String m85241c() {
        return this.f77232c;
    }

    /* JADX INFO: renamed from: c */
    public void m85242c(boolean z) {
        this.f77227a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85243c() {
        return this.f77230b != null;
    }

    /* JADX INFO: renamed from: d */
    public void m85244d(boolean z) {
        this.f77227a.set(3, z);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85245d() {
        return this.f77232c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85246e() {
        return this.f77227a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24363hr)) {
            return m85237a((C24363hr) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85247f() {
        return this.f77227a.get(1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m85248g() {
        return this.f77233d != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85249h() {
        return this.f77234e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85250i() {
        return this.f77235f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85251j() {
        return this.f77236g != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85252k() {
        return this.f77237h != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85253l() {
        return this.f77224a != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85254m() {
        return this.f77238i != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m85255n() {
        return this.f77227a.get(2);
    }

    /* JADX INFO: renamed from: o */
    public boolean m85256o() {
        return this.f77239j != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m85257p() {
        return this.f77227a.get(3);
    }

    /* JADX INFO: renamed from: q */
    public boolean m85258q() {
        return this.f77240k != null;
    }

    /* JADX INFO: renamed from: r */
    public boolean m85259r() {
        return this.f77241l != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m85236a()) {
            sb.append("to:");
            C24366hu c24366hu = this.f77225a;
            if (c24366hu == null) {
                sb.append("null");
            } else {
                sb.append(c24366hu);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f77226a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f77230b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f77232c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m85246e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f77223a);
        }
        if (m85247f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f77229b);
        }
        if (m85248g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f77233d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m85249h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f77234e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (m85250i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f77235f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (m85251j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f77236g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (m85252k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f77237h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m85253l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C24364hs c24364hs = this.f77224a;
            if (c24364hs == null) {
                sb.append("null");
            } else {
                sb.append(c24364hs);
            }
        }
        if (m85254m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f77238i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m85255n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f77228a);
        }
        if (m85256o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f77239j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (m85257p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f77231c);
        }
        if (m85258q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f77240k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (m85259r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f77241l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
