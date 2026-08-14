package com.smartdigimkt.p1328g0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: renamed from: com.smartdigimkt.g0.h0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17916h0 implements InterfaceC17909e {

    /* JADX INFO: renamed from: g */
    public int f66336g;

    /* JADX INFO: renamed from: h */
    public C17914g0 f66337h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f66338i;

    /* JADX INFO: renamed from: j */
    public ShortBuffer f66339j;

    /* JADX INFO: renamed from: k */
    public ByteBuffer f66340k;

    /* JADX INFO: renamed from: l */
    public long f66341l;

    /* JADX INFO: renamed from: m */
    public long f66342m;

    /* JADX INFO: renamed from: n */
    public boolean f66343n;

    /* JADX INFO: renamed from: d */
    public float f66333d = 1.0f;

    /* JADX INFO: renamed from: e */
    public float f66334e = 1.0f;

    /* JADX INFO: renamed from: b */
    public int f66331b = -1;

    /* JADX INFO: renamed from: c */
    public int f66332c = -1;

    /* JADX INFO: renamed from: f */
    public int f66335f = -1;

    public C17916h0() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66338i = byteBuffer;
        this.f66339j = byteBuffer.asShortBuffer();
        this.f66340k = byteBuffer;
        this.f66336g = -1;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        if (i3 != 2) {
            throw new C17907d(i, i2, i3);
        }
        int i4 = this.f66336g;
        if (i4 == -1) {
            i4 = i;
        }
        if (this.f66332c == i && this.f66331b == i2 && this.f66335f == i4) {
            return false;
        }
        this.f66332c = i;
        this.f66331b = i2;
        this.f66335f = i4;
        this.f66337h = null;
        return true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        return this.f66332c != -1 && (Math.abs(this.f66333d - 1.0f) >= 0.01f || Math.abs(this.f66334e - 1.0f) >= 0.01f || this.f66335f != this.f66332c);
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66335f;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        int i;
        C17914g0 c17914g0 = this.f66337h;
        if (c17914g0 == null) {
            throw new IllegalStateException();
        }
        int i2 = c17914g0.f66317k;
        float f = c17914g0.f66309c;
        float f2 = c17914g0.f66310d;
        int i3 = c17914g0.f66319m + ((int) ((((i2 / (f / f2)) + c17914g0.f66321o) / (c17914g0.f66311e * f2)) + 0.5f));
        c17914g0.f66316j = c17914g0.m76910b(c17914g0.f66316j, i2, (c17914g0.f66314h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = c17914g0.f66314h * 2;
            int i5 = c17914g0.f66308b;
            if (i4 >= i * i5) {
                break;
            }
            c17914g0.f66316j[(i5 * i2) + i4] = 0;
            i4++;
        }
        c17914g0.f66317k = i + c17914g0.f66317k;
        c17914g0.m76908a();
        if (c17914g0.f66319m > i3) {
            c17914g0.f66319m = i3;
        }
        c17914g0.f66317k = 0;
        c17914g0.f66324r = 0;
        c17914g0.f66321o = 0;
        this.f66343n = true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        return this.f66331b;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        if (mo76889b()) {
            C17914g0 c17914g0 = this.f66337h;
            if (c17914g0 == null) {
                this.f66337h = new C17914g0(this.f66332c, this.f66331b, this.f66333d, this.f66334e, this.f66335f);
            } else {
                c17914g0.f66317k = 0;
                c17914g0.f66319m = 0;
                c17914g0.f66321o = 0;
                c17914g0.f66322p = 0;
                c17914g0.f66323q = 0;
                c17914g0.f66324r = 0;
                c17914g0.f66325s = 0;
                c17914g0.f66326t = 0;
                c17914g0.f66327u = 0;
                c17914g0.f66328v = 0;
            }
        }
        this.f66340k = InterfaceC17909e.f66280a;
        this.f66341l = 0L;
        this.f66342m = 0L;
        this.f66343n = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        C17914g0 c17914g0;
        return this.f66343n && ((c17914g0 = this.f66337h) == null || c17914g0.f66319m == 0);
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        this.f66333d = 1.0f;
        this.f66334e = 1.0f;
        this.f66331b = -1;
        this.f66332c = -1;
        this.f66335f = -1;
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66338i = byteBuffer;
        this.f66339j = byteBuffer.asShortBuffer();
        this.f66340k = byteBuffer;
        this.f66336g = -1;
        this.f66337h = null;
        this.f66341l = 0L;
        this.f66342m = 0L;
        this.f66343n = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final void mo76887a(ByteBuffer byteBuffer) {
        if (this.f66337h != null) {
            if (byteBuffer.hasRemaining()) {
                ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                int iRemaining = byteBuffer.remaining();
                this.f66341l += (long) iRemaining;
                C17914g0 c17914g0 = this.f66337h;
                c17914g0.getClass();
                int iRemaining2 = shortBufferAsShortBuffer.remaining();
                int i = c17914g0.f66308b;
                int i2 = iRemaining2 / i;
                short[] sArrM76910b = c17914g0.m76910b(c17914g0.f66316j, c17914g0.f66317k, i2);
                c17914g0.f66316j = sArrM76910b;
                shortBufferAsShortBuffer.get(sArrM76910b, c17914g0.f66317k * c17914g0.f66308b, ((i * i2) * 2) / 2);
                c17914g0.f66317k += i2;
                c17914g0.m76908a();
                byteBuffer.position(byteBuffer.position() + iRemaining);
            }
            int i3 = this.f66337h.f66319m * this.f66331b * 2;
            if (i3 > 0) {
                if (this.f66338i.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.f66338i = byteBufferOrder;
                    this.f66339j = byteBufferOrder.asShortBuffer();
                } else {
                    this.f66338i.clear();
                    this.f66339j.clear();
                }
                C17914g0 c17914g02 = this.f66337h;
                ShortBuffer shortBuffer = this.f66339j;
                c17914g02.getClass();
                int iMin = Math.min(shortBuffer.remaining() / c17914g02.f66308b, c17914g02.f66319m);
                shortBuffer.put(c17914g02.f66318l, 0, c17914g02.f66308b * iMin);
                int i4 = c17914g02.f66319m - iMin;
                c17914g02.f66319m = i4;
                short[] sArr = c17914g02.f66318l;
                int i5 = c17914g02.f66308b;
                System.arraycopy(sArr, iMin * i5, sArr, 0, i4 * i5);
                this.f66342m += (long) i3;
                this.f66338i.limit(i3);
                this.f66340k = this.f66338i;
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66340k;
        this.f66340k = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
