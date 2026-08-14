package com.huawei.secure.android.common.ssl.hostname;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.hostname.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12769a {

    /* JADX INFO: renamed from: a */
    private final String f53881a;

    /* JADX INFO: renamed from: b */
    private final int f53882b;

    /* JADX INFO: renamed from: c */
    private int f53883c;

    /* JADX INFO: renamed from: d */
    private int f53884d;

    /* JADX INFO: renamed from: e */
    private int f53885e;

    /* JADX INFO: renamed from: f */
    private int f53886f;

    /* JADX INFO: renamed from: g */
    private char[] f53887g;

    public C12769a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f53881a = name;
        this.f53882b = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f53884d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f53885e - r2);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m57477a() {
        int i;
        int i2;
        char c;
        int i3 = this.f53883c;
        this.f53884d = i3;
        this.f53885e = i3;
        while (true) {
            int i4 = this.f53883c;
            if (i4 >= this.f53882b) {
                char[] cArr = this.f53887g;
                int i5 = this.f53884d;
                return new String(cArr, i5, this.f53885e - i5);
            }
            char[] cArr2 = this.f53887g;
            char c2 = cArr2[i4];
            if (c2 == ' ') {
                int i6 = this.f53885e;
                this.f53886f = i6;
                this.f53883c = i4 + 1;
                this.f53885e = i6 + 1;
                cArr2[i6] = ' ';
                while (true) {
                    i = this.f53883c;
                    i2 = this.f53882b;
                    if (i >= i2) {
                        break;
                    }
                    char[] cArr3 = this.f53887g;
                    if (cArr3[i] != ' ') {
                        break;
                    }
                    int i7 = this.f53885e;
                    this.f53885e = i7 + 1;
                    cArr3[i7] = ' ';
                    this.f53883c = i + 1;
                }
                if (i == i2 || (c = this.f53887g[i]) == ',' || c == '+' || c == ';') {
                    break;
                }
            } else {
                if (c2 == ';') {
                    break;
                }
                if (c2 == '\\') {
                    int i8 = this.f53885e;
                    this.f53885e = i8 + 1;
                    cArr2[i8] = m57478b();
                    this.f53883c++;
                } else {
                    if (c2 == '+' || c2 == ',') {
                        break;
                    }
                    int i9 = this.f53885e;
                    this.f53885e = i9 + 1;
                    cArr2[i9] = c2;
                    this.f53883c = i4 + 1;
                }
            }
        }
        char[] cArr4 = this.f53887g;
        int i10 = this.f53884d;
        return new String(cArr4, i10, this.f53886f - i10);
    }

    /* JADX INFO: renamed from: b */
    private char m57478b() {
        int i = this.f53883c + 1;
        this.f53883c = i;
        if (i == this.f53882b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
        }
        char c = this.f53887g[i];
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
                        return m57479c();
                }
        }
    }

    /* JADX INFO: renamed from: c */
    private char m57479c() {
        int i;
        int i2;
        int iM57476a = m57476a(this.f53883c);
        this.f53883c++;
        if (iM57476a < 128) {
            return (char) iM57476a;
        }
        if (iM57476a < 192 || iM57476a > 247) {
            return '?';
        }
        if (iM57476a <= 223) {
            i = iM57476a & 31;
            i2 = 1;
        } else if (iM57476a <= 239) {
            i = iM57476a & 15;
            i2 = 2;
        } else {
            i = iM57476a & 7;
            i2 = 3;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.f53883c;
            int i5 = i4 + 1;
            this.f53883c = i5;
            if (i5 == this.f53882b || this.f53887g[i5] != '\\') {
                return '?';
            }
            int i6 = i4 + 2;
            this.f53883c = i6;
            int iM57476a2 = m57476a(i6);
            this.f53883c++;
            if ((iM57476a2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iM57476a2 & 63);
        }
        return (char) i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f53885e = r0;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m57480d() {
        char[] cArr;
        char c;
        int i = this.f53883c;
        if (i + 4 >= this.f53882b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
        }
        this.f53884d = i;
        this.f53883c = i + 1;
        while (true) {
            int i2 = this.f53883c;
            if (i2 == this.f53882b || (c = (cArr = this.f53887g)[i2]) == '+' || c == ',' || c == ';') {
                break;
            }
            if (c == ' ') {
                this.f53885e = i2;
                this.f53883c = i2 + 1;
                while (true) {
                    int i3 = this.f53883c;
                    if (i3 >= this.f53882b || this.f53887g[i3] != ' ') {
                        break;
                    }
                    this.f53883c = i3 + 1;
                }
            } else {
                if (c >= 'A' && c <= 'F') {
                    cArr[i2] = (char) (c + ' ');
                }
                this.f53883c = i2 + 1;
            }
        }
        int i4 = this.f53885e;
        int i5 = this.f53884d;
        int i6 = i4 - i5;
        if (i6 < 5 || (i6 & 1) == 0) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
        }
        int i7 = i6 / 2;
        byte[] bArr = new byte[i7];
        int i8 = i5 + 1;
        for (int i9 = 0; i9 < i7; i9++) {
            bArr[i9] = (byte) m57476a(i8);
            i8 += 2;
        }
        return new String(this.f53887g, this.f53884d, i6);
    }

    /* JADX INFO: renamed from: e */
    private String m57481e() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        char c3;
        int i5;
        int i6;
        char c4;
        char c5;
        while (true) {
            i = this.f53883c;
            i2 = this.f53882b;
            if (i >= i2 || this.f53887g[i] != ' ') {
                break;
            }
            this.f53883c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.f53884d = i;
        this.f53883c = i + 1;
        while (true) {
            i3 = this.f53883c;
            i4 = this.f53882b;
            if (i3 >= i4 || (c5 = this.f53887g[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.f53883c = i3 + 1;
        }
        if (i3 >= i4) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
        }
        this.f53885e = i3;
        if (this.f53887g[i3] == ' ') {
            while (true) {
                i5 = this.f53883c;
                i6 = this.f53882b;
                if (i5 >= i6 || (c4 = this.f53887g[i5]) == '=' || c4 != ' ') {
                    break;
                }
                this.f53883c = i5 + 1;
            }
            if (this.f53887g[i5] != '=' || i5 == i6) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
            }
        }
        this.f53883c++;
        while (true) {
            int i7 = this.f53883c;
            if (i7 >= this.f53882b || this.f53887g[i7] != ' ') {
                break;
            }
            this.f53883c = i7 + 1;
        }
        int i8 = this.f53885e;
        int i9 = this.f53884d;
        if (i8 - i9 > 4) {
            char[] cArr = this.f53887g;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && (((c2 = cArr[i9 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i9 + 2]) == 'D' || c3 == 'd')))) {
                this.f53884d = i9 + 4;
            }
        }
        char[] cArr2 = this.f53887g;
        int i10 = this.f53884d;
        return new String(cArr2, i10, i8 - i10);
    }

    /* JADX INFO: renamed from: f */
    private String m57482f() {
        int i = this.f53883c + 1;
        this.f53883c = i;
        this.f53884d = i;
        this.f53885e = i;
        while (true) {
            int i2 = this.f53883c;
            if (i2 == this.f53882b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f53881a);
            }
            char[] cArr = this.f53887g;
            char c = cArr[i2];
            if (c == '\"') {
                this.f53883c = i2 + 1;
                while (true) {
                    int i3 = this.f53883c;
                    if (i3 >= this.f53882b || this.f53887g[i3] != ' ') {
                        break;
                    }
                    this.f53883c = i3 + 1;
                }
                char[] cArr2 = this.f53887g;
                int i4 = this.f53884d;
                return new String(cArr2, i4, this.f53885e - i4);
            }
            if (c == '\\') {
                cArr[this.f53885e] = m57478b();
            } else {
                cArr[this.f53885e] = c;
            }
            this.f53883c++;
            this.f53885e++;
        }
    }

    /* JADX INFO: renamed from: b */
    public List<String> m57484b(String str) {
        String strM57482f;
        this.f53883c = 0;
        this.f53884d = 0;
        this.f53885e = 0;
        this.f53886f = 0;
        this.f53887g = this.f53881a.toCharArray();
        List<String> listEmptyList = Collections.emptyList();
        String strM57481e = m57481e();
        if (strM57481e == null) {
            return listEmptyList;
        }
        do {
            int i = this.f53883c;
            if (i < this.f53882b) {
                char c = this.f53887g[i];
                if (c == '\"') {
                    strM57482f = m57482f();
                } else if (c == '#') {
                    strM57482f = m57480d();
                } else if (c != '+' && c != ',' && c != ';') {
                    strM57482f = m57477a();
                } else {
                    strM57482f = "";
                }
                if (str.equalsIgnoreCase(strM57481e)) {
                    if (listEmptyList.isEmpty()) {
                        listEmptyList = new ArrayList<>();
                    }
                    listEmptyList.add(strM57482f);
                }
                int i2 = this.f53883c;
                if (i2 < this.f53882b) {
                    char c2 = this.f53887g[i2];
                    if (c2 != ',' && c2 != ';' && c2 != '+') {
                        throw new IllegalStateException("Malformed DN: " + this.f53881a);
                    }
                    this.f53883c = i2 + 1;
                    strM57481e = m57481e();
                }
            }
            return listEmptyList;
        } while (strM57481e != null);
        throw new IllegalStateException("Malformed DN: " + this.f53881a);
    }

    /* JADX INFO: renamed from: a */
    private int m57476a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.f53882b) {
            char[] cArr = this.f53887g;
            char c = cArr[i];
            if (c >= '0' && c <= '9') {
                i2 = c - '0';
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 'W';
            } else {
                if (c < 'A' || c > 'F') {
                    throw new IllegalStateException("Malformed DN: " + this.f53881a);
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
                    throw new IllegalStateException("Malformed DN: " + this.f53881a);
                }
                i3 = c2 - '7';
            }
            return (i2 << 4) + i3;
        }
        throw new IllegalStateException("Malformed DN: " + this.f53881a);
    }

    /* JADX INFO: renamed from: a */
    public String m57483a(String str) {
        String strM57482f;
        this.f53883c = 0;
        this.f53884d = 0;
        this.f53885e = 0;
        this.f53886f = 0;
        this.f53887g = this.f53881a.toCharArray();
        String strM57481e = m57481e();
        if (strM57481e == null) {
            return null;
        }
        do {
            int i = this.f53883c;
            if (i == this.f53882b) {
                return null;
            }
            char c = this.f53887g[i];
            if (c == '\"') {
                strM57482f = m57482f();
            } else if (c == '#') {
                strM57482f = m57480d();
            } else if (c != '+' && c != ',' && c != ';') {
                strM57482f = m57477a();
            } else {
                strM57482f = "";
            }
            if (str.equalsIgnoreCase(strM57481e)) {
                return strM57482f;
            }
            int i2 = this.f53883c;
            if (i2 >= this.f53882b) {
                return null;
            }
            char c2 = this.f53887g[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f53881a);
            }
            this.f53883c = i2 + 1;
            strM57481e = m57481e();
        } while (strM57481e != null);
        throw new IllegalStateException("Malformed DN: " + this.f53881a);
    }
}
