package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.RyuDouble;
import com.alibaba.fastjson.util.RyuFloat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p075n.C3734a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public final class SerializeWriter extends Writer {
    private static int BUFFER_THRESHOLD;
    private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
    private static final ThreadLocal<byte[]> bytesBufLocal = new ThreadLocal<>();
    static final int nonDirectFeatures;
    protected boolean beanToArray;
    protected boolean browserSecure;
    protected char[] buf;
    protected int count;
    protected boolean disableCircularReferenceDetect;
    protected int features;
    protected char keySeperator;
    protected int maxBufSize;
    protected boolean notWriteDefaultValue;
    protected boolean quoteFieldNames;
    protected long sepcialBits;
    protected boolean sortField;
    protected boolean useSingleQuotes;
    protected boolean writeDirect;
    protected boolean writeEnumUsingName;
    protected boolean writeEnumUsingToString;
    protected boolean writeNonStringValueAsString;
    private final Writer writer;

    static {
        int i;
        BUFFER_THRESHOLD = 131072;
        try {
            String stringProperty = IOUtils.getStringProperty("fastjson.serializer_buffer_threshold");
            if (stringProperty != null && stringProperty.length() > 0 && (i = Integer.parseInt(stringProperty)) >= 64 && i <= 65536) {
                BUFFER_THRESHOLD = i * 1024;
            }
        } catch (Throwable unused) {
        }
        nonDirectFeatures = SerializerFeature.UseSingleQuotes.mask | SerializerFeature.BrowserCompatible.mask | SerializerFeature.PrettyFormat.mask | SerializerFeature.WriteEnumUsingToString.mask | SerializerFeature.WriteNonStringValueAsString.mask | SerializerFeature.WriteSlashAsSpecial.mask | SerializerFeature.IgnoreErrorGetter.mask | SerializerFeature.WriteClassName.mask | SerializerFeature.NotWriteDefaultValue.mask;
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    public SerializeWriter(Writer writer) {
        this(writer, JSON.DEFAULT_GENERATE_FEATURE, SerializerFeature.EMPTY);
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this((Writer) null, serializerFeatureArr);
    }

    public SerializeWriter(Writer writer, SerializerFeature... serializerFeatureArr) {
        this(writer, 0, serializerFeatureArr);
    }

    public SerializeWriter(Writer writer, int i, SerializerFeature... serializerFeatureArr) {
        this.maxBufSize = -1;
        this.writer = writer;
        ThreadLocal<char[]> threadLocal = bufLocal;
        char[] cArr = threadLocal.get();
        this.buf = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        } else {
            this.buf = new char[2048];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.getMask();
        }
        this.features = i;
        computeFeatures();
    }

    public int getMaxBufSize() {
        return this.maxBufSize;
    }

    public void setMaxBufSize(int i) {
        if (i < this.buf.length) {
            throw new JSONException("must > " + this.buf.length);
        }
        this.maxBufSize = i;
    }

    public int getBufferLength() {
        return this.buf.length;
    }

    public SerializeWriter(int i) {
        this((Writer) null, i);
    }

    public SerializeWriter(Writer writer, int i) {
        this.maxBufSize = -1;
        this.writer = writer;
        if (i <= 0) {
            throw new IllegalArgumentException("Negative initial size: " + i);
        }
        this.buf = new char[i];
        computeFeatures();
    }

    public void config(SerializerFeature serializerFeature, boolean z) {
        if (z) {
            int mask = this.features | serializerFeature.getMask();
            this.features = mask;
            SerializerFeature serializerFeature2 = SerializerFeature.WriteEnumUsingToString;
            if (serializerFeature == serializerFeature2) {
                this.features = (~SerializerFeature.WriteEnumUsingName.getMask()) & mask;
            } else if (serializerFeature == SerializerFeature.WriteEnumUsingName) {
                this.features = (~serializerFeature2.getMask()) & mask;
            }
        } else {
            this.features = (~serializerFeature.getMask()) & this.features;
        }
        computeFeatures();
    }

    public void computeFeatures() {
        long j;
        int i = this.features;
        boolean z = (SerializerFeature.QuoteFieldNames.mask & i) != 0;
        this.quoteFieldNames = z;
        boolean z2 = (SerializerFeature.UseSingleQuotes.mask & i) != 0;
        this.useSingleQuotes = z2;
        this.sortField = (SerializerFeature.SortField.mask & i) != 0;
        this.disableCircularReferenceDetect = (SerializerFeature.DisableCircularReferenceDetect.mask & i) != 0;
        boolean z3 = (SerializerFeature.BeanToArray.mask & i) != 0;
        this.beanToArray = z3;
        this.writeNonStringValueAsString = (SerializerFeature.WriteNonStringValueAsString.mask & i) != 0;
        this.notWriteDefaultValue = (SerializerFeature.NotWriteDefaultValue.mask & i) != 0;
        boolean z4 = (SerializerFeature.WriteEnumUsingName.mask & i) != 0;
        this.writeEnumUsingName = z4;
        this.writeEnumUsingToString = (SerializerFeature.WriteEnumUsingToString.mask & i) != 0;
        this.writeDirect = z && (nonDirectFeatures & i) == 0 && (z3 || z4);
        this.keySeperator = z2 ? DinamicTokenizer.TokenSQ : Typography.quote;
        boolean z5 = (SerializerFeature.BrowserSecure.mask & i) != 0;
        this.browserSecure = z5;
        if (z5) {
            j = 5764610843043954687L;
        } else {
            j = (i & SerializerFeature.WriteSlashAsSpecial.mask) != 0 ? 140758963191807L : 21474836479L;
        }
        this.sepcialBits = j;
    }

    public boolean isSortField() {
        return this.sortField;
    }

    public boolean isNotWriteDefaultValue() {
        return this.notWriteDefaultValue;
    }

    public boolean isEnabled(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.features) != 0;
    }

    public boolean isEnabled(int i) {
        return (i & this.features) != 0;
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = 1;
        int i3 = this.count + 1;
        if (i3 <= this.buf.length) {
            i2 = i3;
        } else if (this.writer == null) {
            expandCapacity(i3);
            i2 = i3;
        } else {
            flush();
        }
        this.buf[this.count] = (char) i;
        this.count = i2;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.count + i2;
        if (i4 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i4);
            } else {
                do {
                    char[] cArr2 = this.buf;
                    int length = cArr2.length;
                    int i5 = this.count;
                    int i6 = length - i5;
                    System.arraycopy(cArr, i, cArr2, i5, i6);
                    this.count = this.buf.length;
                    flush();
                    i2 -= i6;
                    i += i6;
                } while (i2 > this.buf.length);
                i4 = i2;
            }
        }
        System.arraycopy(cArr, i, this.buf, this.count, i2);
        this.count = i4;
    }

    public void expandCapacity(int i) {
        ThreadLocal<char[]> threadLocal;
        char[] cArr;
        int i2 = this.maxBufSize;
        if (i2 != -1 && i >= i2) {
            throw new JSONException("serialize exceeded MAX_OUTPUT_LENGTH=" + this.maxBufSize + ", minimumCapacity=" + i);
        }
        char[] cArr2 = this.buf;
        int length = cArr2.length + (cArr2.length >> 1) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr3 = new char[i];
        System.arraycopy(cArr2, 0, cArr3, 0, this.count);
        if (this.buf.length < BUFFER_THRESHOLD && ((cArr = (threadLocal = bufLocal).get()) == null || cArr.length < this.buf.length)) {
            threadLocal.set(this.buf);
        }
        this.buf = cArr3;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence) {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i, i2).toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public SerializeWriter append(char c) {
        write(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.count + i2;
        if (i4 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i4);
            } else {
                while (true) {
                    char[] cArr = this.buf;
                    int length = cArr.length;
                    int i5 = this.count;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.count = this.buf.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.buf.length) {
                        break;
                    } else {
                        i = i3;
                    }
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.buf, this.count);
        this.count = i4;
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        writer.write(this.buf, 0, this.count);
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        writeToEx(outputStream, charset);
    }

    public int writeToEx(OutputStream outputStream, Charset charset) throws IOException {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (charset == IOUtils.UTF8) {
            return encodeToUTF8(outputStream);
        }
        byte[] bytes = new String(this.buf, 0, this.count).getBytes(charset);
        outputStream.write(bytes);
        return bytes.length;
    }

    public char[] toCharArray() {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        int i = this.count;
        char[] cArr = new char[i];
        System.arraycopy(this.buf, 0, cArr, 0, i);
        return cArr;
    }

    public char[] toCharArrayForSpringWebSocket() {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        int i = this.count;
        char[] cArr = new char[i - 2];
        System.arraycopy(this.buf, 1, cArr, 0, i - 2);
        return cArr;
    }

    public byte[] toBytes(String str) {
        Charset charsetForName;
        if (str == null || "UTF-8".equals(str)) {
            charsetForName = IOUtils.UTF8;
        } else {
            charsetForName = Charset.forName(str);
        }
        return toBytes(charsetForName);
    }

    public byte[] toBytes(Charset charset) {
        if (this.writer != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (charset == IOUtils.UTF8) {
            return encodeToUTF8Bytes();
        }
        return new String(this.buf, 0, this.count).getBytes(charset);
    }

    private int encodeToUTF8(OutputStream outputStream) throws IOException {
        int i = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> threadLocal = bytesBufLocal;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            threadLocal.set(bArr);
        }
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        int iEncodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr);
        outputStream.write(bArr, 0, iEncodeUTF8);
        return iEncodeUTF8;
    }

    private byte[] encodeToUTF8Bytes() {
        int i = (int) (((double) this.count) * 3.0d);
        ThreadLocal<byte[]> threadLocal = bytesBufLocal;
        byte[] bArr = threadLocal.get();
        if (bArr == null) {
            bArr = new byte[8192];
            threadLocal.set(bArr);
        }
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        int iEncodeUTF8 = IOUtils.encodeUTF8(this.buf, 0, this.count, bArr);
        byte[] bArr2 = new byte[iEncodeUTF8];
        System.arraycopy(bArr, 0, bArr2, 0, iEncodeUTF8);
        return bArr2;
    }

    public int size() {
        return this.count;
    }

    public String toString() {
        return new String(this.buf, 0, this.count);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.writer != null && this.count > 0) {
            flush();
        }
        char[] cArr = this.buf;
        if (cArr.length <= BUFFER_THRESHOLD) {
            bufLocal.set(cArr);
        }
        this.buf = null;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void writeInt(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int iStringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
        int i2 = this.count + iStringSize;
        if (i2 > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i2);
            } else {
                char[] cArr = new char[iStringSize];
                IOUtils.getChars(i, iStringSize, cArr);
                write(cArr, 0, iStringSize);
                return;
            }
        }
        IOUtils.getChars(i, i2, this.buf);
        this.count = i2;
    }

    public void writeByteArray(byte[] bArr) {
        if (isEnabled(SerializerFeature.WriteClassName.mask)) {
            writeHex(bArr);
            return;
        }
        int length = bArr.length;
        boolean z = this.useSingleQuotes;
        char c = z ? DinamicTokenizer.TokenSQ : Typography.quote;
        if (length == 0) {
            write(z ? "''" : "\"\"");
            return;
        }
        char[] cArr = IOUtils.f4400CA;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.count;
        int i4 = (((i2 / 3) + 1) << 2) + i3;
        int i5 = i4 + 2;
        if (i5 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                int i6 = 0;
                while (i6 < i) {
                    int i7 = i6 + 2;
                    int i8 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16);
                    i6 += 3;
                    int i9 = i8 | (bArr[i7] & 255);
                    write(cArr[(i9 >>> 18) & 63]);
                    write(cArr[(i9 >>> 12) & 63]);
                    write(cArr[(i9 >>> 6) & 63]);
                    write(cArr[i9 & 63]);
                }
                int i10 = length - i;
                if (i10 > 0) {
                    int i11 = ((bArr[i] & 255) << 10) | (i10 == 2 ? (bArr[i2] & 255) << 2 : 0);
                    write(cArr[i11 >> 12]);
                    write(cArr[(i11 >>> 6) & 63]);
                    write(i10 == 2 ? cArr[i11 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            expandCapacity(i5);
        }
        this.count = i5;
        int i12 = i3 + 1;
        this.buf[i3] = c;
        int i13 = 0;
        while (i13 < i) {
            int i14 = i13 + 2;
            int i15 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
            i13 += 3;
            int i16 = i15 | (bArr[i14] & 255);
            char[] cArr2 = this.buf;
            cArr2[i12] = cArr[(i16 >>> 18) & 63];
            cArr2[i12 + 1] = cArr[(i16 >>> 12) & 63];
            int i17 = i12 + 3;
            cArr2[i12 + 2] = cArr[(i16 >>> 6) & 63];
            i12 += 4;
            cArr2[i17] = cArr[i16 & 63];
        }
        int i18 = length - i;
        if (i18 > 0) {
            int i19 = ((bArr[i] & 255) << 10) | (i18 == 2 ? (bArr[i2] & 255) << 2 : 0);
            char[] cArr3 = this.buf;
            cArr3[i4 - 3] = cArr[i19 >> 12];
            cArr3[i4 - 2] = cArr[(i19 >>> 6) & 63];
            cArr3[i4 - 1] = i18 == 2 ? cArr[i19 & 63] : '=';
            cArr3[i4] = C3734a.f5362h;
        }
        this.buf[i4 + 1] = c;
    }

    public void writeHex(byte[] bArr) {
        int length = this.count + (bArr.length * 2) + 3;
        if (length > this.buf.length) {
            expandCapacity(length);
        }
        char[] cArr = this.buf;
        int i = this.count;
        cArr[i] = 'x';
        this.count = i + 2;
        cArr[i + 1] = DinamicTokenizer.TokenSQ;
        for (byte b : bArr) {
            int i2 = (b & 255) >> 4;
            int i3 = b & 15;
            char[] cArr2 = this.buf;
            int i4 = this.count;
            int i5 = i4 + 1;
            this.count = i5;
            int i6 = 55;
            cArr2[i4] = (char) (i2 + (i2 < 10 ? 48 : 55));
            this.count = i4 + 2;
            if (i3 < 10) {
                i6 = 48;
            }
            cArr2[i5] = (char) (i3 + i6);
        }
        char[] cArr3 = this.buf;
        int i7 = this.count;
        this.count = i7 + 1;
        cArr3[i7] = DinamicTokenizer.TokenSQ;
    }

    public void writeFloat(float f, boolean z) {
        if (f != f || f == Float.POSITIVE_INFINITY || f == Float.NEGATIVE_INFINITY) {
            writeNull();
            return;
        }
        int i = this.count + 15;
        if (i > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i);
            } else {
                String string = RyuFloat.toString(f);
                write(string, 0, string.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(70);
                    return;
                }
                return;
            }
        }
        this.count += RyuFloat.toString(f, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(70);
        }
    }

    public void writeDouble(double d, boolean z) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            writeNull();
            return;
        }
        int i = this.count + 24;
        if (i > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i);
            } else {
                String string = RyuDouble.toString(d);
                write(string, 0, string.length());
                if (z && isEnabled(SerializerFeature.WriteClassName)) {
                    write(68);
                    return;
                }
                return;
            }
        }
        this.count += RyuDouble.toString(d, this.buf, this.count);
        if (z && isEnabled(SerializerFeature.WriteClassName)) {
            write(68);
        }
    }

    public void writeEnum(Enum<?> r2) {
        String string;
        if (r2 == null) {
            writeNull();
            return;
        }
        if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            string = r2.name();
        } else {
            string = this.writeEnumUsingToString ? r2.toString() : null;
        }
        if (string != null) {
            int i = isEnabled(SerializerFeature.UseSingleQuotes) ? 39 : 34;
            write(i);
            write(string);
            write(i);
            return;
        }
        writeInt(r2.ordinal());
    }

    public void writeLongAndChar(long j, char c) throws IOException {
        writeLong(j);
        write(c);
    }

    public void writeLong(long j) {
        boolean z = isEnabled(SerializerFeature.BrowserCompatible) && !isEnabled(SerializerFeature.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j == Long.MIN_VALUE) {
            if (z) {
                write("\"-9223372036854775808\"");
                return;
            } else {
                write("-9223372036854775808");
                return;
            }
        }
        int iStringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
        int i = this.count + iStringSize;
        if (z) {
            i += 2;
        }
        if (i > this.buf.length) {
            if (this.writer == null) {
                expandCapacity(i);
            } else {
                char[] cArr = new char[iStringSize];
                IOUtils.getChars(j, iStringSize, cArr);
                if (z) {
                    write(34);
                    write(cArr, 0, iStringSize);
                    write(34);
                    return;
                }
                write(cArr, 0, iStringSize);
                return;
            }
        }
        if (z) {
            char[] cArr2 = this.buf;
            cArr2[this.count] = Typography.quote;
            int i2 = i - 1;
            IOUtils.getChars(j, i2, cArr2);
            this.buf[i2] = Typography.quote;
        } else {
            IOUtils.getChars(j, i, this.buf);
        }
        this.count = i;
    }

    public void writeNull() {
        write("null");
    }

    public void writeNull(SerializerFeature serializerFeature) {
        writeNull(0, serializerFeature.mask);
    }

    public void writeNull(int i, int i2) {
        if ((i & i2) == 0 && (this.features & i2) == 0) {
            writeNull();
            return;
        }
        int i3 = SerializerFeature.WriteMapNullValue.mask;
        if ((i & i3) != 0 && (i & (~i3) & SerializerFeature.WRITE_MAP_NULL_FEATURES) == 0) {
            writeNull();
            return;
        }
        if (i2 == SerializerFeature.WriteNullListAsEmpty.mask) {
            write("[]");
            return;
        }
        if (i2 == SerializerFeature.WriteNullStringAsEmpty.mask) {
            writeString("");
            return;
        }
        if (i2 == SerializerFeature.WriteNullBooleanAsFalse.mask) {
            write("false");
        } else if (i2 == SerializerFeature.WriteNullNumberAsZero.mask) {
            write(48);
        } else {
            writeNull();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02b3 A[PHI: r5 r9 r11 r15
  0x02b3: PHI (r5v29 int) = (r5v27 int), (r5v31 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r9v22 int) = (r9v15 int), (r9v3 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r11v14 int) = (r11v12 int), (r11v16 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r15v13 int) = (r15v2 int), (r15v15 int) binds: [B:166:0x02ed, B:143:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(String str, char c) {
        if (str == null) {
            writeNull();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = str.length();
        int i = this.count + length;
        int i2 = i + 2;
        if (c != 0) {
            i2 = i + 3;
        }
        int length2 = this.buf.length;
        char c2 = Typography.greater;
        if (i2 > length2) {
            if (this.writer != null) {
                write(34);
                int i3 = 0;
                while (i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
                    if (isEnabled(SerializerFeature.BrowserSecure) && (cCharAt == '(' || cCharAt == ')' || cCharAt == '<' || cCharAt == c2)) {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        char[] cArr = IOUtils.DIGITS;
                        write(cArr[(cCharAt >>> '\f') & 15]);
                        write(cArr[(cCharAt >>> '\b') & 15]);
                        write(cArr[(cCharAt >>> 4) & 15]);
                        write(cArr[cCharAt & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((cCharAt < bArr.length && bArr[cCharAt] != 0) || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (bArr[cCharAt] == 4) {
                                write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                                char[] cArr2 = IOUtils.DIGITS;
                                write(cArr2[(cCharAt >>> '\f') & 15]);
                                write(cArr2[(cCharAt >>> '\b') & 15]);
                                write(cArr2[(cCharAt >>> 4) & 15]);
                                write(cArr2[cCharAt & 15]);
                            } else {
                                write(IOUtils.replaceChars[cCharAt]);
                            }
                        }
                    } else if (cCharAt == '\b' || cCharAt == '\f' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\"' || cCharAt == '/' || cCharAt == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt]);
                    } else if (cCharAt < ' ') {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        write(48);
                        write(48);
                        char[] cArr3 = IOUtils.ASCII_CHARS;
                        int i4 = cCharAt * 2;
                        write(cArr3[i4]);
                        write(cArr3[i4 + 1]);
                    } else if (cCharAt >= 127) {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        char[] cArr4 = IOUtils.DIGITS;
                        write(cArr4[(cCharAt >>> '\f') & 15]);
                        write(cArr4[(cCharAt >>> '\b') & 15]);
                        write(cArr4[(cCharAt >>> 4) & 15]);
                        write(cArr4[cCharAt & 15]);
                    } else {
                        write(cCharAt);
                    }
                    i3++;
                    c2 = Typography.greater;
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            expandCapacity(i2);
        }
        int i5 = this.count;
        int i6 = i5 + 1;
        int i7 = i6 + length;
        char[] cArr5 = this.buf;
        cArr5[i5] = Typography.quote;
        char c3 = 0;
        str.getChars(0, length, cArr5, i6);
        this.count = i2;
        int i8 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i9 = i6; i9 < i7; i9++) {
                char c4 = this.buf[i9];
                if (c4 == '\"' || c4 == '/' || c4 == '\\' || c4 == '\b' || c4 == '\f' || c4 == '\n' || c4 == '\r' || c4 == '\t') {
                    i2++;
                } else if (c4 < ' ' || c4 >= 127) {
                    i2 += 5;
                }
                i8 = i9;
            }
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            this.count = i2;
            while (i8 >= i6) {
                char[] cArr6 = this.buf;
                char c5 = cArr6[i8];
                if (c5 == '\b' || c5 == '\f' || c5 == '\n' || c5 == '\r' || c5 == '\t') {
                    int i10 = i8 + 1;
                    System.arraycopy(cArr6, i10, cArr6, i8 + 2, (i7 - i8) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i8] = DinamicTokenizer.TokenESC;
                    cArr7[i10] = IOUtils.replaceChars[c5];
                } else if (c5 == '\"' || c5 == '/' || c5 == '\\') {
                    int i11 = i8 + 1;
                    System.arraycopy(cArr6, i11, cArr6, i8 + 2, (i7 - i8) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i8] = DinamicTokenizer.TokenESC;
                    cArr8[i11] = c5;
                } else {
                    if (c5 < ' ') {
                        int i12 = i8 + 1;
                        System.arraycopy(cArr6, i12, cArr6, i8 + 6, (i7 - i8) - 1);
                        char[] cArr9 = this.buf;
                        cArr9[i8] = DinamicTokenizer.TokenESC;
                        cArr9[i12] = 'u';
                        cArr9[i8 + 2] = '0';
                        cArr9[i8 + 3] = '0';
                        char[] cArr10 = IOUtils.ASCII_CHARS;
                        int i13 = c5 * 2;
                        cArr9[i8 + 4] = cArr10[i13];
                        cArr9[i8 + 5] = cArr10[i13 + 1];
                    } else if (c5 >= 127) {
                        int i14 = i8 + 1;
                        System.arraycopy(cArr6, i14, cArr6, i8 + 6, (i7 - i8) - 1);
                        char[] cArr11 = this.buf;
                        cArr11[i8] = DinamicTokenizer.TokenESC;
                        cArr11[i14] = 'u';
                        char[] cArr12 = IOUtils.DIGITS;
                        cArr11[i8 + 2] = cArr12[(c5 >>> '\f') & 15];
                        cArr11[i8 + 3] = cArr12[(c5 >>> '\b') & 15];
                        cArr11[i8 + 4] = cArr12[(c5 >>> 4) & 15];
                        cArr11[i8 + 5] = cArr12[c5 & 15];
                    } else {
                        i8--;
                    }
                    i7 += 5;
                    i8--;
                }
                i7++;
                i8--;
            }
            if (c != 0) {
                char[] cArr13 = this.buf;
                int i15 = this.count;
                cArr13[i15 - 2] = Typography.quote;
                cArr13[i15 - 1] = c;
                return;
            }
            this.buf[this.count - 1] = Typography.quote;
            return;
        }
        int i16 = 0;
        int i17 = -1;
        int i18 = -1;
        for (int i19 = i6; i19 < i7; i19++) {
            char c6 = this.buf[i19];
            if (c6 >= ']') {
                if (c6 >= 127 && (c6 == 8232 || c6 == 8233 || c6 < 160)) {
                    if (i17 == i8) {
                        i17 = i19;
                    }
                    i16++;
                    i2 += 4;
                    i18 = i19;
                }
            } else if ((c6 >= '@' || (this.sepcialBits & (1 << c6)) == 0) && c6 != '\\') {
                i8 = -1;
            } else {
                i16++;
                if (c6 == '(' || c6 == ')' || c6 == '<' || c6 == '>') {
                    i2 += 4;
                    i8 = -1;
                    if (i17 != -1) {
                        i17 = i19;
                        i18 = i17;
                    } else {
                        i18 = i19;
                    }
                } else {
                    byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                    if (c6 < bArr2.length && bArr2[c6] == 4) {
                    }
                    i8 = -1;
                    if (i17 != -1) {
                    }
                }
            }
            c3 = c6;
        }
        if (i16 > 0) {
            int i20 = i2 + i16;
            if (i20 > this.buf.length) {
                expandCapacity(i20);
            }
            this.count = i20;
            if (i16 == 1) {
                if (c3 == 8232) {
                    int i21 = i18 + 1;
                    char[] cArr14 = this.buf;
                    System.arraycopy(cArr14, i21, cArr14, i18 + 6, (i7 - i18) - 1);
                    char[] cArr15 = this.buf;
                    cArr15[i18] = DinamicTokenizer.TokenESC;
                    cArr15[i21] = 'u';
                    cArr15[i18 + 2] = '2';
                    cArr15[i18 + 3] = '0';
                    cArr15[i18 + 4] = '2';
                    cArr15[i18 + 5] = '8';
                } else if (c3 == 8233) {
                    int i22 = i18 + 1;
                    char[] cArr16 = this.buf;
                    System.arraycopy(cArr16, i22, cArr16, i18 + 6, (i7 - i18) - 1);
                    char[] cArr17 = this.buf;
                    cArr17[i18] = DinamicTokenizer.TokenESC;
                    cArr17[i22] = 'u';
                    cArr17[i18 + 2] = '2';
                    cArr17[i18 + 3] = '0';
                    cArr17[i18 + 4] = '2';
                    cArr17[i18 + 5] = '9';
                } else if (c3 == '(' || c3 == ')' || c3 == '<' || c3 == '>') {
                    int i23 = i18 + 1;
                    char[] cArr18 = this.buf;
                    System.arraycopy(cArr18, i23, cArr18, i18 + 6, (i7 - i18) - 1);
                    char[] cArr19 = this.buf;
                    cArr19[i18] = DinamicTokenizer.TokenESC;
                    cArr19[i23] = 'u';
                    char[] cArr20 = IOUtils.DIGITS;
                    cArr19[i18 + 2] = cArr20[(c3 >>> '\f') & 15];
                    cArr19[i18 + 3] = cArr20[(c3 >>> '\b') & 15];
                    cArr19[i18 + 4] = cArr20[(c3 >>> 4) & 15];
                    cArr19[i18 + 5] = cArr20[c3 & 15];
                } else {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c3 < bArr3.length && bArr3[c3] == 4) {
                        int i24 = i18 + 1;
                        char[] cArr21 = this.buf;
                        System.arraycopy(cArr21, i24, cArr21, i18 + 6, (i7 - i18) - 1);
                        char[] cArr22 = this.buf;
                        cArr22[i18] = DinamicTokenizer.TokenESC;
                        cArr22[i24] = 'u';
                        char[] cArr23 = IOUtils.DIGITS;
                        cArr22[i18 + 2] = cArr23[(c3 >>> '\f') & 15];
                        cArr22[i18 + 3] = cArr23[(c3 >>> '\b') & 15];
                        cArr22[i18 + 4] = cArr23[(c3 >>> 4) & 15];
                        cArr22[i18 + 5] = cArr23[c3 & 15];
                    } else {
                        int i25 = i18 + 1;
                        char[] cArr24 = this.buf;
                        System.arraycopy(cArr24, i25, cArr24, i18 + 2, (i7 - i18) - 1);
                        char[] cArr25 = this.buf;
                        cArr25[i18] = DinamicTokenizer.TokenESC;
                        cArr25[i25] = IOUtils.replaceChars[c3];
                    }
                }
            } else if (i16 > 1) {
                for (int i26 = i17 - i6; i26 < str.length(); i26++) {
                    char cCharAt2 = str.charAt(i26);
                    if (this.browserSecure) {
                        if (cCharAt2 != '(' && cCharAt2 != ')') {
                            if (cCharAt2 == '<' || cCharAt2 == '>') {
                            }
                        }
                        char[] cArr26 = this.buf;
                        cArr26[i17] = DinamicTokenizer.TokenESC;
                        cArr26[i17 + 1] = 'u';
                        char[] cArr27 = IOUtils.DIGITS;
                        cArr26[i17 + 2] = cArr27[(cCharAt2 >>> '\f') & 15];
                        cArr26[i17 + 3] = cArr27[(cCharAt2 >>> '\b') & 15];
                        int i27 = i17 + 5;
                        cArr26[i17 + 4] = cArr27[(cCharAt2 >>> 4) & 15];
                        i17 += 6;
                        cArr26[i27] = cArr27[cCharAt2 & 15];
                    }
                    byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                    if ((cCharAt2 < bArr4.length && bArr4[cCharAt2] != 0) || (cCharAt2 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr28 = this.buf;
                        int i28 = i17 + 1;
                        cArr28[i17] = DinamicTokenizer.TokenESC;
                        if (bArr4[cCharAt2] == 4) {
                            cArr28[i28] = 'u';
                            char[] cArr29 = IOUtils.DIGITS;
                            cArr28[i17 + 2] = cArr29[(cCharAt2 >>> '\f') & 15];
                            cArr28[i17 + 3] = cArr29[(cCharAt2 >>> '\b') & 15];
                            int i29 = i17 + 5;
                            cArr28[i17 + 4] = cArr29[(cCharAt2 >>> 4) & 15];
                            i17 += 6;
                            cArr28[i29] = cArr29[cCharAt2 & 15];
                        } else {
                            i17 += 2;
                            cArr28[i28] = IOUtils.replaceChars[cCharAt2];
                        }
                    } else if (cCharAt2 == 8232 || cCharAt2 == 8233) {
                        char[] cArr30 = this.buf;
                        cArr30[i17] = DinamicTokenizer.TokenESC;
                        cArr30[i17 + 1] = 'u';
                        char[] cArr31 = IOUtils.DIGITS;
                        cArr30[i17 + 2] = cArr31[(cCharAt2 >>> '\f') & 15];
                        cArr30[i17 + 3] = cArr31[(cCharAt2 >>> '\b') & 15];
                        int i30 = i17 + 5;
                        cArr30[i17 + 4] = cArr31[(cCharAt2 >>> 4) & 15];
                        i17 += 6;
                        cArr30[i30] = cArr31[cCharAt2 & 15];
                    } else {
                        this.buf[i17] = cCharAt2;
                        i17++;
                    }
                }
            }
        }
        if (c != 0) {
            char[] cArr32 = this.buf;
            int i31 = this.count;
            cArr32[i31 - 2] = Typography.quote;
            cArr32[i31 - 1] = c;
            return;
        }
        this.buf[this.count - 1] = Typography.quote;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeStringWithDoubleQuote(char[] cArr, char c) {
        char c2;
        int i;
        if (cArr == null) {
            writeNull();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = cArr.length;
        int i2 = this.count + length;
        int i3 = i2 + 2;
        if (c != 0) {
            i3 = i2 + 3;
        }
        int length2 = this.buf.length;
        char c3 = Typography.greater;
        if (i3 > length2) {
            if (this.writer != null) {
                write(34);
                int i4 = 0;
                while (i4 < cArr.length) {
                    char c4 = cArr[i4];
                    if (isEnabled(SerializerFeature.BrowserSecure) && (c4 == '(' || c4 == ')' || c4 == '<' || c4 == c3)) {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        char[] cArr2 = IOUtils.DIGITS;
                        write(cArr2[(c4 >>> '\f') & 15]);
                        write(cArr2[(c4 >>> '\b') & 15]);
                        write(cArr2[(c4 >>> 4) & 15]);
                        write(cArr2[c4 & 15]);
                    } else if (!isEnabled(SerializerFeature.BrowserCompatible)) {
                        byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                        if ((c4 < bArr.length && bArr[c4] != 0) || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                            write(92);
                            if (bArr[c4] == 4) {
                                write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                                char[] cArr3 = IOUtils.DIGITS;
                                write(cArr3[(c4 >>> '\f') & 15]);
                                write(cArr3[(c4 >>> '\b') & 15]);
                                write(cArr3[(c4 >>> 4) & 15]);
                                write(cArr3[c4 & 15]);
                            } else {
                                write(IOUtils.replaceChars[c4]);
                            }
                        }
                    } else if (c4 == '\b' || c4 == '\f' || c4 == '\n' || c4 == '\r' || c4 == '\t' || c4 == '\"' || c4 == '/' || c4 == '\\') {
                        write(92);
                        write(IOUtils.replaceChars[c4]);
                    } else if (c4 < ' ') {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        write(48);
                        write(48);
                        char[] cArr4 = IOUtils.ASCII_CHARS;
                        int i5 = c4 * 2;
                        write(cArr4[i5]);
                        write(cArr4[i5 + 1]);
                    } else if (c4 >= 127) {
                        write(92);
                        write(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        char[] cArr5 = IOUtils.DIGITS;
                        write(cArr5[(c4 >>> '\f') & 15]);
                        write(cArr5[(c4 >>> '\b') & 15]);
                        write(cArr5[(c4 >>> 4) & 15]);
                        write(cArr5[c4 & 15]);
                    } else {
                        write(c4);
                    }
                    i4++;
                    c3 = Typography.greater;
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            expandCapacity(i3);
        }
        int i6 = this.count;
        int i7 = i6 + 1;
        int i8 = length + i7;
        char[] cArr6 = this.buf;
        cArr6[i6] = Typography.quote;
        char c5 = 0;
        System.arraycopy(cArr, 0, cArr6, i7, cArr.length);
        this.count = i3;
        int i9 = -1;
        if (isEnabled(SerializerFeature.BrowserCompatible)) {
            for (int i10 = i7; i10 < i8; i10++) {
                char c6 = this.buf[i10];
                if (c6 == '\"' || c6 == '/' || c6 == '\\' || c6 == '\b' || c6 == '\f' || c6 == '\n' || c6 == '\r' || c6 == '\t') {
                    i3++;
                } else if (c6 < ' ' || c6 >= 127) {
                    i3 += 5;
                }
                i9 = i10;
            }
            if (i3 > this.buf.length) {
                expandCapacity(i3);
            }
            this.count = i3;
            while (i9 >= i7) {
                char[] cArr7 = this.buf;
                char c7 = cArr7[i9];
                if (c7 == '\b' || c7 == '\f' || c7 == '\n' || c7 == '\r' || c7 == '\t') {
                    int i11 = i9 + 1;
                    System.arraycopy(cArr7, i11, cArr7, i9 + 2, (i8 - i9) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i9] = DinamicTokenizer.TokenESC;
                    cArr8[i11] = IOUtils.replaceChars[c7];
                } else if (c7 == '\"' || c7 == '/' || c7 == '\\') {
                    int i12 = i9 + 1;
                    System.arraycopy(cArr7, i12, cArr7, i9 + 2, (i8 - i9) - 1);
                    char[] cArr9 = this.buf;
                    cArr9[i9] = DinamicTokenizer.TokenESC;
                    cArr9[i12] = c7;
                } else {
                    if (c7 < ' ') {
                        int i13 = i9 + 1;
                        System.arraycopy(cArr7, i13, cArr7, i9 + 6, (i8 - i9) - 1);
                        char[] cArr10 = this.buf;
                        cArr10[i9] = DinamicTokenizer.TokenESC;
                        cArr10[i13] = 'u';
                        cArr10[i9 + 2] = '0';
                        cArr10[i9 + 3] = '0';
                        char[] cArr11 = IOUtils.ASCII_CHARS;
                        int i14 = c7 * 2;
                        cArr10[i9 + 4] = cArr11[i14];
                        cArr10[i9 + 5] = cArr11[i14 + 1];
                    } else if (c7 >= 127) {
                        int i15 = i9 + 1;
                        System.arraycopy(cArr7, i15, cArr7, i9 + 6, (i8 - i9) - 1);
                        char[] cArr12 = this.buf;
                        cArr12[i9] = DinamicTokenizer.TokenESC;
                        cArr12[i15] = 'u';
                        char[] cArr13 = IOUtils.DIGITS;
                        cArr12[i9 + 2] = cArr13[(c7 >>> '\f') & 15];
                        cArr12[i9 + 3] = cArr13[(c7 >>> '\b') & 15];
                        cArr12[i9 + 4] = cArr13[(c7 >>> 4) & 15];
                        cArr12[i9 + 5] = cArr13[c7 & 15];
                    } else {
                        i9--;
                    }
                    i8 += 5;
                    i9--;
                }
                i8++;
                i9--;
            }
            if (c != 0) {
                char[] cArr14 = this.buf;
                int i16 = this.count;
                cArr14[i16 - 2] = Typography.quote;
                cArr14[i16 - 1] = c;
                return;
            }
            this.buf[this.count - 1] = Typography.quote;
            return;
        }
        int i17 = i7;
        int i18 = -1;
        int i19 = -1;
        int i20 = 0;
        while (i17 < i8) {
            char c8 = this.buf[i17];
            if (c8 < ']') {
                c2 = c5;
                if ((c8 >= '@' || (this.sepcialBits & (1 << c8)) == 0) && c8 != '\\') {
                    i = -1;
                    c5 = c2;
                } else {
                    i20++;
                    if (c8 == '(' || c8 == ')' || c8 == '<' || c8 == '>') {
                        i3 += 4;
                        i = -1;
                        if (i18 != -1) {
                            i18 = i17;
                            i19 = i18;
                        } else {
                            i19 = i17;
                        }
                        c5 = c8;
                    } else {
                        byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                        if (c8 < bArr2.length && bArr2[c8] == 4) {
                        }
                        i = -1;
                        if (i18 != -1) {
                        }
                        c5 = c8;
                    }
                }
            } else if (c8 < 127 || !(c8 == 8232 || c8 == 8233 || c8 < 160)) {
                i = i9;
                c2 = c5;
                c5 = c2;
            } else {
                if (i18 == i9) {
                    i18 = i17;
                }
                i20++;
                i3 += 4;
                i19 = i17;
                i = i9;
                c5 = c8;
            }
            i17++;
            i9 = i;
        }
        char c9 = c5;
        if (i20 > 0) {
            int i21 = i3 + i20;
            if (i21 > this.buf.length) {
                expandCapacity(i21);
            }
            this.count = i21;
            if (i20 == 1) {
                if (c9 == 8232) {
                    int i22 = i19 + 1;
                    char[] cArr15 = this.buf;
                    System.arraycopy(cArr15, i22, cArr15, i19 + 6, (i8 - i19) - 1);
                    char[] cArr16 = this.buf;
                    cArr16[i19] = DinamicTokenizer.TokenESC;
                    cArr16[i22] = 'u';
                    cArr16[i19 + 2] = '2';
                    cArr16[i19 + 3] = '0';
                    cArr16[i19 + 4] = '2';
                    cArr16[i19 + 5] = '8';
                } else if (c9 == 8233) {
                    int i23 = i19 + 1;
                    char[] cArr17 = this.buf;
                    System.arraycopy(cArr17, i23, cArr17, i19 + 6, (i8 - i19) - 1);
                    char[] cArr18 = this.buf;
                    cArr18[i19] = DinamicTokenizer.TokenESC;
                    cArr18[i23] = 'u';
                    cArr18[i19 + 2] = '2';
                    cArr18[i19 + 3] = '0';
                    cArr18[i19 + 4] = '2';
                    cArr18[i19 + 5] = '9';
                } else if (c9 == '(' || c9 == ')' || c9 == '<' || c9 == '>') {
                    int i24 = i19 + 1;
                    char[] cArr19 = this.buf;
                    System.arraycopy(cArr19, i24, cArr19, i19 + 6, (i8 - i19) - 1);
                    char[] cArr20 = this.buf;
                    cArr20[i19] = DinamicTokenizer.TokenESC;
                    cArr20[i24] = 'u';
                    char[] cArr21 = IOUtils.DIGITS;
                    cArr20[i19 + 2] = cArr21[(c9 >>> '\f') & 15];
                    cArr20[i19 + 3] = cArr21[(c9 >>> '\b') & 15];
                    cArr20[i19 + 4] = cArr21[(c9 >>> 4) & 15];
                    cArr20[i19 + 5] = cArr21[c9 & 15];
                } else {
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if (c9 < bArr3.length && bArr3[c9] == 4) {
                        int i25 = i19 + 1;
                        char[] cArr22 = this.buf;
                        System.arraycopy(cArr22, i25, cArr22, i19 + 6, (i8 - i19) - 1);
                        char[] cArr23 = this.buf;
                        cArr23[i19] = DinamicTokenizer.TokenESC;
                        cArr23[i25] = 'u';
                        char[] cArr24 = IOUtils.DIGITS;
                        cArr23[i19 + 2] = cArr24[(c9 >>> '\f') & 15];
                        cArr23[i19 + 3] = cArr24[(c9 >>> '\b') & 15];
                        cArr23[i19 + 4] = cArr24[(c9 >>> 4) & 15];
                        cArr23[i19 + 5] = cArr24[c9 & 15];
                    } else {
                        int i26 = i19 + 1;
                        char[] cArr25 = this.buf;
                        System.arraycopy(cArr25, i26, cArr25, i19 + 2, (i8 - i19) - 1);
                        char[] cArr26 = this.buf;
                        cArr26[i19] = DinamicTokenizer.TokenESC;
                        cArr26[i26] = IOUtils.replaceChars[c9];
                    }
                }
            } else if (i20 > 1) {
                for (int i27 = i18 - i7; i27 < cArr.length; i27++) {
                    char c10 = cArr[i27];
                    if (this.browserSecure) {
                        if (c10 != '(' && c10 != ')') {
                            if (c10 == '<' || c10 == '>') {
                            }
                        }
                        char[] cArr27 = this.buf;
                        cArr27[i18] = DinamicTokenizer.TokenESC;
                        cArr27[i18 + 1] = 'u';
                        char[] cArr28 = IOUtils.DIGITS;
                        cArr27[i18 + 2] = cArr28[(c10 >>> '\f') & 15];
                        cArr27[i18 + 3] = cArr28[(c10 >>> '\b') & 15];
                        int i28 = i18 + 5;
                        cArr27[i18 + 4] = cArr28[(c10 >>> 4) & 15];
                        i18 += 6;
                        cArr27[i28] = cArr28[c10 & 15];
                    }
                    byte[] bArr4 = IOUtils.specicalFlags_doubleQuotes;
                    if ((c10 < bArr4.length && bArr4[c10] != 0) || (c10 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr29 = this.buf;
                        int i29 = i18 + 1;
                        cArr29[i18] = DinamicTokenizer.TokenESC;
                        if (bArr4[c10] == 4) {
                            cArr29[i29] = 'u';
                            char[] cArr30 = IOUtils.DIGITS;
                            cArr29[i18 + 2] = cArr30[(c10 >>> '\f') & 15];
                            cArr29[i18 + 3] = cArr30[(c10 >>> '\b') & 15];
                            int i30 = i18 + 5;
                            cArr29[i18 + 4] = cArr30[(c10 >>> 4) & 15];
                            i18 += 6;
                            cArr29[i30] = cArr30[c10 & 15];
                        } else {
                            i18 += 2;
                            cArr29[i29] = IOUtils.replaceChars[c10];
                        }
                    } else if (c10 == 8232 || c10 == 8233) {
                        char[] cArr31 = this.buf;
                        cArr31[i18] = DinamicTokenizer.TokenESC;
                        cArr31[i18 + 1] = 'u';
                        char[] cArr32 = IOUtils.DIGITS;
                        cArr31[i18 + 2] = cArr32[(c10 >>> '\f') & 15];
                        cArr31[i18 + 3] = cArr32[(c10 >>> '\b') & 15];
                        int i31 = i18 + 5;
                        cArr31[i18 + 4] = cArr32[(c10 >>> 4) & 15];
                        i18 += 6;
                        cArr31[i31] = cArr32[c10 & 15];
                    } else {
                        this.buf[i18] = c10;
                        i18++;
                    }
                }
            }
        }
        if (c != 0) {
            char[] cArr33 = this.buf;
            int i32 = this.count;
            cArr33[i32 - 2] = Typography.quote;
            cArr33[i32 - 1] = c;
            return;
        }
        this.buf[this.count - 1] = Typography.quote;
    }

    public void writeFieldNameDirect(String str) {
        int length = str.length();
        int i = this.count + length;
        int i2 = i + 3;
        if (i2 > this.buf.length) {
            expandCapacity(i2);
        }
        int i3 = this.count;
        char[] cArr = this.buf;
        cArr[i3] = Typography.quote;
        str.getChars(0, length, cArr, i3 + 1);
        this.count = i2;
        char[] cArr2 = this.buf;
        cArr2[i + 1] = Typography.quote;
        cArr2[i + 2] = ':';
    }

    public void write(List<String> list) {
        int i;
        if (list.isEmpty()) {
            write("[]");
            return;
        }
        int i2 = this.count;
        int size = list.size();
        int i3 = i2;
        int i4 = 0;
        while (i4 < size) {
            String str = list.get(i4);
            if (str != null) {
                int length = str.length();
                boolean z = false;
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt = str.charAt(i5);
                    z = cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\\';
                    if (z) {
                        break;
                    }
                }
                if (!z) {
                    int length2 = str.length() + i3;
                    int i6 = length2 + 3;
                    if (i4 == list.size() - 1) {
                        i6 = length2 + 4;
                    }
                    if (i6 > this.buf.length) {
                        this.count = i3;
                        expandCapacity(i6);
                    }
                    if (i4 == 0) {
                        i = i3 + 1;
                        this.buf[i3] = '[';
                    } else {
                        this.buf[i3] = DinamicTokenizer.TokenCMA;
                        i = i3 + 1;
                    }
                    int i7 = i + 1;
                    this.buf[i] = Typography.quote;
                    str.getChars(0, str.length(), this.buf, i7);
                    int length3 = i7 + str.length();
                    this.buf[length3] = Typography.quote;
                    i4++;
                    i3 = length3 + 1;
                }
            }
            this.count = i2;
            write(91);
            for (int i8 = 0; i8 < list.size(); i8++) {
                String str2 = list.get(i8);
                if (i8 != 0) {
                    write(44);
                }
                if (str2 == null) {
                    write("null");
                } else {
                    writeStringWithDoubleQuote(str2, (char) 0);
                }
            }
            write(93);
            return;
        }
        this.buf[i3] = ']';
        this.count = i3 + 1;
    }

    public void writeFieldValue(char c, String str, char c2) {
        write(c);
        writeFieldName(str);
        if (c2 == 0) {
            writeString("\u0000");
        } else {
            writeString(Character.toString(c2));
        }
    }

    public void writeFieldValue(char c, String str, boolean z) {
        if (!this.quoteFieldNames) {
            write(c);
            writeFieldName(str);
            write(z);
            return;
        }
        int i = z ? 4 : 5;
        int length = str.length();
        int i2 = this.count + length + 4 + i;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeString(str);
                write(58);
                write(z);
                return;
            }
            expandCapacity(i2);
        }
        int i3 = this.count;
        this.count = i2;
        char[] cArr = this.buf;
        cArr[i3] = c;
        int i4 = i3 + length;
        cArr[i3 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i3 + 2);
        this.buf[i4 + 2] = this.keySeperator;
        if (z) {
            System.arraycopy(":true".toCharArray(), 0, this.buf, i4 + 3, 5);
        } else {
            System.arraycopy(":false".toCharArray(), 0, this.buf, i4 + 3, 6);
        }
    }

    public void write(boolean z) {
        if (z) {
            write("true");
        } else {
            write("false");
        }
    }

    public void writeFieldValue(char c, String str, int i) {
        if (i == Integer.MIN_VALUE || !this.quoteFieldNames) {
            write(c);
            writeFieldName(str);
            writeInt(i);
            return;
        }
        int iStringSize = i < 0 ? IOUtils.stringSize(-i) + 1 : IOUtils.stringSize(i);
        int length = str.length();
        int i2 = this.count + length + 4 + iStringSize;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeFieldName(str);
                writeInt(i);
                return;
            }
            expandCapacity(i2);
        }
        int i3 = this.count;
        this.count = i2;
        char[] cArr = this.buf;
        cArr[i3] = c;
        int i4 = i3 + length;
        cArr[i3 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.buf;
        cArr2[i4 + 2] = this.keySeperator;
        cArr2[i4 + 3] = ':';
        IOUtils.getChars(i, this.count, cArr2);
    }

    public void writeFieldValue(char c, String str, long j) {
        if (j == Long.MIN_VALUE || !this.quoteFieldNames || isEnabled(SerializerFeature.BrowserCompatible.mask)) {
            write(c);
            writeFieldName(str);
            writeLong(j);
            return;
        }
        int iStringSize = j < 0 ? IOUtils.stringSize(-j) + 1 : IOUtils.stringSize(j);
        int length = str.length();
        int i = this.count + length + 4 + iStringSize;
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeFieldName(str);
                writeLong(j);
                return;
            }
            expandCapacity(i);
        }
        int i2 = this.count;
        this.count = i;
        char[] cArr = this.buf;
        cArr[i2] = c;
        int i3 = i2 + length;
        cArr[i2 + 1] = this.keySeperator;
        str.getChars(0, length, cArr, i2 + 2);
        char[] cArr2 = this.buf;
        cArr2[i3 + 2] = this.keySeperator;
        cArr2[i3 + 3] = ':';
        IOUtils.getChars(j, this.count, cArr2);
    }

    public void writeFieldValue(char c, String str, float f) {
        write(c);
        writeFieldName(str);
        writeFloat(f, false);
    }

    public void writeFieldValue(char c, String str, double d) {
        write(c);
        writeFieldName(str);
        writeDouble(d, false);
    }

    public void writeFieldValue(char c, String str, String str2) {
        if (this.quoteFieldNames) {
            if (this.useSingleQuotes) {
                write(c);
                writeFieldName(str);
                if (str2 == null) {
                    writeNull();
                    return;
                } else {
                    writeString(str2);
                    return;
                }
            }
            if (isEnabled(SerializerFeature.BrowserCompatible)) {
                write(c);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            writeFieldValueStringWithDoubleQuoteCheck(c, str, str2);
            return;
        }
        write(c);
        writeFieldName(str);
        if (str2 == null) {
            writeNull();
        } else {
            writeString(str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[PHI: r1 r4 r6 r9 r10
  0x009d: PHI (r1v50 int) = (r1v41 int), (r1v3 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r4v21 int) = (r4v20 int), (r4v23 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r6v7 char) = (r6v6 char), (r6v9 char) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r9v11 int) = (r9v10 int), (r9v13 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r10v13 int) = (r10v3 int), (r10v15 int) binds: [B:53:0x00d6, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeFieldValueStringWithDoubleQuoteCheck(char c, String str, String str2) {
        int length;
        int i;
        int length2 = str.length();
        int i2 = this.count;
        if (str2 == null) {
            i = i2 + length2 + 8;
            length = 4;
        } else {
            length = str2.length();
            i = i2 + length2 + length + 6;
        }
        int i3 = 0;
        if (i > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i);
        }
        char[] cArr = this.buf;
        int i4 = this.count;
        cArr[i4] = c;
        int i5 = i4 + 2;
        int i6 = i5 + length2;
        cArr[i4 + 1] = Typography.quote;
        str.getChars(0, length2, cArr, i5);
        this.count = i;
        char[] cArr2 = this.buf;
        cArr2[i6] = Typography.quote;
        int i7 = i6 + 2;
        cArr2[i6 + 1] = ':';
        if (str2 == null) {
            cArr2[i7] = 'n';
            cArr2[i6 + 3] = 'u';
            cArr2[i6 + 4] = 'l';
            cArr2[i6 + 5] = 'l';
            return;
        }
        int i8 = i6 + 3;
        cArr2[i7] = Typography.quote;
        int i9 = i8 + length;
        str2.getChars(0, length, cArr2, i8);
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        char c2 = 0;
        for (int i13 = i8; i13 < i9; i13++) {
            char c3 = this.buf[i13];
            if (c3 >= ']') {
                if (c3 >= 127 && (c3 == 8232 || c3 == 8233 || c3 < 160)) {
                    if (i11 == i10) {
                        i11 = i13;
                    }
                    i3++;
                    i += 4;
                    c2 = c3;
                    i12 = i13;
                }
            } else if ((c3 >= '@' || (this.sepcialBits & (1 << c3)) == 0) && c3 != '\\') {
                i10 = -1;
            } else {
                i3++;
                if (c3 == '(' || c3 == ')' || c3 == '<' || c3 == '>') {
                    i += 4;
                    i10 = -1;
                    c2 = c3;
                    if (i11 != -1) {
                        i11 = i13;
                        i12 = i11;
                    } else {
                        i12 = i13;
                    }
                } else {
                    byte[] bArr = IOUtils.specicalFlags_doubleQuotes;
                    if (c3 < bArr.length && bArr[c3] == 4) {
                    }
                    i10 = -1;
                    c2 = c3;
                    if (i11 != -1) {
                    }
                }
            }
        }
        if (i3 > 0) {
            int i14 = i + i3;
            if (i14 > this.buf.length) {
                expandCapacity(i14);
            }
            this.count = i14;
            if (i3 == 1) {
                if (c2 == 8232) {
                    int i15 = i12 + 1;
                    char[] cArr3 = this.buf;
                    System.arraycopy(cArr3, i15, cArr3, i12 + 6, (i9 - i12) - 1);
                    char[] cArr4 = this.buf;
                    cArr4[i12] = DinamicTokenizer.TokenESC;
                    cArr4[i15] = 'u';
                    cArr4[i12 + 2] = '2';
                    cArr4[i12 + 3] = '0';
                    cArr4[i12 + 4] = '2';
                    cArr4[i12 + 5] = '8';
                } else if (c2 == 8233) {
                    int i16 = i12 + 1;
                    char[] cArr5 = this.buf;
                    System.arraycopy(cArr5, i16, cArr5, i12 + 6, (i9 - i12) - 1);
                    char[] cArr6 = this.buf;
                    cArr6[i12] = DinamicTokenizer.TokenESC;
                    cArr6[i16] = 'u';
                    cArr6[i12 + 2] = '2';
                    cArr6[i12 + 3] = '0';
                    cArr6[i12 + 4] = '2';
                    cArr6[i12 + 5] = '9';
                } else if (c2 == '(' || c2 == ')' || c2 == '<' || c2 == '>') {
                    int i17 = i12 + 1;
                    char[] cArr7 = this.buf;
                    System.arraycopy(cArr7, i17, cArr7, i12 + 6, (i9 - i12) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i12] = DinamicTokenizer.TokenESC;
                    cArr8[i17] = 'u';
                    char[] cArr9 = IOUtils.DIGITS;
                    cArr8[i12 + 2] = cArr9[(c2 >>> '\f') & 15];
                    cArr8[i12 + 3] = cArr9[(c2 >>> '\b') & 15];
                    cArr8[i12 + 4] = cArr9[(c2 >>> 4) & 15];
                    cArr8[i12 + 5] = cArr9[c2 & 15];
                } else {
                    byte[] bArr2 = IOUtils.specicalFlags_doubleQuotes;
                    if (c2 < bArr2.length && bArr2[c2] == 4) {
                        int i18 = i12 + 1;
                        char[] cArr10 = this.buf;
                        System.arraycopy(cArr10, i18, cArr10, i12 + 6, (i9 - i12) - 1);
                        char[] cArr11 = this.buf;
                        cArr11[i12] = DinamicTokenizer.TokenESC;
                        cArr11[i18] = 'u';
                        char[] cArr12 = IOUtils.DIGITS;
                        cArr11[i12 + 2] = cArr12[(c2 >>> '\f') & 15];
                        cArr11[i12 + 3] = cArr12[(c2 >>> '\b') & 15];
                        cArr11[i12 + 4] = cArr12[(c2 >>> 4) & 15];
                        cArr11[i12 + 5] = cArr12[c2 & 15];
                    } else {
                        int i19 = i12 + 1;
                        char[] cArr13 = this.buf;
                        System.arraycopy(cArr13, i19, cArr13, i12 + 2, (i9 - i12) - 1);
                        char[] cArr14 = this.buf;
                        cArr14[i12] = DinamicTokenizer.TokenESC;
                        cArr14[i19] = IOUtils.replaceChars[c2];
                    }
                }
            } else if (i3 > 1) {
                for (int i20 = i11 - i8; i20 < str2.length(); i20++) {
                    char cCharAt = str2.charAt(i20);
                    if (this.browserSecure) {
                        if (cCharAt != '(' && cCharAt != ')') {
                            if (cCharAt == '<' || cCharAt == '>') {
                            }
                        }
                        char[] cArr15 = this.buf;
                        cArr15[i11] = DinamicTokenizer.TokenESC;
                        cArr15[i11 + 1] = 'u';
                        char[] cArr16 = IOUtils.DIGITS;
                        cArr15[i11 + 2] = cArr16[(cCharAt >>> '\f') & 15];
                        cArr15[i11 + 3] = cArr16[(cCharAt >>> '\b') & 15];
                        int i21 = i11 + 5;
                        cArr15[i11 + 4] = cArr16[(cCharAt >>> 4) & 15];
                        i11 += 6;
                        cArr15[i21] = cArr16[cCharAt & 15];
                    }
                    byte[] bArr3 = IOUtils.specicalFlags_doubleQuotes;
                    if ((cCharAt < bArr3.length && bArr3[cCharAt] != 0) || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        char[] cArr17 = this.buf;
                        int i22 = i11 + 1;
                        cArr17[i11] = DinamicTokenizer.TokenESC;
                        if (bArr3[cCharAt] == 4) {
                            cArr17[i22] = 'u';
                            char[] cArr18 = IOUtils.DIGITS;
                            cArr17[i11 + 2] = cArr18[(cCharAt >>> '\f') & 15];
                            cArr17[i11 + 3] = cArr18[(cCharAt >>> '\b') & 15];
                            int i23 = i11 + 5;
                            cArr17[i11 + 4] = cArr18[(cCharAt >>> 4) & 15];
                            i11 += 6;
                            cArr17[i23] = cArr18[cCharAt & 15];
                        } else {
                            i11 += 2;
                            cArr17[i22] = IOUtils.replaceChars[cCharAt];
                        }
                    } else if (cCharAt == 8232 || cCharAt == 8233) {
                        char[] cArr19 = this.buf;
                        cArr19[i11] = DinamicTokenizer.TokenESC;
                        cArr19[i11 + 1] = 'u';
                        char[] cArr20 = IOUtils.DIGITS;
                        cArr19[i11 + 2] = cArr20[(cCharAt >>> '\f') & 15];
                        cArr19[i11 + 3] = cArr20[(cCharAt >>> '\b') & 15];
                        int i24 = i11 + 5;
                        cArr19[i11 + 4] = cArr20[(cCharAt >>> 4) & 15];
                        i11 += 6;
                        cArr19[i24] = cArr20[cCharAt & 15];
                    } else {
                        this.buf[i11] = cCharAt;
                        i11++;
                    }
                }
            }
        }
        this.buf[this.count - 1] = Typography.quote;
    }

    public void writeFieldValueStringWithDoubleQuote(char c, String str, String str2) {
        int length = str.length();
        int i = this.count;
        int length2 = str2.length();
        int i2 = i + length + length2 + 6;
        if (i2 > this.buf.length) {
            if (this.writer != null) {
                write(c);
                writeStringWithDoubleQuote(str, ':');
                writeStringWithDoubleQuote(str2, (char) 0);
                return;
            }
            expandCapacity(i2);
        }
        char[] cArr = this.buf;
        int i3 = this.count;
        cArr[i3] = c;
        int i4 = i3 + 2;
        int i5 = i4 + length;
        cArr[i3 + 1] = Typography.quote;
        str.getChars(0, length, cArr, i4);
        this.count = i2;
        char[] cArr2 = this.buf;
        cArr2[i5] = Typography.quote;
        cArr2[i5 + 1] = ':';
        cArr2[i5 + 2] = Typography.quote;
        str2.getChars(0, length2, cArr2, i5 + 3);
        this.buf[this.count - 1] = Typography.quote;
    }

    public void writeFieldValue(char c, String str, Enum<?> r4) {
        if (r4 == null) {
            write(c);
            writeFieldName(str);
            writeNull();
        } else if (this.writeEnumUsingName && !this.writeEnumUsingToString) {
            writeEnumFieldValue(c, str, r4.name());
        } else if (this.writeEnumUsingToString) {
            writeEnumFieldValue(c, str, r4.toString());
        } else {
            writeFieldValue(c, str, r4.ordinal());
        }
    }

    private void writeEnumFieldValue(char c, String str, String str2) {
        if (this.useSingleQuotes) {
            writeFieldValue(c, str, str2);
        } else {
            writeFieldValueStringWithDoubleQuote(c, str, str2);
        }
    }

    public void writeFieldValue(char c, String str, BigDecimal bigDecimal) {
        String string;
        write(c);
        writeFieldName(str);
        if (bigDecimal == null) {
            writeNull();
            return;
        }
        int iScale = bigDecimal.scale();
        if (isEnabled(SerializerFeature.WriteBigDecimalAsPlain) && iScale >= -100 && iScale < 100) {
            string = bigDecimal.toPlainString();
        } else {
            string = bigDecimal.toString();
        }
        write(string);
    }

    public void writeString(String str, char c) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(str);
            write(c);
        } else {
            writeStringWithDoubleQuote(str, c);
        }
    }

    public void writeString(String str) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(str);
        } else {
            writeStringWithDoubleQuote(str, (char) 0);
        }
    }

    public void writeString(char[] cArr) {
        if (this.useSingleQuotes) {
            writeStringWithSingleQuote(cArr);
        } else {
            writeStringWithDoubleQuote(new String(cArr), (char) 0);
        }
    }

    public void writeStringWithSingleQuote(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = str.length();
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.buf;
        cArr[i4] = DinamicTokenizer.TokenSQ;
        str.getChars(0, length, cArr, i5);
        this.count = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.buf[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr2 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.buf;
            cArr3[i7] = DinamicTokenizer.TokenESC;
            cArr3[i10] = IOUtils.replaceChars[c];
        } else if (i > 1) {
            char[] cArr4 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.buf;
            cArr5[i7] = DinamicTokenizer.TokenESC;
            cArr5[i11] = IOUtils.replaceChars[c];
            int i12 = i6 + 1;
            for (int i13 = i7 - 1; i13 >= i5; i13--) {
                char c3 = this.buf[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.buf;
                    cArr7[i13] = DinamicTokenizer.TokenESC;
                    cArr7[i14] = IOUtils.replaceChars[c3];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = DinamicTokenizer.TokenSQ;
    }

    public void writeStringWithSingleQuote(char[] cArr) {
        int i = 0;
        if (cArr == null) {
            int i2 = this.count + 4;
            if (i2 > this.buf.length) {
                expandCapacity(i2);
            }
            "null".getChars(0, 4, this.buf, this.count);
            this.count = i2;
            return;
        }
        int length = cArr.length;
        int i3 = this.count + length + 2;
        if (i3 > this.buf.length) {
            if (this.writer != null) {
                write(39);
                while (i < cArr.length) {
                    char c = cArr[i];
                    if (c <= '\r' || c == '\\' || c == '\'' || (c == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.replaceChars[c]);
                    } else {
                        write(c);
                    }
                    i++;
                }
                write(39);
                return;
            }
            expandCapacity(i3);
        }
        int i4 = this.count;
        int i5 = i4 + 1;
        int i6 = length + i5;
        char[] cArr2 = this.buf;
        cArr2[i4] = DinamicTokenizer.TokenSQ;
        System.arraycopy(cArr, 0, cArr2, i5, cArr.length);
        this.count = i3;
        int i7 = -1;
        char c2 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c3 = this.buf[i8];
            if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c2 = c3;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.buf.length) {
            expandCapacity(i9);
        }
        this.count = i9;
        if (i == 1) {
            char[] cArr3 = this.buf;
            int i10 = i7 + 1;
            System.arraycopy(cArr3, i10, cArr3, i7 + 2, (i6 - i7) - 1);
            char[] cArr4 = this.buf;
            cArr4[i7] = DinamicTokenizer.TokenESC;
            cArr4[i10] = IOUtils.replaceChars[c2];
        } else if (i > 1) {
            char[] cArr5 = this.buf;
            int i11 = i7 + 1;
            System.arraycopy(cArr5, i11, cArr5, i7 + 2, (i6 - i7) - 1);
            char[] cArr6 = this.buf;
            cArr6[i7] = DinamicTokenizer.TokenESC;
            cArr6[i11] = IOUtils.replaceChars[c2];
            int i12 = i6 + 1;
            for (int i13 = i7 - 1; i13 >= i5; i13--) {
                char c4 = this.buf[i13];
                if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && isEnabled(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr7 = this.buf;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr7, i14, cArr7, i13 + 2, (i12 - i13) - 1);
                    char[] cArr8 = this.buf;
                    cArr8[i13] = DinamicTokenizer.TokenESC;
                    cArr8[i14] = IOUtils.replaceChars[c4];
                    i12++;
                }
            }
        }
        this.buf[this.count - 1] = DinamicTokenizer.TokenSQ;
    }

    public void writeFieldName(String str) {
        writeFieldName(str, false);
    }

    public void writeFieldName(String str, boolean z) {
        if (str == null) {
            write("null:");
            return;
        }
        if (this.useSingleQuotes) {
            if (this.quoteFieldNames) {
                writeStringWithSingleQuote(str);
                write(58);
                return;
            } else {
                writeKeyWithSingleQuoteIfHasSpecial(str);
                return;
            }
        }
        if (this.quoteFieldNames) {
            writeStringWithDoubleQuote(str, ':');
            return;
        }
        int i = 0;
        boolean z2 = str.length() == 0;
        while (true) {
            if (i < str.length()) {
                char cCharAt = str.charAt(i);
                if ((cCharAt < '@' && (this.sepcialBits & (1 << cCharAt)) != 0) || cCharAt == '\\') {
                    break;
                } else {
                    i++;
                }
            } else if (!z2) {
                write(str);
                write(58);
                return;
            }
        }
        writeStringWithDoubleQuote(str, ':');
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        byte[] bArr = IOUtils.specicalFlags_singleQuotes;
        int length = str.length();
        boolean z = true;
        int i = this.count + length + 1;
        int i2 = 0;
        if (i > this.buf.length) {
            if (this.writer != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        char cCharAt = str.charAt(i3);
                        if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                            break;
                        } else {
                            i3++;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    write(39);
                }
                while (i2 < length) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < bArr.length && bArr[cCharAt2] != 0) {
                        write(92);
                        write(IOUtils.replaceChars[cCharAt2]);
                    } else {
                        write(cCharAt2);
                    }
                    i2++;
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
            expandCapacity(i);
        }
        if (length == 0) {
            int i4 = this.count;
            if (i4 + 3 > this.buf.length) {
                expandCapacity(i4 + 3);
            }
            char[] cArr = this.buf;
            int i5 = this.count;
            cArr[i5] = DinamicTokenizer.TokenSQ;
            cArr[i5 + 1] = DinamicTokenizer.TokenSQ;
            this.count = i5 + 3;
            cArr[i5 + 2] = ':';
            return;
        }
        int i6 = this.count;
        int i7 = i6 + length;
        str.getChars(0, length, this.buf, i6);
        this.count = i;
        int i8 = i6;
        boolean z2 = false;
        while (i8 < i7) {
            char[] cArr2 = this.buf;
            char c = cArr2[i8];
            if (c < bArr.length && bArr[c] != 0) {
                if (!z2) {
                    i += 3;
                    if (i > cArr2.length) {
                        expandCapacity(i);
                    }
                    this.count = i;
                    char[] cArr3 = this.buf;
                    int i9 = i8 + 1;
                    System.arraycopy(cArr3, i9, cArr3, i8 + 3, (i7 - i8) - 1);
                    char[] cArr4 = this.buf;
                    System.arraycopy(cArr4, i2, cArr4, 1, i8);
                    char[] cArr5 = this.buf;
                    cArr5[i6] = DinamicTokenizer.TokenSQ;
                    cArr5[i9] = DinamicTokenizer.TokenESC;
                    i8 += 2;
                    cArr5[i8] = IOUtils.replaceChars[c];
                    i7 += 2;
                    cArr5[this.count - 2] = DinamicTokenizer.TokenSQ;
                    z2 = true;
                } else {
                    i++;
                    if (i > cArr2.length) {
                        expandCapacity(i);
                    }
                    this.count = i;
                    char[] cArr6 = this.buf;
                    int i10 = i8 + 1;
                    System.arraycopy(cArr6, i10, cArr6, i8 + 2, i7 - i8);
                    char[] cArr7 = this.buf;
                    cArr7[i8] = DinamicTokenizer.TokenESC;
                    cArr7[i10] = IOUtils.replaceChars[c];
                    i7++;
                    i8 = i10;
                }
            }
            i8++;
            i2 = 0;
        }
        this.buf[i - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.writer;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.buf, 0, this.count);
            this.writer.flush();
            this.count = 0;
        } catch (IOException e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    public void reset() {
        this.count = 0;
    }
}
