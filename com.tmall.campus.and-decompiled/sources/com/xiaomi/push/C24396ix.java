package com.xiaomi.push;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.xiaomi.push.ix */
/* JADX INFO: loaded from: classes8.dex */
public class C24396ix extends AbstractC24401jb {

    /* JADX INFO: renamed from: a */
    public static final C24406jg f77737a = new C24406jg();

    /* JADX INFO: renamed from: a */
    public int f77738a;

    /* JADX INFO: renamed from: a */
    public boolean f77739a;

    /* JADX INFO: renamed from: a */
    public byte[] f77740a;

    /* JADX INFO: renamed from: b */
    public boolean f77741b;

    /* JADX INFO: renamed from: b */
    public byte[] f77742b;

    /* JADX INFO: renamed from: c */
    public boolean f77743c;

    /* JADX INFO: renamed from: c */
    public byte[] f77744c;

    /* JADX INFO: renamed from: d */
    public byte[] f77745d;

    /* JADX INFO: renamed from: e */
    public byte[] f77746e;

    /* JADX INFO: renamed from: f */
    public byte[] f77747f;

    /* JADX INFO: renamed from: g */
    public byte[] f77748g;

    /* JADX INFO: renamed from: h */
    public byte[] f77749h;

    /* JADX INFO: renamed from: com.xiaomi.push.ix$a */
    public static class a implements InterfaceC24403jd {

        /* JADX INFO: renamed from: a */
        protected int f77750a;

        /* JADX INFO: renamed from: a */
        protected boolean f77751a;

        /* JADX INFO: renamed from: b */
        protected boolean f77752b;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f77751a = z;
            this.f77752b = z2;
            this.f77750a = i;
        }

