package com.smartdigimkt.p1328g0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.g0.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C17930u implements InterfaceC17909e {

    /* JADX INFO: renamed from: b */
    public int f66401b;

    /* JADX INFO: renamed from: c */
    public int f66402c;

    /* JADX INFO: renamed from: d */
    public int[] f66403d;

    /* JADX INFO: renamed from: e */
    public boolean f66404e;

    /* JADX INFO: renamed from: f */
    public int[] f66405f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f66406g;

    /* JADX INFO: renamed from: h */
    public ByteBuffer f66407h;

    /* JADX INFO: renamed from: i */
    public boolean f66408i;

    public C17930u() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66406g = byteBuffer;
        this.f66407h = byteBuffer;
        this.f66401b = -1;
        this.f66402c = -1;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final boolean mo76888a(int i, int i2, int i3) throws C17907d {
        boolean z = !Arrays.equals(this.f66403d, this.f66405f);
        int[] iArr = this.f66403d;
        this.f66405f = iArr;
        if (iArr == null) {
            this.f66404e = false;
            return z;
        }
        if (i3 != 2) {
            throw new C17907d(i, i2, i3);
        }
        if (!z && this.f66402c == i && this.f66401b == i2) {
            return false;
        }
        this.f66402c = i;
        this.f66401b = i2;
        this.f66404e = i2 != iArr.length;
        int i4 = 0;
        while (true) {
            int[] iArr2 = this.f66405f;
            if (i4 >= iArr2.length) {
                return true;
            }
            int i5 = iArr2[i4];
            if (i5 >= i2) {
                throw new C17907d(i, i2, i3);
            }
            this.f66404e = (i5 != i4) | this.f66404e;
            i4++;
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: b */
    public final boolean mo76889b() {
        return this.f66404e;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: c */
    public final int mo76890c() {
        return this.f66402c;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: d */
    public final int mo76891d() {
        return 2;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: e */
    public final void mo76892e() {
        this.f66408i = true;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: f */
    public final int mo76893f() {
        int[] iArr = this.f66405f;
        return iArr == null ? this.f66401b : iArr.length;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    public final void flush() {
        this.f66407h = InterfaceC17909e.f66280a;
        this.f66408i = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: g */
    public final boolean mo76894g() {
        return this.f66408i && this.f66407h == InterfaceC17909e.f66280a;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: h */
    public final void mo76895h() {
        ByteBuffer byteBuffer = InterfaceC17909e.f66280a;
        this.f66407h = byteBuffer;
        this.f66408i = false;
        this.f66406g = byteBuffer;
        this.f66401b = -1;
        this.f66402c = -1;
        this.f66405f = null;
        this.f66403d = null;
        this.f66404e = false;
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final void mo76887a(ByteBuffer byteBuffer) {
        if (this.f66405f != null) {
            int iPosition = byteBuffer.position();
            int iLimit = byteBuffer.limit();
            int length = ((iLimit - iPosition) / (this.f66401b * 2)) * this.f66405f.length * 2;
            if (this.f66406g.capacity() < length) {
                this.f66406g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
            } else {
                this.f66406g.clear();
            }
            while (iPosition < iLimit) {
                for (int i : this.f66405f) {
                    this.f66406g.putShort(byteBuffer.getShort((i * 2) + iPosition));
                }
                iPosition += this.f66401b * 2;
            }
            byteBuffer.position(iLimit);
            this.f66406g.flip();
            this.f66407h = this.f66406g;
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17909e
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo76886a() {
        ByteBuffer byteBuffer = this.f66407h;
        this.f66407h = InterfaceC17909e.f66280a;
        return byteBuffer;
    }
}
