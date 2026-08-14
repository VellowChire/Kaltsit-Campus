package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hw */
/* JADX INFO: loaded from: classes8.dex */
public class C24368hw implements InterfaceC24389iq<C24368hw, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public C24366hu f77343a;

    /* JADX INFO: renamed from: a */
    public String f77344a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f77346a;

    /* JADX INFO: renamed from: b */
    public String f77347b;

    /* JADX INFO: renamed from: c */
    public String f77348c;

    /* JADX INFO: renamed from: d */
    public String f77349d;

    /* JADX INFO: renamed from: e */
    public String f77350e;

    /* JADX INFO: renamed from: f */
    public String f77351f;

    /* JADX INFO: renamed from: g */
    public String f77352g;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77332a = new C24406jg("XmPushActionAckNotification");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77331a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77333b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77334c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77335d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77336e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77337f = new C24397iy("", (byte) 10, 7);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77338g = new C24397iy("", (byte) 11, 8);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77339h = new C24397iy("", (byte) 13, 9);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77340i = new C24397iy("", (byte) 11, 10);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77341j = new C24397iy("", (byte) 11, 11);

    /* JADX INFO: renamed from: a */
    private BitSet f77345a = new BitSet(1);

    /* JADX INFO: renamed from: a */
    public long f77342a = 0;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24368hw c24368hw) {
        int iM85771a;
        int iM85771a2;
        int iM85774a;
        int iM85771a3;
        int iM85769a;
        int iM85771a4;
        int iM85771a5;
        int iM85771a6;
        int iM85770a;
        int iM85771a7;
        if (!getClass().equals(c24368hw.getClass())) {
            return getClass().getName().compareTo(c24368hw.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85358a()).compareTo(Boolean.valueOf(c24368hw.m85358a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85358a() && (iM85771a7 = C24390ir.m85771a(this.f77344a, c24368hw.f77344a)) != 0) {
            return iM85771a7;
        }
        int iCompareTo2 = Boolean.valueOf(m85362b()).compareTo(Boolean.valueOf(c24368hw.m85362b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85362b() && (iM85770a = C24390ir.m85770a(this.f77343a, c24368hw.f77343a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85364c()).compareTo(Boolean.valueOf(c24368hw.m85364c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85364c() && (iM85771a6 = C24390ir.m85771a(this.f77347b, c24368hw.f77347b)) != 0) {
            return iM85771a6;
        }
        int iCompareTo4 = Boolean.valueOf(m85366d()).compareTo(Boolean.valueOf(c24368hw.m85366d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85366d() && (iM85771a5 = C24390ir.m85771a(this.f77348c, c24368hw.f77348c)) != 0) {
            return iM85771a5;
        }
        int iCompareTo5 = Boolean.valueOf(m85368e()).compareTo(Boolean.valueOf(c24368hw.m85368e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85368e() && (iM85771a4 = C24390ir.m85771a(this.f77349d, c24368hw.f77349d)) != 0) {
            return iM85771a4;
        }
        int iCompareTo6 = Boolean.valueOf(m85369f()).compareTo(Boolean.valueOf(c24368hw.m85369f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85369f() && (iM85769a = C24390ir.m85769a(this.f77342a, c24368hw.f77342a)) != 0) {
            return iM85769a;
        }
        int iCompareTo7 = Boolean.valueOf(m85370g()).compareTo(Boolean.valueOf(c24368hw.m85370g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85370g() && (iM85771a3 = C24390ir.m85771a(this.f77350e, c24368hw.f77350e)) != 0) {
            return iM85771a3;
        }
        int iCompareTo8 = Boolean.valueOf(m85371h()).compareTo(Boolean.valueOf(c24368hw.m85371h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85371h() && (iM85774a = C24390ir.m85774a(this.f77346a, c24368hw.f77346a)) != 0) {
            return iM85774a;
        }
        int iCompareTo9 = Boolean.valueOf(m85372i()).compareTo(Boolean.valueOf(c24368hw.m85372i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85372i() && (iM85771a2 = C24390ir.m85771a(this.f77351f, c24368hw.f77351f)) != 0) {
            return iM85771a2;
        }
        int iCompareTo10 = Boolean.valueOf(m85373j()).compareTo(Boolean.valueOf(c24368hw.m85373j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!m85373j() || (iM85771a = C24390ir.m85771a(this.f77352g, c24368hw.f77352g)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public C24368hw m85351a(long j) {
        this.f77342a = j;
        m85357a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24368hw m85352a(C24366hu c24366hu) {
        this.f77343a = c24366hu;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24368hw m85353a(String str) {
        this.f77347b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85354a() {
        return this.f77347b;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m85355a() {
        return this.f77346a;
    }

    /* JADX INFO: renamed from: a */
    public void m85356a() throws C24402jc {
        if (this.f77347b != null) {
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
                m85356a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77344a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77343a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77347b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77348c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77349d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 10) {
                        this.f77342a = abstractC24401jb.mo85792a();
                        m85357a(true);
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 11) {
                        this.f77350e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f77346a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        for (int i = 0; i < c24400jaMo85795a.f77764a; i++) {
                            this.f77346a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85823h();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 11) {
                        this.f77351f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 11) {
                        this.f77352g = abstractC24401jb.mo85798a();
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
    public void m85357a(boolean z) {
        this.f77345a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85358a() {
        return this.f77344a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85359a(C24368hw c24368hw) {
        if (c24368hw == null) {
            return false;
        }
        boolean zM85358a = m85358a();
        boolean zM85358a2 = c24368hw.m85358a();
        if ((zM85358a || zM85358a2) && !(zM85358a && zM85358a2 && this.f77344a.equals(c24368hw.f77344a))) {
            return false;
        }
        boolean zM85362b = m85362b();
        boolean zM85362b2 = c24368hw.m85362b();
        if ((zM85362b || zM85362b2) && !(zM85362b && zM85362b2 && this.f77343a.m85309a(c24368hw.f77343a))) {
            return false;
        }
        boolean zM85364c = m85364c();
        boolean zM85364c2 = c24368hw.m85364c();
        if ((zM85364c || zM85364c2) && !(zM85364c && zM85364c2 && this.f77347b.equals(c24368hw.f77347b))) {
            return false;
        }
        boolean zM85366d = m85366d();
        boolean zM85366d2 = c24368hw.m85366d();
        if ((zM85366d || zM85366d2) && !(zM85366d && zM85366d2 && this.f77348c.equals(c24368hw.f77348c))) {
            return false;
        }
        boolean zM85368e = m85368e();
        boolean zM85368e2 = c24368hw.m85368e();
        if ((zM85368e || zM85368e2) && !(zM85368e && zM85368e2 && this.f77349d.equals(c24368hw.f77349d))) {
            return false;
        }
        boolean zM85369f = m85369f();
        boolean zM85369f2 = c24368hw.m85369f();
        if ((zM85369f || zM85369f2) && !(zM85369f && zM85369f2 && this.f77342a == c24368hw.f77342a)) {
            return false;
        }
        boolean zM85370g = m85370g();
        boolean zM85370g2 = c24368hw.m85370g();
        if ((zM85370g || zM85370g2) && !(zM85370g && zM85370g2 && this.f77350e.equals(c24368hw.f77350e))) {
            return false;
        }
        boolean zM85371h = m85371h();
        boolean zM85371h2 = c24368hw.m85371h();
        if ((zM85371h || zM85371h2) && !(zM85371h && zM85371h2 && this.f77346a.equals(c24368hw.f77346a))) {
            return false;
        }
        boolean zM85372i = m85372i();
        boolean zM85372i2 = c24368hw.m85372i();
        if ((zM85372i || zM85372i2) && !(zM85372i && zM85372i2 && this.f77351f.equals(c24368hw.f77351f))) {
            return false;
        }
        boolean zM85373j = m85373j();
        boolean zM85373j2 = c24368hw.m85373j();
        if (zM85373j || zM85373j2) {
            return zM85373j && zM85373j2 && this.f77352g.equals(c24368hw.f77352g);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public C24368hw m85360b(String str) {
        this.f77348c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m85361b() {
        return this.f77349d;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85356a();
        abstractC24401jb.mo85809a(f77332a);
        if (this.f77344a != null && m85358a()) {
            abstractC24401jb.mo85806a(f77331a);
            abstractC24401jb.mo85810a(this.f77344a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77343a != null && m85362b()) {
            abstractC24401jb.mo85806a(f77333b);
            this.f77343a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77347b != null) {
            abstractC24401jb.mo85806a(f77334c);
            abstractC24401jb.mo85810a(this.f77347b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77348c != null && m85366d()) {
            abstractC24401jb.mo85806a(f77335d);
            abstractC24401jb.mo85810a(this.f77348c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77349d != null && m85368e()) {
            abstractC24401jb.mo85806a(f77336e);
            abstractC24401jb.mo85810a(this.f77349d);
            abstractC24401jb.mo85815b();
        }
        if (m85369f()) {
            abstractC24401jb.mo85806a(f77337f);
            abstractC24401jb.mo85805a(this.f77342a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77350e != null && m85370g()) {
            abstractC24401jb.mo85806a(f77338g);
            abstractC24401jb.mo85810a(this.f77350e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77346a != null && m85371h()) {
            abstractC24401jb.mo85806a(f77339h);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77346a.size()));
            for (Map.Entry<String, String> entry : this.f77346a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (this.f77351f != null && m85372i()) {
            abstractC24401jb.mo85806a(f77340i);
            abstractC24401jb.mo85810a(this.f77351f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77352g != null && m85373j()) {
            abstractC24401jb.mo85806a(f77341j);
            abstractC24401jb.mo85810a(this.f77352g);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85362b() {
        return this.f77343a != null;
    }

    /* JADX INFO: renamed from: c */
    public C24368hw m85363c(String str) {
        this.f77349d = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85364c() {
        return this.f77347b != null;
    }

    /* JADX INFO: renamed from: d */
    public C24368hw m85365d(String str) {
        this.f77350e = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85366d() {
        return this.f77348c != null;
    }

    /* JADX INFO: renamed from: e */
    public C24368hw m85367e(String str) {
        this.f77351f = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85368e() {
        return this.f77349d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24368hw)) {
            return m85359a((C24368hw) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85369f() {
        return this.f77345a.get(0);
    }

    /* JADX INFO: renamed from: g */
    public boolean m85370g() {
        return this.f77350e != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85371h() {
        return this.f77346a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85372i() {
        return this.f77351f != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m85373j() {
        return this.f77352g != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        if (m85358a()) {
            sb.append("debug:");
            String str2 = this.f77344a;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85362b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77347b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            if (m85366d()) {
                sb.append(", ");
                sb.append("appId:");
                String str3 = this.f77348c;
                if (str3 == null) {
                    sb.append("null");
                } else {
                    sb.append(str3);
                }
            }
            if (m85368e()) {
                sb.append(", ");
                sb.append("type:");
                String str4 = this.f77349d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85369f()) {
                sb.append(", ");
                sb.append("errorCode:");
                sb.append(this.f77342a);
            }
            if (m85370g()) {
                sb.append(", ");
                sb.append("reason:");
                String str5 = this.f77350e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85371h()) {
                sb.append(", ");
                sb.append("extra:");
                Map<String, String> map = this.f77346a;
                if (map == null) {
                    sb.append("null");
                } else {
                    sb.append(map);
                }
            }
            if (m85372i()) {
                sb.append(", ");
                sb.append("packageName:");
                String str6 = this.f77351f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85373j()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77352g;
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
        C24366hu c24366hu = this.f77343a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77347b;
        if (str != null) {
        }
        if (m85366d()) {
        }
        if (m85368e()) {
        }
        if (m85369f()) {
        }
        if (m85370g()) {
        }
        if (m85371h()) {
        }
        if (m85372i()) {
        }
        if (m85373j()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
