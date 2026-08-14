package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.in */
/* JADX INFO: loaded from: classes8.dex */
public class C24386in implements InterfaceC24389iq<C24386in, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public C24366hu f77703a;

    /* JADX INFO: renamed from: a */
    public String f77704a;

    /* JADX INFO: renamed from: a */
    public List<String> f77705a;

    /* JADX INFO: renamed from: b */
    public String f77706b;

    /* JADX INFO: renamed from: c */
    public String f77707c;

    /* JADX INFO: renamed from: d */
    public String f77708d;

    /* JADX INFO: renamed from: e */
    public String f77709e;

    /* JADX INFO: renamed from: f */
    public String f77710f;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77695a = new C24406jg("XmPushActionUnSubscription");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77694a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77696b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77697c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77698d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77699e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77700f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77701g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77702h = new C24397iy("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24386in c24386in) {
        int iM85773a;
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85770a;
        int iM85771a6;
        if (!getClass().equals(c24386in.getClass())) {
            return getClass().getName().compareTo(c24386in.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85735a()).compareTo(Boolean.valueOf(c24386in.m85735a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85735a() && (iM85771a6 = C24390ir.m85771a(this.f77704a, c24386in.f77704a)) != 0) {
            return iM85771a6;
        }
        int iCompareTo2 = Boolean.valueOf(m85738b()).compareTo(Boolean.valueOf(c24386in.m85738b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85738b() && (iM85770a = C24390ir.m85770a(this.f77703a, c24386in.f77703a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85740c()).compareTo(Boolean.valueOf(c24386in.m85740c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85740c() && (iM85771a5 = C24390ir.m85771a(this.f77706b, c24386in.f77706b)) != 0) {
            return iM85771a5;
        }
        int iCompareTo4 = Boolean.valueOf(m85742d()).compareTo(Boolean.valueOf(c24386in.m85742d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85742d() && (iM85771a4 = C24390ir.m85771a(this.f77707c, c24386in.f77707c)) != 0) {
            return iM85771a4;
        }
        int iCompareTo5 = Boolean.valueOf(m85744e()).compareTo(Boolean.valueOf(c24386in.m85744e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85744e() && (iM85771a3 = C24390ir.m85771a(this.f77708d, c24386in.f77708d)) != 0) {
            return iM85771a3;
        }
        int iCompareTo6 = Boolean.valueOf(m85745f()).compareTo(Boolean.valueOf(c24386in.m85745f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85745f() && (iM85771a2 = C24390ir.m85771a(this.f77709e, c24386in.f77709e)) != 0) {
            return iM85771a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85746g()).compareTo(Boolean.valueOf(c24386in.m85746g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85746g() && (iM85771a = C24390ir.m85771a(this.f77710f, c24386in.f77710f)) != 0) {
            return iM85771a;
        }
        int iCompareTo8 = Boolean.valueOf(m85747h()).compareTo(Boolean.valueOf(c24386in.m85747h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m85747h() || (iM85773a = C24390ir.m85773a(this.f77705a, c24386in.f77705a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public C24386in m85733a(String str) {
        this.f77706b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85734a() throws C24402jc {
        if (this.f77706b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77707c == null) {
            throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f77708d != null) {
            return;
        }
        throw new C24402jc("Required field 'topic' was not present! Struct: " + toString());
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
                m85734a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77704a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77703a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77706b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77707c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77708d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77709e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77710f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 15) {
                        C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                        this.f77705a = new ArrayList(c24398izMo85794a.f77757a);
                        for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                            this.f77705a.add(abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85824i();
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85735a() {
        return this.f77704a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85736a(C24386in c24386in) {
        if (c24386in == null) {
            return false;
        }
        boolean zM85735a = m85735a();
        boolean zM85735a2 = c24386in.m85735a();
        if ((zM85735a || zM85735a2) && !(zM85735a && zM85735a2 && this.f77704a.equals(c24386in.f77704a))) {
            return false;
        }
        boolean zM85738b = m85738b();
        boolean zM85738b2 = c24386in.m85738b();
        if ((zM85738b || zM85738b2) && !(zM85738b && zM85738b2 && this.f77703a.m85309a(c24386in.f77703a))) {
            return false;
        }
        boolean zM85740c = m85740c();
        boolean zM85740c2 = c24386in.m85740c();
        if ((zM85740c || zM85740c2) && !(zM85740c && zM85740c2 && this.f77706b.equals(c24386in.f77706b))) {
            return false;
        }
        boolean zM85742d = m85742d();
        boolean zM85742d2 = c24386in.m85742d();
        if ((zM85742d || zM85742d2) && !(zM85742d && zM85742d2 && this.f77707c.equals(c24386in.f77707c))) {
            return false;
        }
        boolean zM85744e = m85744e();
        boolean zM85744e2 = c24386in.m85744e();
        if ((zM85744e || zM85744e2) && !(zM85744e && zM85744e2 && this.f77708d.equals(c24386in.f77708d))) {
            return false;
        }
        boolean zM85745f = m85745f();
        boolean zM85745f2 = c24386in.m85745f();
        if ((zM85745f || zM85745f2) && !(zM85745f && zM85745f2 && this.f77709e.equals(c24386in.f77709e))) {
            return false;
        }
        boolean zM85746g = m85746g();
        boolean zM85746g2 = c24386in.m85746g();
        if ((zM85746g || zM85746g2) && !(zM85746g && zM85746g2 && this.f77710f.equals(c24386in.f77710f))) {
            return false;
        }
        boolean zM85747h = m85747h();
        boolean zM85747h2 = c24386in.m85747h();
        if (zM85747h || zM85747h2) {
            return zM85747h && zM85747h2 && this.f77705a.equals(c24386in.f77705a);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24386in m85737b(String str) {
        this.f77707c = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85734a();
        abstractC24401jb.mo85809a(f77695a);
        if (this.f77704a != null && m85735a()) {
            abstractC24401jb.mo85806a(f77694a);
            abstractC24401jb.mo85810a(this.f77704a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77703a != null && m85738b()) {
            abstractC24401jb.mo85806a(f77696b);
            this.f77703a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77706b != null) {
            abstractC24401jb.mo85806a(f77697c);
            abstractC24401jb.mo85810a(this.f77706b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77707c != null) {
            abstractC24401jb.mo85806a(f77698d);
            abstractC24401jb.mo85810a(this.f77707c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77708d != null) {
            abstractC24401jb.mo85806a(f77699e);
            abstractC24401jb.mo85810a(this.f77708d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77709e != null && m85745f()) {
            abstractC24401jb.mo85806a(f77700f);
            abstractC24401jb.mo85810a(this.f77709e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77710f != null && m85746g()) {
            abstractC24401jb.mo85806a(f77701g);
            abstractC24401jb.mo85810a(this.f77710f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77705a != null && m85747h()) {
            abstractC24401jb.mo85806a(f77702h);
            abstractC24401jb.mo85807a(new C24398iz((byte) 11, this.f77705a.size()));
            Iterator<String> it = this.f77705a.iterator();
            while (it.hasNext()) {
                abstractC24401jb.mo85810a(it.next());
            }
            abstractC24401jb.mo85820e();
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85738b() {
        return this.f77703a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24386in m85739c(String str) {
        this.f77708d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85740c() {
        return this.f77706b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24386in m85741d(String str) {
        this.f77709e = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85742d() {
        return this.f77707c != null;
    }

    /* JADX INFO: renamed from: e */
    public C24386in m85743e(String str) {
        this.f77710f = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85744e() {
        return this.f77708d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24386in)) {
            return m85736a((C24386in) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85745f() {
        return this.f77709e != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85746g() {
        return this.f77710f != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85747h() {
        return this.f77705a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        if (m85735a()) {
            sb.append("debug:");
            String str4 = this.f77704a;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85738b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77706b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77707c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            sb.append(", ");
            sb.append("topic:");
            str3 = this.f77708d;
            if (str3 != null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            if (m85745f()) {
                sb.append(", ");
                sb.append("packageName:");
                String str5 = this.f77709e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85746g()) {
                sb.append(", ");
                sb.append("category:");
                String str6 = this.f77710f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85747h()) {
                sb.append(", ");
                sb.append("aliases:");
                List<String> list = this.f77705a;
                if (list == null) {
                    sb.append("null");
                } else {
                    sb.append(list);
                }
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77703a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77706b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77707c;
        if (str2 != null) {
        }
        sb.append(", ");
        sb.append("topic:");
        str3 = this.f77708d;
        if (str3 != null) {
        }
        if (m85745f()) {
        }
        if (m85746g()) {
        }
        if (m85747h()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
