package com.anythink.core.common.p164n.p179c;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5040f implements Serializable, Comparable<C5040f> {

    /* JADX INFO: renamed from: a */
    static final char[] f16590a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final C5040f f16591b = m13158a(new byte[0]);

    /* JADX INFO: renamed from: f */
    private static final long f16592f = 1;

    /* JADX INFO: renamed from: c */
    final byte[] f16593c;

    /* JADX INFO: renamed from: d */
    transient int f16594d;

    /* JADX INFO: renamed from: e */
    transient String f16595e;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(C5040f c5040f) {
        C5040f c5040f2 = c5040f;
        int iMo13199j = mo13199j();
        int iMo13199j2 = c5040f2.mo13199j();
        int iMin = Math.min(iMo13199j, iMo13199j2);
        for (int i = 0; i < iMin; i++) {
            int iMo13187b = mo13187b(i) & 255;
            int iMo13187b2 = c5040f2.mo13187b(i) & 255;
            if (iMo13187b != iMo13187b2) {
                return iMo13187b < iMo13187b2 ? -1 : 1;
            }
        }
        if (iMo13199j == iMo13199j2) {
            return 0;
        }
        return iMo13199j < iMo13199j2 ? -1 : 1;
    }

    public C5040f(byte[] bArr) {
        this.f16593c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C5040f m13158a(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new C5040f((byte[]) bArr.clone());
    }

    /* JADX INFO: renamed from: a */
    private static C5040f m13159a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        C5059y.m13265a(bArr.length, i, i2);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C5040f(bArr2);
    }

    /* JADX INFO: renamed from: a */
    private static C5040f m13157a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("data == null");
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new C5040f(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static C5040f m13154a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C5040f c5040f = new C5040f(str.getBytes(C5059y.f16664a));
        c5040f.f16595e = str;
        return c5040f;
    }

    /* JADX INFO: renamed from: a */
    public static C5040f m13156a(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return new C5040f(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: a */
    public String mo13181a() {
        String str = this.f16595e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f16593c, C5059y.f16664a);
        this.f16595e = str2;
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public String mo13182a(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return new String(this.f16593c, charset);
    }

    /* JADX INFO: renamed from: b */
    public String mo13190b() {
        return C5036b.m13026a(this.f16593c);
    }

    /* JADX INFO: renamed from: c */
    public C5040f mo13191c() {
        return m13169d("MD5");
    }

    /* JADX INFO: renamed from: d */
    public C5040f mo13193d() {
        return m13169d("SHA-1");
    }

    /* JADX INFO: renamed from: e */
    public C5040f mo13194e() {
        return m13169d("SHA-256");
    }

    /* JADX INFO: renamed from: n */
    private C5040f m13176n() {
        return m13169d("SHA-512");
    }

    /* JADX INFO: renamed from: d */
    private C5040f m13169d(String str) {
        try {
            return m13158a(MessageDigest.getInstance(str).digest(this.f16593c));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public C5040f mo13180a(C5040f c5040f) {
        return m13155a("HmacSHA1", c5040f);
    }

    /* JADX INFO: renamed from: b */
    public C5040f mo13189b(C5040f c5040f) {
        return m13155a("HmacSHA256", c5040f);
    }

    /* JADX INFO: renamed from: d */
    private C5040f m13168d(C5040f c5040f) {
        return m13155a("HmacSHA512", c5040f);
    }

    /* JADX INFO: renamed from: a */
    private C5040f m13155a(String str, C5040f c5040f) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(c5040f.mo13200k(), str));
            return m13158a(mac.doFinal(this.f16593c));
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    /* JADX INFO: renamed from: f */
    public String mo13195f() {
        return C5036b.m13029b(this.f16593c);
    }

    /* JADX INFO: renamed from: b */
    public static C5040f m13163b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrM13028a = C5036b.m13028a(str);
        if (bArrM13028a != null) {
            return new C5040f(bArrM13028a);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public String mo13196g() {
        byte[] bArr = this.f16593c;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f16590a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: c */
    public static C5040f m13165c(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((m13151a(str.charAt(i2)) << 4) + m13151a(str.charAt(i2 + 1)));
        }
        return m13158a(bArr);
    }

    /* JADX INFO: renamed from: a */
    private static int m13151a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c)));
        }
        return c - '7';
    }

    /* JADX INFO: renamed from: a */
    private static C5040f m13153a(InputStream inputStream, int i) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(i)));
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
        return new C5040f(bArr);
    }

    /* JADX INFO: renamed from: h */
    public C5040f mo13197h() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f16593c;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new C5040f(bArr2);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: i */
    public C5040f mo13198i() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f16593c;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 97 && b <= 122) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b - 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 97 && b2 <= 122) {
                        bArr2[i2] = (byte) (b2 - 32);
                    }
                }
                return new C5040f(bArr2);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public C5040f mo13178a(int i) {
        return mo13179a(i, this.f16593c.length);
    }

    /* JADX INFO: renamed from: a */
    public C5040f mo13179a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f16593c;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f16593c.length + ")");
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new C5040f(bArr2);
    }

    /* JADX INFO: renamed from: b */
    public byte mo13187b(int i) {
        return this.f16593c[i];
    }

    /* JADX INFO: renamed from: j */
    public int mo13199j() {
        return this.f16593c.length;
    }

    /* JADX INFO: renamed from: k */
    public byte[] mo13200k() {
        return (byte[]) this.f16593c.clone();
    }

    /* JADX INFO: renamed from: l */
    public byte[] mo13201l() {
        return this.f16593c;
    }

    /* JADX INFO: renamed from: m */
    public ByteBuffer mo13202m() {
        return ByteBuffer.wrap(this.f16593c).asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: a */
    public void mo13184a(OutputStream outputStream) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        outputStream.write(this.f16593c);
    }

    /* JADX INFO: renamed from: a */
    public void mo13183a(C5037c c5037c) {
        byte[] bArr = this.f16593c;
        c5037c.mo13097c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo13185a(int i, C5040f c5040f, int i2, int i3) {
        return c5040f.mo13186a(0, this.f16593c, i, i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo13186a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f16593c;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C5059y.m13267a(bArr2, i, bArr, i2, i3);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13192c(C5040f c5040f) {
        return mo13185a(0, c5040f, 0, c5040f.mo13199j());
    }

    /* JADX INFO: renamed from: b */
    private boolean m13164b(byte[] bArr) {
        return mo13186a(0, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    private boolean m13172e(C5040f c5040f) {
        return mo13185a(mo13199j() - c5040f.mo13199j(), c5040f, 0, c5040f.mo13199j());
    }

    /* JADX INFO: renamed from: c */
    private boolean m13166c(byte[] bArr) {
        return mo13186a(mo13199j() - bArr.length, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    private int m13173f(C5040f c5040f) {
        return mo13177a(c5040f.mo13201l(), 0);
    }

    /* JADX INFO: renamed from: a */
    private int m13152a(C5040f c5040f, int i) {
        return mo13177a(c5040f.mo13201l(), i);
    }

    /* JADX INFO: renamed from: d */
    private int m13167d(byte[] bArr) {
        return mo13177a(bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public int mo13177a(byte[] bArr, int i) {
        int length = this.f16593c.length - bArr.length;
        for (int iMax = Math.max(i, 0); iMax <= length; iMax++) {
            if (C5059y.m13267a(this.f16593c, iMax, bArr, 0, bArr.length)) {
                return iMax;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    private int m13174g(C5040f c5040f) {
        return mo13188b(c5040f.mo13201l(), mo13199j());
    }

    /* JADX INFO: renamed from: b */
    private int m13162b(C5040f c5040f, int i) {
        return mo13188b(c5040f.mo13201l(), i);
    }

    /* JADX INFO: renamed from: e */
    private int m13171e(byte[] bArr) {
        return mo13188b(bArr, mo13199j());
    }

    /* JADX INFO: renamed from: b */
    public int mo13188b(byte[] bArr, int i) {
        for (int iMin = Math.min(i, this.f16593c.length - bArr.length); iMin >= 0; iMin--) {
            if (C5059y.m13267a(this.f16593c, iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5040f) {
            C5040f c5040f = (C5040f) obj;
            int iMo13199j = c5040f.mo13199j();
            byte[] bArr = this.f16593c;
            if (iMo13199j == bArr.length && c5040f.mo13186a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f16594d;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f16593c);
        this.f16594d = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: h */
    private int m13175h(C5040f c5040f) {
        int iMo13199j = mo13199j();
        int iMo13199j2 = c5040f.mo13199j();
        int iMin = Math.min(iMo13199j, iMo13199j2);
        for (int i = 0; i < iMin; i++) {
            int iMo13187b = mo13187b(i) & 255;
            int iMo13187b2 = c5040f.mo13187b(i) & 255;
            if (iMo13187b != iMo13187b2) {
                return iMo13187b < iMo13187b2 ? -1 : 1;
            }
        }
        if (iMo13199j == iMo13199j2) {
            return 0;
        }
        return iMo13199j < iMo13199j2 ? -1 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        if (this.f16593c.length == 0) {
            return "[size=0]";
        }
        String strMo13181a = mo13181a();
        int length = strMo13181a.length();
        int length2 = 0;
        int i = 0;
        while (true) {
            if (length2 >= length) {
                length2 = strMo13181a.length();
                break;
            }
            if (i != 64) {
                int iCodePointAt = strMo13181a.codePointAt(length2);
                if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                    break;
                }
                i++;
                length2 += Character.charCount(iCodePointAt);
            } else {
                break;
            }
        }
        if (length2 == -1) {
            if (this.f16593c.length <= 64) {
                return "[hex=" + mo13196g() + "]";
            }
            return "[size=" + this.f16593c.length + " hex=" + mo13179a(0, 64).mo13196g() + "…]";
        }
        String strReplace = strMo13181a.substring(0, length2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (length2 < strMo13181a.length()) {
            return "[size=" + this.f16593c.length + " text=" + strReplace + "…]";
        }
        return "[text=" + strReplace + "]";
    }

    /* JADX INFO: renamed from: e */
    private static int m13170e(String str) {
        int length = str.length();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length) {
            if (i == 64) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    /* JADX INFO: renamed from: a */
    private void m13160a(ObjectInputStream objectInputStream) throws IOException {
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(i)));
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = objectInputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        C5040f c5040f = new C5040f(bArr);
        try {
            Field declaredField = C5040f.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            declaredField.set(this, c5040f.f16593c);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13161a(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f16593c.length);
        objectOutputStream.write(this.f16593c);
    }
}
