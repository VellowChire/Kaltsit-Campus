package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ie */
/* JADX INFO: loaded from: classes8.dex */
public class C24377ie implements InterfaceC24389iq<C24377ie, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77455a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77456a;

    /* JADX INFO: renamed from: a */
    public String f77457a;

    /* JADX INFO: renamed from: a */
    public ByteBuffer f77458a;

    /* JADX INFO: renamed from: a */
    private BitSet f77459a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f77460a;

    /* JADX INFO: renamed from: a */
    public boolean f77461a;

    /* JADX INFO: renamed from: b */
    public String f77462b;

    /* JADX INFO: renamed from: b */
    public boolean f77463b;

    /* JADX INFO: renamed from: c */
    public String f77464c;

    /* JADX INFO: renamed from: d */
    public String f77465d;

    /* JADX INFO: renamed from: e */
    public String f77466e;

    /* JADX INFO: renamed from: f */
    public String f77467f;

    /* JADX INFO: renamed from: g */
    public String f77468g;

    /* JADX INFO: renamed from: h */
    public String f77469h;

    /* JADX INFO: renamed from: i */
    public String f77470i;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77440a = new C24406jg("XmPushActionNotification");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77439a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77441b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77442c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77443d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77444e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77445f = new C24397iy("", (byte) 2, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77446g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77447h = new C24397iy("", (byte) 13, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77448i = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77449j = new C24397iy("", (byte) 11, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77450k = new C24397iy("", (byte) 11, 12);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77451l = new C24397iy("", (byte) 11, 13);

    /* JADX INFO: renamed from: m */
    private static final C24397iy f77452m = new C24397iy("", (byte) 11, 14);

    /* JADX INFO: renamed from: n */
    private static final C24397iy f77453n = new C24397iy("", (byte) 10, 15);

    /* JADX INFO: renamed from: o */
    private static final C24397iy f77454o = new C24397iy("", (byte) 2, 20);

    public C24377ie() {
        this.f77459a = new BitSet(3);
        this.f77461a = true;
        this.f77463b = false;
    }

    public C24377ie(String str, boolean z) {
        this();
        this.f77462b = str;
        this.f77461a = z;
        m85518a(true);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24377ie c24377ie) {
        int iM85777a;
        int iM85769a;
        int iM85770a;
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85774a;
        int iM85771a5;
        int iM85777a2;
        int iM85771a6;
        int iM85771a7;
        int iM85771a8;
        int iM85770a2;
        int iM85771a9;
        if (!getClass().equals(c24377ie.getClass())) {
            return getClass().getName().compareTo(c24377ie.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85519a()).compareTo(Boolean.valueOf(c24377ie.m85519a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85519a() && (iM85771a9 = C24390ir.m85771a(this.f77457a, c24377ie.f77457a)) != 0) {
            return iM85771a9;
        }
        int iCompareTo2 = Boolean.valueOf(m85525b()).compareTo(Boolean.valueOf(c24377ie.m85525b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85525b() && (iM85770a2 = C24390ir.m85770a(this.f77456a, c24377ie.f77456a)) != 0) {
            return iM85770a2;
        }
        int iCompareTo3 = Boolean.valueOf(m85529c()).compareTo(Boolean.valueOf(c24377ie.m85529c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85529c() && (iM85771a8 = C24390ir.m85771a(this.f77462b, c24377ie.f77462b)) != 0) {
            return iM85771a8;
        }
        int iCompareTo4 = Boolean.valueOf(m85531d()).compareTo(Boolean.valueOf(c24377ie.m85531d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85531d() && (iM85771a7 = C24390ir.m85771a(this.f77464c, c24377ie.f77464c)) != 0) {
            return iM85771a7;
        }
        int iCompareTo5 = Boolean.valueOf(m85532e()).compareTo(Boolean.valueOf(c24377ie.m85532e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85532e() && (iM85771a6 = C24390ir.m85771a(this.f77465d, c24377ie.f77465d)) != 0) {
            return iM85771a6;
        }
        int iCompareTo6 = Boolean.valueOf(m85533f()).compareTo(Boolean.valueOf(c24377ie.m85533f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85533f() && (iM85777a2 = C24390ir.m85777a(this.f77461a, c24377ie.f77461a)) != 0) {
            return iM85777a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85534g()).compareTo(Boolean.valueOf(c24377ie.m85534g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85534g() && (iM85771a5 = C24390ir.m85771a(this.f77466e, c24377ie.f77466e)) != 0) {
            return iM85771a5;
        }
        int iCompareTo8 = Boolean.valueOf(m85535h()).compareTo(Boolean.valueOf(c24377ie.m85535h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85535h() && (iM85774a = C24390ir.m85774a(this.f77460a, c24377ie.f77460a)) != 0) {
            return iM85774a;
        }
        int iCompareTo9 = Boolean.valueOf(m85536i()).compareTo(Boolean.valueOf(c24377ie.m85536i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85536i() && (iM85771a4 = C24390ir.m85771a(this.f77467f, c24377ie.f77467f)) != 0) {
            return iM85771a4;
        }
        int iCompareTo10 = Boolean.valueOf(m85537j()).compareTo(Boolean.valueOf(c24377ie.m85537j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85537j() && (iM85771a3 = C24390ir.m85771a(this.f77468g, c24377ie.f77468g)) != 0) {
            return iM85771a3;
        }
        int iCompareTo11 = Boolean.valueOf(m85538k()).compareTo(Boolean.valueOf(c24377ie.m85538k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85538k() && (iM85771a2 = C24390ir.m85771a(this.f77469h, c24377ie.f77469h)) != 0) {
            return iM85771a2;
        }
        int iCompareTo12 = Boolean.valueOf(m85539l()).compareTo(Boolean.valueOf(c24377ie.m85539l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m85539l() && (iM85771a = C24390ir.m85771a(this.f77470i, c24377ie.f77470i)) != 0) {
            return iM85771a;
        }
        int iCompareTo13 = Boolean.valueOf(m85540m()).compareTo(Boolean.valueOf(c24377ie.m85540m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m85540m() && (iM85770a = C24390ir.m85770a(this.f77458a, c24377ie.f77458a)) != 0) {
            return iM85770a;
        }
        int iCompareTo14 = Boolean.valueOf(m85541n()).compareTo(Boolean.valueOf(c24377ie.m85541n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (m85541n() && (iM85769a = C24390ir.m85769a(this.f77455a, c24377ie.f77455a)) != 0) {
            return iM85769a;
        }
        int iCompareTo15 = Boolean.valueOf(m85542o()).compareTo(Boolean.valueOf(c24377ie.m85542o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!m85542o() || (iM85777a = C24390ir.m85777a(this.f77463b, c24377ie.f77463b)) == 0) {
            return 0;
        }
        return iM85777a;
    }

    /* JADX INFO: renamed from: a */
    public C24366hu m85508a() {
        return this.f77456a;
    }

    /* JADX INFO: renamed from: a */
    public C24377ie m85509a(String str) {
        this.f77462b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24377ie m85510a(ByteBuffer byteBuffer) {
        this.f77458a = byteBuffer;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24377ie m85511a(Map<String, String> map) {
        this.f77460a = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24377ie m85512a(boolean z) {
        this.f77461a = z;
        m85518a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24377ie m85513a(byte[] bArr) {
        m85510a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85514a() {
        return this.f77462b;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m85515a() {
        return this.f77460a;
    }

    /* JADX INFO: renamed from: a */
    public void m85516a() throws C24402jc {
        if (this.f77462b != null) {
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
                if (m85533f()) {
                    m85516a();
                    return;
                }
                throw new C24402jc("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77457a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77456a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77462b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77464c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77465d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 2) {
                        this.f77461a = abstractC24401jb.mo85814a();
                        m85518a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77466e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f77460a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        for (int i = 0; i < c24400jaMo85795a.f77764a; i++) {
                            this.f77460a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85823h();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77467f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77468g = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 11) {
                        this.f77469h = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 13:
                    if (b == 11) {
                        this.f77470i = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 14:
                    if (b == 11) {
                        this.f77458a = abstractC24401jb.mo85800a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 15:
                    if (b == 10) {
                        this.f77455a = abstractC24401jb.mo85792a();
                        m85524b(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 20:
                    if (b == 2) {
                        this.f77463b = abstractC24401jb.mo85814a();
                        m85528c(true);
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
    public void m85517a(String str, String str2) {
        if (this.f77460a == null) {
            this.f77460a = new HashMap();
        }
        this.f77460a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m85518a(boolean z) {
        this.f77459a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85519a() {
        return this.f77457a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85520a(C24377ie c24377ie) {
        if (c24377ie == null) {
            return false;
        }
        boolean zM85519a = m85519a();
        boolean zM85519a2 = c24377ie.m85519a();
        if ((zM85519a || zM85519a2) && !(zM85519a && zM85519a2 && this.f77457a.equals(c24377ie.f77457a))) {
            return false;
        }
        boolean zM85525b = m85525b();
        boolean zM85525b2 = c24377ie.m85525b();
        if ((zM85525b || zM85525b2) && !(zM85525b && zM85525b2 && this.f77456a.m85309a(c24377ie.f77456a))) {
            return false;
        }
        boolean zM85529c = m85529c();
        boolean zM85529c2 = c24377ie.m85529c();
        if ((zM85529c || zM85529c2) && !(zM85529c && zM85529c2 && this.f77462b.equals(c24377ie.f77462b))) {
            return false;
        }
        boolean zM85531d = m85531d();
        boolean zM85531d2 = c24377ie.m85531d();
        if ((zM85531d || zM85531d2) && !(zM85531d && zM85531d2 && this.f77464c.equals(c24377ie.f77464c))) {
            return false;
        }
        boolean zM85532e = m85532e();
        boolean zM85532e2 = c24377ie.m85532e();
        if (((zM85532e || zM85532e2) && !(zM85532e && zM85532e2 && this.f77465d.equals(c24377ie.f77465d))) || this.f77461a != c24377ie.f77461a) {
            return false;
        }
        boolean zM85534g = m85534g();
        boolean zM85534g2 = c24377ie.m85534g();
        if ((zM85534g || zM85534g2) && !(zM85534g && zM85534g2 && this.f77466e.equals(c24377ie.f77466e))) {
            return false;
        }
        boolean zM85535h = m85535h();
        boolean zM85535h2 = c24377ie.m85535h();
        if ((zM85535h || zM85535h2) && !(zM85535h && zM85535h2 && this.f77460a.equals(c24377ie.f77460a))) {
            return false;
        }
        boolean zM85536i = m85536i();
        boolean zM85536i2 = c24377ie.m85536i();
        if ((zM85536i || zM85536i2) && !(zM85536i && zM85536i2 && this.f77467f.equals(c24377ie.f77467f))) {
            return false;
        }
        boolean zM85537j = m85537j();
        boolean zM85537j2 = c24377ie.m85537j();
        if ((zM85537j || zM85537j2) && !(zM85537j && zM85537j2 && this.f77468g.equals(c24377ie.f77468g))) {
            return false;
        }
        boolean zM85538k = m85538k();
        boolean zM85538k2 = c24377ie.m85538k();
        if ((zM85538k || zM85538k2) && !(zM85538k && zM85538k2 && this.f77469h.equals(c24377ie.f77469h))) {
            return false;
        }
        boolean zM85539l = m85539l();
        boolean zM85539l2 = c24377ie.m85539l();
        if ((zM85539l || zM85539l2) && !(zM85539l && zM85539l2 && this.f77470i.equals(c24377ie.f77470i))) {
            return false;
        }
        boolean zM85540m = m85540m();
        boolean zM85540m2 = c24377ie.m85540m();
        if ((zM85540m || zM85540m2) && !(zM85540m && zM85540m2 && this.f77458a.equals(c24377ie.f77458a))) {
            return false;
        }
        boolean zM85541n = m85541n();
        boolean zM85541n2 = c24377ie.m85541n();
        if ((zM85541n || zM85541n2) && !(zM85541n && zM85541n2 && this.f77455a == c24377ie.f77455a)) {
            return false;
        }
        boolean zM85542o = m85542o();
        boolean zM85542o2 = c24377ie.m85542o();
        if (zM85542o || zM85542o2) {
            return zM85542o && zM85542o2 && this.f77463b == c24377ie.f77463b;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m85521a() {
        m85510a(C24390ir.m85780a(this.f77458a));
        return this.f77458a.array();
    }

    /* JADX INFO: renamed from: b */
    public C24377ie m85522b(String str) {
        this.f77464c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m85523b() {
        return this.f77464c;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85516a();
        abstractC24401jb.mo85809a(f77440a);
        if (this.f77457a != null && m85519a()) {
            abstractC24401jb.mo85806a(f77439a);
            abstractC24401jb.mo85810a(this.f77457a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77456a != null && m85525b()) {
            abstractC24401jb.mo85806a(f77441b);
            this.f77456a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77462b != null) {
            abstractC24401jb.mo85806a(f77442c);
            abstractC24401jb.mo85810a(this.f77462b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77464c != null && m85531d()) {
            abstractC24401jb.mo85806a(f77443d);
            abstractC24401jb.mo85810a(this.f77464c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77465d != null && m85532e()) {
            abstractC24401jb.mo85806a(f77444e);
            abstractC24401jb.mo85810a(this.f77465d);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77445f);
        abstractC24401jb.mo85813a(this.f77461a);
        abstractC24401jb.mo85815b();
        if (this.f77466e != null && m85534g()) {
            abstractC24401jb.mo85806a(f77446g);
            abstractC24401jb.mo85810a(this.f77466e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77460a != null && m85535h()) {
            abstractC24401jb.mo85806a(f77447h);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77460a.size()));
            for (Map.Entry<String, String> entry : this.f77460a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (this.f77467f != null && m85536i()) {
            abstractC24401jb.mo85806a(f77448i);
            abstractC24401jb.mo85810a(this.f77467f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77468g != null && m85537j()) {
            abstractC24401jb.mo85806a(f77449j);
            abstractC24401jb.mo85810a(this.f77468g);
            abstractC24401jb.mo85815b();
        }
        if (this.f77469h != null && m85538k()) {
            abstractC24401jb.mo85806a(f77450k);
            abstractC24401jb.mo85810a(this.f77469h);
            abstractC24401jb.mo85815b();
        }
        if (this.f77470i != null && m85539l()) {
            abstractC24401jb.mo85806a(f77451l);
            abstractC24401jb.mo85810a(this.f77470i);
            abstractC24401jb.mo85815b();
        }
        if (this.f77458a != null && m85540m()) {
            abstractC24401jb.mo85806a(f77452m);
            abstractC24401jb.mo85811a(this.f77458a);
            abstractC24401jb.mo85815b();
        }
        if (m85541n()) {
            abstractC24401jb.mo85806a(f77453n);
            abstractC24401jb.mo85805a(this.f77455a);
            abstractC24401jb.mo85815b();
        }
        if (m85542o()) {
            abstractC24401jb.mo85806a(f77454o);
            abstractC24401jb.mo85813a(this.f77463b);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85524b(boolean z) {
        this.f77459a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85525b() {
        return this.f77456a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24377ie m85526c(String str) {
        this.f77465d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m85527c() {
        return this.f77467f;
    }

    /* JADX INFO: renamed from: c */
    public void m85528c(boolean z) {
        this.f77459a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85529c() {
        return this.f77462b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24377ie m85530d(String str) {
        this.f77467f = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85531d() {
        return this.f77464c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85532e() {
        return this.f77465d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24377ie)) {
            return m85520a((C24377ie) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85533f() {
        return this.f77459a.get(0);
    }

    /* JADX INFO: renamed from: g */
    public boolean m85534g() {
        return this.f77466e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85535h() {
        return this.f77460a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85536i() {
        return this.f77467f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85537j() {
        return this.f77468g != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85538k() {
        return this.f77469h != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85539l() {
        return this.f77470i != null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85540m() {
        return this.f77458a != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m85541n() {
        return this.f77459a.get(1);
    }

    /* JADX INFO: renamed from: o */
    public boolean m85542o() {
        return this.f77459a.get(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        if (m85519a()) {
            sb.append("debug:");
            String str2 = this.f77457a;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85525b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77462b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            if (m85531d()) {
                sb.append(", ");
                sb.append("appId:");
                String str3 = this.f77464c;
                if (str3 == null) {
                    sb.append("null");
                } else {
                    sb.append(str3);
                }
            }
            if (m85532e()) {
                sb.append(", ");
                sb.append("type:");
                String str4 = this.f77465d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            sb.append(", ");
            sb.append("requireAck:");
            sb.append(this.f77461a);
            if (m85534g()) {
                sb.append(", ");
                sb.append("payload:");
                String str5 = this.f77466e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85535h()) {
                sb.append(", ");
                sb.append("extra:");
                Map<String, String> map = this.f77460a;
                if (map == null) {
                    sb.append("null");
                } else {
                    sb.append(map);
                }
            }
            if (m85536i()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77467f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85537j()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77468g;
                if (str7 == null) {
                    sb.append("null");
                } else {
                    sb.append(str7);
                }
            }
            if (m85538k()) {
                sb.append(", ");
                sb.append("regId:");
                String str8 = this.f77469h;
                if (str8 == null) {
                    sb.append("null");
                } else {
                    sb.append(str8);
                }
            }
            if (m85539l()) {
                sb.append(", ");
                sb.append("aliasName:");
                String str9 = this.f77470i;
                if (str9 == null) {
                    sb.append("null");
                } else {
                    sb.append(str9);
                }
            }
            if (m85540m()) {
                sb.append(", ");
                sb.append("binaryExtra:");
                ByteBuffer byteBuffer = this.f77458a;
                if (byteBuffer == null) {
                    sb.append("null");
                } else {
                    C24390ir.m85781a(byteBuffer, sb);
                }
            }
            if (m85541n()) {
                sb.append(", ");
                sb.append("createdTs:");
                sb.append(this.f77455a);
            }
            if (m85542o()) {
                sb.append(", ");
                sb.append("alreadyLogClickInXmq:");
                sb.append(this.f77463b);
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77456a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77462b;
        if (str != null) {
        }
        if (m85531d()) {
        }
        if (m85532e()) {
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f77461a);
        if (m85534g()) {
        }
        if (m85535h()) {
        }
        if (m85536i()) {
        }
        if (m85537j()) {
        }
        if (m85538k()) {
        }
        if (m85539l()) {
        }
        if (m85540m()) {
        }
        if (m85541n()) {
        }
        if (m85542o()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
