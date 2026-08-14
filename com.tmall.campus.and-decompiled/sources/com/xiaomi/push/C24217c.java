package com.xiaomi.push;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.mxchip.nordicscanner.ScanResult;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.xiaomi.push.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C24217c {

    /* JADX INFO: renamed from: a */
    public final int f76189a;

    /* JADX INFO: renamed from: a */
    public final OutputStream f76190a;

    /* JADX INFO: renamed from: a */
    public final byte[] f76191a;

    /* JADX INFO: renamed from: b */
    public int f76192b;

    /* JADX INFO: renamed from: com.xiaomi.push.c$a */
    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public C24217c(OutputStream outputStream, byte[] bArr) {
        this.f76190a = outputStream;
        this.f76191a = bArr;
        this.f76192b = 0;
        this.f76189a = bArr.length;
    }

    public C24217c(byte[] bArr, int i, int i2) {
        this.f76190a = null;
        this.f76191a = bArr;
        this.f76192b = i;
        this.f76189a = i + i2;
    }

    /* JADX INFO: renamed from: a */
    public static int m84235a(int i) {
        if (i >= 0) {
            return m84256d(i);
        }
        return 10;
    }

    /* JADX INFO: renamed from: a */
    public static int m84236a(int i, int i2) {
        return m84254c(i) + m84235a(i2);
    }

    /* JADX INFO: renamed from: a */
    public static int m84237a(int i, long j) {
        return m84254c(i) + m84242a(j);
    }

    /* JADX INFO: renamed from: a */
    public static int m84238a(int i, C24163a c24163a) {
        return m84254c(i) + m84243a(c24163a);
    }

    /* JADX INFO: renamed from: a */
    public static int m84239a(int i, AbstractC24266e abstractC24266e) {
        return m84254c(i) + m84244a(abstractC24266e);
    }

    /* JADX INFO: renamed from: a */
    public static int m84240a(int i, String str) {
        return m84254c(i) + m84245a(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m84241a(int i, boolean z) {
        return m84254c(i) + m84246a(z);
    }

    /* JADX INFO: renamed from: a */
    public static int m84242a(long j) {
        return m84255c(j);
    }

    /* JADX INFO: renamed from: a */
    public static int m84243a(C24163a c24163a) {
        return m84256d(c24163a.m84008a()) + c24163a.m84008a();
    }

    /* JADX INFO: renamed from: a */
    public static int m84244a(AbstractC24266e abstractC24266e) {
        int iMo84470b = abstractC24266e.mo84470b();
        return m84256d(iMo84470b) + iMo84470b;
    }

    /* JADX INFO: renamed from: a */
    public static int m84245a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m84256d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m84246a(boolean z) {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public static C24217c m84247a(OutputStream outputStream) {
        return m84248a(outputStream, 4096);
    }

    /* JADX INFO: renamed from: a */
    public static C24217c m84248a(OutputStream outputStream, int i) {
        return new C24217c(outputStream, new byte[i]);
    }

    /* JADX INFO: renamed from: a */
    public static C24217c m84249a(byte[] bArr, int i, int i2) {
        return new C24217c(bArr, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public static int m84250b(int i) {
        return m84256d(i);
    }

    /* JADX INFO: renamed from: b */
    public static int m84251b(int i, int i2) {
        return m84254c(i) + m84250b(i2);
    }

    /* JADX INFO: renamed from: b */
    public static int m84252b(int i, long j) {
        return m84254c(i) + m84253b(j);
    }

    /* JADX INFO: renamed from: b */
    public static int m84253b(long j) {
        return m84255c(j);
    }

    /* JADX INFO: renamed from: c */
    public static int m84254c(int i) {
        return m84256d(C24291f.m84815a(i, 0));
    }

    /* JADX INFO: renamed from: c */
    public static int m84255c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: d */
    public static int m84256d(int i) {
        if ((i & C3734a.f5361g) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: a */
    public int m84257a() {
        if (this.f76190a == null) {
            return this.f76189a - this.f76192b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* JADX INFO: renamed from: a */
    public void m84258a() throws IOException {
        if (this.f76190a != null) {
            m84279c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84259a(byte b) throws IOException {
        if (this.f76192b == this.f76189a) {
            m84279c();
        }
        byte[] bArr = this.f76191a;
        int i = this.f76192b;
        this.f76192b = i + 1;
        bArr[i] = b;
    }

    /* JADX INFO: renamed from: a */
    public void m84260a(int i) throws IOException {
        if (i >= 0) {
            m84283d(i);
        } else {
            m84282c(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84261a(int i, int i2) throws IOException {
        m84281c(i, 0);
        m84260a(i2);
    }

    /* JADX INFO: renamed from: a */
    public void m84262a(int i, long j) throws IOException {
        m84281c(i, 0);
        m84267a(j);
    }

    /* JADX INFO: renamed from: a */
    public void m84263a(int i, C24163a c24163a) throws IOException {
        m84281c(i, 2);
        m84268a(c24163a);
    }

    /* JADX INFO: renamed from: a */
    public void m84264a(int i, AbstractC24266e abstractC24266e) throws IOException {
        m84281c(i, 2);
        m84269a(abstractC24266e);
    }

    /* JADX INFO: renamed from: a */
    public void m84265a(int i, String str) throws IOException {
        m84281c(i, 2);
        m84270a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m84266a(int i, boolean z) throws IOException {
        m84281c(i, 0);
        m84271a(z);
    }

    /* JADX INFO: renamed from: a */
    public void m84267a(long j) throws IOException {
        m84282c(j);
    }

    /* JADX INFO: renamed from: a */
    public void m84268a(C24163a c24163a) throws IOException {
        byte[] bArrM84009a = c24163a.m84009a();
        m84283d(bArrM84009a.length);
        m84272a(bArrM84009a);
    }

    /* JADX INFO: renamed from: a */
    public void m84269a(AbstractC24266e abstractC24266e) throws IOException {
        m84283d(abstractC24266e.mo84462a());
        abstractC24266e.mo84468a(this);
    }

    /* JADX INFO: renamed from: a */
    public void m84270a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m84283d(bytes.length);
        m84272a(bytes);
    }

    /* JADX INFO: renamed from: a */
    public void m84271a(boolean z) throws IOException {
        m84280c(z ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public void m84272a(byte[] bArr) throws IOException {
        m84273a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public void m84273a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f76189a;
        int i4 = this.f76192b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f76191a, i4, i2);
            this.f76192b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f76191a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f76192b = this.f76189a;
        m84279c();
        if (i7 > this.f76189a) {
            this.f76190a.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.f76191a, 0, i7);
            this.f76192b = i7;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84274b() {
        if (m84257a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m84275b(int i) throws IOException {
        m84283d(i);
    }

    /* JADX INFO: renamed from: b */
    public void m84276b(int i, int i2) throws IOException {
        m84281c(i, 0);
        m84275b(i2);
    }

    /* JADX INFO: renamed from: b */
    public void m84277b(int i, long j) throws IOException {
        m84281c(i, 0);
        m84278b(j);
    }

    /* JADX INFO: renamed from: b */
    public void m84278b(long j) throws IOException {
        m84282c(j);
    }

    /* JADX INFO: renamed from: c */
    public final void m84279c() throws IOException {
        OutputStream outputStream = this.f76190a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f76191a, 0, this.f76192b);
        this.f76192b = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m84280c(int i) throws IOException {
        m84259a((byte) i);
    }

    /* JADX INFO: renamed from: c */
    public void m84281c(int i, int i2) throws IOException {
        m84283d(C24291f.m84815a(i, i2));
    }

    /* JADX INFO: renamed from: c */
    public void m84282c(long j) throws IOException {
        while (((-128) & j) != 0) {
            m84280c((((int) j) & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            j >>>= 7;
        }
        m84280c((int) j);
    }

    /* JADX INFO: renamed from: d */
    public void m84283d(int i) throws IOException {
        while ((i & C3734a.f5361g) != 0) {
            m84280c((i & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            i >>>= 7;
        }
        m84280c(i);
    }
}
