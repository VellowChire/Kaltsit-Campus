package com.smartdigimkt.p1328g0;

import com.alipay.sdk.p048m.p075n.C3734a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.smartdigimkt.g0.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17910e0 implements InterfaceC17909e {

    /* JADX INFO: renamed from: b */
    public int f66281b = -1;

    /* JADX INFO: renamed from: c */
    public int f66282c = -1;

    /* JADX INFO: renamed from: d */
    public int f66283d = 0;

    /* JADX INFO: renamed from: e */
    public ByteBuffer f66284e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f66285f;

    /* JADX INFO: renamed from: g */
    public boolean f66286g;

    public C17910e0() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66284e = byteBuffer;
        this.f66285f = byteBuffer;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new C17907d(i, i2, i3);
        }
        if (this.f66281b == i && this.f66282c == i2 && this.f66283d == i3) {
            return false;
        }
        this.f66281b = i;
        this.f66282c = i2;
        this.f66283d = i3;
        return true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        int i = this.f66283d;
        return (i == 0 || i == 2) ? false : true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66281b;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        this.f66286g = true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        return this.f66282c;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        this.f66285f = InterfaceC17909e.f66280a;
        this.f66286g = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        return this.f66286g && this.f66285f == InterfaceC17909e.f66280a;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66285f = byteBuffer;
        this.f66286g = false;
        this.f66281b = -1;
        this.f66282c = -1;
        this.f66283d = 0;
        this.f66284e = byteBuffer;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[ADDED_TO_REGION, LOOP:2: B:25:0x0083->B:26:0x0085, LOOP_START, PHI: r0
  0x0083: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:16:0x0043, B:26:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo76887a(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f66283d;
        if (i4 == Integer.MIN_VALUE) {
            i3 /= 3;
        } else {
            if (i4 != 3) {
                if (i4 == 1073741824) {
                    i = i3 / 2;
                } else {
                    throw new IllegalStateException();
                }
            }
            if (this.f66284e.capacity() >= i) {
                this.f66284e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            } else {
                this.f66284e.clear();
            }
            i2 = this.f66283d;
            if (i2 != Integer.MIN_VALUE) {
                while (iPosition < iLimit) {
                    this.f66284e.put(byteBuffer.get(iPosition + 1));
                    this.f66284e.put(byteBuffer.get(iPosition + 2));
                    iPosition += 3;
                }
            } else if (i2 == 3) {
                while (iPosition < iLimit) {
                    this.f66284e.put((byte) 0);
                    this.f66284e.put((byte) ((byteBuffer.get(iPosition) & 255) + C3734a.f5361g));
                    iPosition++;
                }
            } else {
                if (i2 != 1073741824) {
                    throw new IllegalStateException();
                }
                while (iPosition < iLimit) {
                    this.f66284e.put(byteBuffer.get(iPosition + 2));
                    this.f66284e.put(byteBuffer.get(iPosition + 3));
                    iPosition += 4;
                }
            }
            byteBuffer.position(byteBuffer.limit());
            this.f66284e.flip();
            this.f66285f = this.f66284e;
        }
        i = i3 * 2;
        if (this.f66284e.capacity() >= i) {
        }
        i2 = this.f66283d;
        if (i2 != Integer.MIN_VALUE) {
        }
        byteBuffer.position(byteBuffer.limit());
        this.f66284e.flip();
        this.f66285f = this.f66284e;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66285f;
        this.f66285f = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
