package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: renamed from: com.xiaomi.push.hx */
/* JADX INFO: loaded from: classes8.dex */
public class C24369hx implements InterfaceC24389iq<C24369hx, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public int f77356a;

    /* JADX INFO: renamed from: a */
    private BitSet f77357a = new BitSet(2);

    /* JADX INFO: renamed from: b */
    public int f77358b;

    /* JADX INFO: renamed from: a */
    private static final C24406jg f77354a = new C24406jg("XmPushActionCheckClientInfo");

    /* JADX INFO: renamed from: a */
    private static final C24397iy f77353a = new C24397iy("", (byte) 8, 1);

    /* JADX INFO: renamed from: b */
    private static final C24397iy f77355b = new C24397iy("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24369hx c24369hx) {
        int iM85768a;
        int iM85768a2;
        if (!getClass().equals(c24369hx.getClass())) {
            return getClass().getName().compareTo(c24369hx.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m85378a()).compareTo(Boolean.valueOf(c24369hx.m85378a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m85378a() && (iM85768a2 = C24390ir.m85768a(this.f77356a, c24369hx.f77356a)) != 0) {
            return iM85768a2;
        }
        int iCompareTo2 = Boolean.valueOf(m85382b()).compareTo(Boolean.valueOf(c24369hx.m85382b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!m85382b() || (iM85768a = C24390ir.m85768a(this.f77358b, c24369hx.f77358b)) == 0) {
            return 0;
        }
        return iM85768a;
    }

    /* JADX INFO: renamed from: a */
    public C24369hx m85375a(int i) {
        this.f77356a = i;
        m85377a(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m85376a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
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
                if (s == 2 && b == 8) {
                    this.f77358b = abstractC24401jb.mo85790a();
                    m85381b(true);
                } else {
                    C24404je.m85832a(abstractC24401jb, b);
                }
            } else if (b == 8) {
                this.f77356a = abstractC24401jb.mo85790a();
                m85377a(true);
            }
            abstractC24401jb.mo85822g();
        }
        abstractC24401jb.mo85821f();
        if (!m85378a()) {
            throw new C24402jc("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        }
        if (m85382b()) {
            m85376a();
            return;
        }
        throw new C24402jc("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
    }

    /* JADX INFO: renamed from: a */
    public void m85377a(boolean z) {
        this.f77357a.set(0, z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85378a() {
        return this.f77357a.get(0);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85379a(C24369hx c24369hx) {
        return c24369hx != null && this.f77356a == c24369hx.f77356a && this.f77358b == c24369hx.f77358b;
    }

    /* JADX INFO: renamed from: b */
    public C24369hx m85380b(int i) {
        this.f77358b = i;
        m85381b(true);
        return this;
    }

    @Override // com.xiaomi.push.InterfaceC24389iq
    /* JADX INFO: renamed from: b */
    public void mo84786b(AbstractC24401jb abstractC24401jb) {
        m85376a();
        abstractC24401jb.mo85809a(f77354a);
        abstractC24401jb.mo85806a(f77353a);
        abstractC24401jb.mo85804a(this.f77356a);
        abstractC24401jb.mo85815b();
        abstractC24401jb.mo85806a(f77355b);
        abstractC24401jb.mo85804a(this.f77358b);
        abstractC24401jb.mo85815b();
        abstractC24401jb.mo85817c();
        abstractC24401jb.mo85802a();
    }

    /* JADX INFO: renamed from: b */
    public void m85381b(boolean z) {
        this.f77357a.set(1, z);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85382b() {
        return this.f77357a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C24369hx)) {
            return m85379a((C24369hx) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f77356a + ", pluginConfigVersion:" + this.f77358b + ")";
    }
}
