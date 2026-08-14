package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.internal.trove.map.hash.TLongIntHashMap;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONWriterJSONB extends JSONWriter {
    public byte[] bytes;
    public final JSONFactory.CacheItem cacheItem;
    public long rootTypeNameHash;
    public int symbolIndex;
    public TLongIntHashMap symbols;
    public static final BigInteger BIGINT_INT32_MIN = BigInteger.valueOf(-2147483648L);
    public static final BigInteger BIGINT_INT32_MAX = BigInteger.valueOf(2147483647L);
    public static final BigInteger BIGINT_INT64_MIN = BigInteger.valueOf(Long.MIN_VALUE);
    public static final BigInteger BIGINT_INT64_MAX = BigInteger.valueOf(LongCompanionObject.MAX_VALUE);

    public static int sizeOfInt(int i) {
        if (i >= -16 && i <= 47) {
            return 1;
        }
        if (i < -2048 || i > 2047) {
            return (i < -262144 || i > 262143) ? 5 : 3;
        }
        return 2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void endArray() {
    }

    public JSONWriterJSONB(JSONWriter.Context context, SymbolTable symbolTable) {
        super(context, symbolTable, true, StandardCharsets.UTF_8);
        JSONFactory.CacheItem[] cacheItemArr = JSONFactory.CACHE_ITEMS;
        JSONFactory.CacheItem cacheItem = cacheItemArr[System.identityHashCode(Thread.currentThread()) & (cacheItemArr.length - 1)];
        this.cacheItem = cacheItem;
        byte[] andSet = JSONFactory.BYTES_UPDATER.getAndSet(cacheItem, null);
        this.bytes = andSet == null ? new byte[8192] : andSet;
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr = this.bytes;
        if (bArr.length < 1048576) {
            JSONFactory.BYTES_UPDATER.lazySet(this.cacheItem, bArr);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeAny(Object obj) {
        if (obj == null) {
            writeNull();
            return;
        }
        boolean z = (this.context.features & JSONWriter.Feature.FieldBased.mask) != 0;
        Class<?> cls = obj.getClass();
        ObjectWriter objectWriter = this.context.provider.getObjectWriter(cls, cls, z);
        if (isBeanToArray()) {
            objectWriter.writeArrayMappingJSONB(this, obj, null, null, 0L);
        } else {
            objectWriter.writeJSONB(this, obj, null, null, 0L);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startObject() {
        this.level++;
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        this.bytes[i] = -90;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void endObject() {
        this.level--;
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        this.bytes[i] = -91;
        this.off = i + 1;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startArray() {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void startArray(int i) {
        int i2 = this.off;
        if (i2 == this.bytes.length) {
            ensureCapacity(i2 + 1);
        }
        byte[] bArr = this.bytes;
        boolean z = i <= 15;
        bArr[i2] = z ? (byte) (i - 108) : (byte) -92;
        this.off = i2 + 1;
        if (z) {
            return;
        }
        writeInt32(i);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(byte b) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = b;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeChar(char c) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -112;
        writeInt32(c);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeName(String str) {
        writeString(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNull() {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -81;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeStringNull() {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -81;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeComma() {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write0(char c) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2, boolean z) {
        if (cArr == null) {
            writeNull();
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (cArr[i3 + i] > 255) {
                writeString(new String(cArr, i, i2));
                return;
            }
        }
        if (i2 <= 47) {
            byte[] bArr = this.bytes;
            int i4 = this.off;
            this.off = i4 + 1;
            bArr[i4] = (byte) (i2 + 73);
        } else {
            byte[] bArr2 = this.bytes;
            int i5 = this.off;
            this.off = i5 + 1;
            bArr2[i5] = 121;
            writeInt32(i2);
        }
        for (int i6 = 0; i6 < i2; i6++) {
            byte[] bArr3 = this.bytes;
            int i7 = this.off;
            this.off = i7 + 1;
            bArr3[i7] = (byte) cArr[i + i6];
        }
    }

    public static void putStringSizeSmall(byte[] bArr, int i, int i2) {
        bArr[i] = 121;
        bArr[i + 1] = (byte) ((i2 >> 8) + 56);
        bArr[i + 2] = (byte) i2;
    }

    public static int putStringSizeLarge(byte[] bArr, int i, int i2) {
        if (i2 <= 262143) {
            bArr[i] = 121;
            putInt3(bArr, i + 1, i2);
            return 4;
        }
        bArr[i] = 121;
        bArr[i + 1] = 72;
        bArr[i + 2] = (byte) (i2 >>> 24);
        bArr[i + 3] = (byte) (i2 >>> 16);
        bArr[i + 4] = (byte) (i2 >>> 8);
        bArr[i + 5] = (byte) i2;
        return 6;
    }

    public void writeString(char[] cArr) {
        boolean z;
        int iWriteInt32;
        int iPutStringSizeLarge;
        boolean z2;
        if (cArr == null) {
            writeNull();
            return;
        }
        int i = this.off;
        int length = cArr.length;
        int i2 = 0;
        if (cArr.length < 47) {
            int i3 = i + 1;
            int i4 = i3 + length;
            if (i4 - this.bytes.length > 0) {
                ensureCapacity(i4);
            }
            this.bytes[i] = (byte) (length + 73);
            int i5 = 0;
            while (true) {
                if (i5 >= cArr.length) {
                    z2 = true;
                    break;
                }
                char c = cArr[i5];
                if (c > 255) {
                    z2 = false;
                    break;
                } else {
                    this.bytes[i3] = (byte) c;
                    i5++;
                    i3++;
                }
            }
            if (z2) {
                this.off = i3;
                return;
            } else {
                z = z2;
                i = this.off;
            }
        } else {
            z = true;
        }
        int length2 = cArr.length & (-4);
        int i6 = 0;
        while (i6 < length2) {
            char c2 = cArr[i6];
            char c3 = cArr[i6 + 1];
            char c4 = cArr[i6 + 2];
            char c5 = cArr[i6 + 3];
            if (c2 > 255 || c3 > 255 || c4 > 255 || c5 > 255) {
                z = false;
                break;
            }
            i6 += 4;
        }
        if (z) {
            while (true) {
                if (i6 >= cArr.length) {
                    break;
                }
                if (cArr[i6] > 255) {
                    z = false;
                    break;
                }
                i6++;
            }
        }
        int i7 = (z ? length : length * 3) + i + 6;
        if (i7 - this.bytes.length > 0) {
            ensureCapacity(i7);
        }
        if (z) {
            if (length <= 47) {
                iPutStringSizeLarge = i + 1;
                this.bytes[i] = (byte) (length + 73);
            } else if (length <= 2047) {
                putStringSizeSmall(this.bytes, i, length);
                iPutStringSizeLarge = i + 3;
            } else {
                iPutStringSizeLarge = i + putStringSizeLarge(this.bytes, i, length);
            }
            while (i2 < cArr.length) {
                this.bytes[iPutStringSizeLarge] = (byte) cArr[i2];
                i2++;
                iPutStringSizeLarge++;
            }
        } else {
            int length3 = cArr.length * 3;
            int iSizeOfInt = sizeOfInt(length3);
            ensureCapacity(length3 + i + iSizeOfInt + 1);
            int i8 = i + iSizeOfInt + 1;
            int iEncodeUTF8 = ((IOUtils.encodeUTF8(cArr, 0, cArr.length, this.bytes, i8) - i) - iSizeOfInt) - 1;
            int iSizeOfInt2 = sizeOfInt(iEncodeUTF8);
            if (iSizeOfInt != iSizeOfInt2) {
                byte[] bArr = this.bytes;
                System.arraycopy(bArr, i8, bArr, iSizeOfInt2 + i + 1, iEncodeUTF8);
            }
            byte[] bArr2 = this.bytes;
            int i9 = i + 1;
            bArr2[i] = 122;
            if (iEncodeUTF8 >= -16 && iEncodeUTF8 <= 47) {
                iWriteInt32 = i + 2;
                bArr2[i9] = (byte) iEncodeUTF8;
            } else if (iEncodeUTF8 >= -2048 && iEncodeUTF8 <= 2047) {
                bArr2[i9] = (byte) ((iEncodeUTF8 >> 8) + 56);
                bArr2[i + 2] = (byte) iEncodeUTF8;
                iWriteInt32 = i + 3;
            } else {
                iWriteInt32 = writeInt32(bArr2, i9, iEncodeUTF8) + i9;
            }
            iPutStringSizeLarge = iWriteInt32 + iEncodeUTF8;
        }
        this.off = iPutStringSizeLarge;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(char[] cArr, int i, int i2) {
        boolean z;
        if (cArr == null) {
            writeNull();
            return;
        }
        if (i2 < 47) {
            int i3 = this.off;
            int i4 = i3 + 1 + i2;
            if (i4 - this.bytes.length > 0) {
                ensureCapacity(i4);
            }
            byte[] bArr = this.bytes;
            int i5 = this.off;
            this.off = i5 + 1;
            bArr[i5] = (byte) (i2 + 73);
            int i6 = i;
            while (true) {
                if (i6 >= i2) {
                    z = true;
                    break;
                }
                char c = cArr[i6];
                if (c > 255) {
                    z = false;
                    break;
                }
                byte[] bArr2 = this.bytes;
                int i7 = this.off;
                this.off = i7 + 1;
                bArr2[i7] = (byte) c;
                i6++;
            }
            if (z) {
                return;
            } else {
                this.off = i3;
            }
        } else {
            z = true;
        }
        int length = cArr.length & (-4);
        while (i < length) {
            char c2 = cArr[i];
            char c3 = cArr[i + 1];
            char c4 = cArr[i + 2];
            char c5 = cArr[i + 3];
            if (c2 > 255 || c3 > 255 || c4 > 255 || c5 > 255) {
                z = false;
                break;
            }
            i += 4;
        }
        if (z) {
            while (true) {
                if (i >= cArr.length) {
                    break;
                }
                if (cArr[i] > 255) {
                    z = false;
                    break;
                }
                i++;
            }
        }
        int i8 = (z ? i2 : i2 * 3) + this.off + 6;
        if (i8 - this.bytes.length > 0) {
            ensureCapacity(i8);
        }
        if (z) {
            if (i2 <= 47) {
                byte[] bArr3 = this.bytes;
                int i9 = this.off;
                this.off = i9 + 1;
                bArr3[i9] = (byte) (i2 + 73);
            } else if (i2 <= 2047) {
                byte[] bArr4 = this.bytes;
                int i10 = this.off;
                bArr4[i10] = 121;
                bArr4[i10 + 1] = (byte) ((i2 >> 8) + 56);
                this.off = i10 + 3;
                bArr4[i10 + 2] = (byte) i2;
            } else {
                byte[] bArr5 = this.bytes;
                int i11 = this.off;
                this.off = i11 + 1;
                bArr5[i11] = 121;
                writeInt32(i2);
            }
            for (char c6 : cArr) {
                byte[] bArr6 = this.bytes;
                int i12 = this.off;
                this.off = i12 + 1;
                bArr6[i12] = (byte) c6;
            }
            return;
        }
        int length2 = cArr.length * 3;
        int iSizeOfInt = sizeOfInt(length2);
        ensureCapacity(this.off + length2 + iSizeOfInt + 1);
        int iEncodeUTF8 = ((IOUtils.encodeUTF8(cArr, 0, cArr.length, this.bytes, (this.off + iSizeOfInt) + 1) - this.off) - iSizeOfInt) - 1;
        int iSizeOfInt2 = sizeOfInt(iEncodeUTF8);
        if (iSizeOfInt != iSizeOfInt2) {
            byte[] bArr7 = this.bytes;
            int i13 = this.off;
            System.arraycopy(bArr7, iSizeOfInt + i13 + 1, bArr7, i13 + iSizeOfInt2 + 1, iEncodeUTF8);
        }
        byte[] bArr8 = this.bytes;
        int i14 = this.off;
        int i15 = i14 + 1;
        this.off = i15;
        bArr8[i14] = 122;
        if (iEncodeUTF8 >= -16 && iEncodeUTF8 <= 47) {
            this.off = i14 + 2;
            bArr8[i15] = (byte) iEncodeUTF8;
        } else if (iEncodeUTF8 >= -2048 && iEncodeUTF8 <= 2047) {
            bArr8[i15] = (byte) ((iEncodeUTF8 >> 8) + 56);
            this.off = i14 + 3;
            bArr8[i14 + 2] = (byte) iEncodeUTF8;
        } else {
            writeInt32(iEncodeUTF8);
        }
        this.off += iEncodeUTF8;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(String[] strArr) {
        if (strArr == null) {
            writeArrayNull();
            return;
        }
        startArray(strArr.length);
        for (String str : strArr) {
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
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeSymbol(String str) {
        if (str == null) {
            writeNull();
        } else {
            writeString(str);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeTypeName(String str) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -110;
        long jHashCode64 = Fnv.hashCode64(str);
        TLongIntHashMap tLongIntHashMap = this.symbols;
        int i3 = tLongIntHashMap != null ? tLongIntHashMap.get(jHashCode64) : -1;
        if (i3 == -1) {
            if (this.symbols == null) {
                this.symbols = new TLongIntHashMap();
            }
            TLongIntHashMap tLongIntHashMap2 = this.symbols;
            int i4 = this.symbolIndex;
            this.symbolIndex = i4 + 1;
            tLongIntHashMap2.put(jHashCode64, i4);
            writeString(str);
            writeInt32(i4);
            return;
        }
        int i5 = this.off;
        if (i5 == this.bytes.length) {
            ensureCapacity(i5 + 1);
        }
        writeInt32(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean writeTypeName(byte[] bArr, long j) {
        int iPutIfAbsent;
        boolean z;
        if (this.rootTypeNameHash != j) {
            TLongIntHashMap tLongIntHashMap = this.symbols;
            if (tLongIntHashMap != null) {
                iPutIfAbsent = tLongIntHashMap.putIfAbsent(j, this.symbolIndex);
                int i = this.symbolIndex;
                if (iPutIfAbsent == i) {
                    this.symbolIndex = i + 1;
                }
            } else {
                int i2 = this.symbolIndex;
                this.symbolIndex = i2 + 1;
                if (i2 == 0) {
                    this.rootTypeNameHash = j;
                }
                if (i2 != 0 || (this.context.features & JSONWriter.Feature.WriteNameAsSymbol.mask) != 0) {
                    this.symbols = new TLongIntHashMap(j, i2);
                }
                iPutIfAbsent = i2;
            }
            z = false;
            if (!z) {
                writeTypeNameSymbol(-iPutIfAbsent);
                return false;
            }
            int i3 = this.off;
            int length = i3 + 2 + bArr.length;
            if (length > this.bytes.length) {
                ensureCapacity(length);
            }
            byte[] bArr2 = this.bytes;
            int i4 = i3 + 1;
            bArr2[i3] = -110;
            System.arraycopy(bArr, 0, bArr2, i4, bArr.length);
            int length2 = i4 + bArr.length;
            if (iPutIfAbsent >= -16 && iPutIfAbsent <= 47) {
                bArr2[length2] = (byte) iPutIfAbsent;
                this.off = length2 + 1;
            } else {
                this.off = length2;
                writeInt32(iPutIfAbsent);
            }
            return false;
        }
        iPutIfAbsent = 0;
        z = true;
        if (!z) {
        }
    }

    public final boolean writeTypeNameSymbol(int i) {
        int i2 = this.off;
        int i3 = i2 + 2;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        this.bytes[i2] = -110;
        this.off = i2 + 1;
        writeInt32(-i);
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(List<String> list) {
        if (list == null) {
            writeArrayNull();
            return;
        }
        int size = list.size();
        startArray(size);
        for (int i = 0; i < size; i++) {
            writeString(list.get(i));
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeString(String str) {
        if (str == null) {
            writeNull();
        } else {
            writeString(str.toCharArray());
        }
    }

    public void ensureCapacity(int i) {
        byte[] bArr = this.bytes;
        if (i >= bArr.length) {
            int length = bArr.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i > this.maxArraySize) {
                throw new OutOfMemoryError();
            }
            this.bytes = Arrays.copyOf(bArr, i);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeMillis(long j) {
        int i = this.off;
        int i2 = i + 9;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        if (j % 1000 == 0) {
            long j2 = j / 1000;
            if (j2 >= -2147483648L && j2 <= 2147483647L) {
                int i3 = (int) j2;
                bArr[i] = -84;
                bArr[i + 1] = (byte) (i3 >>> 24);
                bArr[i + 2] = (byte) (i3 >>> 16);
                bArr[i + 3] = (byte) (i3 >>> 8);
                bArr[i + 4] = (byte) i3;
                this.off = i + 5;
                return;
            }
            if (j2 % 60 == 0) {
                long j3 = j2 / 60;
                if (j3 >= -2147483648L && j3 <= 2147483647L) {
                    int i4 = (int) j3;
                    bArr[i] = -83;
                    bArr[i + 1] = (byte) (i4 >>> 24);
                    bArr[i + 2] = (byte) (i4 >>> 16);
                    bArr[i + 3] = (byte) (i4 >>> 8);
                    bArr[i + 4] = (byte) i4;
                    this.off = i + 5;
                    return;
                }
            }
        }
        bArr[i] = -85;
        bArr[i + 1] = (byte) (j >>> 56);
        bArr[i + 2] = (byte) (j >>> 48);
        bArr[i + 3] = (byte) (j >>> 40);
        bArr[i + 4] = (byte) (j >>> 32);
        bArr[i + 5] = (byte) (j >>> 24);
        bArr[i + 6] = (byte) (j >>> 16);
        bArr[i + 7] = (byte) (j >>> 8);
        bArr[i + 8] = (byte) j;
        this.off = i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt64(long j) {
        int i = 9;
        int i2 = this.off + 9;
        if (i2 > this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        int i3 = this.off;
        if (j >= -8 && j <= 15) {
            bArr[i3] = (byte) (j - 32);
            i = 1;
        } else if (j >= -2048 && j <= 2047) {
            bArr[i3] = (byte) ((j >> 8) - 48);
            bArr[i3 + 1] = (byte) j;
            i = 2;
        } else if (j >= -262144 && j <= 262143) {
            putLong3(bArr, i3, (int) j);
            i = 3;
        } else if (j >= -2147483648L && j <= 2147483647L) {
            bArr[i3] = -65;
            putInt(bArr, i3 + 1, (int) j);
            i = 5;
        } else {
            bArr[i3] = -66;
            putLong(bArr, i3 + 1, j);
        }
        this.off = i3 + i;
    }

    public static void putLong3(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) ((i2 >> 16) - 60);
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt64(long[] jArr) {
        int iWriteInt32;
        if (jArr == null) {
            writeArrayNull();
            return;
        }
        int length = jArr.length;
        int i = this.off;
        int length2 = (jArr.length * 9) + i + 5;
        if (length2 >= this.bytes.length) {
            ensureCapacity(length2);
        }
        byte[] bArr = this.bytes;
        if (length <= 15) {
            iWriteInt32 = i + 1;
            bArr[i] = (byte) (length - 108);
        } else {
            bArr[i] = -92;
            iWriteInt32 = i + writeInt32(bArr, i + 1, length) + 1;
        }
        for (long j : jArr) {
            if (j >= -16 && j <= 47) {
                bArr[iWriteInt32] = (byte) j;
                iWriteInt32++;
            } else if (j >= -2048 && j <= 2047) {
                bArr[iWriteInt32] = (byte) ((j >> 8) - 48);
                bArr[iWriteInt32 + 1] = (byte) j;
                iWriteInt32 += 2;
            } else if (j >= -262144 && j <= 262143) {
                putLong3(bArr, iWriteInt32, (int) j);
                iWriteInt32 += 3;
            } else if (j >= -2147483648L && j <= 2147483647L) {
                bArr[iWriteInt32] = -65;
                putInt(bArr, iWriteInt32 + 1, (int) j);
                iWriteInt32 += 5;
            } else {
                bArr[iWriteInt32] = -66;
                putLong(bArr, iWriteInt32 + 1, j);
                iWriteInt32 += 9;
            }
        }
        this.off = iWriteInt32;
    }

    public static void putInt(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 24);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static void putLong(byte[] bArr, int i, long j) {
        bArr[i] = (byte) (j >>> 56);
        bArr[i + 1] = (byte) (j >>> 48);
        bArr[i + 2] = (byte) (j >>> 40);
        bArr[i + 3] = (byte) (j >>> 32);
        bArr[i + 4] = (byte) (j >>> 24);
        bArr[i + 5] = (byte) (j >>> 16);
        bArr[i + 6] = (byte) (j >>> 8);
        bArr[i + 7] = (byte) j;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeFloat(float f) {
        int i = this.off;
        int iWriteInt32 = i + 5;
        if (iWriteInt32 >= this.bytes.length) {
            ensureCapacity(iWriteInt32);
        }
        byte[] bArr = this.bytes;
        int i2 = (int) f;
        if (i2 == f && f >= -262144.0f && f <= 262143.0f) {
            bArr[i] = -74;
            iWriteInt32 = i + writeInt32(bArr, i + 1, i2) + 1;
        } else {
            bArr[i] = -73;
            putInt(bArr, i + 1, Float.floatToIntBits(f));
        }
        this.off = iWriteInt32;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeFloat(float[] fArr) {
        if (fArr == null) {
            writeNull();
            return;
        }
        startArray(fArr.length);
        for (float f : fArr) {
            writeFloat(f);
        }
        endArray();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDouble(double d) {
        if (d == 0.0d) {
            ensureCapacity(this.off + 1);
            byte[] bArr = this.bytes;
            int i = this.off;
            this.off = i + 1;
            bArr[i] = -78;
            return;
        }
        if (d == 1.0d) {
            ensureCapacity(this.off + 1);
            byte[] bArr2 = this.bytes;
            int i2 = this.off;
            this.off = i2 + 1;
            bArr2[i2] = -77;
            return;
        }
        if (d >= -2.147483648E9d && d <= 2.147483647E9d) {
            long j = (long) d;
            if (j == d) {
                ensureCapacity(this.off + 1);
                byte[] bArr3 = this.bytes;
                int i3 = this.off;
                this.off = i3 + 1;
                bArr3[i3] = -76;
                writeInt64(j);
                return;
            }
        }
        int i4 = this.off;
        int i5 = i4 + 9;
        ensureCapacity(i5);
        byte[] bArr4 = this.bytes;
        bArr4[i4] = -75;
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        bArr4[i4 + 1] = (byte) (jDoubleToLongBits >>> 56);
        bArr4[i4 + 2] = (byte) (jDoubleToLongBits >>> 48);
        bArr4[i4 + 3] = (byte) (jDoubleToLongBits >>> 40);
        bArr4[i4 + 4] = (byte) (jDoubleToLongBits >>> 32);
        bArr4[i4 + 5] = (byte) (jDoubleToLongBits >>> 24);
        bArr4[i4 + 6] = (byte) (jDoubleToLongBits >>> 16);
        bArr4[i4 + 7] = (byte) (jDoubleToLongBits >>> 8);
        bArr4[i4 + 8] = (byte) jDoubleToLongBits;
        this.off = i5;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDouble(double[] dArr) {
        if (dArr == null) {
            writeNull();
            return;
        }
        startArray(dArr.length);
        for (double d : dArr) {
            writeDouble(d);
        }
        endArray();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt32(int[] iArr) {
        if (iArr == null) {
            writeArrayNull();
            return;
        }
        int length = iArr.length;
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        if (length <= 15) {
            byte[] bArr = this.bytes;
            int i2 = this.off;
            this.off = i2 + 1;
            bArr[i2] = (byte) (length - 108);
        } else {
            byte[] bArr2 = this.bytes;
            int i3 = this.off;
            this.off = i3 + 1;
            bArr2[i3] = -92;
            writeInt32(length);
        }
        int i4 = this.off;
        int length2 = (iArr.length * 5) + i4;
        if (length2 - this.bytes.length > 0) {
            ensureCapacity(length2);
        }
        byte[] bArr3 = this.bytes;
        for (int i5 : iArr) {
            if (i5 >= -16 && i5 <= 47) {
                bArr3[i4] = (byte) i5;
                i4++;
            } else if (i5 >= -2048 && i5 <= 2047) {
                int i6 = i4 + 1;
                bArr3[i4] = (byte) ((i5 >> 8) + 56);
                i4 += 2;
                bArr3[i6] = (byte) i5;
            } else if (i5 >= -262144 && i5 <= 262143) {
                putInt3(bArr3, i4, i5);
                i4 += 3;
            } else {
                bArr3[i4] = 72;
                putInt(bArr3, i4 + 1, i5);
                i4 += 5;
            }
        }
        this.off = i4;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt8(byte b) {
        int i = this.off;
        int i2 = i + 2;
        if (i2 - this.bytes.length > 0) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        bArr[i] = -67;
        bArr[i + 1] = b;
        this.off = i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt16(short s) {
        int i = this.off;
        int i2 = i + 3;
        if (i2 >= this.bytes.length) {
            ensureCapacity(i2);
        }
        byte[] bArr = this.bytes;
        bArr[i] = -68;
        bArr[i + 1] = (byte) (s >>> 8);
        bArr[i + 2] = (byte) s;
        this.off = i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeEnum(Enum r7) {
        if (r7 == null) {
            writeNull();
            return;
        }
        long j = this.context.features;
        if ((JSONWriter.Feature.WriteEnumUsingToString.mask & j) != 0) {
            writeString(r7.toString());
            return;
        }
        if ((j & JSONWriter.Feature.WriteEnumsUsingName.mask) != 0) {
            writeString(r7.name());
            return;
        }
        int iOrdinal = r7.ordinal();
        if (iOrdinal <= 47) {
            int i = this.off;
            if (i == this.bytes.length) {
                ensureCapacity(i + 1);
            }
            byte[] bArr = this.bytes;
            int i2 = this.off;
            this.off = i2 + 1;
            bArr[i2] = (byte) iOrdinal;
            return;
        }
        writeInt32(iOrdinal);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInt32(int i) {
        int i2 = 5;
        int i3 = this.off + 5;
        if (i3 >= this.bytes.length) {
            ensureCapacity(i3);
        }
        byte[] bArr = this.bytes;
        int i4 = this.off;
        if (i >= -16 && i <= 47) {
            bArr[i4] = (byte) i;
            i2 = 1;
        } else if (i >= -2048 && i <= 2047) {
            bArr[i4] = (byte) ((i >> 8) + 56);
            bArr[i4 + 1] = (byte) i;
            i2 = 2;
        } else if (i >= -262144 && i <= 262143) {
            putInt3(bArr, i4, i);
            i2 = 3;
        } else {
            bArr[i4] = 72;
            putInt(bArr, i4 + 1, i);
        }
        this.off += i2;
    }

    public static void putInt3(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) ((i2 >> 16) + 68);
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) i2;
    }

    public static int writeInt32(byte[] bArr, int i, int i2) {
        if (i2 >= -16 && i2 <= 47) {
            bArr[i] = (byte) i2;
            return 1;
        }
        if (i2 >= -2048 && i2 <= 2047) {
            bArr[i] = (byte) ((i2 >> 8) + 56);
            bArr[i + 1] = (byte) i2;
            return 2;
        }
        if (i2 >= -262144 && i2 <= 262143) {
            putInt3(bArr, i, i2);
            return 3;
        }
        bArr[i] = 72;
        putInt(bArr, i + 1, i2);
        return 5;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeArrayNull() {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        if ((this.context.features & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
            byte[] bArr = this.bytes;
            int i2 = this.off;
            this.off = i2 + 1;
            bArr[i2] = -108;
            return;
        }
        byte[] bArr2 = this.bytes;
        int i3 = this.off;
        this.off = i3 + 1;
        bArr2[i3] = -81;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(String str) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(byte[] bArr) {
        int length = this.off + bArr.length;
        if (length - this.bytes.length > 0) {
            ensureCapacity(length);
        }
        System.arraycopy(bArr, 0, this.bytes, this.off, bArr.length);
        this.off += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(byte[] bArr, long j) {
        boolean z;
        int iPutIfAbsent;
        int i = this.off;
        int length = bArr.length + i + 2;
        if (length >= this.bytes.length) {
            ensureCapacity(length);
        }
        byte[] bArr2 = this.bytes;
        if ((this.context.features & JSONWriter.Feature.WriteNameAsSymbol.mask) == 0) {
            System.arraycopy(bArr, 0, bArr2, i, bArr.length);
            this.off = i + bArr.length;
            return;
        }
        TLongIntHashMap tLongIntHashMap = this.symbols;
        if (tLongIntHashMap != null) {
            iPutIfAbsent = tLongIntHashMap.putIfAbsent(j, this.symbolIndex);
            int i2 = this.symbolIndex;
            z = true;
            if (iPutIfAbsent == i2) {
                this.symbolIndex = i2 + 1;
                z = false;
            }
        } else {
            TLongIntHashMap tLongIntHashMap2 = new TLongIntHashMap();
            this.symbols = tLongIntHashMap2;
            int i3 = this.symbolIndex;
            this.symbolIndex = i3 + 1;
            tLongIntHashMap2.put(j, i3);
            z = false;
            iPutIfAbsent = i3;
        }
        if (!z) {
            int i4 = i + 1;
            bArr2[i] = ByteCompanionObject.MAX_VALUE;
            System.arraycopy(bArr, 0, bArr2, i4, bArr.length);
            int length2 = i4 + bArr.length;
            this.off = length2;
            if (iPutIfAbsent >= -16 && iPutIfAbsent <= 47) {
                this.off = length2 + 1;
                bArr2[length2] = (byte) iPutIfAbsent;
                return;
            } else {
                writeInt32(iPutIfAbsent);
                return;
            }
        }
        int i5 = -iPutIfAbsent;
        int i6 = i + 1;
        bArr2[i] = ByteCompanionObject.MAX_VALUE;
        int i7 = -i5;
        if (i7 >= -16 && i7 <= 47) {
            bArr2[i6] = (byte) i7;
            this.off = i + 2;
        } else {
            this.off = i6;
            writeInt32(i7);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeLocalDateTime(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            writeNull();
            return;
        }
        int i = this.off;
        int i2 = i + 8;
        ensureCapacity(i2);
        byte[] bArr = this.bytes;
        bArr[i] = -88;
        LocalDate localDate = localDateTime.date;
        int i3 = localDate.year;
        bArr[i + 1] = (byte) (i3 >>> 8);
        bArr[i + 2] = (byte) i3;
        bArr[i + 3] = (byte) localDate.monthValue;
        bArr[i + 4] = (byte) localDate.dayOfMonth;
        LocalTime localTime = localDateTime.time;
        bArr[i + 5] = localTime.hour;
        bArr[i + 6] = localTime.minute;
        bArr[i + 7] = localTime.second;
        this.off = i2;
        writeInt32(localTime.nano);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeInstant(long j, int i) {
        ensureCapacity(this.off + 1);
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -82;
        writeInt64(j);
        writeInt32(i);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeUUID(UUID uuid) {
        if (uuid == null) {
            writeNull();
            return;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        int i = this.off;
        int i2 = i + 18;
        ensureCapacity(i2);
        byte[] bArr = this.bytes;
        bArr[i] = -111;
        bArr[i + 1] = 16;
        bArr[i + 2] = (byte) (mostSignificantBits >>> 56);
        bArr[i + 3] = (byte) (mostSignificantBits >>> 48);
        bArr[i + 4] = (byte) (mostSignificantBits >>> 40);
        bArr[i + 5] = (byte) (mostSignificantBits >>> 32);
        bArr[i + 6] = (byte) (mostSignificantBits >>> 24);
        bArr[i + 7] = (byte) (mostSignificantBits >>> 16);
        bArr[i + 8] = (byte) (mostSignificantBits >>> 8);
        bArr[i + 9] = (byte) mostSignificantBits;
        bArr[i + 10] = (byte) (leastSignificantBits >>> 56);
        bArr[i + 11] = (byte) (leastSignificantBits >>> 48);
        bArr[i + 12] = (byte) (leastSignificantBits >>> 40);
        bArr[i + 13] = (byte) (leastSignificantBits >>> 32);
        bArr[i + 14] = (byte) (leastSignificantBits >>> 24);
        bArr[i + 15] = (byte) (leastSignificantBits >>> 16);
        bArr[i + 16] = (byte) (leastSignificantBits >>> 8);
        bArr[i + 17] = (byte) leastSignificantBits;
        this.off = i2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBigInt(BigInteger bigInteger, long j) {
        if (bigInteger == null) {
            writeNull();
            return;
        }
        if (isInt64(bigInteger)) {
            int i = this.off;
            if (i == this.bytes.length) {
                ensureCapacity(i + 1);
            }
            byte[] bArr = this.bytes;
            int i2 = this.off;
            this.off = i2 + 1;
            bArr[i2] = -70;
            writeInt64(bigInteger.longValue());
            return;
        }
        byte[] byteArray = bigInteger.toByteArray();
        ensureCapacity(this.off + 5 + byteArray.length);
        byte[] bArr2 = this.bytes;
        int i3 = this.off;
        this.off = i3 + 1;
        bArr2[i3] = -69;
        writeInt32(byteArray.length);
        System.arraycopy(byteArray, 0, this.bytes, this.off, byteArray.length);
        this.off += byteArray.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBinary(byte[] bArr) {
        if (bArr == null) {
            writeNull();
            return;
        }
        ensureCapacity(this.off + 6 + bArr.length);
        byte[] bArr2 = this.bytes;
        int i = this.off;
        this.off = i + 1;
        bArr2[i] = -111;
        writeInt32(bArr.length);
        System.arraycopy(bArr, 0, this.bytes, this.off, bArr.length);
        this.off += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDecimal(BigDecimal bigDecimal, long j, DecimalFormat decimalFormat) {
        if (bigDecimal == null) {
            writeNull();
            return;
        }
        int iScale = bigDecimal.scale();
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        if (iScale == 0 && isInt64(bigIntegerUnscaledValue)) {
            ensureCapacity(this.off + 1);
            byte[] bArr = this.bytes;
            int i = this.off;
            this.off = i + 1;
            bArr[i] = -72;
            writeInt64(bigIntegerUnscaledValue.longValue());
            return;
        }
        ensureCapacity(this.off + 1);
        byte[] bArr2 = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr2[i2] = -71;
        writeInt32(iScale);
        if (isInt32(bigIntegerUnscaledValue)) {
            writeInt32(bigIntegerUnscaledValue.intValue());
        } else if (isInt64(bigIntegerUnscaledValue)) {
            writeInt64(bigIntegerUnscaledValue.longValue());
        } else {
            writeBigInt(bigIntegerUnscaledValue, 0L);
        }
    }

    public static boolean isInt32(BigInteger bigInteger) {
        return bigInteger.compareTo(BIGINT_INT32_MIN) >= 0 && bigInteger.compareTo(BIGINT_INT32_MAX) <= 0;
    }

    public static boolean isInt64(BigInteger bigInteger) {
        return bigInteger.compareTo(BIGINT_INT64_MIN) >= 0 && bigInteger.compareTo(BIGINT_INT64_MAX) <= 0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBool(boolean z) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = z ? (byte) -79 : (byte) -80;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBool(boolean[] zArr) {
        if (zArr == null) {
            writeNull();
            return;
        }
        startArray(zArr.length);
        for (boolean z : zArr) {
            writeBool(z);
        }
        endArray();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeReference(String str) {
        int i = this.off;
        if (i == this.bytes.length) {
            ensureCapacity(i + 1);
        }
        byte[] bArr = this.bytes;
        int i2 = this.off;
        this.off = i2 + 1;
        bArr[i2] = -109;
        if (str == this.lastReference) {
            writeString("#-1");
        } else {
            writeString(str);
        }
        this.lastReference = str;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime14(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.off;
        int i8 = i7 + 8;
        ensureCapacity(i8);
        byte[] bArr = this.bytes;
        bArr[i7] = -88;
        bArr[i7 + 1] = (byte) (i >>> 8);
        bArr[i7 + 2] = (byte) i;
        bArr[i7 + 3] = (byte) i2;
        bArr[i7 + 4] = (byte) i3;
        bArr[i7 + 5] = (byte) i4;
        bArr[i7 + 6] = (byte) i5;
        bArr[i7 + 7] = (byte) i6;
        this.off = i8;
        writeInt32(0);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTime19(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = this.off;
        int i8 = i7 + 8;
        ensureCapacity(i8);
        byte[] bArr = this.bytes;
        bArr[i7] = -88;
        bArr[i7 + 1] = (byte) (i >>> 8);
        bArr[i7 + 2] = (byte) i;
        bArr[i7 + 3] = (byte) i2;
        bArr[i7 + 4] = (byte) i3;
        bArr[i7 + 5] = (byte) i4;
        bArr[i7 + 6] = (byte) i5;
        bArr[i7 + 7] = (byte) i6;
        this.off = i8;
        writeInt32(0);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateTimeISO8601(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD8(int i, int i2, int i3) {
        int i4 = this.off;
        int i5 = i4 + 5;
        ensureCapacity(i5);
        byte[] bArr = this.bytes;
        bArr[i4] = -87;
        bArr[i4 + 1] = (byte) (i >>> 8);
        bArr[i4 + 2] = (byte) i;
        bArr[i4 + 3] = (byte) i2;
        bArr[i4 + 4] = (byte) i3;
        this.off = i5;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeDateYYYMMDD10(int i, int i2, int i3) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeBase64(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeHex(byte[] bArr) {
        writeBinary(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeRaw(char c) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(byte[] bArr) {
        writeRaw(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeNameRaw(char[] cArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void writeColon() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write(List list) {
        if (list == null) {
            writeArrayNull();
            return;
        }
        int size = list.size();
        startArray(size);
        for (int i = 0; i < size; i++) {
            writeAny(list.get(i));
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write(Map map) {
        if (map == null) {
            writeNull();
            return;
        }
        startObject();
        for (Map.Entry entry : map.entrySet()) {
            writeAny(entry.getKey());
            writeAny(entry.getValue());
        }
        endObject();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public void write(JSONObject jSONObject) {
        if (jSONObject == null) {
            writeNull();
            return;
        }
        startObject();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            writeAny(entry.getKey());
            writeAny(entry.getValue());
        }
        endObject();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    public byte[] getBytes() {
        return Arrays.copyOf(this.bytes, this.off);
    }

    public String toString() {
        if (this.bytes.length == 0) {
            return "<empty>";
        }
        JSONReader jSONReaderOfJSONB = JSONReader.ofJSONB(getBytes());
        JSONWriter jSONWriterM1914of = JSONWriter.m1914of();
        try {
            jSONWriterM1914of.writeAny(jSONReaderOfJSONB.readAny());
            return jSONWriterM1914of.toString();
        } catch (Exception unused) {
            return JSONB.typeName(this.bytes[0]) + ", bytes length " + this.off;
        }
    }
}
