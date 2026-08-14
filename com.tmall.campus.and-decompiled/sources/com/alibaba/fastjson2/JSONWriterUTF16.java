package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.util.DoubleToDecimal;
import com.alibaba.fastjson2.util.IOUtils;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONWriterUTF16 extends JSONWriter {
    public static final char[] REF_PREF = "{\"$ref\":".toCharArray();
    public final JSONFactory.CacheItem cacheItem;
    public char[] chars;

    public JSONWriterUTF16(JSONWriter.Context context) {
        super(context, null, false, StandardCharsets.UTF_16);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        JSONFactory.CacheItem cacheItem = JSONFactory.CACHE_ITEMS[iIdentityHashCode & (r0.length - 1)];
        this.cacheItem = cacheItem;
        char[] andSet = JSONFactory.CHARS_UPDATER.getAndSet(cacheItem, null);
        this.chars = andSet == null ? new char[8192] : andSet;
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] cArr = this.chars;
        if (cArr.length > 1048576) {
            return;
        }
        JSONFactory.CHARS_UPDATER.lazySet(this.cacheItem, cArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public final void write0(char c) {
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        this.chars[i] = c;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeColon() {
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        this.chars[i] = ':';
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startObject() {
        this.level++;
        this.startObject = true;
        int i = this.off;
        int i2 = (this.pretty ? this.indent + 3 : 1) + i;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        int i3 = i + 1;
        cArr[i] = DinamicTokenizer.TokenLBR;
        if (this.pretty) {
            this.indent++;
            int i4 = i + 2;
            cArr[i3] = '\n';
            int i5 = 0;
            while (true) {
                i3 = i4;
                if (i5 >= this.indent) {
                    break;
                }
                i4 = i3 + 1;
                cArr[i3] = '\t';
                i5++;
            }
        }
        this.off = i3;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void endObject() {
        this.level--;
        int i = this.off;
        int i2 = (this.pretty ? this.indent + 3 : 1) + i;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        if (this.pretty) {
            this.indent--;
            cArr[i] = '\n';
            i++;
            int i3 = 0;
            while (i3 < this.indent) {
                cArr[i] = '\t';
                i3++;
                i++;
            }
        }
        cArr[i] = DinamicTokenizer.TokenRBR;
        this.off = i + 1;
        this.startObject = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeComma() {
        int i = 0;
        this.startObject = false;
        int i2 = this.off;
        int i3 = (this.pretty ? this.indent + 3 : 1) + i2;
        if (i3 >= this.chars.length) {
            ensureCapacity(i3);
        }
        char[] cArr = this.chars;
        int i4 = i2 + 1;
        cArr[i2] = DinamicTokenizer.TokenCMA;
        if (this.pretty) {
            int i5 = i2 + 2;
            cArr[i4] = '\n';
            while (true) {
                i4 = i5;
                if (i >= this.indent) {
                    break;
                }
                i5 = i4 + 1;
                cArr[i4] = '\t';
                i++;
            }
        }
        this.off = i4;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startArray() {
        this.level++;
        int i = this.off;
        int i2 = (this.pretty ? this.indent + 3 : 1) + i;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        int i3 = i + 1;
        cArr[i] = '[';
        if (this.pretty) {
            this.indent++;
            int i4 = i + 2;
            cArr[i3] = '\n';
            int i5 = 0;
            while (true) {
                i3 = i4;
                if (i5 >= this.indent) {
                    break;
                }
                i4 = i3 + 1;
                cArr[i3] = '\t';
                i5++;
            }
        }
        this.off = i3;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void endArray() {
        this.level--;
        int i = this.off;
        int i2 = (this.pretty ? this.indent + 3 : 1) + i;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        if (this.pretty) {
            this.indent--;
            cArr[i] = '\n';
            i++;
            int i3 = 0;
            while (i3 < this.indent) {
                cArr[i] = '\t';
                i3++;
                i++;
            }
        }
        cArr[i] = ']';
        this.off = i + 1;
        this.startObject = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(List<String> list) {
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        char[] cArr = this.chars;
        int i2 = this.off;
        this.off = i2 + 1;
        cArr[i2] = '[';
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != 0) {
                int i4 = this.off;
                if (i4 == this.chars.length) {
                    ensureCapacity(i4 + 1);
                }
                char[] cArr2 = this.chars;
                int i5 = this.off;
                this.off = i5 + 1;
                cArr2[i5] = DinamicTokenizer.TokenCMA;
            }
            writeString(list.get(i3));
        }
        int i6 = this.off;
        if (i6 == this.chars.length) {
            ensureCapacity(i6 + 1);
        }
        char[] cArr3 = this.chars;
        int i7 = this.off;
        this.off = i7 + 1;
        cArr3[i7] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(String str) {
        if (str == null) {
            writeStringNull();
            return;
        }
        long j = this.context.features;
        boolean z = (JSONWriter.Feature.EscapeNoneAscii.mask & j) != 0;
        boolean z2 = (j & JSONWriter.Feature.BrowserSecure.mask) != 0;
        char c = this.quote;
        int length = str.length();
        int i = this.off + length + 2;
        if (i >= this.chars.length) {
            ensureCapacity(i);
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' || cCharAt == c || cCharAt < ' ' || ((z2 && (cCharAt == '<' || cCharAt == '>' || cCharAt == '(' || cCharAt == ')')) || (z && cCharAt > 127))) {
                writeStringEscape(str);
                return;
            }
        }
        int i3 = this.off;
        char[] cArr = this.chars;
        int i4 = i3 + 1;
        cArr[i3] = c;
        str.getChars(0, length, cArr, i4);
        int i5 = i4 + length;
        cArr[i5] = c;
        this.off = i5 + 1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0052. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0055. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeStringEscape(String str) {
        int i;
        int length = str.length();
        char c = this.quote;
        long j = this.context.features;
        boolean z = (JSONWriter.Feature.EscapeNoneAscii.mask & j) != 0;
        boolean z2 = (j & JSONWriter.Feature.BrowserSecure.mask) != 0;
        int i2 = this.off;
        ensureCapacity((length * 6) + i2 + 2);
        char[] cArr = this.chars;
        int i3 = i2 + 1;
        cArr[i2] = c;
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\"') {
                if (cCharAt == c) {
                    cArr[i3] = DinamicTokenizer.TokenESC;
                    i3++;
                }
                i = i3 + 1;
                cArr[i3] = cCharAt;
                i3 = i;
            } else if (cCharAt != '<' && cCharAt != '>') {
                if (cCharAt == '\\') {
                    cArr[i3] = DinamicTokenizer.TokenESC;
                    cArr[i3 + 1] = cCharAt;
                } else {
                    switch (cCharAt) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '0';
                            cArr[i3 + 5] = (char) (cCharAt + '0');
                            i3 += 6;
                            break;
                        case '\b':
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'b';
                            break;
                        case '\t':
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 't';
                            break;
                        case '\n':
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'n';
                            break;
                        case 11:
                        case 14:
                        case 15:
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '0';
                            cArr[i3 + 5] = (char) (cCharAt + 'W');
                            i3 += 6;
                            break;
                        case '\f':
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'f';
                            break;
                        case '\r':
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'r';
                            break;
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '1';
                            cArr[i3 + 5] = (char) (cCharAt + ' ');
                            i3 += 6;
                            break;
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            cArr[i3] = DinamicTokenizer.TokenESC;
                            cArr[i3 + 1] = 'u';
                            cArr[i3 + 2] = '0';
                            cArr[i3 + 3] = '0';
                            cArr[i3 + 4] = '1';
                            cArr[i3 + 5] = (char) (cCharAt + 'G');
                            i3 += 6;
                            break;
                        default:
                            switch (cCharAt) {
                                case '\'':
                                    break;
                                case '(':
                                case ')':
                                    break;
                                default:
                                    if (z && cCharAt > 127) {
                                        cArr[i3] = DinamicTokenizer.TokenESC;
                                        cArr[i3 + 1] = 'u';
                                        char[] cArr2 = JSONWriter.DIGITS;
                                        cArr[i3 + 2] = cArr2[(cCharAt >>> '\f') & 15];
                                        cArr[i3 + 3] = cArr2[(cCharAt >>> '\b') & 15];
                                        cArr[i3 + 4] = cArr2[(cCharAt >>> 4) & 15];
                                        cArr[i3 + 5] = cArr2[cCharAt & 15];
                                        i3 += 6;
                                    } else {
                                        i = i3 + 1;
                                        cArr[i3] = cCharAt;
                                        i3 = i;
                                    }
                                    break;
                            }
                            break;
                    }
                }
                i3 += 2;
            } else if (z2) {
                cArr[i3] = DinamicTokenizer.TokenESC;
                cArr[i3 + 1] = 'u';
                cArr[i3 + 2] = '0';
                cArr[i3 + 3] = '0';
                char[] cArr3 = JSONWriter.DIGITS;
                cArr[i3 + 4] = cArr3[(cCharAt >>> 4) & 15];
                cArr[i3 + 5] = cArr3[cCharAt & 15];
                i3 += 6;
            } else {
                i = i3 + 1;
                cArr[i3] = cCharAt;
                i3 = i;
            }
        }
        cArr[i3] = c;
        this.off = i3 + 1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x004e. Please report as an issue. */
    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2, boolean z) {
        int i3;
        boolean z2 = (this.context.features & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        char c = this.quote;
        int i4 = this.off;
        int i5 = (z ? i4 + 2 : i4) + (z2 ? i2 * 6 : i2 * 2);
        if (i5 - this.chars.length > 0) {
            ensureCapacity(i5);
        }
        char[] cArr2 = this.chars;
        if (z) {
            cArr2[i4] = c;
            i4++;
        }
        while (i < i2) {
            char c2 = cArr[i];
            if (c2 == '\"' || c2 == '\'') {
                if (c2 == c) {
                    cArr2[i4] = DinamicTokenizer.TokenESC;
                    i4++;
                }
                i3 = i4 + 1;
                cArr2[i4] = c2;
            } else {
                if (c2 == '\\') {
                    cArr2[i4] = DinamicTokenizer.TokenESC;
                    cArr2[i4 + 1] = c2;
                } else {
                    switch (c2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '0';
                            cArr2[i4 + 5] = (char) (c2 + '0');
                            i4 += 6;
                            break;
                        case '\b':
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'b';
                            break;
                        case '\t':
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 't';
                            break;
                        case '\n':
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'n';
                            break;
                        case 11:
                        case 14:
                        case 15:
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '0';
                            cArr2[i4 + 5] = (char) (c2 + 'W');
                            i4 += 6;
                            break;
                        case '\f':
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'f';
                            break;
                        case '\r':
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'r';
                            break;
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '1';
                            cArr2[i4 + 5] = (char) (c2 + ' ');
                            i4 += 6;
                            break;
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            cArr2[i4] = DinamicTokenizer.TokenESC;
                            cArr2[i4 + 1] = 'u';
                            cArr2[i4 + 2] = '0';
                            cArr2[i4 + 3] = '0';
                            cArr2[i4 + 4] = '1';
                            cArr2[i4 + 5] = (char) (c2 + 'G');
                            i4 += 6;
                            break;
                        default:
                            if (z2 && c2 > 127) {
                                cArr2[i4] = DinamicTokenizer.TokenESC;
                                cArr2[i4 + 1] = 'u';
                                char[] cArr3 = JSONWriter.DIGITS;
                                cArr2[i4 + 2] = cArr3[(c2 >>> '\f') & 15];
                                cArr2[i4 + 3] = cArr3[(c2 >>> '\b') & 15];
                                cArr2[i4 + 4] = cArr3[(c2 >>> 4) & 15];
                                cArr2[i4 + 5] = cArr3[c2 & 15];
                                i4 += 6;
                            } else {
                                i3 = i4 + 1;
                                cArr2[i4] = c2;
                            }
                            break;
                    }
                    i++;
                }
                i4 += 2;
                i++;
            }
            i4 = i3;
            i++;
        }
        if (z) {
            cArr2[i4] = c;
            i4++;
        }
        this.off = i4;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(String[] strArr) {
        if (strArr == null) {
            writeArrayNull();
            return;
        }
        startArray();
        for (int i = 0; i < strArr.length; i++) {
            if (i != 0) {
                writeComma();
            }
            String str = strArr[i];
            if (str == null) {
                if (isEnabled(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                    writeString("");
                } else {
                    writeNull();
                }
            } else {
                writeString(str);
            }
        }
        endArray();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeReference(String str) {
        this.lastReference = str;
        char[] cArr = REF_PREF;
        writeRaw(cArr, 0, cArr.length);
        writeString(str);
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        this.chars[i] = DinamicTokenizer.TokenRBR;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBase64(byte[] bArr) {
        if (bArr == null) {
            writeArrayNull();
            return;
        }
        int i = this.off;
        ensureCapacity(((((bArr.length - 1) / 3) + 1) << 2) + i + 2);
        char[] cArr = this.chars;
        int i2 = i + 1;
        cArr[i] = this.quote;
        int length = (bArr.length / 3) * 3;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 2;
            int i5 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16);
            i3 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            char[] cArr2 = JSONFactory.f4402CA;
            cArr[i2] = cArr2[(i6 >>> 18) & 63];
            cArr[i2 + 1] = cArr2[(i6 >>> 12) & 63];
            cArr[i2 + 2] = cArr2[(i6 >>> 6) & 63];
            cArr[i2 + 3] = cArr2[i6 & 63];
            i2 += 4;
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i7 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            char[] cArr3 = JSONFactory.f4402CA;
            cArr[i2] = cArr3[i7 >> 12];
            cArr[i2 + 1] = cArr3[(i7 >>> 6) & 63];
            cArr[i2 + 2] = length2 == 2 ? cArr3[i7 & 63] : '=';
            cArr[i2 + 3] = C3734a.f5362h;
            i2 += 4;
        }
        cArr[i2] = this.quote;
        this.off = i2 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeHex(byte[] bArr) {
        if (bArr == null) {
            writeNull();
            return;
        }
        int length = (bArr.length * 2) + 3;
        int i = this.off;
        ensureCapacity(length + i + 2);
        char[] cArr = this.chars;
        cArr[i] = 'x';
        cArr[i + 1] = DinamicTokenizer.TokenSQ;
        int i2 = i + 2;
        for (byte b : bArr) {
            int i3 = (b & 255) >> 4;
            int i4 = b & 15;
            int i5 = 55;
            cArr[i2] = (char) (i3 + (i3 < 10 ? 48 : 55));
            int i6 = i2 + 1;
            if (i4 < 10) {
                i5 = 48;
            }
            cArr[i6] = (char) (i4 + i5);
            i2 += 2;
        }
        cArr[i2] = DinamicTokenizer.TokenSQ;
        this.off = i2 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBigInt(BigInteger bigInteger, long j) {
        int i;
        if (bigInteger == null) {
            writeNumberNull();
            return;
        }
        String string = bigInteger.toString(10);
        long j2 = j | this.context.features;
        boolean z = true;
        boolean z2 = (JSONWriter.Feature.BrowserCompatible.mask & j2) != 0 && (bigInteger.compareTo(JSONFactory.LOW_BIGINT) < 0 || bigInteger.compareTo(JSONFactory.HIGH_BIGINT) > 0);
        boolean z3 = (j2 & (JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask)) != 0;
        if (!z2 && !z3) {
            z = false;
        }
        int length = string.length();
        ensureCapacity(this.off + length + 2);
        char[] cArr = this.chars;
        int i2 = this.off;
        if (z) {
            int i3 = i2 + 1;
            cArr[i2] = Typography.quote;
            string.getChars(0, length, cArr, i3);
            int i4 = i3 + length;
            i = i4 + 1;
            cArr[i4] = Typography.quote;
        } else {
            string.getChars(0, length, cArr, i2);
            i = length + i2;
        }
        this.off = i;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDecimal(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat) {
        if (bigDecimal == null) {
            writeNumberNull();
            return;
        }
        if (decimalFormat != null) {
            writeRaw(decimalFormat.format(bigDecimal));
            return;
        }
        long j2 = j | this.context.features;
        int iPrecision = bigDecimal.precision();
        boolean z = (JSONWriter.Feature.WriteNonStringValueAsString.mask & j2) != 0 || ((JSONWriter.Feature.BrowserCompatible.mask & j2) != 0 && iPrecision >= 16 && (bigDecimal.compareTo(JSONFactory.LOW) < 0 || bigDecimal.compareTo(JSONFactory.HIGH) > 0));
        int i = this.off;
        int iScale = iPrecision + i + bigDecimal.scale() + 7;
        if (iScale >= this.chars.length) {
            ensureCapacity(iScale);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i] = Typography.quote;
            i++;
        }
        String plainString = (j2 & JSONWriter.Feature.WriteBigDecimalAsPlain.mask) != 0 ? bigDecimal.toPlainString() : bigDecimal.toString();
        plainString.getChars(0, plainString.length(), cArr, i);
        int length = i + plainString.length();
        if (z) {
            cArr[length] = Typography.quote;
            length++;
        }
        this.off = length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeUUID(UUID uuid) {
        if (uuid == null) {
            writeNull();
            return;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        int i = this.off + 38;
        if (i >= this.chars.length) {
            ensureCapacity(i);
        }
        char[] cArr = JSONFactory.UUID_LOOKUP;
        char[] cArr2 = this.chars;
        int i2 = this.off;
        cArr2[i2] = Typography.quote;
        char c = cArr[((int) (mostSignificantBits >> 56)) & 255];
        char c2 = cArr[((int) (mostSignificantBits >> 48)) & 255];
        char c3 = cArr[((int) (mostSignificantBits >> 40)) & 255];
        char c4 = cArr[((int) (mostSignificantBits >> 32)) & 255];
        int i3 = (int) mostSignificantBits;
        char c5 = cArr[(i3 >> 24) & 255];
        char c6 = cArr[(i3 >> 16) & 255];
        char c7 = cArr[(i3 >> 8) & 255];
        char c8 = cArr[i3 & 255];
        char c9 = cArr[((int) (leastSignificantBits >> 56)) & 255];
        char c10 = cArr[((int) (leastSignificantBits >> 48)) & 255];
        char c11 = cArr[((int) (leastSignificantBits >> 40)) & 255];
        char c12 = cArr[((int) (leastSignificantBits >> 32)) & 255];
        int i4 = (int) leastSignificantBits;
        char c13 = cArr[(i4 >> 24) & 255];
        char c14 = cArr[(i4 >> 16) & 255];
        char c15 = cArr[(i4 >> 8) & 255];
        char c16 = cArr[i4 & 255];
        cArr2[i2 + 1] = (char) ((byte) (c >> '\b'));
        cArr2[i2 + 2] = (char) ((byte) c);
        cArr2[i2 + 3] = (char) ((byte) (c2 >> '\b'));
        cArr2[i2 + 4] = (char) ((byte) c2);
        cArr2[i2 + 5] = (char) ((byte) (c3 >> '\b'));
        cArr2[i2 + 6] = (char) ((byte) c3);
        cArr2[i2 + 7] = (char) ((byte) (c4 >> '\b'));
        cArr2[i2 + 8] = (char) ((byte) c4);
        cArr2[i2 + 9] = '-';
        cArr2[i2 + 10] = (char) ((byte) (c5 >> '\b'));
        cArr2[i2 + 11] = (char) ((byte) c5);
        cArr2[i2 + 12] = (char) ((byte) (c6 >> '\b'));
        cArr2[i2 + 13] = (char) ((byte) c6);
        cArr2[i2 + 14] = '-';
        cArr2[i2 + 15] = (char) ((byte) (c7 >> '\b'));
        cArr2[i2 + 16] = (char) ((byte) c7);
        cArr2[i2 + 17] = (char) ((byte) (c8 >> '\b'));
        cArr2[i2 + 18] = (char) ((byte) c8);
        cArr2[i2 + 19] = '-';
        cArr2[i2 + 20] = (char) ((byte) (c9 >> '\b'));
        cArr2[i2 + 21] = (char) ((byte) c9);
        cArr2[i2 + 22] = (char) ((byte) (c10 >> '\b'));
        cArr2[i2 + 23] = (char) ((byte) c10);
        cArr2[i2 + 24] = '-';
        cArr2[i2 + 25] = (char) ((byte) (c11 >> '\b'));
        cArr2[i2 + 26] = (char) ((byte) c11);
        cArr2[i2 + 27] = (char) ((byte) (c12 >> '\b'));
        cArr2[i2 + 28] = (char) ((byte) c12);
        cArr2[i2 + 29] = (char) ((byte) (c13 >> '\b'));
        cArr2[i2 + 30] = (char) ((byte) c13);
        cArr2[i2 + 31] = (char) ((byte) (c14 >> '\b'));
        cArr2[i2 + 32] = (char) ((byte) c14);
        cArr2[i2 + 33] = (char) ((byte) (c15 >> '\b'));
        cArr2[i2 + 34] = (char) ((byte) c15);
        cArr2[i2 + 35] = (char) ((byte) (c16 >> '\b'));
        cArr2[i2 + 36] = (char) ((byte) c16);
        cArr2[i2 + 37] = Typography.quote;
        this.off = i2 + 38;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(String str) {
        ensureCapacity(this.off + str.length());
        str.getChars(0, str.length(), this.chars, this.off);
        this.off += str.length();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(char[] cArr, int i, int i2) {
        int i3 = this.off + i2;
        if (i3 >= this.chars.length) {
            ensureCapacity(i3);
        }
        System.arraycopy(cArr, i, this.chars, this.off, i2);
        this.off += i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeChar(char c) {
        int i;
        int i2 = this.off;
        int i3 = i2 + 8;
        if (i3 >= this.chars.length) {
            ensureCapacity(i3);
        }
        char[] cArr = this.chars;
        int i4 = i2 + 1;
        char c2 = this.quote;
        cArr[i2] = c2;
        if (c == '\"' || c == '\'') {
            if (c == c2) {
                cArr[i4] = DinamicTokenizer.TokenESC;
                i4 = i2 + 2;
            }
            i = i4 + 1;
            cArr[i4] = c;
        } else {
            if (c == '\\') {
                cArr[i4] = DinamicTokenizer.TokenESC;
                cArr[i2 + 2] = c;
            } else {
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '0';
                        cArr[i2 + 6] = (char) (c + '0');
                        i = i2 + 7;
                        break;
                    case '\b':
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'b';
                        break;
                    case '\t':
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 't';
                        break;
                    case '\n':
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '0';
                        cArr[i2 + 6] = (char) (c + 'W');
                        i = i2 + 7;
                        break;
                    case '\f':
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'f';
                        break;
                    case '\r':
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'r';
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '1';
                        cArr[i2 + 6] = (char) (c + ' ');
                        i = i2 + 7;
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        cArr[i4] = DinamicTokenizer.TokenESC;
                        cArr[i2 + 2] = 'u';
                        cArr[i2 + 3] = '0';
                        cArr[i2 + 4] = '0';
                        cArr[i2 + 5] = '1';
                        cArr[i2 + 6] = (char) (c + 'G');
                        i = i2 + 7;
                        break;
                    default:
                        i = i2 + 2;
                        cArr[i4] = c;
                        break;
                }
            }
            i = i2 + 3;
        }
        cArr[i] = c2;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(char c) {
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        char[] cArr = this.chars;
        int i2 = this.off;
        this.off = i2 + 1;
        cArr[i2] = c;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(char[] cArr) {
        int i = this.off;
        int length = cArr.length + i + 2 + this.indent;
        if (length >= this.chars.length) {
            ensureCapacity(length);
        }
        if (this.startObject) {
            this.startObject = false;
        } else {
            char[] cArr2 = this.chars;
            int i2 = i + 1;
            cArr2[i] = DinamicTokenizer.TokenCMA;
            if (this.pretty) {
                i += 2;
                cArr2[i2] = '\n';
                int i3 = 0;
                while (i3 < this.indent) {
                    cArr2[i] = '\t';
                    i3++;
                    i++;
                }
            } else {
                i = i2;
            }
        }
        System.arraycopy(cArr, 0, this.chars, i, cArr.length);
        this.off = i + cArr.length;
    }

    public final void ensureCapacity(int i) {
        char[] cArr = this.chars;
        if (i - cArr.length > 0) {
            int length = cArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - this.maxArraySize > 0) {
                throw new OutOfMemoryError();
            }
            this.chars = Arrays.copyOf(cArr, i);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt32(int[] iArr) {
        if (iArr == null) {
            writeNull();
            return;
        }
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int length = (iArr.length * 13) + i + 2;
        if (length >= this.chars.length) {
            ensureCapacity(length);
        }
        char[] cArr = this.chars;
        int i2 = i + 1;
        cArr[i] = '[';
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 != 0) {
                cArr[i2] = DinamicTokenizer.TokenCMA;
                i2++;
            }
            if (z) {
                cArr[i2] = this.quote;
                i2++;
            }
            int iWriteInt32 = IOUtils.writeInt32(cArr, i2, iArr[i3]);
            if (z) {
                i2 = iWriteInt32 + 1;
                cArr[iWriteInt32] = this.quote;
            } else {
                i2 = iWriteInt32;
            }
        }
        cArr[i2] = ']';
        this.off = i2 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt8(byte b) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 7;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i] = this.quote;
            i++;
        }
        int iWriteInt32 = IOUtils.writeInt32(cArr, i, b);
        if (z) {
            cArr[iWriteInt32] = this.quote;
            iWriteInt32++;
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt16(short s) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 7;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i] = this.quote;
            i++;
        }
        int iWriteInt32 = IOUtils.writeInt32(cArr, i, s);
        if (z) {
            cArr[iWriteInt32] = this.quote;
            iWriteInt32++;
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt32(int i) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i2 = this.off;
        int i3 = i2 + 13;
        if (i3 >= this.chars.length) {
            ensureCapacity(i3);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i2] = this.quote;
            i2++;
        }
        int iWriteInt32 = IOUtils.writeInt32(cArr, i2, i);
        if (z) {
            cArr[iWriteInt32] = this.quote;
            iWriteInt32++;
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt64(long[] jArr) {
        if (jArr == null) {
            writeNull();
            return;
        }
        long j = this.context.features;
        boolean z = (JSONWriter.Feature.BrowserCompatible.mask & j) != 0;
        boolean z2 = (j & (JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask)) != 0;
        int i = this.off;
        int length = i + 2 + (jArr.length * 23);
        if (length >= this.chars.length) {
            ensureCapacity(length);
        }
        char[] cArr = this.chars;
        int iWriteInt64 = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < jArr.length; i2++) {
            if (i2 != 0) {
                cArr[iWriteInt64] = DinamicTokenizer.TokenCMA;
                iWriteInt64++;
            }
            long j2 = jArr[i2];
            boolean z3 = z2 || (z && j2 <= 9007199254740991L && j2 >= -9007199254740991L);
            if (z3) {
                cArr[iWriteInt64] = this.quote;
                iWriteInt64++;
            }
            iWriteInt64 = IOUtils.writeInt64(cArr, iWriteInt64, j2);
            if (z3) {
                cArr[iWriteInt64] = this.quote;
                iWriteInt64++;
            }
        }
        cArr[iWriteInt64] = ']';
        this.off = iWriteInt64 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt64(long j) {
        int i;
        long j2 = this.context.features;
        boolean z = ((JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask) & j2) != 0 || ((JSONWriter.Feature.BrowserCompatible.mask & j2) != 0 && (j > 9007199254740991L || j < -9007199254740991L));
        int i2 = this.off;
        int i3 = i2 + 23;
        if (i3 >= this.chars.length) {
            ensureCapacity(i3);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i2] = this.quote;
            i2++;
        }
        int iWriteInt64 = IOUtils.writeInt64(cArr, i2, j);
        if (z) {
            i = iWriteInt64 + 1;
            cArr[iWriteInt64] = this.quote;
        } else {
            if ((JSONWriter.Feature.WriteClassName.mask & j2) != 0 && (j2 & JSONWriter.Feature.NotWriteNumberClassName.mask) == 0 && j >= -2147483648L && j <= 2147483647L) {
                i = iWriteInt64 + 1;
                cArr[iWriteInt64] = 'L';
            }
            this.off = iWriteInt64;
        }
        iWriteInt64 = i;
        this.off = iWriteInt64;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeFloat(float f) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 15;
        if (z) {
            i2 = i + 17;
        }
        ensureCapacity(i2);
        char[] cArr = this.chars;
        if (z) {
            cArr[i] = Typography.quote;
            i++;
        }
        int string = i + DoubleToDecimal.toString(f, cArr, i, true);
        if (z) {
            cArr[string] = Typography.quote;
            string++;
        }
        this.off = string;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeFloat(float[] fArr) {
        if (fArr == null) {
            writeArrayNull();
            return;
        }
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int length = (fArr.length * (z ? 16 : 18)) + i + 1;
        if (length >= this.chars.length) {
            ensureCapacity(length);
        }
        char[] cArr = this.chars;
        int string = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (i2 != 0) {
                cArr[string] = DinamicTokenizer.TokenCMA;
                string++;
            }
            if (z) {
                cArr[string] = Typography.quote;
                string++;
            }
            string += DoubleToDecimal.toString(fArr[i2], cArr, string, true);
            if (z) {
                cArr[string] = Typography.quote;
                string++;
            }
        }
        cArr[string] = ']';
        this.off = string + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDouble(double d) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 24;
        if (z) {
            i2 = i + 26;
        }
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        if (z) {
            cArr[i] = Typography.quote;
            i++;
        }
        int string = i + DoubleToDecimal.toString(d, cArr, i, true);
        if (z) {
            cArr[string] = Typography.quote;
            string++;
        }
        this.off = string;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDouble(double[] dArr) {
        if (dArr == null) {
            writeNull();
            return;
        }
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int length = (dArr.length * 27) + i + 1;
        if (length >= this.chars.length) {
            ensureCapacity(length);
        }
        char[] cArr = this.chars;
        int string = i + 1;
        cArr[i] = '[';
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (i2 != 0) {
                cArr[string] = DinamicTokenizer.TokenCMA;
                string++;
            }
            if (z) {
                cArr[string] = Typography.quote;
                string++;
            }
            string += DoubleToDecimal.toString(dArr[i2], cArr, string, true);
            if (z) {
                cArr[string] = Typography.quote;
                string++;
            }
        }
        cArr[string] = ']';
        this.off = string + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime14(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.off;
        int i8 = i7 + 16;
        if (i8 >= this.chars.length) {
            ensureCapacity(i8);
        }
        char[] cArr = this.chars;
        char c = this.quote;
        cArr[i7] = c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i9 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i10 = iArr[i - (i9 * 1000)];
        cArr[i7 + 1] = (char) ((byte) (i9 + 48));
        cArr[i7 + 2] = (char) ((byte) (i10 >> 16));
        cArr[i7 + 3] = (char) ((byte) (i10 >> 8));
        cArr[i7 + 4] = (char) ((byte) i10);
        int i11 = iArr[i2];
        cArr[i7 + 5] = (char) ((byte) (i11 >> 8));
        cArr[i7 + 6] = (char) ((byte) i11);
        int i12 = iArr[i3];
        cArr[i7 + 7] = (char) ((byte) (i12 >> 8));
        cArr[i7 + 8] = (char) ((byte) i12);
        int i13 = iArr[i4];
        cArr[i7 + 9] = (char) ((byte) (i13 >> 8));
        cArr[i7 + 10] = (char) ((byte) i13);
        int i14 = iArr[i5];
        cArr[i7 + 11] = (char) ((byte) (i14 >> 8));
        cArr[i7 + 12] = (char) ((byte) i14);
        int i15 = iArr[i6];
        cArr[i7 + 13] = (char) ((byte) (i15 >> 8));
        cArr[i7 + 14] = (char) ((byte) i15);
        cArr[i7 + 15] = c;
        this.off = i8;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime19(int i, int i2, int i3, int i4, int i5, int i6) {
        ensureCapacity(this.off + 21);
        char[] cArr = this.chars;
        int i7 = this.off;
        char c = this.quote;
        cArr[i7] = c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i8 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i9 = iArr[i - (i8 * 1000)];
        cArr[i7 + 1] = (char) ((byte) (i8 + 48));
        cArr[i7 + 2] = (char) ((byte) (i9 >> 16));
        cArr[i7 + 3] = (char) ((byte) (i9 >> 8));
        cArr[i7 + 4] = (char) ((byte) i9);
        cArr[i7 + 5] = '-';
        int i10 = iArr[i2];
        cArr[i7 + 6] = (char) ((byte) (i10 >> 8));
        cArr[i7 + 7] = (char) ((byte) i10);
        cArr[i7 + 8] = '-';
        int i11 = iArr[i3];
        cArr[i7 + 9] = (char) ((byte) (i11 >> 8));
        cArr[i7 + 10] = (char) ((byte) i11);
        cArr[i7 + 11] = ' ';
        int i12 = iArr[i4];
        cArr[i7 + 12] = (char) ((byte) (i12 >> 8));
        cArr[i7 + 13] = (char) ((byte) i12);
        cArr[i7 + 14] = ':';
        int i13 = iArr[i5];
        cArr[i7 + 15] = (char) ((byte) (i13 >> 8));
        cArr[i7 + 16] = (char) ((byte) i13);
        cArr[i7 + 17] = ':';
        int i14 = iArr[i6];
        cArr[i7 + 18] = (char) ((byte) (i14 >> 8));
        cArr[i7 + 19] = (char) ((byte) i14);
        cArr[i7 + 20] = (char) ((byte) c);
        this.off = i7 + 21;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeLocalDateTime(LocalDateTime localDateTime) {
        int i = this.off;
        int i2 = i + 38;
        if (i2 >= this.chars.length) {
            ensureCapacity(i2);
        }
        char[] cArr = this.chars;
        int i3 = i + 1;
        cArr[i] = this.quote;
        LocalDate localDate = localDateTime.date;
        int iWriteLocalDate = IOUtils.writeLocalDate(cArr, i3, localDate.year, localDate.monthValue, localDate.dayOfMonth);
        cArr[iWriteLocalDate] = ' ';
        int iWriteLocalTime = IOUtils.writeLocalTime(cArr, iWriteLocalDate + 1, localDateTime.time);
        cArr[iWriteLocalTime] = this.quote;
        this.off = iWriteLocalTime + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTimeISO8601(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9 = z ? i8 == 0 ? 1 : 6 : 0;
        int i10 = this.off;
        int i11 = i10 + 25 + i9;
        if (i10 + i11 >= this.chars.length) {
            ensureCapacity(i11);
        }
        char[] cArr = this.chars;
        cArr[i10] = this.quote;
        int iWriteInt32 = IOUtils.writeInt32(cArr, i10 + 1, i);
        cArr[iWriteInt32] = '-';
        int[] iArr = IOUtils.DIGITS_K;
        int i12 = iArr[i2];
        cArr[iWriteInt32 + 1] = (char) ((byte) (i12 >> 8));
        cArr[iWriteInt32 + 2] = (char) ((byte) i12);
        cArr[iWriteInt32 + 3] = '-';
        int i13 = iArr[i3];
        cArr[iWriteInt32 + 4] = (char) ((byte) (i13 >> 8));
        cArr[iWriteInt32 + 5] = (char) ((byte) i13);
        cArr[iWriteInt32 + 6] = (char) ((byte) (z ? 84 : 32));
        int i14 = iArr[i4];
        cArr[iWriteInt32 + 7] = (char) ((byte) (i14 >> 8));
        cArr[iWriteInt32 + 8] = (char) ((byte) i14);
        cArr[iWriteInt32 + 9] = ':';
        int i15 = iArr[i5];
        cArr[iWriteInt32 + 10] = (char) ((byte) (i15 >> 8));
        cArr[iWriteInt32 + 11] = (char) ((byte) i15);
        cArr[iWriteInt32 + 12] = ':';
        int i16 = iArr[i6];
        cArr[iWriteInt32 + 13] = (char) ((byte) (i16 >> 8));
        cArr[iWriteInt32 + 14] = (char) ((byte) i16);
        int i17 = iWriteInt32 + 15;
        if (i7 > 0) {
            int i18 = iWriteInt32 + 16;
            cArr[i17] = '.';
            int i19 = i7 / 10;
            int i20 = i19 / 10;
            if (i7 - (i19 * 10) != 0) {
                int i21 = iArr[i7];
                cArr[i18] = (char) ((byte) (i21 >> 16));
                cArr[iWriteInt32 + 17] = (char) ((byte) (i21 >> 8));
                cArr[iWriteInt32 + 18] = (char) ((byte) i21);
                i17 = iWriteInt32 + 19;
            } else if (i19 - (i20 * 10) != 0) {
                int i22 = iArr[i19];
                cArr[i18] = (char) ((byte) (i22 >> 8));
                cArr[iWriteInt32 + 17] = (char) ((byte) i22);
                i17 = iWriteInt32 + 18;
            } else {
                i17 = iWriteInt32 + 17;
                cArr[i18] = (char) ((byte) (i20 + 48));
            }
        }
        if (z) {
            int i23 = i8 / 3600;
            if (i8 == 0) {
                cArr[i17] = 'Z';
                i17++;
            } else {
                int iAbs = Math.abs(i23);
                cArr[i17] = i23 >= 0 ? '+' : '-';
                int i24 = iArr[iAbs];
                cArr[i17 + 1] = (char) ((byte) (i24 >> 8));
                cArr[i17 + 2] = (char) ((byte) i24);
                cArr[i17 + 3] = ':';
                int i25 = (i8 - (i23 * 3600)) / 60;
                if (i25 < 0) {
                    i25 = -i25;
                }
                int i26 = iArr[i25];
                cArr[i17 + 4] = (char) ((byte) (i26 >> 8));
                cArr[i17 + 5] = (char) ((byte) i26);
                i17 += 6;
            }
        }
        cArr[i17] = this.quote;
        this.off = i17 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD8(int i, int i2, int i3) {
        int i4 = this.off;
        int i5 = i4 + 10;
        if (i5 >= this.chars.length) {
            ensureCapacity(i5);
        }
        char[] cArr = this.chars;
        char c = this.quote;
        cArr[i4] = c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i6 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i7 = iArr[i - (i6 * 1000)];
        cArr[i4 + 1] = (char) ((byte) (i6 + 48));
        cArr[i4 + 2] = (char) ((byte) (i7 >> 16));
        cArr[i4 + 3] = (char) ((byte) (i7 >> 8));
        cArr[i4 + 4] = (char) ((byte) i7);
        int i8 = iArr[i2];
        cArr[i4 + 5] = (char) ((byte) (i8 >> 8));
        cArr[i4 + 6] = (char) ((byte) i8);
        int i9 = iArr[i3];
        cArr[i4 + 7] = (char) ((byte) (i9 >> 8));
        cArr[i4 + 8] = (char) ((byte) i9);
        cArr[i4 + 9] = c;
        this.off = i5;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD10(int i, int i2, int i3) {
        int i4 = this.off;
        int i5 = i4 + 13;
        if (i5 >= this.chars.length) {
            ensureCapacity(i5);
        }
        char[] cArr = this.chars;
        cArr[i4] = this.quote;
        int iWriteLocalDate = IOUtils.writeLocalDate(cArr, i4 + 1, i, i2, i3);
        cArr[iWriteLocalDate] = this.quote;
        this.off = iWriteLocalDate + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    public String toString() {
        return new String(this.chars, 0, this.off);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public byte[] getBytes() {
        int i = 0;
        while (true) {
            int i2 = this.off;
            if (i < i2) {
                char[] cArr = this.chars;
                if (cArr[i] >= 128) {
                    byte[] bArr = new byte[i2 * 3];
                    return Arrays.copyOf(bArr, IOUtils.encodeUTF8(cArr, 0, i2, bArr, 0));
                }
                i++;
            } else {
                byte[] bArr2 = new byte[i2];
                for (int i3 = 0; i3 < this.off; i3++) {
                    bArr2[i3] = (byte) this.chars[i3];
                }
                return bArr2;
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write(JSONObject jSONObject) {
        if (jSONObject == null) {
            writeNull();
            return;
        }
        long j = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.Context context = this.context;
        if ((j & context.features) != 0) {
            context.getObjectWriter(jSONObject.getClass()).write(this, jSONObject, null, null, 0L);
            return;
        }
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        char[] cArr = this.chars;
        int i2 = this.off;
        this.off = i2 + 1;
        cArr[i2] = DinamicTokenizer.TokenLBR;
        boolean z = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value != null || (this.context.features & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                if (!z) {
                    int i3 = this.off;
                    if (i3 == this.chars.length) {
                        ensureCapacity(i3 + 1);
                    }
                    char[] cArr2 = this.chars;
                    int i4 = this.off;
                    this.off = i4 + 1;
                    cArr2[i4] = DinamicTokenizer.TokenCMA;
                }
                String key = entry.getKey();
                if (key instanceof String) {
                    writeString(key);
                } else {
                    writeAny(key);
                }
                int i5 = this.off;
                if (i5 == this.chars.length) {
                    ensureCapacity(i5 + 1);
                }
                char[] cArr3 = this.chars;
                int i6 = this.off;
                this.off = i6 + 1;
                cArr3[i6] = ':';
                if (value == null) {
                    writeNull();
                } else {
                    Class<?> cls = value.getClass();
                    if (cls == String.class) {
                        writeString((String) value);
                    } else if (cls == Integer.class) {
                        writeInt32(((Integer) value).intValue());
                    } else if (cls == Long.class) {
                        writeInt64(((Long) value).longValue());
                    } else if (cls == Boolean.class) {
                        writeBool(((Boolean) value).booleanValue());
                    } else if (cls == BigDecimal.class) {
                        writeDecimal((BigDecimal) value, 0L, null);
                    } else if (cls == JSONArray.class) {
                        write((JSONArray) value);
                    } else if (cls == JSONObject.class) {
                        write((JSONObject) value);
                    } else {
                        this.context.getObjectWriter(cls, cls).write(this, value, null, null, 0L);
                    }
                }
                z = false;
            }
        }
        int i7 = this.off;
        if (i7 == this.chars.length) {
            ensureCapacity(i7 + 1);
        }
        char[] cArr4 = this.chars;
        int i8 = this.off;
        this.off = i8 + 1;
        cArr4[i8] = DinamicTokenizer.TokenRBR;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write(List list) {
        if (list == null) {
            writeArrayNull();
            return;
        }
        long j = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.Context context = this.context;
        if ((j & context.features) != 0) {
            context.getObjectWriter(list.getClass()).write(this, list, null, null, 0L);
            return;
        }
        int i = this.off;
        if (i == this.chars.length) {
            ensureCapacity(i + 1);
        }
        char[] cArr = this.chars;
        int i2 = this.off;
        this.off = i2 + 1;
        cArr[i2] = '[';
        int size = list.size();
        boolean z = true;
        int i3 = 0;
        while (i3 < size) {
            if (!z) {
                int i4 = this.off;
                if (i4 == this.chars.length) {
                    ensureCapacity(i4 + 1);
                }
                char[] cArr2 = this.chars;
                int i5 = this.off;
                this.off = i5 + 1;
                cArr2[i5] = DinamicTokenizer.TokenCMA;
            }
            Object obj = list.get(i3);
            if (obj == null) {
                writeNull();
            } else {
                Class<?> cls = obj.getClass();
                if (cls == String.class) {
                    writeString((String) obj);
                } else if (cls == Integer.class) {
                    writeInt32(((Integer) obj).intValue());
                } else if (cls == Long.class) {
                    writeInt64(((Long) obj).longValue());
                } else if (cls == Boolean.class) {
                    writeBool(((Boolean) obj).booleanValue());
                } else if (cls == BigDecimal.class) {
                    writeDecimal((BigDecimal) obj, 0L, null);
                } else if (cls == JSONArray.class) {
                    write((JSONArray) obj);
                } else if (cls == JSONObject.class) {
                    write((JSONObject) obj);
                } else {
                    this.context.getObjectWriter(cls, cls).write(this, obj, null, null, 0L);
                }
            }
            i3++;
            z = false;
        }
        int i6 = this.off;
        if (i6 == this.chars.length) {
            ensureCapacity(i6 + 1);
        }
        char[] cArr3 = this.chars;
        int i7 = this.off;
        this.off = i7 + 1;
        cArr3[i7] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2) {
        if (cArr == null) {
            writeStringNull();
            return;
        }
        boolean z = (this.context.features & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int i3 = i;
        while (true) {
            if (i3 < i2) {
                char c = cArr[i3];
                if (c == '\\' || c == this.quote || c < ' ') {
                    break;
                } else {
                    i3++;
                }
            } else if (!z) {
                int i4 = this.off + i2 + 2;
                if (i4 >= this.chars.length) {
                    ensureCapacity(i4);
                }
                char[] cArr2 = this.chars;
                int i5 = this.off;
                int i6 = i5 + 1;
                this.off = i6;
                cArr2[i5] = this.quote;
                System.arraycopy(cArr, i, cArr2, i6, i2);
                int i7 = this.off + i2;
                char[] cArr3 = this.chars;
                this.off = i7 + 1;
                cArr3[i7] = this.quote;
                return;
            }
        }
        writeStringEscape(new String(cArr, i, i2));
    }
}
