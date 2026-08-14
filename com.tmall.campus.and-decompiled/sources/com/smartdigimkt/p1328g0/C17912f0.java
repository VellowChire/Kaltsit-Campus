package com.smartdigimkt.p1328g0;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.smartdigimkt.g0.f0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17912f0 implements InterfaceC17909e {

    /* JADX INFO: renamed from: b */
    public int f66289b;

    /* JADX INFO: renamed from: c */
    public int f66290c;

    /* JADX INFO: renamed from: d */
    public int f66291d;

    /* JADX INFO: renamed from: e */
    public boolean f66292e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f66293f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f66294g;

    /* JADX INFO: renamed from: h */
    public boolean f66295h;

    /* JADX INFO: renamed from: i */
    public byte[] f66296i;

    /* JADX INFO: renamed from: j */
    public byte[] f66297j;

    /* JADX INFO: renamed from: k */
    public int f66298k;

    /* JADX INFO: renamed from: l */
    public int f66299l;

    /* JADX INFO: renamed from: m */
    public int f66300m;

    /* JADX INFO: renamed from: n */
    public boolean f66301n;

    /* JADX INFO: renamed from: o */
    public long f66302o;

    public C17912f0() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66293f = byteBuffer;
        this.f66294g = byteBuffer;
        this.f66289b = -1;
        this.f66290c = -1;
        this.f66296i = new byte[0];
        this.f66297j = new byte[0];
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        if (i3 != 2) {
            throw new C17907d(i, i2, i3);
        }
        if (this.f66290c == i && this.f66289b == i2) {
            return false;
        }
        this.f66290c = i;
        this.f66289b = i2;
        this.f66291d = i2 * 2;
        return true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        return this.f66290c != -1 && this.f66292e;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66290c;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        this.f66295h = true;
        int i = this.f66299l;
        if (i > 0) {
            byte[] bArr = this.f66296i;
            if (this.f66293f.capacity() < i) {
                this.f66293f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            } else {
                this.f66293f.clear();
            }
            if (i > 0) {
                this.f66301n = true;
            }
            this.f66293f.put(bArr, 0, i);
            this.f66293f.flip();
            this.f66294g = this.f66293f;
        }
        if (this.f66301n) {
            return;
        }
        this.f66302o += (long) (this.f66300m / this.f66291d);
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        return this.f66289b;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        if (mo76889b()) {
            long j = this.f66290c;
            int i = (int) ((150000 * j) / C11367C.MICROS_PER_SECOND);
            int i2 = this.f66291d;
            int i3 = i * i2;
            if (this.f66296i.length != i3) {
                this.f66296i = new byte[i3];
            }
            int i4 = ((int) ((j * 20000) / C11367C.MICROS_PER_SECOND)) * i2;
            this.f66300m = i4;
            if (this.f66297j.length != i4) {
                this.f66297j = new byte[i4];
            }
        }
        this.f66298k = 0;
        this.f66294g = InterfaceC17909e.f66280a;
        this.f66295h = false;
        this.f66302o = 0L;
        this.f66299l = 0;
        this.f66301n = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        return this.f66295h && this.f66294g == InterfaceC17909e.f66280a;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        this.f66292e = false;
        flush();
        this.f66293f = InterfaceC17909e.f66280a;
        this.f66289b = -1;
        this.f66290c = -1;
        this.f66300m = 0;
        this.f66296i = new byte[0];
        this.f66297j = new byte[0];
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final void mo76887a(ByteBuffer byteBuffer) {
        int iLimit;
        int iLimit2;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f66294g.hasRemaining()) {
            int i = this.f66298k;
            if (i == 0) {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.f66296i.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.get(iLimit4)) > 4) {
                            int i2 = this.f66291d;
                            iPosition = ((iLimit4 / i2) * i2) + i2;
                            break;
                        }
                        iLimit4 -= 2;
                    } else {
                        iPosition = byteBuffer.position();
                        break;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.f66298k = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    if (this.f66293f.capacity() < iRemaining) {
                        this.f66293f = ByteBuffer.allocateDirect(iRemaining).order(ByteOrder.nativeOrder());
                    } else {
                        this.f66293f.clear();
                    }
                    if (iRemaining > 0) {
                        this.f66301n = true;
                    }
                    this.f66293f.put(byteBuffer);
                    this.f66293f.flip();
                    this.f66294g = this.f66293f;
                }
                byteBuffer.limit(iLimit3);
            } else if (i == 1) {
                int iLimit5 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 < byteBuffer.limit()) {
                        if (Math.abs((int) byteBuffer.get(iPosition2)) > 4) {
                            int i3 = this.f66291d;
                            iLimit2 = (iPosition2 / i3) * i3;
                            break;
                        }
                        iPosition2 += 2;
                    } else {
                        iLimit2 = byteBuffer.limit();
                        break;
                    }
                }
                int iPosition3 = iLimit2 - byteBuffer.position();
                byte[] bArr = this.f66296i;
                int length = bArr.length;
                int i4 = this.f66299l;
                int i5 = length - i4;
                if (iLimit2 < iLimit5 && iPosition3 < i5) {
                    if (this.f66293f.capacity() < i4) {
                        this.f66293f = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
                    } else {
                        this.f66293f.clear();
                    }
                    if (i4 > 0) {
                        this.f66301n = true;
                    }
                    this.f66293f.put(bArr, 0, i4);
                    this.f66293f.flip();
                    this.f66294g = this.f66293f;
                    this.f66299l = 0;
                    this.f66298k = 0;
                } else {
                    int iMin = Math.min(iPosition3, i5);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.f66296i, this.f66299l, iMin);
                    int i6 = this.f66299l + iMin;
                    this.f66299l = i6;
                    byte[] bArr2 = this.f66296i;
                    if (i6 == bArr2.length) {
                        if (this.f66301n) {
                            int i7 = this.f66300m;
                            if (this.f66293f.capacity() < i7) {
                                this.f66293f = ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder());
                            } else {
                                this.f66293f.clear();
                            }
                            if (i7 > 0) {
                                this.f66301n = true;
                            }
                            this.f66293f.put(bArr2, 0, i7);
                            this.f66293f.flip();
                            this.f66294g = this.f66293f;
                            this.f66302o += (long) ((this.f66299l - (this.f66300m * 2)) / this.f66291d);
                        } else {
                            this.f66302o += (long) ((i6 - this.f66300m) / this.f66291d);
                        }
                        byte[] bArr3 = this.f66296i;
                        int i8 = this.f66299l;
                        int iMin2 = Math.min(byteBuffer.remaining(), this.f66300m);
                        int i9 = this.f66300m - iMin2;
                        System.arraycopy(bArr3, i8 - i9, this.f66297j, 0, i9);
                        byteBuffer.position(byteBuffer.limit() - iMin2);
                        byteBuffer.get(this.f66297j, i9, iMin2);
                        this.f66299l = 0;
                        this.f66298k = 2;
                    }
                    byteBuffer.limit(iLimit5);
                }
            } else if (i == 2) {
                int iLimit6 = byteBuffer.limit();
                int iPosition4 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition4 < byteBuffer.limit()) {
                        if (Math.abs((int) byteBuffer.get(iPosition4)) > 4) {
                            int i10 = this.f66291d;
                            iLimit = (iPosition4 / i10) * i10;
                            break;
                        }
                        iPosition4 += 2;
                    } else {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                }
                byteBuffer.limit(iLimit);
                this.f66302o += (long) (byteBuffer.remaining() / this.f66291d);
                byte[] bArr4 = this.f66297j;
                int i11 = this.f66300m;
                int iMin3 = Math.min(byteBuffer.remaining(), this.f66300m);
                int i12 = this.f66300m - iMin3;
                System.arraycopy(bArr4, i11 - i12, this.f66297j, 0, i12);
                byteBuffer.position(byteBuffer.limit() - iMin3);
                byteBuffer.get(this.f66297j, i12, iMin3);
                if (iLimit < iLimit6) {
                    byte[] bArr5 = this.f66297j;
                    int i13 = this.f66300m;
                    if (this.f66293f.capacity() < i13) {
                        this.f66293f = ByteBuffer.allocateDirect(i13).order(ByteOrder.nativeOrder());
                    } else {
                        this.f66293f.clear();
                    }
                    if (i13 > 0) {
                        this.f66301n = true;
                    }
                    this.f66293f.put(bArr5, 0, i13);
                    this.f66293f.flip();
                    this.f66294g = this.f66293f;
                    this.f66298k = 0;
                    byteBuffer.limit(iLimit6);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66294g;
        this.f66294g = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
