package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.hn */
/* JADX INFO: loaded from: classes8.dex */
public class C24359hn implements InterfaceC24389iq<C24359hn, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public long f77119a;

    /* JADX INFO: renamed from: a */
    public EnumC24353hh f77120a;

    /* JADX INFO: renamed from: a */
    public String f77121a;

    /* JADX INFO: renamed from: a */
    private BitSet f77122a = new BitSet(1);

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77116a = new C24406jg("DataCollectionItem");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77115a = new C24397iy("", (byte) 10, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77117b = new C24397iy("", (byte) 8, 2);

    /* JADX INFO: renamed from: c */
    private static final C24397iy f77118c = new C24397iy("", (byte) 11, 3);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24359hn c24359hn) {
        int iM85771a;
        int iM85770a;
        int iM85769a;
        if (!getClass().equals(c24359hn.getClass())) {
            return getClass().getName().compareTo(c24359hn.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85196a()).compareTo(Boolean.valueOf(c24359hn.m85196a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85196a() && (iM85769a = C24390ir.m85769a(this.f77119a, c24359hn.f77119a)) != 0) {
            return iM85769a;
        }
        int iCompareTo2 = Boolean.valueOf(m85198b()).compareTo(Boolean.valueOf(c24359hn.m85198b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m85198b() && (iM85770a = C24390ir.m85770a(this.f77120a, c24359hn.f77120a)) != 0) {
            return iM85770a;
        }
        int iCompareTo3 = Boolean.valueOf(m85199c()).compareTo(Boolean.valueOf(c24359hn.m85199c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!m85199c() || (iM85771a = C24390ir.m85771a(this.f77121a, c24359hn.f77121a)) == 0) {
            return 0;
        }
        return iM85771a;
    }

    /* JADX INFO: renamed from: a */
    public C24359hn m85190a(long j) {
        this.f77119a = j;
        m85195a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24359hn m85191a(EnumC24353hh enumC24353hh) {
        this.f77120a = enumC24353hh;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C24359hn m85192a(String str) {
        this.f77121a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m85193a() {
        return this.f77121a;
    }

    /* JADX INFO: renamed from: a */
    public void m85194a() throws C24402jc {
        if (this.f77120a == null) {
            throw new C24402jc("Required field 'collectionType' was not present! Struct: " + toString());
        }
        if (this.f77121a != null) {
            return;
        }
        throw new C24402jc("Required field 'content' was not present! Struct: " + toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo84780a(AbstractC24401jb abstractC24401jb) throws C24402jc {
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
                    if (s == 3 && b == 11) {
                        this.f77121a = abstractC24401jb.mo85798a();
                    } else {
                        C24404je.m85832a(abstractC24401jb, b);
                    }
                } else if (b == 8) {
                    this.f77120a = EnumC24353hh.m85141a(abstractC24401jb.mo85790a());
                }
            } else if (b == 10) {
                this.f77119a = abstractC24401jb.mo85792a();
                m85195a(true);
            }
            abstractC24401jb.mo85822g();
        }
        abstractC24401jb.mo85821f();
        if (m85196a()) {
            m85194a();
            return;
        }
        throw new C24402jc("Required field 'collectedAt' was not found in serialized data! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a */
    public void m85195a(boolean z) {
        this.f77122a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85196a() {
        return this.f77122a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85197a(C24359hn c24359hn) {
        if (c24359hn == null || this.f77119a != c24359hn.f77119a) {
            return false;
        }
        boolean zM85198b = m85198b();
        boolean zM85198b2 = c24359hn.m85198b();
        if ((zM85198b || zM85198b2) && !(zM85198b && zM85198b2 && this.f77120a.equals(c24359hn.f77120a))) {
            return false;
        }
        boolean zM85199c = m85199c();
        boolean zM85199c2 = c24359hn.m85199c();
        if (zM85199c || zM85199c2) {
            return zM85199c && zM85199c2 && this.f77121a.equals(c24359hn.f77121a);
        }
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) throws C24402jc {
        m85194a();
        abstractC24401jb.mo85809a(f77116a);
        abstractC24401jb.mo85806a(f77115a);
        abstractC24401jb.mo85805a(this.f77119a);
        abstractC24401jb.mo85815b();
        if (this.f77120a != null) {
            abstractC24401jb.mo85806a(f77117b);
            abstractC24401jb.mo85804a(this.f77120a.m85142a());
            abstractC24401jb.mo85815b();
        }
        if (this.f77121a != null) {
            abstractC24401jb.mo85806a(f77118c);
            abstractC24401jb.mo85810a(this.f77121a);
            abstractC24401jb.mo85815b();
        }
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m85198b() {
        return this.f77120a != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m85199c() {
        return this.f77121a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24359hn)) {
            return m85197a((C24359hn) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataCollectionItem(");
        sb.append("collectedAt:");
        sb.append(this.f77119a);
        sb.append(", ");
        sb.append("collectionType:");
        EnumC24353hh enumC24353hh = this.f77120a;
        if (enumC24353hh == null) {
            sb.append("null");
        } else {
            sb.append(enumC24353hh);
        }
        sb.append(", ");
        sb.append("content:");
        String str = this.f77121a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }
}
