package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.ij */
/* JADX INFO: loaded from: classes8.dex */
public class C24382ij implements InterfaceC24389iq<C24382ij, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public C24366hu f77620a;

    /* JADX INFO: renamed from: a */
    public String f77621a;

    /* JADX INFO: renamed from: a */
    public List<String> f77622a;

    /* JADX INFO: renamed from: b */
    public String f77623b;

    /* JADX INFO: renamed from: c */
    public String f77624c;

    /* JADX INFO: renamed from: d */
    public String f77625d;

    /* JADX INFO: renamed from: e */
    public String f77626e;

    /* JADX INFO: renamed from: f */
    public String f77627f;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77612a = new C24406jg("XmPushActionSubscription");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77611a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77613b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77614c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77615d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77616e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77617f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77618g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77619h = new C24397iy("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24382ij c24382ij) {
        int iM85773a;
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85770a;
        int iM85771a6;
        if (!getClass().equals(c24382ij.getClass())) {
            return getClass().getName().compareTo(c24382ij.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85665a()).compareTo(Boolean.valueOf(c24382ij.m85665a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85665a() && (iM85771a6 = C24390ir.m85771a(this.f77621a, c24382ij.f77621a)) != 0) {
            return iM85771a6;
        }
        int iCompareTo2 = Boolean.valueOf(m85668b()).compareTo(Boolean.valueOf(c24382ij.m85668b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85668b() && (iM85770a = C24390ir.m85770a(this.f77620a, c24382ij.f77620a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85670c()).compareTo(Boolean.valueOf(c24382ij.m85670c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85670c() && (iM85771a5 = C24390ir.m85771a(this.f77623b, c24382ij.f77623b)) != 0) {
            return iM85771a5;
        }
        int iCompareTo4 = Boolean.valueOf(m85672d()).compareTo(Boolean.valueOf(c24382ij.m85672d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85672d() && (iM85771a4 = C24390ir.m85771a(this.f77624c, c24382ij.f77624c)) != 0) {
            return iM85771a4;
        }
        int iCompareTo5 = Boolean.valueOf(m85674e()).compareTo(Boolean.valueOf(c24382ij.m85674e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85674e() && (iM85771a3 = C24390ir.m85771a(this.f77625d, c24382ij.f77625d)) != 0) {
            return iM85771a3;
        }
        int iCompareTo6 = Boolean.valueOf(m85675f()).compareTo(Boolean.valueOf(c24382ij.m85675f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85675f() && (iM85771a2 = C24390ir.m85771a(this.f77626e, c24382ij.f77626e)) != 0) {
            return iM85771a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85676g()).compareTo(Boolean.valueOf(c24382ij.m85676g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85676g() && (iM85771a = C24390ir.m85771a(this.f77627f, c24382ij.f77627f)) != 0) {
            return iM85771a;
        }
        int iCompareTo8 = Boolean.valueOf(m85677h()).compareTo(Boolean.valueOf(c24382ij.m85677h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m85677h() || (iM85773a = C24390ir.m85773a(this.f77622a, c24382ij.f77622a)) == 0) {
            return 0;
        }
        return iM85773a;
    }

    /* JADX INFO: renamed from: a */
    public C24382ij m85663a(String str) {
        this.f77623b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85664a() throws C24402jc {
        if (this.f77623b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77624c == null) {
            throw new C24402jc("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f77625d != null) {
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
                m85664a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77621a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77620a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77623b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77624c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77625d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77626e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77627f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 15) {
                        C24398iz c24398izMo85794a = abstractC24401jb.mo85794a();
                        this.f77622a = new ArrayList(c24398izMo85794a.f77757a);
                        for (int i = 0; i < c24398izMo85794a.f77757a; i++) {
                            this.f77622a.add(abstractC24401jb.mo85798a());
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
    public boolean m85665a() {
        return this.f77621a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85666a(C24382ij c24382ij) {
        if (c24382ij == null) {
            return false;
        }
        boolean zM85665a = m85665a();
        boolean zM85665a2 = c24382ij.m85665a();
        if ((zM85665a || zM85665a2) && !(zM85665a && zM85665a2 && this.f77621a.equals(c24382ij.f77621a))) {
            return false;
        }
        boolean zM85668b = m85668b();
        boolean zM85668b2 = c24382ij.m85668b();
        if ((zM85668b || zM85668b2) && !(zM85668b && zM85668b2 && this.f77620a.m85309a(c24382ij.f77620a))) {
            return false;
        }
        boolean zM85670c = m85670c();
        boolean zM85670c2 = c24382ij.m85670c();
        if ((zM85670c || zM85670c2) && !(zM85670c && zM85670c2 && this.f77623b.equals(c24382ij.f77623b))) {
            return false;
        }
        boolean zM85672d = m85672d();
        boolean zM85672d2 = c24382ij.m85672d();
        if ((zM85672d || zM85672d2) && !(zM85672d && zM85672d2 && this.f77624c.equals(c24382ij.f77624c))) {
            return false;
        }
        boolean zM85674e = m85674e();
        boolean zM85674e2 = c24382ij.m85674e();
        if ((zM85674e || zM85674e2) && !(zM85674e && zM85674e2 && this.f77625d.equals(c24382ij.f77625d))) {
            return false;
        }
        boolean zM85675f = m85675f();
        boolean zM85675f2 = c24382ij.m85675f();
        if ((zM85675f || zM85675f2) && !(zM85675f && zM85675f2 && this.f77626e.equals(c24382ij.f77626e))) {
            return false;
        }
        boolean zM85676g = m85676g();
        boolean zM85676g2 = c24382ij.m85676g();
        if ((zM85676g || zM85676g2) && !(zM85676g && zM85676g2 && this.f77627f.equals(c24382ij.f77627f))) {
            return false;
        }
        boolean zM85677h = m85677h();
        boolean zM85677h2 = c24382ij.m85677h();
        if (zM85677h || zM85677h2) {
            return zM85677h && zM85677h2 && this.f77622a.equals(c24382ij.f77622a);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24382ij m85667b(String str) {
        this.f77624c = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85664a();
        abstractC24401jb.mo85809a(f77612a);
        if (this.f77621a != null && m85665a()) {
            abstractC24401jb.mo85806a(f77611a);
            abstractC24401jb.mo85810a(this.f77621a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77620a != null && m85668b()) {
            abstractC24401jb.mo85806a(f77613b);
            this.f77620a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77623b != null) {
            abstractC24401jb.mo85806a(f77614c);
            abstractC24401jb.mo85810a(this.f77623b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77624c != null) {
            abstractC24401jb.mo85806a(f77615d);
            abstractC24401jb.mo85810a(this.f77624c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77625d != null) {
            abstractC24401jb.mo85806a(f77616e);
            abstractC24401jb.mo85810a(this.f77625d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77626e != null && m85675f()) {
            abstractC24401jb.mo85806a(f77617f);
            abstractC24401jb.mo85810a(this.f77626e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77627f != null && m85676g()) {
            abstractC24401jb.mo85806a(f77618g);
            abstractC24401jb.mo85810a(this.f77627f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77622a != null && m85677h()) {
            abstractC24401jb.mo85806a(f77619h);
            abstractC24401jb.mo85807a(new C24398iz((byte) 11, this.f77622a.size()));
            Iterator<String> it = this.f77622a.iterator();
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
    public boolean m85668b() {
        return this.f77620a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24382ij m85669c(String str) {
        this.f77625d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85670c() {
        return this.f77623b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24382ij m85671d(String str) {
        this.f77626e = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85672d() {
        return this.f77624c != null;
    }

    /* JADX INFO: renamed from: e */
    public C24382ij m85673e(String str) {
        this.f77627f = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85674e() {
        return this.f77625d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24382ij)) {
            return m85666a((C24382ij) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85675f() {
        return this.f77626e != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85676g() {
        return this.f77627f != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85677h() {
        return this.f77622a != null;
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
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        if (m85665a()) {
            sb.append("debug:");
            String str4 = this.f77621a;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85668b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77623b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77624c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            sb.append(", ");
            sb.append("topic:");
            str3 = this.f77625d;
            if (str3 != null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            if (m85675f()) {
                sb.append(", ");
                sb.append("packageName:");
                String str5 = this.f77626e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85676g()) {
                sb.append(", ");
                sb.append("category:");
                String str6 = this.f77627f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85677h()) {
                sb.append(", ");
                sb.append("aliases:");
                List<String> list = this.f77622a;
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
        C24366hu c24366hu = this.f77620a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77623b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77624c;
        if (str2 != null) {
        }
        sb.append(", ");
        sb.append("topic:");
        str3 = this.f77625d;
        if (str3 != null) {
        }
        if (m85675f()) {
        }
        if (m85676g()) {
        }
        if (m85677h()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
