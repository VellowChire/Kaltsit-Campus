package com.anythink.core.common.p164n.p179c;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.s */
/* JADX INFO: loaded from: classes2.dex */
final class C5053s {

    /* JADX INFO: renamed from: a */
    static final int f16646a = 8192;

    /* JADX INFO: renamed from: b */
    static final int f16647b = 1024;

    /* JADX INFO: renamed from: c */
    final byte[] f16648c;

    /* JADX INFO: renamed from: d */
    int f16649d;

    /* JADX INFO: renamed from: e */
    int f16650e;

    /* JADX INFO: renamed from: f */
    boolean f16651f;

    /* JADX INFO: renamed from: g */
    boolean f16652g;

    /* JADX INFO: renamed from: h */
    C5053s f16653h;

    /* JADX INFO: renamed from: i */
    C5053s f16654i;

    public C5053s() {
        this.f16648c = new byte[8192];
        this.f16652g = true;
        this.f16651f = false;
    }

    public C5053s(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f16648c = bArr;
        this.f16649d = i;
        this.f16650e = i2;
        this.f16651f = z;
        this.f16652g = z2;
    }

    /* JADX INFO: renamed from: a */
    public final C5053s m13247a() {
        this.f16651f = true;
        return new C5053s(this.f16648c, this.f16649d, this.f16650e, true, false);
    }

    /* JADX INFO: renamed from: b */
    public final C5053s m13251b() {
        return new C5053s((byte[]) this.f16648c.clone(), this.f16649d, this.f16650e, false, true);
    }

    /* JADX INFO: renamed from: c */
    public final C5053s m13252c() {
        C5053s c5053s = this.f16653h;
        C5053s c5053s2 = c5053s != this ? c5053s : null;
        C5053s c5053s3 = this.f16654i;
        c5053s3.f16653h = c5053s;
        this.f16653h.f16654i = c5053s3;
        this.f16653h = null;
        this.f16654i = null;
        return c5053s2;
    }

    /* JADX INFO: renamed from: a */
    public final C5053s m13249a(C5053s c5053s) {
        c5053s.f16654i = this;
        c5053s.f16653h = this.f16653h;
        this.f16653h.f16654i = c5053s;
        this.f16653h = c5053s;
        return c5053s;
    }

    /* JADX INFO: renamed from: a */
    public final C5053s m13248a(int i) {
        C5053s c5053sM13254a;
        if (i <= 0 || i > this.f16650e - this.f16649d) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            c5053sM13254a = m13247a();
        } else {
            c5053sM13254a = C5054t.m13254a();
            System.arraycopy(this.f16648c, this.f16649d, c5053sM13254a.f16648c, 0, i);
        }
        c5053sM13254a.f16650e = c5053sM13254a.f16649d + i;
        this.f16649d += i;
        this.f16654i.m13249a(c5053sM13254a);
        return c5053sM13254a;
    }

    /* JADX INFO: renamed from: d */
    public final void m13253d() {
        C5053s c5053s = this.f16654i;
        if (c5053s == this) {
            throw new IllegalStateException();
        }
        if (c5053s.f16652g) {
            int i = this.f16650e - this.f16649d;
            if (i > (8192 - c5053s.f16650e) + (c5053s.f16651f ? 0 : c5053s.f16649d)) {
                return;
            }
            m13250a(c5053s, i);
            m13252c();
            C5054t.m13255a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13250a(C5053s c5053s, int i) {
        if (!c5053s.f16652g) {
            throw new IllegalArgumentException();
        }
        int i2 = c5053s.f16650e;
        if (i2 + i > 8192) {
            if (c5053s.f16651f) {
                throw new IllegalArgumentException();
            }
            int i3 = c5053s.f16649d;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c5053s.f16648c;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            c5053s.f16650e -= c5053s.f16649d;
            c5053s.f16649d = 0;
        }
        System.arraycopy(this.f16648c, this.f16649d, c5053s.f16648c, c5053s.f16650e, i);
        c5053s.f16650e += i;
        this.f16649d += i;
    }
}
