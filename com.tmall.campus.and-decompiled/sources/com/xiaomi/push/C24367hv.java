package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hv */
/* JADX INFO: loaded from: classes8.dex */
public class C24367hv implements InterfaceC24389iq<C24367hv, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f77310a;

    /* JADX INFO: renamed from: a */
    public long f77311a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77312a;

    /* JADX INFO: renamed from: a */
    public C24381ii f77313a;

    /* JADX INFO: renamed from: a */
    public String f77314a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f77316a;

    /* JADX INFO: renamed from: a */
    public short f77317a;

    /* JADX INFO: renamed from: b */
    public String f77319b;

    /* JADX INFO: renamed from: b */
    public short f77320b;

    /* JADX INFO: renamed from: c */
    public String f77321c;

    /* JADX INFO: renamed from: d */
    public String f77322d;

    /* JADX INFO: renamed from: e */
    public String f77323e;

    /* JADX INFO: renamed from: f */
    public String f77324f;

    /* JADX INFO: renamed from: g */
    public String f77325g;

    /* JADX INFO: renamed from: h */
    public String f77326h;

    /* JADX INFO: renamed from: i */
    public String f77327i;

    /* JADX INFO: renamed from: j */
    public String f77328j;

    /* JADX INFO: renamed from: k */
    public String f77329k;

    /* JADX INFO: renamed from: l */
    public String f77330l;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77290a = new C24406jg("XmPushActionAckMessage");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77289a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77291b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77292c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77293d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77294e = new C24397iy("", (byte) 10, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77295f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77296g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77297h = new C24397iy("", (byte) 12, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77298i = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77299j = new C24397iy("", (byte) 11, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77300k = new C24397iy("", (byte) 2, 11);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77301l = new C24397iy("", (byte) 11, 12);

    /* JADX INFO: renamed from: m */
    private static final C24397iy f77302m = new C24397iy("", (byte) 11, 13);

    /* JADX INFO: renamed from: n */
    private static final C24397iy f77303n = new C24397iy("", (byte) 11, 14);

    /* JADX INFO: renamed from: o */
    private static final C24397iy f77304o = new C24397iy("", (byte) 6, 15);

    /* JADX INFO: renamed from: p */
    private static final C24397iy f77305p = new C24397iy("", (byte) 6, 16);

    /* JADX INFO: renamed from: q */
    private static final C24397iy f77306q = new C24397iy("", (byte) 11, 20);

    /* JADX INFO: renamed from: r */
    private static final C24397iy f77307r = new C24397iy("", (byte) 11, 21);

    /* JADX INFO: renamed from: s */
    private static final C24397iy f77308s = new C24397iy("", (byte) 8, 22);

    /* JADX INFO: renamed from: t */
    private static final C24397iy f77309t = new C24397iy("", (byte) 13, 23);

    /* JADX INFO: renamed from: a */
    private BitSet f77315a = new BitSet(5);

    /* JADX INFO: renamed from: a */
    public boolean f77318a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24367hv c24367hv) {
        int iM85774a;
        int iM85768a;
        int iM85771a;
        int iM85771a2;
        int iM85776a;
        int iM85776a2;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85777a;
        int iM85771a6;
        int iM85771a7;
        int iM85770a;
        int iM85771a8;
        int iM85771a9;
        int iM85769a;
        int iM85771a10;
        int iM85771a11;
        int iM85770a2;
        int iM85771a12;
        if (!getClass().equals(c24367hv.getClass())) {
            return getClass().getName().compareTo(c24367hv.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85322a()).compareTo(Boolean.valueOf(c24367hv.m85322a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85322a() && (iM85771a12 = C24390ir.m85771a(this.f77314a, c24367hv.f77314a)) != 0) {
            return iM85771a12;
        }
        int iCompareTo2 = Boolean.valueOf(m85326b()).compareTo(Boolean.valueOf(c24367hv.m85326b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85326b() && (iM85770a2 = C24390ir.m85770a(this.f77312a, c24367hv.f77312a)) != 0) {
            return iM85770a2;
        }
        int iCompareTo3 = Boolean.valueOf(m85329c()).compareTo(Boolean.valueOf(c24367hv.m85329c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85329c() && (iM85771a11 = C24390ir.m85771a(this.f77319b, c24367hv.f77319b)) != 0) {
            return iM85771a11;
        }
        int iCompareTo4 = Boolean.valueOf(m85332d()).compareTo(Boolean.valueOf(c24367hv.m85332d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85332d() && (iM85771a10 = C24390ir.m85771a(this.f77321c, c24367hv.f77321c)) != 0) {
            return iM85771a10;
        }
        int iCompareTo5 = Boolean.valueOf(m85334e()).compareTo(Boolean.valueOf(c24367hv.m85334e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85334e() && (iM85769a = C24390ir.m85769a(this.f77311a, c24367hv.f77311a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85335f()).compareTo(Boolean.valueOf(c24367hv.m85335f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85335f() && (iM85771a9 = C24390ir.m85771a(this.f77322d, c24367hv.f77322d)) != 0) {
            return iM85771a9;
        }
        int iCompareTo7 = Boolean.valueOf(m85336g()).compareTo(Boolean.valueOf(c24367hv.m85336g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85336g() && (iM85771a8 = C24390ir.m85771a(this.f77323e, c24367hv.f77323e)) != 0) {
            return iM85771a8;
        }
        int iCompareTo8 = Boolean.valueOf(m85337h()).compareTo(Boolean.valueOf(c24367hv.m85337h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85337h() && (iM85770a = C24390ir.m85770a(this.f77313a, c24367hv.f77313a)) != 0) {
            return iM85770a;
        }
        int iCompareTo9 = Boolean.valueOf(m85338i()).compareTo(Boolean.valueOf(c24367hv.m85338i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85338i() && (iM85771a7 = C24390ir.m85771a(this.f77324f, c24367hv.f77324f)) != 0) {
            return iM85771a7;
        }
        int iCompareTo10 = Boolean.valueOf(m85339j()).compareTo(Boolean.valueOf(c24367hv.m85339j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85339j() && (iM85771a6 = C24390ir.m85771a(this.f77325g, c24367hv.f77325g)) != 0) {
            return iM85771a6;
        }
        int iCompareTo11 = Boolean.valueOf(m85340k()).compareTo(Boolean.valueOf(c24367hv.m85340k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85340k() && (iM85777a = C24390ir.m85777a(this.f77318a, c24367hv.f77318a)) != 0) {
            return iM85777a;
        }
        int iCompareTo12 = Boolean.valueOf(m85341l()).compareTo(Boolean.valueOf(c24367hv.m85341l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m85341l() && (iM85771a5 = C24390ir.m85771a(this.f77326h, c24367hv.f77326h)) != 0) {
            return iM85771a5;
        }
        int iCompareTo13 = Boolean.valueOf(m85342m()).compareTo(Boolean.valueOf(c24367hv.m85342m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m85342m() && (iM85771a4 = C24390ir.m85771a(this.f77327i, c24367hv.f77327i)) != 0) {
            return iM85771a4;
        }
        int iCompareTo14 = Boolean.valueOf(m85343n()).compareTo(Boolean.valueOf(c24367hv.m85343n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m85343n() && (iM85771a3 = C24390ir.m85771a(this.f77328j, c24367hv.f77328j)) != 0) {
            return iM85771a3;
        }
        int iCompareTo15 = Boolean.valueOf(m85344o()).compareTo(Boolean.valueOf(c24367hv.m85344o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (m85344o() && (iM85776a2 = C24390ir.m85776a(this.f77317a, c24367hv.f77317a)) != 0) {
            return iM85776a2;
        }
        int iCompareTo16 = Boolean.valueOf(m85345p()).compareTo(Boolean.valueOf(c24367hv.m85345p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (m85345p() && (iM85776a = C24390ir.m85776a(this.f77320b, c24367hv.f77320b)) != 0) {
            return iM85776a;
        }
        int iCompareTo17 = Boolean.valueOf(m85346q()).compareTo(Boolean.valueOf(c24367hv.m85346q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (m85346q() && (iM85771a2 = C24390ir.m85771a(this.f77329k, c24367hv.f77329k)) != 0) {
            return iM85771a2;
        }
        int iCompareTo18 = Boolean.valueOf(m85347r()).compareTo(Boolean.valueOf(c24367hv.m85347r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (m85347r() && (iM85771a = C24390ir.m85771a(this.f77330l, c24367hv.f77330l)) != 0) {
            return iM85771a;
        }
        int iCompareTo19 = Boolean.valueOf(m85348s()).compareTo(Boolean.valueOf(c24367hv.m85348s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (m85348s() && (iM85768a = C24390ir.m85768a(this.f77310a, c24367hv.f77310a)) != 0) {
            return iM85768a;
        }
        int iCompareTo20 = Boolean.valueOf(m85349t()).compareTo(Boolean.valueOf(c24367hv.m85349t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!m85349t() || (iM85774a = C24390ir.m85774a(this.f77316a, c24367hv.f77316a)) == 0) {
            return 0;
        }
        return iM85774a;
    }

    /* JADX INFO: renamed from: a */
    public C24367hv m85317a(long j) {
        this.f77311a = j;
        m85321a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24367hv m85318a(String str) {
        this.f77319b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24367hv m85319a(short s) {
        this.f77317a = s;
        m85328c(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85320a() throws C24402jc {
        if (this.f77319b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77321c != null) {
            return;
        }
        throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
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
                if (m85334e()) {
                    m85320a();
                    return;
                }
                throw new C24402jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77314a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77312a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77319b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77321c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 10) {
                        this.f77311a = abstractC24401jb.mo85792a();
                        m85321a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77322d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77323e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 12) {
                        C24381ii c24381ii = new C24381ii();
                        this.f77313a = c24381ii;
                        c24381ii.mo84780a(abstractC24401jb);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77324f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77325g = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 2) {
                        this.f77318a = abstractC24401jb.mo85814a();
                        m85325b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 11) {
                        this.f77326h = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 13:
                    if (b == 11) {
                        this.f77327i = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 14:
                    if (b == 11) {
                        this.f77328j = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 15:
                    if (b == 6) {
                        this.f77317a = abstractC24401jb.mo85801a();
                        m85328c(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 16:
                    if (b == 6) {
                        this.f77320b = abstractC24401jb.mo85801a();
                        m85331d(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 20:
                    if (b == 11) {
                        this.f77329k = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 21:
                    if (b == 11) {
                        this.f77330l = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 22:
                    if (b == 8) {
                        this.f77310a = abstractC24401jb.mo85790a();
                        m85333e(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 23:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f77316a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        for (int i = 0; i < c24400jaMo85795a.f77764a; i++) {
                            this.f77316a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85823h();
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85321a(boolean z) {
        this.f77315a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85322a() {
        return this.f77314a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85323a(C24367hv c24367hv) {
        if (c24367hv == null) {
            return false;
        }
        boolean zM85322a = m85322a();
        boolean zM85322a2 = c24367hv.m85322a();
        if ((zM85322a || zM85322a2) && !(zM85322a && zM85322a2 && this.f77314a.equals(c24367hv.f77314a))) {
            return false;
        }
        boolean zM85326b = m85326b();
        boolean zM85326b2 = c24367hv.m85326b();
        if ((zM85326b || zM85326b2) && !(zM85326b && zM85326b2 && this.f77312a.m85309a(c24367hv.f77312a))) {
            return false;
        }
        boolean zM85329c = m85329c();
        boolean zM85329c2 = c24367hv.m85329c();
        if ((zM85329c || zM85329c2) && !(zM85329c && zM85329c2 && this.f77319b.equals(c24367hv.f77319b))) {
            return false;
        }
        boolean zM85332d = m85332d();
        boolean zM85332d2 = c24367hv.m85332d();
        if (((zM85332d || zM85332d2) && !(zM85332d && zM85332d2 && this.f77321c.equals(c24367hv.f77321c))) || this.f77311a != c24367hv.f77311a) {
            return false;
        }
        boolean zM85335f = m85335f();
        boolean zM85335f2 = c24367hv.m85335f();
        if ((zM85335f || zM85335f2) && !(zM85335f && zM85335f2 && this.f77322d.equals(c24367hv.f77322d))) {
            return false;
        }
        boolean zM85336g = m85336g();
        boolean zM85336g2 = c24367hv.m85336g();
        if ((zM85336g || zM85336g2) && !(zM85336g && zM85336g2 && this.f77323e.equals(c24367hv.f77323e))) {
            return false;
        }
        boolean zM85337h = m85337h();
        boolean zM85337h2 = c24367hv.m85337h();
        if ((zM85337h || zM85337h2) && !(zM85337h && zM85337h2 && this.f77313a.m85645a(c24367hv.f77313a))) {
            return false;
        }
        boolean zM85338i = m85338i();
        boolean zM85338i2 = c24367hv.m85338i();
        if ((zM85338i || zM85338i2) && !(zM85338i && zM85338i2 && this.f77324f.equals(c24367hv.f77324f))) {
            return false;
        }
        boolean zM85339j = m85339j();
        boolean zM85339j2 = c24367hv.m85339j();
        if ((zM85339j || zM85339j2) && !(zM85339j && zM85339j2 && this.f77325g.equals(c24367hv.f77325g))) {
            return false;
        }
        boolean zM85340k = m85340k();
        boolean zM85340k2 = c24367hv.m85340k();
        if ((zM85340k || zM85340k2) && !(zM85340k && zM85340k2 && this.f77318a == c24367hv.f77318a)) {
            return false;
        }
        boolean zM85341l = m85341l();
        boolean zM85341l2 = c24367hv.m85341l();
        if ((zM85341l || zM85341l2) && !(zM85341l && zM85341l2 && this.f77326h.equals(c24367hv.f77326h))) {
            return false;
        }
        boolean zM85342m = m85342m();
        boolean zM85342m2 = c24367hv.m85342m();
        if ((zM85342m || zM85342m2) && !(zM85342m && zM85342m2 && this.f77327i.equals(c24367hv.f77327i))) {
            return false;
        }
        boolean zM85343n = m85343n();
        boolean zM85343n2 = c24367hv.m85343n();
        if ((zM85343n || zM85343n2) && !(zM85343n && zM85343n2 && this.f77328j.equals(c24367hv.f77328j))) {
            return false;
        }
        boolean zM85344o = m85344o();
        boolean zM85344o2 = c24367hv.m85344o();
        if ((zM85344o || zM85344o2) && !(zM85344o && zM85344o2 && this.f77317a == c24367hv.f77317a)) {
            return false;
        }
        boolean zM85345p = m85345p();
        boolean zM85345p2 = c24367hv.m85345p();
        if ((zM85345p || zM85345p2) && !(zM85345p && zM85345p2 && this.f77320b == c24367hv.f77320b)) {
            return false;
        }
        boolean zM85346q = m85346q();
        boolean zM85346q2 = c24367hv.m85346q();
        if ((zM85346q || zM85346q2) && !(zM85346q && zM85346q2 && this.f77329k.equals(c24367hv.f77329k))) {
            return false;
        }
        boolean zM85347r = m85347r();
        boolean zM85347r2 = c24367hv.m85347r();
        if ((zM85347r || zM85347r2) && !(zM85347r && zM85347r2 && this.f77330l.equals(c24367hv.f77330l))) {
            return false;
        }
        boolean zM85348s = m85348s();
        boolean zM85348s2 = c24367hv.m85348s();
        if ((zM85348s || zM85348s2) && !(zM85348s && zM85348s2 && this.f77310a == c24367hv.f77310a)) {
            return false;
        }
        boolean zM85349t = m85349t();
        boolean zM85349t2 = c24367hv.m85349t();
        if (zM85349t || zM85349t2) {
            return zM85349t && zM85349t2 && this.f77316a.equals(c24367hv.f77316a);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24367hv m85324b(String str) {
        this.f77321c = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85320a();
        abstractC24401jb.mo85809a(f77290a);
        if (this.f77314a != null && m85322a()) {
            abstractC24401jb.mo85806a(f77289a);
            abstractC24401jb.mo85810a(this.f77314a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77312a != null && m85326b()) {
            abstractC24401jb.mo85806a(f77291b);
            this.f77312a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77319b != null) {
            abstractC24401jb.mo85806a(f77292c);
            abstractC24401jb.mo85810a(this.f77319b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77321c != null) {
            abstractC24401jb.mo85806a(f77293d);
            abstractC24401jb.mo85810a(this.f77321c);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77294e);
        abstractC24401jb.mo85805a(this.f77311a);
        abstractC24401jb.mo85815b();
        if (this.f77322d != null && m85335f()) {
            abstractC24401jb.mo85806a(f77295f);
            abstractC24401jb.mo85810a(this.f77322d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77323e != null && m85336g()) {
            abstractC24401jb.mo85806a(f77296g);
            abstractC24401jb.mo85810a(this.f77323e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77313a != null && m85337h()) {
            abstractC24401jb.mo85806a(f77297h);
            this.f77313a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77324f != null && m85338i()) {
            abstractC24401jb.mo85806a(f77298i);
            abstractC24401jb.mo85810a(this.f77324f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77325g != null && m85339j()) {
            abstractC24401jb.mo85806a(f77299j);
            abstractC24401jb.mo85810a(this.f77325g);
            abstractC24401jb.mo85815b();
        }
        if (m85340k()) {
            abstractC24401jb.mo85806a(f77300k);
            abstractC24401jb.mo85813a(this.f77318a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77326h != null && m85341l()) {
            abstractC24401jb.mo85806a(f77301l);
            abstractC24401jb.mo85810a(this.f77326h);
            abstractC24401jb.mo85815b();
        }
        if (this.f77327i != null && m85342m()) {
            abstractC24401jb.mo85806a(f77302m);
            abstractC24401jb.mo85810a(this.f77327i);
            abstractC24401jb.mo85815b();
        }
        if (this.f77328j != null && m85343n()) {
            abstractC24401jb.mo85806a(f77303n);
            abstractC24401jb.mo85810a(this.f77328j);
            abstractC24401jb.mo85815b();
        }
        if (m85344o()) {
            abstractC24401jb.mo85806a(f77304o);
            abstractC24401jb.mo85812a(this.f77317a);
            abstractC24401jb.mo85815b();
        }
        if (m85345p()) {
            abstractC24401jb.mo85806a(f77305p);
            abstractC24401jb.mo85812a(this.f77320b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77329k != null && m85346q()) {
            abstractC24401jb.mo85806a(f77306q);
            abstractC24401jb.mo85810a(this.f77329k);
            abstractC24401jb.mo85815b();
        }
        if (this.f77330l != null && m85347r()) {
            abstractC24401jb.mo85806a(f77307r);
            abstractC24401jb.mo85810a(this.f77330l);
            abstractC24401jb.mo85815b();
        }
        if (m85348s()) {
            abstractC24401jb.mo85806a(f77308s);
            abstractC24401jb.mo85804a(this.f77310a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77316a != null && m85349t()) {
            abstractC24401jb.mo85806a(f77309t);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77316a.size()));
            for (Map.Entry<String, String> entry : this.f77316a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85325b(boolean z) {
        this.f77315a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85326b() {
        return this.f77312a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24367hv m85327c(String str) {
        this.f77322d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m85328c(boolean z) {
        this.f77315a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85329c() {
        return this.f77319b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24367hv m85330d(String str) {
        this.f77323e = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m85331d(boolean z) {
        this.f77315a.set(3, z);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85332d() {
        return this.f77321c != null;
    }

    /* JADX INFO: renamed from: e */
    public void m85333e(boolean z) {
        this.f77315a.set(4, z);
    }

    /* JADX INFO: renamed from: e */
    public boolean m85334e() {
        return this.f77315a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24367hv)) {
            return m85323a((C24367hv) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85335f() {
        return this.f77322d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85336g() {
        return this.f77323e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85337h() {
        return this.f77313a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85338i() {
        return this.f77324f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85339j() {
        return this.f77325g != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85340k() {
        return this.f77315a.get(1);
    }

    /* JADX INFO: renamed from: l */
    public boolean m85341l() {
        return this.f77326h != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85342m() {
        return this.f77327i != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m85343n() {
        return this.f77328j != null;
    }

    /* JADX INFO: renamed from: o */
    public boolean m85344o() {
        return this.f77315a.get(2);
    }

    /* JADX INFO: renamed from: p */
    public boolean m85345p() {
        return this.f77315a.get(3);
    }

    /* JADX INFO: renamed from: q */
    public boolean m85346q() {
        return this.f77329k != null;
    }

    /* JADX INFO: renamed from: r */
    public boolean m85347r() {
        return this.f77330l != null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m85348s() {
        return this.f77315a.get(4);
    }

    /* JADX INFO: renamed from: t */
    public boolean m85349t() {
        return this.f77316a != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        if (m85322a()) {
            sb.append("debug:");
            String str3 = this.f77314a;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85326b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77319b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77321c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            sb.append(", ");
            sb.append("messageTs:");
            sb.append(this.f77311a);
            if (m85335f()) {
                sb.append(", ");
                sb.append("topic:");
                String str4 = this.f77322d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85336g()) {
                sb.append(", ");
                sb.append("aliasName:");
                String str5 = this.f77323e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85337h()) {
                sb.append(", ");
                sb.append("request:");
                C24381ii c24381ii = this.f77313a;
                if (c24381ii == null) {
                    sb.append("null");
                } else {
                    sb.append(c24381ii);
                }
            }
            if (m85338i()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77324f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85339j()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77325g;
                if (str7 == null) {
                    sb.append("null");
                } else {
                    sb.append(str7);
                }
            }
            if (m85340k()) {
                sb.append(", ");
                sb.append("isOnline:");
                sb.append(this.f77318a);
            }
            if (m85341l()) {
                sb.append(", ");
                sb.append("regId:");
                String str8 = this.f77326h;
                if (str8 == null) {
                    sb.append("null");
                } else {
                    sb.append(str8);
                }
            }
            if (m85342m()) {
                sb.append(", ");
                sb.append("callbackUrl:");
                String str9 = this.f77327i;
                if (str9 == null) {
                    sb.append("null");
                } else {
                    sb.append(str9);
                }
            }
            if (m85343n()) {
                sb.append(", ");
                sb.append("userAccount:");
                String str10 = this.f77328j;
                if (str10 == null) {
                    sb.append("null");
                } else {
                    sb.append(str10);
                }
            }
            if (m85344o()) {
                sb.append(", ");
                sb.append("deviceStatus:");
                sb.append((int) this.f77317a);
            }
            if (m85345p()) {
                sb.append(", ");
                sb.append("geoMsgStatus:");
                sb.append((int) this.f77320b);
            }
            if (m85346q()) {
                sb.append(", ");
                sb.append("imeiMd5:");
                String str11 = this.f77329k;
                if (str11 == null) {
                    sb.append("null");
                } else {
                    sb.append(str11);
                }
            }
            if (m85347r()) {
                sb.append(", ");
                sb.append("deviceId:");
                String str12 = this.f77330l;
                if (str12 == null) {
                    sb.append("null");
                } else {
                    sb.append(str12);
                }
            }
            if (m85348s()) {
                sb.append(", ");
                sb.append("passThrough:");
                sb.append(this.f77310a);
            }
            if (m85349t()) {
                sb.append(", ");
                sb.append("extra:");
                Map<String, String> map = this.f77316a;
                if (map == null) {
                    sb.append("null");
                } else {
                    sb.append(map);
                }
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77312a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77319b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77321c;
        if (str2 != null) {
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f77311a);
        if (m85335f()) {
        }
        if (m85336g()) {
        }
        if (m85337h()) {
        }
        if (m85338i()) {
        }
        if (m85339j()) {
        }
        if (m85340k()) {
        }
        if (m85341l()) {
        }
        if (m85342m()) {
        }
        if (m85343n()) {
        }
        if (m85344o()) {
        }
        if (m85345p()) {
        }
        if (m85346q()) {
        }
        if (m85347r()) {
        }
        if (m85348s()) {
        }
        if (m85349t()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
