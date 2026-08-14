package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import com.byazt.p549nr.BaseConstants;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    public static boolean checkDate(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            if (c5 == '0') {
                if (c6 < '1' || c6 > '9') {
                    return false;
                }
            } else if (c5 != '1' || (c6 != '0' && c6 != '1' && c6 != '2')) {
                return false;
            }
            if (i == 48) {
                return i2 >= 49 && i2 <= 57;
            }
            if (i != 49 && i != 50) {
                return i == 51 && (i2 == 48 || i2 == 49);
            }
            if (i2 >= 48 && i2 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c2 >= '0' && c2 <= '4') {
                }
                return false;
            }
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        }
        if (c3 < '0' || c3 > '5') {
            if (c3 != '6' || c4 != '0') {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(String str, int i) {
        super(i);
        this.text = str;
        this.len = str.length();
        this.f4393bp = -1;
        next();
        if (this.f4394ch == 65279) {
            next();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i) {
        return i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i = this.f4393bp + 1;
        this.f4393bp = i;
        char cCharAt = i >= this.len ? JSONLexer.EOI : this.text.charAt(i);
        this.f4394ch = cCharAt;
        return cCharAt;
    }

    public JSONScanner(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i, int i2, char[] cArr) {
        this.text.getChars(i, i2 + i, cArr, 0);
    }

    public static boolean charArrayCompare(String str, int i, char[] cArr) {
        int length = cArr.length;
        if (length + i > str.length()) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (cArr[i2] != str.charAt(i + i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.f4393bp, cArr);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i) {
        return this.text.indexOf(c, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i, int i2, int i3, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i, i2, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token == 26) {
            int i = this.f4395np + 1;
            int i2 = this.f4396sp;
            if (i2 % 2 != 0) {
                throw new JSONException("illegal state. " + i2);
            }
            int i3 = i2 / 2;
            byte[] bArr = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = (i4 * 2) + i;
                char cCharAt = this.text.charAt(i5);
                char cCharAt2 = this.text.charAt(i5 + 1);
                char c = '7';
                int i6 = cCharAt - (cCharAt <= '9' ? '0' : '7');
                if (cCharAt2 <= '9') {
                    c = '0';
                }
                bArr[i4] = (byte) ((i6 << 4) | (cCharAt2 - c));
            }
            return bArr;
        }
        if (!this.hasSpecial) {
            return IOUtils.decodeBase64(this.text, this.f4395np + 1, this.f4396sp);
        }
        return IOUtils.decodeBase64(new String(this.sbuf, 0, this.f4396sp));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        if (!this.hasSpecial) {
            return subString(this.f4395np + 1, this.f4396sp);
        }
        return new String(this.sbuf, 0, this.f4396sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i + i2, cArr, 0);
                return new String(this.sbuf, 0, i2);
            }
            char[] cArr2 = new char[i2];
            this.text.getChars(i, i2 + i, cArr2, 0);
            return new String(cArr2);
        }
        return this.text.substring(i, i2 + i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i, int i2) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i2 < cArr.length) {
                this.text.getChars(i, i2 + i, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i2];
        this.text.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.f4395np + this.f4396sp) - 1);
        int i = this.f4396sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        return subString(this.f4395np, i);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.f4395np + this.f4396sp) - 1);
        int i = this.f4396sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i--;
        }
        int i2 = this.f4395np;
        char[] cArr = this.sbuf;
        if (i < cArr.length) {
            this.text.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i);
        }
        char[] cArr2 = new char[i];
        this.text.getChars(i2, i + i2, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    public boolean scanISO8601DateIfMatch(boolean z) {
        return scanISO8601DateIfMatch(z, this.len - this.f4393bp);
    }

    private boolean scanISO8601DateIfMatch(boolean z, int i) {
        int i2;
        boolean z2;
        char c;
        char cCharAt;
        char c2;
        char c3;
        char c4;
        int i3;
        int i4;
        int i5;
        int i6;
        char c5;
        char c6;
        char cCharAt2;
        char c7;
        char c8;
        char c9;
        int i7;
        char c10;
        char c11;
        char c12;
        char c13;
        int i8;
        char c14;
        char c15;
        char c16;
        int i9;
        int i10;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        if (i < 8) {
            return false;
        }
        char cCharAt9 = charAt(this.f4393bp);
        char cCharAt10 = charAt(this.f4393bp + 1);
        char cCharAt11 = charAt(this.f4393bp + 2);
        int i11 = 3;
        char cCharAt12 = charAt(this.f4393bp + 3);
        char cCharAt13 = charAt(this.f4393bp + 4);
        int i12 = 5;
        char cCharAt14 = charAt(this.f4393bp + 5);
        char cCharAt15 = charAt(this.f4393bp + 6);
        char cCharAt16 = charAt(this.f4393bp + 7);
        if (!z) {
            if (i > 13) {
                char cCharAt17 = charAt((this.f4393bp + i) - 1);
                char cCharAt18 = charAt((this.f4393bp + i) - 2);
                if (cCharAt9 == '/' && cCharAt10 == 'D' && cCharAt11 == 'a' && cCharAt12 == 't' && cCharAt13 == 'e' && cCharAt14 == '(' && cCharAt17 == '/' && cCharAt18 == ')') {
                    int i13 = -1;
                    for (int i14 = 6; i14 < i; i14++) {
                        char cCharAt19 = charAt(this.f4393bp + i14);
                        if (cCharAt19 != '+') {
                            if (cCharAt19 < '0' || cCharAt19 > '9') {
                                break;
                            }
                        } else {
                            i13 = i14;
                        }
                    }
                    if (i13 == -1) {
                        return false;
                    }
                    int i15 = this.f4393bp;
                    int i16 = i15 + 6;
                    long j = Long.parseLong(subString(i16, (i15 + i13) - i16));
                    Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
                    this.calendar = calendar;
                    calendar.setTimeInMillis(j);
                    this.token = 5;
                    return true;
                }
            }
            i12 = 5;
        }
        if (i == 8 || i == 14) {
            i2 = i12;
            z2 = false;
            c = ':';
        } else {
            if (!(i == 16 && ((cCharAt8 = charAt(this.f4393bp + 10)) == 'T' || cCharAt8 == ' ')) && (i != 17 || charAt(this.f4393bp + 6) == '-')) {
                if (i < 9) {
                    return false;
                }
                char cCharAt20 = charAt(this.f4393bp + 8);
                char cCharAt21 = charAt(this.f4393bp + 9);
                if ((cCharAt13 == '-' && cCharAt16 == '-') || (cCharAt13 == '/' && cCharAt16 == '/')) {
                    if (cCharAt21 == ' ') {
                        c10 = cCharAt14;
                        c11 = cCharAt12;
                        c12 = cCharAt9;
                        c13 = cCharAt10;
                        c14 = '0';
                        i8 = 9;
                        cCharAt10 = cCharAt20;
                        c16 = cCharAt15;
                        c15 = cCharAt11;
                    } else {
                        c11 = cCharAt12;
                        c12 = cCharAt9;
                        i8 = 10;
                        c14 = cCharAt20;
                        c16 = cCharAt15;
                        c15 = cCharAt11;
                        c10 = cCharAt14;
                        c13 = cCharAt10;
                        cCharAt10 = cCharAt21;
                    }
                } else if (cCharAt13 == '-' && cCharAt15 == '-') {
                    if (cCharAt20 == ' ') {
                        c15 = cCharAt11;
                        c16 = cCharAt14;
                        c12 = cCharAt9;
                        c13 = cCharAt10;
                        c10 = '0';
                        i8 = 8;
                        cCharAt10 = cCharAt16;
                        c11 = cCharAt12;
                        c14 = '0';
                    } else {
                        c15 = cCharAt11;
                        c12 = cCharAt9;
                        c10 = '0';
                        i8 = 9;
                        c16 = cCharAt14;
                        c13 = cCharAt10;
                        cCharAt10 = cCharAt20;
                        c14 = cCharAt16;
                        c11 = cCharAt12;
                    }
                } else if ((cCharAt11 == '.' && cCharAt14 == '.') || (cCharAt11 == '-' && cCharAt14 == '-')) {
                    c13 = cCharAt16;
                    c11 = cCharAt21;
                    c10 = cCharAt12;
                    c14 = cCharAt9;
                    i8 = 10;
                    c16 = cCharAt13;
                    c12 = cCharAt15;
                    c15 = cCharAt20;
                } else if (cCharAt20 == 'T') {
                    c10 = cCharAt13;
                    c16 = cCharAt14;
                    c12 = cCharAt9;
                    c13 = cCharAt10;
                    i8 = 8;
                    cCharAt10 = cCharAt16;
                    c11 = cCharAt12;
                    c14 = cCharAt15;
                    c15 = cCharAt11;
                } else {
                    if (cCharAt13 != 24180 && cCharAt13 != 45380) {
                        return false;
                    }
                    if (cCharAt16 != 26376 && cCharAt16 != 50900) {
                        if (cCharAt15 != 26376 && cCharAt15 != 50900) {
                            return false;
                        }
                        if (cCharAt20 == 26085 || cCharAt20 == 51068) {
                            c15 = cCharAt11;
                            c16 = cCharAt14;
                            c12 = cCharAt9;
                            c13 = cCharAt10;
                            i8 = 10;
                            c10 = '0';
                            cCharAt10 = cCharAt16;
                            c11 = cCharAt12;
                            c14 = '0';
                        } else {
                            if (cCharAt21 != 26085 && cCharAt21 != 51068) {
                                return false;
                            }
                            c15 = cCharAt11;
                            c12 = cCharAt9;
                            i8 = 10;
                            c10 = '0';
                            c16 = cCharAt14;
                            c13 = cCharAt10;
                            cCharAt10 = cCharAt20;
                            c14 = cCharAt16;
                            c11 = cCharAt12;
                        }
                    } else if (cCharAt21 == 26085 || cCharAt21 == 51068) {
                        c10 = cCharAt14;
                        c11 = cCharAt12;
                        c12 = cCharAt9;
                        c13 = cCharAt10;
                        i8 = 10;
                        c14 = '0';
                        cCharAt10 = cCharAt20;
                        c16 = cCharAt15;
                        c15 = cCharAt11;
                    } else {
                        if (charAt(this.f4393bp + 10) != 26085 && charAt(this.f4393bp + 10) != 51068) {
                            return false;
                        }
                        c11 = cCharAt12;
                        c12 = cCharAt9;
                        i8 = 11;
                        c14 = cCharAt20;
                        c16 = cCharAt15;
                        c15 = cCharAt11;
                        c10 = cCharAt14;
                        c13 = cCharAt10;
                        cCharAt10 = cCharAt21;
                    }
                }
                if (!checkDate(c12, c13, c15, c11, c10, c16, c14, cCharAt10)) {
                    return false;
                }
                setCalendar(c12, c13, c15, c11, c10, c16, c14, cCharAt10);
                char cCharAt22 = charAt(this.f4393bp + i8);
                char c17 = 'T';
                if (cCharAt22 == 'T') {
                    if (i == 16 && i8 == 8 && charAt(this.f4393bp + 15) == 'Z') {
                        char cCharAt23 = charAt(this.f4393bp + i8 + 1);
                        char cCharAt24 = charAt(this.f4393bp + i8 + 2);
                        char cCharAt25 = charAt(this.f4393bp + i8 + 3);
                        char cCharAt26 = charAt(this.f4393bp + i8 + 4);
                        char cCharAt27 = charAt(this.f4393bp + i8 + 5);
                        char cCharAt28 = charAt(this.f4393bp + i8 + 6);
                        if (!checkTime(cCharAt23, cCharAt24, cCharAt25, cCharAt26, cCharAt27, cCharAt28)) {
                            return false;
                        }
                        setTime(cCharAt23, cCharAt24, cCharAt25, cCharAt26, cCharAt27, cCharAt28);
                        this.calendar.set(14, 0);
                        if (this.calendar.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs = TimeZone.getAvailableIDs(0);
                            if (availableIDs.length > 0) {
                                this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                            }
                        }
                        this.token = 5;
                        return true;
                    }
                    c17 = 'T';
                }
                if (cCharAt22 != c17 && (cCharAt22 != ' ' || z)) {
                    if (cCharAt22 == '\"' || cCharAt22 == 26 || cCharAt22 == 26085 || cCharAt22 == 51068) {
                        this.calendar.set(11, 0);
                        this.calendar.set(12, 0);
                        this.calendar.set(13, 0);
                        this.calendar.set(14, 0);
                        int i17 = this.f4393bp + i8;
                        this.f4393bp = i17;
                        this.f4394ch = charAt(i17);
                        this.token = 5;
                        return true;
                    }
                    if ((cCharAt22 != '+' && cCharAt22 != '-') || this.len != i8 + 6 || charAt(this.f4393bp + i8 + 3) != ':' || charAt(this.f4393bp + i8 + 4) != '0' || charAt(this.f4393bp + i8 + 5) != '0') {
                        return false;
                    }
                    setTime('0', '0', '0', '0', '0', '0');
                    this.calendar.set(14, 0);
                    setTimeZone(cCharAt22, charAt(this.f4393bp + i8 + 1), charAt(this.f4393bp + i8 + 2));
                    return true;
                }
                if (i < i8 + 9 || charAt(this.f4393bp + i8 + 3) != ':' || charAt(this.f4393bp + i8 + 6) != ':') {
                    return false;
                }
                char cCharAt29 = charAt(this.f4393bp + i8 + 1);
                char cCharAt30 = charAt(this.f4393bp + i8 + 2);
                char cCharAt31 = charAt(this.f4393bp + i8 + 4);
                char cCharAt32 = charAt(this.f4393bp + i8 + 5);
                char cCharAt33 = charAt(this.f4393bp + i8 + 7);
                char cCharAt34 = charAt(this.f4393bp + i8 + 8);
                if (!checkTime(cCharAt29, cCharAt30, cCharAt31, cCharAt32, cCharAt33, cCharAt34)) {
                    return false;
                }
                setTime(cCharAt29, cCharAt30, cCharAt31, cCharAt32, cCharAt33, cCharAt34);
                if (charAt(this.f4393bp + i8 + 9) == '.') {
                    int i18 = i8 + 11;
                    if (i < i18 || (cCharAt5 = charAt(this.f4393bp + i8 + 10)) < '0' || cCharAt5 > '9') {
                        return false;
                    }
                    int i19 = cCharAt5 - '0';
                    if (i <= i18 || (cCharAt7 = charAt(this.f4393bp + i8 + 11)) < '0' || cCharAt7 > '9') {
                        i9 = 1;
                    } else {
                        i19 = (i19 * 10) + (cCharAt7 - '0');
                        i9 = 2;
                    }
                    if (i9 != 2 || (cCharAt6 = charAt(this.f4393bp + i8 + 12)) < '0' || cCharAt6 > '9') {
                        i10 = i19;
                    } else {
                        i10 = (cCharAt6 - '0') + (i19 * 10);
                        i9 = 3;
                    }
                } else {
                    i9 = -1;
                    i10 = 0;
                }
                this.calendar.set(14, i10);
                char cCharAt35 = charAt(this.f4393bp + i8 + 10 + i9);
                if (cCharAt35 == ' ') {
                    i9++;
                    cCharAt35 = charAt(this.f4393bp + i8 + 10 + i9);
                }
                char c18 = cCharAt35;
                if (c18 == '+' || c18 == '-') {
                    char cCharAt36 = charAt(this.f4393bp + i8 + 10 + i9 + 1);
                    if (cCharAt36 < '0' || cCharAt36 > '1' || (cCharAt3 = charAt(this.f4393bp + i8 + 10 + i9 + 2)) < '0' || cCharAt3 > '9') {
                        return false;
                    }
                    char cCharAt37 = charAt(this.f4393bp + i8 + 10 + i9 + 3);
                    char c19 = '3';
                    if (cCharAt37 == ':') {
                        char cCharAt38 = charAt(this.f4393bp + i8 + 10 + i9 + 4);
                        cCharAt4 = charAt(this.f4393bp + i8 + 10 + i9 + 5);
                        if (cCharAt38 == '4' && cCharAt4 == '5') {
                            if (cCharAt36 != '1' || (cCharAt3 != '2' && cCharAt3 != '3')) {
                                if (cCharAt36 != '0') {
                                    return false;
                                }
                                if (cCharAt3 != '5' && cCharAt3 != '8') {
                                    return false;
                                }
                            }
                        } else if ((cCharAt38 != '0' && cCharAt38 != '3') || cCharAt4 != '0') {
                            return false;
                        }
                        c19 = cCharAt38;
                        i11 = 6;
                    } else {
                        if (cCharAt37 == '0') {
                            char cCharAt39 = charAt(this.f4393bp + i8 + 10 + i9 + 4);
                            if (cCharAt39 != '0' && cCharAt39 != '3') {
                                return false;
                            }
                            c19 = cCharAt39;
                        } else {
                            if (cCharAt37 != '3' || charAt(this.f4393bp + i8 + 10 + i9 + 4) != '0') {
                                if (cCharAt37 == '4' && charAt(this.f4393bp + i8 + 10 + i9 + 4) == '5') {
                                    cCharAt4 = '5';
                                    i11 = 5;
                                    c19 = '4';
                                } else {
                                    c19 = '0';
                                }
                            }
                            cCharAt4 = '0';
                        }
                        i11 = 5;
                        cCharAt4 = '0';
                    }
                    setTimeZone(c18, cCharAt36, cCharAt3, c19, cCharAt4);
                } else if (c18 == 'Z') {
                    if (this.calendar.getTimeZone().getRawOffset() != 0) {
                        String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                        if (availableIDs2.length > 0) {
                            this.calendar.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                        }
                    }
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                int i20 = i8 + 10 + i9 + i11;
                char cCharAt40 = charAt(this.f4393bp + i20);
                if (cCharAt40 != 26 && cCharAt40 != '\"') {
                    return false;
                }
                int i21 = this.f4393bp + i20;
                this.f4393bp = i21;
                this.f4394ch = charAt(i21);
                this.token = 5;
                return true;
            }
            z2 = false;
            c = ':';
            i2 = 5;
        }
        if (z) {
            return z2;
        }
        char cCharAt41 = charAt(this.f4393bp + 8);
        boolean z3 = cCharAt13 == '-' && cCharAt16 == '-';
        boolean z4 = z3 && i == 16;
        boolean z5 = z3 && i == 17;
        if (z5 || z4) {
            cCharAt = charAt(this.f4393bp + 9);
            c2 = cCharAt14;
            c3 = cCharAt15;
            c4 = cCharAt41;
        } else if (cCharAt13 == '-' && cCharAt15 == '-') {
            c3 = cCharAt14;
            cCharAt = cCharAt16;
            c2 = '0';
            c4 = '0';
        } else {
            c2 = cCharAt13;
            c3 = cCharAt14;
            c4 = cCharAt15;
            cCharAt = cCharAt16;
        }
        if (!checkDate(cCharAt9, cCharAt10, cCharAt11, cCharAt12, c2, c3, c4, cCharAt)) {
            return false;
        }
        setCalendar(cCharAt9, cCharAt10, cCharAt11, cCharAt12, c2, c3, c4, cCharAt);
        if (i != 8) {
            char cCharAt42 = charAt(this.f4393bp + 9);
            char cCharAt43 = charAt(this.f4393bp + 10);
            char cCharAt44 = charAt(this.f4393bp + 11);
            char cCharAt45 = charAt(this.f4393bp + 12);
            char cCharAt46 = charAt(this.f4393bp + 13);
            if ((z5 && cCharAt43 == 'T' && cCharAt46 == c && charAt(this.f4393bp + 16) == 'Z') || (z4 && ((cCharAt43 == ' ' || cCharAt43 == 'T') && cCharAt46 == c))) {
                char cCharAt47 = charAt(this.f4393bp + 14);
                cCharAt2 = charAt(this.f4393bp + 15);
                c6 = cCharAt47;
                c8 = cCharAt44;
                c5 = cCharAt45;
                c9 = '0';
                c7 = '0';
            } else {
                c5 = cCharAt42;
                c6 = cCharAt43;
                cCharAt2 = cCharAt44;
                c7 = cCharAt46;
                c8 = cCharAt41;
                c9 = cCharAt45;
            }
            if (!checkTime(c8, c5, c6, cCharAt2, c9, c7)) {
                return false;
            }
            if (i != 17 || z5) {
                i7 = 0;
            } else {
                char cCharAt48 = charAt(this.f4393bp + 14);
                char cCharAt49 = charAt(this.f4393bp + 15);
                char cCharAt50 = charAt(this.f4393bp + 16);
                if (cCharAt48 < '0' || cCharAt48 > '9' || cCharAt49 < '0' || cCharAt49 > '9' || cCharAt50 < '0' || cCharAt50 > '9') {
                    return false;
                }
                i7 = ((cCharAt48 - '0') * 100) + ((cCharAt49 - '0') * 10) + (cCharAt50 - '0');
            }
            i4 = ((c9 - '0') * 10) + (c7 - '0');
            i6 = ((c8 - '0') * 10) + (c5 - '0');
            i5 = i7;
            i3 = ((c6 - '0') * 10) + (cCharAt2 - '0');
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        this.calendar.set(11, i6);
        this.calendar.set(12, i3);
        this.calendar.set(13, i4);
        this.calendar.set(14, i5);
        this.token = i2;
        return true;
    }

    public void setTime(char c, char c2, char c3, char c4, char c5, char c6) {
        this.calendar.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.calendar.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    public void setTimeZone(char c, char c2, char c3) {
        setTimeZone(c, c2, c3, '0', '0');
    }

    public void setTimeZone(char c, char c2, char c3, char c4, char c5) {
        int i = ((((c2 - '0') * 10) + (c3 - '0')) * BaseConstants.Time.HOUR) + ((((c4 - '0') * 10) + (c5 - '0')) * 60000);
        if (c == '-') {
            i = -i;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i) {
            this.calendar.setTimeZone(new SimpleTimeZone(i, Integer.toString(i)));
        }
    }

    private void setCalendar(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        calendar.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.calendar.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.calendar.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i = this.f4393bp;
        int i2 = this.len;
        if (i != i2) {
            return this.f4394ch == 26 && i + 1 >= i2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
    
        if (r12 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r4 >= 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
    
        if (r7 == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
    
        if (r12 == '\"') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0073, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0074, code lost:
    
        r15 = r15 + 2;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007f, code lost:
    
        if (r12 == ',') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0081, code lost:
    
        if (r12 != '}') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0088, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r12) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008a, code lost:
    
        r15 = r11 + 1;
        r12 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0091, code lost:
    
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0094, code lost:
    
        r14.f4393bp = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009a, code lost:
    
        if (r12 != ',') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009c, code lost:
    
        r14.f4393bp = r11;
        r14.f4394ch = charAt(r11);
        r14.matchStat = 3;
        r14.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a9, code lost:
    
        if (r3 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ac, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ad, code lost:
    
        if (r12 != '}') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        r14.f4393bp = r11;
        r8 = charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b5, code lost:
    
        if (r8 != ',') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b7, code lost:
    
        r14.token = 16;
        r15 = r14.f4393bp + 1;
        r14.f4393bp = r15;
        r14.f4394ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c7, code lost:
    
        if (r8 != ']') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c9, code lost:
    
        r14.token = 15;
        r15 = r14.f4393bp + 1;
        r14.f4393bp = r15;
        r14.f4394ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d9, code lost:
    
        if (r8 != '}') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00db, code lost:
    
        r14.token = 13;
        r15 = r14.f4393bp + 1;
        r14.f4393bp = r15;
        r14.f4394ch = charAt(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ed, code lost:
    
        if (r8 != 26) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ef, code lost:
    
        r14.token = 20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f3, code lost:
    
        r14.matchStat = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00fb, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r8) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00fd, code lost:
    
        r8 = r14.f4393bp + 1;
        r14.f4393bp = r8;
        r8 = charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        r14.f4393bp = r1;
        r14.f4394ch = r2;
        r14.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r3 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0111, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x007a, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return r4;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int scanFieldInt(char[] cArr) {
        this.matchStat = 0;
        int i = this.f4393bp;
        char c = this.f4394ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.f4393bp + cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(length);
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2 = length + 2;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = cCharAt - '0';
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = charAt(i2);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            int i5 = i3 * 10;
            if (i5 < i3) {
                this.matchStat = -1;
                return 0;
            }
            i3 = i5 + (cCharAt2 - '0');
            i2 = i4;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i = this.f4393bp;
        char c = this.f4394ch;
        while (!charArrayCompare(this.text, this.f4393bp, cArr)) {
            if (JSONLexerBase.isWhitespace(this.f4394ch)) {
                next();
            } else {
                this.matchStat = -2;
                return stringDefaultValue();
            }
        }
        int length = this.f4393bp + cArr.length;
        int i2 = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int iIndexOf = indexOf(Typography.quote, i2);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i2, iIndexOf - i2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i3 = 0;
                for (int i4 = iIndexOf - 1; i4 >= 0 && charAt(i4) == '\\'; i4--) {
                    i3++;
                }
                if (i3 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
            }
            int i5 = this.f4393bp;
            int length2 = iIndexOf - ((cArr.length + i5) + 1);
            strSubString = JSONLexerBase.readString(sub_chars(i5 + cArr.length + 1, length2), length2);
        }
        char cCharAt = charAt(iIndexOf + 1);
        while (cCharAt != ',' && cCharAt != '}') {
            if (JSONLexerBase.isWhitespace(cCharAt)) {
                char cCharAt2 = charAt(iIndexOf + 2);
                iIndexOf++;
                cCharAt = cCharAt2;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        this.f4393bp = iIndexOf + 1;
        this.f4394ch = cCharAt;
        if (cCharAt == ',') {
            int i6 = iIndexOf + 2;
            this.f4393bp = i6;
            this.f4394ch = charAt(i6);
            this.matchStat = 3;
            return strSubString;
        }
        int i7 = iIndexOf + 2;
        this.f4393bp = i7;
        char cCharAt3 = charAt(i7);
        if (cCharAt3 == ',') {
            this.token = 16;
            int i8 = this.f4393bp + 1;
            this.f4393bp = i8;
            this.f4394ch = charAt(i8);
        } else if (cCharAt3 == ']') {
            this.token = 15;
            int i9 = this.f4393bp + 1;
            this.f4393bp = i9;
            this.f4394ch = charAt(i9);
        } else if (cCharAt3 == '}') {
            this.token = 13;
            int i10 = this.f4393bp + 1;
            this.f4393bp = i10;
            this.f4394ch = charAt(i10);
        } else if (cCharAt3 == 26) {
            this.token = 20;
        } else {
            this.f4393bp = i;
            this.f4394ch = c;
            this.matchStat = -1;
            return stringDefaultValue();
        }
        this.matchStat = 4;
        return strSubString;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        long j;
        Date date;
        char cCharAt;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        int i = this.f4393bp;
        char c = this.f4394ch;
        if (!charArrayCompare(this.text, i, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.f4393bp + cArr.length;
        int i2 = length + 1;
        char cCharAt3 = charAt(length);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf(Typography.quote, i2);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.f4393bp = i2;
            if (scanISO8601DateIfMatch(false, iIndexOf - i2)) {
                date = this.calendar.getTime();
                cCharAt = charAt(iIndexOf + 1);
                this.f4393bp = i;
                while (cCharAt != ',' && cCharAt != '}') {
                    if (JSONLexerBase.isWhitespace(cCharAt)) {
                        int i3 = iIndexOf + 1;
                        char cCharAt4 = charAt(iIndexOf + 2);
                        iIndexOf = i3;
                        cCharAt = cCharAt4;
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.f4393bp = iIndexOf + 1;
                this.f4394ch = cCharAt;
            } else {
                this.f4393bp = i;
                this.matchStat = -1;
                return null;
            }
        } else {
            char c2 = '9';
            char c3 = '0';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i2);
                i2 = length + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                j = 0;
            } else {
                long j2 = cCharAt3 - '0';
                while (true) {
                    int i4 = i2 + 1;
                    cCharAt2 = charAt(i2);
                    if (cCharAt2 < c3 || cCharAt2 > c2) {
                        break;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt2 - '0'));
                    i2 = i4;
                    c2 = '9';
                    c3 = '0';
                }
                if (cCharAt2 == ',' || cCharAt2 == '}') {
                    this.f4393bp = i2;
                }
                long j3 = j2;
                cCharAt3 = cCharAt2;
                j = j3;
            }
            if (j < 0) {
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
            cCharAt = cCharAt3;
        }
        if (cCharAt == ',') {
            int i5 = this.f4393bp + 1;
            this.f4393bp = i5;
            this.f4394ch = charAt(i5);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        int i6 = this.f4393bp + 1;
        this.f4393bp = i6;
        char cCharAt5 = charAt(i6);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i7 = this.f4393bp + 1;
            this.f4393bp = i7;
            this.f4394ch = charAt(i7);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i8 = this.f4393bp + 1;
            this.f4393bp = i8;
            this.f4394ch = charAt(i8);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i9 = this.f4393bp + 1;
            this.f4393bp = i9;
            this.f4394ch = charAt(i9);
        } else if (cCharAt5 == 26) {
            this.token = 20;
        } else {
            this.f4393bp = i;
            this.f4394ch = c;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f4393bp, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f4393bp + cArr.length;
        int i = length + 1;
        if (charAt(length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(i);
            if (cCharAt == '\"') {
                this.f4393bp = i2;
                char cCharAt2 = charAt(i2);
                this.f4394ch = cCharAt2;
                while (cCharAt2 != ',') {
                    if (cCharAt2 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i3 = this.f4393bp + 1;
                            this.f4393bp = i3;
                            this.f4394ch = charAt(i3);
                        } else if (current == ']') {
                            this.token = 15;
                            int i4 = this.f4393bp + 1;
                            this.f4393bp = i4;
                            this.f4394ch = charAt(i4);
                        } else if (current == '}') {
                            this.token = 13;
                            int i5 = this.f4393bp + 1;
                            this.f4393bp = i5;
                            this.f4394ch = charAt(i5);
                        } else if (current == 26) {
                            this.token = 20;
                        } else {
                            this.matchStat = -1;
                            return 0L;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (JSONLexerBase.isWhitespace(cCharAt2)) {
                        int i6 = this.f4393bp + 1;
                        this.f4393bp = i6;
                        cCharAt2 = charAt(i6);
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                int i7 = this.f4393bp + 1;
                this.f4393bp = i7;
                this.f4394ch = charAt(i7);
                this.matchStat = 3;
                return j;
            }
            if (i2 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) cCharAt)) * 1099511628211L;
            i = i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
    
        if (r9 != ']') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00df, code lost:
    
        if (r3.size() != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e1, code lost:
    
        r2 = charAt(r1);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
    
        r17.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ef, code lost:
    
        return null;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        int i;
        char cCharAt;
        boolean z;
        int i2;
        char cCharAt2;
        this.matchStat = 0;
        while (true) {
            char c = this.f4394ch;
            if (c != '\n' && c != ' ') {
                break;
            }
            int i3 = this.f4393bp + 1;
            this.f4393bp = i3;
            this.f4394ch = i3 >= this.len ? (char) 26 : this.text.charAt(i3);
        }
        if (!charArrayCompare(this.text, this.f4393bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i4 = this.f4393bp;
        char c2 = this.f4394ch;
        int length = cArr.length + i4;
        int i5 = length + 1;
        if (charAt(length) != '[') {
            if (this.text.startsWith("ull", i5)) {
                int i6 = length + 4;
                i = length + 5;
                cCharAt = charAt(i6);
                collectionNewCollectionByType = null;
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            int i7 = length + 2;
            char cCharAt3 = charAt(i5);
            while (true) {
                if (cCharAt3 != '\"') {
                    if (cCharAt3 != 'n' || !this.text.startsWith("ull", i7)) {
                        break;
                    }
                    i2 = i7 + 4;
                    cCharAt2 = charAt(i7 + 3);
                    collectionNewCollectionByType.add(null);
                } else {
                    int iIndexOf = indexOf(Typography.quote, i7);
                    if (iIndexOf == -1) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i7, iIndexOf - i7);
                    if (strSubString.indexOf(92) != -1) {
                        while (true) {
                            int i8 = 0;
                            for (int i9 = iIndexOf - 1; i9 >= 0 && charAt(i9) == '\\'; i9--) {
                                i8++;
                            }
                            if (i8 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
                        }
                        int i10 = iIndexOf - i7;
                        strSubString = JSONLexerBase.readString(sub_chars(i7, i10), i10);
                    }
                    int i11 = iIndexOf + 1;
                    i2 = iIndexOf + 2;
                    cCharAt2 = charAt(i11);
                    collectionNewCollectionByType.add(strSubString);
                }
                if (cCharAt2 == ',') {
                    i7 = i2 + 1;
                    cCharAt3 = charAt(i2);
                } else if (cCharAt2 == ']') {
                    i = i2 + 1;
                    cCharAt = charAt(i2);
                    while (JSONLexerBase.isWhitespace(cCharAt)) {
                        cCharAt = charAt(i);
                        i++;
                    }
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
        }
        this.f4393bp = i;
        if (cCharAt == ',') {
            this.f4394ch = charAt(i);
            this.matchStat = 3;
            return collectionNewCollectionByType;
        }
        if (cCharAt == '}') {
            char cCharAt4 = charAt(i);
            do {
                if (cCharAt4 == ',') {
                    this.token = 16;
                    int i12 = this.f4393bp + 1;
                    this.f4393bp = i12;
                    this.f4394ch = charAt(i12);
                } else if (cCharAt4 == ']') {
                    this.token = 15;
                    int i13 = this.f4393bp + 1;
                    this.f4393bp = i13;
                    this.f4394ch = charAt(i13);
                } else if (cCharAt4 == '}') {
                    this.token = 13;
                    int i14 = this.f4393bp + 1;
                    this.f4393bp = i14;
                    this.f4394ch = charAt(i14);
                } else if (cCharAt4 == 26) {
                    this.token = 20;
                    this.f4394ch = cCharAt4;
                } else {
                    z = false;
                    while (JSONLexerBase.isWhitespace(cCharAt4)) {
                        int i15 = i + 1;
                        char cCharAt5 = charAt(i);
                        this.f4393bp = i15;
                        z = true;
                        cCharAt4 = cCharAt5;
                        i = i15;
                    }
                }
                this.matchStat = 4;
                return collectionNewCollectionByType;
            } while (z);
            this.matchStat = -1;
            return null;
        }
        this.f4394ch = c2;
        this.f4393bp = i4;
        this.matchStat = -1;
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        int i;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        int i2 = this.f4393bp;
        char c = this.f4394ch;
        if (!charArrayCompare(this.text, i2, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.f4393bp + cArr.length;
        int i3 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3 = length + 2;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(i3);
            i3++;
            z = true;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.f4393bp = i2;
            this.f4394ch = c;
            this.matchStat = -1;
            return 0L;
        }
        long j = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            cCharAt = charAt(i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j = (j * 10) + ((long) (cCharAt - '0'));
            i3 = i;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        if (z2) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
            cCharAt = charAt(i);
            i = i3 + 2;
        }
        if (cCharAt == ',' || cCharAt == '}') {
            this.f4393bp = i - 1;
        }
        if (j < 0 && (j != Long.MIN_VALUE || !z)) {
            this.f4393bp = i2;
            this.f4394ch = c;
            this.matchStat = -1;
            return 0L;
        }
        while (cCharAt != ',') {
            if (cCharAt == '}') {
                int i4 = 1;
                int i5 = this.f4393bp + 1;
                this.f4393bp = i5;
                char cCharAt3 = charAt(i5);
                while (true) {
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.f4393bp + i4;
                        this.f4393bp = i6;
                        this.f4394ch = charAt(i6);
                        break;
                    }
                    if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.f4393bp + i4;
                        this.f4393bp = i7;
                        this.f4394ch = charAt(i7);
                        break;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.f4393bp + i4;
                        this.f4393bp = i8;
                        this.f4394ch = charAt(i8);
                        break;
                    }
                    if (cCharAt3 == 26) {
                        this.token = 20;
                        break;
                    }
                    if (JSONLexerBase.isWhitespace(cCharAt3)) {
                        int i9 = this.f4393bp + 1;
                        this.f4393bp = i9;
                        cCharAt3 = charAt(i9);
                        i4 = 1;
                    } else {
                        this.f4393bp = i2;
                        this.f4394ch = c;
                        this.matchStat = -1;
                        return 0L;
                    }
                }
                this.matchStat = 4;
                return z ? -j : j;
            }
            if (JSONLexerBase.isWhitespace(cCharAt)) {
                this.f4393bp = i;
                cCharAt = charAt(i);
                i++;
            } else {
                this.matchStat = -1;
                return 0L;
            }
        }
        int i10 = this.f4393bp + 1;
        this.f4393bp = i10;
        this.f4394ch = charAt(i10);
        this.matchStat = 3;
        this.token = 16;
        return z ? -j : j;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.f4393bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i = this.f4393bp;
        int length = cArr.length + i;
        int i2 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(i2);
            i2 = length + 2;
        }
        if (cCharAt2 != 't') {
            if (cCharAt2 == 'f') {
                int i3 = i2 + 1;
                if (charAt(i2) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i4 = i2 + 2;
                if (charAt(i3) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i5 = i2 + 3;
                if (charAt(i4) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i6 = i2 + 4;
                if (charAt(i5) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z2) {
                    int i7 = i2 + 5;
                    if (charAt(i6) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i6 = i7;
                }
                this.f4393bp = i6;
                cCharAt = charAt(i6);
            } else if (cCharAt2 == '1') {
                if (z2) {
                    int i8 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i8;
                }
                this.f4393bp = i2;
                cCharAt = charAt(i2);
            } else if (cCharAt2 == '0') {
                if (z2) {
                    int i9 = i2 + 1;
                    if (charAt(i2) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i2 = i9;
                }
                this.f4393bp = i2;
                cCharAt = charAt(i2);
            } else {
                this.matchStat = -1;
                return false;
            }
            z = false;
            while (true) {
                if (cCharAt != ',') {
                    int i10 = this.f4393bp + 1;
                    this.f4393bp = i10;
                    this.f4394ch = charAt(i10);
                    this.matchStat = 3;
                    this.token = 16;
                    break;
                }
                if (cCharAt == '}') {
                    int i11 = this.f4393bp + 1;
                    this.f4393bp = i11;
                    char cCharAt3 = charAt(i11);
                    while (true) {
                        if (cCharAt3 == ',') {
                            this.token = 16;
                            int i12 = this.f4393bp + 1;
                            this.f4393bp = i12;
                            this.f4394ch = charAt(i12);
                            break;
                        }
                        if (cCharAt3 == ']') {
                            this.token = 15;
                            int i13 = this.f4393bp + 1;
                            this.f4393bp = i13;
                            this.f4394ch = charAt(i13);
                            break;
                        }
                        if (cCharAt3 == '}') {
                            this.token = 13;
                            int i14 = this.f4393bp + 1;
                            this.f4393bp = i14;
                            this.f4394ch = charAt(i14);
                            break;
                        }
                        if (cCharAt3 == 26) {
                            this.token = 20;
                            break;
                        }
                        if (JSONLexerBase.isWhitespace(cCharAt3)) {
                            int i15 = this.f4393bp + 1;
                            this.f4393bp = i15;
                            cCharAt3 = charAt(i15);
                        } else {
                            this.matchStat = -1;
                            return false;
                        }
                    }
                    this.matchStat = 4;
                } else if (JSONLexerBase.isWhitespace(cCharAt)) {
                    int i16 = this.f4393bp + 1;
                    this.f4393bp = i16;
                    cCharAt = charAt(i16);
                } else {
                    this.f4393bp = i;
                    charAt(i);
                    this.matchStat = -1;
                    return false;
                }
            }
            return z;
        }
        int i17 = i2 + 1;
        if (charAt(i2) != 'r') {
            this.matchStat = -1;
            return false;
        }
        int i18 = i2 + 2;
        if (charAt(i17) != 'u') {
            this.matchStat = -1;
            return false;
        }
        int i19 = i2 + 3;
        if (charAt(i18) != 'e') {
            this.matchStat = -1;
            return false;
        }
        if (z2) {
            int i20 = i2 + 4;
            if (charAt(i19) != '\"') {
                this.matchStat = -1;
                return false;
            }
            i19 = i20;
        }
        this.f4393bp = i19;
        cCharAt = charAt(i19);
        z = true;
        while (true) {
            if (cCharAt != ',') {
            }
            int i162 = this.f4393bp + 1;
            this.f4393bp = i162;
            cCharAt = charAt(i162);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if (r13 != '.') goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0080, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0085, code lost:
    
        if (r13 == '\"') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        r13 = charAt(r12);
        r12 = r3 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r4 >= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0098, code lost:
    
        if (r13 != r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009a, code lost:
    
        r16.f4393bp = r12;
        r16.f4394ch = charAt(r12);
        r16.matchStat = 3;
        r16.token = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (r6 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00aa, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00af, code lost:
    
        if (com.alibaba.fastjson.parser.JSONLexerBase.isWhitespace(r13) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        r13 = charAt(r12);
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b9, code lost:
    
        r16.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
    
        if (r6 == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
    
        return r4;
     */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int scanInt(char c) {
        this.matchStat = 0;
        int i = this.f4393bp;
        int i2 = i + 1;
        char cCharAt = charAt(i);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z = cCharAt == '\"';
        if (z) {
            cCharAt = charAt(i2);
            i2++;
        }
        boolean z2 = cCharAt == '-';
        if (z2) {
            cCharAt = charAt(i2);
            i2++;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            if (cCharAt == 'n') {
                int i3 = i2 + 1;
                if (charAt(i2) == 'u') {
                    int i4 = i2 + 2;
                    if (charAt(i3) == 'l') {
                        int i5 = i2 + 3;
                        if (charAt(i4) == 'l') {
                            this.matchStat = 5;
                            int i6 = i2 + 4;
                            char cCharAt2 = charAt(i5);
                            if (z && cCharAt2 == '\"') {
                                cCharAt2 = charAt(i6);
                                i6 = i2 + 5;
                            }
                            while (cCharAt2 != ',') {
                                if (cCharAt2 == ']') {
                                    this.f4393bp = i6;
                                    this.f4394ch = charAt(i6);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                }
                                if (JSONLexerBase.isWhitespace(cCharAt2)) {
                                    char cCharAt3 = charAt(i6);
                                    i6++;
                                    cCharAt2 = cCharAt3;
                                } else {
                                    this.matchStat = -1;
                                    return 0;
                                }
                            }
                            this.f4393bp = i6;
                            this.f4394ch = charAt(i6);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i7 = cCharAt - '0';
        while (true) {
            int i8 = i2 + 1;
            char cCharAt4 = charAt(i2);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                break;
            }
            int i9 = i7 * 10;
            if (i9 < i7) {
                throw new JSONException("parseInt error : " + subString(i, i2));
            }
            i7 = i9 + (cCharAt4 - '0');
            i2 = i8;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public double scanDouble(char c) {
        int i;
        char cCharAt;
        long j;
        int i2;
        int i3;
        double d;
        char cCharAt2;
        this.matchStat = 0;
        int i4 = this.f4393bp;
        int i5 = i4 + 1;
        char cCharAt3 = charAt(i4);
        boolean z = cCharAt3 == '\"';
        if (z) {
            cCharAt3 = charAt(i5);
            i5 = i4 + 2;
        }
        boolean z2 = cCharAt3 == '-';
        if (z2) {
            cCharAt3 = charAt(i5);
            i5++;
        }
        if (cCharAt3 >= '0') {
            char c2 = '9';
            if (cCharAt3 <= '9') {
                long j2 = cCharAt3 - '0';
                while (true) {
                    i = i5 + 1;
                    cCharAt = charAt(i5);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                    i5 = i;
                }
                if (cCharAt == '.') {
                    int i6 = i5 + 2;
                    char cCharAt4 = charAt(i);
                    if (cCharAt4 < '0' || cCharAt4 > '9') {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt4 - '0'));
                    long j3 = 10;
                    while (true) {
                        i = i6 + 1;
                        cCharAt2 = charAt(i6);
                        if (cCharAt2 < '0' || cCharAt2 > c2) {
                            break;
                        }
                        j2 = (j2 * 10) + ((long) (cCharAt2 - '0'));
                        j3 *= 10;
                        i6 = i;
                        c2 = '9';
                    }
                    long j4 = j3;
                    cCharAt = cCharAt2;
                    j = j4;
                } else {
                    j = 1;
                }
                boolean z3 = cCharAt == 'e' || cCharAt == 'E';
                if (z3) {
                    int i7 = i + 1;
                    char cCharAt5 = charAt(i);
                    if (cCharAt5 == '+' || cCharAt5 == '-') {
                        i += 2;
                        cCharAt = charAt(i7);
                    } else {
                        i = i7;
                        cCharAt = cCharAt5;
                    }
                    while (cCharAt >= '0' && cCharAt <= '9') {
                        int i8 = i + 1;
                        char cCharAt6 = charAt(i);
                        i = i8;
                        cCharAt = cCharAt6;
                    }
                }
                if (!z) {
                    i2 = this.f4393bp;
                    i3 = (i - i2) - 1;
                } else {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                    int i9 = i + 1;
                    char cCharAt7 = charAt(i);
                    i2 = this.f4393bp + 1;
                    i3 = (i9 - i2) - 2;
                    i = i9;
                    cCharAt = cCharAt7;
                }
                if (z3 || i3 >= 18) {
                    d = Double.parseDouble(subString(i2, i3));
                } else {
                    d = j2 / j;
                    if (z2) {
                        d = -d;
                    }
                }
                if (cCharAt == c) {
                    this.f4393bp = i;
                    this.f4394ch = charAt(i);
                    this.matchStat = 3;
                    this.token = 16;
                    return d;
                }
                this.matchStat = -1;
                return d;
            }
        }
        if (cCharAt3 == 'n') {
            int i10 = i5 + 1;
            if (charAt(i5) == 'u') {
                int i11 = i5 + 2;
                if (charAt(i10) == 'l') {
                    int i12 = i5 + 3;
                    if (charAt(i11) == 'l') {
                        this.matchStat = 5;
                        int i13 = i5 + 4;
                        char cCharAt8 = charAt(i12);
                        if (z && cCharAt8 == '\"') {
                            cCharAt8 = charAt(i13);
                            i13 = i5 + 5;
                        }
                        while (cCharAt8 != ',') {
                            if (cCharAt8 == ']') {
                                this.f4393bp = i13;
                                this.f4394ch = charAt(i13);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0.0d;
                            }
                            if (JSONLexerBase.isWhitespace(cCharAt8)) {
                                char cCharAt9 = charAt(i13);
                                i13++;
                                cCharAt8 = cCharAt9;
                            } else {
                                this.matchStat = -1;
                                return 0.0d;
                            }
                        }
                        this.f4393bp = i13;
                        this.f4394ch = charAt(i13);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0.0d;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0.0d;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        int i2 = this.f4393bp;
        int i3 = i2 + 1;
        char cCharAt2 = charAt(i2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(i3);
            i3 = i2 + 2;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(i3);
            i3++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(i3);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
                i3 = i;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i);
                i = i3 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z2)) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c) {
                if (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = charAt(i);
                    i++;
                } else {
                    this.matchStat = -1;
                    return j;
                }
            }
            this.f4393bp = i;
            this.f4394ch = charAt(i);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i4 = i3 + 1;
            if (charAt(i3) == 'u') {
                int i5 = i3 + 2;
                if (charAt(i4) == 'l') {
                    int i6 = i3 + 3;
                    if (charAt(i5) == 'l') {
                        this.matchStat = 5;
                        int i7 = i3 + 4;
                        char cCharAt3 = charAt(i6);
                        if (z && cCharAt3 == '\"') {
                            cCharAt3 = charAt(i7);
                            i7 = i3 + 5;
                        }
                        while (cCharAt3 != ',') {
                            if (cCharAt3 == ']') {
                                this.f4393bp = i7;
                                this.f4394ch = charAt(i7);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (JSONLexerBase.isWhitespace(cCharAt3)) {
                                char cCharAt4 = charAt(i7);
                                i7++;
                                cCharAt3 = cCharAt4;
                            } else {
                                this.matchStat = -1;
                                return 0L;
                            }
                        }
                        this.f4393bp = i7;
                        this.f4394ch = charAt(i7);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c) {
        char cCharAt;
        long j;
        Date date;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        int i = this.f4393bp;
        char c2 = this.f4394ch;
        int i2 = i + 1;
        char cCharAt3 = charAt(i);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf(Typography.quote, i2);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.f4393bp = i2;
            if (scanISO8601DateIfMatch(false, iIndexOf - i2)) {
                date = this.calendar.getTime();
                cCharAt = charAt(iIndexOf + 1);
                this.f4393bp = i;
                while (cCharAt != ',' && cCharAt != ']') {
                    if (JSONLexerBase.isWhitespace(cCharAt)) {
                        int i3 = iIndexOf + 1;
                        char cCharAt4 = charAt(iIndexOf + 2);
                        iIndexOf = i3;
                        cCharAt = cCharAt4;
                    } else {
                        this.f4393bp = i;
                        this.f4394ch = c2;
                        this.matchStat = -1;
                        return null;
                    }
                }
                this.f4393bp = iIndexOf + 1;
                this.f4394ch = cCharAt;
            } else {
                this.f4393bp = i;
                this.f4394ch = c2;
                this.matchStat = -1;
                return null;
            }
        } else {
            char c3 = '9';
            char c4 = '0';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                if (cCharAt3 == 'n') {
                    int i4 = i + 2;
                    if (charAt(i2) == 'u') {
                        int i5 = i + 3;
                        if (charAt(i4) == 'l') {
                            int i6 = i + 4;
                            if (charAt(i5) == 'l') {
                                cCharAt = charAt(i6);
                                this.f4393bp = i6;
                                date = null;
                            }
                        }
                    }
                }
                this.f4393bp = i;
                this.f4394ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i2);
                i2 = i + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    int i7 = i2 + 1;
                    cCharAt2 = charAt(i2);
                    if (cCharAt2 < c4 || cCharAt2 > c3) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt2 - '0'));
                    i2 = i7;
                    c3 = '9';
                    c4 = '0';
                }
                if (cCharAt2 == ',' || cCharAt2 == ']') {
                    this.f4393bp = i2;
                }
                cCharAt = cCharAt2;
            }
            if (j < 0) {
                this.f4393bp = i;
                this.f4394ch = c2;
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i8 = this.f4393bp + 1;
            this.f4393bp = i8;
            this.f4394ch = charAt(i8);
            this.matchStat = 3;
            return date;
        }
        int i9 = this.f4393bp + 1;
        this.f4393bp = i9;
        char cCharAt5 = charAt(i9);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i10 = this.f4393bp + 1;
            this.f4393bp = i10;
            this.f4394ch = charAt(i10);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i11 = this.f4393bp + 1;
            this.f4393bp = i11;
            this.f4394ch = charAt(i11);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i12 = this.f4393bp + 1;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
        } else if (cCharAt5 == 26) {
            this.f4394ch = JSONLexer.EOI;
            this.token = 20;
        } else {
            this.f4393bp = i;
            this.f4394ch = c2;
            this.matchStat = -1;
            return null;
        }
        this.matchStat = 4;
        return date;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i, char[] cArr, int i2, int i3) {
        this.text.getChars(i, i3 + i, cArr, i2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        int i2 = 1;
        int i3 = 0;
        while (i3 < this.f4393bp) {
            if (this.text.charAt(i3) == '\n') {
                i++;
                i2 = 1;
            }
            i3++;
            i2++;
        }
        sb.append("pos ");
        sb.append(this.f4393bp);
        sb.append(", line ");
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        if (this.text.length() < 65535) {
            sb.append(this.text);
        } else {
            sb.append(this.text.substring(0, 65535));
        }
        return sb.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        int i2;
        char cCharAt;
        int i3 = this.f4393bp;
        char c = this.f4394ch;
        while (JSONLexerBase.isWhitespace(this.f4394ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.f4393bp + cArr.length;
            int i4 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i4);
                i4++;
            }
            if (cCharAt2 == ':') {
                i2 = i4 + 1;
                cCharAt = this.text.charAt(i4);
                while (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i2);
                    i2++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i2 = this.f4393bp + 1;
            cCharAt = this.f4394ch;
        }
        if (cCharAt == '[') {
            this.f4393bp = i2;
            this.f4394ch = this.text.charAt(i2);
            String[] strArr = i >= 0 ? new String[i] : new String[4];
            int i5 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.f4394ch)) {
                    next();
                } else {
                    if (this.f4394ch != '\"') {
                        this.f4393bp = i3;
                        this.f4394ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, Typography.quote);
                    if (i5 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i6 = i5 + 1;
                    strArr[i5] = strScanSymbol;
                    while (JSONLexerBase.isWhitespace(this.f4394ch)) {
                        next();
                    }
                    if (this.f4394ch == ',') {
                        next();
                        i5 = i6;
                    } else {
                        if (strArr.length != i6) {
                            String[] strArr3 = new String[i6];
                            System.arraycopy(strArr, 0, strArr3, 0, i6);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.f4394ch)) {
                            next();
                        }
                        if (this.f4394ch == ']') {
                            next();
                            return strArr;
                        }
                        this.f4393bp = i3;
                        this.f4394ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.f4393bp + 1)) {
                int i7 = this.f4393bp + 4;
                this.f4393bp = i7;
                this.f4394ch = this.text.charAt(i7);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.f4394ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.f4393bp + cArr.length;
        int i = length + 1;
        char cCharAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i);
            i++;
        }
        if (cCharAt == ':') {
            this.f4393bp = i;
            this.f4394ch = charAt(i);
            return true;
        }
        this.matchStat = -2;
        return false;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z) {
        int i = this.f4393bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.f4394ch = cCharAt;
                    this.f4393bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '{') {
                if (cCharAt == '}' && !z2 && i2 - 1 == -1) {
                    int i3 = i + 1;
                    this.f4393bp = i3;
                    int length = this.text.length();
                    char cCharAt2 = JSONLexer.EOI;
                    if (i3 == length) {
                        this.f4394ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    char cCharAt3 = this.text.charAt(this.f4393bp);
                    this.f4394ch = cCharAt3;
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i4 = this.f4393bp + 1;
                        this.f4393bp = i4;
                        if (i4 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i4);
                        }
                        this.f4394ch = cCharAt2;
                        return;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        next();
                        return;
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        next();
                        return;
                    } else {
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        for (int i5 = 0; i5 < this.f4393bp; i5++) {
            if (i5 < this.text.length() && this.text.charAt(i5) == ' ') {
                i++;
            }
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    public final void skipArray(boolean z) {
        int i = this.f4393bp;
        boolean z2 = false;
        int i2 = 0;
        while (i < this.text.length()) {
            char cCharAt = this.text.charAt(i);
            if (cCharAt == '\\') {
                if (i >= this.len - 1) {
                    this.f4394ch = cCharAt;
                    this.f4393bp = i;
                    throw new JSONException("illegal str, " + info());
                }
                i++;
            } else if (cCharAt == '\"') {
                z2 = !z2;
            } else if (cCharAt != '[') {
                char cCharAt2 = JSONLexer.EOI;
                if (cCharAt == '{' && z) {
                    int i3 = this.f4393bp + 1;
                    this.f4393bp = i3;
                    if (i3 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i3);
                    }
                    this.f4394ch = cCharAt2;
                    skipObject(z);
                } else if (cCharAt == ']' && !z2 && i2 - 1 == -1) {
                    int i4 = i + 1;
                    this.f4393bp = i4;
                    if (i4 == this.text.length()) {
                        this.f4394ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    } else {
                        this.f4394ch = this.text.charAt(this.f4393bp);
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z2) {
                i2++;
            }
            i++;
        }
        if (i != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    public final void skipString() {
        if (this.f4394ch == '\"') {
            int i = this.f4393bp;
            while (true) {
                i++;
                if (i < this.text.length()) {
                    char cCharAt = this.text.charAt(i);
                    if (cCharAt == '\\') {
                        if (i < this.len - 1) {
                            i++;
                        }
                    } else if (cCharAt == '\"') {
                        String str = this.text;
                        int i2 = i + 1;
                        this.f4393bp = i2;
                        this.f4394ch = str.charAt(i2);
                        return;
                    }
                } else {
                    throw new JSONException("unclosed str");
                }
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index must > 0, but " + i);
        }
        int i2 = this.token;
        if (i2 == 20) {
            return false;
        }
        if (i2 != 14) {
            throw new UnsupportedOperationException();
        }
        for (int i3 = 0; i3 < i; i3++) {
            skipWhitespace();
            char c = this.f4394ch;
            if (c == '\"' || c == '\'') {
                skipString();
                char c2 = this.f4394ch;
                if (c2 != ',') {
                    if (c2 == ']') {
                        next();
                        nextToken(16);
                        return false;
                    }
                    throw new JSONException("illegal json.");
                }
                next();
            } else {
                if (c == '{') {
                    next();
                    this.token = 12;
                    skipObject(false);
                } else if (c == '[') {
                    next();
                    this.token = 14;
                    skipArray(false);
                } else {
                    for (int i4 = this.f4393bp + 1; i4 < this.text.length(); i4++) {
                        char cCharAt = this.text.charAt(i4);
                        if (cCharAt == ',') {
                            int i5 = i4 + 1;
                            this.f4393bp = i5;
                            this.f4394ch = charAt(i5);
                        } else {
                            if (cCharAt == ']') {
                                int i6 = i4 + 1;
                                this.f4393bp = i6;
                                this.f4394ch = charAt(i6);
                                nextToken();
                                return false;
                            }
                        }
                    }
                    throw new JSONException("illegal json.");
                }
                int i7 = this.token;
                if (i7 != 16) {
                    if (i7 == 15) {
                        return false;
                    }
                    throw new UnsupportedOperationException();
                }
            }
        }
        nextToken();
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z) {
        char c;
        int i = this.token;
        int i2 = -1;
        if (i == 20) {
            return -1;
        }
        if (i != 13) {
            int i3 = 15;
            if (i != 15) {
                int i4 = 16;
                if (i != 12 && i != 16) {
                    throw new UnsupportedOperationException(JSONToken.name(this.token));
                }
                while (true) {
                    char c2 = this.f4394ch;
                    if (c2 == '}') {
                        next();
                        nextToken();
                        return i2;
                    }
                    if (c2 == 26) {
                        return i2;
                    }
                    if (c2 != '\"') {
                        skipWhitespace();
                    }
                    if (this.f4394ch == '\"') {
                        int i5 = this.f4393bp + 1;
                        long j2 = -3750763034362895579L;
                        while (true) {
                            if (i5 >= this.text.length()) {
                                break;
                            }
                            char cCharAt = this.text.charAt(i5);
                            if (cCharAt == '\\') {
                                i5++;
                                if (i5 == this.text.length()) {
                                    throw new JSONException("unclosed str, " + info());
                                }
                                cCharAt = this.text.charAt(i5);
                            }
                            if (cCharAt == '\"') {
                                int i6 = i5 + 1;
                                this.f4393bp = i6;
                                this.f4394ch = i6 >= this.text.length() ? (char) 26 : this.text.charAt(this.f4393bp);
                            } else {
                                j2 = (j2 ^ ((long) cCharAt)) * 1099511628211L;
                                i5++;
                            }
                        }
                        if (j2 == j) {
                            if (this.f4394ch != ':') {
                                skipWhitespace();
                            }
                            if (this.f4394ch != ':') {
                                return 3;
                            }
                            int i7 = this.f4393bp + 1;
                            this.f4393bp = i7;
                            char cCharAt2 = i7 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i7);
                            this.f4394ch = cCharAt2;
                            if (cCharAt2 == ',') {
                                int i8 = this.f4393bp + 1;
                                this.f4393bp = i8;
                                this.f4394ch = i8 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i8);
                                this.token = i4;
                                return 3;
                            }
                            if (cCharAt2 == ']') {
                                int i9 = this.f4393bp + 1;
                                this.f4393bp = i9;
                                this.f4394ch = i9 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i9);
                                this.token = i3;
                                return 3;
                            }
                            if (cCharAt2 == '}') {
                                int i10 = this.f4393bp + 1;
                                this.f4393bp = i10;
                                this.f4394ch = i10 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i10);
                                this.token = 13;
                                return 3;
                            }
                            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                                this.f4396sp = 0;
                                this.pos = this.f4393bp;
                                scanNumber();
                                return 3;
                            }
                            nextToken(2);
                            return 3;
                        }
                        if (this.f4394ch != ':') {
                            skipWhitespace();
                        }
                        if (this.f4394ch == ':') {
                            int i11 = this.f4393bp + 1;
                            this.f4393bp = i11;
                            char cCharAt3 = i11 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i11);
                            this.f4394ch = cCharAt3;
                            if (cCharAt3 != '\"' && cCharAt3 != '\'' && cCharAt3 != '{' && cCharAt3 != '[' && cCharAt3 != '0' && cCharAt3 != '1' && cCharAt3 != '2' && cCharAt3 != '3' && cCharAt3 != '4' && cCharAt3 != '5' && cCharAt3 != '6' && cCharAt3 != '7' && cCharAt3 != '8' && cCharAt3 != '9' && cCharAt3 != '+' && cCharAt3 != '-') {
                                skipWhitespace();
                            }
                            char c3 = this.f4394ch;
                            if (c3 == '-' || c3 == '+' || (c3 >= '0' && c3 <= '9')) {
                                next();
                                while (true) {
                                    c = this.f4394ch;
                                    if (c < '0' || c > '9') {
                                        break;
                                    }
                                    next();
                                }
                                if (c == '.') {
                                    next();
                                    while (true) {
                                        char c4 = this.f4394ch;
                                        if (c4 < '0' || c4 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                char c5 = this.f4394ch;
                                if (c5 == 'E' || c5 == 'e') {
                                    next();
                                    char c6 = this.f4394ch;
                                    if (c6 == '-' || c6 == '+') {
                                        next();
                                    }
                                    while (true) {
                                        char c7 = this.f4394ch;
                                        if (c7 < '0' || c7 > '9') {
                                            break;
                                        }
                                        next();
                                    }
                                }
                                if (this.f4394ch != ',') {
                                    skipWhitespace();
                                }
                                if (this.f4394ch == ',') {
                                    next();
                                }
                            } else if (c3 == '\"') {
                                skipString();
                                char c8 = this.f4394ch;
                                if (c8 != ',' && c8 != '}') {
                                    skipWhitespace();
                                }
                                if (this.f4394ch == ',') {
                                    next();
                                }
                            } else if (c3 == 't') {
                                next();
                                if (this.f4394ch == 'r') {
                                    next();
                                    if (this.f4394ch == 'u') {
                                        next();
                                        if (this.f4394ch == 'e') {
                                            next();
                                        }
                                    }
                                }
                                char c9 = this.f4394ch;
                                if (c9 != ',' && c9 != '}') {
                                    skipWhitespace();
                                }
                                if (this.f4394ch == ',') {
                                    next();
                                }
                            } else if (c3 == 'n') {
                                next();
                                if (this.f4394ch == 'u') {
                                    next();
                                    if (this.f4394ch == 'l') {
                                        next();
                                        if (this.f4394ch == 'l') {
                                            next();
                                        }
                                    }
                                }
                                char c10 = this.f4394ch;
                                if (c10 != ',' && c10 != '}') {
                                    skipWhitespace();
                                }
                                if (this.f4394ch == ',') {
                                    next();
                                }
                            } else if (c3 == 'f') {
                                next();
                                if (this.f4394ch == 'a') {
                                    next();
                                    if (this.f4394ch == 'l') {
                                        next();
                                        if (this.f4394ch == 's') {
                                            next();
                                            if (this.f4394ch == 'e') {
                                                next();
                                            }
                                        }
                                    }
                                }
                                char c11 = this.f4394ch;
                                if (c11 != ',' && c11 != '}') {
                                    skipWhitespace();
                                }
                                if (this.f4394ch == ',') {
                                    next();
                                }
                            } else if (c3 == '{') {
                                int i12 = this.f4393bp + 1;
                                this.f4393bp = i12;
                                this.f4394ch = i12 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i12);
                                if (z) {
                                    this.token = 12;
                                    return 1;
                                }
                                skipObject(false);
                                if (this.token == 13) {
                                    return -1;
                                }
                            } else if (c3 == '[') {
                                next();
                                if (z) {
                                    this.token = 14;
                                    return 2;
                                }
                                skipArray(false);
                                if (this.token == 13) {
                                    return -1;
                                }
                            } else {
                                throw new UnsupportedOperationException();
                            }
                            i2 = -1;
                            i3 = 15;
                            i4 = 16;
                        } else {
                            throw new JSONException("illegal json, " + info());
                        }
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        nextToken();
        return -1;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        char c;
        int i = this.token;
        if (i != 12 && i != 16) {
            throw new UnsupportedOperationException();
        }
        while (true) {
            char c2 = this.f4394ch;
            if (c2 == '}') {
                next();
                nextToken();
                this.matchStat = -1;
                return -1;
            }
            char cCharAt = JSONLexer.EOI;
            if (c2 == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (c2 != '\"') {
                skipWhitespace();
            }
            if (this.f4394ch == '\"') {
                int i2 = this.f4393bp + 1;
                long j = -3750763034362895579L;
                while (true) {
                    if (i2 >= this.text.length()) {
                        break;
                    }
                    char cCharAt2 = this.text.charAt(i2);
                    if (cCharAt2 == '\\') {
                        i2++;
                        if (i2 == this.text.length()) {
                            throw new JSONException("unclosed str, " + info());
                        }
                        cCharAt2 = this.text.charAt(i2);
                    }
                    if (cCharAt2 == '\"') {
                        int i3 = i2 + 1;
                        this.f4393bp = i3;
                        this.f4394ch = i3 >= this.text.length() ? (char) 26 : this.text.charAt(this.f4393bp);
                    } else {
                        j = (j ^ ((long) cCharAt2)) * 1099511628211L;
                        i2++;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= jArr.length) {
                        i4 = -1;
                        break;
                    }
                    if (j == jArr[i4]) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1) {
                    if (this.f4394ch != ':') {
                        skipWhitespace();
                    }
                    if (this.f4394ch == ':') {
                        int i5 = this.f4393bp + 1;
                        this.f4393bp = i5;
                        char cCharAt3 = i5 >= this.text.length() ? (char) 26 : this.text.charAt(i5);
                        this.f4394ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i6 = this.f4393bp + 1;
                            this.f4393bp = i6;
                            if (i6 < this.text.length()) {
                                cCharAt = this.text.charAt(i6);
                            }
                            this.f4394ch = cCharAt;
                            this.token = 16;
                        } else if (cCharAt3 == ']') {
                            int i7 = this.f4393bp + 1;
                            this.f4393bp = i7;
                            if (i7 < this.text.length()) {
                                cCharAt = this.text.charAt(i7);
                            }
                            this.f4394ch = cCharAt;
                            this.token = 15;
                        } else if (cCharAt3 == '}') {
                            int i8 = this.f4393bp + 1;
                            this.f4393bp = i8;
                            if (i8 < this.text.length()) {
                                cCharAt = this.text.charAt(i8);
                            }
                            this.f4394ch = cCharAt;
                            this.token = 13;
                        } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            this.f4396sp = 0;
                            this.pos = this.f4393bp;
                            scanNumber();
                        } else {
                            nextToken(2);
                        }
                    }
                    this.matchStat = 3;
                    return i4;
                }
                if (this.f4394ch != ':') {
                    skipWhitespace();
                }
                if (this.f4394ch == ':') {
                    int i9 = this.f4393bp + 1;
                    this.f4393bp = i9;
                    char cCharAt4 = i9 >= this.text.length() ? (char) 26 : this.text.charAt(i9);
                    this.f4394ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c3 = this.f4394ch;
                    if (c3 == '-' || c3 == '+' || (c3 >= '0' && c3 <= '9')) {
                        next();
                        while (true) {
                            c = this.f4394ch;
                            if (c < '0' || c > '9') {
                                break;
                            }
                            next();
                        }
                        if (c == '.') {
                            next();
                            while (true) {
                                char c4 = this.f4394ch;
                                if (c4 < '0' || c4 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c5 = this.f4394ch;
                        if (c5 == 'E' || c5 == 'e') {
                            next();
                            char c6 = this.f4394ch;
                            if (c6 == '-' || c6 == '+') {
                                next();
                            }
                            while (true) {
                                char c7 = this.f4394ch;
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.f4394ch != ',') {
                            skipWhitespace();
                        }
                        if (this.f4394ch == ',') {
                            next();
                        }
                    } else if (c3 == '\"') {
                        skipString();
                        char c8 = this.f4394ch;
                        if (c8 != ',' && c8 != '}') {
                            skipWhitespace();
                        }
                        if (this.f4394ch == ',') {
                            next();
                        }
                    } else if (c3 == '{') {
                        int i10 = this.f4393bp + 1;
                        this.f4393bp = i10;
                        if (i10 < this.text.length()) {
                            cCharAt = this.text.charAt(i10);
                        }
                        this.f4394ch = cCharAt;
                        skipObject(false);
                    } else if (c3 == '[') {
                        next();
                        skipArray(false);
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else {
                    throw new JSONException("illegal json, " + info());
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int iIndexOf;
        if (!this.text.startsWith("\"@type\":\"", this.f4393bp) || (iIndexOf = this.text.indexOf(34, this.f4393bp + 9)) == -1) {
            return null;
        }
        int i = this.f4393bp + 9;
        this.f4393bp = i;
        int iCharAt = 0;
        while (i < iIndexOf) {
            iCharAt = (iCharAt * 31) + this.text.charAt(i);
            i++;
        }
        int i2 = this.f4393bp;
        String strAddSymbol = addSymbol(i2, iIndexOf - i2, iCharAt, symbolTable);
        char cCharAt = this.text.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        int i3 = iIndexOf + 2;
        this.f4393bp = i3;
        this.f4394ch = this.text.charAt(i3);
        return strAddSymbol;
    }
}
