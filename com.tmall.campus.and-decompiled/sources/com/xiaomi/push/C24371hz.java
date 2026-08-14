package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.hz */
/* JADX INFO: loaded from: classes8.dex */
public class C24371hz implements InterfaceC24389iq<C24371hz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77373a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77374a;

    /* JADX INFO: renamed from: a */
    public String f77375a;

    /* JADX INFO: renamed from: a */
    public List<String> f77377a;

    /* JADX INFO: renamed from: b */
    public String f77379b;

    /* JADX INFO: renamed from: c */
    public String f77381c;

    /* JADX INFO: renamed from: d */
    public String f77382d;

    /* JADX INFO: renamed from: e */
    public String f77383e;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77363a = new C24406jg("XmPushActionCommand");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77362a = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77364b = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77365c = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77366d = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77367e = new C24397iy("", (byte) 15, 6);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77368f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77369g = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77370h = new C24397iy("", (byte) 2, 10);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77371i = new C24397iy("", (byte) 2, 11);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77372j = new C24397iy("", (byte) 10, 12);

    /* JADX INFO: renamed from: a */
    private BitSet f77376a = new BitSet(3);

    /* JADX INFO: renamed from: a */
    public boolean f77378a = false;

    /* JADX INFO: renamed from: b */
    public boolean f77380b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24371hz c24371hz) {
        int iM85769a;
        int iM85777a;
        int iM85777a2;
        int iM85771a;
        int iM85771a2;
        int iM85773a;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85770a;
        if (!getClass().equals(c24371hz.getClass())) {
            return getClass().getName().compareTo(c24371hz.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85395a()).compareTo(Boolean.valueOf(c24371hz.m85395a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85395a() && (iM85770a = C24390ir.m85770a(this.f77374a, c24371hz.f77374a)) != 0) {
            return iM85770a;
        }
        int iCompareTo2 = Boolean.valueOf(m85399b()).compareTo(Boolean.valueOf(c24371hz.m85399b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85399b() && (iM85771a5 = C24390ir.m85771a(this.f77375a, c24371hz.f77375a)) != 0) {
            return iM85771a5;
        }
        int iCompareTo3 = Boolean.valueOf(m85402c()).compareTo(Boolean.valueOf(c24371hz.m85402c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85402c() && (iM85771a4 = C24390ir.m85771a(this.f77379b, c24371hz.f77379b)) != 0) {
            return iM85771a4;
        }
        int iCompareTo4 = Boolean.valueOf(m85404d()).compareTo(Boolean.valueOf(c24371hz.m85404d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85404d() && (iM85771a3 = C24390ir.m85771a(this.f77381c, c24371hz.f77381c)) != 0) {
            return iM85771a3;
        }
        int iCompareTo5 = Boolean.valueOf(m85406e()).compareTo(Boolean.valueOf(c24371hz.m85406e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85406e() && (iM85773a = C24390ir.m85773a(this.f77377a, c24371hz.f77377a)) != 0) {
            return iM85773a;
        }
        int iCompareTo6 = Boolean.valueOf(m85407f()).compareTo(Boolean.valueOf(c24371hz.m85407f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85407f() && (iM85771a2 = C24390ir.m85771a(this.f77382d, c24371hz.f77382d)) != 0) {
            return iM85771a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85408g()).compareTo(Boolean.valueOf(c24371hz.m85408g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85408g() && (iM85771a = C24390ir.m85771a(this.f77383e, c24371hz.f77383e)) != 0) {
            return iM85771a;
        }
        int iCompareTo8 = Boolean.valueOf(m85409h()).compareTo(Boolean.valueOf(c24371hz.m85409h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85409h() && (iM85777a2 = C24390ir.m85777a(this.f77378a, c24371hz.f77378a)) != 0) {
            return iM85777a2;
        }
        int iCompareTo9 = Boolean.valueOf(m85410i()).compareTo(Boolean.valueOf(c24371hz.m85410i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85410i() && (iM85777a = C24390ir.m85777a(this.f77380b, c24371hz.f77380b)) != 0) {
            return iM85777a;
        }
        int iCompareTo10 = Boolean.valueOf(m85411j()).compareTo(Boolean.valueOf(c24371hz.m85411j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m85411j() || (iM85769a = C24390ir.m85769a(this.f77373a, c24371hz.f77373a)) == 0) {
            return 0;
        }
        return iM85769a;
    }

    /* JADX INFO: renamed from: a */
    public C24371hz m85389a(String str) {
        this.f77375a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24371hz m85390a(List<String> list) {
        this.f77377a = list;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85391a() {
        return this.f77381c;
    }

    /* JADX INFO: renamed from: a */
    public void m85392a() throws C24402jc {
        if (this.f77375a == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77379b == null) {
            throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f77381c != null) {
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
                m85392a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77374a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77375a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77379b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77381c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 15) {
                        C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                        this.f77377a = new ArrayList(c24398izMo85794a.f77757a);
                        for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                            this.f77377a.add(abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85824i();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77382d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77383e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 2) {
                        this.f77378a = abstractC24401jb.mo85814a();
                        m85394a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 2) {
                        this.f77380b = abstractC24401jb.mo85814a();
                        m85398b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 10) {
                        this.f77373a = abstractC24401jb.mo85792a();
                        m85401c(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85393a(String str) {
        if (this.f77377a == null) {
            this.f77377a = new ArrayList();
        }
        this.f77377a.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m85394a(boolean z) {
        this.f77376a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85395a() {
        return this.f77374a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85396a(C24371hz c24371hz) {
        if (c24371hz == null) {
            return false;
        }
        boolean zM85395a = m85395a();
        boolean zM85395a2 = c24371hz.m85395a();
        if ((zM85395a || zM85395a2) && !(zM85395a && zM85395a2 && this.f77374a.m85309a(c24371hz.f77374a))) {
            return false;
        }
        boolean zM85399b = m85399b();
        boolean zM85399b2 = c24371hz.m85399b();
        if ((zM85399b || zM85399b2) && !(zM85399b && zM85399b2 && this.f77375a.equals(c24371hz.f77375a))) {
            return false;
        }
        boolean zM85402c = m85402c();
        boolean zM85402c2 = c24371hz.m85402c();
        if ((zM85402c || zM85402c2) && !(zM85402c && zM85402c2 && this.f77379b.equals(c24371hz.f77379b))) {
            return false;
        }
        boolean zM85404d = m85404d();
        boolean zM85404d2 = c24371hz.m85404d();
        if ((zM85404d || zM85404d2) && !(zM85404d && zM85404d2 && this.f77381c.equals(c24371hz.f77381c))) {
            return false;
        }
        boolean zM85406e = m85406e();
        boolean zM85406e2 = c24371hz.m85406e();
        if ((zM85406e || zM85406e2) && !(zM85406e && zM85406e2 && this.f77377a.equals(c24371hz.f77377a))) {
            return false;
        }
        boolean zM85407f = m85407f();
        boolean zM85407f2 = c24371hz.m85407f();
        if ((zM85407f || zM85407f2) && !(zM85407f && zM85407f2 && this.f77382d.equals(c24371hz.f77382d))) {
            return false;
        }
        boolean zM85408g = m85408g();
        boolean zM85408g2 = c24371hz.m85408g();
        if ((zM85408g || zM85408g2) && !(zM85408g && zM85408g2 && this.f77383e.equals(c24371hz.f77383e))) {
            return false;
        }
        boolean zM85409h = m85409h();
        boolean zM85409h2 = c24371hz.m85409h();
        if ((zM85409h || zM85409h2) && !(zM85409h && zM85409h2 && this.f77378a == c24371hz.f77378a)) {
            return false;
        }
        boolean zM85410i = m85410i();
        boolean zM85410i2 = c24371hz.m85410i();
        if ((zM85410i || zM85410i2) && !(zM85410i && zM85410i2 && this.f77380b == c24371hz.f77380b)) {
            return false;
        }
        boolean zM85411j = m85411j();
        boolean zM85411j2 = c24371hz.m85411j();
        if (zM85411j || zM85411j2) {
            return zM85411j && zM85411j2 && this.f77373a == c24371hz.f77373a;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24371hz m85397b(String str) {
        this.f77379b = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85392a();
        abstractC24401jb.mo85809a(f77363a);
        if (this.f77374a != null && m85395a()) {
            abstractC24401jb.mo85806a(f77362a);
            this.f77374a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77375a != null) {
            abstractC24401jb.mo85806a(f77364b);
            abstractC24401jb.mo85810a(this.f77375a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77379b != null) {
            abstractC24401jb.mo85806a(f77365c);
            abstractC24401jb.mo85810a(this.f77379b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77381c != null) {
            abstractC24401jb.mo85806a(f77366d);
            abstractC24401jb.mo85810a(this.f77381c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77377a != null && m85406e()) {
            abstractC24401jb.mo85806a(f77367e);
            abstractC24401jb.mo85807a(new C24398iz((byte) 11, this.f77377a.size()));
            Iterator<String> it = this.f77377a.iterator();
            while (it.hasNext()) {
                abstractC24401jb.mo85810a(it.next());
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        if (this.f77382d != null && m85407f()) {
            abstractC24401jb.mo85806a(f77368f);
            abstractC24401jb.mo85810a(this.f77382d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77383e != null && m85408g()) {
            abstractC24401jb.mo85806a(f77369g);
            abstractC24401jb.mo85810a(this.f77383e);
            abstractC24401jb.mo85815b();
        }
        if (m85409h()) {
            abstractC24401jb.mo85806a(f77370h);
            abstractC24401jb.mo85813a(this.f77378a);
            abstractC24401jb.mo85815b();
        }
        if (m85410i()) {
            abstractC24401jb.mo85806a(f77371i);
            abstractC24401jb.mo85813a(this.f77380b);
            abstractC24401jb.mo85815b();
        }
        if (m85411j()) {
            abstractC24401jb.mo85806a(f77372j);
            abstractC24401jb.mo85805a(this.f77373a);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85398b(boolean z) {
        this.f77376a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85399b() {
        return this.f77375a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24371hz m85400c(String str) {
        this.f77381c = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m85401c(boolean z) {
        this.f77376a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85402c() {
        return this.f77379b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24371hz m85403d(String str) {
        this.f77382d = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85404d() {
        return this.f77381c != null;
    }

    /* JADX INFO: renamed from: e */
    public C24371hz m85405e(String str) {
        this.f77383e = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85406e() {
        return this.f77377a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24371hz)) {
            return m85396a((C24371hz) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85407f() {
        return this.f77382d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85408g() {
        return this.f77383e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85409h() {
        return this.f77376a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85410i() {
        return this.f77376a.get(1);
    }

    /* JADX INFO: renamed from: j */
    public boolean m85411j() {
        return this.f77376a.get(2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m85395a()) {
            sb.append("target:");
            C24366hu c24366hu = this.f77374a;
            if (c24366hu == null) {
                sb.append("null");
            } else {
                sb.append(c24366hu);
            }
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f77375a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f77379b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f77381c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m85406e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f77377a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m85407f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f77382d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m85408g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f77383e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (m85409h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f77378a);
        }
        if (m85410i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f77380b);
        }
        if (m85411j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f77373a);
        }
        sb.append(")");
        return sb.toString();
    }
}
