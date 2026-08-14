package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.hu */
/* JADX INFO: loaded from: classes8.dex */
public class C24366hu implements InterfaceC24389iq<C24366hu, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public String f77283a;

    /* JADX INFO: renamed from: d */
    public String f77288d;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77276a = new C24406jg("Target");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77275a = new C24397iy("", (byte) 10, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77277b = new C24397iy("", (byte) 11, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77278c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77279d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77280e = new C24397iy("", (byte) 2, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77281f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: a */
    private BitSet f77284a = new BitSet(2);

    /* JADX INFO: renamed from: a */
    public long f77282a = 5;

    /* JADX INFO: renamed from: b */
    public String f77286b = "xiaomi.com";

    /* JADX INFO: renamed from: c */
    public String f77287c = "";

    /* JADX INFO: renamed from: a */
    public boolean f77285a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24366hu c24366hu) {
        int iM85771a;
        int iM85777a;
        int iM85771a2;
        int iM85771a3;
        int iM85771a4;
        int iM85769a;
        if (!getClass().equals(c24366hu.getClass())) {
            return getClass().getName().compareTo(c24366hu.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85308a()).compareTo(Boolean.valueOf(c24366hu.m85308a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85308a() && (iM85769a = C24390ir.m85769a(this.f77282a, c24366hu.f77282a)) != 0) {
            return iM85769a;
        }
        int iCompareTo2 = Boolean.valueOf(m85311b()).compareTo(Boolean.valueOf(c24366hu.m85311b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85311b() && (iM85771a4 = C24390ir.m85771a(this.f77283a, c24366hu.f77283a)) != 0) {
            return iM85771a4;
        }
        int iCompareTo3 = Boolean.valueOf(m85312c()).compareTo(Boolean.valueOf(c24366hu.m85312c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85312c() && (iM85771a3 = C24390ir.m85771a(this.f77286b, c24366hu.f77286b)) != 0) {
            return iM85771a3;
        }
        int iCompareTo4 = Boolean.valueOf(m85313d()).compareTo(Boolean.valueOf(c24366hu.m85313d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85313d() && (iM85771a2 = C24390ir.m85771a(this.f77287c, c24366hu.f77287c)) != 0) {
            return iM85771a2;
        }
        int iCompareTo5 = Boolean.valueOf(m85314e()).compareTo(Boolean.valueOf(c24366hu.m85314e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85314e() && (iM85777a = C24390ir.m85777a(this.f77285a, c24366hu.f77285a)) != 0) {
            return iM85777a;
        }
        int iCompareTo6 = Boolean.valueOf(m85315f()).compareTo(Boolean.valueOf(c24366hu.m85315f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!m85315f() || (iM85771a = C24390ir.m85771a(this.f77288d, c24366hu.f77288d)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public void m85306a() throws C24402jc {
        if (this.f77283a != null) {
            return;
        }
        throw new C24402jc("Required field 'userId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo84780a(AbstractC24401jb abstractC24401jb) {
        abstractC24401jb.mo85797a();
        while (true) {
            C24397iy c24397iyMo85793a = abstractC24401jb.mo85793a();
            byte b = c24397iyMo85793a.f77753a;
            if (b == 0) {
                break;
            }
            short s = c24397iyMo85793a.f77755a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s == 7 && b == 11) {
                                    this.f77288d = abstractC24401jb.mo85798a();
                                } else {
                                    C24404je.m85832a(abstractC24401jb, b);
                                }
                            } else if (b == 2) {
                                this.f77285a = abstractC24401jb.mo85814a();
                                m85310b(true);
                            }
                        } else if (b == 11) {
                            this.f77287c = abstractC24401jb.mo85798a();
                        }
                    } else if (b == 11) {
                        this.f77286b = abstractC24401jb.mo85798a();
                    }
                } else if (b == 11) {
                    this.f77283a = abstractC24401jb.mo85798a();
                }
            } else if (b == 10) {
                this.f77282a = abstractC24401jb.mo85792a();
                m85307a(true);
            }
            abstractC24401jb.mo85822g();
        }
        abstractC24401jb.mo85821f();
        if (m85308a()) {
            m85306a();
            return;
        }
        throw new C24402jc("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a */
    public void m85307a(boolean z) {
        this.f77284a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85308a() {
        return this.f77284a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85309a(C24366hu c24366hu) {
        if (c24366hu == null || this.f77282a != c24366hu.f77282a) {
            return false;
        }
        boolean zM85311b = m85311b();
        boolean zM85311b2 = c24366hu.m85311b();
        if ((zM85311b || zM85311b2) && !(zM85311b && zM85311b2 && this.f77283a.equals(c24366hu.f77283a))) {
            return false;
        }
        boolean zM85312c = m85312c();
        boolean zM85312c2 = c24366hu.m85312c();
        if ((zM85312c || zM85312c2) && !(zM85312c && zM85312c2 && this.f77286b.equals(c24366hu.f77286b))) {
            return false;
        }
        boolean zM85313d = m85313d();
        boolean zM85313d2 = c24366hu.m85313d();
        if ((zM85313d || zM85313d2) && !(zM85313d && zM85313d2 && this.f77287c.equals(c24366hu.f77287c))) {
            return false;
        }
        boolean zM85314e = m85314e();
        boolean zM85314e2 = c24366hu.m85314e();
        if ((zM85314e || zM85314e2) && !(zM85314e && zM85314e2 && this.f77285a == c24366hu.f77285a)) {
            return false;
        }
        boolean zM85315f = m85315f();
        boolean zM85315f2 = c24366hu.m85315f();
        if (zM85315f || zM85315f2) {
            return zM85315f && zM85315f2 && this.f77288d.equals(c24366hu.f77288d);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m85306a();
        abstractC24401jb.mo85809a(f77276a);
        abstractC24401jb.mo85806a(f77275a);
        abstractC24401jb.mo85805a(this.f77282a);
        abstractC24401jb.mo85815b();
        if (this.f77283a != null) {
            abstractC24401jb.mo85806a(f77277b);
            abstractC24401jb.mo85810a(this.f77283a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77286b != null && m85312c()) {
            abstractC24401jb.mo85806a(f77278c);
            abstractC24401jb.mo85810a(this.f77286b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77287c != null && m85313d()) {
            abstractC24401jb.mo85806a(f77279d);
            abstractC24401jb.mo85810a(this.f77287c);
            abstractC24401jb.mo85815b();
        }
        if (m85314e()) {
            abstractC24401jb.mo85806a(f77280e);
            abstractC24401jb.mo85813a(this.f77285a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77288d != null && m85315f()) {
            abstractC24401jb.mo85806a(f77281f);
            abstractC24401jb.mo85810a(this.f77288d);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85310b(boolean z) {
        this.f77284a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85311b() {
        return this.f77283a != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85312c() {
        return this.f77286b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85313d() {
        return this.f77287c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85314e() {
        return this.f77284a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24366hu)) {
            return m85309a((C24366hu) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85315f() {
        return this.f77288d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f77282a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f77283a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m85312c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f77286b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m85313d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f77287c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (m85314e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f77285a);
        }
        if (m85315f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f77288d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
