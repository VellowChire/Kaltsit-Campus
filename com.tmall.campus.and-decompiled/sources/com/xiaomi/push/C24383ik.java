package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.ik */
/* JADX INFO: loaded from: classes8.dex */
public class C24383ik implements InterfaceC24389iq<C24383ik, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77638a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77639a;

    /* JADX INFO: renamed from: a */
    public String f77640a;

    /* JADX INFO: renamed from: a */
    private BitSet f77641a = new BitSet(1);

    /* JADX INFO: renamed from: b */
    public String f77642b;

    /* JADX INFO: renamed from: c */
    public String f77643c;

    /* JADX INFO: renamed from: d */
    public String f77644d;

    /* JADX INFO: renamed from: e */
    public String f77645e;

    /* JADX INFO: renamed from: f */
    public String f77646f;

    /* JADX INFO: renamed from: g */
    public String f77647g;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77629a = new C24406jg("XmPushActionSubscriptionResult");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77628a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77630b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77631c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77632d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77633e = new C24397iy("", (byte) 10, 6);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77634f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77635g = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77636h = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77637i = new C24397iy("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24383ik c24383ik) {
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85769a;
        int iM85771a5;
        int iM85771a6;
        int iM85770a;
        int iM85771a7;
        if (!getClass().equals(c24383ik.getClass())) {
            return getClass().getName().compareTo(c24383ik.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85682a()).compareTo(Boolean.valueOf(c24383ik.m85682a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85682a() && (iM85771a7 = C24390ir.m85771a(this.f77640a, c24383ik.f77640a)) != 0) {
            return iM85771a7;
        }
        int iCompareTo2 = Boolean.valueOf(m85685b()).compareTo(Boolean.valueOf(c24383ik.m85685b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85685b() && (iM85770a = C24390ir.m85770a(this.f77639a, c24383ik.f77639a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85687c()).compareTo(Boolean.valueOf(c24383ik.m85687c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85687c() && (iM85771a6 = C24390ir.m85771a(this.f77642b, c24383ik.f77642b)) != 0) {
            return iM85771a6;
        }
        int iCompareTo4 = Boolean.valueOf(m85688d()).compareTo(Boolean.valueOf(c24383ik.m85688d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85688d() && (iM85771a5 = C24390ir.m85771a(this.f77643c, c24383ik.f77643c)) != 0) {
            return iM85771a5;
        }
        int iCompareTo5 = Boolean.valueOf(m85689e()).compareTo(Boolean.valueOf(c24383ik.m85689e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85689e() && (iM85769a = C24390ir.m85769a(this.f77638a, c24383ik.f77638a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85690f()).compareTo(Boolean.valueOf(c24383ik.m85690f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85690f() && (iM85771a4 = C24390ir.m85771a(this.f77644d, c24383ik.f77644d)) != 0) {
            return iM85771a4;
        }
        int iCompareTo7 = Boolean.valueOf(m85691g()).compareTo(Boolean.valueOf(c24383ik.m85691g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85691g() && (iM85771a3 = C24390ir.m85771a(this.f77645e, c24383ik.f77645e)) != 0) {
            return iM85771a3;
        }
        int iCompareTo8 = Boolean.valueOf(m85692h()).compareTo(Boolean.valueOf(c24383ik.m85692h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85692h() && (iM85771a2 = C24390ir.m85771a(this.f77646f, c24383ik.f77646f)) != 0) {
            return iM85771a2;
        }
        int iCompareTo9 = Boolean.valueOf(m85693i()).compareTo(Boolean.valueOf(c24383ik.m85693i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m85693i() || (iM85771a = C24390ir.m85771a(this.f77647g, c24383ik.f77647g)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public String m85679a() {
        return this.f77642b;
    }

    /* JADX INFO: renamed from: a */
    public void m85680a() throws C24402jc {
        if (this.f77642b != null) {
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
                m85680a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77640a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77639a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77642b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77643c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 10) {
                        this.f77638a = abstractC24401jb.mo85792a();
                        m85681a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77644d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77645e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77646f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77647g = abstractC24401jb.mo85798a();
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
    public void m85681a(boolean z) {
        this.f77641a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85682a() {
        return this.f77640a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85683a(C24383ik c24383ik) {
        if (c24383ik == null) {
            return false;
        }
        boolean zM85682a = m85682a();
        boolean zM85682a2 = c24383ik.m85682a();
        if ((zM85682a || zM85682a2) && !(zM85682a && zM85682a2 && this.f77640a.equals(c24383ik.f77640a))) {
            return false;
        }
        boolean zM85685b = m85685b();
        boolean zM85685b2 = c24383ik.m85685b();
        if ((zM85685b || zM85685b2) && !(zM85685b && zM85685b2 && this.f77639a.m85309a(c24383ik.f77639a))) {
            return false;
        }
        boolean zM85687c = m85687c();
        boolean zM85687c2 = c24383ik.m85687c();
        if ((zM85687c || zM85687c2) && !(zM85687c && zM85687c2 && this.f77642b.equals(c24383ik.f77642b))) {
            return false;
        }
        boolean zM85688d = m85688d();
        boolean zM85688d2 = c24383ik.m85688d();
        if ((zM85688d || zM85688d2) && !(zM85688d && zM85688d2 && this.f77643c.equals(c24383ik.f77643c))) {
            return false;
        }
        boolean zM85689e = m85689e();
        boolean zM85689e2 = c24383ik.m85689e();
        if ((zM85689e || zM85689e2) && !(zM85689e && zM85689e2 && this.f77638a == c24383ik.f77638a)) {
            return false;
        }
        boolean zM85690f = m85690f();
        boolean zM85690f2 = c24383ik.m85690f();
        if ((zM85690f || zM85690f2) && !(zM85690f && zM85690f2 && this.f77644d.equals(c24383ik.f77644d))) {
            return false;
        }
        boolean zM85691g = m85691g();
        boolean zM85691g2 = c24383ik.m85691g();
        if ((zM85691g || zM85691g2) && !(zM85691g && zM85691g2 && this.f77645e.equals(c24383ik.f77645e))) {
            return false;
        }
        boolean zM85692h = m85692h();
        boolean zM85692h2 = c24383ik.m85692h();
        if ((zM85692h || zM85692h2) && !(zM85692h && zM85692h2 && this.f77646f.equals(c24383ik.f77646f))) {
            return false;
        }
        boolean zM85693i = m85693i();
        boolean zM85693i2 = c24383ik.m85693i();
        if (zM85693i || zM85693i2) {
            return zM85693i && zM85693i2 && this.f77647g.equals(c24383ik.f77647g);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m85684b() {
        return this.f77645e;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85680a();
        abstractC24401jb.mo85809a(f77629a);
        if (this.f77640a != null && m85682a()) {
            abstractC24401jb.mo85806a(f77628a);
            abstractC24401jb.mo85810a(this.f77640a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77639a != null && m85685b()) {
            abstractC24401jb.mo85806a(f77630b);
            this.f77639a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77642b != null) {
            abstractC24401jb.mo85806a(f77631c);
            abstractC24401jb.mo85810a(this.f77642b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77643c != null && m85688d()) {
            abstractC24401jb.mo85806a(f77632d);
            abstractC24401jb.mo85810a(this.f77643c);
            abstractC24401jb.mo85815b();
        }
        if (m85689e()) {
            abstractC24401jb.mo85806a(f77633e);
            abstractC24401jb.mo85805a(this.f77638a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77644d != null && m85690f()) {
            abstractC24401jb.mo85806a(f77634f);
            abstractC24401jb.mo85810a(this.f77644d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77645e != null && m85691g()) {
            abstractC24401jb.mo85806a(f77635g);
            abstractC24401jb.mo85810a(this.f77645e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77646f != null && m85692h()) {
            abstractC24401jb.mo85806a(f77636h);
            abstractC24401jb.mo85810a(this.f77646f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77647g != null && m85693i()) {
            abstractC24401jb.mo85806a(f77637i);
            abstractC24401jb.mo85810a(this.f77647g);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85685b() {
        return this.f77639a != null;
    }

    /* JADX INFO: renamed from: c */
    public String m85686c() {
        return this.f77647g;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85687c() {
        return this.f77642b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85688d() {
        return this.f77643c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85689e() {
        return this.f77641a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24383ik)) {
            return m85683a((C24383ik) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85690f() {
        return this.f77644d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85691g() {
        return this.f77645e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85692h() {
        return this.f77646f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85693i() {
        return this.f77647g != null;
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
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        if (m85682a()) {
            sb.append("debug:");
            String str2 = this.f77640a;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85685b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77642b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            if (m85688d()) {
                sb.append(", ");
                sb.append("appId:");
                String str3 = this.f77643c;
                if (str3 == null) {
                    sb.append("null");
                } else {
                    sb.append(str3);
                }
            }
            if (m85689e()) {
                sb.append(", ");
                sb.append("errorCode:");
                sb.append(this.f77638a);
            }
            if (m85690f()) {
                sb.append(", ");
                sb.append("reason:");
                String str4 = this.f77644d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85691g()) {
                sb.append(", ");
                sb.append("topic:");
                String str5 = this.f77645e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85692h()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77646f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85693i()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77647g;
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
        C24366hu c24366hu = this.f77639a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77642b;
        if (str != null) {
        }
        if (m85688d()) {
        }
        if (m85689e()) {
        }
        if (m85690f()) {
        }
        if (m85691g()) {
        }
        if (m85692h()) {
        }
        if (m85693i()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
