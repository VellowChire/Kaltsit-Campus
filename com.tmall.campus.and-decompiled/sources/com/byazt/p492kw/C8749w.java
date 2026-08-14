package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.kw.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 80})
public class C8749w implements Serializable, Comparable<C8749w> {

    /* JADX INFO: renamed from: dt */
    public transient int f38818dt;

    /* JADX INFO: renamed from: i */
    public transient String f38819i;

    /* JADX INFO: renamed from: t */
    public final byte[] f38820t;

    /* JADX INFO: renamed from: vf */
    public static final char[] f38817vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static final C8749w f38816a = m40649vf(new byte[0]);

    public C8749w(byte[] bArr) {
        this.f38820t = bArr;
    }

    /* JADX INFO: renamed from: vf */
    public static C8749w m40649vf(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new C8749w((byte[]) bArr.clone());
    }

    /* JADX INFO: renamed from: vf */
    public static C8749w m40648vf(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C8749w c8749w = new C8749w(str.getBytes(C8744ot.f38799vf));
        c8749w.f38819i = str;
        return c8749w;
    }

    /* JADX INFO: renamed from: vf */
    public String mo40526vf() {
        String str = this.f38819i;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f38820t, C8744ot.f38799vf);
        this.f38819i = str2;
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public String mo40519a() {
        return C8731a.m40507vf(this.f38820t);
    }

    /* JADX INFO: renamed from: t */
    public C8749w mo40523t() {
        return m40645t("SHA-1");
    }

    /* JADX INFO: renamed from: dt */
    public C8749w mo40520dt() {
        return m40645t("SHA-256");
    }

    /* JADX INFO: renamed from: t */
    private C8749w m40645t(String str) {
        try {
            return m40649vf(MessageDigest.getInstance(str).digest(this.f38820t));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: i */
    public String mo40521i() {
        byte[] bArr = this.f38820t;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f38817vf;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static C8749w m40644a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((m40646vf(str.charAt(i2)) << 4) + m40646vf(str.charAt(i2 + 1)));
        }
        return m40649vf(bArr);
    }

    /* JADX INFO: renamed from: vf */
    private static int m40646vf(char c) {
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

    /* JADX INFO: renamed from: w */
    public C8749w mo40530w() {
        int i = 0;
        while (true) {
            byte[] bArr = this.f38820t;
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
                return new C8749w(bArr2);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: vf */
    public C8749w mo40525vf(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f38820t;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f38820t.length + ")");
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
        return new C8749w(bArr2);
    }

    /* JADX INFO: renamed from: vf */
    public byte mo40524vf(int i) {
        return this.f38820t[i];
    }

    /* JADX INFO: renamed from: mj */
    public int mo40522mj() {
        return this.f38820t.length;
    }

    /* JADX INFO: renamed from: y */
    public byte[] mo40531y() {
        return (byte[]) this.f38820t.clone();
    }

    /* JADX INFO: renamed from: vf */
    public void mo40527vf(C8746t c8746t) {
        byte[] bArr = this.f38820t;
        c8746t.mo40539t(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo40528vf(int i, C8749w c8749w, int i2, int i3) {
        return c8749w.mo40529vf(i2, this.f38820t, i, i3);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo40529vf(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f38820t;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C8744ot.m40600vf(bArr2, i, bArr, i2, i3);
    }

    /* JADX INFO: renamed from: vf */
    public final boolean m40651vf(C8749w c8749w) {
        return mo40528vf(0, c8749w, 0, c8749w.mo40522mj());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8749w) {
            C8749w c8749w = (C8749w) obj;
            int iMo40522mj = c8749w.mo40522mj();
            byte[] bArr = this.f38820t;
            if (iMo40522mj == bArr.length && c8749w.mo40529vf(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f38818dt;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f38820t);
        this.f38818dt = iHashCode;
        return iHashCode;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8749w c8749w) {
        int iMo40522mj = mo40522mj();
        int iMo40522mj2 = c8749w.mo40522mj();
        int iMin = Math.min(iMo40522mj, iMo40522mj2);
        for (int i = 0; i < iMin; i++) {
            int iMo40524vf = mo40524vf(i) & 255;
            int iMo40524vf2 = c8749w.mo40524vf(i) & 255;
            if (iMo40524vf != iMo40524vf2) {
                return iMo40524vf < iMo40524vf2 ? -1 : 1;
            }
        }
        if (iMo40522mj == iMo40522mj2) {
            return 0;
        }
        return iMo40522mj < iMo40522mj2 ? -1 : 1;
    }

    public String toString() {
        if (this.f38820t.length == 0) {
            return "[size=0]";
        }
        String strMo40526vf = mo40526vf();
        int iM40647vf = m40647vf(strMo40526vf, 64);
        if (iM40647vf == -1) {
            if (this.f38820t.length <= 64) {
                return "[hex=" + mo40521i() + "]";
            }
            return "[size=" + this.f38820t.length + " hex=" + mo40525vf(0, 64).mo40521i() + "…]";
        }
        String strReplace = strMo40526vf.substring(0, iM40647vf).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iM40647vf >= strMo40526vf.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.f38820t.length + " text=" + strReplace + "…]";
    }

    /* JADX INFO: renamed from: vf */
    public static int m40647vf(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
