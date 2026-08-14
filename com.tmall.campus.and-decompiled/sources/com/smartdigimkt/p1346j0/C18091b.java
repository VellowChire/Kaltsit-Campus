package com.smartdigimkt.p1346j0;

import com.smartdigimkt.p1414u0.InterfaceC18983i;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.j0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18091b {

    /* JADX INFO: renamed from: b */
    public final InterfaceC18983i f67113b;

    /* JADX INFO: renamed from: c */
    public final long f67114c;

    /* JADX INFO: renamed from: d */
    public long f67115d;

    /* JADX INFO: renamed from: f */
    public int f67117f;

    /* JADX INFO: renamed from: g */
    public int f67118g;

    /* JADX INFO: renamed from: e */
    public byte[] f67116e = new byte[65536];

    /* JADX INFO: renamed from: a */
    public final byte[] f67112a = new byte[4096];

    public C18091b(InterfaceC18983i interfaceC18983i, long j, long j2) {
        this.f67113b = interfaceC18983i;
        this.f67115d = j;
        this.f67114c = j2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77184a(int i) throws InterruptedException, EOFException {
        int i2 = this.f67117f + i;
        byte[] bArr = this.f67116e;
        if (i2 > bArr.length) {
            int i3 = AbstractC19100t.f70365a;
            this.f67116e = Arrays.copyOf(this.f67116e, Math.max(65536 + i2, Math.min(bArr.length * 2, i2 + 524288)));
        }
        int iMin = Math.min(this.f67118g - this.f67117f, i);
        while (iMin < i) {
            iMin = m77183a(this.f67116e, this.f67117f, i, iMin, false);
            if (iMin == -1) {
                return false;
            }
        }
        int i4 = this.f67117f + i;
        this.f67117f = i4;
        this.f67118g = Math.max(this.f67118g, i4);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m77186b(int i) throws InterruptedException, EOFException {
        int iMin = Math.min(this.f67118g, i);
        int i2 = this.f67118g - iMin;
        this.f67118g = i2;
        this.f67117f = 0;
        byte[] bArr = this.f67116e;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, iMin, bArr2, 0, i2);
        this.f67116e = bArr2;
        int iM77183a = iMin;
        while (iM77183a < i && iM77183a != -1) {
            iM77183a = m77183a(this.f67112a, -iM77183a, Math.min(i, this.f67112a.length + iM77183a), iM77183a, false);
        }
        if (iM77183a != -1) {
            this.f67115d += (long) iM77183a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77185a(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, EOFException {
        int iM77183a;
        int i3 = this.f67118g;
        if (i3 == 0) {
            iM77183a = 0;
        } else {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.f67116e, 0, bArr, i, iMin);
            int i4 = this.f67118g - iMin;
            this.f67118g = i4;
            this.f67117f = 0;
            byte[] bArr2 = this.f67116e;
            byte[] bArr3 = i4 < bArr2.length - 524288 ? new byte[65536 + i4] : bArr2;
            System.arraycopy(bArr2, iMin, bArr3, 0, i4);
            this.f67116e = bArr3;
            iM77183a = iMin;
        }
        while (iM77183a < i2 && iM77183a != -1) {
            iM77183a = m77183a(bArr, i, i2, iM77183a, z);
        }
        if (iM77183a != -1) {
            this.f67115d += (long) iM77183a;
        }
        return iM77183a != -1;
    }

    /* JADX INFO: renamed from: a */
    public final int m77183a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, EOFException {
        if (!Thread.interrupted()) {
            int iMo77890a = this.f67113b.mo77890a(bArr, i + i3, i2 - i3);
            if (iMo77890a != -1) {
                return i3 + iMo77890a;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedException();
    }
}
