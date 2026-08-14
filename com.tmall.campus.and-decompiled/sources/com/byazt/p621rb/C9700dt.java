package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.rb.dt */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, 71})
public class C9700dt implements Serializable, Comparable<C9700dt> {

    /* JADX INFO: renamed from: dt */
    public final byte[] f43587dt;

    /* JADX INFO: renamed from: i */
    public transient int f43588i;

    /* JADX INFO: renamed from: w */
    public transient String f43589w;

    /* JADX INFO: renamed from: vf */
    public static final char[] f43586vf = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static final Charset f43584a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: t */
    public static final C9700dt f43585t = m46514vf(new byte[0]);

    public C9700dt(byte[] bArr) {
        this.f43587dt = bArr;
    }

    /* JADX INFO: renamed from: vf */
    public static C9700dt m46514vf(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new C9700dt((byte[]) bArr.clone());
    }

    /* JADX INFO: renamed from: vf */
    public String mo46521vf() {
        String str = this.f43589w;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f43587dt, f43584a);
        this.f43589w = str2;
        return str2;
    }

    /* JADX INFO: renamed from: vf */
    public static C9700dt m46513vf(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        C9700dt c9700dt = new C9700dt(str.getBytes(C9701fo.f43590vf));
        c9700dt.f43589w = str;
        return c9700dt;
    }

    /* JADX INFO: renamed from: a */
    public String mo46515a() {
        byte[] bArr = this.f43587dt;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f43586vf;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: vf */
    public C9700dt mo46520vf(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f43587dt;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f43587dt.length + ")");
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
        return new C9700dt(bArr2);
    }

    /* JADX INFO: renamed from: vf */
    public byte mo46518vf(int i) {
        return this.f43587dt[i];
    }

    /* JADX INFO: renamed from: t */
    public int mo46517t() {
        return this.f43587dt.length;
    }

    /* JADX INFO: renamed from: dt */
    public byte[] mo46516dt() {
        return (byte[]) this.f43587dt.clone();
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo46522vf(int i, C9700dt c9700dt, int i2, int i3) {
        return c9700dt.mo46523vf(i2, this.f43587dt, i, i3);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo46523vf(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.f43587dt;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C9701fo.m46537vf(bArr2, i, bArr, i2, i3);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9700dt) {
            C9700dt c9700dt = (C9700dt) obj;
            int iMo46517t = c9700dt.mo46517t();
            byte[] bArr = this.f43587dt;
            if (iMo46517t == bArr.length && c9700dt.mo46523vf(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f43588i;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.f43587dt);
        this.f43588i = iHashCode;
        return iHashCode;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C9700dt c9700dt) {
        int iMo46517t = mo46517t();
        int iMo46517t2 = c9700dt.mo46517t();
        int iMin = Math.min(iMo46517t, iMo46517t2);
        for (int i = 0; i < iMin; i++) {
            int iMo46518vf = mo46518vf(i) & 255;
            int iMo46518vf2 = c9700dt.mo46518vf(i) & 255;
            if (iMo46518vf != iMo46518vf2) {
                return iMo46518vf < iMo46518vf2 ? -1 : 1;
            }
        }
        if (iMo46517t == iMo46517t2) {
            return 0;
        }
        return iMo46517t < iMo46517t2 ? -1 : 1;
    }

    public String toString() {
        if (this.f43587dt.length == 0) {
            return "[size=0]";
        }
        String strMo46521vf = mo46521vf();
        int iM46512vf = m46512vf(strMo46521vf, 64);
        if (iM46512vf == -1) {
            if (this.f43587dt.length <= 64) {
                return "[hex=" + mo46515a() + "]";
            }
            return "[size=" + this.f43587dt.length + " hex=" + mo46520vf(0, 64).mo46515a() + "…]";
        }
        String strReplace = strMo46521vf.substring(0, iM46512vf).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iM46512vf >= strMo46521vf.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.f43587dt.length + " text=" + strReplace + "…]";
    }

    /* JADX INFO: renamed from: vf */
    public static int m46512vf(String str, int i) {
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
