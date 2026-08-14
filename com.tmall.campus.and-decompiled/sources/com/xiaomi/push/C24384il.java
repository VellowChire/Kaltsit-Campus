package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.il */
/* JADX INFO: loaded from: classes8.dex */
public class C24384il implements InterfaceC24389iq<C24384il, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77661a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77662a;

    /* JADX INFO: renamed from: a */
    public String f77663a;

    /* JADX INFO: renamed from: a */
    private BitSet f77664a = new BitSet(2);

    /* JADX INFO: renamed from: a */
    public boolean f77665a = true;

    /* JADX INFO: renamed from: b */
    public String f77666b;

    /* JADX INFO: renamed from: c */
    public String f77667c;

    /* JADX INFO: renamed from: d */
    public String f77668d;

    /* JADX INFO: renamed from: e */
    public String f77669e;

    /* JADX INFO: renamed from: f */
    public String f77670f;

    /* JADX INFO: renamed from: g */
    public String f77671g;

    /* JADX INFO: renamed from: h */
    public String f77672h;

    /* JADX INFO: renamed from: i */
    public String f77673i;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77649a = new C24406jg("XmPushActionUnRegistration");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77648a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77650b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77651c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77652d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77653e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77654f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77655g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77656h = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77657i = new C24397iy("", (byte) 11, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77658j = new C24397iy("", (byte) 11, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77659k = new C24397iy("", (byte) 2, 11);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77660l = new C24397iy("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24384il c24384il) {
        int iM85769a;
        int iM85777a;
        int iM85771a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85771a6;
        int iM85771a7;
        int iM85771a8;
        int iM85770a;
        int iM85771a9;
        if (!getClass().equals(c24384il.getClass())) {
            return getClass().getName().compareTo(c24384il.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85698a()).compareTo(Boolean.valueOf(c24384il.m85698a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85698a() && (iM85771a9 = C24390ir.m85771a(this.f77663a, c24384il.f77663a)) != 0) {
            return iM85771a9;
        }
        int iCompareTo2 = Boolean.valueOf(m85702b()).compareTo(Boolean.valueOf(c24384il.m85702b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85702b() && (iM85770a = C24390ir.m85770a(this.f77662a, c24384il.f77662a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85704c()).compareTo(Boolean.valueOf(c24384il.m85704c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85704c() && (iM85771a8 = C24390ir.m85771a(this.f77666b, c24384il.f77666b)) != 0) {
            return iM85771a8;
        }
        int iCompareTo4 = Boolean.valueOf(m85706d()).compareTo(Boolean.valueOf(c24384il.m85706d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85706d() && (iM85771a7 = C24390ir.m85771a(this.f77667c, c24384il.f77667c)) != 0) {
            return iM85771a7;
        }
        int iCompareTo5 = Boolean.valueOf(m85708e()).compareTo(Boolean.valueOf(c24384il.m85708e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85708e() && (iM85771a6 = C24390ir.m85771a(this.f77668d, c24384il.f77668d)) != 0) {
            return iM85771a6;
        }
        int iCompareTo6 = Boolean.valueOf(m85709f()).compareTo(Boolean.valueOf(c24384il.m85709f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85709f() && (iM85771a5 = C24390ir.m85771a(this.f77669e, c24384il.f77669e)) != 0) {
            return iM85771a5;
        }
        int iCompareTo7 = Boolean.valueOf(m85710g()).compareTo(Boolean.valueOf(c24384il.m85710g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85710g() && (iM85771a4 = C24390ir.m85771a(this.f77670f, c24384il.f77670f)) != 0) {
            return iM85771a4;
        }
        int iCompareTo8 = Boolean.valueOf(m85711h()).compareTo(Boolean.valueOf(c24384il.m85711h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85711h() && (iM85771a3 = C24390ir.m85771a(this.f77671g, c24384il.f77671g)) != 0) {
            return iM85771a3;
        }
        int iCompareTo9 = Boolean.valueOf(m85712i()).compareTo(Boolean.valueOf(c24384il.m85712i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85712i() && (iM85771a2 = C24390ir.m85771a(this.f77672h, c24384il.f77672h)) != 0) {
            return iM85771a2;
        }
        int iCompareTo10 = Boolean.valueOf(m85713j()).compareTo(Boolean.valueOf(c24384il.m85713j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85713j() && (iM85771a = C24390ir.m85771a(this.f77673i, c24384il.f77673i)) != 0) {
            return iM85771a;
        }
        int iCompareTo11 = Boolean.valueOf(m85714k()).compareTo(Boolean.valueOf(c24384il.m85714k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85714k() && (iM85777a = C24390ir.m85777a(this.f77665a, c24384il.f77665a)) != 0) {
            return iM85777a;
        }
        int iCompareTo12 = Boolean.valueOf(m85715l()).compareTo(Boolean.valueOf(c24384il.m85715l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!m85715l() || (iM85769a = C24390ir.m85769a(this.f77661a, c24384il.f77661a)) == 0) {
            return 0;
        }
        return iM85769a;
    }

    /* JADX INFO: renamed from: a */
    public C24384il m85695a(String str) {
        this.f77666b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85696a() throws C24402jc {
        if (this.f77666b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77667c != null) {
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
                m85696a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77663a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77662a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77666b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77667c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77668d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77669e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77670f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77671g = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 11) {
                        this.f77672h = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77673i = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 2) {
                        this.f77665a = abstractC24401jb.mo85814a();
                        m85697a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 10) {
                        this.f77661a = abstractC24401jb.mo85792a();
                        m85701b(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
            }
            C24404je.m85832a(abstractC24401jb, b);
            abstractC24401jb.mo85822g();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85697a(boolean z) {
        this.f77664a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85698a() {
        return this.f77663a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85699a(C24384il c24384il) {
        if (c24384il == null) {
            return false;
        }
        boolean zM85698a = m85698a();
        boolean zM85698a2 = c24384il.m85698a();
        if ((zM85698a || zM85698a2) && !(zM85698a && zM85698a2 && this.f77663a.equals(c24384il.f77663a))) {
            return false;
        }
        boolean zM85702b = m85702b();
        boolean zM85702b2 = c24384il.m85702b();
        if ((zM85702b || zM85702b2) && !(zM85702b && zM85702b2 && this.f77662a.m85309a(c24384il.f77662a))) {
            return false;
        }
        boolean zM85704c = m85704c();
        boolean zM85704c2 = c24384il.m85704c();
        if ((zM85704c || zM85704c2) && !(zM85704c && zM85704c2 && this.f77666b.equals(c24384il.f77666b))) {
            return false;
        }
        boolean zM85706d = m85706d();
        boolean zM85706d2 = c24384il.m85706d();
        if ((zM85706d || zM85706d2) && !(zM85706d && zM85706d2 && this.f77667c.equals(c24384il.f77667c))) {
            return false;
        }
        boolean zM85708e = m85708e();
        boolean zM85708e2 = c24384il.m85708e();
        if ((zM85708e || zM85708e2) && !(zM85708e && zM85708e2 && this.f77668d.equals(c24384il.f77668d))) {
            return false;
        }
        boolean zM85709f = m85709f();
        boolean zM85709f2 = c24384il.m85709f();
        if ((zM85709f || zM85709f2) && !(zM85709f && zM85709f2 && this.f77669e.equals(c24384il.f77669e))) {
            return false;
        }
        boolean zM85710g = m85710g();
        boolean zM85710g2 = c24384il.m85710g();
        if ((zM85710g || zM85710g2) && !(zM85710g && zM85710g2 && this.f77670f.equals(c24384il.f77670f))) {
            return false;
        }
        boolean zM85711h = m85711h();
        boolean zM85711h2 = c24384il.m85711h();
        if ((zM85711h || zM85711h2) && !(zM85711h && zM85711h2 && this.f77671g.equals(c24384il.f77671g))) {
            return false;
        }
        boolean zM85712i = m85712i();
        boolean zM85712i2 = c24384il.m85712i();
        if ((zM85712i || zM85712i2) && !(zM85712i && zM85712i2 && this.f77672h.equals(c24384il.f77672h))) {
            return false;
        }
        boolean zM85713j = m85713j();
        boolean zM85713j2 = c24384il.m85713j();
        if ((zM85713j || zM85713j2) && !(zM85713j && zM85713j2 && this.f77673i.equals(c24384il.f77673i))) {
            return false;
        }
        boolean zM85714k = m85714k();
        boolean zM85714k2 = c24384il.m85714k();
        if ((zM85714k || zM85714k2) && !(zM85714k && zM85714k2 && this.f77665a == c24384il.f77665a)) {
            return false;
        }
        boolean zM85715l = m85715l();
        boolean zM85715l2 = c24384il.m85715l();
        if (zM85715l || zM85715l2) {
            return zM85715l && zM85715l2 && this.f77661a == c24384il.f77661a;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24384il m85700b(String str) {
        this.f77667c = str;
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85696a();
        abstractC24401jb.mo85809a(f77649a);
        if (this.f77663a != null && m85698a()) {
            abstractC24401jb.mo85806a(f77648a);
            abstractC24401jb.mo85810a(this.f77663a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77662a != null && m85702b()) {
            abstractC24401jb.mo85806a(f77650b);
            this.f77662a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77666b != null) {
            abstractC24401jb.mo85806a(f77651c);
            abstractC24401jb.mo85810a(this.f77666b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77667c != null) {
            abstractC24401jb.mo85806a(f77652d);
            abstractC24401jb.mo85810a(this.f77667c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77668d != null && m85708e()) {
            abstractC24401jb.mo85806a(f77653e);
            abstractC24401jb.mo85810a(this.f77668d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77669e != null && m85709f()) {
            abstractC24401jb.mo85806a(f77654f);
            abstractC24401jb.mo85810a(this.f77669e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77670f != null && m85710g()) {
            abstractC24401jb.mo85806a(f77655g);
            abstractC24401jb.mo85810a(this.f77670f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77671g != null && m85711h()) {
            abstractC24401jb.mo85806a(f77656h);
            abstractC24401jb.mo85810a(this.f77671g);
            abstractC24401jb.mo85815b();
        }
        if (this.f77672h != null && m85712i()) {
            abstractC24401jb.mo85806a(f77657i);
            abstractC24401jb.mo85810a(this.f77672h);
            abstractC24401jb.mo85815b();
        }
        if (this.f77673i != null && m85713j()) {
            abstractC24401jb.mo85806a(f77658j);
            abstractC24401jb.mo85810a(this.f77673i);
            abstractC24401jb.mo85815b();
        }
        if (m85714k()) {
            abstractC24401jb.mo85806a(f77659k);
            abstractC24401jb.mo85813a(this.f77665a);
            abstractC24401jb.mo85815b();
        }
        if (m85715l()) {
            abstractC24401jb.mo85806a(f77660l);
            abstractC24401jb.mo85805a(this.f77661a);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85701b(boolean z) {
        this.f77664a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85702b() {
        return this.f77662a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24384il m85703c(String str) {
        this.f77668d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85704c() {
        return this.f77666b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24384il m85705d(String str) {
        this.f77670f = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85706d() {
        return this.f77667c != null;
    }

    /* JADX INFO: renamed from: e */
    public C24384il m85707e(String str) {
        this.f77671g = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85708e() {
        return this.f77668d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24384il)) {
            return m85699a((C24384il) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85709f() {
        return this.f77669e != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85710g() {
        return this.f77670f != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85711h() {
        return this.f77671g != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85712i() {
        return this.f77672h != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85713j() {
        return this.f77673i != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85714k() {
        return this.f77664a.get(0);
    }

    /* JADX INFO: renamed from: l */
    public boolean m85715l() {
        return this.f77664a.get(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        if (m85698a()) {
            sb.append("debug:");
            String str3 = this.f77663a;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85702b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77666b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77667c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            if (m85708e()) {
                sb.append(", ");
                sb.append("regId:");
                String str4 = this.f77668d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85709f()) {
                sb.append(", ");
                sb.append("appVersion:");
                String str5 = this.f77669e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85710g()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77670f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85711h()) {
                sb.append(", ");
                sb.append("token:");
                String str7 = this.f77671g;
                if (str7 == null) {
                    sb.append("null");
                } else {
                    sb.append(str7);
                }
            }
            if (m85712i()) {
                sb.append(", ");
                sb.append("deviceId:");
                String str8 = this.f77672h;
                if (str8 == null) {
                    sb.append("null");
                } else {
                    sb.append(str8);
                }
            }
            if (m85713j()) {
                sb.append(", ");
                sb.append("aliasName:");
                String str9 = this.f77673i;
                if (str9 == null) {
                    sb.append("null");
                } else {
                    sb.append(str9);
                }
            }
            if (m85714k()) {
                sb.append(", ");
                sb.append("needAck:");
                sb.append(this.f77665a);
            }
            if (m85715l()) {
                sb.append(", ");
                sb.append("createdTs:");
                sb.append(this.f77661a);
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77662a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77666b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77667c;
        if (str2 != null) {
        }
        if (m85708e()) {
        }
        if (m85709f()) {
        }
        if (m85710g()) {
        }
        if (m85711h()) {
        }
        if (m85712i()) {
        }
        if (m85713j()) {
        }
        if (m85714k()) {
        }
        if (m85715l()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
