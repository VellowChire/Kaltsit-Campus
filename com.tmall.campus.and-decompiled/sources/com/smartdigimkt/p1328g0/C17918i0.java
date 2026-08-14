package com.smartdigimkt.p1328g0;

import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.smartdigimkt.g0.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17918i0 implements InterfaceC17909e {

    /* JADX INFO: renamed from: b */
    public boolean f66348b;

    /* JADX INFO: renamed from: c */
    public int f66349c;

    /* JADX INFO: renamed from: d */
    public int f66350d;

    /* JADX INFO: renamed from: e */
    public int f66351e;

    /* JADX INFO: renamed from: f */
    public int f66352f;

    /* JADX INFO: renamed from: g */
    public int f66353g;

    /* JADX INFO: renamed from: h */
    public ByteBuffer f66354h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f66355i;

    /* JADX INFO: renamed from: j */
    public byte[] f66356j;

    /* JADX INFO: renamed from: k */
    public int f66357k;

    /* JADX INFO: renamed from: l */
    public boolean f66358l;

    public C17918i0() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66354h = byteBuffer;
        this.f66355i = byteBuffer;
        this.f66351e = -1;
        this.f66352f = -1;
        this.f66356j = new byte[0];
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        if (i3 != 2) {
            throw new C17907d(i, i2, i3);
        }
        this.f66351e = i2;
        this.f66352f = i;
        int i4 = this.f66350d;
        this.f66356j = new byte[i4 * i2 * 2];
        this.f66357k = 0;
        int i5 = this.f66349c;
        this.f66353g = i2 * i5 * 2;
        boolean z = this.f66348b;
        boolean z2 = (i5 == 0 && i4 == 0) ? false : true;
        this.f66348b = z2;
        return z != z2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        return this.f66348b;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66352f;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        this.f66358l = true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        return this.f66351e;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        this.f66355i = InterfaceC17909e.f66280a;
        this.f66358l = false;
        this.f66353g = 0;
        this.f66357k = 0;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        return this.f66358l && this.f66355i == InterfaceC17909e.f66280a;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        flush();
        this.f66354h = InterfaceC17909e.f66280a;
        this.f66351e = -1;
        this.f66352f = -1;
        this.f66356j = new byte[0];
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final void mo76887a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        int iMin = Math.min(i, this.f66353g);
        this.f66353g -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f66353g > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.f66357k + i2) - this.f66356j.length;
        if (this.f66354h.capacity() < length) {
            this.f66354h = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f66354h.clear();
        }
        int i3 = this.f66357k;
        int i4 = AbstractC19100t.f70365a;
        int iMax = Math.max(0, Math.min(length, i3));
        this.f66354h.put(this.f66356j, 0, iMax);
        int iMax2 = Math.max(0, Math.min(length - iMax, i2));
        byteBuffer.limit(byteBuffer.position() + iMax2);
        this.f66354h.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i5 = i2 - iMax2;
        int i6 = this.f66357k - iMax;
        this.f66357k = i6;
        byte[] bArr = this.f66356j;
        System.arraycopy(bArr, iMax, bArr, 0, i6);
        byteBuffer.get(this.f66356j, this.f66357k, i5);
        this.f66357k += i5;
        this.f66354h.flip();
        this.f66355i = this.f66354h;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66355i;
        this.f66355i = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
