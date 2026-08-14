package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JSONLexerBase implements JSONLexer, Closeable {
    protected static final int INT_MULTMIN_RADIX_TEN = -214748364;
    protected static final long MULTMIN_RADIX_TEN = -922337203685477580L;

    /* JADX INFO: renamed from: bp */
    protected int f4393bp;

    /* JADX INFO: renamed from: ch */
    protected char f4394ch;
    protected int eofPos;
    protected int features;
    protected boolean hasSpecial;

    /* JADX INFO: renamed from: np */
    protected int f4395np;
    protected int pos;
    protected char[] sbuf;

    /* JADX INFO: renamed from: sp */
    protected int f4396sp;
    protected String stringDefaultValue;
    protected int token;
    private static final ThreadLocal<char[]> SBUF_LOCAL = new ThreadLocal<>();
    protected static final char[] typeFieldName = ("\"" + JSON.DEFAULT_TYPE_KEY + "\":\"").toCharArray();
    protected static final int[] digits = new int[103];
    protected Calendar calendar = null;
    protected TimeZone timeZone = JSON.defaultTimeZone;
    protected Locale locale = JSON.defaultLocale;
    public int matchStat = 0;
    protected int nanos = 0;

    public static boolean isWhitespace(char c) {
        return c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b');
    }

    public abstract String addSymbol(int i, int i2, int i3, SymbolTable symbolTable);

    public abstract void arrayCopy(int i, char[] cArr, int i2, int i3);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract byte[] bytesValue();

    public abstract boolean charArrayCompare(char[] cArr);

    public abstract char charAt(int i);

    public abstract void copyTo(int i, int i2, char[] cArr);

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract BigDecimal decimalValue();

    public abstract int indexOf(char c, int i);

    public abstract boolean isEOF();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract char next();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String numberString();

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public abstract String stringVal();

    public abstract String subString(int i, int i2);

    public abstract char[] sub_chars(int i, int i2);

    public void lexError(String str, Object... objArr) {
        this.token = 1;
    }

    static {
        for (int i = 48; i <= 57; i++) {
            digits[i] = i - 48;
        }
        for (int i2 = 97; i2 <= 102; i2++) {
            digits[i2] = i2 - 87;
        }
        for (int i3 = 65; i3 <= 70; i3++) {
            digits[i3] = i3 - 55;
        }
    }

    public JSONLexerBase(int i) {
        this.stringDefaultValue = null;
        this.features = i;
        if ((i & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
        char[] cArr = SBUF_LOCAL.get();
        this.sbuf = cArr;
        if (cArr == null) {
            this.sbuf = new char[512];
        }
    }

    public final int matchStat() {
        return this.matchStat;
    }

    public void setToken(int i) {
        this.token = i;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextToken() {
        this.f4396sp = 0;
        while (true) {
            this.pos = this.f4393bp;
            char c = this.f4394ch;
            if (c == '/') {
                skipComment();
            } else {
                if (c == '\"') {
                    scanString();
                    return;
                }
                if (c == ',') {
                    next();
                    this.token = 16;
                    return;
                }
                if (c >= '0' && c <= '9') {
                    scanNumber();
                    return;
                }
                if (c == '-') {
                    scanNumber();
                    return;
                }
                switch (c) {
                    case '\b':
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                        next();
                        break;
                    case '\'':
                        if (!isEnabled(Feature.AllowSingleQuotes)) {
                            throw new JSONException("Feature.AllowSingleQuotes is false");
                        }
                        scanStringSingleQuote();
                        return;
                    case '(':
                        next();
                        this.token = 10;
                        return;
                    case ')':
                        next();
                        this.token = 11;
                        return;
                    case '+':
                        next();
                        scanNumber();
                        return;
                    case '.':
                        next();
                        this.token = 25;
                        return;
                    case ':':
                        next();
                        this.token = 17;
                        return;
                    case ';':
                        next();
                        this.token = 24;
                        return;
                    case 'N':
                    case 'S':
                    case 'T':
                    case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                        scanIdent();
                        return;
                    case '[':
                        next();
                        this.token = 14;
                        return;
                    case ']':
                        next();
                        this.token = 15;
                        return;
                    case 'f':
                        scanFalse();
                        return;
                    case 'n':
                        scanNullOrNew();
                        return;
                    case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                        scanTrue();
                        return;
                    case 'x':
                        scanHex();
                        return;
                    case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                        next();
                        this.token = 12;
                        return;
                    case '}':
                        next();
                        this.token = 13;
                        return;
                    default:
                        if (isEOF()) {
                            if (this.token == 20) {
                                throw new JSONException("EOF error");
                            }
                            this.token = 20;
                            int i = this.f4393bp;
                            this.pos = i;
                            this.eofPos = i;
                            return;
                        }
                        char c2 = this.f4394ch;
                        if (c2 <= 31 || c2 == 127) {
                            next();
                        } else {
                            lexError("illegal.char", String.valueOf((int) c2));
                            next();
                            return;
                        }
                        break;
                        break;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x007b A[SYNTHETIC] */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void nextToken(int i) {
        this.f4396sp = 0;
        while (true) {
            if (i == 2) {
                char c = this.f4394ch;
                if (c >= '0' && c <= '9') {
                    this.pos = this.f4393bp;
                    scanNumber();
                    return;
                }
                if (c == '\"') {
                    this.pos = this.f4393bp;
                    scanString();
                    return;
                } else if (c == '[') {
                    this.token = 14;
                    next();
                    return;
                } else if (c == '{') {
                    this.token = 12;
                    next();
                    return;
                }
            } else if (i == 4) {
                char c2 = this.f4394ch;
                if (c2 == '\"') {
                    this.pos = this.f4393bp;
                    scanString();
                    return;
                }
                if (c2 >= '0' && c2 <= '9') {
                    this.pos = this.f4393bp;
                    scanNumber();
                    return;
                } else if (c2 == '[') {
                    this.token = 14;
                    next();
                    return;
                } else if (c2 == '{') {
                    this.token = 12;
                    next();
                    return;
                }
            } else if (i == 12) {
                char c3 = this.f4394ch;
                if (c3 == '{') {
                    this.token = 12;
                    next();
                    return;
                } else if (c3 == '[') {
                    this.token = 14;
                    next();
                    return;
                }
            } else {
                if (i == 18) {
                    nextIdent();
                    return;
                }
                if (i != 20) {
                    switch (i) {
                        case 14:
                            char c4 = this.f4394ch;
                            if (c4 == '[') {
                                this.token = 14;
                                next();
                            } else if (c4 == '{') {
                                this.token = 12;
                                next();
                            }
                            break;
                        case 15:
                            if (this.f4394ch == ']') {
                                this.token = 15;
                                next();
                            }
                            if (this.f4394ch == 26) {
                                this.token = 20;
                            }
                            break;
                        case 16:
                            char c5 = this.f4394ch;
                            if (c5 == ',') {
                                this.token = 16;
                                next();
                            } else if (c5 == '}') {
                                this.token = 13;
                                next();
                            } else if (c5 == ']') {
                                this.token = 15;
                                next();
                            } else if (c5 == 26) {
                                this.token = 20;
                            } else if (c5 == 'n') {
                                scanNullOrNew(false);
                            }
                            break;
                    }
                    return;
                }
                if (this.f4394ch == 26) {
                }
            }
            char c6 = this.f4394ch;
            if (c6 == ' ' || c6 == '\n' || c6 == '\r' || c6 == '\t' || c6 == '\f' || c6 == '\b') {
                next();
            } else {
                nextToken();
                return;
            }
        }
    }

    public final void nextIdent() {
        while (isWhitespace(this.f4394ch)) {
            next();
        }
        char c = this.f4394ch;
        if (c == '_' || c == '$' || Character.isLetter(c)) {
            scanIdent();
        } else {
            nextToken();
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon() {
        nextTokenWithChar(':');
    }

    public final void nextTokenWithChar(char c) {
        this.f4396sp = 0;
        while (true) {
            char c2 = this.f4394ch;
            if (c2 == c) {
                next();
                nextToken();
                return;
            }
            if (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                next();
            } else {
                throw new JSONException("not match " + c + " - " + this.f4394ch + ", info : " + info());
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int token() {
        return this.token;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String tokenName() {
        return JSONToken.name(this.token);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int pos() {
        return this.pos;
    }

    public final String stringDefaultValue() {
        return this.stringDefaultValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0086 -> B:19:0x0051). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Number integerValue() throws NumberFormatException {
        char c;
        long j;
        long j2;
        boolean z = false;
        if (this.f4395np == -1) {
            this.f4395np = 0;
        }
        int i = this.f4395np;
        int i2 = this.f4396sp + i;
        char cCharAt = charAt(i2 - 1);
        if (cCharAt == 'B') {
            i2--;
            c = 'B';
        } else if (cCharAt == 'L') {
            i2--;
            c = 'L';
        } else if (cCharAt != 'S') {
            c = ' ';
        } else {
            i2--;
            c = 'S';
        }
        if (charAt(this.f4395np) == '-') {
            i++;
            j = Long.MIN_VALUE;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i < i2) {
            int i3 = i + 1;
            j2 = -(charAt(i) - '0');
            i = i3;
            if (i < i2) {
                i3 = i + 1;
                int iCharAt = charAt(i) - '0';
                if (j2 < MULTMIN_RADIX_TEN) {
                    return new BigInteger(numberString());
                }
                long j3 = j2 * 10;
                long j4 = iCharAt;
                if (j3 < j + j4) {
                    return new BigInteger(numberString());
                }
                j2 = j3 - j4;
                i = i3;
                if (i < i2) {
                    if (!z) {
                        long j5 = -j2;
                        if (j5 > 2147483647L || c == 'L') {
                            return Long.valueOf(j5);
                        }
                        if (c == 'S') {
                            return Short.valueOf((short) j5);
                        }
                        if (c == 'B') {
                            return Byte.valueOf((byte) j5);
                        }
                        return Integer.valueOf((int) j5);
                    }
                    if (i <= this.f4395np + 1) {
                        throw new NumberFormatException(numberString());
                    }
                    if (j2 < -2147483648L || c == 'L') {
                        return Long.valueOf(j2);
                    }
                    if (c == 'S') {
                        return Short.valueOf((short) j2);
                    }
                    if (c == 'B') {
                        return Byte.valueOf((byte) j2);
                    }
                    return Integer.valueOf((int) j2);
                }
            }
        } else {
            j2 = 0;
            if (i < i2) {
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void nextTokenWithColon(int i) {
        nextTokenWithChar(':');
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public float floatValue() {
        char cCharAt;
        String strNumberString = numberString();
        float f = Float.parseFloat(strNumberString);
        if ((f != 0.0f && f != Float.POSITIVE_INFINITY) || (cCharAt = strNumberString.charAt(0)) <= '0' || cCharAt > '9') {
            return f;
        }
        throw new JSONException("float overflow : " + strNumberString);
    }

    public double doubleValue() {
        return Double.parseDouble(numberString());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void config(Feature feature, boolean z) {
        int iConfig = Feature.config(this.features, feature, z);
        this.features = iConfig;
        if ((iConfig & Feature.InitStringFieldAsEmpty.mask) != 0) {
            this.stringDefaultValue = "";
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(Feature feature) {
        return isEnabled(feature.mask);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isEnabled(int i) {
        return (i & this.features) != 0;
    }

    public final boolean isEnabled(int i, int i2) {
        return ((this.features & i2) == 0 && (i & i2) == 0) ? false : true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final char getCurrent() {
        return this.f4394ch;
    }

    public void skipComment() {
        char c;
        next();
        char c2 = this.f4394ch;
        if (c2 == '/') {
            do {
                next();
                c = this.f4394ch;
                if (c == '\n') {
                    next();
                    return;
                }
            } while (c != 26);
            return;
        }
        if (c2 == '*') {
            next();
            while (true) {
                char c3 = this.f4394ch;
                if (c3 == 26) {
                    return;
                }
                if (c3 == '*') {
                    next();
                    if (this.f4394ch == '/') {
                        next();
                        return;
                    }
                } else {
                    next();
                }
            }
        } else {
            throw new JSONException("invalid comment");
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable) {
        skipWhitespace();
        char c = this.f4394ch;
        if (c == '\"') {
            return scanSymbol(symbolTable, Typography.quote);
        }
        if (c == '\'') {
            if (!isEnabled(Feature.AllowSingleQuotes)) {
                throw new JSONException("syntax error");
            }
            return scanSymbol(symbolTable, DinamicTokenizer.TokenSQ);
        }
        if (c == '}') {
            next();
            this.token = 13;
            return null;
        }
        if (c == ',') {
            next();
            this.token = 16;
            return null;
        }
        if (c == 26) {
            this.token = 20;
            return null;
        }
        if (!isEnabled(Feature.AllowUnQuotedFieldNames)) {
            throw new JSONException("syntax error");
        }
        return scanSymbolUnQuoted(symbolTable);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbol(SymbolTable symbolTable, char c) {
        String strAddSymbol;
        this.f4395np = this.f4393bp;
        this.f4396sp = 0;
        boolean z = false;
        int i = 0;
        while (true) {
            char next = next();
            if (next == c) {
                this.token = 4;
                if (!z) {
                    int i2 = this.f4395np;
                    strAddSymbol = addSymbol(i2 == -1 ? 0 : i2 + 1, this.f4396sp, i, symbolTable);
                } else {
                    strAddSymbol = symbolTable.addSymbol(this.sbuf, 0, this.f4396sp, i);
                }
                this.f4396sp = 0;
                next();
                return strAddSymbol;
            }
            if (next == 26) {
                throw new JSONException("unclosed.str");
            }
            if (next == '\\') {
                if (!z) {
                    int i3 = this.f4396sp;
                    char[] cArr = this.sbuf;
                    if (i3 >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i3 <= length) {
                            i3 = length;
                        }
                        char[] cArr2 = new char[i3];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.sbuf = cArr2;
                    }
                    arrayCopy(this.f4395np + 1, this.sbuf, 0, this.f4396sp);
                    z = true;
                }
                char next2 = next();
                if (next2 == '\"') {
                    i = (i * 31) + 34;
                    putChar(Typography.quote);
                } else if (next2 != '\'') {
                    if (next2 != 'F') {
                        if (next2 == '\\') {
                            i = (i * 31) + 92;
                            putChar(DinamicTokenizer.TokenESC);
                        } else if (next2 == 'b') {
                            i = (i * 31) + 8;
                            putChar('\b');
                        } else if (next2 != 'f') {
                            if (next2 == 'n') {
                                i = (i * 31) + 10;
                                putChar('\n');
                            } else if (next2 == 'r') {
                                i = (i * 31) + 13;
                                putChar('\r');
                            } else if (next2 != 'x') {
                                switch (next2) {
                                    case '/':
                                        i = (i * 31) + 47;
                                        putChar(DXTemplateNamePathUtil.DIR);
                                        break;
                                    case '0':
                                        i = (i * 31) + next2;
                                        putChar((char) 0);
                                        break;
                                    case '1':
                                        i = (i * 31) + next2;
                                        putChar((char) 1);
                                        break;
                                    case '2':
                                        i = (i * 31) + next2;
                                        putChar((char) 2);
                                        break;
                                    case '3':
                                        i = (i * 31) + next2;
                                        putChar((char) 3);
                                        break;
                                    case '4':
                                        i = (i * 31) + next2;
                                        putChar((char) 4);
                                        break;
                                    case '5':
                                        i = (i * 31) + next2;
                                        putChar((char) 5);
                                        break;
                                    case '6':
                                        i = (i * 31) + next2;
                                        putChar((char) 6);
                                        break;
                                    case '7':
                                        i = (i * 31) + next2;
                                        putChar((char) 7);
                                        break;
                                    default:
                                        switch (next2) {
                                            case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                                                i = (i * 31) + 9;
                                                putChar('\t');
                                                break;
                                            case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                                                int i4 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
                                                i = (i * 31) + i4;
                                                putChar((char) i4);
                                                break;
                                            case 'v':
                                                i = (i * 31) + 11;
                                                putChar((char) 11);
                                                break;
                                            default:
                                                this.f4394ch = next2;
                                                throw new JSONException("unclosed.str.lit");
                                        }
                                        break;
                                }
                            } else {
                                char next3 = next();
                                this.f4394ch = next3;
                                char next4 = next();
                                this.f4394ch = next4;
                                int[] iArr = digits;
                                char c2 = (char) ((iArr[next3] * 16) + iArr[next4]);
                                i = (i * 31) + c2;
                                putChar(c2);
                            }
                        }
                    }
                    i = (i * 31) + 12;
                    putChar('\f');
                } else {
                    i = (i * 31) + 39;
                    putChar(DinamicTokenizer.TokenSQ);
                }
            } else {
                i = (i * 31) + next;
                if (!z) {
                    this.f4396sp++;
                } else {
                    int i5 = this.f4396sp;
                    char[] cArr3 = this.sbuf;
                    if (i5 == cArr3.length) {
                        putChar(next);
                    } else {
                        this.f4396sp = i5 + 1;
                        cArr3[i5] = next;
                    }
                }
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void resetStringPosition() {
        this.f4396sp = 0;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        return "";
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final String scanSymbolUnQuoted(SymbolTable symbolTable) {
        if (this.token == 1 && this.pos == 0 && this.f4393bp == 1) {
            this.f4393bp = 0;
        }
        boolean[] zArr = IOUtils.firstIdentifierFlags;
        int i = this.f4394ch;
        if (i < zArr.length && !zArr[i]) {
            throw new JSONException("illegal identifier : " + this.f4394ch + info());
        }
        boolean[] zArr2 = IOUtils.identifierFlags;
        this.f4395np = this.f4393bp;
        this.f4396sp = 1;
        while (true) {
            char next = next();
            if (next < zArr2.length && !zArr2[next]) {
                break;
            }
            i = (i * 31) + next;
            this.f4396sp++;
        }
        this.f4394ch = charAt(this.f4393bp);
        this.token = 18;
        if (this.f4396sp == 4 && i == 3392903 && charAt(this.f4395np) == 'n' && charAt(this.f4395np + 1) == 'u' && charAt(this.f4395np + 2) == 'l' && charAt(this.f4395np + 3) == 'l') {
            return null;
        }
        if (symbolTable == null) {
            return subString(this.f4395np, this.f4396sp);
        }
        return addSymbol(this.f4395np, this.f4396sp, i, symbolTable);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void scanString() {
        char next;
        char next2;
        this.f4395np = this.f4393bp;
        this.hasSpecial = false;
        while (true) {
            char next3 = next();
            if (next3 == '\"') {
                this.token = 4;
                this.f4394ch = next();
                return;
            }
            if (next3 == 26) {
                if (isEOF()) {
                    throw new JSONException("unclosed string : " + next3);
                }
                putChar(JSONLexer.EOI);
            } else if (next3 == '\\') {
                if (!this.hasSpecial) {
                    this.hasSpecial = true;
                    int i = this.f4396sp;
                    char[] cArr = this.sbuf;
                    if (i >= cArr.length) {
                        int length = cArr.length * 2;
                        if (i <= length) {
                            i = length;
                        }
                        char[] cArr2 = new char[i];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.sbuf = cArr2;
                    }
                    copyTo(this.f4395np + 1, this.f4396sp, this.sbuf);
                }
                char next4 = next();
                if (next4 == '\"') {
                    putChar(Typography.quote);
                } else if (next4 != '\'') {
                    if (next4 != 'F') {
                        if (next4 == '\\') {
                            putChar(DinamicTokenizer.TokenESC);
                        } else if (next4 == 'b') {
                            putChar('\b');
                        } else if (next4 != 'f') {
                            if (next4 == 'n') {
                                putChar('\n');
                            } else if (next4 == 'r') {
                                putChar('\r');
                            } else if (next4 != 'x') {
                                switch (next4) {
                                    case '/':
                                        putChar(DXTemplateNamePathUtil.DIR);
                                        break;
                                    case '0':
                                        putChar((char) 0);
                                        break;
                                    case '1':
                                        putChar((char) 1);
                                        break;
                                    case '2':
                                        putChar((char) 2);
                                        break;
                                    case '3':
                                        putChar((char) 3);
                                        break;
                                    case '4':
                                        putChar((char) 4);
                                        break;
                                    case '5':
                                        putChar((char) 5);
                                        break;
                                    case '6':
                                        putChar((char) 6);
                                        break;
                                    case '7':
                                        putChar((char) 7);
                                        break;
                                    default:
                                        switch (next4) {
                                            case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                                                putChar('\t');
                                                break;
                                            case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                                                putChar((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                break;
                                            case 'v':
                                                putChar((char) 11);
                                                break;
                                            default:
                                                this.f4394ch = next4;
                                                throw new JSONException("unclosed string : " + next4);
                                        }
                                        break;
                                }
                            } else {
                                next = next();
                                next2 = next();
                                boolean z = (next >= '0' && next <= '9') || (next >= 'a' && next <= 'f') || (next >= 'A' && next <= 'F');
                                boolean z2 = (next2 >= '0' && next2 <= '9') || (next2 >= 'a' && next2 <= 'f') || (next2 >= 'A' && next2 <= 'F');
                                if (z && z2) {
                                    int[] iArr = digits;
                                    putChar((char) ((iArr[next] * 16) + iArr[next2]));
                                }
                            }
                        }
                    }
                    putChar('\f');
                } else {
                    putChar(DinamicTokenizer.TokenSQ);
                }
            } else if (!this.hasSpecial) {
                this.f4396sp++;
            } else {
                int i2 = this.f4396sp;
                char[] cArr3 = this.sbuf;
                if (i2 == cArr3.length) {
                    putChar(next3);
                } else {
                    this.f4396sp = i2 + 1;
                    cArr3[i2] = next3;
                }
            }
        }
        throw new JSONException("invalid escape character \\x" + next + next2);
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setTimeZone(TimeZone timeZone) {
        this.timeZone = timeZone;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final int intValue() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.f4395np == -1) {
            this.f4395np = 0;
        }
        int i3 = this.f4395np;
        int i4 = this.f4396sp + i3;
        if (charAt(i3) == '-') {
            i3++;
            i = Integer.MIN_VALUE;
            z = true;
        } else {
            i = -2147483647;
            z = false;
        }
        if (i3 < i4) {
            i2 = -(charAt(i3) - '0');
            i3++;
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            char cCharAt = charAt(i3);
            if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B') {
                i3 = i5;
                break;
            }
            int i6 = cCharAt - '0';
            if (i2 < -214748364) {
                throw new NumberFormatException(numberString());
            }
            int i7 = i2 * 10;
            if (i7 < i + i6) {
                throw new NumberFormatException(numberString());
            }
            i2 = i7 - i6;
            i3 = i5;
        }
        if (!z) {
            return -i2;
        }
        if (i3 > this.f4395np + 1) {
            return i2;
        }
        throw new NumberFormatException(numberString());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.sbuf;
        if (cArr.length <= 8192) {
            SBUF_LOCAL.set(cArr);
        }
        this.sbuf = null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final boolean isRef() {
        return this.f4396sp == 4 && charAt(this.f4395np + 1) == '$' && charAt(this.f4395np + 2) == 'r' && charAt(this.f4395np + 3) == 'e' && charAt(this.f4395np + 4) == 'f';
    }

    public final int scanType(String str) {
        int i;
        this.matchStat = 0;
        char[] cArr = typeFieldName;
        if (!charArrayCompare(cArr)) {
            return -2;
        }
        int length = this.f4393bp + cArr.length;
        int length2 = str.length();
        for (int i2 = 0; i2 < length2; i2++) {
            if (str.charAt(i2) != charAt(length + i2)) {
                return -1;
            }
        }
        int i3 = length + length2;
        if (charAt(i3) != '\"') {
            return -1;
        }
        int i4 = i3 + 1;
        char cCharAt = charAt(i4);
        this.f4394ch = cCharAt;
        if (cCharAt == ',') {
            int i5 = i3 + 2;
            this.f4394ch = charAt(i5);
            this.f4393bp = i5;
            this.token = 16;
            return 3;
        }
        if (cCharAt == '}') {
            i4 = i3 + 2;
            char cCharAt2 = charAt(i4);
            this.f4394ch = cCharAt2;
            if (cCharAt2 == ',') {
                this.token = 16;
                i = i3 + 3;
                this.f4394ch = charAt(i);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                i = i3 + 3;
                this.f4394ch = charAt(i);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                i = i3 + 3;
                this.f4394ch = charAt(i);
            } else {
                if (cCharAt2 != 26) {
                    return -1;
                }
                this.token = 20;
                this.matchStat = 4;
            }
            i4 = i;
            this.matchStat = 4;
        }
        this.f4393bp = i4;
        return this.matchStat;
    }

    public final boolean matchField(char[] cArr) {
        while (!charArrayCompare(cArr)) {
            if (!isWhitespace(this.f4394ch)) {
                return false;
            }
            next();
        }
        int length = this.f4393bp + cArr.length;
        this.f4393bp = length;
        char cCharAt = charAt(length);
        this.f4394ch = cCharAt;
        if (cCharAt == '{') {
            next();
            this.token = 12;
        } else if (cCharAt == '[') {
            next();
            this.token = 14;
        } else if (cCharAt == 'S' && charAt(this.f4393bp + 1) == 'e' && charAt(this.f4393bp + 2) == 't' && charAt(this.f4393bp + 3) == '[') {
            int i = this.f4393bp + 3;
            this.f4393bp = i;
            this.f4394ch = charAt(i);
            this.token = 21;
        } else {
            nextToken();
        }
        return true;
    }

    public int matchField(long j) {
        throw new UnsupportedOperationException();
    }

    public boolean seekArrayToItem(int i) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long j, boolean z) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long[] jArr) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToFieldDeepScan(long j) {
        throw new UnsupportedOperationException();
    }

    public void skipObject() {
        throw new UnsupportedOperationException();
    }

    public void skipObject(boolean z) {
        throw new UnsupportedOperationException();
    }

    public void skipArray() {
        throw new UnsupportedOperationException();
    }

    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return stringDefaultValue();
        }
        int length = cArr.length;
        int i = length + 1;
        if (charAt(this.f4393bp + length) != '\"') {
            this.matchStat = -1;
            return stringDefaultValue();
        }
        int iIndexOf = indexOf(Typography.quote, this.f4393bp + cArr.length + 1);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        int length2 = this.f4393bp + cArr.length + 1;
        String strSubString = subString(length2, iIndexOf - length2);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i2 = 0;
                for (int i3 = iIndexOf - 1; i3 >= 0 && charAt(i3) == '\\'; i3--) {
                    i2++;
                }
                if (i2 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
            }
            int i4 = this.f4393bp;
            int length3 = iIndexOf - ((cArr.length + i4) + 1);
            strSubString = readString(sub_chars(i4 + cArr.length + 1, length3), length3);
        }
        int i5 = this.f4393bp;
        int length4 = i + (iIndexOf - ((cArr.length + i5) + 1)) + 1;
        int i6 = length4 + 1;
        char cCharAt = charAt(i5 + length4);
        if (cCharAt == ',') {
            int i7 = this.f4393bp + i6;
            this.f4393bp = i7;
            this.f4394ch = charAt(i7);
            this.matchStat = 3;
            return strSubString;
        }
        if (cCharAt == '}') {
            int i8 = length4 + 2;
            char cCharAt2 = charAt(this.f4393bp + i6);
            if (cCharAt2 == ',') {
                this.token = 16;
                int i9 = this.f4393bp + i8;
                this.f4393bp = i9;
                this.f4394ch = charAt(i9);
            } else if (cCharAt2 == ']') {
                this.token = 15;
                int i10 = this.f4393bp + i8;
                this.f4393bp = i10;
                this.f4394ch = charAt(i10);
            } else if (cCharAt2 == '}') {
                this.token = 13;
                int i11 = this.f4393bp + i8;
                this.f4393bp = i11;
                this.f4394ch = charAt(i11);
            } else if (cCharAt2 == 26) {
                this.token = 20;
                this.f4393bp += length4 + 1;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.matchStat = 4;
            return strSubString;
        }
        this.matchStat = -1;
        return stringDefaultValue();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanString(char c) {
        this.matchStat = 0;
        char cCharAt = charAt(this.f4393bp);
        if (cCharAt == 'n') {
            if (charAt(this.f4393bp + 1) == 'u' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 'l') {
                if (charAt(this.f4393bp + 4) == c) {
                    int i = this.f4393bp + 5;
                    this.f4393bp = i;
                    this.f4394ch = charAt(i);
                    this.matchStat = 3;
                    return null;
                }
                this.matchStat = -1;
                return null;
            }
            this.matchStat = -1;
            return null;
        }
        int i2 = 1;
        while (cCharAt != '\"') {
            if (isWhitespace(cCharAt)) {
                cCharAt = charAt(this.f4393bp + i2);
                i2++;
            } else {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int i3 = this.f4393bp + i2;
        int iIndexOf = indexOf(Typography.quote, i3);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(this.f4393bp + i2, iIndexOf - i3);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i4 = 0;
                for (int i5 = iIndexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                    i4++;
                }
                if (i4 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
            }
            int i6 = iIndexOf - i3;
            strSubString = readString(sub_chars(this.f4393bp + 1, i6), i6);
        }
        int i7 = i2 + (iIndexOf - i3) + 1;
        int i8 = i7 + 1;
        char cCharAt2 = charAt(this.f4393bp + i7);
        while (cCharAt2 != c) {
            if (!isWhitespace(cCharAt2)) {
                if (cCharAt2 == ']') {
                    int i9 = this.f4393bp + i8;
                    this.f4393bp = i9;
                    this.f4394ch = charAt(i9);
                    this.matchStat = -1;
                }
                return strSubString;
            }
            cCharAt2 = charAt(this.f4393bp + i8);
            i8++;
        }
        int i10 = this.f4393bp + i8;
        this.f4393bp = i10;
        this.f4394ch = charAt(i10);
        this.matchStat = 3;
        this.token = 16;
        return strSubString;
    }

    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i = length + 1;
        if (charAt(this.f4393bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(this.f4393bp + i);
            if (cCharAt == '\"') {
                int i3 = i + 2;
                char cCharAt2 = charAt(this.f4393bp + i2);
                if (cCharAt2 == ',') {
                    int i4 = this.f4393bp + i3;
                    this.f4393bp = i4;
                    this.f4394ch = charAt(i4);
                    this.matchStat = 3;
                    return j;
                }
                if (cCharAt2 == '}') {
                    int i5 = i + 3;
                    char cCharAt3 = charAt(this.f4393bp + i3);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.f4393bp + i5;
                        this.f4393bp = i6;
                        this.f4394ch = charAt(i6);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.f4393bp + i5;
                        this.f4393bp = i7;
                        this.f4394ch = charAt(i7);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.f4393bp + i5;
                        this.f4393bp = i8;
                        this.f4394ch = charAt(i8);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.f4393bp += i + 2;
                        this.f4394ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) cCharAt)) * 1099511628211L;
            if (cCharAt == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i = i2;
        }
    }

    public long scanEnumSymbol(char[] cArr) {
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i = length + 1;
        if (charAt(this.f4393bp + length) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j = -3750763034362895579L;
        while (true) {
            int i2 = i + 1;
            char cCharAt = charAt(this.f4393bp + i);
            if (cCharAt == '\"') {
                int i3 = i + 2;
                char cCharAt2 = charAt(this.f4393bp + i2);
                if (cCharAt2 == ',') {
                    int i4 = this.f4393bp + i3;
                    this.f4393bp = i4;
                    this.f4394ch = charAt(i4);
                    this.matchStat = 3;
                    return j;
                }
                if (cCharAt2 == '}') {
                    int i5 = i + 3;
                    char cCharAt3 = charAt(this.f4393bp + i3);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i6 = this.f4393bp + i5;
                        this.f4393bp = i6;
                        this.f4394ch = charAt(i6);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i7 = this.f4393bp + i5;
                        this.f4393bp = i7;
                        this.f4394ch = charAt(i7);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i8 = this.f4393bp + i5;
                        this.f4393bp = i8;
                        this.f4394ch = charAt(i8);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.f4393bp += i + 2;
                        this.f4394ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.matchStat = 4;
                    return j;
                }
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) ((cCharAt < 'A' || cCharAt > 'Z') ? cCharAt : cCharAt + ' '))) * 1099511628211L;
            if (cCharAt == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i = i2;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public Enum<?> scanEnum(Class<?> cls, SymbolTable symbolTable, char c) {
        String strScanSymbolWithSeperator = scanSymbolWithSeperator(symbolTable, c);
        if (strScanSymbolWithSeperator == null) {
            return null;
        }
        return Enum.valueOf(cls, strScanSymbolWithSeperator);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public String scanSymbolWithSeperator(SymbolTable symbolTable, char c) {
        int i = 0;
        this.matchStat = 0;
        char cCharAt = charAt(this.f4393bp);
        if (cCharAt == 'n') {
            if (charAt(this.f4393bp + 1) == 'u' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 'l') {
                if (charAt(this.f4393bp + 4) == c) {
                    int i2 = this.f4393bp + 5;
                    this.f4393bp = i2;
                    this.f4394ch = charAt(i2);
                    this.matchStat = 3;
                    return null;
                }
                this.matchStat = -1;
                return null;
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt != '\"') {
            this.matchStat = -1;
            return null;
        }
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = charAt(this.f4393bp + i3);
            if (cCharAt2 == '\"') {
                int i5 = this.f4393bp;
                int i6 = i5 + 1;
                String strAddSymbol = addSymbol(i6, ((i5 + i4) - i6) - 1, i, symbolTable);
                int i7 = i3 + 2;
                char cCharAt3 = charAt(this.f4393bp + i4);
                while (cCharAt3 != c) {
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.f4393bp + i7);
                        i7++;
                    } else {
                        this.matchStat = -1;
                        return strAddSymbol;
                    }
                }
                int i8 = this.f4393bp + i7;
                this.f4393bp = i8;
                this.f4394ch = charAt(i8);
                this.matchStat = 3;
                return strAddSymbol;
            }
            i = (i * 31) + cCharAt2;
            if (cCharAt2 == '\\') {
                this.matchStat = -1;
                return null;
            }
            i3 = i4;
        }
    }

    public Collection<String> newCollectionByType(Class<?> cls) {
        if (cls.isAssignableFrom(HashSet.class)) {
            return new HashSet();
        }
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ArrayList();
        }
        if (cls.isAssignableFrom(LinkedList.class)) {
            return new LinkedList();
        }
        try {
            return (Collection) cls.newInstance();
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
    
        if (r1 != ']') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f0, code lost:
    
        if (r14.size() != 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f2, code lost:
    
        r1 = r13 + 1;
        r13 = charAt(r12.f4393bp + r13);
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0170, code lost:
    
        throw new com.alibaba.fastjson.JSONException("illega str");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        char cCharAt;
        int i;
        int i2;
        char cCharAt2;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int length = cArr.length;
        int i3 = length + 1;
        if (charAt(this.f4393bp + length) != '[') {
            this.matchStat = -1;
            return null;
        }
        int i4 = length + 2;
        char cCharAt3 = charAt(this.f4393bp + i3);
        while (true) {
            if (cCharAt3 == '\"') {
                int iIndexOf = indexOf(Typography.quote, this.f4393bp + i4);
                if (iIndexOf == -1) {
                    throw new JSONException("unclosed str");
                }
                int i5 = this.f4393bp + i4;
                String strSubString = subString(i5, iIndexOf - i5);
                if (strSubString.indexOf(92) != -1) {
                    while (true) {
                        int i6 = 0;
                        for (int i7 = iIndexOf - 1; i7 >= 0 && charAt(i7) == '\\'; i7--) {
                            i6++;
                        }
                        if (i6 % 2 == 0) {
                            break;
                        }
                        iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
                    }
                    int i8 = this.f4393bp;
                    int i9 = iIndexOf - (i8 + i4);
                    strSubString = readString(sub_chars(i8 + i4, i9), i9);
                }
                int i10 = this.f4393bp;
                int i11 = i4 + (iIndexOf - (i10 + i4)) + 1;
                i2 = i11 + 1;
                cCharAt2 = charAt(i10 + i11);
                collectionNewCollectionByType.add(strSubString);
            } else {
                if (cCharAt3 != 'n' || charAt(this.f4393bp + i4) != 'u' || charAt(this.f4393bp + i4 + 1) != 'l' || charAt(this.f4393bp + i4 + 2) != 'l') {
                    break;
                }
                char cCharAt4 = charAt(this.f4393bp + i4 + 3);
                collectionNewCollectionByType.add(null);
                i2 = i4 + 4;
                cCharAt2 = cCharAt4;
            }
            if (cCharAt2 == ',') {
                int i12 = i2 + 1;
                cCharAt3 = charAt(this.f4393bp + i2);
                i4 = i12;
            } else if (cCharAt2 == ']') {
                i = i2 + 1;
                cCharAt = charAt(this.f4393bp + i2);
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (cCharAt == ',') {
            int i13 = this.f4393bp + i;
            this.f4393bp = i13;
            this.f4394ch = charAt(i13);
            this.matchStat = 3;
            return collectionNewCollectionByType;
        }
        if (cCharAt == '}') {
            int i14 = i + 1;
            char cCharAt5 = charAt(this.f4393bp + i);
            if (cCharAt5 == ',') {
                this.token = 16;
                int i15 = this.f4393bp + i14;
                this.f4393bp = i15;
                this.f4394ch = charAt(i15);
            } else if (cCharAt5 == ']') {
                this.token = 15;
                int i16 = this.f4393bp + i14;
                this.f4393bp = i16;
                this.f4394ch = charAt(i16);
            } else if (cCharAt5 == '}') {
                this.token = 13;
                int i17 = this.f4393bp + i14;
                this.f4393bp = i17;
                this.f4394ch = charAt(i17);
            } else if (cCharAt5 == 26) {
                this.f4393bp += i;
                this.token = 20;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return collectionNewCollectionByType;
        }
        this.matchStat = -1;
        return null;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public void scanStringArray(Collection<String> collection, char c) {
        char cCharAt;
        int i;
        int i2;
        char cCharAt2;
        this.matchStat = 0;
        char cCharAt3 = charAt(this.f4393bp);
        char c2 = 'u';
        char c3 = 'l';
        if (cCharAt3 == 'n' && charAt(this.f4393bp + 1) == 'u' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 'l' && charAt(this.f4393bp + 4) == c) {
            int i3 = this.f4393bp + 5;
            this.f4393bp = i3;
            this.f4394ch = charAt(i3);
            this.matchStat = 5;
            return;
        }
        if (cCharAt3 != '[') {
            this.matchStat = -1;
            return;
        }
        char cCharAt4 = charAt(this.f4393bp + 1);
        int i4 = 2;
        while (true) {
            if (cCharAt4 == 'n' && charAt(this.f4393bp + i4) == c2 && charAt(this.f4393bp + i4 + 1) == c3 && charAt(this.f4393bp + i4 + 2) == c3) {
                int i5 = i4 + 3;
                i = i4 + 4;
                cCharAt = charAt(this.f4393bp + i5);
                collection.add(null);
            } else {
                if (cCharAt4 == ']' && collection.size() == 0) {
                    i2 = i4 + 1;
                    cCharAt2 = charAt(this.f4393bp + i4);
                    break;
                }
                if (cCharAt4 != '\"') {
                    this.matchStat = -1;
                    return;
                }
                int i6 = this.f4393bp + i4;
                int iIndexOf = indexOf(Typography.quote, i6);
                if (iIndexOf == -1) {
                    throw new JSONException("unclosed str");
                }
                String strSubString = subString(this.f4393bp + i4, iIndexOf - i6);
                if (strSubString.indexOf(92) != -1) {
                    while (true) {
                        int i7 = 0;
                        for (int i8 = iIndexOf - 1; i8 >= 0 && charAt(i8) == '\\'; i8--) {
                            i7++;
                        }
                        if (i7 % 2 == 0) {
                            break;
                        } else {
                            iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
                        }
                    }
                    int i9 = iIndexOf - i6;
                    strSubString = readString(sub_chars(this.f4393bp + i4, i9), i9);
                }
                int i10 = this.f4393bp;
                int i11 = i4 + (iIndexOf - (i10 + i4)) + 1;
                cCharAt = charAt(i10 + i11);
                collection.add(strSubString);
                i = i11 + 1;
            }
            if (cCharAt == ',') {
                char cCharAt5 = charAt(this.f4393bp + i);
                i4 = i + 1;
                c2 = 'u';
                c3 = 'l';
                cCharAt4 = cCharAt5;
            } else if (cCharAt == ']') {
                i2 = i + 1;
                cCharAt2 = charAt(this.f4393bp + i);
            } else {
                this.matchStat = -1;
                return;
            }
        }
        if (cCharAt2 == c) {
            int i12 = this.f4393bp + i2;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
            this.matchStat = 3;
            return;
        }
        this.matchStat = -1;
    }

    public int scanFieldInt(char[] cArr) {
        int i;
        char cCharAt;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt2 = charAt(this.f4393bp + length);
        boolean z = cCharAt2 == '-';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + i2);
            i2 = length + 2;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i3 = cCharAt2 - '0';
        while (true) {
            i = i2 + 1;
            cCharAt = charAt(this.f4393bp + i2);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i3 = (i3 * 10) + (cCharAt - '0');
            i2 = i;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if ((i3 < 0 || i > cArr.length + 14) && !(i3 == Integer.MIN_VALUE && i == 17 && z)) {
            this.matchStat = -1;
            return 0;
        }
        if (cCharAt == ',') {
            int i4 = this.f4393bp + i;
            this.f4393bp = i4;
            this.f4394ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return z ? -i3 : i3;
        }
        if (cCharAt == '}') {
            int i5 = i2 + 2;
            char cCharAt3 = charAt(this.f4393bp + i);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i6 = this.f4393bp + i5;
                this.f4393bp = i6;
                this.f4394ch = charAt(i6);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i7 = this.f4393bp + i5;
                this.f4393bp = i7;
                this.f4394ch = charAt(i7);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i8 = this.f4393bp + i5;
                this.f4393bp = i8;
                this.f4394ch = charAt(i8);
            } else if (cCharAt3 == 26) {
                this.token = 20;
                this.f4393bp += i2 + 1;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0;
            }
            this.matchStat = 4;
            return z ? -i3 : i3;
        }
        this.matchStat = -1;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x011c, code lost:
    
        r2 = r4;
        r18.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011f, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] scanFieldIntArray(char[] cArr) {
        boolean z;
        int i;
        char cCharAt;
        int i2;
        char cCharAt2;
        int i3;
        int[] iArr;
        this.matchStat = 0;
        int[] iArr2 = null;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i4 = length + 1;
        if (charAt(this.f4393bp + length) != '[') {
            this.matchStat = -2;
            return null;
        }
        int i5 = length + 2;
        char cCharAt3 = charAt(this.f4393bp + i4);
        int[] iArr3 = new int[16];
        if (cCharAt3 == ']') {
            i3 = length + 3;
            cCharAt2 = charAt(this.f4393bp + i5);
            i2 = 0;
        } else {
            int i6 = 0;
            while (true) {
                if (cCharAt3 == '-') {
                    cCharAt3 = charAt(this.f4393bp + i5);
                    i5++;
                    z = true;
                } else {
                    z = false;
                }
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                int i7 = cCharAt3 - '0';
                while (true) {
                    i = i5 + 1;
                    cCharAt = charAt(this.f4393bp + i5);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i7 = (i7 * 10) + (cCharAt - '0');
                    i5 = i;
                }
                if (i6 >= iArr3.length) {
                    int[] iArr4 = new int[(iArr3.length * 3) / 2];
                    System.arraycopy(iArr3, 0, iArr4, 0, i6);
                    iArr3 = iArr4;
                }
                i2 = i6 + 1;
                if (z) {
                    i7 = -i7;
                }
                iArr3[i6] = i7;
                if (cCharAt == ',') {
                    i5 += 2;
                    cCharAt3 = charAt(this.f4393bp + i);
                    iArr = null;
                } else {
                    if (cCharAt == ']') {
                        cCharAt2 = charAt(this.f4393bp + i);
                        i3 = i5 + 2;
                        break;
                    }
                    iArr = null;
                    cCharAt3 = cCharAt;
                    i5 = i;
                }
                iArr2 = iArr;
                i6 = i2;
            }
        }
        if (i2 != iArr3.length) {
            int[] iArr5 = new int[i2];
            System.arraycopy(iArr3, 0, iArr5, 0, i2);
            iArr3 = iArr5;
        }
        if (cCharAt2 == ',') {
            this.f4393bp += i3 - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return iArr3;
        }
        if (cCharAt2 == '}') {
            char cCharAt4 = charAt(this.f4393bp + i3);
            if (cCharAt4 == ',') {
                this.token = 16;
                this.f4393bp += i3;
                next();
            } else if (cCharAt4 == ']') {
                this.token = 15;
                this.f4393bp += i3;
                next();
            } else if (cCharAt4 == '}') {
                this.token = 13;
                this.f4393bp += i3;
                next();
            } else if (cCharAt4 == 26) {
                this.f4393bp += i3;
                this.token = 20;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return iArr3;
        }
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean scanBoolean(char c) {
        boolean z = false;
        this.matchStat = 0;
        char cCharAt = charAt(this.f4393bp);
        int i = 5;
        if (cCharAt == 't') {
            if (charAt(this.f4393bp + 1) == 'r' && charAt(this.f4393bp + 2) == 'u' && charAt(this.f4393bp + 3) == 'e') {
                cCharAt = charAt(this.f4393bp + 4);
            } else {
                this.matchStat = -1;
                return false;
            }
        } else {
            if (cCharAt == 'f') {
                if (charAt(this.f4393bp + 1) == 'a' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 's' && charAt(this.f4393bp + 4) == 'e') {
                    cCharAt = charAt(this.f4393bp + 5);
                    i = 6;
                } else {
                    this.matchStat = -1;
                    return false;
                }
            } else if (cCharAt == '1') {
                cCharAt = charAt(this.f4393bp + 1);
                i = 2;
            } else if (cCharAt == '0') {
                cCharAt = charAt(this.f4393bp + 1);
                i = 2;
            } else {
                i = 1;
            }
            while (cCharAt != c) {
                if (isWhitespace(cCharAt)) {
                    cCharAt = charAt(this.f4393bp + i);
                    i++;
                } else {
                    this.matchStat = -1;
                    return z;
                }
            }
            int i2 = this.f4393bp + i;
            this.f4393bp = i2;
            this.f4394ch = charAt(i2);
            this.matchStat = 3;
            return z;
        }
        z = true;
        while (cCharAt != c) {
        }
        int i22 = this.f4393bp + i;
        this.f4393bp = i22;
        this.f4394ch = charAt(i22);
        this.matchStat = 3;
        return z;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int scanInt(char c) {
        int i;
        int i2;
        char cCharAt;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + 1);
            i = 2;
        } else {
            i = 1;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i);
            i++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            int i3 = cCharAt2 - '0';
            while (true) {
                i2 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i3 = (i3 * 10) + (cCharAt - '0');
                i = i2;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0;
            }
            if (i3 < 0) {
                this.matchStat = -1;
                return 0;
            }
            while (cCharAt != c) {
                if (isWhitespace(cCharAt)) {
                    char cCharAt3 = charAt(this.f4393bp + i2);
                    i2++;
                    cCharAt = cCharAt3;
                } else {
                    this.matchStat = -1;
                    return z2 ? -i3 : i3;
                }
            }
            int i4 = this.f4393bp + i2;
            this.f4393bp = i4;
            this.f4394ch = charAt(i4);
            this.matchStat = 3;
            this.token = 16;
            return z2 ? -i3 : i3;
        }
        if (cCharAt2 == 'n' && charAt(this.f4393bp + i) == 'u' && charAt(this.f4393bp + i + 1) == 'l' && charAt(this.f4393bp + i + 2) == 'l') {
            this.matchStat = 5;
            int i5 = i + 4;
            char cCharAt4 = charAt(this.f4393bp + i + 3);
            if (z && cCharAt4 == '\"') {
                cCharAt4 = charAt(this.f4393bp + i5);
                i5 = i + 5;
            }
            while (cCharAt4 != ',') {
                if (cCharAt4 == ']') {
                    int i6 = this.f4393bp + i5;
                    this.f4393bp = i6;
                    this.f4394ch = charAt(i6);
                    this.matchStat = 5;
                    this.token = 15;
                    return 0;
                }
                if (isWhitespace(cCharAt4)) {
                    cCharAt4 = charAt(this.f4393bp + i5);
                    i5++;
                } else {
                    this.matchStat = -1;
                    return 0;
                }
            }
            int i7 = this.f4393bp + i5;
            this.f4393bp = i7;
            this.f4394ch = charAt(i7);
            this.matchStat = 5;
            this.token = 16;
            return 0;
        }
        this.matchStat = -1;
        return 0;
    }

    public boolean scanFieldBoolean(char[] cArr) {
        int i;
        boolean z;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt = charAt(this.f4393bp + length);
        if (cCharAt == 't') {
            int i3 = length + 2;
            if (charAt(this.f4393bp + i2) != 'r') {
                this.matchStat = -1;
                return false;
            }
            int i4 = length + 3;
            if (charAt(this.f4393bp + i3) != 'u') {
                this.matchStat = -1;
                return false;
            }
            i = length + 4;
            if (charAt(this.f4393bp + i4) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = true;
        } else if (cCharAt == 'f') {
            int i5 = length + 2;
            if (charAt(this.f4393bp + i2) != 'a') {
                this.matchStat = -1;
                return false;
            }
            int i6 = length + 3;
            if (charAt(this.f4393bp + i5) != 'l') {
                this.matchStat = -1;
                return false;
            }
            int i7 = length + 4;
            if (charAt(this.f4393bp + i6) != 's') {
                this.matchStat = -1;
                return false;
            }
            i = length + 5;
            if (charAt(this.f4393bp + i7) != 'e') {
                this.matchStat = -1;
                return false;
            }
            z = false;
        } else {
            this.matchStat = -1;
            return false;
        }
        int i8 = i + 1;
        char cCharAt2 = charAt(this.f4393bp + i);
        if (cCharAt2 == ',') {
            int i9 = this.f4393bp + i8;
            this.f4393bp = i9;
            this.f4394ch = charAt(i9);
            this.matchStat = 3;
            this.token = 16;
            return z;
        }
        if (cCharAt2 == '}') {
            int i10 = i + 2;
            char cCharAt3 = charAt(this.f4393bp + i8);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i11 = this.f4393bp + i10;
                this.f4393bp = i11;
                this.f4394ch = charAt(i11);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i12 = this.f4393bp + i10;
                this.f4393bp = i12;
                this.f4394ch = charAt(i12);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i13 = this.f4393bp + i10;
                this.f4393bp = i13;
                this.f4394ch = charAt(i13);
            } else if (cCharAt3 == 26) {
                this.token = 20;
                this.f4393bp += i + 1;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return false;
            }
            this.matchStat = 4;
            return z;
        }
        this.matchStat = -1;
        return false;
    }

    public long scanFieldLong(char[] cArr) {
        int i;
        char cCharAt;
        boolean z = false;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = cArr.length;
        int i2 = length + 1;
        char cCharAt2 = charAt(this.f4393bp + length);
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(this.f4393bp + i2);
            i2 = length + 2;
            z = true;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.matchStat = -1;
            return 0L;
        }
        long j = cCharAt2 - '0';
        while (true) {
            i = i2 + 1;
            cCharAt = charAt(this.f4393bp + i2);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j = (j * 10) + ((long) (cCharAt - '0'));
            i2 = i;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0L;
        }
        if (i - cArr.length >= 21 || (j < 0 && !(j == Long.MIN_VALUE && z))) {
            this.matchStat = -1;
            return 0L;
        }
        if (cCharAt == ',') {
            int i3 = this.f4393bp + i;
            this.f4393bp = i3;
            this.f4394ch = charAt(i3);
            this.matchStat = 3;
            this.token = 16;
            return z ? -j : j;
        }
        if (cCharAt == '}') {
            int i4 = i2 + 2;
            char cCharAt3 = charAt(this.f4393bp + i);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i5 = this.f4393bp + i4;
                this.f4393bp = i5;
                this.f4394ch = charAt(i5);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i6 = this.f4393bp + i4;
                this.f4393bp = i6;
                this.f4394ch = charAt(i6);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i7 = this.f4393bp + i4;
                this.f4393bp = i7;
                this.f4394ch = charAt(i7);
            } else if (cCharAt3 == 26) {
                this.token = 20;
                this.f4393bp += i2 + 1;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0L;
            }
            this.matchStat = 4;
            return z ? -j : j;
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i;
        int i2;
        char cCharAt;
        char c2;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + 1);
            i = 2;
        } else {
            i = 1;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i);
            i++;
        }
        if (cCharAt2 >= '0') {
            char c3 = '9';
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i2 = i + 1;
                    cCharAt = charAt(this.f4393bp + i);
                    if (cCharAt < '0' || cCharAt > c3) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    i = i2;
                    c3 = '9';
                }
                if (cCharAt == '.') {
                    this.matchStat = -1;
                    return 0L;
                }
                if (j < 0 && (j != Long.MIN_VALUE || !z2)) {
                    throw new NumberFormatException(subString(this.f4393bp, i));
                }
                if (!z) {
                    c2 = c;
                } else {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return 0L;
                    }
                    cCharAt = charAt(this.f4393bp + i2);
                    c2 = c;
                    i2 = i + 2;
                }
                while (cCharAt != c2) {
                    if (isWhitespace(cCharAt)) {
                        cCharAt = charAt(this.f4393bp + i2);
                        i2++;
                    } else {
                        this.matchStat = -1;
                        return j;
                    }
                }
                int i3 = this.f4393bp + i2;
                this.f4393bp = i3;
                this.f4394ch = charAt(i3);
                this.matchStat = 3;
                this.token = 16;
                return z2 ? -j : j;
            }
        }
        if (cCharAt2 == 'n' && charAt(this.f4393bp + i) == 'u' && charAt(this.f4393bp + i + 1) == 'l' && charAt(this.f4393bp + i + 2) == 'l') {
            this.matchStat = 5;
            int i4 = i + 4;
            char cCharAt3 = charAt(this.f4393bp + i + 3);
            if (z && cCharAt3 == '\"') {
                cCharAt3 = charAt(this.f4393bp + i4);
                i4 = i + 5;
            }
            while (cCharAt3 != ',') {
                if (cCharAt3 == ']') {
                    int i5 = this.f4393bp + i4;
                    this.f4393bp = i5;
                    this.f4394ch = charAt(i5);
                    this.matchStat = 5;
                    this.token = 15;
                    return 0L;
                }
                if (isWhitespace(cCharAt3)) {
                    cCharAt3 = charAt(this.f4393bp + i4);
                    i4++;
                } else {
                    this.matchStat = -1;
                    return 0L;
                }
            }
            int i6 = this.f4393bp + i4;
            this.f4393bp = i6;
            this.f4394ch = charAt(i6);
            this.matchStat = 5;
            this.token = 16;
            return 0L;
        }
        this.matchStat = -1;
        return 0L;
    }

    public final float scanFieldFloat(char[] cArr) {
        int i;
        char cCharAt;
        long j;
        int length;
        int i2;
        float f;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0.0f;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cCharAt2 = charAt(this.f4393bp + length2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3 = length2 + 2;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            if (cCharAt2 == 'n' && charAt(this.f4393bp + i3) == 'u' && charAt(this.f4393bp + i3 + 1) == 'l' && charAt(this.f4393bp + i3 + 2) == 'l') {
                this.matchStat = 5;
                int i4 = i3 + 4;
                char cCharAt3 = charAt(this.f4393bp + i3 + 3);
                if (z && cCharAt3 == '\"') {
                    cCharAt3 = charAt(this.f4393bp + i4);
                    i4 = i3 + 5;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        int i5 = this.f4393bp + i4;
                        this.f4393bp = i5;
                        this.f4394ch = charAt(i5);
                        this.matchStat = 5;
                        this.token = 13;
                        return 0.0f;
                    }
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.f4393bp + i4);
                        i4++;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                }
                int i6 = this.f4393bp + i4;
                this.f4393bp = i6;
                this.f4394ch = charAt(i6);
                this.matchStat = 5;
                this.token = 16;
                return 0.0f;
            }
            this.matchStat = -1;
            return 0.0f;
        }
        long j2 = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            cCharAt = charAt(this.f4393bp + i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j2 = (j2 * 10) + ((long) (cCharAt - '0'));
            i3 = i;
        }
        if (cCharAt == '.') {
            int i7 = i3 + 2;
            char cCharAt4 = charAt(this.f4393bp + i);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0f;
            }
            j2 = (j2 * 10) + ((long) (cCharAt4 - '0'));
            j = 10;
            while (true) {
                i = i7 + 1;
                cCharAt = charAt(this.f4393bp + i7);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                j *= 10;
                i7 = i;
            }
        } else {
            j = 1;
        }
        boolean z3 = cCharAt == 'e' || cCharAt == 'E';
        if (z3) {
            int i8 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            if (cCharAt == '+' || cCharAt == '-') {
                i += 2;
                cCharAt = charAt(this.f4393bp + i8);
            } else {
                i = i8;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                char cCharAt5 = charAt(this.f4393bp + i);
                i++;
                cCharAt = cCharAt5;
            }
        }
        if (!z) {
            int i9 = this.f4393bp;
            length = cArr.length + i9;
            i2 = ((i9 + i) - length) - 1;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0f;
            }
            int i10 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            int i11 = this.f4393bp;
            length = cArr.length + i11 + 1;
            i2 = ((i11 + i10) - length) - 2;
            i = i10;
        }
        if (z3 || i2 >= 17) {
            f = Float.parseFloat(subString(length, i2));
        } else {
            f = (float) (j2 / j);
            if (z2) {
                f = -f;
            }
        }
        if (cCharAt == ',') {
            int i12 = this.f4393bp + i;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
            this.matchStat = 3;
            this.token = 16;
            return f;
        }
        if (cCharAt == '}') {
            int i13 = i + 1;
            char cCharAt6 = charAt(this.f4393bp + i);
            if (cCharAt6 == ',') {
                this.token = 16;
                int i14 = this.f4393bp + i13;
                this.f4393bp = i14;
                this.f4394ch = charAt(i14);
            } else if (cCharAt6 == ']') {
                this.token = 15;
                int i15 = this.f4393bp + i13;
                this.f4393bp = i15;
                this.f4394ch = charAt(i15);
            } else if (cCharAt6 == '}') {
                this.token = 13;
                int i16 = this.f4393bp + i13;
                this.f4393bp = i16;
                this.f4394ch = charAt(i16);
            } else if (cCharAt6 == 26) {
                this.f4393bp += i;
                this.token = 20;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0.0f;
            }
            this.matchStat = 4;
            return f;
        }
        this.matchStat = -1;
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00c5 -> B:51:0x00b4). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float scanFloat(char c) {
        int i;
        int i2;
        char cCharAt;
        long j;
        int i3;
        int i4;
        float f;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + 1);
            i = 2;
        } else {
            i = 1;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i);
            i++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            if (cCharAt2 == 'n' && charAt(this.f4393bp + i) == 'u' && charAt(this.f4393bp + i + 1) == 'l' && charAt(this.f4393bp + i + 2) == 'l') {
                this.matchStat = 5;
                int i5 = i + 4;
                char cCharAt3 = charAt(this.f4393bp + i + 3);
                if (z && cCharAt3 == '\"') {
                    cCharAt3 = charAt(this.f4393bp + i5);
                    i5 = i + 5;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == ']') {
                        int i6 = this.f4393bp + i5;
                        this.f4393bp = i6;
                        this.f4394ch = charAt(i6);
                        this.matchStat = 5;
                        this.token = 15;
                        return 0.0f;
                    }
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.f4393bp + i5);
                        i5++;
                    } else {
                        this.matchStat = -1;
                        return 0.0f;
                    }
                }
                int i7 = this.f4393bp + i5;
                this.f4393bp = i7;
                this.f4394ch = charAt(i7);
                this.matchStat = 5;
                this.token = 16;
                return 0.0f;
            }
            this.matchStat = -1;
            return 0.0f;
        }
        long j2 = cCharAt2 - '0';
        while (true) {
            i2 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j2 = (j2 * 10) + ((long) (cCharAt - '0'));
            i = i2;
        }
        if (cCharAt == '.') {
            int i8 = i + 2;
            char cCharAt4 = charAt(this.f4393bp + i2);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0f;
            }
            j2 = (j2 * 10) + ((long) (cCharAt4 - '0'));
            j = 10;
            while (true) {
                i2 = i8 + 1;
                cCharAt = charAt(this.f4393bp + i8);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                j *= 10;
                i8 = i2;
            }
        } else {
            j = 1;
        }
        boolean z3 = cCharAt == 'e' || cCharAt == 'E';
        if (z3) {
            int i9 = i2 + 1;
            char cCharAt5 = charAt(this.f4393bp + i2);
            if (cCharAt5 == '+' || cCharAt5 == '-') {
                i2 += 2;
                cCharAt = charAt(this.f4393bp + i9);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    i9 = i2 + 1;
                    cCharAt = charAt(this.f4393bp + i2);
                    i2 = i9;
                    if (cCharAt >= '0') {
                        i9 = i2 + 1;
                        cCharAt = charAt(this.f4393bp + i2);
                        i2 = i9;
                        if (cCharAt >= '0') {
                        }
                    }
                }
            } else {
                cCharAt = cCharAt5;
                i2 = i9;
                if (cCharAt >= '0') {
                }
            }
        }
        if (!z) {
            i3 = this.f4393bp;
            i4 = ((i3 + i2) - i3) - 1;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0f;
            }
            int i10 = i2 + 1;
            cCharAt = charAt(this.f4393bp + i2);
            int i11 = this.f4393bp;
            i3 = i11 + 1;
            i4 = ((i11 + i10) - i3) - 2;
            i2 = i10;
        }
        if (z3 || i4 >= 17) {
            f = Float.parseFloat(subString(i3, i4));
        } else {
            f = (float) (j2 / j);
            if (z2) {
                f = -f;
            }
        }
        if (cCharAt == c) {
            int i12 = this.f4393bp + i2;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
            this.matchStat = 3;
            this.token = 16;
            return f;
        }
        this.matchStat = -1;
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00c4 -> B:51:0x00b3). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double scanDouble(char c) {
        int i;
        int i2;
        char cCharAt;
        long j;
        int i3;
        int i4;
        double d;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + 1);
            i = 2;
        } else {
            i = 1;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i);
            i++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            if (cCharAt2 == 'n' && charAt(this.f4393bp + i) == 'u' && charAt(this.f4393bp + i + 1) == 'l' && charAt(this.f4393bp + i + 2) == 'l') {
                this.matchStat = 5;
                int i5 = i + 4;
                char cCharAt3 = charAt(this.f4393bp + i + 3);
                if (z && cCharAt3 == '\"') {
                    cCharAt3 = charAt(this.f4393bp + i5);
                    i5 = i + 5;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == ']') {
                        int i6 = this.f4393bp + i5;
                        this.f4393bp = i6;
                        this.f4394ch = charAt(i6);
                        this.matchStat = 5;
                        this.token = 15;
                        return 0.0d;
                    }
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.f4393bp + i5);
                        i5++;
                    } else {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                }
                int i7 = this.f4393bp + i5;
                this.f4393bp = i7;
                this.f4394ch = charAt(i7);
                this.matchStat = 5;
                this.token = 16;
                return 0.0d;
            }
            this.matchStat = -1;
            return 0.0d;
        }
        long j2 = cCharAt2 - '0';
        while (true) {
            i2 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j2 = (j2 * 10) + ((long) (cCharAt - '0'));
            i = i2;
        }
        if (cCharAt == '.') {
            int i8 = i + 2;
            char cCharAt4 = charAt(this.f4393bp + i2);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            j2 = (j2 * 10) + ((long) (cCharAt4 - '0'));
            j = 10;
            while (true) {
                i2 = i8 + 1;
                cCharAt = charAt(this.f4393bp + i8);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                j *= 10;
                i8 = i2;
            }
        } else {
            j = 1;
        }
        boolean z3 = cCharAt == 'e' || cCharAt == 'E';
        if (z3) {
            int i9 = i2 + 1;
            char cCharAt5 = charAt(this.f4393bp + i2);
            if (cCharAt5 == '+' || cCharAt5 == '-') {
                i2 += 2;
                cCharAt = charAt(this.f4393bp + i9);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    i9 = i2 + 1;
                    cCharAt = charAt(this.f4393bp + i2);
                    i2 = i9;
                    if (cCharAt >= '0') {
                        i9 = i2 + 1;
                        cCharAt = charAt(this.f4393bp + i2);
                        i2 = i9;
                        if (cCharAt >= '0') {
                        }
                    }
                }
            } else {
                cCharAt = cCharAt5;
                i2 = i9;
                if (cCharAt >= '0') {
                }
            }
        }
        if (!z) {
            i3 = this.f4393bp;
            i4 = ((i3 + i2) - i3) - 1;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0d;
            }
            int i10 = i2 + 1;
            cCharAt = charAt(this.f4393bp + i2);
            int i11 = this.f4393bp;
            i3 = i11 + 1;
            i4 = ((i11 + i10) - i3) - 2;
            i2 = i10;
        }
        if (z3 || i4 >= 17) {
            d = Double.parseDouble(subString(i3, i4));
        } else {
            d = j2 / j;
            if (z2) {
                d = -d;
            }
        }
        if (cCharAt == c) {
            int i12 = this.f4393bp + i2;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
            this.matchStat = 3;
            this.token = 16;
            return d;
        }
        this.matchStat = -1;
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0097 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0099 -> B:39:0x0089). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BigDecimal scanDecimal(char c) {
        int i;
        int i2;
        char cCharAt;
        int i3;
        int i4;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + 1);
            i = 2;
        } else {
            i = 1;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(this.f4393bp + i);
            i++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            while (true) {
                i2 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i = i2;
            }
            if (cCharAt == '.') {
                int i5 = i + 2;
                char cCharAt3 = charAt(this.f4393bp + i2);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    this.matchStat = -1;
                    return null;
                }
                while (true) {
                    i2 = i5 + 1;
                    cCharAt = charAt(this.f4393bp + i5);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i5 = i2;
                }
            }
            if (cCharAt == 'e' || cCharAt == 'E') {
                int i6 = i2 + 1;
                cCharAt = charAt(this.f4393bp + i2);
                if (cCharAt == '+' || cCharAt == '-') {
                    i2 += 2;
                    cCharAt = charAt(this.f4393bp + i6);
                } else {
                    i2 = i6;
                }
                if (cCharAt >= '0' && cCharAt <= '9') {
                    i6 = i2 + 1;
                    cCharAt = charAt(this.f4393bp + i2);
                    i2 = i6;
                    if (cCharAt >= '0') {
                        i6 = i2 + 1;
                        cCharAt = charAt(this.f4393bp + i2);
                        i2 = i6;
                        if (cCharAt >= '0') {
                        }
                    }
                }
            }
            if (!z) {
                i3 = this.f4393bp;
                i4 = ((i3 + i2) - i3) - 1;
            } else {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return null;
                }
                int i7 = i2 + 1;
                char cCharAt4 = charAt(this.f4393bp + i2);
                int i8 = this.f4393bp;
                i3 = i8 + 1;
                i4 = ((i8 + i7) - i3) - 2;
                i2 = i7;
                cCharAt = cCharAt4;
            }
            BigDecimal bigDecimal = new BigDecimal(sub_chars(i3, i4));
            if (cCharAt == ',') {
                int i9 = this.f4393bp + i2;
                this.f4393bp = i9;
                this.f4394ch = charAt(i9);
                this.matchStat = 3;
                this.token = 16;
                return bigDecimal;
            }
            if (cCharAt == ']') {
                int i10 = i2 + 1;
                char cCharAt5 = charAt(this.f4393bp + i2);
                if (cCharAt5 == ',') {
                    this.token = 16;
                    int i11 = this.f4393bp + i10;
                    this.f4393bp = i11;
                    this.f4394ch = charAt(i11);
                } else if (cCharAt5 == ']') {
                    this.token = 15;
                    int i12 = this.f4393bp + i10;
                    this.f4393bp = i12;
                    this.f4394ch = charAt(i12);
                } else if (cCharAt5 == '}') {
                    this.token = 13;
                    int i13 = this.f4393bp + i10;
                    this.f4393bp = i13;
                    this.f4394ch = charAt(i13);
                } else if (cCharAt5 == 26) {
                    this.token = 20;
                    this.f4393bp += i2;
                    this.f4394ch = JSONLexer.EOI;
                } else {
                    this.matchStat = -1;
                    return null;
                }
                this.matchStat = 4;
                return bigDecimal;
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt2 == 'n' && charAt(this.f4393bp + i) == 'u' && charAt(this.f4393bp + i + 1) == 'l' && charAt(this.f4393bp + i + 2) == 'l') {
            this.matchStat = 5;
            int i14 = i + 4;
            char cCharAt6 = charAt(this.f4393bp + i + 3);
            if (z && cCharAt6 == '\"') {
                cCharAt6 = charAt(this.f4393bp + i14);
                i14 = i + 5;
            }
            while (cCharAt6 != ',') {
                if (cCharAt6 == '}') {
                    int i15 = this.f4393bp + i14;
                    this.f4393bp = i15;
                    this.f4394ch = charAt(i15);
                    this.matchStat = 5;
                    this.token = 13;
                    return null;
                }
                if (isWhitespace(cCharAt6)) {
                    cCharAt6 = charAt(this.f4393bp + i14);
                    i14++;
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            int i16 = this.f4393bp + i14;
            this.f4393bp = i16;
            this.f4394ch = charAt(i16);
            this.matchStat = 5;
            this.token = 16;
            return null;
        }
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b6, code lost:
    
        r1 = r4;
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b9, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] scanFieldFloatArray(char[] cArr) {
        int i;
        char cCharAt;
        int i2;
        float f;
        float[] fArr;
        char c;
        boolean z;
        boolean z2 = false;
        this.matchStat = 0;
        float[] fArr2 = null;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i3 = length + 1;
        if (charAt(this.f4393bp + length) != '[') {
            this.matchStat = -2;
            return null;
        }
        int i4 = length + 2;
        char cCharAt2 = charAt(this.f4393bp + i3);
        float[] fArr3 = new float[16];
        int i5 = 0;
        while (true) {
            int i6 = this.f4393bp;
            int i7 = (i6 + i4) - 1;
            boolean z3 = cCharAt2 == '-' ? true : z2;
            if (z3) {
                cCharAt2 = charAt(i6 + i4);
                i4++;
            }
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            int i8 = cCharAt2 - '0';
            while (true) {
                i = i4 + 1;
                cCharAt = charAt(this.f4393bp + i4);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i8 = (i8 * 10) + (cCharAt - '0');
                i4 = i;
            }
            if (cCharAt == '.') {
                int i9 = i4 + 2;
                char cCharAt3 = charAt(this.f4393bp + i);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                i8 = (i8 * 10) + (cCharAt3 - '0');
                i2 = 10;
                while (true) {
                    i = i9 + 1;
                    cCharAt = charAt(this.f4393bp + i9);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i8 = (i8 * 10) + (cCharAt - '0');
                    i2 *= 10;
                    i9 = i;
                }
            } else {
                i2 = 1;
            }
            boolean z4 = cCharAt == 'e' || cCharAt == 'E';
            if (z4) {
                int i10 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                if (cCharAt == '+' || cCharAt == '-') {
                    i += 2;
                    cCharAt = charAt(this.f4393bp + i10);
                } else {
                    i = i10;
                }
                while (cCharAt >= '0' && cCharAt <= '9') {
                    cCharAt = charAt(this.f4393bp + i);
                    i++;
                }
            }
            int i11 = ((this.f4393bp + i) - i7) - 1;
            if (z4 || i11 >= 10) {
                f = Float.parseFloat(subString(i7, i11));
            } else {
                f = i8 / i2;
                if (z3) {
                    f = -f;
                }
            }
            if (i5 >= fArr3.length) {
                float[] fArr4 = new float[(fArr3.length * 3) / 2];
                System.arraycopy(fArr3, 0, fArr4, 0, i5);
                fArr3 = fArr4;
            }
            int i12 = i5 + 1;
            fArr3[i5] = f;
            if (cCharAt == ',') {
                i4 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                fArr = null;
                c = 16;
                z = false;
            } else {
                if (cCharAt == ']') {
                    int i13 = i + 1;
                    char cCharAt4 = charAt(this.f4393bp + i);
                    if (i12 != fArr3.length) {
                        float[] fArr5 = new float[i12];
                        System.arraycopy(fArr3, 0, fArr5, 0, i12);
                        fArr3 = fArr5;
                    }
                    if (cCharAt4 == ',') {
                        this.f4393bp += i;
                        next();
                        this.matchStat = 3;
                        this.token = 16;
                        return fArr3;
                    }
                    if (cCharAt4 == '}') {
                        char cCharAt5 = charAt(this.f4393bp + i13);
                        if (cCharAt5 == ',') {
                            this.token = 16;
                            this.f4393bp += i + 1;
                            next();
                        } else if (cCharAt5 == ']') {
                            this.token = 15;
                            this.f4393bp += i + 1;
                            next();
                        } else if (cCharAt5 == '}') {
                            this.token = 13;
                            this.f4393bp += i + 1;
                            next();
                        } else if (cCharAt5 == 26) {
                            this.f4393bp += i + 1;
                            this.token = 20;
                            this.f4394ch = JSONLexer.EOI;
                        } else {
                            this.matchStat = -1;
                            return null;
                        }
                        this.matchStat = 4;
                        return fArr3;
                    }
                    this.matchStat = -1;
                    return null;
                }
                fArr = null;
                c = 16;
                z = false;
                i4 = i;
            }
            i5 = i12;
            cCharAt2 = cCharAt;
            fArr2 = fArr;
            z2 = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0135, code lost:
    
        r4 = r18 + 1;
        r1 = charAt(r21.f4393bp + r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
    
        if (r2 == r3.length) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0142, code lost:
    
        r5 = new float[r2];
        r7 = 0;
        java.lang.System.arraycopy(r3, 0, r5, 0, r2);
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014a, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014c, code lost:
    
        if (r8 < r6.length) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014e, code lost:
    
        r5 = new float[(r6.length * 3) / 2][];
        java.lang.System.arraycopy(r3, r7, r5, r7, r2);
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0159, code lost:
    
        r5 = r8 + 1;
        r6[r8] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015f, code lost:
    
        if (r1 != ',') goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0161, code lost:
    
        r3 = charAt(r21.f4393bp + r4);
        r2 = r18 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0170, code lost:
    
        if (r1 != ']') goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0172, code lost:
    
        r2 = r18 + 2;
        r3 = charAt(r21.f4393bp + r4);
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017d, code lost:
    
        r3 = r1;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0193, code lost:
    
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0196, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[][] scanFieldFloatArray2(char[] cArr) {
        int i;
        char cCharAt;
        int i2;
        int i3;
        float f;
        int i4;
        char cCharAt2;
        int i5 = 0;
        this.matchStat = 0;
        float[][] fArr = null;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i6 = length + 1;
        char c = '[';
        if (charAt(this.f4393bp + length) != '[') {
            this.matchStat = -2;
            return null;
        }
        int i7 = length + 2;
        char cCharAt3 = charAt(this.f4393bp + i6);
        int i8 = 16;
        float[][] fArr2 = new float[16][];
        int i9 = 0;
        loop0: while (true) {
            int i10 = 1;
            if (cCharAt3 != c) {
                break;
            }
            int i11 = i7 + 1;
            char cCharAt4 = charAt(this.f4393bp + i7);
            float[] fArr3 = new float[i8];
            int i12 = i5;
            while (true) {
                int i13 = this.f4393bp;
                int i14 = (i13 + i11) - 1;
                int i15 = cCharAt4 == '-' ? i10 : i5;
                if (i15 != 0) {
                    char cCharAt5 = charAt(i13 + i11);
                    i11++;
                    cCharAt4 = cCharAt5;
                }
                if (cCharAt4 < '0' || cCharAt4 > '9') {
                    break loop0;
                }
                int i16 = cCharAt4 - '0';
                while (true) {
                    i = i11 + 1;
                    cCharAt = charAt(this.f4393bp + i11);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i16 = (i16 * 10) + (cCharAt - '0');
                    i11 = i;
                }
                if (cCharAt == '.') {
                    int i17 = i11 + 2;
                    char cCharAt6 = charAt(this.f4393bp + i);
                    if (cCharAt6 < '0' || cCharAt6 > '9') {
                        break loop0;
                    }
                    int i18 = (i16 * 10) + (cCharAt6 - '0');
                    int i19 = 10;
                    while (true) {
                        i = i17 + 1;
                        cCharAt2 = charAt(this.f4393bp + i17);
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            break;
                        }
                        i18 = (i18 * 10) + (cCharAt2 - '0');
                        i19 *= 10;
                        i17 = i;
                    }
                    int i20 = i18;
                    i3 = i19;
                    cCharAt = cCharAt2;
                    i2 = i20;
                } else {
                    i2 = i16;
                    i3 = 1;
                }
                boolean z = cCharAt == 'e' || cCharAt == 'E';
                if (z) {
                    int i21 = i + 1;
                    cCharAt = charAt(this.f4393bp + i);
                    if (cCharAt == '+' || cCharAt == '-') {
                        i += 2;
                        cCharAt = charAt(this.f4393bp + i21);
                    } else {
                        i = i21;
                    }
                    while (cCharAt >= '0' && cCharAt <= '9') {
                        cCharAt = charAt(this.f4393bp + i);
                        i++;
                    }
                }
                int i22 = ((this.f4393bp + i) - i14) - 1;
                if (z || i22 >= 10) {
                    f = Float.parseFloat(subString(i14, i22));
                } else {
                    f = i2 / i3;
                    if (i15 != 0) {
                        f = -f;
                    }
                }
                if (i12 >= fArr3.length) {
                    float[] fArr4 = new float[(fArr3.length * 3) / 2];
                    System.arraycopy(fArr3, 0, fArr4, 0, i12);
                    fArr3 = fArr4;
                }
                int i23 = i12 + 1;
                fArr3[i12] = f;
                if (cCharAt == ',') {
                    cCharAt = charAt(this.f4393bp + i);
                    i11 = i + 1;
                } else {
                    if (cCharAt == ']') {
                        break;
                    }
                    i11 = i;
                }
                i12 = i23;
                fArr = null;
                i10 = 1;
                cCharAt4 = cCharAt;
                i5 = 0;
            }
            i9 = i4;
            i5 = 0;
            fArr = null;
            i8 = 16;
            c = '[';
        }
        if (i9 != fArr2.length) {
            float[][] fArr5 = new float[i9][];
            System.arraycopy(fArr2, 0, fArr5, 0, i9);
            fArr2 = fArr5;
        }
        if (cCharAt3 == ',') {
            this.f4393bp += i7 - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return fArr2;
        }
        if (cCharAt3 == '}') {
            char cCharAt7 = charAt(this.f4393bp + i7);
            if (cCharAt7 == ',') {
                this.token = 16;
                this.f4393bp += i7;
                next();
            } else if (cCharAt7 == ']') {
                this.token = 15;
                this.f4393bp += i7;
                next();
            } else if (cCharAt7 == '}') {
                this.token = 13;
                this.f4393bp += i7;
                next();
            } else if (cCharAt7 == 26) {
                this.f4393bp += i7;
                this.token = 20;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return fArr2;
        }
        this.matchStat = -1;
        return null;
    }

    public final double scanFieldDouble(char[] cArr) {
        int i;
        char cCharAt;
        long j;
        int length;
        int i2;
        double d;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return 0.0d;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cCharAt2 = charAt(this.f4393bp + length2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3 = length2 + 2;
        }
        boolean z2 = cCharAt2 == '-';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            if (cCharAt2 == 'n' && charAt(this.f4393bp + i3) == 'u' && charAt(this.f4393bp + i3 + 1) == 'l' && charAt(this.f4393bp + i3 + 2) == 'l') {
                this.matchStat = 5;
                int i4 = i3 + 4;
                char cCharAt3 = charAt(this.f4393bp + i3 + 3);
                if (z && cCharAt3 == '\"') {
                    cCharAt3 = charAt(this.f4393bp + i4);
                    i4 = i3 + 5;
                }
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        int i5 = this.f4393bp + i4;
                        this.f4393bp = i5;
                        this.f4394ch = charAt(i5);
                        this.matchStat = 5;
                        this.token = 13;
                        return 0.0d;
                    }
                    if (isWhitespace(cCharAt3)) {
                        cCharAt3 = charAt(this.f4393bp + i4);
                        i4++;
                    } else {
                        this.matchStat = -1;
                        return 0.0d;
                    }
                }
                int i6 = this.f4393bp + i4;
                this.f4393bp = i6;
                this.f4394ch = charAt(i6);
                this.matchStat = 5;
                this.token = 16;
                return 0.0d;
            }
            this.matchStat = -1;
            return 0.0d;
        }
        long j2 = cCharAt2 - '0';
        while (true) {
            i = i3 + 1;
            cCharAt = charAt(this.f4393bp + i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j2 = (j2 * 10) + ((long) (cCharAt - '0'));
            i3 = i;
        }
        if (cCharAt == '.') {
            int i7 = i3 + 2;
            char cCharAt4 = charAt(this.f4393bp + i);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            j2 = (j2 * 10) + ((long) (cCharAt4 - '0'));
            j = 10;
            while (true) {
                i = i7 + 1;
                cCharAt = charAt(this.f4393bp + i7);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + ((long) (cCharAt - '0'));
                j *= 10;
                i7 = i;
            }
        } else {
            j = 1;
        }
        boolean z3 = cCharAt == 'e' || cCharAt == 'E';
        if (z3) {
            int i8 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            if (cCharAt == '+' || cCharAt == '-') {
                i += 2;
                cCharAt = charAt(this.f4393bp + i8);
            } else {
                i = i8;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = charAt(this.f4393bp + i);
                i++;
            }
        }
        if (!z) {
            int i9 = this.f4393bp;
            length = cArr.length + i9;
            i2 = ((i9 + i) - length) - 1;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0d;
            }
            int i10 = i + 1;
            cCharAt = charAt(this.f4393bp + i);
            int i11 = this.f4393bp;
            length = cArr.length + i11 + 1;
            i2 = ((i11 + i10) - length) - 2;
            i = i10;
        }
        if (z3 || i2 >= 17) {
            d = Double.parseDouble(subString(length, i2));
        } else {
            d = j2 / j;
            if (z2) {
                d = -d;
            }
        }
        if (cCharAt == ',') {
            int i12 = this.f4393bp + i;
            this.f4393bp = i12;
            this.f4394ch = charAt(i12);
            this.matchStat = 3;
            this.token = 16;
            return d;
        }
        if (cCharAt == '}') {
            int i13 = i + 1;
            char cCharAt5 = charAt(this.f4393bp + i);
            if (cCharAt5 == ',') {
                this.token = 16;
                int i14 = this.f4393bp + i13;
                this.f4393bp = i14;
                this.f4394ch = charAt(i14);
            } else if (cCharAt5 == ']') {
                this.token = 15;
                int i15 = this.f4393bp + i13;
                this.f4393bp = i15;
                this.f4394ch = charAt(i15);
            } else if (cCharAt5 == '}') {
                this.token = 13;
                int i16 = this.f4393bp + i13;
                this.f4393bp = i16;
                this.f4394ch = charAt(i16);
            } else if (cCharAt5 == 26) {
                this.token = 20;
                this.f4393bp += i;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return 0.0d;
            }
            this.matchStat = 4;
            return d;
        }
        this.matchStat = -1;
        return 0.0d;
    }

    public BigDecimal scanFieldDecimal(char[] cArr) {
        int i;
        char cCharAt;
        int length;
        int i2;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cCharAt2 = charAt(this.f4393bp + length2);
        boolean z = cCharAt2 == '\"';
        if (z) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3 = length2 + 2;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            while (true) {
                i = i3 + 1;
                cCharAt = charAt(this.f4393bp + i3);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i3 = i;
            }
            if (cCharAt == '.') {
                int i4 = i3 + 2;
                char cCharAt3 = charAt(this.f4393bp + i);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    this.matchStat = -1;
                    return null;
                }
                while (true) {
                    i = i4 + 1;
                    cCharAt = charAt(this.f4393bp + i4);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    i4 = i;
                }
            }
            if (cCharAt == 'e' || cCharAt == 'E') {
                int i5 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                if (cCharAt == '+' || cCharAt == '-') {
                    i += 2;
                    cCharAt = charAt(this.f4393bp + i5);
                } else {
                    i = i5;
                }
                while (cCharAt >= '0' && cCharAt <= '9') {
                    char cCharAt4 = charAt(this.f4393bp + i);
                    i++;
                    cCharAt = cCharAt4;
                }
            }
            if (!z) {
                int i6 = this.f4393bp;
                length = cArr.length + i6;
                i2 = ((i6 + i) - length) - 1;
            } else {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return null;
                }
                int i7 = i + 1;
                cCharAt = charAt(this.f4393bp + i);
                int i8 = this.f4393bp;
                length = cArr.length + i8 + 1;
                i2 = ((i8 + i7) - length) - 2;
                i = i7;
            }
            BigDecimal bigDecimal = new BigDecimal(sub_chars(length, i2));
            if (cCharAt == ',') {
                int i9 = this.f4393bp + i;
                this.f4393bp = i9;
                this.f4394ch = charAt(i9);
                this.matchStat = 3;
                this.token = 16;
                return bigDecimal;
            }
            if (cCharAt == '}') {
                int i10 = i + 1;
                char cCharAt5 = charAt(this.f4393bp + i);
                if (cCharAt5 == ',') {
                    this.token = 16;
                    int i11 = this.f4393bp + i10;
                    this.f4393bp = i11;
                    this.f4394ch = charAt(i11);
                } else if (cCharAt5 == ']') {
                    this.token = 15;
                    int i12 = this.f4393bp + i10;
                    this.f4393bp = i12;
                    this.f4394ch = charAt(i12);
                } else if (cCharAt5 == '}') {
                    this.token = 13;
                    int i13 = this.f4393bp + i10;
                    this.f4393bp = i13;
                    this.f4394ch = charAt(i13);
                } else if (cCharAt5 == 26) {
                    this.token = 20;
                    this.f4393bp += i;
                    this.f4394ch = JSONLexer.EOI;
                } else {
                    this.matchStat = -1;
                    return null;
                }
                this.matchStat = 4;
                return bigDecimal;
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt2 == 'n' && charAt(this.f4393bp + i3) == 'u' && charAt(this.f4393bp + i3 + 1) == 'l' && charAt(this.f4393bp + i3 + 2) == 'l') {
            this.matchStat = 5;
            int i14 = i3 + 4;
            char cCharAt6 = charAt(this.f4393bp + i3 + 3);
            if (z && cCharAt6 == '\"') {
                cCharAt6 = charAt(this.f4393bp + i14);
                i14 = i3 + 5;
            }
            while (cCharAt6 != ',') {
                if (cCharAt6 == '}') {
                    int i15 = this.f4393bp + i14;
                    this.f4393bp = i15;
                    this.f4394ch = charAt(i15);
                    this.matchStat = 5;
                    this.token = 13;
                    return null;
                }
                if (isWhitespace(cCharAt6)) {
                    cCharAt6 = charAt(this.f4393bp + i14);
                    i14++;
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            int i16 = this.f4393bp + i14;
            this.f4393bp = i16;
            this.f4394ch = charAt(i16);
            this.matchStat = 5;
            this.token = 16;
            return null;
        }
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r2 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BigInteger scanFieldBigInteger(char[] cArr) {
        int i;
        char cCharAt;
        boolean z;
        int length;
        int i2;
        BigInteger bigInteger;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length2 = cArr.length;
        int i3 = length2 + 1;
        char cCharAt2 = charAt(this.f4393bp + length2);
        boolean z2 = cCharAt2 == '\"';
        if (z2) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3 = length2 + 2;
        }
        boolean z3 = cCharAt2 == '-';
        if (z3) {
            cCharAt2 = charAt(this.f4393bp + i3);
            i3++;
        }
        if (cCharAt2 >= '0') {
            char c = '9';
            if (cCharAt2 <= '9') {
                long j = cCharAt2 - '0';
                while (true) {
                    i = i3 + 1;
                    cCharAt = charAt(this.f4393bp + i3);
                    if (cCharAt < '0' || cCharAt > c) {
                        break;
                    }
                    long j2 = (10 * j) + ((long) (cCharAt - '0'));
                    if (j2 < j) {
                        z = true;
                        break;
                    }
                    j = j2;
                    i3 = i;
                    c = '9';
                }
                if (!z2) {
                    int i4 = this.f4393bp;
                    length = cArr.length + i4;
                    i2 = ((i4 + i) - length) - 1;
                } else {
                    if (cCharAt != '\"') {
                        this.matchStat = -1;
                        return null;
                    }
                    int i5 = i3 + 2;
                    cCharAt = charAt(this.f4393bp + i);
                    int i6 = this.f4393bp;
                    length = cArr.length + i6 + 1;
                    i2 = ((i6 + i5) - length) - 2;
                    i = i5;
                }
                if (!z && (i2 < 20 || (z3 && i2 < 21))) {
                    if (z3) {
                        j = -j;
                    }
                    bigInteger = BigInteger.valueOf(j);
                } else {
                    bigInteger = new BigInteger(subString(length, i2));
                }
                if (cCharAt == ',') {
                    int i7 = this.f4393bp + i;
                    this.f4393bp = i7;
                    this.f4394ch = charAt(i7);
                    this.matchStat = 3;
                    this.token = 16;
                    return bigInteger;
                }
                if (cCharAt == '}') {
                    int i8 = i + 1;
                    char cCharAt3 = charAt(this.f4393bp + i);
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i9 = this.f4393bp + i8;
                        this.f4393bp = i9;
                        this.f4394ch = charAt(i9);
                    } else if (cCharAt3 == ']') {
                        this.token = 15;
                        int i10 = this.f4393bp + i8;
                        this.f4393bp = i10;
                        this.f4394ch = charAt(i10);
                    } else if (cCharAt3 == '}') {
                        this.token = 13;
                        int i11 = this.f4393bp + i8;
                        this.f4393bp = i11;
                        this.f4394ch = charAt(i11);
                    } else if (cCharAt3 == 26) {
                        this.token = 20;
                        this.f4393bp += i;
                        this.f4394ch = JSONLexer.EOI;
                    } else {
                        this.matchStat = -1;
                        return null;
                    }
                    this.matchStat = 4;
                    return bigInteger;
                }
                this.matchStat = -1;
                return null;
            }
        }
        if (cCharAt2 == 'n' && charAt(this.f4393bp + i3) == 'u' && charAt(this.f4393bp + i3 + 1) == 'l' && charAt(this.f4393bp + i3 + 2) == 'l') {
            this.matchStat = 5;
            int i12 = i3 + 4;
            char cCharAt4 = charAt(this.f4393bp + i3 + 3);
            if (z2 && cCharAt4 == '\"') {
                cCharAt4 = charAt(this.f4393bp + i12);
                i12 = i3 + 5;
            }
            while (cCharAt4 != ',') {
                if (cCharAt4 == '}') {
                    int i13 = this.f4393bp + i12;
                    this.f4393bp = i13;
                    this.f4394ch = charAt(i13);
                    this.matchStat = 5;
                    this.token = 13;
                    return null;
                }
                if (isWhitespace(cCharAt4)) {
                    cCharAt4 = charAt(this.f4393bp + i12);
                    i12++;
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
            int i14 = this.f4393bp + i12;
            this.f4393bp = i14;
            this.f4394ch = charAt(i14);
            this.matchStat = 5;
            this.token = 16;
            return null;
        }
        this.matchStat = -1;
        return null;
    }

    public Date scanFieldDate(char[] cArr) {
        char cCharAt;
        int i;
        long j;
        Date date;
        int i2;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i3 = length + 1;
        char cCharAt3 = charAt(this.f4393bp + length);
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf(Typography.quote, this.f4393bp + cArr.length + 1);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int length2 = this.f4393bp + cArr.length + 1;
            String strSubString = subString(length2, iIndexOf - length2);
            if (strSubString.indexOf(92) != -1) {
                while (true) {
                    int i4 = 0;
                    for (int i5 = iIndexOf - 1; i5 >= 0 && charAt(i5) == '\\'; i5--) {
                        i4++;
                    }
                    if (i4 % 2 == 0) {
                        break;
                    }
                    iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
                }
                int i6 = this.f4393bp;
                int length3 = iIndexOf - ((cArr.length + i6) + 1);
                strSubString = readString(sub_chars(i6 + cArr.length + 1, length3), length3);
            }
            int i7 = this.f4393bp;
            int length4 = i3 + (iIndexOf - ((cArr.length + i7) + 1)) + 1;
            i = length4 + 1;
            cCharAt = charAt(i7 + length4);
            JSONScanner jSONScanner = new JSONScanner(strSubString);
            try {
                if (jSONScanner.scanISO8601DateIfMatch(false)) {
                    date = jSONScanner.getCalendar().getTime();
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } finally {
                jSONScanner.close();
            }
        } else {
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(this.f4393bp + i3);
                i3 = length + 2;
                z = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                cCharAt = cCharAt3;
                i = i3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    i2 = i3 + 1;
                    cCharAt2 = charAt(this.f4393bp + i3);
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt2 - '0'));
                    i3 = i2;
                }
                cCharAt = cCharAt2;
                i = i2;
            }
            if (j < 0) {
                this.matchStat = -1;
                return null;
            }
            if (z) {
                j = -j;
            }
            date = new Date(j);
        }
        if (cCharAt == ',') {
            int i8 = this.f4393bp + i;
            this.f4393bp = i8;
            this.f4394ch = charAt(i8);
            this.matchStat = 3;
            return date;
        }
        if (cCharAt == '}') {
            int i9 = i + 1;
            char cCharAt4 = charAt(this.f4393bp + i);
            if (cCharAt4 == ',') {
                this.token = 16;
                int i10 = this.f4393bp + i9;
                this.f4393bp = i10;
                this.f4394ch = charAt(i10);
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i11 = this.f4393bp + i9;
                this.f4393bp = i11;
                this.f4394ch = charAt(i11);
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i12 = this.f4393bp + i9;
                this.f4393bp = i12;
                this.f4394ch = charAt(i12);
            } else if (cCharAt4 == 26) {
                this.token = 20;
                this.f4393bp += i;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        }
        this.matchStat = -1;
        return null;
    }

    public Date scanDate(char c) {
        long j;
        char cCharAt;
        int i;
        Date date;
        int i2;
        char cCharAt2;
        boolean z = false;
        this.matchStat = 0;
        char cCharAt3 = charAt(this.f4393bp);
        int i3 = 1;
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf(Typography.quote, this.f4393bp + 1);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int i4 = this.f4393bp + 1;
            String strSubString = subString(i4, iIndexOf - i4);
            if (strSubString.indexOf(92) != -1) {
                while (true) {
                    int i5 = 0;
                    for (int i6 = iIndexOf - 1; i6 >= 0 && charAt(i6) == '\\'; i6--) {
                        i5++;
                    }
                    if (i5 % 2 == 0) {
                        break;
                    }
                    iIndexOf = indexOf(Typography.quote, iIndexOf + 1);
                }
                int i7 = this.f4393bp;
                int i8 = iIndexOf - (i7 + 1);
                strSubString = readString(sub_chars(i7 + 1, i8), i8);
            }
            int i9 = this.f4393bp;
            int i10 = iIndexOf - (i9 + 1);
            int i11 = i10 + 2;
            i = i10 + 3;
            cCharAt = charAt(i9 + i11);
            JSONScanner jSONScanner = new JSONScanner(strSubString);
            try {
                if (jSONScanner.scanISO8601DateIfMatch(false)) {
                    date = jSONScanner.getCalendar().getTime();
                } else {
                    this.matchStat = -1;
                    return null;
                }
            } finally {
                jSONScanner.close();
            }
        } else {
            char c2 = '9';
            if (cCharAt3 == '-' || (cCharAt3 >= '0' && cCharAt3 <= '9')) {
                if (cCharAt3 == '-') {
                    cCharAt3 = charAt(this.f4393bp + 1);
                    z = true;
                    i3 = 2;
                }
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    j = 0;
                    int i12 = i3;
                    cCharAt = cCharAt3;
                    i = i12;
                } else {
                    j = cCharAt3 - '0';
                    while (true) {
                        i2 = i3 + 1;
                        cCharAt2 = charAt(this.f4393bp + i3);
                        if (cCharAt2 < '0' || cCharAt2 > c2) {
                            break;
                        }
                        j = (j * 10) + ((long) (cCharAt2 - '0'));
                        i3 = i2;
                        c2 = '9';
                    }
                    cCharAt = cCharAt2;
                    i = i2;
                }
                if (j < 0) {
                    this.matchStat = -1;
                    return null;
                }
                if (z) {
                    j = -j;
                }
                date = new Date(j);
            } else if (cCharAt3 == 'n' && charAt(this.f4393bp + 1) == 'u' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 'l') {
                i = 5;
                this.matchStat = 5;
                cCharAt = charAt(this.f4393bp + 4);
                date = null;
            } else {
                this.matchStat = -1;
                return null;
            }
        }
        if (cCharAt == ',') {
            int i13 = this.f4393bp + i;
            this.f4393bp = i13;
            this.f4394ch = charAt(i13);
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        if (cCharAt == ']') {
            int i14 = i + 1;
            char cCharAt4 = charAt(this.f4393bp + i);
            if (cCharAt4 == ',') {
                this.token = 16;
                int i15 = this.f4393bp + i14;
                this.f4393bp = i15;
                this.f4394ch = charAt(i15);
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i16 = this.f4393bp + i14;
                this.f4393bp = i16;
                this.f4394ch = charAt(i16);
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i17 = this.f4393bp + i14;
                this.f4393bp = i17;
                this.f4394ch = charAt(i17);
            } else if (cCharAt4 == 26) {
                this.token = 20;
                this.f4393bp += i;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return date;
        }
        this.matchStat = -1;
        return null;
    }

    public UUID scanFieldUUID(char[] cArr) {
        char cCharAt;
        int i;
        UUID uuid;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.matchStat = 0;
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = cArr.length;
        int i9 = length + 1;
        char cCharAt2 = charAt(this.f4393bp + length);
        char c = 4;
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf(Typography.quote, this.f4393bp + cArr.length + 1);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int length2 = this.f4393bp + cArr.length + 1;
            int i10 = iIndexOf - length2;
            char c2 = 'F';
            char c3 = 'A';
            char c4 = 'f';
            char c5 = 'a';
            char c6 = '9';
            if (i10 == 36) {
                int i11 = 0;
                long j = 0;
                while (i11 < 8) {
                    char cCharAt3 = charAt(length2 + i11);
                    if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                        i8 = cCharAt3 - '0';
                    } else if (cCharAt3 >= 'a' && cCharAt3 <= 'f') {
                        i8 = cCharAt3 - 'W';
                    } else {
                        if (cCharAt3 < 'A' || cCharAt3 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i8 = cCharAt3 - '7';
                    }
                    j = (j << c) | ((long) i8);
                    i11++;
                    c = 4;
                }
                for (int i12 = 9; i12 < 13; i12++) {
                    char cCharAt4 = charAt(length2 + i12);
                    if (cCharAt4 >= '0' && cCharAt4 <= '9') {
                        i7 = cCharAt4 - '0';
                    } else if (cCharAt4 >= 'a' && cCharAt4 <= 'f') {
                        i7 = cCharAt4 - 'W';
                    } else {
                        if (cCharAt4 < 'A' || cCharAt4 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i7 = cCharAt4 - '7';
                    }
                    j = (j << 4) | ((long) i7);
                }
                int i13 = 14;
                long j2 = j;
                while (i13 < 18) {
                    char cCharAt5 = charAt(length2 + i13);
                    if (cCharAt5 >= '0' && cCharAt5 <= '9') {
                        i6 = cCharAt5 - '0';
                    } else if (cCharAt5 >= 'a' && cCharAt5 <= 'f') {
                        i6 = cCharAt5 - 'W';
                    } else {
                        if (cCharAt5 < 'A' || cCharAt5 > c2) {
                            this.matchStat = -2;
                            return null;
                        }
                        i6 = cCharAt5 - '7';
                    }
                    j2 = (j2 << 4) | ((long) i6);
                    i13++;
                    iIndexOf = iIndexOf;
                    c2 = 'F';
                }
                int i14 = iIndexOf;
                int i15 = 19;
                long j3 = 0;
                while (i15 < 23) {
                    char cCharAt6 = charAt(length2 + i15);
                    if (cCharAt6 >= '0' && cCharAt6 <= '9') {
                        i5 = cCharAt6 - '0';
                    } else if (cCharAt6 >= 'a' && cCharAt6 <= c4) {
                        i5 = cCharAt6 - 'W';
                    } else {
                        if (cCharAt6 < c3 || cCharAt6 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i5 = cCharAt6 - '7';
                    }
                    j3 = (j3 << 4) | ((long) i5);
                    i15++;
                    c3 = 'A';
                    c4 = 'f';
                }
                int i16 = 24;
                long j4 = j3;
                int i17 = 36;
                while (i16 < i17) {
                    char cCharAt7 = charAt(length2 + i16);
                    if (cCharAt7 >= '0' && cCharAt7 <= c6) {
                        i4 = cCharAt7 - '0';
                    } else if (cCharAt7 >= c5 && cCharAt7 <= 'f') {
                        i4 = cCharAt7 - 'W';
                    } else {
                        if (cCharAt7 < 'A' || cCharAt7 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i4 = cCharAt7 - '7';
                    }
                    j4 = (j4 << 4) | ((long) i4);
                    i16++;
                    i17 = 36;
                    c6 = '9';
                    c5 = 'a';
                }
                uuid = new UUID(j2, j4);
                int i18 = this.f4393bp;
                int length3 = i9 + (i14 - ((cArr.length + i18) + 1)) + 1;
                i = length3 + 1;
                cCharAt = charAt(i18 + length3);
            } else {
                if (i10 == 32) {
                    int i19 = 0;
                    long j5 = 0;
                    for (int i20 = 16; i19 < i20; i20 = 16) {
                        char cCharAt8 = charAt(length2 + i19);
                        if (cCharAt8 >= '0' && cCharAt8 <= '9') {
                            i3 = cCharAt8 - '0';
                        } else if (cCharAt8 >= 'a' && cCharAt8 <= 'f') {
                            i3 = cCharAt8 - 'W';
                        } else {
                            if (cCharAt8 < 'A' || cCharAt8 > 'F') {
                                this.matchStat = -2;
                                return null;
                            }
                            i3 = cCharAt8 - '7';
                        }
                        j5 = (j5 << 4) | ((long) i3);
                        i19++;
                    }
                    int i21 = 16;
                    long j6 = 0;
                    for (int i22 = 32; i21 < i22; i22 = 32) {
                        char cCharAt9 = charAt(length2 + i21);
                        if (cCharAt9 >= '0' && cCharAt9 <= '9') {
                            i2 = cCharAt9 - '0';
                        } else if (cCharAt9 >= 'a' && cCharAt9 <= 'f') {
                            i2 = cCharAt9 - 'W';
                        } else {
                            if (cCharAt9 < 'A' || cCharAt9 > 'F') {
                                this.matchStat = -2;
                                return null;
                            }
                            i2 = cCharAt9 - '7';
                            j6 = (j6 << 4) | ((long) i2);
                            i21++;
                        }
                        j6 = (j6 << 4) | ((long) i2);
                        i21++;
                    }
                    uuid = new UUID(j5, j6);
                    int i23 = this.f4393bp;
                    int length4 = i9 + (iIndexOf - ((cArr.length + i23) + 1)) + 1;
                    i = length4 + 1;
                    cCharAt = charAt(i23 + length4);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
        } else {
            if (cCharAt2 == 'n') {
                int i24 = length + 2;
                if (charAt(this.f4393bp + i9) == 'u') {
                    int i25 = length + 3;
                    if (charAt(this.f4393bp + i24) == 'l') {
                        int i26 = length + 4;
                        if (charAt(this.f4393bp + i25) == 'l') {
                            int i27 = length + 5;
                            cCharAt = charAt(this.f4393bp + i26);
                            i = i27;
                            uuid = null;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return null;
        }
        if (cCharAt == ',') {
            int i28 = this.f4393bp + i;
            this.f4393bp = i28;
            this.f4394ch = charAt(i28);
            this.matchStat = 3;
            return uuid;
        }
        if (cCharAt == '}') {
            int i29 = i + 1;
            char cCharAt10 = charAt(this.f4393bp + i);
            if (cCharAt10 == ',') {
                this.token = 16;
                int i30 = this.f4393bp + i29;
                this.f4393bp = i30;
                this.f4394ch = charAt(i30);
            } else if (cCharAt10 == ']') {
                this.token = 15;
                int i31 = this.f4393bp + i29;
                this.f4393bp = i31;
                this.f4394ch = charAt(i31);
            } else if (cCharAt10 == '}') {
                this.token = 13;
                int i32 = this.f4393bp + i29;
                this.f4393bp = i32;
                this.f4394ch = charAt(i32);
            } else if (cCharAt10 == 26) {
                this.token = 20;
                this.f4393bp += i;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        }
        this.matchStat = -1;
        return null;
    }

    public UUID scanUUID(char c) {
        char cCharAt;
        int i;
        UUID uuid;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        this.matchStat = 0;
        char cCharAt2 = charAt(this.f4393bp);
        if (cCharAt2 == '\"') {
            int iIndexOf = indexOf(Typography.quote, this.f4393bp + 1);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int i9 = this.f4393bp + 1;
            int i10 = iIndexOf - i9;
            char c2 = 'A';
            char c3 = 'f';
            char c4 = 'a';
            char c5 = '9';
            if (i10 == 36) {
                int i11 = 0;
                long j = 0;
                while (i11 < 8) {
                    char cCharAt3 = charAt(i9 + i11);
                    if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                        i8 = cCharAt3 - '0';
                    } else if (cCharAt3 >= 'a' && cCharAt3 <= 'f') {
                        i8 = cCharAt3 - 'W';
                    } else {
                        if (cCharAt3 < c2 || cCharAt3 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i8 = cCharAt3 - '7';
                    }
                    j = (j << 4) | ((long) i8);
                    i11++;
                    iIndexOf = iIndexOf;
                    c2 = 'A';
                }
                int i12 = iIndexOf;
                int i13 = 9;
                while (i13 < 13) {
                    char cCharAt4 = charAt(i9 + i13);
                    if (cCharAt4 >= '0' && cCharAt4 <= '9') {
                        i7 = cCharAt4 - '0';
                    } else if (cCharAt4 >= 'a' && cCharAt4 <= c3) {
                        i7 = cCharAt4 - 'W';
                    } else {
                        if (cCharAt4 < 'A' || cCharAt4 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i7 = cCharAt4 - '7';
                    }
                    j = (j << 4) | ((long) i7);
                    i13++;
                    c3 = 'f';
                }
                int i14 = 14;
                long j2 = j;
                while (i14 < 18) {
                    char cCharAt5 = charAt(i9 + i14);
                    if (cCharAt5 >= '0' && cCharAt5 <= c5) {
                        i6 = cCharAt5 - '0';
                    } else if (cCharAt5 >= 'a' && cCharAt5 <= 'f') {
                        i6 = cCharAt5 - 'W';
                    } else {
                        if (cCharAt5 < 'A' || cCharAt5 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i6 = cCharAt5 - '7';
                    }
                    j2 = (j2 << 4) | ((long) i6);
                    i14++;
                    c5 = '9';
                }
                int i15 = 19;
                long j3 = 0;
                while (i15 < 23) {
                    char cCharAt6 = charAt(i9 + i15);
                    if (cCharAt6 >= '0' && cCharAt6 <= '9') {
                        i5 = cCharAt6 - '0';
                    } else if (cCharAt6 >= c4 && cCharAt6 <= 'f') {
                        i5 = cCharAt6 - 'W';
                    } else {
                        if (cCharAt6 < 'A' || cCharAt6 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i5 = cCharAt6 - '7';
                    }
                    j3 = (j3 << 4) | ((long) i5);
                    i15++;
                    c4 = 'a';
                }
                long j4 = j3;
                for (int i16 = 24; i16 < 36; i16++) {
                    char cCharAt7 = charAt(i9 + i16);
                    if (cCharAt7 >= '0' && cCharAt7 <= '9') {
                        i4 = cCharAt7 - '0';
                    } else if (cCharAt7 >= 'a' && cCharAt7 <= 'f') {
                        i4 = cCharAt7 - 'W';
                    } else {
                        if (cCharAt7 < 'A' || cCharAt7 > 'F') {
                            this.matchStat = -2;
                            return null;
                        }
                        i4 = cCharAt7 - '7';
                    }
                    j4 = (j4 << 4) | ((long) i4);
                }
                uuid = new UUID(j2, j4);
                int i17 = this.f4393bp;
                int i18 = i12 - (i17 + 1);
                int i19 = i18 + 2;
                i = i18 + 3;
                cCharAt = charAt(i17 + i19);
            } else {
                if (i10 == 32) {
                    int i20 = 0;
                    long j5 = 0;
                    for (int i21 = 16; i20 < i21; i21 = 16) {
                        char cCharAt8 = charAt(i9 + i20);
                        if (cCharAt8 >= '0' && cCharAt8 <= '9') {
                            i3 = cCharAt8 - '0';
                        } else if (cCharAt8 >= 'a' && cCharAt8 <= 'f') {
                            i3 = cCharAt8 - 'W';
                        } else {
                            if (cCharAt8 < 'A' || cCharAt8 > 'F') {
                                this.matchStat = -2;
                                return null;
                            }
                            i3 = cCharAt8 - '7';
                        }
                        j5 = (j5 << 4) | ((long) i3);
                        i20++;
                    }
                    int i22 = 16;
                    long j6 = 0;
                    for (int i23 = 32; i22 < i23; i23 = 32) {
                        char cCharAt9 = charAt(i9 + i22);
                        if (cCharAt9 >= '0' && cCharAt9 <= '9') {
                            i2 = cCharAt9 - '0';
                        } else if (cCharAt9 >= 'a' && cCharAt9 <= 'f') {
                            i2 = cCharAt9 - 'W';
                        } else {
                            if (cCharAt9 < 'A' || cCharAt9 > 'F') {
                                this.matchStat = -2;
                                return null;
                            }
                            i2 = cCharAt9 - '7';
                            j6 = (j6 << 4) | ((long) i2);
                            i22++;
                        }
                        j6 = (j6 << 4) | ((long) i2);
                        i22++;
                    }
                    uuid = new UUID(j5, j6);
                    int i24 = this.f4393bp;
                    int i25 = iIndexOf - (i24 + 1);
                    int i26 = i25 + 2;
                    i = i25 + 3;
                    cCharAt = charAt(i24 + i26);
                } else {
                    this.matchStat = -1;
                    return null;
                }
            }
        } else if (cCharAt2 == 'n' && charAt(this.f4393bp + 1) == 'u' && charAt(this.f4393bp + 2) == 'l' && charAt(this.f4393bp + 3) == 'l') {
            cCharAt = charAt(this.f4393bp + 4);
            i = 5;
            uuid = null;
        } else {
            this.matchStat = -1;
            return null;
        }
        if (cCharAt == ',') {
            int i27 = this.f4393bp + i;
            this.f4393bp = i27;
            this.f4394ch = charAt(i27);
            this.matchStat = 3;
            return uuid;
        }
        if (cCharAt == ']') {
            int i28 = i + 1;
            char cCharAt10 = charAt(this.f4393bp + i);
            if (cCharAt10 == ',') {
                this.token = 16;
                int i29 = this.f4393bp + i28;
                this.f4393bp = i29;
                this.f4394ch = charAt(i29);
            } else if (cCharAt10 == ']') {
                this.token = 15;
                int i30 = this.f4393bp + i28;
                this.f4393bp = i30;
                this.f4394ch = charAt(i30);
            } else if (cCharAt10 == '}') {
                this.token = 13;
                int i31 = this.f4393bp + i28;
                this.f4393bp = i31;
                this.f4394ch = charAt(i31);
            } else if (cCharAt10 == 26) {
                this.token = 20;
                this.f4393bp += i;
                this.f4394ch = JSONLexer.EOI;
            } else {
                this.matchStat = -1;
                return null;
            }
            this.matchStat = 4;
            return uuid;
        }
        this.matchStat = -1;
        return null;
    }

    public final void scanTrue() {
        if (this.f4394ch != 't') {
            throw new JSONException("error parse true");
        }
        next();
        if (this.f4394ch != 'r') {
            throw new JSONException("error parse true");
        }
        next();
        if (this.f4394ch != 'u') {
            throw new JSONException("error parse true");
        }
        next();
        if (this.f4394ch != 'e') {
            throw new JSONException("error parse true");
        }
        next();
        char c = this.f4394ch;
        if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
            this.token = 6;
            return;
        }
        throw new JSONException("scan true error");
    }

    public final void scanNullOrNew() {
        scanNullOrNew(true);
    }

    public final void scanNullOrNew(boolean z) {
        if (this.f4394ch != 'n') {
            throw new JSONException("error parse null or new");
        }
        next();
        char c = this.f4394ch;
        if (c != 'u') {
            if (c != 'e') {
                throw new JSONException("error parse new");
            }
            next();
            if (this.f4394ch != 'w') {
                throw new JSONException("error parse new");
            }
            next();
            char c2 = this.f4394ch;
            if (c2 == ' ' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == 26 || c2 == '\f' || c2 == '\b') {
                this.token = 9;
                return;
            }
            throw new JSONException("scan new error");
        }
        next();
        if (this.f4394ch != 'l') {
            throw new JSONException("error parse null");
        }
        next();
        if (this.f4394ch != 'l') {
            throw new JSONException("error parse null");
        }
        next();
        char c3 = this.f4394ch;
        if (c3 == ' ' || c3 == ',' || c3 == '}' || c3 == ']' || c3 == '\n' || c3 == '\r' || c3 == '\t' || c3 == 26 || ((c3 == ':' && z) || c3 == '\f' || c3 == '\b')) {
            this.token = 8;
            return;
        }
        throw new JSONException("scan null error");
    }

    public final void scanFalse() {
        if (this.f4394ch != 'f') {
            throw new JSONException("error parse false");
        }
        next();
        if (this.f4394ch != 'a') {
            throw new JSONException("error parse false");
        }
        next();
        if (this.f4394ch != 'l') {
            throw new JSONException("error parse false");
        }
        next();
        if (this.f4394ch != 's') {
            throw new JSONException("error parse false");
        }
        next();
        if (this.f4394ch != 'e') {
            throw new JSONException("error parse false");
        }
        next();
        char c = this.f4394ch;
        if (c == ' ' || c == ',' || c == '}' || c == ']' || c == '\n' || c == '\r' || c == '\t' || c == 26 || c == '\f' || c == '\b' || c == ':' || c == '/') {
            this.token = 7;
            return;
        }
        throw new JSONException("scan false error");
    }

    public final void scanIdent() {
        this.f4395np = this.f4393bp - 1;
        this.hasSpecial = false;
        do {
            this.f4396sp++;
            next();
        } while (Character.isLetterOrDigit(this.f4394ch));
        String strStringVal = stringVal();
        if ("null".equalsIgnoreCase(strStringVal)) {
            this.token = 8;
            return;
        }
        if (AtomString.ATOM_new.equals(strStringVal)) {
            this.token = 9;
            return;
        }
        if ("true".equals(strStringVal)) {
            this.token = 6;
            return;
        }
        if ("false".equals(strStringVal)) {
            this.token = 7;
            return;
        }
        if (AtomString.ATOM_undefined.equals(strStringVal)) {
            this.token = 23;
            return;
        }
        if (AtomString.ATOM_Set.equals(strStringVal)) {
            this.token = 21;
        } else if ("TreeSet".equals(strStringVal)) {
            this.token = 22;
        } else {
            this.token = 18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readString(char[] cArr, int i) {
        int i2;
        int i3;
        int i4;
        int i5 = 5;
        char[] cArr2 = new char[i];
        int i6 = 0;
        int i7 = 0;
        while (i6 < i) {
            char c = cArr[i6];
            if (c != '\\') {
                cArr2[i7] = c;
                i2 = i5;
                i7++;
            } else {
                int i8 = i6 + 1;
                char c2 = cArr[i8];
                if (c2 == '\"') {
                    i2 = i5;
                    i3 = i7 + 1;
                    cArr2[i7] = Typography.quote;
                } else if (c2 == '\'') {
                    i2 = i5;
                    i3 = i7 + 1;
                    cArr2[i7] = DinamicTokenizer.TokenSQ;
                } else if (c2 == 'F') {
                    i2 = i5;
                    i3 = i7 + 1;
                    cArr2[i7] = '\f';
                } else if (c2 == '\\') {
                    i2 = i5;
                    i3 = i7 + 1;
                    cArr2[i7] = DinamicTokenizer.TokenESC;
                } else if (c2 == 'b') {
                    i2 = i5;
                    i3 = i7 + 1;
                    cArr2[i7] = '\b';
                } else if (c2 != 'f') {
                    if (c2 == 'n') {
                        i2 = i5;
                        i3 = i7 + 1;
                        cArr2[i7] = '\n';
                    } else if (c2 == 'r') {
                        i2 = i5;
                        i3 = i7 + 1;
                        cArr2[i7] = '\r';
                    } else if (c2 != 'x') {
                        switch (c2) {
                            case '/':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = DXTemplateNamePathUtil.DIR;
                                break;
                            case '0':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = 0;
                                break;
                            case '1':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = 1;
                                break;
                            case '2':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = 2;
                                break;
                            case '3':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = 3;
                                break;
                            case '4':
                                i2 = i5;
                                i3 = i7 + 1;
                                cArr2[i7] = 4;
                                break;
                            case '5':
                                i3 = i7 + 1;
                                i2 = 5;
                                cArr2[i7] = 5;
                                break;
                            case '6':
                                i4 = i7 + 1;
                                cArr2[i7] = 6;
                                i7 = i4;
                                i6 = i8;
                                i2 = 5;
                                break;
                            case '7':
                                i4 = i7 + 1;
                                cArr2[i7] = 7;
                                i7 = i4;
                                i6 = i8;
                                i2 = 5;
                                break;
                            default:
                                switch (c2) {
                                    case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                                        i4 = i7 + 1;
                                        cArr2[i7] = '\t';
                                        i7 = i4;
                                        i6 = i8;
                                        i2 = 5;
                                        break;
                                    case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                                        char c3 = cArr[i6 + 2];
                                        char c4 = cArr[i6 + 3];
                                        char c5 = cArr[i6 + 4];
                                        i6 += i5;
                                        cArr2[i7] = (char) Integer.parseInt(new String(new char[]{c3, c4, c5, cArr[i6]}), 16);
                                        i7++;
                                        i2 = 5;
                                        break;
                                    case 'v':
                                        cArr2[i7] = 11;
                                        i2 = i5;
                                        i7++;
                                        i6 = i8;
                                        break;
                                    default:
                                        throw new JSONException("unclosed.str.lit");
                                }
                                break;
                        }
                    } else {
                        i2 = i5;
                        int[] iArr = digits;
                        int i9 = iArr[cArr[i6 + 2]] * 16;
                        i6 += 3;
                        cArr2[i7] = (char) (i9 + iArr[cArr[i6]]);
                        i7++;
                    }
                }
                i7 = i3;
                i6 = i8;
            }
            i6++;
            i5 = i2;
        }
        return new String(cArr2, 0, i7);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public boolean isBlankInput() {
        int i = 0;
        while (true) {
            char cCharAt = charAt(i);
            if (cCharAt == 26) {
                this.token = 20;
                return true;
            }
            if (!isWhitespace(cCharAt)) {
                return false;
            }
            i++;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void skipWhitespace() {
        while (true) {
            char c = this.f4394ch;
            if (c > '/') {
                return;
            }
            if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                next();
            } else if (c != '/') {
                return;
            } else {
                skipComment();
            }
        }
    }

    private void scanStringSingleQuote() {
        char next;
        char next2;
        this.f4395np = this.f4393bp;
        this.hasSpecial = false;
        while (true) {
            char next3 = next();
            if (next3 == '\'') {
                this.token = 4;
                next();
                return;
            }
            if (next3 == 26) {
                if (!isEOF()) {
                    putChar(JSONLexer.EOI);
                } else {
                    throw new JSONException("unclosed single-quote string");
                }
            } else if (next3 == '\\') {
                if (!this.hasSpecial) {
                    this.hasSpecial = true;
                    int i = this.f4396sp;
                    char[] cArr = this.sbuf;
                    if (i > cArr.length) {
                        char[] cArr2 = new char[i * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        this.sbuf = cArr2;
                    }
                    copyTo(this.f4395np + 1, this.f4396sp, this.sbuf);
                }
                char next4 = next();
                if (next4 == '\"') {
                    putChar(Typography.quote);
                } else if (next4 != '\'') {
                    if (next4 != 'F') {
                        if (next4 == '\\') {
                            putChar(DinamicTokenizer.TokenESC);
                        } else if (next4 == 'b') {
                            putChar('\b');
                        } else if (next4 != 'f') {
                            if (next4 == 'n') {
                                putChar('\n');
                            } else if (next4 == 'r') {
                                putChar('\r');
                            } else if (next4 != 'x') {
                                switch (next4) {
                                    case '/':
                                        putChar(DXTemplateNamePathUtil.DIR);
                                        break;
                                    case '0':
                                        putChar((char) 0);
                                        break;
                                    case '1':
                                        putChar((char) 1);
                                        break;
                                    case '2':
                                        putChar((char) 2);
                                        break;
                                    case '3':
                                        putChar((char) 3);
                                        break;
                                    case '4':
                                        putChar((char) 4);
                                        break;
                                    case '5':
                                        putChar((char) 5);
                                        break;
                                    case '6':
                                        putChar((char) 6);
                                        break;
                                    case '7':
                                        putChar((char) 7);
                                        break;
                                    default:
                                        switch (next4) {
                                            case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                                                putChar('\t');
                                                break;
                                            case SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET /* 117 */:
                                                putChar((char) Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16));
                                                break;
                                            case 'v':
                                                putChar((char) 11);
                                                break;
                                            default:
                                                this.f4394ch = next4;
                                                throw new JSONException("unclosed single-quote string");
                                        }
                                        break;
                                }
                            } else {
                                next = next();
                                next2 = next();
                                boolean z = (next >= '0' && next <= '9') || (next >= 'a' && next <= 'f') || (next >= 'A' && next <= 'F');
                                boolean z2 = (next2 >= '0' && next2 <= '9') || (next2 >= 'a' && next2 <= 'f') || (next2 >= 'A' && next2 <= 'F');
                                if (z && z2) {
                                    int[] iArr = digits;
                                    putChar((char) ((iArr[next] * 16) + iArr[next2]));
                                }
                            }
                        }
                    }
                    putChar('\f');
                } else {
                    putChar(DinamicTokenizer.TokenSQ);
                }
            } else if (!this.hasSpecial) {
                this.f4396sp++;
            } else {
                int i2 = this.f4396sp;
                char[] cArr3 = this.sbuf;
                if (i2 == cArr3.length) {
                    putChar(next3);
                } else {
                    this.f4396sp = i2 + 1;
                    cArr3[i2] = next3;
                }
            }
        }
        throw new JSONException("invalid escape character \\x" + next + next2);
    }

    public final void putChar(char c) {
        int i = this.f4396sp;
        char[] cArr = this.sbuf;
        if (i == cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.sbuf = cArr2;
        }
        char[] cArr3 = this.sbuf;
        int i2 = this.f4396sp;
        this.f4396sp = i2 + 1;
        cArr3[i2] = c;
    }

    public final void scanHex() {
        char next;
        if (this.f4394ch != 'x') {
            throw new JSONException("illegal state. " + this.f4394ch);
        }
        next();
        if (this.f4394ch != '\'') {
            throw new JSONException("illegal state. " + this.f4394ch);
        }
        this.f4395np = this.f4393bp;
        next();
        if (this.f4394ch == '\'') {
            next();
            this.token = 26;
            return;
        }
        while (true) {
            next = next();
            if ((next < '0' || next > '9') && (next < 'A' || next > 'F')) {
                break;
            } else {
                this.f4396sp++;
            }
        }
        if (next == '\'') {
            this.f4396sp++;
            next();
            this.token = 26;
        } else {
            throw new JSONException("illegal state. " + next);
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final void scanNumber() {
        char c;
        boolean z;
        char c2;
        this.f4395np = this.f4393bp;
        if (this.f4394ch == '-') {
            this.f4396sp++;
            next();
        }
        while (true) {
            c = this.f4394ch;
            if (c < '0' || c > '9') {
                break;
            }
            this.f4396sp++;
            next();
        }
        if (c == '.') {
            this.f4396sp++;
            next();
            while (true) {
                char c3 = this.f4394ch;
                if (c3 < '0' || c3 > '9') {
                    break;
                }
                this.f4396sp++;
                next();
            }
            z = true;
        } else {
            z = false;
        }
        char c4 = this.f4394ch;
        if (c4 == 'L' || c4 == 'S' || c4 == 'B') {
            this.f4396sp++;
            next();
        } else {
            if (c4 == 'F' || c4 == 'D') {
                this.f4396sp++;
                next();
            } else if (c4 == 'e' || c4 == 'E') {
                this.f4396sp++;
                next();
                char c5 = this.f4394ch;
                if (c5 == '+' || c5 == '-') {
                    this.f4396sp++;
                    next();
                }
                while (true) {
                    c2 = this.f4394ch;
                    if (c2 < '0' || c2 > '9') {
                        break;
                    }
                    this.f4396sp++;
                    next();
                }
                if (c2 == 'D' || c2 == 'F') {
                    this.f4396sp++;
                    next();
                }
            }
            this.token = 3;
        }
        if (!z) {
            this.token = 2;
            return;
        }
        this.token = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005c -> B:11:0x002e). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson.parser.JSONLexer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long longValue() throws NumberFormatException {
        long j;
        long j2;
        boolean z = false;
        if (this.f4395np == -1) {
            this.f4395np = 0;
        }
        int i = this.f4395np;
        int i2 = this.f4396sp + i;
        if (charAt(i) == '-') {
            i++;
            j = Long.MIN_VALUE;
            z = true;
        } else {
            j = -9223372036854775807L;
        }
        if (i < i2) {
            int i3 = i + 1;
            j2 = -(charAt(i) - '0');
            i = i3;
            if (i < i2) {
                i3 = i + 1;
                char cCharAt = charAt(i);
                if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B') {
                    i = i3;
                } else {
                    int i4 = cCharAt - '0';
                    if (j2 < MULTMIN_RADIX_TEN) {
                        throw new NumberFormatException(numberString());
                    }
                    long j3 = j2 * 10;
                    long j4 = i4;
                    if (j3 < j + j4) {
                        throw new NumberFormatException(numberString());
                    }
                    j2 = j3 - j4;
                    i = i3;
                    if (i < i2) {
                    }
                }
            }
            if (z) {
                return -j2;
            }
            if (i > this.f4395np + 1) {
                return j2;
            }
            throw new NumberFormatException(numberString());
        }
        j2 = 0;
        if (i < i2) {
        }
        if (z) {
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public final Number decimalValue(boolean z) {
        char cCharAt = charAt((this.f4395np + this.f4396sp) - 1);
        try {
            if (cCharAt == 'F') {
                return Float.valueOf(Float.parseFloat(numberString()));
            }
            if (cCharAt == 'D') {
                return Double.valueOf(Double.parseDouble(numberString()));
            }
            if (z) {
                return decimalValue();
            }
            return Double.valueOf(doubleValue());
        } catch (NumberFormatException e) {
            throw new JSONException(e.getMessage() + ", " + info());
        }
    }

    public String[] scanFieldStringArray(char[] cArr, int i, SymbolTable symbolTable) {
        throw new UnsupportedOperationException();
    }

    public boolean matchField2(char[] cArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexer
    public int getFeatures() {
        return this.features;
    }
}
