package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ii */
/* JADX INFO: loaded from: classes8.dex */
public class C24381ii implements InterfaceC24389iq<C24381ii, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public C24363hr f77598a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77599a;

    /* JADX INFO: renamed from: a */
    public String f77600a;

    /* JADX INFO: renamed from: a */
    public Map<String, String> f77602a;

    /* JADX INFO: renamed from: b */
    public String f77604b;

    /* JADX INFO: renamed from: c */
    public String f77605c;

    /* JADX INFO: renamed from: d */
    public String f77606d;

    /* JADX INFO: renamed from: e */
    public String f77607e;

    /* JADX INFO: renamed from: f */
    public String f77608f;

    /* JADX INFO: renamed from: g */
    public String f77609g;

    /* JADX INFO: renamed from: h */
    public String f77610h;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77586a = new C24406jg("XmPushActionSendMessage");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77585a = new C24397iy("", (byte) 11, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77587b = new C24397iy("", (byte) 12, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77588c = new C24397iy("", (byte) 11, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77589d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77590e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77591f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77592g = new C24397iy("", (byte) 11, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77593h = new C24397iy("", (byte) 12, 8);

    /* JADX INFO: renamed from: i */
    private static final C24397iy f77594i = new C24397iy("", (byte) 2, 9);

    /* JADX INFO: renamed from: j */
    private static final C24397iy f77595j = new C24397iy("", (byte) 13, 10);

    /* JADX INFO: renamed from: k */
    private static final C24397iy f77596k = new C24397iy("", (byte) 11, 11);

    /* JADX INFO: renamed from: l */
    private static final C24397iy f77597l = new C24397iy("", (byte) 11, 12);

    /* JADX INFO: renamed from: a */
    private BitSet f77601a = new BitSet(1);

    /* JADX INFO: renamed from: a */
    public boolean f77603a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24381ii c24381ii) {
        int iM85771a;
        int iM85771a2;
        int iM85774a;
        int iM85777a;
        int iM85770a;
        int iM85771a3;
        int iM85771a4;
        int iM85771a5;
        int iM85771a6;
        int iM85771a7;
        int iM85770a2;
        int iM85771a8;
        if (!getClass().equals(c24381ii.getClass())) {
            return getClass().getName().compareTo(c24381ii.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85644a()).compareTo(Boolean.valueOf(c24381ii.m85644a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85644a() && (iM85771a8 = C24390ir.m85771a(this.f77600a, c24381ii.f77600a)) != 0) {
            return iM85771a8;
        }
        int iCompareTo2 = Boolean.valueOf(m85647b()).compareTo(Boolean.valueOf(c24381ii.m85647b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85647b() && (iM85770a2 = C24390ir.m85770a(this.f77599a, c24381ii.f77599a)) != 0) {
            return iM85770a2;
        }
        int iCompareTo3 = Boolean.valueOf(m85649c()).compareTo(Boolean.valueOf(c24381ii.m85649c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85649c() && (iM85771a7 = C24390ir.m85771a(this.f77604b, c24381ii.f77604b)) != 0) {
            return iM85771a7;
        }
        int iCompareTo4 = Boolean.valueOf(m85651d()).compareTo(Boolean.valueOf(c24381ii.m85651d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85651d() && (iM85771a6 = C24390ir.m85771a(this.f77605c, c24381ii.f77605c)) != 0) {
            return iM85771a6;
        }
        int iCompareTo5 = Boolean.valueOf(m85653e()).compareTo(Boolean.valueOf(c24381ii.m85653e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85653e() && (iM85771a5 = C24390ir.m85771a(this.f77606d, c24381ii.f77606d)) != 0) {
            return iM85771a5;
        }
        int iCompareTo6 = Boolean.valueOf(m85655f()).compareTo(Boolean.valueOf(c24381ii.m85655f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85655f() && (iM85771a4 = C24390ir.m85771a(this.f77607e, c24381ii.f77607e)) != 0) {
            return iM85771a4;
        }
        int iCompareTo7 = Boolean.valueOf(m85656g()).compareTo(Boolean.valueOf(c24381ii.m85656g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85656g() && (iM85771a3 = C24390ir.m85771a(this.f77608f, c24381ii.f77608f)) != 0) {
            return iM85771a3;
        }
        int iCompareTo8 = Boolean.valueOf(m85657h()).compareTo(Boolean.valueOf(c24381ii.m85657h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (m85657h() && (iM85770a = C24390ir.m85770a(this.f77598a, c24381ii.f77598a)) != 0) {
            return iM85770a;
        }
        int iCompareTo9 = Boolean.valueOf(m85658i()).compareTo(Boolean.valueOf(c24381ii.m85658i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (m85658i() && (iM85777a = C24390ir.m85777a(this.f77603a, c24381ii.f77603a)) != 0) {
            return iM85777a;
        }
        int iCompareTo10 = Boolean.valueOf(m85659j()).compareTo(Boolean.valueOf(c24381ii.m85659j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (m85659j() && (iM85774a = C24390ir.m85774a(this.f77602a, c24381ii.f77602a)) != 0) {
            return iM85774a;
        }
        int iCompareTo11 = Boolean.valueOf(m85660k()).compareTo(Boolean.valueOf(c24381ii.m85660k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (m85660k() && (iM85771a2 = C24390ir.m85771a(this.f77609g, c24381ii.f77609g)) != 0) {
            return iM85771a2;
        }
        int iCompareTo12 = Boolean.valueOf(m85661l()).compareTo(Boolean.valueOf(c24381ii.m85661l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!m85661l() || (iM85771a = C24390ir.m85771a(this.f77610h, c24381ii.f77610h)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public C24363hr m85640a() {
        return this.f77598a;
    }

    /* JADX INFO: renamed from: a */
    public String m85641a() {
        return this.f77604b;
    }

    /* JADX INFO: renamed from: a */
    public void m85642a() throws C24402jc {
        if (this.f77604b == null) {
            throw new C24402jc("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f77605c != null) {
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
                m85642a();
                return;
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 11) {
                        this.f77600a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77599a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 11) {
                        this.f77604b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77605c = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77606d = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77607e = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 11) {
                        this.f77608f = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 12) {
                        C24363hr c24363hr = new C24363hr();
                        this.f77598a = c24363hr;
                        c24363hr.mo84780a(abstractC24401jb);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 9:
                    if (b == 2) {
                        this.f77603a = abstractC24401jb.mo85814a();
                        m85643a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 10:
                    if (b == 13) {
                        C24400ja c24400jaMo85795a = abstractC24401jb.mo85795a();
                        this.f77602a = new HashMap(c24400jaMo85795a.f77764a * 2);
                        for (int i = 0; i < c24400jaMo85795a.f77764a; i++) {
                            this.f77602a.put(abstractC24401jb.mo85798a(), abstractC24401jb.mo85798a());
                        }
                        abstractC24401jb.mo85823h();
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 11:
                    if (b == 11) {
                        this.f77609g = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 12:
                    if (b == 11) {
                        this.f77610h = abstractC24401jb.mo85798a();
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
    public void m85643a(boolean z) {
        this.f77601a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85644a() {
        return this.f77600a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85645a(C24381ii c24381ii) {
        if (c24381ii == null) {
            return false;
        }
        boolean zM85644a = m85644a();
        boolean zM85644a2 = c24381ii.m85644a();
        if ((zM85644a || zM85644a2) && !(zM85644a && zM85644a2 && this.f77600a.equals(c24381ii.f77600a))) {
            return false;
        }
        boolean zM85647b = m85647b();
        boolean zM85647b2 = c24381ii.m85647b();
        if ((zM85647b || zM85647b2) && !(zM85647b && zM85647b2 && this.f77599a.m85309a(c24381ii.f77599a))) {
            return false;
        }
        boolean zM85649c = m85649c();
        boolean zM85649c2 = c24381ii.m85649c();
        if ((zM85649c || zM85649c2) && !(zM85649c && zM85649c2 && this.f77604b.equals(c24381ii.f77604b))) {
            return false;
        }
        boolean zM85651d = m85651d();
        boolean zM85651d2 = c24381ii.m85651d();
        if ((zM85651d || zM85651d2) && !(zM85651d && zM85651d2 && this.f77605c.equals(c24381ii.f77605c))) {
            return false;
        }
        boolean zM85653e = m85653e();
        boolean zM85653e2 = c24381ii.m85653e();
        if ((zM85653e || zM85653e2) && !(zM85653e && zM85653e2 && this.f77606d.equals(c24381ii.f77606d))) {
            return false;
        }
        boolean zM85655f = m85655f();
        boolean zM85655f2 = c24381ii.m85655f();
        if ((zM85655f || zM85655f2) && !(zM85655f && zM85655f2 && this.f77607e.equals(c24381ii.f77607e))) {
            return false;
        }
        boolean zM85656g = m85656g();
        boolean zM85656g2 = c24381ii.m85656g();
        if ((zM85656g || zM85656g2) && !(zM85656g && zM85656g2 && this.f77608f.equals(c24381ii.f77608f))) {
            return false;
        }
        boolean zM85657h = m85657h();
        boolean zM85657h2 = c24381ii.m85657h();
        if ((zM85657h || zM85657h2) && !(zM85657h && zM85657h2 && this.f77598a.m85237a(c24381ii.f77598a))) {
            return false;
        }
        boolean zM85658i = m85658i();
        boolean zM85658i2 = c24381ii.m85658i();
        if ((zM85658i || zM85658i2) && !(zM85658i && zM85658i2 && this.f77603a == c24381ii.f77603a)) {
            return false;
        }
        boolean zM85659j = m85659j();
        boolean zM85659j2 = c24381ii.m85659j();
        if ((zM85659j || zM85659j2) && !(zM85659j && zM85659j2 && this.f77602a.equals(c24381ii.f77602a))) {
            return false;
        }
        boolean zM85660k = m85660k();
        boolean zM85660k2 = c24381ii.m85660k();
        if ((zM85660k || zM85660k2) && !(zM85660k && zM85660k2 && this.f77609g.equals(c24381ii.f77609g))) {
            return false;
        }
        boolean zM85661l = m85661l();
        boolean zM85661l2 = c24381ii.m85661l();
        if (zM85661l || zM85661l2) {
            return zM85661l && zM85661l2 && this.f77610h.equals(c24381ii.f77610h);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m85646b() {
        return this.f77605c;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85642a();
        abstractC24401jb.mo85809a(f77586a);
        if (this.f77600a != null && m85644a()) {
            abstractC24401jb.mo85806a(f77585a);
            abstractC24401jb.mo85810a(this.f77600a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77599a != null && m85647b()) {
            abstractC24401jb.mo85806a(f77587b);
            this.f77599a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77604b != null) {
            abstractC24401jb.mo85806a(f77588c);
            abstractC24401jb.mo85810a(this.f77604b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77605c != null) {
            abstractC24401jb.mo85806a(f77589d);
            abstractC24401jb.mo85810a(this.f77605c);
            abstractC24401jb.mo85815b();
        }
        if (this.f77606d != null && m85653e()) {
            abstractC24401jb.mo85806a(f77590e);
            abstractC24401jb.mo85810a(this.f77606d);
            abstractC24401jb.mo85815b();
        }
        if (this.f77607e != null && m85655f()) {
            abstractC24401jb.mo85806a(f77591f);
            abstractC24401jb.mo85810a(this.f77607e);
            abstractC24401jb.mo85815b();
        }
        if (this.f77608f != null && m85656g()) {
            abstractC24401jb.mo85806a(f77592g);
            abstractC24401jb.mo85810a(this.f77608f);
            abstractC24401jb.mo85815b();
        }
        if (this.f77598a != null && m85657h()) {
            abstractC24401jb.mo85806a(f77593h);
            this.f77598a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (m85658i()) {
            abstractC24401jb.mo85806a(f77594i);
            abstractC24401jb.mo85813a(this.f77603a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77602a != null && m85659j()) {
            abstractC24401jb.mo85806a(f77595j);
            abstractC24401jb.mo85808a(new C24400ja((byte) 11, (byte) 11, this.f77602a.size()));
            for (Map.Entry<String, String> entry : this.f77602a.entrySet()) {
                abstractC24401jb.mo85810a(entry.getKey());
                abstractC24401jb.mo85810a(entry.getValue());
            }
            abstractC24401jb.mo85819d();
            abstractC24401jb.mo85815b();
        }
        if (this.f77609g != null && m85660k()) {
            abstractC24401jb.mo85806a(f77596k);
            abstractC24401jb.mo85810a(this.f77609g);
            abstractC24401jb.mo85815b();
        }
        if (this.f77610h != null && m85661l()) {
            abstractC24401jb.mo85806a(f77597l);
            abstractC24401jb.mo85810a(this.f77610h);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85647b() {
        return this.f77599a != null;
    }

    /* JADX INFO: renamed from: c */
    public String m85648c() {
        return this.f77607e;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85649c() {
        return this.f77604b != null;
    }

    /* JADX INFO: renamed from: d */
    public String m85650d() {
        return this.f77608f;
    }

    /* JADX INFO: renamed from: d */
    public boolean m85651d() {
        return this.f77605c != null;
    }

    /* JADX INFO: renamed from: e */
    public String m85652e() {
        return this.f77609g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m85653e() {
        return this.f77606d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24381ii)) {
            return m85645a((C24381ii) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public String m85654f() {
        return this.f77610h;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85655f() {
        return this.f77607e != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85656g() {
        return this.f77608f != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85657h() {
        return this.f77598a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85658i() {
        return this.f77601a.get(0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m85659j() {
        return this.f77602a != null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m85660k() {
        return this.f77609g != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m85661l() {
        return this.f77610h != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        if (m85644a()) {
            sb.append("debug:");
            String str3 = this.f77600a;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
            z = false;
        } else {
            z = true;
        }
        if (!m85647b()) {
            if (!z) {
            }
            sb.append("id:");
            str = this.f77604b;
            if (str != null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            sb.append(", ");
            sb.append("appId:");
            str2 = this.f77605c;
            if (str2 != null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
            if (m85653e()) {
                sb.append(", ");
                sb.append("packageName:");
                String str4 = this.f77606d;
                if (str4 == null) {
                    sb.append("null");
                } else {
                    sb.append(str4);
                }
            }
            if (m85655f()) {
                sb.append(", ");
                sb.append("topic:");
                String str5 = this.f77607e;
                if (str5 == null) {
                    sb.append("null");
                } else {
                    sb.append(str5);
                }
            }
            if (m85656g()) {
                sb.append(", ");
                sb.append("aliasName:");
                String str6 = this.f77608f;
                if (str6 == null) {
                    sb.append("null");
                } else {
                    sb.append(str6);
                }
            }
            if (m85657h()) {
                sb.append(", ");
                sb.append("message:");
                C24363hr c24363hr = this.f77598a;
                if (c24363hr == null) {
                    sb.append("null");
                } else {
                    sb.append(c24363hr);
                }
            }
            if (m85658i()) {
                sb.append(", ");
                sb.append("needAck:");
                sb.append(this.f77603a);
            }
            if (m85659j()) {
                sb.append(", ");
                sb.append("params:");
                Map<String, String> map = this.f77602a;
                if (map == null) {
                    sb.append("null");
                } else {
                    sb.append(map);
                }
            }
            if (m85660k()) {
                sb.append(", ");
                sb.append("category:");
                String str7 = this.f77609g;
                if (str7 == null) {
                    sb.append("null");
                } else {
                    sb.append(str7);
                }
            }
            if (m85661l()) {
                sb.append(", ");
                sb.append("userAccount:");
                String str8 = this.f77610h;
                if (str8 == null) {
                    sb.append("null");
                } else {
                    sb.append(str8);
                }
            }
            sb.append(")");
            return sb.toString();
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("target:");
        C24366hu c24366hu = this.f77599a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        sb.append(", ");
        sb.append("id:");
        str = this.f77604b;
        if (str != null) {
        }
        sb.append(", ");
        sb.append("appId:");
        str2 = this.f77605c;
        if (str2 != null) {
        }
        if (m85653e()) {
        }
        if (m85655f()) {
        }
        if (m85656g()) {
        }
        if (m85657h()) {
        }
        if (m85658i()) {
        }
        if (m85659j()) {
        }
        if (m85660k()) {
        }
        if (m85661l()) {
        }
        sb.append(")");
        return sb.toString();
    }
}
