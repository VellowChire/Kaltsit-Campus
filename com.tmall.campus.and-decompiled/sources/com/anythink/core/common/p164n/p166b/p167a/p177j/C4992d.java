package com.anythink.core.common.p164n.p166b.p167a.p177j;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.j.d */
/* JADX INFO: loaded from: classes2.dex */
final class C4992d {

    /* JADX INFO: renamed from: a */
    private final String f16009a;

    /* JADX INFO: renamed from: b */
    private final int f16010b;

    /* JADX INFO: renamed from: c */
    private int f16011c;

    /* JADX INFO: renamed from: d */
    private int f16012d;

    /* JADX INFO: renamed from: e */
    private int f16013e;

    /* JADX INFO: renamed from: f */
    private int f16014f;

    /* JADX INFO: renamed from: g */
    private char[] f16015g;

    private C4992d(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f16009a = name;
        this.f16010b = name.length();
    }

    /* JADX INFO: renamed from: a */
    private String m12437a() {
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
            i = this.f16011c;
            i2 = this.f16010b;
            if (i >= i2 || this.f16015g[i] != ' ') {
                break;
            }
            this.f16011c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f16012d = i;
        this.f16011c = i + 1;
        while (true) {
            i3 = this.f16011c;
            i4 = this.f16010b;
            if (i3 >= i4 || (c3 = this.f16015g[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.f16011c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
        }
        this.f16013e = i3;
        if (this.f16015g[i3] == ' ') {
            while (true) {
                i6 = this.f16011c;
                i7 = this.f16010b;
                if (i6 >= i7 || (c2 = this.f16015g[i6]) == '=' || c2 != ' ') {
                    break;
                }
                this.f16011c = i6 + 1;
            }
            if (this.f16015g[i6] != '=' || i6 == i7) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
            }
        }
        do {
            i5 = this.f16011c + 1;
            this.f16011c = i5;
            if (i5 >= this.f16010b) {
                break;
            }
        } while (this.f16015g[i5] == ' ');
        int i8 = this.f16013e;
        int i9 = this.f16012d;
        if (i8 - i9 > 4) {
            char[] cArr = this.f16015g;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                this.f16012d = i9 + 4;
            }
        }
        char[] cArr2 = this.f16015g;
        int i10 = this.f16012d;
        return new String(cArr2, i10, i8 - i10);
    }

    /* JADX INFO: renamed from: b */
    private String m12439b() {
        int i = this.f16011c + 1;
        this.f16011c = i;
        this.f16012d = i;
        this.f16013e = i;
        while (true) {
            int i2 = this.f16011c;
            if (i2 == this.f16010b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
            }
            char[] cArr = this.f16015g;
            char c = cArr[i2];
            if (c == '\"') {
                this.f16011c = i2 + 1;
                while (true) {
                    int i3 = this.f16011c;
                    if (i3 >= this.f16010b || this.f16015g[i3] != ' ') {
                        break;
                    }
                    this.f16011c = i3 + 1;
                }
                char[] cArr2 = this.f16015g;
                int i4 = this.f16012d;
                return new String(cArr2, i4, this.f16013e - i4);
            }
            if (c == '\\') {
                cArr[this.f16013e] = m12442e();
            } else {
                cArr[this.f16013e] = c;
            }
            this.f16011c++;
            this.f16013e++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f16013e = r0;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12440c() {
        char[] cArr;
        char c;
        int i = this.f16011c;
        if (i + 4 >= this.f16010b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
        }
        this.f16012d = i;
        this.f16011c = i + 1;
        while (true) {
            int i2 = this.f16011c;
            if (i2 == this.f16010b || (c = (cArr = this.f16015g)[i2]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.f16013e = i2;
                this.f16011c = i2 + 1;
                while (true) {
                    int i3 = this.f16011c;
                    if (i3 >= this.f16010b || this.f16015g[i3] != ' ') {
                        break;
                    }
                    this.f16011c = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i2] = (char) (c + ' ');
                }
                this.f16011c = i2 + 1;
            }
        }
        int i4 = this.f16013e;
        int i5 = this.f16012d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) m12436a(i8);
            i8 += 2;
        }
        return new String(this.f16015g, this.f16012d, i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f16012d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f16013e - r2);
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m12441d() {
        int i;
        int i2;
        char c;
        int i3 = this.f16011c;
        this.f16012d = i3;
        this.f16013e = i3;
        while (true) {
            int i4 = this.f16011c;
            if (i4 >= this.f16010b) {
                char[] cArr = this.f16015g;
                int i5 = this.f16012d;
                return new String(cArr, i5, this.f16013e - i5);
            }
            char[] cArr2 = this.f16015g;
            char c2 = cArr2[i4];
            if (c2 == ' ') {
                int i6 = this.f16013e;
                this.f16014f = i6;
                this.f16011c = i4 + 1;
                this.f16013e = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.f16011c;
                    i2 = this.f16010b;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.f16015g;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.f16013e;
                    this.f16013e = i7 + 1;
                    cArr3[i7] = ' ';
                    this.f16011c = i + 1;
                }
                if (i == i2 || (c = this.f16015g[i]) == ',' || c == '+' || c == ';') {
                    break;
                }
            } else {
                if (c2 == ';') {
                    break;
                }
                if (c2 == '\\') {
                    int i8 = this.f16013e;
                    this.f16013e = i8 + 1;
                    cArr2[i8] = m12442e();
                    this.f16011c++;
                } else {
                    if (c2 == '+' || c2 == ',') {
                        break;
                    }
                    int i9 = this.f16013e;
                    this.f16013e = i9 + 1;
                    cArr2[i9] = c2;
                    this.f16011c = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.f16015g;
        int i10 = this.f16012d;
        return new String(cArr4, i10, this.f16014f - i10);
    }

    /* JADX INFO: renamed from: e */
    private char m12442e() {
        int i = this.f16011c + 1;
        this.f16011c = i;
        if (i == this.f16010b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
        }
        char c = this.f16015g[i];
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
                        return m12443f();
                }
        }
    }

    /* JADX INFO: renamed from: f */
    private char m12443f() {
        int i;
        int i2;
        int iM12436a = m12436a(this.f16011c);
        this.f16011c++;
        if (iM12436a < 128) {
            return (char) iM12436a;
        }
        if (iM12436a < 192 || iM12436a > 247) {
            return '?';
        }
        if (iM12436a <= 223) {
            i = iM12436a & 31;
            i2 = 1;
        } else if (iM12436a <= 239) {
            i = iM12436a & 15;
            i2 = 2;
        } else {
            i = iM12436a & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f16011c;
            int i5 = i4 + 1;
            this.f16011c = i5;
            if (i5 == this.f16010b || this.f16015g[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.f16011c = i6;
            int iM12436a2 = m12436a(i6);
            this.f16011c++;
            if ((iM12436a2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iM12436a2 & 63);
        }
        return (char) i;
    }

    /* JADX INFO: renamed from: a */
    private int m12436a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.f16010b) {
            throw new IllegalStateException("Malformed DN: " + this.f16009a);
        }
        char[] cArr = this.f16015g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f16009a);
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
                throw new IllegalStateException("Malformed DN: " + this.f16009a);
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    /* JADX INFO: renamed from: a */
    private String m12438a(String str) {
        String str2;
        this.f16011c = 0;
        this.f16012d = 0;
        this.f16013e = 0;
        this.f16014f = 0;
        this.f16015g = this.f16009a.toCharArray();
        String strM12437a = m12437a();
        if (strM12437a == null) {
            return null;
        }
        do {
            int i = this.f16011c;
            if (i == this.f16010b) {
                return null;
            }
            char c = this.f16015g[i];
            if (c == '\"') {
                int i2 = i + 1;
                this.f16011c = i2;
                this.f16012d = i2;
                this.f16013e = i2;
                while (true) {
                    int i3 = this.f16011c;
                    if (i3 == this.f16010b) {
                        throw new IllegalStateException("Unexpected end of DN: " + this.f16009a);
                    }
                    char[] cArr = this.f16015g;
                    char c2 = cArr[i3];
                    if (c2 == '\"') {
                        this.f16011c = i3 + 1;
                        while (true) {
                            int i4 = this.f16011c;
                            if (i4 >= this.f16010b || this.f16015g[i4] != ' ') {
                                break;
                            }
                            this.f16011c = i4 + 1;
                        }
                        char[] cArr2 = this.f16015g;
                        int i5 = this.f16012d;
                        str2 = new String(cArr2, i5, this.f16013e - i5);
                    } else {
                        if (c2 == '\\') {
                            cArr[this.f16013e] = m12442e();
                        } else {
                            cArr[this.f16013e] = c2;
                        }
                        this.f16011c++;
                        this.f16013e++;
                    }
                }
            } else if (c == '#') {
                str2 = m12440c();
            } else if (c == '+' || c == ',' || c == ';') {
                str2 = "";
            } else {
                str2 = m12441d();
            }
            if (str.equalsIgnoreCase(strM12437a)) {
                return str2;
            }
            int i6 = this.f16011c;
            if (i6 >= this.f16010b) {
                return null;
            }
            char c3 = this.f16015g[i6];
            if (c3 != ',' && c3 != ';' && c3 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f16009a);
            }
            this.f16011c = i6 + 1;
            strM12437a = m12437a();
        } while (strM12437a != null);
        throw new IllegalStateException("Malformed DN: " + this.f16009a);
    }
}
