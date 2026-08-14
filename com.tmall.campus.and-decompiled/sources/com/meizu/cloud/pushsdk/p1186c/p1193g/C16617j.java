package com.meizu.cloud.pushsdk.p1186c.p1193g;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C16617j {

    /* JADX INFO: renamed from: a */
    public final byte[] f61852a;

    /* JADX INFO: renamed from: b */
    public int f61853b;

    /* JADX INFO: renamed from: c */
    public int f61854c;

    /* JADX INFO: renamed from: d */
    public boolean f61855d;

    /* JADX INFO: renamed from: e */
    public final boolean f61856e;

    /* JADX INFO: renamed from: f */
    public C16617j f61857f;

    /* JADX INFO: renamed from: g */
    public C16617j f61858g;

    public C16617j() {
        this.f61852a = new byte[2048];
        this.f61856e = true;
        this.f61855d = false;
    }

    public C16617j(C16617j c16617j) {
        this(c16617j.f61852a, c16617j.f61853b, c16617j.f61854c);
    }

    public C16617j(byte[] bArr, int i, int i2) {
        this.f61852a = bArr;
        this.f61853b = i;
        this.f61854c = i2;
        this.f61856e = false;
        this.f61855d = true;
    }

    /* JADX INFO: renamed from: a */
    public C16617j m72760a() {
        C16617j c16617j = this.f61857f;
        C16617j c16617j2 = c16617j != this ? c16617j : null;
        C16617j c16617j3 = this.f61858g;
        c16617j3.f61857f = c16617j;
        this.f61857f.f61858g = c16617j3;
        this.f61857f = null;
        this.f61858g = null;
        return c16617j2;
    }

    /* JADX INFO: renamed from: a */
    public C16617j m72761a(int i) {
        if (i <= 0 || i > this.f61854c - this.f61853b) {
            throw new IllegalArgumentException();
        }
        C16617j c16617j = new C16617j(this);
        c16617j.f61854c = c16617j.f61853b + i;
        this.f61853b += i;
        this.f61858g.m72762a(c16617j);
        return c16617j;
    }

    /* JADX INFO: renamed from: a */
    public C16617j m72762a(C16617j c16617j) {
        c16617j.f61858g = this;
        c16617j.f61857f = this.f61857f;
        this.f61857f.f61858g = c16617j;
        this.f61857f = c16617j;
        return c16617j;
    }

    /* JADX INFO: renamed from: a */
    public void m72763a(C16617j c16617j, int i) {
        if (!c16617j.f61856e) {
            throw new IllegalArgumentException();
        }
        int i2 = c16617j.f61854c;
        if (i2 + i > 2048) {
            if (c16617j.f61855d) {
                throw new IllegalArgumentException();
            }
            int i3 = c16617j.f61853b;
            if ((i2 + i) - i3 > 2048) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c16617j.f61852a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            c16617j.f61854c -= c16617j.f61853b;
            c16617j.f61853b = 0;
        }
        System.arraycopy(this.f61852a, this.f61853b, c16617j.f61852a, c16617j.f61854c, i);
        c16617j.f61854c += i;
        this.f61853b += i;
    }

    /* JADX INFO: renamed from: b */
    public void m72764b() {
        C16617j c16617j = this.f61858g;
        if (c16617j == this) {
            throw new IllegalStateException();
        }
        if (c16617j.f61856e) {
            int i = this.f61854c - this.f61853b;
            if (i > (2048 - c16617j.f61854c) + (c16617j.f61855d ? 0 : c16617j.f61853b)) {
                return;
            }
            m72763a(c16617j, i);
            m72760a();
            C16618k.m72766a(this);
        }
    }
}
