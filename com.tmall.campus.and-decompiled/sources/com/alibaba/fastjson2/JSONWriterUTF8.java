package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.util.DoubleToDecimal;
import com.alibaba.fastjson2.util.IOUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONWriterUTF8 extends JSONWriter {
    public static final byte[] REF_PREF = "{\"$ref\":".getBytes(StandardCharsets.ISO_8859_1);
    public byte[] bytes;
    public final JSONFactory.CacheItem cacheItem;

    public JSONWriterUTF8(JSONWriter.Context context) {
        super(context, null, false, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        JSONFactory.CacheItem cacheItem = JSONFactory.CACHE_ITEMS[iIdentityHashCode & (r0.length - 1)];
        this.cacheItem = cacheItem;
        byte[] andSet = JSONFactory.BYTES_UPDATER.getAndSet(cacheItem, null);
        this.bytes = andSet == null ? new byte[8192] : andSet;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeReference(String str) {
        this.lastReference = str;
        writeRaw(REF_PREF);
        writeString(str);
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        this.bytes[i] = 125;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBase64(byte[] bArr) {
        int i = this.off;
        ensureCapacity(((((bArr.length - 1) / 3) + 1) << 2) + i + 2);
        byte[] bArr2 = this.bytes;
        int i2 = i + 1;
        bArr2[i] = (byte) this.quote;
        int length = (bArr.length / 3) * 3;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 2;
            int i5 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16);
            i3 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            char[] cArr = JSONFactory.f4402CA;
            bArr2[i2] = (byte) cArr[(i6 >>> 18) & 63];
            bArr2[i2 + 1] = (byte) cArr[(i6 >>> 12) & 63];
            bArr2[i2 + 2] = (byte) cArr[(i6 >>> 6) & 63];
            bArr2[i2 + 3] = (byte) cArr[i6 & 63];
            i2 += 4;
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i7 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            char[] cArr2 = JSONFactory.f4402CA;
            bArr2[i2] = (byte) cArr2[i7 >> 12];
            bArr2[i2 + 1] = (byte) cArr2[(i7 >>> 6) & 63];
            bArr2[i2 + 2] = length2 == 2 ? (byte) cArr2[i7 & 63] : (byte) 61;
            bArr2[i2 + 3] = Base64.padSymbol;
            i2 += 4;
        }
        bArr2[i2] = (byte) this.quote;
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
        byte[] bArr2 = this.bytes;
        bArr2[i] = 120;
        bArr2[i + 1] = 39;
        int i2 = i + 2;
        for (byte b : bArr) {
            int i3 = (b & 255) >> 4;
            int i4 = b & 15;
            int i5 = 55;
            bArr2[i2] = (byte) (i3 + (i3 < 10 ? 48 : 55));
            int i6 = i2 + 1;
            if (i4 < 10) {
                i5 = 48;
            }
            bArr2[i6] = (byte) (i4 + i5);
            i2 += 2;
        }
        bArr2[i2] = 39;
        this.off = i2 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr = this.bytes;
        if (bArr.length > 1048576) {
            return;
        }
        JSONFactory.BYTES_UPDATER.lazySet(this.cacheItem, bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public byte[] getBytes() {
        return Arrays.copyOf(this.bytes, this.off);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public final void write0(char c) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        this.bytes[i] = (byte) c;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeColon() {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        this.bytes[i] = 58;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startObject() {
        this.level++;
        this.startObject = true;
        int i = this.off;
        int i2 = (this.pretty ? this.indent + 3 : 1) + i;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        int i3 = i + 1;
        bArr[i] = 123;
        if (this.pretty) {
            this.indent++;
            int i4 = i + 2;
            bArr[i3] = 10;
            int i5 = 0;
            while (true) {
                i3 = i4;
                if (i5 >= this.indent) {
                    break;
                }
                i4 = i3 + 1;
                bArr[i3] = 9;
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
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (this.pretty) {
            this.indent--;
            bArr[i] = 10;
            i++;
            int i3 = 0;
            while (i3 < this.indent) {
                bArr[i] = 9;
                i3++;
                i++;
            }
        }
        bArr[i] = 125;
        this.off = i + 1;
        this.startObject = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeComma() {
        int i = 0;
        this.startObject = false;
        int i2 = this.off;
        int i3 = (this.pretty ? this.indent + 3 : 1) + i2;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        byte[] bArr = this.bytes;
        int i4 = i2 + 1;
        bArr[i2] = 44;
        if (this.pretty) {
            int i5 = i2 + 2;
            bArr[i4] = 10;
            while (true) {
                i4 = i5;
                if (i >= this.indent) {
                    break;
                }
                i5 = i4 + 1;
                bArr[i4] = 9;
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
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        int i3 = i + 1;
        bArr[i] = 91;
        if (this.pretty) {
            this.indent++;
            int i4 = i + 2;
            bArr[i3] = 10;
            int i5 = 0;
            while (true) {
                i3 = i4;
                if (i5 >= this.indent) {
                    break;
                }
                i4 = i3 + 1;
                bArr[i3] = 9;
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
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (this.pretty) {
            this.indent--;
            bArr[i] = 10;
            i++;
            int i3 = 0;
            while (i3 < this.indent) {
                bArr[i] = 9;
                i3++;
                i++;
            }
        }
        bArr[i] = 93;
        this.off = i + 1;
        this.startObject = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(String str) {
        char c;
        if (str == null) {
            writeStringNull();
            return;
        }
        char[] charArray = str.toCharArray();
        long j = this.context.features;
        boolean z = (JSONWriter.Feature.BrowserSecure.mask & j) != 0;
        boolean z2 = (j & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int i = this.off;
        int length = (charArray.length * 3) + i + 2;
        if (z2 || z) {
            length += charArray.length * 3;
        }
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        bArr[i] = (byte) this.quote;
        int i2 = 0;
        int i3 = i + 1;
        while (i2 < charArray.length && (c = charArray[i2]) != this.quote && c != '\\' && c >= ' ' && c <= 127 && (!z || (c != '<' && c != '>' && c != '(' && c != ')'))) {
            bArr[i3] = (byte) c;
            i2++;
            i3++;
        }
        if (i2 == charArray.length) {
            bArr[i3] = (byte) this.quote;
            this.off = i3 + 1;
            return;
        }
        this.off = i3;
        if (i2 < charArray.length) {
            writeStringEscapedRest(charArray, charArray.length, z, z2, i2);
        }
        byte[] bArr2 = this.bytes;
        int i4 = this.off;
        this.off = i4 + 1;
        bArr2[i4] = (byte) this.quote;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2) {
        if (cArr == null) {
            if (isEnabled(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                writeString("");
                return;
            } else {
                writeNull();
                return;
            }
        }
        int i3 = i + i2;
        long j = this.context.features;
        boolean z = (JSONWriter.Feature.BrowserSecure.mask & j) != 0;
        boolean z2 = (j & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int i4 = this.off;
        int i5 = i2 * 3;
        int i6 = i4 + i5 + 2;
        if (z2 || z) {
            i6 += i5;
        }
        if (i6 >= this.bytes.length) {
            ensureCapacity(i6);
        }
        byte[] bArr = this.bytes;
        int i7 = i4 + 1;
        bArr[i4] = (byte) this.quote;
        int i8 = i;
        while (i8 < i3) {
            char c = cArr[i8];
            if (c == this.quote || c == '\\' || c < ' ' || c > 127 || (z && (c == '<' || c == '>' || c == '(' || c == ')'))) {
                break;
            }
            bArr[i7] = (byte) c;
            i8++;
            i7++;
        }
        this.off = i7;
        int i9 = i7 + ((i3 - i8) * 6) + 2;
        if (i9 >= this.bytes.length) {
            ensureCapacity(i9);
        }
        if (i8 < i3) {
            writeStringEscapedRest(cArr, i3, z, z2, i8);
        }
        byte[] bArr2 = this.bytes;
        int i10 = this.off;
        this.off = i10 + 1;
        bArr2[i10] = (byte) this.quote;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0037. Please report as an issue. */
    public final void writeStringEscapedRest(char[] cArr, int i, boolean z, boolean z2, int i2) {
        int i3;
        int i4;
        int i5;
        int length = this.off + ((cArr.length - i2) * 6) + 2;
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int i6 = this.off;
        while (i2 < i) {
            char c = cArr[i2];
            if (c <= 127) {
                if (c != '(' && c != ')' && c != '<' && c != '>') {
                    if (c == '\\') {
                        bArr[i6] = 92;
                        bArr[i6 + 1] = 92;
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
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = 48;
                                bArr[i6 + 3] = 48;
                                bArr[i6 + 4] = 48;
                                bArr[i6 + 5] = (byte) (c + '0');
                                i6 += 6;
                                break;
                            case '\b':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 98;
                                break;
                            case '\t':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 116;
                                break;
                            case '\n':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 110;
                                break;
                            case 11:
                            case 14:
                            case 15:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = 48;
                                bArr[i6 + 3] = 48;
                                bArr[i6 + 4] = 48;
                                bArr[i6 + 5] = (byte) (c + 'W');
                                i6 += 6;
                                break;
                            case '\f':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 102;
                                break;
                            case '\r':
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 114;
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
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = 48;
                                bArr[i6 + 3] = 48;
                                bArr[i6 + 4] = DXNanoExpressionOPCode.OP_LOAD;
                                bArr[i6 + 5] = (byte) (c + ' ');
                                i6 += 6;
                                break;
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                                bArr[i6] = 92;
                                bArr[i6 + 1] = 117;
                                bArr[i6 + 2] = 48;
                                bArr[i6 + 3] = 48;
                                bArr[i6 + 4] = DXNanoExpressionOPCode.OP_LOAD;
                                bArr[i6 + 5] = (byte) (c + 'G');
                                i6 += 6;
                                break;
                            default:
                                char c2 = this.quote;
                                if (c == c2) {
                                    bArr[i6] = 92;
                                    bArr[i6 + 1] = (byte) c2;
                                } else {
                                    i5 = i6 + 1;
                                    bArr[i6] = (byte) c;
                                    i6 = i5;
                                }
                                break;
                        }
                    }
                    i6 += 2;
                } else if (z) {
                    bArr[i6] = 92;
                    bArr[i6 + 1] = 117;
                    bArr[i6 + 2] = 48;
                    bArr[i6 + 3] = 48;
                    char[] cArr2 = JSONWriter.DIGITS;
                    bArr[i6 + 4] = (byte) cArr2[(c >>> 4) & 15];
                    bArr[i6 + 5] = (byte) cArr2[c & 15];
                    i6 += 6;
                } else {
                    i5 = i6 + 1;
                    bArr[i6] = (byte) c;
                    i6 = i5;
                }
            } else if (z2) {
                bArr[i6] = 92;
                bArr[i6 + 1] = 117;
                char[] cArr3 = JSONWriter.DIGITS;
                bArr[i6 + 2] = (byte) cArr3[(c >>> '\f') & 15];
                bArr[i6 + 3] = (byte) cArr3[(c >>> '\b') & 15];
                bArr[i6 + 4] = (byte) cArr3[(c >>> 4) & 15];
                bArr[i6 + 5] = (byte) cArr3[c & 15];
                i6 += 6;
            } else if (c >= 55296 && c < 57344) {
                if (c < 56320) {
                    if (cArr.length - i2 < 2) {
                        i4 = -1;
                    } else {
                        char c3 = cArr[i2 + 1];
                        if (c3 < 56320 || c3 >= 57344) {
                            i3 = i6 + 1;
                            bArr[i6] = InterfaceC5106c.f17082c;
                        } else {
                            i4 = ((c << '\n') + c3) - 56613888;
                        }
                    }
                    if (i4 < 0) {
                        i3 = i6 + 1;
                        bArr[i6] = InterfaceC5106c.f17082c;
                    } else {
                        bArr[i6] = (byte) ((i4 >> 18) | 240);
                        bArr[i6 + 1] = (byte) (((i4 >> 12) & 63) | 128);
                        bArr[i6 + 2] = (byte) ((63 & (i4 >> 6)) | 128);
                        bArr[i6 + 3] = (byte) ((i4 & 63) | 128);
                        i3 = i6 + 4;
                        i2++;
                    }
                } else {
                    i3 = i6 + 1;
                    bArr[i6] = InterfaceC5106c.f17082c;
                }
                i6 = i3;
            } else if (c > 2047) {
                bArr[i6] = (byte) (((c >> '\f') & 15) | 224);
                bArr[i6 + 1] = (byte) ((63 & (c >> 6)) | 128);
                bArr[i6 + 2] = (byte) ((c & '?') | 128);
                i6 += 3;
            } else {
                bArr[i6] = (byte) (((c >> 6) & 31) | 192);
                bArr[i6 + 1] = (byte) ((c & '?') | 128);
                i6 += 2;
            }
            i2++;
        }
        this.off = i6;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2, boolean z) {
        int i3;
        int i4;
        char c;
        boolean z2 = (this.context.features & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = this.off + (cArr.length * 3) + 2;
        if (z2) {
            length += i2 * 3;
        }
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int i5 = this.off;
        if (z) {
            bArr[i5] = (byte) this.quote;
            i5++;
        }
        int i6 = i + i2;
        int i7 = i5;
        int i8 = i;
        while (i8 < i6 && (c = cArr[i8]) != this.quote && c != '\\' && c >= ' ' && c <= 127) {
            bArr[i7] = (byte) c;
            i8++;
            i7++;
        }
        if (i8 == i6) {
            if (z) {
                bArr[i7] = (byte) this.quote;
                i7++;
            }
            this.off = i7;
            return;
        }
        while (i8 < i2) {
            char c2 = cArr[i8];
            if (c2 <= 127) {
                if (c2 == '\\') {
                    bArr[i7] = 92;
                    bArr[i7 + 1] = 92;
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
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = 48;
                            bArr[i7 + 3] = 48;
                            bArr[i7 + 4] = 48;
                            bArr[i7 + 5] = (byte) (c2 + '0');
                            i7 += 6;
                            break;
                        case '\b':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 98;
                            break;
                        case '\t':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 116;
                            break;
                        case '\n':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 110;
                            break;
                        case 11:
                        case 14:
                        case 15:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = 48;
                            bArr[i7 + 3] = 48;
                            bArr[i7 + 4] = 48;
                            bArr[i7 + 5] = (byte) (c2 + 'W');
                            i7 += 6;
                            break;
                        case '\f':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 102;
                            break;
                        case '\r':
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 114;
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
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = 48;
                            bArr[i7 + 3] = 48;
                            bArr[i7 + 4] = DXNanoExpressionOPCode.OP_LOAD;
                            bArr[i7 + 5] = (byte) (c2 + ' ');
                            i7 += 6;
                            break;
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            bArr[i7] = 92;
                            bArr[i7 + 1] = 117;
                            bArr[i7 + 2] = 48;
                            bArr[i7 + 3] = 48;
                            bArr[i7 + 4] = DXNanoExpressionOPCode.OP_LOAD;
                            bArr[i7 + 5] = (byte) (c2 + 'G');
                            i7 += 6;
                            break;
                        default:
                            char c3 = this.quote;
                            if (c2 == c3) {
                                bArr[i7] = 92;
                                bArr[i7 + 1] = (byte) c3;
                            } else {
                                bArr[i7] = (byte) c2;
                                i7++;
                            }
                            break;
                    }
                }
                i7 += 2;
            } else if (z2) {
                bArr[i7] = 92;
                bArr[i7 + 1] = 117;
                char[] cArr2 = JSONWriter.DIGITS;
                bArr[i7 + 2] = (byte) cArr2[(c2 >>> '\f') & 15];
                bArr[i7 + 3] = (byte) cArr2[(c2 >>> '\b') & 15];
                bArr[i7 + 4] = (byte) cArr2[(c2 >>> 4) & 15];
                bArr[i7 + 5] = (byte) cArr2[c2 & 15];
                i7 += 6;
            } else if (c2 >= 55296 && c2 < 57344) {
                if (c2 < 56320) {
                    if (cArr.length - i8 < 2) {
                        i4 = -1;
                    } else {
                        char c4 = cArr[i8 + 1];
                        if (c4 < 56320 || c4 >= 57344) {
                            i3 = i7 + 1;
                            bArr[i7] = InterfaceC5106c.f17082c;
                        } else {
                            i4 = ((c2 << '\n') + c4) - 56613888;
                        }
                    }
                    if (i4 < 0) {
                        i3 = i7 + 1;
                        bArr[i7] = InterfaceC5106c.f17082c;
                    } else {
                        bArr[i7] = (byte) ((i4 >> 18) | 240);
                        bArr[i7 + 1] = (byte) (((i4 >> 12) & 63) | 128);
                        bArr[i7 + 2] = (byte) ((63 & (i4 >> 6)) | 128);
                        bArr[i7 + 3] = (byte) ((i4 & 63) | 128);
                        i3 = i7 + 4;
                        i8++;
                    }
                } else {
                    i3 = i7 + 1;
                    bArr[i7] = InterfaceC5106c.f17082c;
                }
                i7 = i3;
            } else if (c2 > 2047) {
                bArr[i7] = (byte) (((c2 >> '\f') & 15) | 224);
                bArr[i7 + 1] = (byte) ((63 & (c2 >> 6)) | 128);
                bArr[i7 + 2] = (byte) ((c2 & '?') | 128);
                i7 += 3;
            } else {
                bArr[i7] = (byte) (((c2 >> 6) & 31) | 192);
                bArr[i7 + 1] = (byte) ((c2 & '?') | 128);
                i7 += 2;
            }
            i8++;
        }
        if (z) {
            bArr[i7] = (byte) this.quote;
            i7++;
        }
        this.off = i7;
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
    public void writeChar(char c) {
        int i;
        int i2 = this.off;
        int i3 = i2 + 8;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        byte[] bArr = this.bytes;
        int i4 = i2 + 1;
        char c2 = this.quote;
        bArr[i2] = (byte) c2;
        if (c <= 127) {
            if (c == '\\') {
                bArr[i4] = 92;
                bArr[i2 + 2] = 92;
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
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = 48;
                        bArr[i2 + 4] = 48;
                        bArr[i2 + 5] = 48;
                        bArr[i2 + 6] = (byte) (c + '0');
                        i = i2 + 7;
                        break;
                    case '\b':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 98;
                        break;
                    case '\t':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 116;
                        break;
                    case '\n':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = 48;
                        bArr[i2 + 4] = 48;
                        bArr[i2 + 5] = 48;
                        bArr[i2 + 6] = (byte) (c + 'W');
                        i = i2 + 7;
                        break;
                    case '\f':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 102;
                        break;
                    case '\r':
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 114;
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
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = 48;
                        bArr[i2 + 4] = 48;
                        bArr[i2 + 5] = DXNanoExpressionOPCode.OP_LOAD;
                        bArr[i2 + 6] = (byte) (c + ' ');
                        i = i2 + 7;
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        bArr[i4] = 92;
                        bArr[i2 + 2] = 117;
                        bArr[i2 + 3] = 48;
                        bArr[i2 + 4] = 48;
                        bArr[i2 + 5] = DXNanoExpressionOPCode.OP_LOAD;
                        bArr[i2 + 6] = (byte) (c + 'G');
                        i = i2 + 7;
                        break;
                    default:
                        if (c == c2) {
                            bArr[i4] = 92;
                            bArr[i2 + 2] = (byte) c2;
                        } else {
                            i = i2 + 2;
                            bArr[i4] = (byte) c;
                        }
                        break;
                }
            }
            i = i2 + 3;
        } else {
            if (c >= 55296 && c < 57344) {
                throw new JSONException("illegal char " + c);
            }
            if (c > 2047) {
                bArr[i4] = (byte) (((c >> '\f') & 15) | 224);
                bArr[i2 + 2] = (byte) (((c >> 6) & 63) | 128);
                bArr[i2 + 3] = (byte) ((c & '?') | 128);
                i = i2 + 4;
            } else {
                bArr[i4] = (byte) (((c >> 6) & 31) | 192);
                bArr[i2 + 2] = (byte) ((c & '?') | 128);
                i = i2 + 3;
            }
        }
        bArr[i] = (byte) c2;
        this.off = i + 1;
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
        if (i >= this.bytes.length) {
            ensureCapacity(i);
        }
        char[] cArr = JSONFactory.UUID_LOOKUP;
        byte[] bArr = this.bytes;
        int i2 = this.off;
        bArr[i2] = 34;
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
        bArr[i2 + 1] = (byte) (c >> '\b');
        bArr[i2 + 2] = (byte) c;
        bArr[i2 + 3] = (byte) (c2 >> '\b');
        bArr[i2 + 4] = (byte) c2;
        bArr[i2 + 5] = (byte) (c3 >> '\b');
        bArr[i2 + 6] = (byte) c3;
        bArr[i2 + 7] = (byte) (c4 >> '\b');
        bArr[i2 + 8] = (byte) c4;
        bArr[i2 + 9] = 45;
        bArr[i2 + 10] = (byte) (c5 >> '\b');
        bArr[i2 + 11] = (byte) c5;
        bArr[i2 + 12] = (byte) (c6 >> '\b');
        bArr[i2 + 13] = (byte) c6;
        bArr[i2 + 14] = 45;
        bArr[i2 + 15] = (byte) (c7 >> '\b');
        bArr[i2 + 16] = (byte) c7;
        bArr[i2 + 17] = (byte) (c8 >> '\b');
        bArr[i2 + 18] = (byte) c8;
        bArr[i2 + 19] = 45;
        bArr[i2 + 20] = (byte) (c9 >> '\b');
        bArr[i2 + 21] = (byte) c9;
        bArr[i2 + 22] = (byte) (c10 >> '\b');
        bArr[i2 + 23] = (byte) c10;
        bArr[i2 + 24] = 45;
        bArr[i2 + 25] = (byte) (c11 >> '\b');
        bArr[i2 + 26] = (byte) c11;
        bArr[i2 + 27] = (byte) (c12 >> '\b');
        bArr[i2 + 28] = (byte) c12;
        bArr[i2 + 29] = (byte) (c13 >> '\b');
        bArr[i2 + 30] = (byte) c13;
        bArr[i2 + 31] = (byte) (c14 >> '\b');
        bArr[i2 + 32] = (byte) c14;
        bArr[i2 + 33] = (byte) (c15 >> '\b');
        bArr[i2 + 34] = (byte) c15;
        bArr[i2 + 35] = (byte) (c16 >> '\b');
        bArr[i2 + 36] = (byte) c16;
        bArr[i2 + 37] = 34;
        this.off = i2 + 38;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(String str) {
        int i;
        int i2;
        char[] charArray = str.toCharArray();
        int i3 = this.off;
        int length = (charArray.length * 3) + i3;
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        for (char c : charArray) {
            if (c >= 1 && c <= 127) {
                i2 = i3 + 1;
                bArr[i3] = (byte) c;
            } else {
                if (c > 2047) {
                    bArr[i3] = (byte) (((c >> '\f') & 15) | 224);
                    bArr[i3 + 1] = (byte) (((c >> 6) & 63) | 128);
                    i = i3 + 2;
                } else {
                    bArr[i3] = (byte) (((c >> 6) & 31) | 192);
                    i = i3 + 1;
                }
                i2 = i + 1;
                bArr[i] = (byte) ((c & '?') | 128);
            }
            i3 = i2;
        }
        this.off = i3;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(byte[] bArr) {
        int length = this.off + bArr.length;
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        System.arraycopy(bArr, 0, this.bytes, this.off, bArr.length);
        this.off += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(byte[] bArr) {
        int i = this.off;
        int length = bArr.length + i + 2 + this.indent;
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        if (this.startObject) {
            this.startObject = false;
        } else {
            byte[] bArr2 = this.bytes;
            int i2 = i + 1;
            bArr2[i] = 44;
            if (this.pretty) {
                i += 2;
                bArr2[i2] = 10;
                int i3 = 0;
                while (i3 < this.indent) {
                    bArr2[i] = 9;
                    i3++;
                    i++;
                }
            } else {
                i = i2;
            }
        }
        System.arraycopy(bArr, 0, this.bytes, i, bArr.length);
        this.off = i + bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(char c) {
        if (c > 128) {
            throw new JSONException("not support " + c);
        }
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = (byte) c;
    }

    public final void ensureCapacity(int i) {
        byte[] bArr = this.bytes;
        if (i >= bArr.length) {
            int length = bArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - this.maxArraySize > 0) {
                throw new OutOfMemoryError();
            }
            this.bytes = Arrays.copyOf(bArr, i);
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
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int i2 = i + 1;
        bArr[i] = 91;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (i3 != 0) {
                bArr[i2] = 44;
                i2++;
            }
            if (z) {
                bArr[i2] = (byte) this.quote;
                i2++;
            }
            int iWriteInt32 = IOUtils.writeInt32(bArr, i2, iArr[i3]);
            if (z) {
                i2 = iWriteInt32 + 1;
                bArr[iWriteInt32] = (byte) this.quote;
            } else {
                i2 = iWriteInt32;
            }
        }
        bArr[i2] = 93;
        this.off = i2 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt8(byte b) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 5;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i] = (byte) this.quote;
            i++;
        }
        int iWriteInt32 = IOUtils.writeInt32(bArr, i, b);
        if (z) {
            bArr[iWriteInt32] = (byte) this.quote;
            iWriteInt32++;
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt16(short s) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 7;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i] = (byte) this.quote;
            i++;
        }
        int iWriteInt32 = IOUtils.writeInt32(bArr, i, s);
        if (z) {
            bArr[iWriteInt32] = (byte) this.quote;
            iWriteInt32++;
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt32(int i) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i2 = this.off;
        int i3 = i2 + 13;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i2] = (byte) this.quote;
            i2++;
        }
        int iWriteInt32 = IOUtils.writeInt32(bArr, i2, i);
        if (z) {
            bArr[iWriteInt32] = (byte) this.quote;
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
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int iWriteInt64 = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            if (i2 != 0) {
                bArr[iWriteInt64] = 44;
                iWriteInt64++;
            }
            long j2 = jArr[i2];
            boolean z3 = z2 || (z && j2 <= 9007199254740991L && j2 >= -9007199254740991L);
            if (z3) {
                bArr[iWriteInt64] = (byte) this.quote;
                iWriteInt64++;
            }
            iWriteInt64 = IOUtils.writeInt64(bArr, iWriteInt64, j2);
            if (z3) {
                bArr[iWriteInt64] = (byte) this.quote;
                iWriteInt64++;
            }
        }
        bArr[iWriteInt64] = 93;
        this.off = iWriteInt64 + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt64(long j) {
        int i;
        long j2 = this.context.features;
        boolean z = ((JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask) & j2) != 0 || ((JSONWriter.Feature.BrowserCompatible.mask & j2) != 0 && (j > 9007199254740991L || j < -9007199254740991L));
        int i2 = this.off;
        int i3 = i2 + 23;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i2] = (byte) this.quote;
            i2++;
        }
        int iWriteInt64 = IOUtils.writeInt64(bArr, i2, j);
        if (z) {
            i = iWriteInt64 + 1;
            bArr[iWriteInt64] = (byte) this.quote;
        } else {
            if ((JSONWriter.Feature.WriteClassName.mask & j2) != 0 && (j2 & JSONWriter.Feature.NotWriteNumberClassName.mask) == 0 && j >= -2147483648L && j <= 2147483647L) {
                i = iWriteInt64 + 1;
                bArr[iWriteInt64] = 76;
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
        int i2 = i + 17;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        if (z) {
            this.bytes[i] = 34;
            i++;
        }
        int string = i + DoubleToDecimal.toString(f, this.bytes, i, true);
        if (z) {
            this.bytes[string] = 34;
            string++;
        }
        this.off = string;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDouble(double d) {
        boolean z = (this.context.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i = this.off;
        int i2 = i + 26;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i] = 34;
            i++;
        }
        int string = i + DoubleToDecimal.toString(d, bArr, i, true);
        if (z) {
            bArr[string] = 34;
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
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int string = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < fArr.length; i2++) {
            if (i2 != 0) {
                bArr[string] = 44;
                string++;
            }
            if (z) {
                bArr[string] = 34;
                string++;
            }
            string += DoubleToDecimal.toString(fArr[i2], bArr, string, true);
            if (z) {
                bArr[string] = 34;
                string++;
            }
        }
        bArr[string] = 93;
        this.off = string + 1;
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
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr = this.bytes;
        int string = i + 1;
        bArr[i] = 91;
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (i2 != 0) {
                bArr[string] = 44;
                string++;
            }
            if (z) {
                bArr[string] = 34;
                string++;
            }
            string += DoubleToDecimal.toString(dArr[i2], bArr, string, true);
            if (z) {
                bArr[string] = 34;
                string++;
            }
        }
        bArr[string] = 93;
        this.off = string + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime14(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.off;
        int i8 = i7 + 16;
        if (i8 >= this.bytes.length) {
            ensureCapacity(i8);
        }
        byte[] bArr = this.bytes;
        char c = this.quote;
        bArr[i7] = (byte) c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i9 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i10 = iArr[i - (i9 * 1000)];
        bArr[i7 + 1] = (byte) (i9 + 48);
        bArr[i7 + 2] = (byte) (i10 >> 16);
        bArr[i7 + 3] = (byte) (i10 >> 8);
        bArr[i7 + 4] = (byte) i10;
        int i11 = iArr[i2];
        bArr[i7 + 5] = (byte) (i11 >> 8);
        bArr[i7 + 6] = (byte) i11;
        int i12 = iArr[i3];
        bArr[i7 + 7] = (byte) (i12 >> 8);
        bArr[i7 + 8] = (byte) i12;
        int i13 = iArr[i4];
        bArr[i7 + 9] = (byte) (i13 >> 8);
        bArr[i7 + 10] = (byte) i13;
        int i14 = iArr[i5];
        bArr[i7 + 11] = (byte) (i14 >> 8);
        bArr[i7 + 12] = (byte) i14;
        int i15 = iArr[i6];
        bArr[i7 + 13] = (byte) (i15 >> 8);
        bArr[i7 + 14] = (byte) i15;
        bArr[i7 + 15] = (byte) c;
        this.off = i8;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime19(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.off;
        int i8 = i7 + 21;
        if (i8 >= this.bytes.length) {
            ensureCapacity(i8);
        }
        byte[] bArr = this.bytes;
        char c = this.quote;
        bArr[i7] = (byte) c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i9 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i10 = iArr[i - (i9 * 1000)];
        bArr[i7 + 1] = (byte) (i9 + 48);
        bArr[i7 + 2] = (byte) (i10 >> 16);
        bArr[i7 + 3] = (byte) (i10 >> 8);
        bArr[i7 + 4] = (byte) i10;
        bArr[i7 + 5] = 45;
        int i11 = iArr[i2];
        bArr[i7 + 6] = (byte) (i11 >> 8);
        bArr[i7 + 7] = (byte) i11;
        bArr[i7 + 8] = 45;
        int i12 = iArr[i3];
        bArr[i7 + 9] = (byte) (i12 >> 8);
        bArr[i7 + 10] = (byte) i12;
        bArr[i7 + 11] = 32;
        int i13 = iArr[i4];
        bArr[i7 + 12] = (byte) (i13 >> 8);
        bArr[i7 + 13] = (byte) i13;
        bArr[i7 + 14] = 58;
        int i14 = iArr[i5];
        bArr[i7 + 15] = (byte) (i14 >> 8);
        bArr[i7 + 16] = (byte) i14;
        bArr[i7 + 17] = 58;
        int i15 = iArr[i6];
        bArr[i7 + 18] = (byte) (i15 >> 8);
        bArr[i7 + 19] = (byte) i15;
        bArr[i7 + 20] = (byte) c;
        this.off = i8;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeLocalDateTime(LocalDateTime localDateTime) {
        int i = this.off;
        int i2 = i + 38;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        int i3 = i + 1;
        bArr[i] = (byte) this.quote;
        LocalDate localDate = localDateTime.date;
        int iWriteLocalDate = IOUtils.writeLocalDate(bArr, i3, localDate.year, localDate.monthValue, localDate.dayOfMonth);
        bArr[iWriteLocalDate] = 32;
        int iWriteLocalTime = IOUtils.writeLocalTime(bArr, iWriteLocalDate + 1, localDateTime.time);
        bArr[iWriteLocalTime] = (byte) this.quote;
        this.off = iWriteLocalTime + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD8(int i, int i2, int i3) {
        int i4 = this.off;
        int i5 = i4 + 10;
        if (i5 >= this.bytes.length) {
            ensureCapacity(i5);
        }
        byte[] bArr = this.bytes;
        char c = this.quote;
        bArr[i4] = (byte) c;
        if (i < 0 || i > 9999) {
            throw new IllegalArgumentException("Only 4 digits numbers are supported. Provided: " + i);
        }
        int i6 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i7 = iArr[i - (i6 * 1000)];
        bArr[i4 + 1] = (byte) (i6 + 48);
        bArr[i4 + 2] = (byte) (i7 >> 16);
        bArr[i4 + 3] = (byte) (i7 >> 8);
        bArr[i4 + 4] = (byte) i7;
        int i8 = iArr[i2];
        bArr[i4 + 5] = (byte) (i8 >> 8);
        bArr[i4 + 6] = (byte) i8;
        int i9 = iArr[i3];
        bArr[i4 + 7] = (byte) (i9 >> 8);
        bArr[i4 + 8] = (byte) i9;
        bArr[i4 + 9] = (byte) c;
        this.off = i5;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD10(int i, int i2, int i3) {
        int i4 = this.off;
        int i5 = i4 + 13;
        if (i5 >= this.bytes.length) {
            ensureCapacity(i5);
        }
        byte[] bArr = this.bytes;
        bArr[i4] = (byte) this.quote;
        int iWriteLocalDate = IOUtils.writeLocalDate(bArr, i4 + 1, i, i2, i3);
        bArr[iWriteLocalDate] = (byte) this.quote;
        this.off = iWriteLocalDate + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBigInt(BigInteger bigInteger, long j) {
        if (bigInteger == null) {
            writeNumberNull();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j | this.context.features) & JSONWriter.Feature.BrowserCompatible.mask) != 0 && (bigInteger.compareTo(JSONFactory.LOW_BIGINT) < 0 || bigInteger.compareTo(JSONFactory.HIGH_BIGINT) > 0)) {
            writeString(string);
            return;
        }
        int length = string.length();
        int i = this.off + length;
        if (i >= this.bytes.length) {
            ensureCapacity(i);
        }
        string.getBytes(0, length, this.bytes, this.off);
        this.off += length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTimeISO8601(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9 = this.off + 25 + (z ? i8 == 0 ? 1 : 6 : 0);
        if (i9 >= this.bytes.length) {
            ensureCapacity(i9);
        }
        byte[] bArr = this.bytes;
        int i10 = this.off;
        bArr[i10] = (byte) this.quote;
        int iWriteInt32 = IOUtils.writeInt32(bArr, i10 + 1, i);
        bArr[iWriteInt32] = 45;
        int[] iArr = IOUtils.DIGITS_K;
        int i11 = iArr[i2];
        bArr[iWriteInt32 + 1] = (byte) (i11 >> 8);
        bArr[iWriteInt32 + 2] = (byte) i11;
        bArr[iWriteInt32 + 3] = 45;
        int i12 = iArr[i3];
        bArr[iWriteInt32 + 4] = (byte) (i12 >> 8);
        bArr[iWriteInt32 + 5] = (byte) i12;
        bArr[iWriteInt32 + 6] = (byte) (z ? 84 : 32);
        int i13 = iArr[i4];
        bArr[iWriteInt32 + 7] = (byte) (i13 >> 8);
        bArr[iWriteInt32 + 8] = (byte) i13;
        bArr[iWriteInt32 + 9] = 58;
        int i14 = iArr[i5];
        bArr[iWriteInt32 + 10] = (byte) (i14 >> 8);
        bArr[iWriteInt32 + 11] = (byte) i14;
        bArr[iWriteInt32 + 12] = 58;
        int i15 = iArr[i6];
        bArr[iWriteInt32 + 13] = (byte) (i15 >> 8);
        bArr[iWriteInt32 + 14] = (byte) i15;
        int i16 = iWriteInt32 + 15;
        if (i7 > 0) {
            int i17 = iWriteInt32 + 16;
            bArr[i16] = 46;
            int i18 = i7 / 10;
            int i19 = i18 / 10;
            if (i7 - (i18 * 10) != 0) {
                int i20 = iArr[i7];
                bArr[i17] = (byte) (i20 >> 16);
                bArr[iWriteInt32 + 17] = (byte) (i20 >> 8);
                bArr[iWriteInt32 + 18] = (byte) i20;
                i16 = iWriteInt32 + 19;
            } else if (i18 - (i19 * 10) != 0) {
                int i21 = iArr[i18];
                bArr[i17] = (byte) (i21 >> 8);
                bArr[iWriteInt32 + 17] = (byte) i21;
                i16 = iWriteInt32 + 18;
            } else {
                i16 = iWriteInt32 + 17;
                bArr[i17] = (byte) (i19 + 48);
            }
        }
        if (z) {
            int i22 = i8 / 3600;
            if (i8 == 0) {
                bArr[i16] = 90;
                i16++;
            } else {
                int iAbs = Math.abs(i22);
                bArr[i16] = i22 >= 0 ? (byte) 43 : (byte) 45;
                int i23 = iArr[iAbs];
                bArr[i16 + 1] = (byte) (i23 >> 8);
                bArr[i16 + 2] = (byte) i23;
                bArr[i16 + 3] = 58;
                int i24 = (i8 - (i22 * 3600)) / 60;
                if (i24 < 0) {
                    i24 = -i24;
                }
                int i25 = iArr[i24];
                bArr[i16 + 4] = (byte) (i25 >> 8);
                bArr[i16 + 5] = (byte) i25;
                i16 += 6;
            }
        }
        bArr[i16] = (byte) this.quote;
        this.off = i16 + 1;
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
        if (iScale >= this.bytes.length) {
            ensureCapacity(iScale);
        }
        byte[] bArr = this.bytes;
        if (z) {
            bArr[i] = 34;
            i++;
        }
        String plainString = (j2 & JSONWriter.Feature.WriteBigDecimalAsPlain.mask) != 0 ? bigDecimal.toPlainString() : bigDecimal.toString();
        plainString.getBytes(0, plainString.length(), bArr, i);
        int length = i + plainString.length();
        if (z) {
            bArr[length] = 34;
            length++;
        }
        this.off = length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(char[] cArr) {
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
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = 123;
        boolean z = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (!z) {
                int i3 = this.off;
                if (i3 == this.bytes.length) {
                    ensureCapacity(i3 + 1);
                }
                if (value != null && (this.context.features & JSONWriter.Feature.WriteMapNullValue.mask) == 0) {
                    byte[] bArr2 = this.bytes;
                    int i4 = this.off;
                    this.off = i4 + 1;
                    bArr2[i4] = 44;
                }
            }
            if (value != null || (this.context.features & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                String key = entry.getKey();
                if (key instanceof String) {
                    writeString(key);
                } else {
                    writeAny(key);
                }
                int i5 = this.off;
                if (i5 == this.bytes.length) {
                    ensureCapacity(i5 + 1);
                }
                byte[] bArr3 = this.bytes;
                int i6 = this.off;
                this.off = i6 + 1;
                bArr3[i6] = 58;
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
        if (i7 == this.bytes.length) {
            ensureCapacity(i7 + 1);
        }
        byte[] bArr4 = this.bytes;
        int i8 = this.off;
        this.off = i8 + 1;
        bArr4[i8] = 125;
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
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = 91;
        int size = list.size();
        boolean z = true;
        int i3 = 0;
        while (i3 < size) {
            if (!z) {
                int i4 = this.off;
                if (i4 == this.bytes.length) {
                    ensureCapacity(i4 + 1);
                }
                byte[] bArr2 = this.bytes;
                int i5 = this.off;
                this.off = i5 + 1;
                bArr2[i5] = 44;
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
        if (i6 == this.bytes.length) {
            ensureCapacity(i6 + 1);
        }
        byte[] bArr3 = this.bytes;
        int i7 = this.off;
        this.off = i7 + 1;
        bArr3[i7] = 93;
    }

    public String toString() {
        return new String(this.bytes, 0, this.off, StandardCharsets.UTF_8);
    }
}
