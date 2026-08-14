package com.byazt.p263ao;

import androidx.core.view.PointerIconCompat;
import com.byazt.p675tg.InterfaceC10114vf;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.byazt.ao.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, 63})
public final class C7031a {

    /* JADX INFO: renamed from: a */
    public final int f28533a;

    /* JADX INFO: renamed from: dt */
    public int f28534dt;

    /* JADX INFO: renamed from: i */
    public int f28535i;

    /* JADX INFO: renamed from: mj */
    public char[] f28536mj;

    /* JADX INFO: renamed from: t */
    public int f28537t;

    /* JADX INFO: renamed from: vf */
    public final String f28538vf;

    /* JADX INFO: renamed from: w */
    public int f28539w;

    public C7031a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f28538vf = name;
        this.f28533a = name.length();
    }

    /* JADX INFO: renamed from: vf */
    private String m27037vf() {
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
            i = this.f28537t;
            i2 = this.f28533a;
            if (i >= i2 || this.f28536mj[i] != ' ') {
                break;
            }
            this.f28537t = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f28534dt = i;
        this.f28537t = i + 1;
        while (true) {
            i3 = this.f28537t;
            i4 = this.f28533a;
            if (i3 >= i4 || (c3 = this.f28536mj[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.f28537t = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
        }
        this.f28535i = i3;
        if (this.f28536mj[i3] == ' ') {
            while (true) {
                i6 = this.f28537t;
                i7 = this.f28533a;
                if (i6 >= i7 || (c2 = this.f28536mj[i6]) == '=' || c2 != ' ') {
                    break;
                }
                this.f28537t = i6 + 1;
            }
            if (this.f28536mj[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
            }
        }
        do {
            i5 = this.f28537t + 1;
            this.f28537t = i5;
            if (i5 >= this.f28533a) {
                break;
            }
        } while (this.f28536mj[i5] == ' ');
        int i8 = this.f28535i;
        int i9 = this.f28534dt;
        if (i8 - i9 > 4) {
            char[] cArr = this.f28536mj;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.f28534dt = i9 + 4;
            }
        }
        char[] cArr2 = this.f28536mj;
        int i10 = this.f28534dt;
        return new String(cArr2, i10, i8 - i10);
    }

    /* JADX INFO: renamed from: a */
    private String m27032a() {
        int i = this.f28537t + 1;
        this.f28537t = i;
        this.f28534dt = i;
        this.f28535i = i;
        while (true) {
            int i2 = this.f28537t;
            if (i2 == this.f28533a) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
            }
            char[] cArr = this.f28536mj;
            char c = cArr[i2];
            if (c == '\"') {
                this.f28537t = i2 + 1;
                while (true) {
                    int i3 = this.f28537t;
                    if (i3 >= this.f28533a || this.f28536mj[i3] != ' ') {
                        break;
                    }
                    this.f28537t = i3 + 1;
                }
                char[] cArr2 = this.f28536mj;
                int i4 = this.f28534dt;
                return new String(cArr2, i4, this.f28535i - i4);
            }
            if (c == '\\') {
                cArr[this.f28535i] = m27034i();
            } else {
                cArr[this.f28535i] = c;
            }
            this.f28537t++;
            this.f28535i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f28535i = r0;
     */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m27035t() {
        char[] cArr;
        char c;
        int i = this.f28537t;
        if (i + 4 >= this.f28533a) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
        }
        this.f28534dt = i;
        this.f28537t = i + 1;
        while (true) {
            int i2 = this.f28537t;
            if (i2 == this.f28533a || (c = (cArr = this.f28536mj)[i2]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.f28535i = i2;
                this.f28537t = i2 + 1;
                while (true) {
                    int i3 = this.f28537t;
                    if (i3 >= this.f28533a || this.f28536mj[i3] != ' ') {
                        break;
                    }
                    this.f28537t = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i2] = (char) (c + ' ');
                }
                this.f28537t = i2 + 1;
            }
        }
        int i4 = this.f28535i;
        int i5 = this.f28534dt;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) m27036vf(i8);
            i8 += 2;
        }
        return new String(this.f28536mj, this.f28534dt, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f28534dt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f28535i - r2);
     */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m27033dt() {
        int i;
        int i2;
        char c;
        int i3 = this.f28537t;
        this.f28534dt = i3;
        this.f28535i = i3;
        while (true) {
            int i4 = this.f28537t;
            if (i4 >= this.f28533a) {
                char[] cArr = this.f28536mj;
                int i5 = this.f28534dt;
                return new String(cArr, i5, this.f28535i - i5);
            }
            char[] cArr2 = this.f28536mj;
            char c2 = cArr2[i4];
            if (c2 == ' ') {
                int i6 = this.f28535i;
                this.f28539w = i6;
                this.f28537t = i4 + 1;
                this.f28535i = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.f28537t;
                    i2 = this.f28533a;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.f28536mj;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.f28535i;
                    this.f28535i = i7 + 1;
                    cArr3[i7] = ' ';
                    this.f28537t = i + 1;
                }
                if (i == i2 || (c = this.f28536mj[i]) == ',' || c == '+' || c == ';') {
                    break;
                }
            } else {
                if (c2 == ';') {
                    break;
                }
                if (c2 == '\\') {
                    int i8 = this.f28535i;
                    this.f28535i = i8 + 1;
                    cArr2[i8] = m27034i();
                    this.f28537t++;
                } else {
                    if (c2 == '+' || c2 == ',') {
                        break;
                    }
                    int i9 = this.f28535i;
                    this.f28535i = i9 + 1;
                    cArr2[i9] = c2;
                    this.f28537t = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.f28536mj;
        int i10 = this.f28534dt;
        return new String(cArr4, i10, this.f28539w - i10);
    }

    /* JADX INFO: renamed from: i */
    private char m27034i() {
        int i = this.f28537t + 1;
        this.f28537t = i;
        if (i == this.f28533a) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f28538vf);
        }
        char c = this.f28536mj[i];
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
                        return m27038w();
                }
        }
    }

    /* JADX INFO: renamed from: w */
    private char m27038w() {
        int i;
        int i2;
        int iM27036vf = m27036vf(this.f28537t);
        this.f28537t++;
        if (iM27036vf < 128) {
            return (char) iM27036vf;
        }
        if (iM27036vf < 192 || iM27036vf > 247) {
            return '?';
        }
        if (iM27036vf <= 223) {
            i = iM27036vf & 31;
            i2 = 1;
        } else if (iM27036vf <= 239) {
            i = iM27036vf & 15;
            i2 = 2;
        } else {
            i = iM27036vf & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f28537t;
            int i5 = i4 + 1;
            this.f28537t = i5;
            if (i5 == this.f28533a || this.f28536mj[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.f28537t = i6;
            int iM27036vf2 = m27036vf(i6);
            this.f28537t++;
            if ((iM27036vf2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iM27036vf2 & 63);
        }
        return (char) i;
    }

    /* JADX INFO: renamed from: vf */
    private int m27036vf(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f28533a) {
            throw new IllegalStateException("Malformed DN: " + this.f28538vf);
        }
        char[] cArr = this.f28536mj;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f28538vf);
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
                throw new IllegalStateException("Malformed DN: " + this.f28538vf);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* JADX INFO: renamed from: vf */
    public String m27039vf(String str) {
        String strM27032a;
        this.f28537t = 0;
        this.f28534dt = 0;
        this.f28535i = 0;
        this.f28539w = 0;
        this.f28536mj = this.f28538vf.toCharArray();
        String strM27037vf = m27037vf();
        if (strM27037vf == null) {
            return null;
        }
        do {
            int i = this.f28537t;
            if (i == this.f28533a) {
                return null;
            }
            char c = this.f28536mj[i];
            if (c == '\"') {
                strM27032a = m27032a();
            } else if (c == '#') {
                strM27032a = m27035t();
            } else if (c == '+' || c == ',' || c == ';') {
                strM27032a = "";
            } else {
                strM27032a = m27033dt();
            }
            if (str.equalsIgnoreCase(strM27037vf)) {
                return strM27032a;
            }
            int i2 = this.f28537t;
            if (i2 >= this.f28533a) {
                return null;
            }
            char c2 = this.f28536mj[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f28538vf);
            }
            this.f28537t = i2 + 1;
            strM27037vf = m27037vf();
        } while (strM27037vf != null);
        throw new IllegalStateException("Malformed DN: " + this.f28538vf);
    }
}