        @Override // com.xiaomi.push.InterfaceC24403jd
        /* JADX INFO: renamed from: a */
        public AbstractC24401jb mo85826a(AbstractC24411jl abstractC24411jl) {
            C24396ix c24396ix = new C24396ix(abstractC24411jl, this.f77751a, this.f77752b);
            int i = this.f77750a;
            if (i != 0) {
                c24396ix.m85816b(i);
            }
            return c24396ix;
        }
    }

    public C24396ix(AbstractC24411jl abstractC24411jl, boolean z, boolean z2) {
        super(abstractC24411jl);
        this.f77743c = false;
        this.f77740a = new byte[1];
        this.f77742b = new byte[2];
        this.f77744c = new byte[4];
        this.f77745d = new byte[8];
        this.f77746e = new byte[1];
        this.f77747f = new byte[2];
        this.f77748g = new byte[4];
        this.f77749h = new byte[8];
        this.f77739a = z;
        this.f77741b = z2;
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public byte mo85788a() throws C24394iv {
        if (((AbstractC24401jb) this).f77766a.mo85841b() < 1) {
            m85791a(this.f77746e, 0, 1);
            return this.f77746e[0];
        }
        byte b = ((AbstractC24401jb) this).f77766a.mo85840a()[((AbstractC24401jb) this).f77766a.mo85837a()];
        ((AbstractC24401jb) this).f77766a.mo85838a(1);
        return b;
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public double mo85789a() {
        return Double.longBitsToDouble(mo85792a());
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public int mo85790a() throws C24394iv {
        int iMo85837a;
        byte[] bArrMo85840a = this.f77748g;
        if (((AbstractC24401jb) this).f77766a.mo85841b() >= 4) {
            bArrMo85840a = ((AbstractC24401jb) this).f77766a.mo85840a();
            iMo85837a = ((AbstractC24401jb) this).f77766a.mo85837a();
            ((AbstractC24401jb) this).f77766a.mo85838a(4);
        } else {
            m85791a(this.f77748g, 0, 4);
            iMo85837a = 0;
        }
        return (bArrMo85840a[iMo85837a + 3] & 255) | ((bArrMo85840a[iMo85837a] & 255) << 24) | ((bArrMo85840a[iMo85837a + 1] & 255) << 16) | ((bArrMo85840a[iMo85837a + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public final int m85791a(byte[] bArr, int i, int i2) throws C24394iv {
        m85818c(i2);
        return ((AbstractC24401jb) this).f77766a.m85843b(bArr, i, i2);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public long mo85792a() throws C24394iv {
        int iMo85837a;
        byte[] bArrMo85840a = this.f77749h;
        if (((AbstractC24401jb) this).f77766a.mo85841b() >= 8) {
            bArrMo85840a = ((AbstractC24401jb) this).f77766a.mo85840a();
            iMo85837a = ((AbstractC24401jb) this).f77766a.mo85837a();
            ((AbstractC24401jb) this).f77766a.mo85838a(8);
        } else {
            m85791a(this.f77749h, 0, 8);
            iMo85837a = 0;
        }
        return ((long) (bArrMo85840a[iMo85837a + 7] & 255)) | (((long) (bArrMo85840a[iMo85837a] & 255)) << 56) | (((long) (bArrMo85840a[iMo85837a + 1] & 255)) << 48) | (((long) (bArrMo85840a[iMo85837a + 2] & 255)) << 40) | (((long) (bArrMo85840a[iMo85837a + 3] & 255)) << 32) | (((long) (bArrMo85840a[iMo85837a + 4] & 255)) << 24) | (((long) (bArrMo85840a[iMo85837a + 5] & 255)) << 16) | (((long) (bArrMo85840a[iMo85837a + 6] & 255)) << 8);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24397iy mo85793a() throws C24394iv {
        byte bMo85788a = mo85788a();
        return new C24397iy("", bMo85788a, bMo85788a == 0 ? (short) 0 : mo85801a());
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24398iz mo85794a() {
        return new C24398iz(mo85788a(), mo85790a());
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24400ja mo85795a() {
        return new C24400ja(mo85788a(), mo85788a(), mo85790a());
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24405jf mo85796a() {
        return new C24405jf(mo85788a(), mo85790a());
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public C24406jg mo85797a() {
        return f77737a;
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public String mo85798a() throws C24394iv {
        int iMo85790a = mo85790a();
        if (((AbstractC24401jb) this).f77766a.mo85841b() < iMo85790a) {
            return m85799a(iMo85790a);
        }
        try {
            String str = new String(((AbstractC24401jb) this).f77766a.mo85840a(), ((AbstractC24401jb) this).f77766a.mo85837a(), iMo85790a, "UTF-8");
            ((AbstractC24401jb) this).f77766a.mo85838a(iMo85790a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new C24394iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    /* JADX INFO: renamed from: a */
    public String m85799a(int i) throws C24394iv {
        try {
            m85818c(i);
            byte[] bArr = new byte[i];
            ((AbstractC24401jb) this).f77766a.m85843b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new C24394iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo85800a() throws C24394iv {
        int iMo85790a = mo85790a();
        m85818c(iMo85790a);
        if (((AbstractC24401jb) this).f77766a.mo85841b() >= iMo85790a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((AbstractC24401jb) this).f77766a.mo85840a(), ((AbstractC24401jb) this).f77766a.mo85837a(), iMo85790a);
            ((AbstractC24401jb) this).f77766a.mo85838a(iMo85790a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo85790a];
        ((AbstractC24401jb) this).f77766a.m85843b(bArr, 0, iMo85790a);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public short mo85801a() throws C24394iv {
        int iMo85837a;
        byte[] bArrMo85840a = this.f77747f;
        if (((AbstractC24401jb) this).f77766a.mo85841b() >= 2) {
            bArrMo85840a = ((AbstractC24401jb) this).f77766a.mo85840a();
            iMo85837a = ((AbstractC24401jb) this).f77766a.mo85837a();
            ((AbstractC24401jb) this).f77766a.mo85838a(2);
        } else {
            m85791a(this.f77747f, 0, 2);
            iMo85837a = 0;
        }
        return (short) ((bArrMo85840a[iMo85837a + 1] & 255) | ((bArrMo85840a[iMo85837a] & 255) << 8));
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85802a() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85803a(byte b) {
        byte[] bArr = this.f77740a;
        bArr[0] = b;
        ((AbstractC24401jb) this).f77766a.mo85835a(bArr, 0, 1);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85804a(int i) {
        byte[] bArr = this.f77744c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        ((AbstractC24401jb) this).f77766a.mo85835a(bArr, 0, 4);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85805a(long j) {
        byte[] bArr = this.f77745d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        ((AbstractC24401jb) this).f77766a.mo85835a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85806a(C24397iy c24397iy) {
        mo85803a(c24397iy.f77753a);
        mo85812a(c24397iy.f77755a);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85807a(C24398iz c24398iz) {
        mo85803a(c24398iz.f77756a);
        mo85804a(c24398iz.f77757a);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85808a(C24400ja c24400ja) {
        mo85803a(c24400ja.f77763a);
        mo85803a(c24400ja.f77765b);
        mo85804a(c24400ja.f77764a);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85809a(C24406jg c24406jg) {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85810a(String str) throws C24394iv {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo85804a(bytes.length);
            ((AbstractC24401jb) this).f77766a.mo85835a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new C24394iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85811a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo85804a(iLimit);
        ((AbstractC24401jb) this).f77766a.mo85835a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85812a(short s) {
        byte[] bArr = this.f77742b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        ((AbstractC24401jb) this).f77766a.mo85835a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public void mo85813a(boolean z) {
        mo85803a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: a */
    public boolean mo85814a() {
        return mo85788a() == 1;
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: b */
    public void mo85815b() {
    }

    /* JADX INFO: renamed from: b */
    public void m85816b(int i) {
        this.f77738a = i;
        this.f77743c = true;
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: c */
    public void mo85817c() {
        mo85803a((byte) 0);
    }

    /* JADX INFO: renamed from: c */
    public void m85818c(int i) throws C24394iv {
        if (i < 0) {
            throw new C24394iv("Negative length: " + i);
        }
        if (this.f77743c) {
            int i2 = this.f77738a - i;
            this.f77738a = i2;
            if (i2 >= 0) {
                return;
            }
            throw new C24394iv("Message length exceeded: " + i);
        }
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: d */
    public void mo85819d() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: e */
    public void mo85820e() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: f */
    public void mo85821f() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: g */
    public void mo85822g() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: h */
    public void mo85823h() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: i */
    public void mo85824i() {
    }

    @Override // com.xiaomi.push.AbstractC24401jb
    /* JADX INFO: renamed from: j */
    public void mo85825j() {
    }
}
