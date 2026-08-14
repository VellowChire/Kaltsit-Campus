package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16612e implements Serializable, Comparable<C16612e> {

    /* JADX INFO: renamed from: a */
    static final char[] f61834a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final C16612e f61835b = m72739a(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    final byte[] f61836c;

    /* JADX INFO: renamed from: d */
    transient int f61837d;

    /* JADX INFO: renamed from: e */
    transient String f61838e;

    public C16612e(byte[] bArr) {
        this.f61836c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C16612e m72737a(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i);
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        return new C16612e(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C16612e m72738a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C16612e c16612e = new C16612e(str.getBytes(C16622o.f61864a));
        c16612e.f61838e = str;
        return c16612e;
    }

    /* JADX INFO: renamed from: a */
    public static C16612e m72739a(byte... bArr) {
        if (bArr != null) {
            return new C16612e((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* JADX INFO: renamed from: b */
    private C16612e m72740b(String str) {
        try {
            return m72739a(MessageDigest.getInstance(str).digest(this.f61836c));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        C16612e c16612eM72737a = m72737a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C16612e.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            declaredField.set(this, c16612eM72737a.f61836c);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f61836c.length);
        objectOutputStream.write(this.f61836c);
    }

    /* JADX INFO: renamed from: a */
    public byte m72741a(int i) {
        return this.f61836c[i];
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C16612e c16612e) {
        int iM72748d = m72748d();
        int iM72748d2 = c16612e.m72748d();
        int iMin = Math.min(iM72748d, iM72748d2);
        for (int i = 0; i < iMin; i++) {
            int iM72741a = m72741a(i) & 255;
            int iM72741a2 = c16612e.m72741a(i) & 255;
            if (iM72741a != iM72741a2) {
                return iM72741a < iM72741a2 ? -1 : 1;
            }
        }
        if (iM72748d == iM72748d2) {
            return 0;
        }
        return iM72748d < iM72748d2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: a */
    public String m72743a() {
        String str = this.f61838e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f61836c, C16622o.f61864a);
        this.f61838e = str2;
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public void m72744a(C16609b c16609b) {
        byte[] bArr = this.f61836c;
        c16609b.mo72724c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public boolean m72745a(int i, byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.f61836c;
        return i <= bArr2.length - i3 && i2 <= bArr.length - i3 && C16622o.m72770a(bArr2, i, bArr, i2, i3);
    }

    /* JADX INFO: renamed from: b */
    public C16612e m72746b() {
        return m72740b("MD5");
    }

    /* JADX INFO: renamed from: c */
    public String m72747c() {
        byte[] bArr = this.f61836c;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f61834a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: d */
    public int m72748d() {
        return this.f61836c.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C16612e) {
            C16612e c16612e = (C16612e) obj;
            int iM72748d = c16612e.m72748d();
            byte[] bArr = this.f61836c;
            if (iM72748d == bArr.length && c16612e.m72745a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f61837d;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f61836c);
        this.f61837d = iHashCode;
        return iHashCode;
    }

    public String toString() {
        byte[] bArr = this.f61836c;
        if (bArr.length == 0) {
            return "ByteString[size=0]";
        }
        int length = bArr.length;
        Integer numValueOf = Integer.valueOf(bArr.length);
        return length <= 16 ? String.format("ByteString[size=%s data=%s]", numValueOf, m72747c()) : String.format("ByteString[size=%s md5=%s]", numValueOf, m72746b().m72747c());
    }
}
