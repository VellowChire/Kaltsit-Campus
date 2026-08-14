package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.ih */
/* JADX INFO: loaded from: classes8.dex */
public class C24380ih implements InterfaceC24389iq<C24380ih, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77577a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77578a;

    /* JADX INFO: renamed from: a */
    public String f77579a;

    /* JADX INFO: renamed from: a */
    private BitSet f77580a = new BitSet(1);

    /* JADX INFO: renamed from: b */
    public String f77581b;

    /* JADX INFO: renamed from: c */
    public String f77582c;

    /* JADX INFO: renamed from: d */
    public String f77583d;

    /* JADX INFO: renamed from: e */
    public String f77584e;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77570a = new C24406jg("XmPushActionSendFeedbackResult");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77569a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77571b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77572c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77573d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77574e = new C24397iy("", (byte) 10, 6);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77575f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77576g = new C24397iy("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24380ih c24380ih) {
        int iM85771a;
        int iM85771a2;
        int iM85769a;
        int iM85771a3;
        int iM85771a4;
        int iM85770a;
        int iM85771a5;
        if (!getClass().equals(c24380ih.getClass())) {
            return getClass().getName().compareTo(c24380ih.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85631a()).compareTo(Boolean.valueOf(c24380ih.m85631a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85631a() && (iM85771a5 = C24390ir.m85771a(this.f77579a, c24380ih.f77579a)) != 0) {
            return iM85771a5;
        }
        int iCompareTo2 = Boolean.valueOf(m85633b()).compareTo(Boolean.valueOf(c24380ih.m85633b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85633b() && (iM85770a = C24390ir.m85770a(this.f77578a, c24380ih.f77578a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85634c()).compareTo(Boolean.valueOf(c24380ih.m85634c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85634c() && (iM85771a4 = C24390ir.m85771a(this.f77581b, c24380ih.f77581b)) != 0) {
            return iM85771a4;
        }
        int iCompareTo4 = Boolean.valueOf(m85635d()).compareTo(Boolean.valueOf(c24380ih.m85635d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85635d() && (iM85771a3 = C24390ir.m85771a(this.f77582c, c24380ih.f77582c)) != 0) {
            return iM85771a3;
        }
        int iCompareTo5 = Boolean.valueOf(m85636e()).compareTo(Boolean.valueOf(c24380ih.m85636e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85636e() && (iM85769a = C24390ir.m85769a(this.f77577a, c24380ih.f77577a)) != 0) {
            return iM85769a;
        }
        int iCompareTo6 = Boolean.valueOf(m85637f()).compareTo(Boolean.valueOf(c24380ih.m85637f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85637f() && (iM85771a2 = C24390ir.m85771a(this.f77583d, c24380ih.f77583d)) != 0) {
            return iM85771a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85638g()).compareTo(Boolean.valueOf(c24380ih.m85638g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!m85638g() || (iM85771a = C24390ir.m85771a(this.f77584e, c24380ih.f77584e)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public void m85629a() throws C24402jc {
        if (this.f77581b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77582c != null) {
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
                if (m85636e()) {
                    m85629a();
                    return;
                }
                throw new C24402jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77579a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77578a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77581b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77582c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 10) {
                        this.f77577a = abstractC24401jb.mo85792a();
                        m85630a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77583d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77584e = abstractC24401jb.mo85798a();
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
    public void m85630a(boolean z) {
        this.f77580a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85631a() {
        return this.f77579a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85632a(C24380ih c24380ih) {
        if (c24380ih == null) {
            return false;
        }
        boolean zM85631a = m85631a();
        boolean zM85631a2 = c24380ih.m85631a();
        if ((zM85631a || zM85631a2) && !(zM85631a && zM85631a2 && this.f77579a.equals(c24380ih.f77579a))) {
            return false;
        }
        boolean zM85633b = m85633b();
        boolean zM85633b2 = c24380ih.m85633b();
        if ((zM85633b || zM85633b2) && !(zM85633b && zM85633b2 && this.f77578a.m85309a(c24380ih.f77578a))) {
            return false;
        }
        boolean zM85634c = m85634c();
        boolean zM85634c2 = c24380ih.m85634c();
        if ((zM85634c || zM85634c2) && !(zM85634c && zM85634c2 && this.f77581b.equals(c24380ih.f77581b))) {
            return false;
        }
        boolean zM85635d = m85635d();
        boolean zM85635d2 = c24380ih.m85635d();
        if (((zM85635d || zM85635d2) && !(zM85635d && zM85635d2 && this.f77582c.equals(c24380ih.f77582c))) || this.f77577a != c24380ih.f77577a) {
            return false;
        }
        boolean zM85637f = m85637f();
        boolean zM85637f2 = c24380ih.m85637f();
        if ((zM85637f || zM85637f2) && !(zM85637f && zM85637f2 && this.f77583d.equals(c24380ih.f77583d))) {
            return false;
        }
        boolean zM85638g = m85638g();
        boolean zM85638g2 = c24380ih.m85638g();
        if (zM85638g || zM85638g2) {
            return zM85638g && zM85638g2 && this.f77584e.equals(c24380ih.f77584e);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85629a();
        abstractC24401jb.mo85809a(f77570a);
        if (this.f77579a != null && m85631a()) {
            abstractC24401jb.mo85806a(f77569a);
            abstractC24401jb.mo85810a(this.f77579a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77578a != null && m85633b()) {
            abstractC24401jb.mo85806a(f77571b);
            this.f77578a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77581b != null) {
            abstractC24401jb.mo85806a(f77572c);
            abstractC24401jb.mo85810a(this.f77581b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77582c != null) {
            abstractC24401jb.mo85806a(f77573d);
            abstractC24401jb.mo85810a(this.f77582c);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77574e);
        abstractC24401jb.mo85805a(this.f77577a);
        abstractC24401jb.mo85815b();
        if (this.f77583d != null && m85637f()) {
            abstractC24401jb.mo85806a(f77575f);
            abstractC24401jb.mo85810a(this.f77583d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77584e != null && m85638g()) {
            abstractC24401jb.mo85806a(f77576g);
            abstractC24401jb.mo85810a(this.f77584e);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85633b() {
        return this.f77578a != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85634c() {
        return this.f77581b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85635d() {
        return this.f77582c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85636e() {
        return this.f77580a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24380ih)) {
            return m85632a((C24380ih) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85637f() {
        return this.f77583d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85638g() {
        return this.f77584e != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        if (m85631a()) {
            sb.append("debug:");
            String str3 = this.f77579a;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85633b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77581b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77582c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f77577a);
            if (m85637f()) {
                sb.append(", ");
                sb.append("reason:");
                String str4 = this.f77583d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85638g()) {
                sb.append(", ");
                sb.append("category:");
                String str5 = this.f77584e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77578a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77581b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77582c;
        if (str2 != null) {
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f77577a);
        if (m85637f()) {
        }
        if (m85638g()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
