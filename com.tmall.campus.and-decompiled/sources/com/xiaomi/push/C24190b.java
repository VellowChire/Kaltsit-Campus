package com.xiaomi.push;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.InputStream;
import java.util.Vector;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.xiaomi.push.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C24190b {

    /* JADX INFO: renamed from: a */
    public int f76127a;

    /* JADX INFO: renamed from: a */
    public final InputStream f76128a;

    /* JADX INFO: renamed from: a */
    public final byte[] f76129a;

    /* JADX INFO: renamed from: b */
    public int f76130b;

    /* JADX INFO: renamed from: c */
    public int f76131c;

    /* JADX INFO: renamed from: d */
    public int f76132d;

    /* JADX INFO: renamed from: e */
    public int f76133e;

    /* JADX INFO: renamed from: f */
    public int f76134f;

    /* JADX INFO: renamed from: g */
    public int f76135g;

    /* JADX INFO: renamed from: h */
    public int f76136h;

    /* JADX INFO: renamed from: i */
    public int f76137i;

    public C24190b(InputStream inputStream) {
        this.f76134f = Integer.MAX_VALUE;
        this.f76136h = 64;
        this.f76137i = TTAdConstant.KEY_CLICK_AREA;
        this.f76129a = new byte[4096];
        this.f76127a = 0;
        this.f76131c = 0;
        this.f76128a = inputStream;
    }

    public C24190b(byte[] bArr, int i, int i2) {
        this.f76134f = Integer.MAX_VALUE;
        this.f76136h = 64;
        this.f76137i = TTAdConstant.KEY_CLICK_AREA;
        this.f76129a = bArr;
        this.f76127a = i2 + i;
        this.f76131c = i;
        this.f76128a = null;
    }

    /* JADX INFO: renamed from: a */
    public static C24190b m84107a(InputStream inputStream) {
        return new C24190b(inputStream);
    }

    /* JADX INFO: renamed from: a */
    public static C24190b m84108a(byte[] bArr, int i, int i2) {
        return new C24190b(bArr, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public byte m84109a() throws C24241d {
        if (this.f76131c == this.f76127a) {
            m84120a(true);
        }
        byte[] bArr = this.f76129a;
        int i = this.f76131c;
        this.f76131c = i + 1;
        return bArr[i];
    }

    /* JADX INFO: renamed from: a */
    public int m84110a() throws C24241d {
        if (m84126b()) {
            this.f76132d = 0;
            return 0;
        }
        int iM84130d = m84130d();
        this.f76132d = iM84130d;
        if (iM84130d != 0) {
            return iM84130d;
        }
        throw C24241d.m84399d();
    }

    /* JADX INFO: renamed from: a */
    public int m84111a(int i) throws C24241d {
        if (i < 0) {
            throw C24241d.m84397b();
        }
        int i2 = i + this.f76133e + this.f76131c;
        int i3 = this.f76134f;
        if (i2 > i3) {
            throw C24241d.m84396a();
        }
        this.f76134f = i2;
        m84124b();
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public long m84112a() {
        return m84128c();
    }

    /* JADX INFO: renamed from: a */
    public C24163a m84113a() throws C24241d {
        int iM84130d = m84130d();
        int i = this.f76127a;
        int i2 = this.f76131c;
        if (iM84130d > i - i2 || iM84130d <= 0) {
            return C24163a.m84006a(m84121a(iM84130d));
        }
        C24163a c24163aM84007a = C24163a.m84007a(this.f76129a, i2, iM84130d);
        this.f76131c += iM84130d;
        return c24163aM84007a;
    }

    /* JADX INFO: renamed from: a */
    public String m84114a() throws C24241d {
        int iM84130d = m84130d();
        int i = this.f76127a;
        int i2 = this.f76131c;
        if (iM84130d > i - i2 || iM84130d <= 0) {
            return new String(m84121a(iM84130d), "UTF-8");
        }
        String str = new String(this.f76129a, i2, iM84130d, "UTF-8");
        this.f76131c += iM84130d;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public void m84115a() throws C24241d {
        int iM84110a;
        do {
            iM84110a = m84110a();
            if (iM84110a == 0) {
                return;
            }
        } while (m84119a(iM84110a));
    }

    /* JADX INFO: renamed from: a */
    public void m84116a(int i) throws C24241d {
        if (this.f76132d != i) {
            throw C24241d.m84400e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84117a(AbstractC24266e abstractC24266e) throws C24241d {
        int iM84130d = m84130d();
        if (this.f76135g >= this.f76136h) {
            throw C24241d.m84402g();
        }
        int iM84111a = m84111a(iM84130d);
        this.f76135g++;
        abstractC24266e.mo84464a(this);
        m84116a(0);
        this.f76135g--;
        m84125b(iM84111a);
    }

    /* JADX INFO: renamed from: a */
    public boolean m84118a() {
        return m84130d() != 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84119a(int i) throws C24241d {
        int iM84814a = C24291f.m84814a(i);
        if (iM84814a == 0) {
            m84122b();
            return true;
        }
        if (iM84814a == 1) {
            m84131d();
            return true;
        }
        if (iM84814a == 2) {
            m84129c(m84130d());
            return true;
        }
        if (iM84814a == 3) {
            m84115a();
            m84116a(C24291f.m84815a(C24291f.m84816b(i), 4));
            return true;
        }
        if (iM84814a == 4) {
            return false;
        }
        if (iM84814a != 5) {
            throw C24241d.m84401f();
        }
        m84132e();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m84120a(boolean z) throws C24241d {
        int i = this.f76131c;
        int i2 = this.f76127a;
        if (i < i2) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i3 = this.f76133e;
        if (i3 + i2 == this.f76134f) {
            if (z) {
                throw C24241d.m84396a();
            }
            return false;
        }
        this.f76133e = i3 + i2;
        this.f76131c = 0;
        InputStream inputStream = this.f76128a;
        int i4 = inputStream == null ? -1 : inputStream.read(this.f76129a);
        this.f76127a = i4;
        if (i4 == 0 || i4 < -1) {
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.f76127a + "\nThe InputStream implementation is buggy.");
        }
        if (i4 == -1) {
            this.f76127a = 0;
            if (z) {
                throw C24241d.m84396a();
            }
            return false;
        }
        m84124b();
        int i5 = this.f76133e + this.f76127a + this.f76130b;
        if (i5 > this.f76137i || i5 < 0) {
            throw C24241d.m84403h();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m84121a(int i) throws C24241d {
        if (i < 0) {
            throw C24241d.m84397b();
        }
        int i2 = this.f76133e;
        int i3 = this.f76131c;
        int i4 = i2 + i3 + i;
        int i5 = this.f76134f;
        if (i4 > i5) {
            m84129c((i5 - i2) - i3);
            throw C24241d.m84396a();
        }
        int i6 = this.f76127a;
        if (i <= i6 - i3) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.f76129a, i3, bArr, 0, i);
            this.f76131c += i;
            return bArr;
        }
        if (i >= 4096) {
            this.f76133e = i2 + i6;
            this.f76131c = 0;
            this.f76127a = 0;
            int length = i6 - i3;
            int i7 = i - length;
            Vector vector = new Vector();
            while (i7 > 0) {
                int iMin = Math.min(i7, 4096);
                byte[] bArr2 = new byte[iMin];
                int i8 = 0;
                while (i8 < iMin) {
                    InputStream inputStream = this.f76128a;
                    int i9 = inputStream == null ? -1 : inputStream.read(bArr2, i8, iMin - i8);
                    if (i9 == -1) {
                        throw C24241d.m84396a();
                    }
                    this.f76133e += i9;
                    i8 += i9;
                }
                i7 -= iMin;
                vector.addElement(bArr2);
            }
            byte[] bArr3 = new byte[i];
            System.arraycopy(this.f76129a, i3, bArr3, 0, length);
            for (int i10 = 0; i10 < vector.size(); i10++) {
                byte[] bArr4 = (byte[]) vector.elementAt(i10);
                System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
                length += bArr4.length;
            }
            return bArr3;
        }
        byte[] bArr5 = new byte[i];
        int i11 = i6 - i3;
        System.arraycopy(this.f76129a, i3, bArr5, 0, i11);
        this.f76131c = this.f76127a;
        while (true) {
            m84120a(true);
            int i12 = i - i11;
            int i13 = this.f76127a;
            if (i12 <= i13) {
                System.arraycopy(this.f76129a, 0, bArr5, i11, i12);
                this.f76131c = i12;
                return bArr5;
            }
            System.arraycopy(this.f76129a, 0, bArr5, i11, i13);
            int i14 = this.f76127a;
            i11 += i14;
            this.f76131c = i14;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m84122b() {
        return m84130d();
    }

    /* JADX INFO: renamed from: b */
    public long m84123b() {
        return m84128c();
    }

    /* JADX INFO: renamed from: b */
    public final void m84124b() {
        int i = this.f76127a + this.f76130b;
        this.f76127a = i;
        int i2 = this.f76133e + i;
        int i3 = this.f76134f;
        if (i2 <= i3) {
            this.f76130b = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f76130b = i4;
        this.f76127a = i - i4;
    }

    /* JADX INFO: renamed from: b */
    public void m84125b(int i) {
        this.f76134f = i;
        m84124b();
    }

    /* JADX INFO: renamed from: b */
    public boolean m84126b() {
        return this.f76131c == this.f76127a && !m84120a(false);
    }

    /* JADX INFO: renamed from: c */
    public int m84127c() {
        return m84130d();
    }

    /* JADX INFO: renamed from: c */
    public long m84128c() throws C24241d {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bM84109a = m84109a();
            j |= ((long) (bM84109a & ByteCompanionObject.MAX_VALUE)) << i;
            if ((bM84109a & 128) == 0) {
                return j;
            }
        }
        throw C24241d.m84398c();
    }

    /* JADX INFO: renamed from: c */
    public void m84129c(int i) throws C24241d {
        if (i < 0) {
            throw C24241d.m84397b();
        }
        int i2 = this.f76133e;
        int i3 = this.f76131c;
        int i4 = i2 + i3 + i;
        int i5 = this.f76134f;
        if (i4 > i5) {
            m84129c((i5 - i2) - i3);
            throw C24241d.m84396a();
        }
        int i6 = this.f76127a;
        if (i <= i6 - i3) {
            this.f76131c = i3 + i;
            return;
        }
        int i7 = i6 - i3;
        this.f76133e = i2 + i6;
        this.f76131c = 0;
        this.f76127a = 0;
        while (i7 < i) {
            InputStream inputStream = this.f76128a;
            int iSkip = inputStream == null ? -1 : (int) inputStream.skip(i - i7);
            if (iSkip <= 0) {
                throw C24241d.m84396a();
            }
            i7 += iSkip;
            this.f76133e += iSkip;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m84130d() throws C24241d {
        int i;
        byte bM84109a = m84109a();
        if (bM84109a >= 0) {
            return bM84109a;
        }
        int i2 = bM84109a & ByteCompanionObject.MAX_VALUE;
        byte bM84109a2 = m84109a();
        if (bM84109a2 >= 0) {
            i = bM84109a2 << 7;
        } else {
            i2 |= (bM84109a2 & ByteCompanionObject.MAX_VALUE) << 7;
            byte bM84109a3 = m84109a();
            if (bM84109a3 >= 0) {
                i = bM84109a3 << 14;
            } else {
                i2 |= (bM84109a3 & ByteCompanionObject.MAX_VALUE) << 14;
                byte bM84109a4 = m84109a();
                if (bM84109a4 < 0) {
                    int i3 = i2 | ((bM84109a4 & ByteCompanionObject.MAX_VALUE) << 21);
                    byte bM84109a5 = m84109a();
                    int i4 = i3 | (bM84109a5 << 28);
                    if (bM84109a5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (m84109a() >= 0) {
                            return i4;
                        }
                    }
                    throw C24241d.m84398c();
                }
                i = bM84109a4 << 21;
            }
        }
        return i2 | i;
    }

    /* JADX INFO: renamed from: d */
    public long m84131d() throws C24241d {
        byte bM84109a = m84109a();
        return ((((long) m84109a()) & 255) << 8) | (((long) bM84109a) & 255) | ((((long) m84109a()) & 255) << 16) | ((((long) m84109a()) & 255) << 24) | ((((long) m84109a()) & 255) << 32) | ((((long) m84109a()) & 255) << 40) | ((((long) m84109a()) & 255) << 48) | ((((long) m84109a()) & 255) << 56);
    }

    /* JADX INFO: renamed from: e */
    public int m84132e() throws C24241d {
        return (m84109a() & 255) | ((m84109a() & 255) << 8) | ((m84109a() & 255) << 16) | ((m84109a() & 255) << 24);
    }
}
