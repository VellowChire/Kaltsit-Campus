package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.ia */
/* JADX INFO: loaded from: classes8.dex */
public class C24373ia implements InterfaceC24389iq<C24373ia, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77404a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77405a;

    /* JADX INFO: renamed from: a */
    public String f77406a;

    /* JADX INFO: renamed from: a */
    public List<String> f77408a;

    /* JADX INFO: renamed from: b */
    public String f77410b;

    /* JADX INFO: renamed from: c */
    public String f77411c;

    /* JADX INFO: renamed from: d */
    public String f77412d;

    /* JADX INFO: renamed from: e */
    public String f77413e;

    /* JADX INFO: renamed from: f */
    public String f77414f;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77394a = new C24406jg("XmPushActionCommandResult");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77393a = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77395b = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77396c = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77397d = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77398e = new C24397iy("", (byte) 10, 7);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77399f = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77400g = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77401h = new C24397iy("", (byte) 15, 10);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77402i = new C24397iy("", (byte) 11, 12);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77403j = new C24397iy("", (byte) 2, 13);

    /* JADX INFO: renamed from: a */
    private BitSet f77407a = new BitSet(2);

    /* JADX INFO: renamed from: a */
    public boolean f77409a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24373ia c24373ia) {
        int iM85777a;
        int iM85771a;
        int iM85773a;
        int iM85771a2;
        int iM85771a3;
        int iM85769a;
        int iM85771a4;
        int iM85771a5;
        int iM85771a6;
        int iM85770a;
        if (!getClass().equals(c24373ia.getClass())) {
            return getClass().getName().compareTo(c24373ia.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85456a()).compareTo(Boolean.valueOf(c24373ia.m85456a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85456a() && (iM85770a = C24390ir.m85770a(this.f77405a, c24373ia.f77405a)) != 0) {
            return iM85770a;
        }
        int iCompareTo2 = Boolean.valueOf(m85460b()).compareTo(Boolean.valueOf(c24373ia.m85460b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85460b() && (iM85771a6 = C24390ir.m85771a(this.f77406a, c24373ia.f77406a)) != 0) {
            return iM85771a6;
        }
        int iCompareTo3 = Boolean.valueOf(m85462c()).compareTo(Boolean.valueOf(c24373ia.m85462c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85462c() && (iM85771a5 = C24390ir.m85771a(this.f77410b, c24373ia.f77410b)) != 0) {
            return iM85771a5;
        }
        int iCompareTo4 = Boolean.valueOf(m85463d()).compareTo(Boolean.valueOf(c24373ia.m85463d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85463d() && (iM85771a4 = C24390ir.m85771a(this.f77411c, c24373ia.f77411c)) != 0) {
            return iM85771a4;
        }
        int iCompareTo5 = Boolean.valueOf(m85464e()).compareTo(Boolean.valueOf(c24373ia.m85464e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85464e() && (iM85769a = C24390ir.m85769a(this.f77404a, c24373ia.f77404a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85465f()).compareTo(Boolean.valueOf(c24373ia.m85465f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85465f() && (iM85771a3 = C24390ir.m85771a(this.f77412d, c24373ia.f77412d)) != 0) {
            return iM85771a3;
        }
        int iCompareTo7 = Boolean.valueOf(m85466g()).compareTo(Boolean.valueOf(c24373ia.m85466g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85466g() && (iM85771a2 = C24390ir.m85771a(this.f77413e, c24373ia.f77413e)) != 0) {
            return iM85771a2;
        }
        int iCompareTo8 = Boolean.valueOf(m85467h()).compareTo(Boolean.valueOf(c24373ia.m85467h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85467h() && (iM85773a = C24390ir.m85773a(this.f77408a, c24373ia.f77408a)) != 0) {
            return iM85773a;
        }
        int iCompareTo9 = Boolean.valueOf(m85468i()).compareTo(Boolean.valueOf(c24373ia.m85468i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85468i() && (iM85771a = C24390ir.m85771a(this.f77414f, c24373ia.f77414f)) != 0) {
            return iM85771a;
        }
        int iCompareTo10 = Boolean.valueOf(m85469j()).compareTo(Boolean.valueOf(c24373ia.m85469j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m85469j() || (iM85777a = C24390ir.m85777a(this.f77409a, c24373ia.f77409a)) == 0) {
            return 0;
        }
        return iM85777a;
    }

    /* JADX INFO: renamed from: a */
    public String m85452a() {
        return this.f77406a;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m85453a() {
        return this.f77408a;
    }

    /* JADX INFO: renamed from: a */
    public void m85454a() throws C24402jc {
        if (this.f77406a == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77410b == null) {
            throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f77411c != null) {
            return;
        }
        throw new C24402jc("Required field 'cmdName' was not present! Struct: " + toString());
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
                if (m85464e()) {
                    m85454a();
                    return;
                }
                throw new C24402jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77405a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77406a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77410b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77411c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 10) {
                        this.f77404a = abstractC24401jb.mo85792a();
                        m85455a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77412d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77413e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 15) {
                        C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                        this.f77408a = new ArrayList(c24398izMo85794a.f77757a);
                        for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                            this.f77408a.add(abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85824i();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 11) {
                        this.f77414f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 13:
                    if (b == 2) {
                        this.f77409a = abstractC24401jb.mo85814a();
                        m85459b(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85455a(boolean z) {
        this.f77407a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85456a() {
        return this.f77405a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85457a(C24373ia c24373ia) {
        if (c24373ia == null) {
            return false;
        }
        boolean zM85456a = m85456a();
        boolean zM85456a2 = c24373ia.m85456a();
        if ((zM85456a || zM85456a2) && !(zM85456a && zM85456a2 && this.f77405a.m85309a(c24373ia.f77405a))) {
            return false;
        }
        boolean zM85460b = m85460b();
        boolean zM85460b2 = c24373ia.m85460b();
        if ((zM85460b || zM85460b2) && !(zM85460b && zM85460b2 && this.f77406a.equals(c24373ia.f77406a))) {
            return false;
        }
        boolean zM85462c = m85462c();
        boolean zM85462c2 = c24373ia.m85462c();
        if ((zM85462c || zM85462c2) && !(zM85462c && zM85462c2 && this.f77410b.equals(c24373ia.f77410b))) {
            return false;
        }
        boolean zM85463d = m85463d();
        boolean zM85463d2 = c24373ia.m85463d();
        if (((zM85463d || zM85463d2) && !(zM85463d && zM85463d2 && this.f77411c.equals(c24373ia.f77411c))) || this.f77404a != c24373ia.f77404a) {
            return false;
        }
        boolean zM85465f = m85465f();
        boolean zM85465f2 = c24373ia.m85465f();
        if ((zM85465f || zM85465f2) && !(zM85465f && zM85465f2 && this.f77412d.equals(c24373ia.f77412d))) {
            return false;
        }
        boolean zM85466g = m85466g();
        boolean zM85466g2 = c24373ia.m85466g();
        if ((zM85466g || zM85466g2) && !(zM85466g && zM85466g2 && this.f77413e.equals(c24373ia.f77413e))) {
            return false;
        }
        boolean zM85467h = m85467h();
        boolean zM85467h2 = c24373ia.m85467h();
        if ((zM85467h || zM85467h2) && !(zM85467h && zM85467h2 && this.f77408a.equals(c24373ia.f77408a))) {
            return false;
        }
        boolean zM85468i = m85468i();
        boolean zM85468i2 = c24373ia.m85468i();
        if ((zM85468i || zM85468i2) && !(zM85468i && zM85468i2 && this.f77414f.equals(c24373ia.f77414f))) {
            return false;
        }
        boolean zM85469j = m85469j();
        boolean zM85469j2 = c24373ia.m85469j();
        if (zM85469j || zM85469j2) {
            return zM85469j && zM85469j2 && this.f77409a == c24373ia.f77409a;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m85458b() {
        return this.f77411c;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85454a();
        abstractC24401jb.mo85809a(f77394a);
        if (this.f77405a != null && m85456a()) {
            abstractC24401jb.mo85806a(f77393a);
            this.f77405a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77406a != null) {
            abstractC24401jb.mo85806a(f77395b);
            abstractC24401jb.mo85810a(this.f77406a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77410b != null) {
            abstractC24401jb.mo85806a(f77396c);
            abstractC24401jb.mo85810a(this.f77410b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77411c != null) {
            abstractC24401jb.mo85806a(f77397d);
            abstractC24401jb.mo85810a(this.f77411c);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77398e);
        abstractC24401jb.mo85805a(this.f77404a);
        abstractC24401jb.mo85815b();
        if (this.f77412d != null && m85465f()) {
            abstractC24401jb.mo85806a(f77399f);
            abstractC24401jb.mo85810a(this.f77412d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77413e != null && m85466g()) {
            abstractC24401jb.mo85806a(f77400g);
            abstractC24401jb.mo85810a(this.f77413e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77408a != null && m85467h()) {
            abstractC24401jb.mo85806a(f77401h);
            abstractC24401jb.mo85807a(new C24398iz((byte) 11, this.f77408a.size()));
            Iterator<String> it = this.f77408a.iterator();
            while (it.hasNext()) {
                abstractC24401jb.mo85810a(it.next());
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        if (this.f77414f != null && m85468i()) {
            abstractC24401jb.mo85806a(f77402i);
            abstractC24401jb.mo85810a(this.f77414f);
            abstractC24401jb.mo85815b();
        }
        if (m85469j()) {
            abstractC24401jb.mo85806a(f77403j);
            abstractC24401jb.mo85813a(this.f77409a);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85459b(boolean z) {
        this.f77407a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85460b() {
        return this.f77406a != null;
    }

    /* JADX INFO: renamed from: c */
    public String m85461c() {
        return this.f77414f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85462c() {
        return this.f77410b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85463d() {
        return this.f77411c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85464e() {
        return this.f77407a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24373ia)) {
            return m85457a((C24373ia) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85465f() {
        return this.f77412d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85466g() {
        return this.f77413e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85467h() {
        return this.f77408a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85468i() {
        return this.f77414f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85469j() {
        return this.f77407a.get(1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m85456a()) {
            sb.append("target:");
            C24366hu c24366hu = this.f77405a;
            if (c24366hu == null) {
                sb.append("null");
            } else {
                sb.append(c24366hu);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f77406a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f77410b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f77411c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f77404a);
        if (m85465f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f77412d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m85466g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f77413e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (m85467h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f77408a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m85468i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f77414f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (m85469j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f77409a);
        }
        sb.append(")");
        return sb.toString();
    }
}
