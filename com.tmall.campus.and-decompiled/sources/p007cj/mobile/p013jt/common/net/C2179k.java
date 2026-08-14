package p007cj.mobile.p013jt.common.net;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.k */
/* JADX INFO: loaded from: classes.dex */
public class C2179k {

    /* JADX INFO: renamed from: a */
    public InterfaceC2180l f3074a;

    /* JADX INFO: renamed from: b */
    public InterfaceC2172d f3075b;

    /* JADX INFO: renamed from: c */
    public boolean f3076c;

    public C2179k() {
        this.f3074a = null;
        this.f3075b = null;
        this.f3076c = false;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC2180l mo1356a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC2180l m1357b() {
        try {
            if (this.f3074a == null && !this.f3076c) {
                this.f3076c = true;
                this.f3074a = mo1356a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3074a;
    }

    public C2179k(InterfaceC2180l interfaceC2180l, InterfaceC2172d interfaceC2172d, int i, int i2) {
        this.f3076c = false;
        this.f3074a = interfaceC2180l;
        this.f3075b = interfaceC2172d;
    }

    public C2179k(InterfaceC2180l interfaceC2180l, InterfaceC2172d interfaceC2172d) {
        this(interfaceC2180l, interfaceC2172d, 10000, 10000);
    }
}
