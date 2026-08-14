package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.im */
/* JADX INFO: loaded from: classes8.dex */
public class C24385im implements InterfaceC24389iq<C24385im, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77684a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77685a;

    /* JADX INFO: renamed from: a */
    public String f77686a;

    /* JADX INFO: renamed from: a */
    private BitSet f77687a = new BitSet(3);

    /* JADX INFO: renamed from: b */
    public long f77688b;

    /* JADX INFO: renamed from: b */
    public String f77689b;

    /* JADX INFO: renamed from: c */
    public long f77690c;

    /* JADX INFO: renamed from: c */
    public String f77691c;

    /* JADX INFO: renamed from: d */
    public String f77692d;

    /* JADX INFO: renamed from: e */
    public String f77693e;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77675a = new C24406jg("XmPushActionUnRegistrationResult");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77674a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77676b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77677c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77678d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77679e = new C24397iy("", (byte) 10, 6);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77680f = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77681g = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77682h = new C24397iy("", (byte) 10, 9);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77683i = new C24397iy("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24385im c24385im) {
        int iM85769a;
        int iM85769a2;
        int iM85771a;
        int iM85771a2;
        int iM85769a3;
        int iM85771a3;
        int iM85771a4;
        int iM85770a;
        int iM85771a5;
        if (!getClass().equals(c24385im.getClass())) {
            return getClass().getName().compareTo(c24385im.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85720a()).compareTo(Boolean.valueOf(c24385im.m85720a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85720a() && (iM85771a5 = C24390ir.m85771a(this.f77686a, c24385im.f77686a)) != 0) {
            return iM85771a5;
        }
        int iCompareTo2 = Boolean.valueOf(m85723b()).compareTo(Boolean.valueOf(c24385im.m85723b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85723b() && (iM85770a = C24390ir.m85770a(this.f77685a, c24385im.f77685a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85725c()).compareTo(Boolean.valueOf(c24385im.m85725c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85725c() && (iM85771a4 = C24390ir.m85771a(this.f77689b, c24385im.f77689b)) != 0) {
            return iM85771a4;
        }
        int iCompareTo4 = Boolean.valueOf(m85726d()).compareTo(Boolean.valueOf(c24385im.m85726d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85726d() && (iM85771a3 = C24390ir.m85771a(this.f77691c, c24385im.f77691c)) != 0) {
            return iM85771a3;
        }
        int iCompareTo5 = Boolean.valueOf(m85727e()).compareTo(Boolean.valueOf(c24385im.m85727e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85727e() && (iM85769a3 = C24390ir.m85769a(this.f77684a, c24385im.f77684a)) != 0) {
            return iM85769a3;
        }
        int iCompareTo6 = Boolean.valueOf(m85728f()).compareTo(Boolean.valueOf(c24385im.m85728f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85728f() && (iM85771a2 = C24390ir.m85771a(this.f77692d, c24385im.f77692d)) != 0) {
            return iM85771a2;
        }
        int iCompareTo7 = Boolean.valueOf(m85729g()).compareTo(Boolean.valueOf(c24385im.m85729g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85729g() && (iM85771a = C24390ir.m85771a(this.f77693e, c24385im.f77693e)) != 0) {
            return iM85771a;
        }
        int iCompareTo8 = Boolean.valueOf(m85730h()).compareTo(Boolean.valueOf(c24385im.m85730h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85730h() && (iM85769a2 = C24390ir.m85769a(this.f77688b, c24385im.f77688b)) != 0) {
            return iM85769a2;
        }
        int iCompareTo9 = Boolean.valueOf(m85731i()).compareTo(Boolean.valueOf(c24385im.m85731i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!m85731i() || (iM85769a = C24390ir.m85769a(this.f77690c, c24385im.f77690c)) == 0) {
            return 0;
        }
        return iM85769a;
    }

    /* JADX INFO: renamed from: a */
    public String m85717a() {
        return this.f77693e;
    }

    /* JADX INFO: renamed from: a */
    public void m85718a() throws C24402jc {
        if (this.f77689b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77691c != null) {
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
                if (m85727e()) {
                    m85718a();
                    return;
                }
                throw new C24402jc("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77686a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77685a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77689b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77691c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 10) {
                        this.f77684a = abstractC24401jb.mo85792a();
                        m85719a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77692d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77693e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 10) {
                        this.f77688b = abstractC24401jb.mo85792a();
                        m85722b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 10) {
                        this.f77690c = abstractC24401jb.mo85792a();
                        m85724c(true);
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
    public void m85719a(boolean z) {
        this.f77687a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85720a() {
        return this.f77686a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85721a(C24385im c24385im) {
        if (c24385im == null) {
            return false;
        }
        boolean zM85720a = m85720a();
        boolean zM85720a2 = c24385im.m85720a();
        if ((zM85720a || zM85720a2) && !(zM85720a && zM85720a2 && this.f77686a.equals(c24385im.f77686a))) {
            return false;
        }
        boolean zM85723b = m85723b();
        boolean zM85723b2 = c24385im.m85723b();
        if ((zM85723b || zM85723b2) && !(zM85723b && zM85723b2 && this.f77685a.m85309a(c24385im.f77685a))) {
            return false;
        }
        boolean zM85725c = m85725c();
        boolean zM85725c2 = c24385im.m85725c();
        if ((zM85725c || zM85725c2) && !(zM85725c && zM85725c2 && this.f77689b.equals(c24385im.f77689b))) {
            return false;
        }
        boolean zM85726d = m85726d();
        boolean zM85726d2 = c24385im.m85726d();
        if (((zM85726d || zM85726d2) && !(zM85726d && zM85726d2 && this.f77691c.equals(c24385im.f77691c))) || this.f77684a != c24385im.f77684a) {
            return false;
        }
        boolean zM85728f = m85728f();
        boolean zM85728f2 = c24385im.m85728f();
        if ((zM85728f || zM85728f2) && !(zM85728f && zM85728f2 && this.f77692d.equals(c24385im.f77692d))) {
            return false;
        }
        boolean zM85729g = m85729g();
        boolean zM85729g2 = c24385im.m85729g();
        if ((zM85729g || zM85729g2) && !(zM85729g && zM85729g2 && this.f77693e.equals(c24385im.f77693e))) {
            return false;
        }
        boolean zM85730h = m85730h();
        boolean zM85730h2 = c24385im.m85730h();
        if ((zM85730h || zM85730h2) && !(zM85730h && zM85730h2 && this.f77688b == c24385im.f77688b)) {
            return false;
        }
        boolean zM85731i = m85731i();
        boolean zM85731i2 = c24385im.m85731i();
        if (zM85731i || zM85731i2) {
            return zM85731i && zM85731i2 && this.f77690c == c24385im.f77690c;
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85718a();
        abstractC24401jb.mo85809a(f77675a);
        if (this.f77686a != null && m85720a()) {
            abstractC24401jb.mo85806a(f77674a);
            abstractC24401jb.mo85810a(this.f77686a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77685a != null && m85723b()) {
            abstractC24401jb.mo85806a(f77676b);
            this.f77685a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77689b != null) {
            abstractC24401jb.mo85806a(f77677c);
            abstractC24401jb.mo85810a(this.f77689b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77691c != null) {
            abstractC24401jb.mo85806a(f77678d);
            abstractC24401jb.mo85810a(this.f77691c);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77679e);
        abstractC24401jb.mo85805a(this.f77684a);
        abstractC24401jb.mo85815b();
        if (this.f77692d != null && m85728f()) {
            abstractC24401jb.mo85806a(f77680f);
            abstractC24401jb.mo85810a(this.f77692d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77693e != null && m85729g()) {
            abstractC24401jb.mo85806a(f77681g);
            abstractC24401jb.mo85810a(this.f77693e);
            abstractC24401jb.mo85815b();
        }
        if (m85730h()) {
            abstractC24401jb.mo85806a(f77682h);
            abstractC24401jb.mo85805a(this.f77688b);
            abstractC24401jb.mo85815b();
        }
        if (m85731i()) {
            abstractC24401jb.mo85806a(f77683i);
            abstractC24401jb.mo85805a(this.f77690c);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85722b(boolean z) {
        this.f77687a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85723b() {
        return this.f77685a != null;
    }

    /* JADX INFO: renamed from: c */
    public void m85724c(boolean z) {
        this.f77687a.set(2, z);
    }

    /* JADX INFO: renamed from: c */
    public boolean m85725c() {
        return this.f77689b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85726d() {
        return this.f77691c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85727e() {
        return this.f77687a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24385im)) {
            return m85721a((C24385im) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85728f() {
        return this.f77692d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85729g() {
        return this.f77693e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85730h() {
        return this.f77687a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85731i() {
        return this.f77687a.get(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        if (m85720a()) {
            sb.append("debug:");
            String str3 = this.f77686a;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85723b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77689b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77691c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f77684a);
            if (m85728f()) {
                sb.append(", ");
                sb.append("reason:");
                String str4 = this.f77692d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85729g()) {
                sb.append(", ");
                sb.append("packageName:");
                String str5 = this.f77693e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85730h()) {
                sb.append(", ");
                sb.append("unRegisteredAt:");
                sb.append(this.f77688b);
            }
            if (m85731i()) {
                sb.append(", ");
                sb.append("costTime:");
                sb.append(this.f77690c);
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77685a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77689b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77691c;
        if (str2 != null) {
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f77684a);
        if (m85728f()) {
        }
        if (m85729g()) {
        }
        if (m85730h()) {
        }
        if (m85731i()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
