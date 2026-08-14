package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hj */
/* JADX INFO: loaded from: classes8.dex */
public class C24355hj implements InterfaceC24389iq<C24355hj, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f76972a;

    /* JADX INFO: renamed from: a */
    public String f76973a;

    /* JADX INFO: renamed from: a */
    private BitSet f76974a = new BitSet(3);

    /* JADX INFO: renamed from: a */
    public Map<String, String> f76975a;

    /* JADX INFO: renamed from: a */
    public boolean f76976a;

    /* JADX INFO: renamed from: b */
    public long f76977b;

    /* JADX INFO: renamed from: b */
    public String f76978b;

    /* JADX INFO: renamed from: c */
    public String f76979c;

    /* JADX INFO: renamed from: d */
    public String f76980d;

    /* JADX INFO: renamed from: e */
    public String f76981e;

    /* JADX INFO: renamed from: f */
    public String f76982f;

    /* JADX INFO: renamed from: g */
    public String f76983g;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f76961a = new C24406jg("ClientUploadDataItem");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f76960a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f76962b = new C24397iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f76963c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f76964d = new C24397iy("", (byte) 10, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f76965e = new C24397iy("", (byte) 10, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f76966f = new C24397iy("", (byte) 2, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f76967g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f76968h = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f76969i = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f76970j = new C24397iy("", (byte) 13, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f76971k = new C24397iy("", (byte) 11, 11);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24355hj c24355hj) {
        int iM85771a;
        int iM85774a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85777a;
        int iM85769a;
        int iM85769a2;
        int iM85771a5;
        int iM85771a6;
        int iM85771a7;
        if (!getClass().equals(c24355hj.getClass())) {
            return getClass().getName().compareTo(c24355hj.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85160a()).compareTo(Boolean.valueOf(c24355hj.m85160a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85160a() && (iM85771a7 = C24390ir.m85771a(this.f76973a, c24355hj.f76973a)) != 0) {
            return iM85771a7;
        }
        int iCompareTo2 = Boolean.valueOf(m85166b()).compareTo(Boolean.valueOf(c24355hj.m85166b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85166b() && (iM85771a6 = C24390ir.m85771a(this.f76978b, c24355hj.f76978b)) != 0) {
            return iM85771a6;
        }
        int iCompareTo3 = Boolean.valueOf(m85170c()).compareTo(Boolean.valueOf(c24355hj.m85170c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85170c() && (iM85771a5 = C24390ir.m85771a(this.f76979c, c24355hj.f76979c)) != 0) {
            return iM85771a5;
        }
        int iCompareTo4 = Boolean.valueOf(m85173d()).compareTo(Boolean.valueOf(c24355hj.m85173d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85173d() && (iM85769a2 = C24390ir.m85769a(this.f76972a, c24355hj.f76972a)) != 0) {
            return iM85769a2;
        }
        int iCompareTo5 = Boolean.valueOf(m85176e()).compareTo(Boolean.valueOf(c24355hj.m85176e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85176e() && (iM85769a = C24390ir.m85769a(this.f76977b, c24355hj.f76977b)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85178f()).compareTo(Boolean.valueOf(c24355hj.m85178f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85178f() && (iM85777a = C24390ir.m85777a(this.f76976a, c24355hj.f76976a)) != 0) {
            return iM85777a;
        }
        int iCompareTo7 = Boolean.valueOf(m85180g()).compareTo(Boolean.valueOf(c24355hj.m85180g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85180g() && (iM85771a4 = C24390ir.m85771a(this.f76980d, c24355hj.f76980d)) != 0) {
            return iM85771a4;
        }
        int iCompareTo8 = Boolean.valueOf(m85181h()).compareTo(Boolean.valueOf(c24355hj.m85181h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85181h() && (iM85771a3 = C24390ir.m85771a(this.f76981e, c24355hj.f76981e)) != 0) {
            return iM85771a3;
        }
        int iCompareTo9 = Boolean.valueOf(m85182i()).compareTo(Boolean.valueOf(c24355hj.m85182i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85182i() && (iM85771a2 = C24390ir.m85771a(this.f76982f, c24355hj.f76982f)) != 0) {
            return iM85771a2;
        }
        int iCompareTo10 = Boolean.valueOf(m85183j()).compareTo(Boolean.valueOf(c24355hj.m85183j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85183j() && (iM85774a = C24390ir.m85774a(this.f76975a, c24355hj.f76975a)) != 0) {
            return iM85774a;
        }
        int iCompareTo11 = Boolean.valueOf(m85184k()).compareTo(Boolean.valueOf(c24355hj.m85184k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (!m85184k() || (iM85771a = C24390ir.m85771a(this.f76983g, c24355hj.f76983g)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public long m85150a() {
        return this.f76977b;
    }

    /* JADX INFO: renamed from: a */
    public C24355hj m85151a(long j) {
        this.f76972a = j;
        m85159a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24355hj m85152a(String str) {
        this.f76973a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24355hj m85153a(Map<String, String> map) {
        this.f76975a = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24355hj m85154a(boolean z) {
        this.f76976a = z;
        m85169c(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85155a() {
        return this.f76973a;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m85156a() {
        return this.f76975a;
    }

    /* JADX INFO: renamed from: a */
    public void m85157a() {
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
                m85157a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f76973a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 11) {
                        this.f76978b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f76979c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 10) {
                        this.f76972a = abstractC24401jb.mo85792a();
                        m85159a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 10) {
                        this.f76977b = abstractC24401jb.mo85792a();
                        m85165b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 2) {
                        this.f76976a = abstractC24401jb.mo85814a();
                        m85169c(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f76980d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f76981e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f76982f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f76975a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        for (int i = 0; i < c24400jaMo85795a.f77764a; i++) {
                            this.f76975a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85823h();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 11) {
                        this.f76983g = abstractC24401jb.mo85798a();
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
    public void m85158a(String str, String str2) {
        if (this.f76975a == null) {
            this.f76975a = new HashMap();
        }
        this.f76975a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m85159a(boolean z) {
        this.f76974a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85160a() {
        return this.f76973a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85161a(C24355hj c24355hj) {
        if (c24355hj == null) {
            return false;
        }
        boolean zM85160a = m85160a();
        boolean zM85160a2 = c24355hj.m85160a();
        if ((zM85160a || zM85160a2) && !(zM85160a && zM85160a2 && this.f76973a.equals(c24355hj.f76973a))) {
            return false;
        }
        boolean zM85166b = m85166b();
        boolean zM85166b2 = c24355hj.m85166b();
        if ((zM85166b || zM85166b2) && !(zM85166b && zM85166b2 && this.f76978b.equals(c24355hj.f76978b))) {
            return false;
        }
        boolean zM85170c = m85170c();
        boolean zM85170c2 = c24355hj.m85170c();
        if ((zM85170c || zM85170c2) && !(zM85170c && zM85170c2 && this.f76979c.equals(c24355hj.f76979c))) {
            return false;
        }
        boolean zM85173d = m85173d();
        boolean zM85173d2 = c24355hj.m85173d();
        if ((zM85173d || zM85173d2) && !(zM85173d && zM85173d2 && this.f76972a == c24355hj.f76972a)) {
            return false;
        }
        boolean zM85176e = m85176e();
        boolean zM85176e2 = c24355hj.m85176e();
        if ((zM85176e || zM85176e2) && !(zM85176e && zM85176e2 && this.f76977b == c24355hj.f76977b)) {
            return false;
        }
        boolean zM85178f = m85178f();
        boolean zM85178f2 = c24355hj.m85178f();
        if ((zM85178f || zM85178f2) && !(zM85178f && zM85178f2 && this.f76976a == c24355hj.f76976a)) {
            return false;
        }
        boolean zM85180g = m85180g();
        boolean zM85180g2 = c24355hj.m85180g();
        if ((zM85180g || zM85180g2) && !(zM85180g && zM85180g2 && this.f76980d.equals(c24355hj.f76980d))) {
            return false;
        }
        boolean zM85181h = m85181h();
        boolean zM85181h2 = c24355hj.m85181h();
        if ((zM85181h || zM85181h2) && !(zM85181h && zM85181h2 && this.f76981e.equals(c24355hj.f76981e))) {
            return false;
        }
        boolean zM85182i = m85182i();
        boolean zM85182i2 = c24355hj.m85182i();
        if ((zM85182i || zM85182i2) && !(zM85182i && zM85182i2 && this.f76982f.equals(c24355hj.f76982f))) {
            return false;
        }
        boolean zM85183j = m85183j();
        boolean zM85183j2 = c24355hj.m85183j();
        if ((zM85183j || zM85183j2) && !(zM85183j && zM85183j2 && this.f76975a.equals(c24355hj.f76975a))) {
            return false;
        }
        boolean zM85184k = m85184k();
        boolean zM85184k2 = c24355hj.m85184k();
        if (zM85184k || zM85184k2) {
            return zM85184k && zM85184k2 && this.f76983g.equals(c24355hj.f76983g);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24355hj m85162b(long j) {
        this.f76977b = j;
        m85165b(true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C24355hj m85163b(String str) {
        this.f76978b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m85164b() {
        return this.f76979c;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m85157a();
        abstractC24401jb.mo85809a(f76961a);
        if (this.f76973a != null && m85160a()) {
            abstractC24401jb.mo85806a(f76960a);
            abstractC24401jb.mo85810a(this.f76973a);
            abstractC24401jb.mo85815b();
        }
        if (this.f76978b != null && m85166b()) {
            abstractC24401jb.mo85806a(f76962b);
            abstractC24401jb.mo85810a(this.f76978b);
            abstractC24401jb.mo85815b();
        }
        if (this.f76979c != null && m85170c()) {
            abstractC24401jb.mo85806a(f76963c);
            abstractC24401jb.mo85810a(this.f76979c);
            abstractC24401jb.mo85815b();
        }
        if (m85173d()) {
            abstractC24401jb.mo85806a(f76964d);
            abstractC24401jb.mo85805a(this.f76972a);
            abstractC24401jb.mo85815b();
        }
        if (m85176e()) {
            abstractC24401jb.mo85806a(f76965e);
            abstractC24401jb.mo85805a(this.f76977b);
            abstractC24401jb.mo85815b();
        }
        if (m85178f()) {
            abstractC24401jb.mo85806a(f76966f);
            abstractC24401jb.mo85813a(this.f76976a);
            abstractC24401jb.mo85815b();
        }
        if (this.f76980d != null && m85180g()) {
            abstractC24401jb.mo85806a(f76967g);
            abstractC24401jb.mo85810a(this.f76980d);
            abstractC24401jb.mo85815b();
        }
        if (this.f76981e != null && m85181h()) {
            abstractC24401jb.mo85806a(f76968h);
            abstractC24401jb.mo85810a(this.f76981e);
            abstractC24401jb.mo85815b();
        }
        if (this.f76982f != null && m85182i()) {
            abstractC24401jb.mo85806a(f76969i);
            abstractC24401jb.mo85810a(this.f76982f);
            abstractC24401jb.mo85815b();
        }
        if (this.f76975a != null && m85183j()) {
            abstractC24401jb.mo85806a(f76970j);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f76975a.size()));
            for (Map.Entry<String, String> entry : this.f76975a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (this.f76983g != null && m85184k()) {
            abstractC24401jb.mo85806a(f76971k);
            abstractC24401jb.mo85810a(this.f76983g);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85165b(boolean z) {
        this.f76974a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85166b() {
        return this.f76978b != null;
    }

    /* JADX INFO: renamed from: c */
    public C24355hj m85167c(String str) {
        this.f76979c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m85168c() {
        return this.f76981e;
    }

    /* JADX INFO: renamed from: c */
    public void m85169c(boolean z) {
        this.f76974a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85170c() {
        return this.f76979c != null;
    }

    /* JADX INFO: renamed from: d */
    public C24355hj m85171d(String str) {
        this.f76980d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m85172d() {
        return this.f76982f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85173d() {
        return this.f76974a.get(0);
    }

    /* JADX INFO: renamed from: e */
    public C24355hj m85174e(String str) {
        this.f76981e = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public String m85175e() {
        return this.f76983g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85176e() {
        return this.f76974a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24355hj)) {
            return m85161a((C24355hj) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C24355hj m85177f(String str) {
        this.f76982f = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85178f() {
        return this.f76974a.get(2);
    }

    /* JADX INFO: renamed from: g */
    public C24355hj m85179g(String str) {
        this.f76983g = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85180g() {
        return this.f76980d != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85181h() {
        return this.f76981e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85182i() {
        return this.f76982f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85183j() {
        return this.f76975a != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85184k() {
        return this.f76983g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ClientUploadDataItem(");
        boolean z2 = false;
        if (m85160a()) {
            sb.append("channel:");
            String str = this.f76973a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m85166b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("data:");
            String str2 = this.f76978b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        }
        if (m85170c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("name:");
            String str3 = this.f76979c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        }
        if (m85173d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("counter:");
            sb.append(this.f76972a);
            z = false;
        }
        if (m85176e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("timestamp:");
            sb.append(this.f76977b);
            z = false;
        }
        if (m85178f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("fromSdk:");
            sb.append(this.f76976a);
            z = false;
        }
        if (m85180g()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("category:");
            String str4 = this.f76980d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        }
        if (m85181h()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("sourcePackage:");
            String str5 = this.f76981e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
            z = false;
        }
        if (m85182i()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("id:");
            String str6 = this.f76982f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
            z = false;
        }
        if (m85183j()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("extra:");
            Map<String, String> map = this.f76975a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        } else {
            z2 = z;
        }
        if (m85184k()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("pkgName:");
            String str7 = this.f76983g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
