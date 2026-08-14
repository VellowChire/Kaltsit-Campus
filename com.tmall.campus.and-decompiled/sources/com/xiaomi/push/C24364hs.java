package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hs */
/* JADX INFO: loaded from: classes8.dex */
public class C24364hs implements InterfaceC24389iq<C24364hs, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f77256a;

    /* JADX INFO: renamed from: a */
    public long f77257a;

    /* JADX INFO: renamed from: a */
    public String f77258a;

    /* JADX INFO: renamed from: a */
    private BitSet f77259a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f77260a;

    /* JADX INFO: renamed from: a */
    public boolean f77261a;

    /* JADX INFO: renamed from: b */
    public int f77262b;

    /* JADX INFO: renamed from: b */
    public String f77263b;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f77264b;

    /* JADX INFO: renamed from: c */
    public int f77265c;

    /* JADX INFO: renamed from: c */
    public String f77266c;

    /* JADX INFO: renamed from: c */
    public Map<String, String> f77267c;

    /* JADX INFO: renamed from: d */
    public String f77268d;

    /* JADX INFO: renamed from: e */
    public String f77269e;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77243a = new C24406jg("PushMetaInfo");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77242a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77244b = new C24397iy("", (byte) 10, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77245c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77246d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77247e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77248f = new C24397iy("", (byte) 8, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77249g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77250h = new C24397iy("", (byte) 8, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77251i = new C24397iy("", (byte) 8, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77252j = new C24397iy("", (byte) 13, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77253k = new C24397iy("", (byte) 13, 11);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77254l = new C24397iy("", (byte) 2, 12);

    /* JADX INFO: renamed from: m */
    private static final C24397iy f77255m = new C24397iy("", (byte) 13, 13);

    public C24364hs() {
        this.f77259a = new BitSet(5);
        this.f77261a = false;
    }

    public C24364hs(C24364hs c24364hs) {
        BitSet bitSet = new BitSet(5);
        this.f77259a = bitSet;
        bitSet.clear();
        this.f77259a.or(c24364hs.f77259a);
        if (c24364hs.m85272a()) {
            this.f77258a = c24364hs.f77258a;
        }
        this.f77257a = c24364hs.f77257a;
        if (c24364hs.m85287c()) {
            this.f77263b = c24364hs.f77263b;
        }
        if (c24364hs.m85291d()) {
            this.f77266c = c24364hs.f77266c;
        }
        if (c24364hs.m85293e()) {
            this.f77268d = c24364hs.f77268d;
        }
        this.f77256a = c24364hs.f77256a;
        if (c24364hs.m85295g()) {
            this.f77269e = c24364hs.f77269e;
        }
        this.f77262b = c24364hs.f77262b;
        this.f77265c = c24364hs.f77265c;
        if (c24364hs.m85298j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : c24364hs.f77260a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f77260a = map;
        }
        if (c24364hs.m85299k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : c24364hs.f77264b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f77264b = map2;
        }
        this.f77261a = c24364hs.f77261a;
        if (c24364hs.m85302n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : c24364hs.f77267c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f77267c = map3;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m85260a() {
        return this.f77256a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24364hs c24364hs) {
        int iM85774a;
        int iM85777a;
        int iM85774a2;
        int iM85774a3;
        int iM85768a;
        int iM85768a2;
        int iM85771a;
        int iM85768a3;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85769a;
        int iM85771a5;
        if (!getClass().equals(c24364hs.getClass())) {
            return getClass().getName().compareTo(c24364hs.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85272a()).compareTo(Boolean.valueOf(c24364hs.m85272a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85272a() && (iM85771a5 = C24390ir.m85771a(this.f77258a, c24364hs.f77258a)) != 0) {
            return iM85771a5;
        }
        int iCompareTo2 = Boolean.valueOf(m85281b()).compareTo(Boolean.valueOf(c24364hs.m85281b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85281b() && (iM85769a = C24390ir.m85769a(this.f77257a, c24364hs.f77257a)) != 0) {
            return iM85769a;
        }
        int iCompareTo3 = Boolean.valueOf(m85287c()).compareTo(Boolean.valueOf(c24364hs.m85287c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85287c() && (iM85771a4 = C24390ir.m85771a(this.f77263b, c24364hs.f77263b)) != 0) {
            return iM85771a4;
        }
        int iCompareTo4 = Boolean.valueOf(m85291d()).compareTo(Boolean.valueOf(c24364hs.m85291d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85291d() && (iM85771a3 = C24390ir.m85771a(this.f77266c, c24364hs.f77266c)) != 0) {
            return iM85771a3;
        }
        int iCompareTo5 = Boolean.valueOf(m85293e()).compareTo(Boolean.valueOf(c24364hs.m85293e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85293e() && (iM85771a2 = C24390ir.m85771a(this.f77268d, c24364hs.f77268d)) != 0) {
            return iM85771a2;
        }
        int iCompareTo6 = Boolean.valueOf(m85294f()).compareTo(Boolean.valueOf(c24364hs.m85294f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85294f() && (iM85768a3 = C24390ir.m85768a(this.f77256a, c24364hs.f77256a)) != 0) {
            return iM85768a3;
        }
        int iCompareTo7 = Boolean.valueOf(m85295g()).compareTo(Boolean.valueOf(c24364hs.m85295g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85295g() && (iM85771a = C24390ir.m85771a(this.f77269e, c24364hs.f77269e)) != 0) {
            return iM85771a;
        }
        int iCompareTo8 = Boolean.valueOf(m85296h()).compareTo(Boolean.valueOf(c24364hs.m85296h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85296h() && (iM85768a2 = C24390ir.m85768a(this.f77262b, c24364hs.f77262b)) != 0) {
            return iM85768a2;
        }
        int iCompareTo9 = Boolean.valueOf(m85297i()).compareTo(Boolean.valueOf(c24364hs.m85297i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85297i() && (iM85768a = C24390ir.m85768a(this.f77265c, c24364hs.f77265c)) != 0) {
            return iM85768a;
        }
        int iCompareTo10 = Boolean.valueOf(m85298j()).compareTo(Boolean.valueOf(c24364hs.m85298j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85298j() && (iM85774a3 = C24390ir.m85774a(this.f77260a, c24364hs.f77260a)) != 0) {
            return iM85774a3;
        }
        int iCompareTo11 = Boolean.valueOf(m85299k()).compareTo(Boolean.valueOf(c24364hs.m85299k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85299k() && (iM85774a2 = C24390ir.m85774a(this.f77264b, c24364hs.f77264b)) != 0) {
            return iM85774a2;
        }
        int iCompareTo12 = Boolean.valueOf(m85301m()).compareTo(Boolean.valueOf(c24364hs.m85301m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m85301m() && (iM85777a = C24390ir.m85777a(this.f77261a, c24364hs.f77261a)) != 0) {
            return iM85777a;
        }
        int iCompareTo13 = Boolean.valueOf(m85302n()).compareTo(Boolean.valueOf(c24364hs.m85302n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!m85302n() || (iM85774a = C24390ir.m85774a(this.f77267c, c24364hs.f77267c)) == 0) {
            return 0;
        }
        return iM85774a;
    }

    /* JADX INFO: renamed from: a */
    public long m85262a() {
        return this.f77257a;
    }

    /* JADX INFO: renamed from: a */
    public C24364hs m85263a() {
        return new C24364hs(this);
    }

    /* JADX INFO: renamed from: a */
    public C24364hs m85264a(int i) {
        this.f77256a = i;
        m85280b(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24364hs m85265a(String str) {
        this.f77258a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24364hs m85266a(Map<String, String> map) {
        this.f77260a = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85267a() {
        return this.f77258a;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m85268a() {
        return this.f77260a;
    }

    /* JADX INFO: renamed from: a */
    public void m85269a() throws C24402jc {
        if (this.f77258a != null) {
            return;
        }
        throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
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
                if (m85281b()) {
                    m85269a();
                    return;
                }
                throw new C24402jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i = 0;
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b != 11) {
                        C24404je.m85832a(abstractC24401jb, b);
                    } else {
                        this.f77258a = abstractC24401jb.mo85798a();
                    }
                    break;
                case 2:
                    if (b == 10) {
                        this.f77257a = abstractC24401jb.mo85792a();
                        m85271a(true);
                        break;
                    }
                    break;
                case 3:
                    if (b == 11) {
                        this.f77263b = abstractC24401jb.mo85798a();
                        break;
                    }
                    break;
                case 4:
                    if (b == 11) {
                        this.f77266c = abstractC24401jb.mo85798a();
                        break;
                    }
                    break;
                case 5:
                    if (b == 11) {
                        this.f77268d = abstractC24401jb.mo85798a();
                        break;
                    }
                    break;
                case 6:
                    if (b == 8) {
                        this.f77256a = abstractC24401jb.mo85790a();
                        m85280b(true);
                        break;
                    }
                    break;
                case 7:
                    if (b == 11) {
                        this.f77269e = abstractC24401jb.mo85798a();
                        break;
                    }
                    break;
                case 8:
                    if (b == 8) {
                        this.f77262b = abstractC24401jb.mo85790a();
                        m85286c(true);
                        break;
                    }
                    break;
                case 9:
                    if (b == 8) {
                        this.f77265c = abstractC24401jb.mo85790a();
                        m85290d(true);
                        break;
                    }
                    break;
                case 10:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f77260a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        while (i < c24400jaMo85795a.f77764a) {
                            this.f77260a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                            i++;
                        }
                        abstractC24401jb.mo85823h();
                    }
                    C24404je.m85832a(abstractC24401jb, b);
                    break;
                case 11:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a2 = abstractC24401jb.mo85795a();
                        this.f77264b = new HashMap(c24400jaMo85795a2.f77764a * 2);
                        while (i < c24400jaMo85795a2.f77764a) {
                            this.f77264b.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                            i++;
                        }
                        abstractC24401jb.mo85823h();
                    }
                    C24404je.m85832a(abstractC24401jb, b);
                    break;
                case 12:
                    if (b == 2) {
                        this.f77261a = abstractC24401jb.mo85814a();
                        m85292e(true);
                        break;
                    }
                    break;
                case 13:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a3 = abstractC24401jb.mo85795a();
                        this.f77267c = new HashMap(c24400jaMo85795a3.f77764a * 2);
                        while (i < c24400jaMo85795a3.f77764a) {
                            this.f77267c.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                            i++;
                        }
                        abstractC24401jb.mo85823h();
                    }
                    C24404je.m85832a(abstractC24401jb, b);
                    break;
            }
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85270a(String str, String str2) {
        if (this.f77260a == null) {
            this.f77260a = new HashMap();
        }
        this.f77260a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m85271a(boolean z) {
        this.f77259a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85272a() {
        return this.f77258a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85273a(C24364hs c24364hs) {
        if (c24364hs == null) {
            return false;
        }
        boolean zM85272a = m85272a();
        boolean zM85272a2 = c24364hs.m85272a();
        if (((zM85272a || zM85272a2) && !(zM85272a && zM85272a2 && this.f77258a.equals(c24364hs.f77258a))) || this.f77257a != c24364hs.f77257a) {
            return false;
        }
        boolean zM85287c = m85287c();
        boolean zM85287c2 = c24364hs.m85287c();
        if ((zM85287c || zM85287c2) && !(zM85287c && zM85287c2 && this.f77263b.equals(c24364hs.f77263b))) {
            return false;
        }
        boolean zM85291d = m85291d();
        boolean zM85291d2 = c24364hs.m85291d();
        if ((zM85291d || zM85291d2) && !(zM85291d && zM85291d2 && this.f77266c.equals(c24364hs.f77266c))) {
            return false;
        }
        boolean zM85293e = m85293e();
        boolean zM85293e2 = c24364hs.m85293e();
        if ((zM85293e || zM85293e2) && !(zM85293e && zM85293e2 && this.f77268d.equals(c24364hs.f77268d))) {
            return false;
        }
        boolean zM85294f = m85294f();
        boolean zM85294f2 = c24364hs.m85294f();
        if ((zM85294f || zM85294f2) && !(zM85294f && zM85294f2 && this.f77256a == c24364hs.f77256a)) {
            return false;
        }
        boolean zM85295g = m85295g();
        boolean zM85295g2 = c24364hs.m85295g();
        if ((zM85295g || zM85295g2) && !(zM85295g && zM85295g2 && this.f77269e.equals(c24364hs.f77269e))) {
            return false;
        }
        boolean zM85296h = m85296h();
        boolean zM85296h2 = c24364hs.m85296h();
        if ((zM85296h || zM85296h2) && !(zM85296h && zM85296h2 && this.f77262b == c24364hs.f77262b)) {
            return false;
        }
        boolean zM85297i = m85297i();
        boolean zM85297i2 = c24364hs.m85297i();
        if ((zM85297i || zM85297i2) && !(zM85297i && zM85297i2 && this.f77265c == c24364hs.f77265c)) {
            return false;
        }
        boolean zM85298j = m85298j();
        boolean zM85298j2 = c24364hs.m85298j();
        if ((zM85298j || zM85298j2) && !(zM85298j && zM85298j2 && this.f77260a.equals(c24364hs.f77260a))) {
            return false;
        }
        boolean zM85299k = m85299k();
        boolean zM85299k2 = c24364hs.m85299k();
        if ((zM85299k || zM85299k2) && !(zM85299k && zM85299k2 && this.f77264b.equals(c24364hs.f77264b))) {
            return false;
        }
        boolean zM85301m = m85301m();
        boolean zM85301m2 = c24364hs.m85301m();
        if ((zM85301m || zM85301m2) && !(zM85301m && zM85301m2 && this.f77261a == c24364hs.f77261a)) {
            return false;
        }
        boolean zM85302n = m85302n();
        boolean zM85302n2 = c24364hs.m85302n();
        if (zM85302n || zM85302n2) {
            return zM85302n && zM85302n2 && this.f77267c.equals(c24364hs.f77267c);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m85274b() {
        return this.f77262b;
    }

    /* JADX INFO: renamed from: b */
    public C24364hs m85275b(int i) {
        this.f77262b = i;
        m85286c(true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C24364hs m85276b(String str) {
        this.f77263b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m85277b() {
        return this.f77263b;
    }

    /* JADX INFO: renamed from: b */
    public Map<String, String> m85278b() {
        return this.f77264b;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85269a();
        abstractC24401jb.mo85809a(f77243a);
        if (this.f77258a != null) {
            abstractC24401jb.mo85806a(f77242a);
            abstractC24401jb.mo85810a(this.f77258a);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77244b);
        abstractC24401jb.mo85805a(this.f77257a);
        abstractC24401jb.mo85815b();
        if (this.f77263b != null && m85287c()) {
            abstractC24401jb.mo85806a(f77245c);
            abstractC24401jb.mo85810a(this.f77263b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77266c != null && m85291d()) {
            abstractC24401jb.mo85806a(f77246d);
            abstractC24401jb.mo85810a(this.f77266c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77268d != null && m85293e()) {
            abstractC24401jb.mo85806a(f77247e);
            abstractC24401jb.mo85810a(this.f77268d);
            abstractC24401jb.mo85815b();
        }
        if (m85294f()) {
            abstractC24401jb.mo85806a(f77248f);
            abstractC24401jb.mo85804a(this.f77256a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77269e != null && m85295g()) {
            abstractC24401jb.mo85806a(f77249g);
            abstractC24401jb.mo85810a(this.f77269e);
            abstractC24401jb.mo85815b();
        }
        if (m85296h()) {
            abstractC24401jb.mo85806a(f77250h);
            abstractC24401jb.mo85804a(this.f77262b);
            abstractC24401jb.mo85815b();
        }
        if (m85297i()) {
            abstractC24401jb.mo85806a(f77251i);
            abstractC24401jb.mo85804a(this.f77265c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77260a != null && m85298j()) {
            abstractC24401jb.mo85806a(f77252j);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77260a.size()));
            for (Map.Entry<String, String> entry : this.f77260a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (this.f77264b != null && m85299k()) {
            abstractC24401jb.mo85806a(f77253k);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77264b.size()));
            for (Map.Entry<String, String> entry2 : this.f77264b.entrySet()) {
                abstractC24401jb.mo85810a(entry2.getKey());
                abstractC24401jb.mo85810a(entry2.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (m85301m()) {
            abstractC24401jb.mo85806a(f77254l);
            abstractC24401jb.mo85813a(this.f77261a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77267c != null && m85302n()) {
            abstractC24401jb.mo85806a(f77255m);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77267c.size()));
            for (Map.Entry<String, String> entry3 : this.f77267c.entrySet()) {
                abstractC24401jb.mo85810a(entry3.getKey());
                abstractC24401jb.mo85810a(entry3.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85279b(String str, String str2) {
        if (this.f77264b == null) {
            this.f77264b = new HashMap();
        }
        this.f77264b.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m85280b(boolean z) {
        this.f77259a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85281b() {
        return this.f77259a.get(0);
    }

    /* JADX INFO: renamed from: c */
    public int m85282c() {
        return this.f77265c;
    }

    /* JADX INFO: renamed from: c */
    public C24364hs m85283c(int i) {
        this.f77265c = i;
        m85290d(true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C24364hs m85284c(String str) {
        this.f77266c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m85285c() {
        return this.f77266c;
    }

    /* JADX INFO: renamed from: c */
    public void m85286c(boolean z) {
        this.f77259a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85287c() {
        return this.f77263b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24364hs m85288d(String str) {
        this.f77268d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m85289d() {
        return this.f77268d;
    }

    /* JADX INFO: renamed from: d */
    public void m85290d(boolean z) {
        this.f77259a.set(3, z);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85291d() {
        return this.f77266c != null;
    }

    /* JADX INFO: renamed from: e */
    public void m85292e(boolean z) {
        this.f77259a.set(4, z);
    }

    /* JADX INFO: renamed from: e */
    public boolean m85293e() {
        return this.f77268d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24364hs)) {
            return m85273a((C24364hs) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85294f() {
        return this.f77259a.get(1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m85295g() {
        return this.f77269e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85296h() {
        return this.f77259a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85297i() {
        return this.f77259a.get(3);
    }

    /* JADX INFO: renamed from: j */
    public boolean m85298j() {
        return this.f77260a != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85299k() {
        return this.f77264b != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85300l() {
        return this.f77261a;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85301m() {
        return this.f77259a.get(4);
    }

    /* JADX INFO: renamed from: n */
    public boolean m85302n() {
        return this.f77267c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f77258a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f77257a);
        if (m85287c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f77263b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m85291d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f77266c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (m85293e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f77268d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m85294f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f77256a);
        }
        if (m85295g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f77269e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (m85296h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f77262b);
        }
        if (m85297i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f77265c);
        }
        if (m85298j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f77260a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (m85299k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f77264b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m85301m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f77261a);
        }
        if (m85302n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f77267c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
