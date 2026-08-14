package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.ib */
/* JADX INFO: loaded from: classes8.dex */
public class C24374ib implements InterfaceC24389iq<C24374ib, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public EnumC24351hf f77424a;

    /* JADX INFO: renamed from: a */
    public C24364hs f77425a;

    /* JADX INFO: renamed from: a */
    public C24366hu f77426a;

    /* JADX INFO: renamed from: a */
    public String f77427a;

    /* JADX INFO: renamed from: a */
    public ByteBuffer f77428a;

    /* JADX INFO: renamed from: b */
    public String f77431b;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77416a = new C24406jg("XmPushActionContainer");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77415a = new C24397iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77417b = new C24397iy("", (byte) 2, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77418c = new C24397iy("", (byte) 2, 3);

    /* JADX INFO: renamed from: d */
    private static final C24397iy f77419d = new C24397iy("", (byte) 11, 4);

    /* JADX INFO: renamed from: e */
    private static final C24397iy f77420e = new C24397iy("", (byte) 11, 5);

    /* JADX INFO: renamed from: f */
    private static final C24397iy f77421f = new C24397iy("", (byte) 11, 6);

    /* JADX INFO: renamed from: g */
    private static final C24397iy f77422g = new C24397iy("", (byte) 12, 7);

    /* JADX INFO: renamed from: h */
    private static final C24397iy f77423h = new C24397iy("", (byte) 12, 8);

    /* JADX INFO: renamed from: a */
    private BitSet f77429a = new BitSet(2);

    /* JADX INFO: renamed from: a */
    public boolean f77430a = true;

    /* JADX INFO: renamed from: b */
    public boolean f77432b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24374ib c24374ib) {
        int iM85770a;
        int iM85770a2;
        int iM85771a;
        int iM85771a2;
        int iM85770a3;
        int iM85777a;
        int iM85777a2;
        int iM85770a4;
        if (!getClass().equals(c24374ib.getClass())) {
            return getClass().getName().compareTo(c24374ib.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85482a()).compareTo(Boolean.valueOf(c24374ib.m85482a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85482a() && (iM85770a4 = C24390ir.m85770a(this.f77424a, c24374ib.f77424a)) != 0) {
            return iM85770a4;
        }
        int iCompareTo2 = Boolean.valueOf(m85490c()).compareTo(Boolean.valueOf(c24374ib.m85490c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85490c() && (iM85777a2 = C24390ir.m85777a(this.f77430a, c24374ib.f77430a)) != 0) {
            return iM85777a2;
        }
        int iCompareTo3 = Boolean.valueOf(m85491d()).compareTo(Boolean.valueOf(c24374ib.m85491d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m85491d() && (iM85777a = C24390ir.m85777a(this.f77432b, c24374ib.f77432b)) != 0) {
            return iM85777a;
        }
        int iCompareTo4 = Boolean.valueOf(m85492e()).compareTo(Boolean.valueOf(c24374ib.m85492e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m85492e() && (iM85770a3 = C24390ir.m85770a(this.f77428a, c24374ib.f77428a)) != 0) {
            return iM85770a3;
        }
        int iCompareTo5 = Boolean.valueOf(m85493f()).compareTo(Boolean.valueOf(c24374ib.m85493f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m85493f() && (iM85771a2 = C24390ir.m85771a(this.f77427a, c24374ib.f77427a)) != 0) {
            return iM85771a2;
        }
        int iCompareTo6 = Boolean.valueOf(m85494g()).compareTo(Boolean.valueOf(c24374ib.m85494g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m85494g() && (iM85771a = C24390ir.m85771a(this.f77431b, c24374ib.f77431b)) != 0) {
            return iM85771a;
        }
        int iCompareTo7 = Boolean.valueOf(m85495h()).compareTo(Boolean.valueOf(c24374ib.m85495h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (m85495h() && (iM85770a2 = C24390ir.m85770a(this.f77426a, c24374ib.f77426a)) != 0) {
            return iM85770a2;
        }
        int iCompareTo8 = Boolean.valueOf(m85496i()).compareTo(Boolean.valueOf(c24374ib.m85496i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!m85496i() || (iM85770a = C24390ir.m85770a(this.f77425a, c24374ib.f77425a)) == 0) {
            return 0;
        }
        return iM85770a;
    }

    /* JADX INFO: renamed from: a */
    public EnumC24351hf m85471a() {
        return this.f77424a;
    }

    /* JADX INFO: renamed from: a */
    public C24364hs m85472a() {
        return this.f77425a;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85473a(EnumC24351hf enumC24351hf) {
        this.f77424a = enumC24351hf;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85474a(C24364hs c24364hs) {
        this.f77425a = c24364hs;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85475a(C24366hu c24366hu) {
        this.f77426a = c24366hu;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85476a(String str) {
        this.f77427a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85477a(ByteBuffer byteBuffer) {
        this.f77428a = byteBuffer;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24374ib m85478a(boolean z) {
        this.f77430a = z;
        m85481a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85479a() {
        return this.f77427a;
    }

    /* JADX INFO: renamed from: a */
    public void m85480a() throws C24402jc {
        if (this.f77424a == null) {
            throw new C24402jc("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f77428a == null) {
            throw new C24402jc("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f77426a != null) {
            return;
        }
        throw new C24402jc("Required field 'target' was not present! Struct: " + toString());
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
                if (!m85490c()) {
                    throw new C24402jc("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (m85491d()) {
                    m85480a();
                    return;
                }
                throw new C24402jc("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
            }
            switch (c24397iyMo85793a.f77755a) {
                case 1:
                    if (b == 8) {
                        this.f77424a = EnumC24351hf.m85138a(abstractC24401jb.mo85790a());
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 2:
                    if (b == 2) {
                        this.f77430a = abstractC24401jb.mo85814a();
                        m85481a(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 3:
                    if (b == 2) {
                        this.f77432b = abstractC24401jb.mo85814a();
                        m85488b(true);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 4:
                    if (b == 11) {
                        this.f77428a = abstractC24401jb.mo85800a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 5:
                    if (b == 11) {
                        this.f77427a = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 6:
                    if (b == 11) {
                        this.f77431b = abstractC24401jb.mo85798a();
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 7:
                    if (b == 12) {
                        C24366hu c24366hu = new C24366hu();
                        this.f77426a = c24366hu;
                        c24366hu.mo84780a(abstractC24401jb);
                        continue;
                    }
                    abstractC24401jb.mo85822g();
                    break;
                case 8:
                    if (b == 12) {
                        C24364hs c24364hs = new C24364hs();
                        this.f77425a = c24364hs;
                        c24364hs.mo84780a(abstractC24401jb);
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
    public void m85481a(boolean z) {
        this.f77429a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85482a() {
        return this.f77424a != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85483a(C24374ib c24374ib) {
        if (c24374ib == null) {
            return false;
        }
        boolean zM85482a = m85482a();
        boolean zM85482a2 = c24374ib.m85482a();
        if (((zM85482a || zM85482a2) && (!zM85482a || !zM85482a2 || !this.f77424a.equals(c24374ib.f77424a))) || this.f77430a != c24374ib.f77430a || this.f77432b != c24374ib.f77432b) {
            return false;
        }
        boolean zM85492e = m85492e();
        boolean zM85492e2 = c24374ib.m85492e();
        if ((zM85492e || zM85492e2) && !(zM85492e && zM85492e2 && this.f77428a.equals(c24374ib.f77428a))) {
            return false;
        }
        boolean zM85493f = m85493f();
        boolean zM85493f2 = c24374ib.m85493f();
        if ((zM85493f || zM85493f2) && !(zM85493f && zM85493f2 && this.f77427a.equals(c24374ib.f77427a))) {
            return false;
        }
        boolean zM85494g = m85494g();
        boolean zM85494g2 = c24374ib.m85494g();
        if ((zM85494g || zM85494g2) && !(zM85494g && zM85494g2 && this.f77431b.equals(c24374ib.f77431b))) {
            return false;
        }
        boolean zM85495h = m85495h();
        boolean zM85495h2 = c24374ib.m85495h();
        if ((zM85495h || zM85495h2) && !(zM85495h && zM85495h2 && this.f77426a.m85309a(c24374ib.f77426a))) {
            return false;
        }
        boolean zM85496i = m85496i();
        boolean zM85496i2 = c24374ib.m85496i();
        if (zM85496i || zM85496i2) {
            return zM85496i && zM85496i2 && this.f77425a.m85273a(c24374ib.f77425a);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m85484a() {
        m85477a(C24390ir.m85780a(this.f77428a));
        return this.f77428a.array();
    }

    /* JADX INFO: renamed from: b */
    public C24374ib m85485b(String str) {
        this.f77431b = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C24374ib m85486b(boolean z) {
        this.f77432b = z;
        m85488b(true);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m85487b() {
        return this.f77431b;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85480a();
        abstractC24401jb.mo85809a(f77416a);
        if (this.f77424a != null) {
            abstractC24401jb.mo85806a(f77415a);
            abstractC24401jb.mo85804a(this.f77424a.m85139a());
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85806a(f77417b);
        abstractC24401jb.mo85813a(this.f77430a);
        abstractC24401jb.mo85815b();
        abstractC24401jb.mo85806a(f77418c);
        abstractC24401jb.mo85813a(this.f77432b);
        abstractC24401jb.mo85815b();
        if (this.f77428a != null) {
            abstractC24401jb.mo85806a(f77419d);
            abstractC24401jb.mo85811a(this.f77428a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77427a != null && m85493f()) {
            abstractC24401jb.mo85806a(f77420e);
            abstractC24401jb.mo85810a(this.f77427a);
            abstractC24401jb.mo85815b();
        }
        if (this.f77431b != null && m85494g()) {
            abstractC24401jb.mo85806a(f77421f);
            abstractC24401jb.mo85810a(this.f77431b);
            abstractC24401jb.mo85815b();
        }
        if (this.f77426a != null) {
            abstractC24401jb.mo85806a(f77422g);
            this.f77426a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        if (this.f77425a != null && m85496i()) {
            abstractC24401jb.mo85806a(f77423h);
            this.f77425a.mo84786b(abstractC24401jb);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85488b(boolean z) {
        this.f77429a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85489b() {
        return this.f77430a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85490c() {
        return this.f77429a.get(0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m85491d() {
        return this.f77429a.get(1);
    }

    /* JADX INFO: renamed from: e */
    public boolean m85492e() {
        return this.f77428a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24374ib)) {
            return m85483a((C24374ib) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m85493f() {
        return this.f77427a != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m85494g() {
        return this.f77431b != null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m85495h() {
        return this.f77426a != null;
    }

    public int hashCode() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m85496i() {
        return this.f77425a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        EnumC24351hf enumC24351hf = this.f77424a;
        if (enumC24351hf == null) {
            sb.append("null");
        } else {
            sb.append(enumC24351hf);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f77430a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f77432b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f77428a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            C24390ir.m85781a(byteBuffer, sb);
        }
        if (m85493f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f77427a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (m85494g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f77431b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        C24366hu c24366hu = this.f77426a;
        if (c24366hu == null) {
            sb.append("null");
        } else {
            sb.append(c24366hu);
        }
        if (m85496i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            C24364hs c24364hs = this.f77425a;
            if (c24364hs == null) {
                sb.append("null");
            } else {
                sb.append(c24364hs);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
