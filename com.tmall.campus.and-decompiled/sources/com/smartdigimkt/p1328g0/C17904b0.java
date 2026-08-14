package com.smartdigimkt.p1328g0;

import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.smartdigimkt.g0.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17904b0 implements InterfaceC17909e {

    /* JADX INFO: renamed from: h */
    public static final int f66255h = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: b */
    public int f66256b = -1;

    /* JADX INFO: renamed from: c */
    public int f66257c = -1;

    /* JADX INFO: renamed from: d */
    public int f66258d = 0;

    /* JADX INFO: renamed from: e */
    public ByteBuffer f66259e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f66260f;

    /* JADX INFO: renamed from: g */
    public boolean f66261g;

    public C17904b0() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66259e = byteBuffer;
        this.f66260f = byteBuffer;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        int i4 = AbstractC19100t.f70365a;
        if (i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new C17907d(i, i2, i3);
        }
        if (this.f66256b == i && this.f66257c == i2 && this.f66258d == i3) {
            return false;
        }
        this.f66256b = i;
        this.f66257c = i2;
        this.f66258d = i3;
        return true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        int i = this.f66258d;
        int i2 = AbstractC19100t.f70365a;
        return i == Integer.MIN_VALUE || i == 1073741824;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66256b;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 4;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        this.f66261g = true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        return this.f66257c;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        this.f66260f = InterfaceC17909e.f66280a;
        this.f66261g = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        return this.f66261g && this.f66260f == InterfaceC17909e.f66280a;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66260f = byteBuffer;
        this.f66261g = false;
        this.f66256b = -1;
        this.f66257c = -1;
        this.f66258d = 0;
        this.f66259e = byteBuffer;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final void mo76887a(ByteBuffer byteBuffer) {
        boolean z = this.f66258d == 1073741824;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (!z) {
            i = (i / 3) * 4;
        }
        if (this.f66259e.capacity() < i) {
            this.f66259e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f66259e.clear();
        }
        if (z) {
            while (iPosition < iLimit) {
                int i2 = (byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24);
                ByteBuffer byteBuffer2 = this.f66259e;
                int iFloatToIntBits = Float.floatToIntBits((float) (((double) i2) * 4.656612875245797E-10d));
                if (iFloatToIntBits == f66255h) {
                    iFloatToIntBits = Float.floatToIntBits(0.0f);
                }
                byteBuffer2.putInt(iFloatToIntBits);
                iPosition += 4;
            }
        } else {
            while (iPosition < iLimit) {
                int i3 = ((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24);
                ByteBuffer byteBuffer3 = this.f66259e;
                int iFloatToIntBits2 = Float.floatToIntBits((float) (((double) i3) * 4.656612875245797E-10d));
                if (iFloatToIntBits2 == f66255h) {
                    iFloatToIntBits2 = Float.floatToIntBits(0.0f);
                }
                byteBuffer3.putInt(iFloatToIntBits2);
                iPosition += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f66259e.flip();
        this.f66260f = this.f66259e;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66260f;
        this.f66260f = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
