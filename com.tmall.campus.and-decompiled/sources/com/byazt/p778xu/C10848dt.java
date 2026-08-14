package com.byazt.p778xu;

import com.byazt.p675tg.InterfaceC10114vf;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.byazt.xu.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1517, 71})
public final class C10848dt {

    /* JADX INFO: renamed from: a */
    public final int f49396a;

    /* JADX INFO: renamed from: dt */
    public int f49397dt;

    /* JADX INFO: renamed from: i */
    public int f49398i;

    /* JADX INFO: renamed from: mj */
    public char[] f49399mj;

    /* JADX INFO: renamed from: t */
    public int f49400t;

    /* JADX INFO: renamed from: vf */
    public final String f49401vf;

    /* JADX INFO: renamed from: w */
    public int f49402w;

    public C10848dt(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f49401vf = name;
        this.f49396a = name.length();
    }

    /* JADX INFO: renamed from: vf */
    private String m52994vf() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        int i6;
        int i7;
        char c2;
        char c3;
        while (true) {
            i = this.f49400t;
            i2 = this.f49396a;
            if (i >= i2 || this.f49399mj[i] != ' ') {
                break;
            }
            this.f49400t = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f49397dt = i;
        this.f49400t = i + 1;
        while (true) {
            i3 = this.f49400t;
            i4 = this.f49396a;
            if (i3 >= i4 || (c3 = this.f49399mj[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.f49400t = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
        }
        this.f49398i = i3;
        if (this.f49399mj[i3] == ' ') {
            while (true) {
                i6 = this.f49400t;
                i7 = this.f49396a;
                if (i6 >= i7 || (c2 = this.f49399mj[i6]) == '=' || c2 != ' ') {
                    break;
                }
                this.f49400t = i6 + 1;
            }
            if (this.f49399mj[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
            }
        }
        do {
            i5 = this.f49400t + 1;
            this.f49400t = i5;
            if (i5 >= this.f49396a) {
                break;
            }
        } while (this.f49399mj[i5] == ' ');
        int i8 = this.f49398i;
        int i9 = this.f49397dt;
        if (i8 - i9 > 4) {
            char[] cArr = this.f49399mj;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.f49397dt = i9 + 4;
            }
        }
        char[] cArr2 = this.f49399mj;
        int i10 = this.f49397dt;
        return new String(cArr2, i10, i8 - i10);
    }

    /* JADX INFO: renamed from: a */
    private String m52989a() {
        int i = this.f49400t + 1;
        this.f49400t = i;
        this.f49397dt = i;
        this.f49398i = i;
        while (true) {
            int i2 = this.f49400t;
            if (i2 == this.f49396a) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
            }
            char[] cArr = this.f49399mj;
            char c = cArr[i2];
            if (c == '\"') {
                this.f49400t = i2 + 1;
                while (true) {
                    int i3 = this.f49400t;
                    if (i3 >= this.f49396a || this.f49399mj[i3] != ' ') {
                        break;
                    }
                    this.f49400t = i3 + 1;
                }
                char[] cArr2 = this.f49399mj;
                int i4 = this.f49397dt;
                return new String(cArr2, i4, this.f49398i - i4);
            }
            if (c == '\\') {
                cArr[this.f49398i] = m52991i();
            } else {
                cArr[this.f49398i] = c;
            }
            this.f49400t++;
            this.f49398i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f49398i = r0;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m52992t() {
        char[] cArr;
        char c;
        int i = this.f49400t;
        if (i + 4 >= this.f49396a) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
        }
        this.f49397dt = i;
        this.f49400t = i + 1;
        while (true) {
            int i2 = this.f49400t;
            if (i2 == this.f49396a || (c = (cArr = this.f49399mj)[i2]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.f49398i = i2;
                this.f49400t = i2 + 1;
                while (true) {
                    int i3 = this.f49400t;
                    if (i3 >= this.f49396a || this.f49399mj[i3] != ' ') {
                        break;
                    }
                    this.f49400t = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i2] = (char) (c + ' ');
                }
                this.f49400t = i2 + 1;
            }
        }
        int i4 = this.f49398i;
        int i5 = this.f49397dt;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) m52993vf(i8);
            i8 += 2;
        }
        return new String(this.f49399mj, this.f49397dt, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f49397dt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f49398i - r2);
     */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m52990dt() {
        int i;
        int i2;
        char c;
        int i3 = this.f49400t;
        this.f49397dt = i3;
        this.f49398i = i3;
        while (true) {
            int i4 = this.f49400t;
            if (i4 >= this.f49396a) {
                char[] cArr = this.f49399mj;
                int i5 = this.f49397dt;
                return new String(cArr, i5, this.f49398i - i5);
            }
            char[] cArr2 = this.f49399mj;
            char c2 = cArr2[i4];
            if (c2 == ' ') {
                int i6 = this.f49398i;
                this.f49402w = i6;
                this.f49400t = i4 + 1;
                this.f49398i = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.f49400t;
                    i2 = this.f49396a;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.f49399mj;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.f49398i;
                    this.f49398i = i7 + 1;
                    cArr3[i7] = ' ';
                    this.f49400t = i + 1;
                }
                if (i == i2 || (c = this.f49399mj[i]) == ',' || c == '+' || c == ';') {
                    break;
                }
            } else {
                if (c2 == ';') {
                    break;
                }
                if (c2 == '\\') {
                    int i8 = this.f49398i;
                    this.f49398i = i8 + 1;
                    cArr2[i8] = m52991i();
                    this.f49400t++;
                } else {
                    if (c2 == '+' || c2 == ',') {
                        break;
                    }
                    int i9 = this.f49398i;
                    this.f49398i = i9 + 1;
                    cArr2[i9] = c2;
                    this.f49400t = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.f49399mj;
        int i10 = this.f49397dt;
        return new String(cArr4, i10, this.f49402w - i10);
    }

    /* JADX INFO: renamed from: i */
    private char m52991i() {
        int i = this.f49400t + 1;
        this.f49400t = i;
        if (i == this.f49396a) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f49401vf);
        }
        char c = this.f49399mj[i];
        if (c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#') {
            return c;
        }
        switch (c) {
            case '*':
            case '+':
            case ',':
                return c;
            default:
                switch (c) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c;
                    default:
                        return m52995w();
                }
        }
    }

    /* JADX INFO: renamed from: w */
    private char m52995w() {
        int i;
        int i2;
        int iM52993vf = m52993vf(this.f49400t);
        this.f49400t++;
        if (iM52993vf < 128) {
            return (char) iM52993vf;
        }
        if (iM52993vf < 192 || iM52993vf > 247) {
            return '?';
        }
        if (iM52993vf <= 223) {
            i = iM52993vf & 31;
            i2 = 1;
        } else if (iM52993vf <= 239) {
            i = iM52993vf & 15;
            i2 = 2;
        } else {
            i = iM52993vf & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f49400t;
            int i5 = i4 + 1;
            this.f49400t = i5;
            if (i5 == this.f49396a || this.f49399mj[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.f49400t = i6;
            int iM52993vf2 = m52993vf(i6);
            this.f49400t++;
            if ((iM52993vf2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iM52993vf2 & 63);
        }
        return (char) i;
    }

    /* JADX INFO: renamed from: vf */
    private int m52993vf(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f49396a) {
            throw new IllegalStateException("Malformed DN: " + this.f49401vf);
        }
        char[] cArr = this.f49399mj;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f49401vf);
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f49401vf);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* JADX INFO: renamed from: vf */
    public String m52996vf(String str) {
        String strM52989a;
        this.f49400t = 0;
        this.f49397dt = 0;
        this.f49398i = 0;
        this.f49402w = 0;
        this.f49399mj = this.f49401vf.toCharArray();
        String strM52994vf = m52994vf();
        if (strM52994vf == null) {
            return null;
        }
        do {
            int i = this.f49400t;
            if (i == this.f49396a) {
                return null;
            }
            char c = this.f49399mj[i];
            if (c == '\"') {
                strM52989a = m52989a();
            } else if (c == '#') {
                strM52989a = m52992t();
            } else if (c == '+' || c == ',' || c == ';') {
                strM52989a = "";
            } else {
                strM52989a = m52990dt();
            }
            if (str.equalsIgnoreCase(strM52994vf)) {
                return strM52989a;
            }
            int i2 = this.f49400t;
            if (i2 >= this.f49396a) {
                return null;
            }
            char c2 = this.f49399mj[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f49401vf);
            }
            this.f49400t = i2 + 1;
            strM52994vf = m52994vf();
        } while (strM52994vf != null);
        throw new IllegalStateException("Malformed DN: " + this.f49401vf);
    }
}
