package com.alibaba.fastjson2;

import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplInt32Array;
import com.alibaba.fastjson2.reader.ObjectReaderImplInt32ValueArray;
import com.alibaba.fastjson2.reader.ObjectReaderImplInt64Array;
import com.alibaba.fastjson2.reader.ObjectReaderImplInt64ValueArray;
import com.alibaba.fastjson2.reader.ObjectReaderImplStringArray;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.NameCacheEntry;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p1574uc.webview.base.cyclone.BSError;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONReaderJSONB extends JSONReader {
    public static Charset GB18030;
    public final byte[] bytes;
    public final JSONFactory.CacheItem cacheItem;
    public char[] charBuf;
    public final int end;
    public final int length;
    public int strBegin;
    public int strlen;
    public byte strtype;
    public int symbol0Begin;
    public long symbol0Hash;
    public int symbol0Length;
    public byte symbol0StrType;
    public long[] symbols;
    public byte type;
    public byte[] valueBytes;
    public static final long BASE = JDKUtils.UNSAFE.arrayBaseOffset(byte[].class);
    public static final byte[] SHANGHAI_ZONE_ID_NAME_BYTES = JSONB.toBytes("Asia/Shanghai");
    public static final byte[] FIXED_TYPE_SIZE = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 3, 3, 3, 3, 3, 3, 3, 0, 5, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 0, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 9, 5, 0, 0, 1, 1, 1, 0, 0, 0, 9, 0, 5, 0, 0, 0, 0, 3, 2, 9, 5, 3, 3, 3, 3, 3, 3, 3, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfInfinity() {
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfSet() {
        return false;
    }

    public JSONReaderJSONB(JSONReader.Context context, byte[] bArr, int i, int i2) {
        super(context, true);
        this.bytes = bArr;
        this.offset = i;
        this.length = i2;
        this.end = i + i2;
        context.getClass();
        JSONFactory.CacheItem[] cacheItemArr = JSONFactory.CACHE_ITEMS;
        this.cacheItem = cacheItemArr[System.identityHashCode(Thread.currentThread()) & (cacheItemArr.length - 1)];
    }

    public String getLatin1String(int i, int i2) {
        if (JDKUtils.ANDROID_SDK_INT >= 34) {
            return new String(this.bytes, i, i2, StandardCharsets.ISO_8859_1);
        }
        char[] andSet = this.charBuf;
        if (andSet == null) {
            andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
            this.charBuf = andSet;
        }
        if (andSet == null || andSet.length < i2) {
            andSet = new char[i2];
            this.charBuf = andSet;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            andSet[i3] = (char) (this.bytes[i + i3] & 255);
        }
        return new String(andSet, 0, i2);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String getString() {
        Charset charset;
        byte b = this.strtype;
        int i = this.strlen;
        if (b == -81) {
            return null;
        }
        if (i < 0) {
            throw null;
        }
        if (b == 121 || (b >= 73 && b <= 120)) {
            charset = StandardCharsets.ISO_8859_1;
            if (JDKUtils.ANDROID_SDK_INT < 34) {
                int i2 = this.strBegin;
                char[] andSet = this.charBuf;
                if (andSet == null) {
                    andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
                    this.charBuf = andSet;
                }
                if (andSet == null || andSet.length < i) {
                    andSet = new char[i];
                    this.charBuf = andSet;
                }
                for (int i3 = 0; i3 < i; i3++) {
                    andSet[i3] = (char) (this.bytes[i2 + i3] & 255);
                }
                return new String(andSet, 0, i);
            }
        } else if (b == 122) {
            charset = StandardCharsets.UTF_8;
        } else if (b == 123) {
            charset = StandardCharsets.UTF_16;
        } else if (b == 124) {
            charset = StandardCharsets.UTF_16LE;
        } else if (b == 125) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            throw notSupportType(b);
        }
        return new String(this.bytes, this.strBegin, i, charset);
    }

    public int readLength() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            return b;
        }
        if (b >= 48 && b <= 63) {
            this.offset = i + 2;
            return ((b - 56) << 8) + (bArr[i2] & 255);
        }
        if (b >= 64 && b <= 71) {
            int int3 = getInt3(bArr, i2, b);
            this.offset += 2;
            return int3;
        }
        if (b == 72) {
            int i3 = IOUtils.getInt(bArr, i2);
            this.offset += 4;
            if (i3 <= 268435456) {
                return i3;
            }
            throw new JSONException("input length overflow");
        }
        throw notSupportType(b);
    }

    public static int getInt3(byte[] bArr, int i, int i2) {
        return ((i2 - 68) << 16) + ((bArr[i] & 255) << 8) + (bArr[i + 1] & 255);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isArray() {
        byte b;
        int i = this.offset;
        byte[] bArr = this.bytes;
        return i < bArr.length && (b = bArr[i]) >= -108 && b <= -92;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isObject() {
        int i = this.offset;
        return i < this.end && this.bytes[i] == -90;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isNumber() {
        byte b = this.bytes[this.offset];
        return b >= -78 && b <= 72;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isString() {
        int i = this.offset;
        byte[] bArr = this.bytes;
        if (i < bArr.length) {
            byte b = bArr[i];
            this.type = b;
            if (b >= 73) {
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfMatch(char c) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfArrayStart() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfArrayEnd() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfComma() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfObjectStart() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -90) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfObjectEnd() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -91) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfNullOrEmptyString() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        if (b == -81) {
            this.offset = i + 1;
            return true;
        }
        if (b != 73) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public <T> T read(Type type) {
        JSONReader.Context context = this.context;
        return (T) context.provider.getObjectReader(type, (context.features & JSONReader.Feature.FieldBased.mask) != 0).readJSONBObject(this, null, null, 0L);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public <T> T read(Class<T> cls) {
        JSONReader.Context context = this.context;
        return (T) context.provider.getObjectReader(cls, (context.features & JSONReader.Feature.FieldBased.mask) != 0).readJSONBObject(this, null, null, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0213  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> readObject() {
        Map jSONObject;
        Object any;
        Object obj;
        int i;
        Object num;
        Object any2;
        int length;
        List jSONArray;
        Object any3;
        Object objValueOf;
        long j;
        Object objValueOf2;
        byte[] bArr = this.bytes;
        JSONReader.Context context = this.context;
        long j2 = context.features;
        int i2 = this.offset;
        this.offset = i2 + 1;
        byte b = bArr[i2];
        this.type = b;
        Object obj2 = null;
        if (b == -81) {
            return null;
        }
        int i3 = -90;
        if (b < -90) {
            if (b == -110) {
                return (Map) checkAutoType(Map.class, 0L, 0L).readObject(this, null, null, 0L);
            }
            throw notSupportType(b);
        }
        long j3 = 0;
        if ((JSONReader.Feature.UseNativeObject.mask & j2) != 0) {
            jSONObject = new HashMap();
        } else {
            Supplier<Map> supplier = context.objectSupplier;
            if (supplier != null) {
                jSONObject = supplier.get();
            } else {
                jSONObject = new JSONObject();
            }
        }
        while (true) {
            int i4 = this.offset;
            byte b2 = bArr[i4];
            if (b2 == -91) {
                this.offset = i4 + 1;
                return jSONObject;
            }
            if (b2 >= 73) {
                any = readFieldName();
            } else {
                any = readAny();
            }
            int i5 = this.offset;
            int i6 = bArr[i5];
            if (i6 == -109) {
                String reference = readReference();
                if ("..".equals(reference)) {
                    jSONObject.put(any, jSONObject);
                } else {
                    addResolveTask(jSONObject, any, JSONPath.m1906of(reference));
                }
                i = i3;
                j = j3;
                obj = obj2;
            } else {
                if (i6 >= 73 && i6 <= 126) {
                    objValueOf2 = readString();
                } else if (i6 >= -16 && i6 <= 47) {
                    this.offset = i5 + 1;
                    objValueOf2 = Integer.valueOf(i6);
                } else {
                    if (i6 == -79) {
                        this.offset = i5 + 1;
                        objValueOf = Boolean.TRUE;
                    } else if (i6 == -80) {
                        this.offset = i5 + 1;
                        objValueOf = Boolean.FALSE;
                    } else if (i6 == i3) {
                        objValueOf = readObject();
                    } else if (i6 == -66) {
                        int i7 = i5 + 1;
                        this.offset = i7;
                        long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i7));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes = Long.reverseBytes(jReverseBytes);
                        }
                        objValueOf = Long.valueOf(jReverseBytes);
                    } else {
                        if (i6 < -108 || i6 > -92) {
                            obj = null;
                            i = -90;
                            if (i6 < 48 || i6 > 63) {
                                if (i6 >= 64 && i6 <= 71) {
                                    int int3 = getInt3(bArr, i5 + 1, i6);
                                    this.offset += 3;
                                    num = new Integer(int3);
                                } else if (i6 == 72) {
                                    int i8 = IOUtils.getInt(bArr, i5 + 1);
                                    this.offset += 5;
                                    num = new Integer(i8);
                                } else {
                                    any2 = readAny();
                                }
                                any2 = num;
                            } else {
                                Object objValueOf3 = Integer.valueOf(((i6 - 56) << 8) + (bArr[i5 + 1] & 255));
                                this.offset += 2;
                                any2 = objValueOf3;
                            }
                        } else {
                            int i9 = i5 + 1;
                            this.offset = i9;
                            if (i6 == -92) {
                                length = bArr[i9];
                                if (length >= -16 && length <= 47) {
                                    this.offset = i5 + 2;
                                } else if (length >= 48 && length <= 63) {
                                    length = ((length - 56) << 8) + (bArr[i5 + 2] & 255);
                                    this.offset = i5 + 3;
                                } else {
                                    length = readLength();
                                }
                            } else {
                                length = i6 + 108;
                            }
                            if (length != 0) {
                                if ((JSONReader.Feature.UseNativeObject.mask & j2) != 0) {
                                    jSONArray = new ArrayList(length);
                                } else {
                                    Supplier<List> supplier2 = this.context.arraySupplier;
                                    if (supplier2 != null) {
                                        jSONArray = supplier2.get();
                                    } else {
                                        jSONArray = new JSONArray(length);
                                    }
                                }
                                for (int i10 = 0; i10 < length; i10++) {
                                    byte b3 = bArr[this.offset];
                                    if (b3 == -109) {
                                        String reference2 = readReference();
                                        if ("..".equals(reference2)) {
                                            jSONArray.add(jSONArray);
                                        } else {
                                            jSONArray.add(null);
                                            addResolveTask(jSONArray, i10, JSONPath.m1906of(reference2));
                                        }
                                    } else {
                                        if (b3 >= 73 && b3 <= 126) {
                                            any3 = readString();
                                        } else if (b3 == -90) {
                                            any3 = readObject();
                                        } else {
                                            any3 = readAny();
                                        }
                                        jSONArray.add(any3);
                                    }
                                }
                            } else if ((JSONReader.Feature.UseNativeObject.mask & j2) != 0) {
                                jSONArray = new ArrayList();
                            } else {
                                Supplier<List> supplier3 = this.context.arraySupplier;
                                if (supplier3 != null) {
                                    jSONArray = supplier3.get();
                                } else {
                                    jSONArray = new JSONArray();
                                }
                            }
                            obj = null;
                            i = -90;
                            any2 = jSONArray;
                        }
                        if (any2 == null) {
                            j = 0;
                            if ((JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) != 0) {
                            }
                        } else {
                            j = 0;
                        }
                        jSONObject.put(any, any2);
                    }
                    i = i3;
                    obj = null;
                    any2 = objValueOf;
                    if (any2 == null) {
                    }
                    jSONObject.put(any, any2);
                }
                i = i3;
                obj = obj2;
                any2 = objValueOf2;
                if (any2 == null) {
                }
                jSONObject.put(any, any2);
            }
            obj2 = obj;
            j3 = j;
            i3 = i;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void read(Map map, long j) {
        Object any;
        Object any2;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -90) {
            throw new JSONException("object not support input " + error(this.type));
        }
        this.offset = i + 1;
        while (true) {
            byte[] bArr2 = this.bytes;
            int i2 = this.offset;
            byte b = bArr2[i2];
            if (b == -91) {
                this.offset = i2 + 1;
                return;
            }
            if (b >= 73) {
                any = readFieldName();
            } else {
                any = readAny();
            }
            if (isReference()) {
                String reference = readReference();
                if ("..".equals(reference)) {
                    map.put(any, map);
                } else {
                    addResolveTask(map, any, JSONPath.m1906of(reference));
                    map.put(any, null);
                }
            } else {
                byte[] bArr3 = this.bytes;
                int i3 = this.offset;
                byte b2 = bArr3[i3];
                if (b2 >= 73 && b2 <= 126) {
                    any2 = readString();
                } else if (b2 >= -16 && b2 <= 47) {
                    this.offset = i3 + 1;
                    any2 = Integer.valueOf(b2);
                } else if (b2 == -79) {
                    this.offset = i3 + 1;
                    any2 = Boolean.TRUE;
                } else if (b2 == -80) {
                    this.offset = i3 + 1;
                    any2 = Boolean.FALSE;
                } else if (b2 == -90) {
                    any2 = readObject();
                } else {
                    any2 = readAny();
                }
                if (any2 != null || (this.context.features & JSONReader.Feature.IgnoreNullPropertyValue.mask) == 0) {
                    map.put(any, any2);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v27 */
    @Override // com.alibaba.fastjson2.JSONReader
    public Object readAny() {
        Object any;
        String str;
        String str2;
        Object any2;
        int i;
        ZoneId zoneId;
        List jSONArray;
        int i2 = this.offset;
        byte[] bArr = this.bytes;
        if (i2 >= bArr.length) {
            throw new JSONException("readAny overflow : " + this.offset + "/" + this.bytes.length);
        }
        int i3 = i2 + 1;
        this.offset = i3;
        byte b = bArr[i2];
        this.type = b;
        if (b == 72) {
            int i4 = IOUtils.getInt(bArr, i3);
            this.offset += 4;
            return new Integer(i4);
        }
        Class cls = null;
        switch (b) {
            case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDB /* -112 */:
                return Character.valueOf((char) readInt32Value());
            case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                int length = readLength();
                byte[] bArr2 = this.bytes;
                int i5 = this.offset;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i5, i5 + length);
                this.offset += length;
                return bArrCopyOfRange;
            case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                long typeHashCode = readTypeHashCode();
                JSONReader.Context context = this.context;
                JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler = context.autoTypeBeforeHandler;
                if (autoTypeBeforeHandler != null) {
                    Class<?> clsApply = autoTypeBeforeHandler.apply(typeHashCode, (Class<?>) null, context.features);
                    if (clsApply == null) {
                        String string = getString();
                        JSONReader.Context context2 = this.context;
                        clsApply = context2.autoTypeBeforeHandler.apply(string, (Class<?>) null, context2.features);
                    }
                    if (clsApply != null) {
                        return this.context.getObjectReader(clsApply).readJSONBObject(this, null, null, 0L);
                    }
                }
                JSONReader.Context context3 = this.context;
                if ((context3.features & JSONReader.Feature.SupportAutoType.mask) == 0) {
                    if (isObject()) {
                        return readObject();
                    }
                    if (isArray()) {
                        return readArray();
                    }
                    throw new JSONException("auoType not support , offset " + this.offset + "/" + this.bytes.length);
                }
                ObjectReader objectReaderAutoType = context3.getObjectReaderAutoType(typeHashCode);
                if (objectReaderAutoType == null) {
                    String string2 = getString();
                    ObjectReader objectReaderAutoType2 = this.context.getObjectReaderAutoType(string2, null);
                    if (objectReaderAutoType2 == null) {
                        throw new JSONException("auoType not support : " + string2 + ", offset " + this.offset + "/" + this.bytes.length);
                    }
                    objectReaderAutoType = objectReaderAutoType2;
                }
                return objectReaderAutoType.readJSONBObject(this, null, null, 0L);
            default:
                String str3 = "..";
                byte b2 = 73;
                int i6 = 0;
                switch (b) {
                    case -90:
                        ?? r1 = 1;
                        boolean z = (this.context.features & JSONReader.Feature.SupportAutoType.mask) != 0;
                        Map jSONObject = null;
                        int i7 = 0;
                        while (true) {
                            byte[] bArr3 = this.bytes;
                            int i8 = this.offset;
                            byte b3 = bArr3[i8];
                            if (b3 == -91) {
                                this.offset = i8 + r1;
                                if (jSONObject != null) {
                                    return jSONObject;
                                }
                                if ((this.context.features & JSONReader.Feature.UseNativeObject.mask) != 0) {
                                    return new HashMap();
                                }
                                return new JSONObject();
                            }
                            if (z && i7 == 0 && b3 >= b2) {
                                if (readFieldNameHashCode() == 435678704704L) {
                                    ObjectReader objectReaderAutoType3 = this.context.getObjectReaderAutoType(readValueHashCode());
                                    if (objectReaderAutoType3 == null) {
                                        String string3 = getString();
                                        ObjectReader objectReaderAutoType4 = this.context.getObjectReaderAutoType(string3, cls);
                                        if (objectReaderAutoType4 == null) {
                                            throw new JSONException("auotype not support : " + string3 + ", offset " + this.offset + "/" + this.bytes.length);
                                        }
                                        objectReaderAutoType3 = objectReaderAutoType4;
                                    }
                                    this.typeRedirect = r1;
                                    return objectReaderAutoType3.readJSONBObject(this, null, null, 0L);
                                }
                                any = getString();
                            } else if (b3 >= b2) {
                                any = readFieldName();
                            } else {
                                any = readAny();
                            }
                            if (jSONObject == null) {
                                JSONReader.Context context4 = this.context;
                                str = str3;
                                if ((JSONReader.Feature.UseNativeObject.mask & context4.features) != 0) {
                                    jSONObject = new HashMap();
                                } else {
                                    Supplier<Map> supplier = context4.objectSupplier;
                                    if (supplier != null) {
                                        jSONObject = supplier.get();
                                    } else {
                                        jSONObject = new JSONObject();
                                    }
                                }
                            } else {
                                str = str3;
                            }
                            if (isReference()) {
                                String reference = readReference();
                                str2 = str;
                                if (str2.equals(reference)) {
                                    jSONObject.put(any, jSONObject);
                                } else {
                                    addResolveTask(jSONObject, any, JSONPath.m1906of(reference));
                                    jSONObject.put(any, null);
                                }
                                i = i7;
                            } else {
                                str2 = str;
                                byte[] bArr4 = this.bytes;
                                int i9 = this.offset;
                                byte b4 = bArr4[i9];
                                if (b4 >= 73 && b4 <= 126) {
                                    any2 = readString();
                                } else if (b4 >= -16 && b4 <= 47) {
                                    this.offset = i9 + 1;
                                    any2 = Integer.valueOf(b4);
                                } else if (b4 == -79) {
                                    this.offset = i9 + 1;
                                    any2 = Boolean.TRUE;
                                } else if (b4 == -80) {
                                    this.offset = i9 + 1;
                                    any2 = Boolean.FALSE;
                                } else if (b4 == -90) {
                                    any2 = readObject();
                                } else {
                                    any2 = readAny();
                                }
                                if (any2 == null) {
                                    i = i7;
                                    if ((this.context.features & JSONReader.Feature.IgnoreNullPropertyValue.mask) != 0) {
                                    }
                                } else {
                                    i = i7;
                                }
                                jSONObject.put(any, any2);
                            }
                            i7 = i + 1;
                            str3 = str2;
                            r1 = 1;
                            cls = null;
                            b2 = 73;
                        }
                        break;
                    case -89:
                        byte b5 = bArr[i3];
                        int i10 = i2 + 3;
                        byte b6 = bArr[i2 + 2];
                        this.offset = i2 + 4;
                        return LocalTime.m1930of(b5, b6, bArr[i10], readInt32Value());
                    case -88:
                        int i11 = (bArr[i3] << 8) + (bArr[i2 + 2] & 255);
                        byte b7 = bArr[i2 + 3];
                        byte b8 = bArr[i2 + 4];
                        byte b9 = bArr[i2 + 5];
                        int i12 = i2 + 7;
                        byte b10 = bArr[i2 + 6];
                        this.offset = i2 + 8;
                        return LocalDateTime.m1927of(i11, b7, b8, b9, b10, bArr[i12], readInt32Value());
                    case -87:
                        int i13 = (bArr[i3] << 8) + (bArr[i2 + 2] & 255);
                        int i14 = i2 + 4;
                        byte b11 = bArr[i2 + 3];
                        this.offset = i2 + 5;
                        return LocalDate.m1925of(i13, b11, bArr[i14]);
                    case -86:
                        int i15 = (bArr[i3] << 8) + (bArr[i2 + 2] & 255);
                        byte b12 = bArr[i2 + 3];
                        byte b13 = bArr[i2 + 4];
                        byte b14 = bArr[i2 + 5];
                        byte b15 = bArr[i2 + 6];
                        this.offset = i2 + 8;
                        byte b16 = bArr[i2 + 7];
                        int int32Value = readInt32Value();
                        byte[] bArr5 = SHANGHAI_ZONE_ID_NAME_BYTES;
                        if (this.offset + bArr5.length < this.bytes.length) {
                            while (i6 < bArr5.length) {
                                if (this.bytes[this.offset + i6] != bArr5[i6]) {
                                    zoneId = DateUtils.getZoneId(readString(), ZoneId.SHANGHAI_ZONE_ID);
                                } else {
                                    i6++;
                                }
                            }
                            this.offset += bArr5.length;
                            zoneId = ZoneId.SHANGHAI_ZONE_ID;
                        } else {
                            zoneId = DateUtils.getZoneId(readString(), ZoneId.SHANGHAI_ZONE_ID);
                        }
                        return ZonedDateTime.m1934of(LocalDateTime.m1927of(i15, b12, b13, b14, b15, b16, int32Value), zoneId);
                    case -85:
                        long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes = Long.reverseBytes(jReverseBytes);
                        }
                        return new Date(jReverseBytes);
                    case -84:
                        long j = IOUtils.getInt(bArr, i3);
                        this.offset += 4;
                        return new Date(j * 1000);
                    case -83:
                        long j2 = IOUtils.getInt(bArr, i3);
                        this.offset += 4;
                        return new Date(j2 * 60000);
                    case -82:
                        return Instant.ofEpochSecond(readInt64Value(), readInt32Value());
                    case -81:
                        return null;
                    case -80:
                        return Boolean.FALSE;
                    case -79:
                        return Boolean.TRUE;
                    case -78:
                        return Double.valueOf(0.0d);
                    case -77:
                        return Double.valueOf(1.0d);
                    case -76:
                        return Double.valueOf(readInt64Value());
                    case -75:
                        long jReverseBytes2 = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                        }
                        return Double.valueOf(Double.longBitsToDouble(jReverseBytes2));
                    case -74:
                        return Float.valueOf(readInt32Value());
                    case -73:
                        int i16 = IOUtils.getInt(bArr, i3);
                        this.offset += 4;
                        return Float.valueOf(Float.intBitsToFloat(i16));
                    case -72:
                        return BigDecimal.valueOf(readInt64Value());
                    case -71:
                        int int32Value2 = readInt32Value();
                        BigInteger bigInteger = readBigInteger();
                        if (int32Value2 == 0) {
                            return new BigDecimal(bigInteger);
                        }
                        return new BigDecimal(bigInteger, int32Value2);
                    case -70:
                        return BigInteger.valueOf(readInt64Value());
                    case -69:
                        int int32Value3 = readInt32Value();
                        byte[] bArr6 = new byte[int32Value3];
                        System.arraycopy(this.bytes, this.offset, bArr6, 0, int32Value3);
                        this.offset += int32Value3;
                        return new BigInteger(bArr6);
                    case -68:
                        int i17 = i2 + 2;
                        int i18 = bArr[i3] << 8;
                        this.offset = i2 + 3;
                        return Short.valueOf((short) (i18 + (bArr[i17] & 255)));
                    case -67:
                        this.offset = i2 + 2;
                        return Byte.valueOf(bArr[i3]);
                    case -66:
                        long jReverseBytes3 = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes3 = Long.reverseBytes(jReverseBytes3);
                        }
                        return Long.valueOf(jReverseBytes3);
                    case -65:
                        int i19 = IOUtils.getInt(bArr, i3);
                        this.offset += 4;
                        return new Long(i19);
                    default:
                        switch (b) {
                            case 122:
                                int length2 = readLength();
                                String str4 = new String(this.bytes, this.offset, length2, StandardCharsets.UTF_8);
                                this.offset += length2;
                                return str4;
                            case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                                int length3 = readLength();
                                String str5 = new String(this.bytes, this.offset, length3, StandardCharsets.UTF_16);
                                this.offset += length3;
                                return str5;
                            case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                                int length4 = readLength();
                                String str6 = new String(this.bytes, this.offset, length4, StandardCharsets.UTF_16LE);
                                this.offset += length4;
                                return str6;
                            case 125:
                                int length5 = readLength();
                                String str7 = new String(this.bytes, this.offset, length5, StandardCharsets.UTF_16BE);
                                this.offset += length5;
                                return str7;
                            case Opcodes.IAND /* 126 */:
                                if (GB18030 == null) {
                                    GB18030 = Charset.forName("GB18030");
                                }
                                int length6 = readLength();
                                String str8 = new String(this.bytes, this.offset, length6, GB18030);
                                this.offset += length6;
                                return str8;
                            default:
                                if (b >= -16 && b <= 47) {
                                    return Integer.valueOf(b);
                                }
                                if (b >= 48 && b <= 63) {
                                    this.offset = i2 + 2;
                                    return Integer.valueOf(((b - 56) << 8) + (bArr[i3] & 255));
                                }
                                if (b >= 64 && b <= 71) {
                                    int int3 = getInt3(bArr, i3, b);
                                    this.offset += 2;
                                    return Integer.valueOf(int3);
                                }
                                if (b >= -40 && b <= -17) {
                                    return Long.valueOf(((long) (b - (-40))) - 8);
                                }
                                if (b >= -56 && b <= -41) {
                                    this.offset = i2 + 2;
                                    return Long.valueOf(((long) ((b + 48) << 8)) + ((long) (bArr[i3] & 255)));
                                }
                                if (b >= -64 && b <= -57) {
                                    int i20 = (b + 60) << 16;
                                    int i21 = i2 + 2;
                                    int i22 = i20 + ((bArr[i3] & 255) << 8);
                                    this.offset = i2 + 3;
                                    return Long.valueOf(i22 + (bArr[i21] & 255));
                                }
                                if (b < -108 || b > -92) {
                                    if (b >= 73 && b <= 121) {
                                        int length7 = b == 121 ? readLength() : b - 73;
                                        this.strlen = length7;
                                        if (length7 < 0) {
                                            throw null;
                                        }
                                        String latin1String = getLatin1String(this.offset, length7);
                                        this.offset += this.strlen;
                                        return (this.context.features & JSONReader.Feature.TrimString.mask) != 0 ? latin1String.trim() : latin1String;
                                    }
                                    if (b == 127) {
                                        int length8 = readLength();
                                        this.strlen = length8;
                                        if (length8 >= 0) {
                                            throw new JSONException("not support symbol : " + this.strlen);
                                        }
                                        throw null;
                                    }
                                    throw new JSONException("not support type : " + error(this.type));
                                }
                                int length9 = b == -92 ? readLength() : b + 108;
                                if (length9 == 0) {
                                    JSONReader.Context context5 = this.context;
                                    if ((context5.features & JSONReader.Feature.UseNativeObject.mask) != 0) {
                                        return new ArrayList();
                                    }
                                    Supplier<List> supplier2 = context5.arraySupplier;
                                    if (supplier2 != null) {
                                        return supplier2.get();
                                    }
                                    return new JSONArray();
                                }
                                if ((this.context.features & JSONReader.Feature.UseNativeObject.mask) != 0) {
                                    jSONArray = new ArrayList(length9);
                                } else {
                                    jSONArray = new JSONArray(length9);
                                }
                                while (i6 < length9) {
                                    if (isReference()) {
                                        String reference2 = readReference();
                                        if ("..".equals(reference2)) {
                                            jSONArray.add(jSONArray);
                                        } else {
                                            jSONArray.add(null);
                                            addResolveTask(jSONArray, i6, JSONPath.m1906of(reference2));
                                        }
                                    } else {
                                        jSONArray.add(readAny());
                                    }
                                    i6++;
                                }
                                return jSONArray;
                        }
                }
                break;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public byte getType() {
        return this.bytes[this.offset];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.alibaba.fastjson2.JSONReader, com.alibaba.fastjson2.JSONReaderJSONB] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Integer] */
    @Override // com.alibaba.fastjson2.JSONReader
    public List readArray() {
        ?? any;
        ?? num;
        Object any2;
        int iStartArray = startArray();
        JSONArray jSONArray = new JSONArray(iStartArray);
        for (int i = 0; i < iStartArray; i++) {
            byte[] bArr = this.bytes;
            int i2 = this.offset;
            byte b = bArr[i2];
            if (b >= 73 && b <= 126) {
                any = readString();
            } else if (b >= -16 && b <= 47) {
                this.offset = i2 + 1;
                any = Integer.valueOf(b);
            } else if (b == -79) {
                this.offset = i2 + 1;
                any = Boolean.TRUE;
            } else if (b == -80) {
                this.offset = i2 + 1;
                any = Boolean.FALSE;
            } else if (b == -90) {
                any = readObject();
            } else if (b == -66) {
                int i3 = i2 + 1;
                this.offset = i3;
                long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                this.offset += 8;
                if (!JDKUtils.BIG_ENDIAN) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                any = Long.valueOf(jReverseBytes);
            } else {
                if (b >= -108 && b <= -92) {
                    this.offset = i2 + 1;
                    int length = b == -92 ? readLength() : b + 108;
                    if (length == 0) {
                        JSONReader.Context context = this.context;
                        if ((context.features & JSONReader.Feature.UseNativeObject.mask) != 0) {
                            any = new ArrayList();
                        } else {
                            Supplier<List> supplier = context.arraySupplier;
                            if (supplier != null) {
                                any = supplier.get();
                            } else {
                                any = new JSONArray();
                            }
                        }
                    } else {
                        if ((this.context.features & JSONReader.Feature.UseNativeObject.mask) != 0) {
                            num = new ArrayList(length);
                        } else {
                            num = new JSONArray(length);
                        }
                        for (int i4 = 0; i4 < length; i4++) {
                            if (isReference()) {
                                String reference = readReference();
                                if ("..".equals(reference)) {
                                    num.add(num);
                                } else {
                                    num.add(null);
                                    addResolveTask(num, i4, JSONPath.m1906of(reference));
                                }
                            } else {
                                byte b2 = this.bytes[this.offset];
                                if (b2 >= 73 && b2 <= 126) {
                                    any2 = readString();
                                } else if (b2 == -90) {
                                    any2 = readObject();
                                } else {
                                    any2 = readAny();
                                }
                                num.add(any2);
                            }
                        }
                        any = num;
                    }
                } else if (b < 48 || b > 63) {
                    if (b >= 64 && b <= 71) {
                        int int3 = getInt3(bArr, i2 + 1, b);
                        this.offset += 3;
                        num = new Integer(int3);
                    } else if (b == 72) {
                        int i5 = IOUtils.getInt(bArr, i2 + 1);
                        this.offset += 5;
                        num = new Integer(i5);
                    } else if (b == -109) {
                        String reference2 = readReference();
                        if ("..".equals(reference2)) {
                            any = jSONArray;
                        } else {
                            addResolveTask(jSONArray, i, JSONPath.m1906of(reference2));
                        }
                    } else {
                        any = readAny();
                    }
                    any = num;
                } else {
                    Integer numValueOf = Integer.valueOf(((b - 56) << 8) + (bArr[i2 + 1] & 255));
                    this.offset += 2;
                    any = numValueOf;
                }
            }
            jSONArray.add(any);
        }
        return jSONArray;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public List readArray(Type type) {
        if (nextIfNull()) {
            return null;
        }
        if (this.bytes[this.offset] == -110) {
            Object any = readAny();
            if (any instanceof List) {
                return (List) any;
            }
            if (any instanceof Collection) {
                return new JSONArray((Collection<?>) any);
            }
            throw new JSONException("not support class " + any.getClass());
        }
        int iStartArray = startArray();
        JSONArray jSONArray = new JSONArray(iStartArray);
        for (int i = 0; i < iStartArray; i++) {
            jSONArray.add(read(type));
        }
        return jSONArray;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public byte[] readHex() {
        String string = readString();
        int length = string.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            char cCharAt = string.charAt(i2);
            char cCharAt2 = string.charAt(i2 + 1);
            char c = '7';
            int i3 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 <= '9') {
                c = '0';
            }
            bArr[i] = (byte) ((cCharAt2 - c) | (i3 << 4));
        }
        return bArr;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isReference() {
        int i = this.offset;
        byte[] bArr = this.bytes;
        return i < bArr.length && bArr[i] == -109;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String readReference() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -109) {
            return null;
        }
        this.offset = i + 1;
        if (isString()) {
            return readString();
        }
        throw new JSONException("reference not support input " + error(this.type));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public ObjectReader checkAutoType(Class cls, long j, long j2) {
        Class objectClass;
        ClassLoader classLoader;
        ClassLoader contextClassLoader;
        ObjectReader objectReader;
        ObjectReader objectReader2;
        Class objectClass2;
        byte[] bArr = this.bytes;
        int i = this.offset;
        ObjectReader objectReader3 = null;
        if (bArr[i] == -110) {
            this.offset = i + 1;
            long typeHashCode = readTypeHashCode();
            JSONReader.Context context = this.context;
            ObjectReaderProvider objectReaderProvider = context.provider;
            if (j == typeHashCode && (objectClass2 = (objectReader2 = context.getObjectReader(cls)).getObjectClass()) != null && objectClass2 == cls) {
                objectReaderProvider.registerIfAbsent(typeHashCode, objectReader2);
                return objectReader2;
            }
            JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler = this.context.autoTypeBeforeHandler;
            if (autoTypeBeforeHandler != null) {
                Class<?> clsApply = autoTypeBeforeHandler.apply(typeHashCode, (Class<?>) cls, j2);
                if (clsApply == null) {
                    clsApply = autoTypeBeforeHandler.apply(getString(), (Class<?>) cls, j2);
                }
                if (clsApply != null && (objectReader = this.context.getObjectReader(clsApply)) != null) {
                    return objectReader;
                }
            }
            long j3 = this.context.features | j2;
            if ((JSONReader.Feature.SupportAutoType.mask & j3) == 0) {
                if ((JSONReader.Feature.ErrorOnNotSupportAutoType.mask & j3) == 0) {
                    return null;
                }
                autoTypeError();
            }
            ObjectReader objectReader4 = objectReaderProvider.getObjectReader(typeHashCode);
            if (objectReader4 != null && (objectClass = objectReader4.getObjectClass()) != null && (classLoader = objectClass.getClassLoader()) != null && classLoader != (contextClassLoader = Thread.currentThread().getContextClassLoader())) {
                objectReader4 = getObjectReaderContext(objectReader4, objectClass, contextClassLoader);
            }
            if (objectReader4 == null) {
                ObjectReader objectReader5 = objectReaderProvider.getObjectReader(getString(), cls, j3);
                if (objectReader5 == null) {
                    autoTypeError();
                }
                objectReader3 = objectReader5;
            } else {
                objectReader3 = objectReader4;
            }
            this.type = this.bytes[this.offset];
        }
        return objectReader3;
    }

    public final void autoTypeError() {
        throw new JSONException("auotype not support : " + getString());
    }

    public final ObjectReader getObjectReaderContext(ObjectReader objectReader, Class cls, ClassLoader classLoader) {
        String string = getString();
        Class<?> mapping = TypeUtils.getMapping(string);
        if (mapping == null) {
            if (classLoader == null) {
                try {
                    classLoader = JSON.class.getClassLoader();
                } catch (ClassNotFoundException unused) {
                }
            }
            mapping = classLoader.loadClass(string);
        }
        return (mapping == null || cls.equals(mapping)) ? objectReader : getObjectReader(mapping);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public int startArray() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        this.type = b;
        if (b == -81) {
            return -1;
        }
        if (b >= -108 && b <= -93) {
            this.f4403ch = (char) (-b);
            return b - (-108);
        }
        if (b == -111) {
            return readInt32Value();
        }
        if (b != -92) {
            throw new JSONException("array not support input " + error(b));
        }
        return readInt32Value();
    }

    public String error(byte b) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(JSONB.typeName(b));
        if (isString()) {
            int i = this.offset;
            this.offset = i - 1;
            try {
                string = readString();
            } catch (Throwable unused) {
                string = null;
            }
            if (string != null) {
                sb.append(' ');
                sb.append(string);
            }
            this.offset = i;
        }
        sb.append(", offset ");
        sb.append(this.offset);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(this.bytes.length);
        return sb.toString();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void next() {
        this.offset++;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCode() {
        int length;
        long j;
        long j2;
        int i;
        long j3;
        long j4;
        int i2;
        int int32Value;
        byte[] bArr = this.bytes;
        int i3 = this.offset;
        int i4 = i3 + 1;
        this.offset = i4;
        byte b = bArr[i3];
        this.strtype = b;
        boolean z = b == 127;
        byte b2 = b;
        if (z) {
            byte b3 = bArr[i4];
            this.strtype = b3;
            if (b3 >= -16 && b3 <= 72) {
                if (b3 <= 47) {
                    this.offset = i3 + 2;
                    int32Value = b3;
                } else {
                    int32Value = readInt32Value();
                }
                if (int32Value < 0) {
                    throw null;
                }
                if (int32Value == 0) {
                    this.strtype = this.symbol0StrType;
                    this.strlen = this.symbol0Length;
                    this.strBegin = this.symbol0Begin;
                    if (this.symbol0Hash == 0) {
                        this.symbol0Hash = getNameHashCode();
                    }
                    return this.symbol0Hash;
                }
                int i5 = int32Value * 2;
                long[] jArr = this.symbols;
                long j5 = jArr[i5 + 1];
                int i6 = (int) j5;
                this.strtype = (byte) i6;
                this.strlen = i6 >> 8;
                this.strBegin = (int) (j5 >> 32);
                long j6 = jArr[i5];
                if (j6 != 0) {
                    return j6;
                }
                long nameHashCode = getNameHashCode();
                this.symbols[i5] = nameHashCode;
                return nameHashCode;
            }
            this.offset = i3 + 2;
            b2 = b3;
        }
        if (b2 >= 73 && b2 <= 120) {
            length = b2 - 73;
        } else if (b2 == 121 || b2 == 122) {
            length = readLength();
        } else {
            throw readFieldNameHashCodeError();
        }
        this.strlen = length;
        int i7 = this.offset;
        this.strBegin = i7;
        if (length < 0) {
            throw null;
        }
        if (length <= 8 && i7 + length <= bArr.length) {
            switch (length) {
                case 1:
                    i = bArr[i7];
                    j = i;
                    break;
                case 2:
                    j = ((long) JDKUtils.UNSAFE.getShort(bArr, BASE + ((long) i7))) & 65535;
                    break;
                case 3:
                    j3 = bArr[i7 + 2] << 16;
                    j4 = ((long) JDKUtils.UNSAFE.getShort(bArr, BASE + ((long) i7))) & 65535;
                    j = j3 + j4;
                    break;
                case 4:
                    i = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                    j = i;
                    break;
                case 5:
                    j3 = ((long) bArr[i7 + 4]) << 32;
                    i2 = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                    j4 = ((long) i2) & 4294967295L;
                    j = j3 + j4;
                    break;
                case 6:
                    Unsafe unsafe = JDKUtils.UNSAFE;
                    long j7 = BASE;
                    long j8 = i7;
                    j = (((long) unsafe.getInt(bArr, j7 + j8)) & 4294967295L) + (((long) unsafe.getShort(bArr, (j7 + j8) + 4)) << 32);
                    break;
                case 7:
                    j3 = (((long) bArr[i7 + 6]) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32);
                    i2 = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                    j4 = ((long) i2) & 4294967295L;
                    j = j3 + j4;
                    break;
                default:
                    j = JDKUtils.UNSAFE.getLong(bArr, ((long) i7) + BASE);
                    j2 = 0;
                    break;
            }
            if (j == j2) {
                this.offset += length;
            } else {
                long j9 = -3750763034362895579L;
                for (int i8 = 0; i8 < length; i8++) {
                    int i9 = this.offset;
                    this.offset = i9 + 1;
                    j9 = (j9 ^ ((long) bArr[i9])) * 1099511628211L;
                }
                j = j9;
            }
            if (z) {
                int i10 = this.offset;
                int int32Value2 = bArr[i10];
                if (int32Value2 >= -16 && int32Value2 <= 47) {
                    this.offset = i10 + 1;
                } else {
                    int32Value2 = readInt32Value();
                }
                if (int32Value2 == 0) {
                    this.symbol0Begin = this.strBegin;
                    this.symbol0Length = length;
                    this.symbol0StrType = b2;
                    this.symbol0Hash = j;
                } else {
                    int i11 = int32Value2 << 1;
                    int i12 = i11 + 2;
                    long[] jArr2 = this.symbols;
                    if (jArr2 == null) {
                        this.symbols = new long[Math.max(i12, 32)];
                    } else if (jArr2.length < i12) {
                        this.symbols = Arrays.copyOf(jArr2, i11 + 18);
                    }
                    long[] jArr3 = this.symbols;
                    jArr3[i11] = j;
                    jArr3[i11 + 1] = (((long) this.strBegin) << 32) + (((long) length) << 8) + ((long) b2);
                }
            }
            return j;
        }
        j = 0;
        j2 = 0;
        if (j == j2) {
        }
        if (z) {
        }
        return j;
    }

    public JSONException readFieldNameHashCodeError() {
        StringBuilder sb = new StringBuilder();
        sb.append("fieldName not support input type ");
        sb.append(JSONB.typeName(this.strtype));
        if (this.strtype == -109) {
            sb.append(TextNode.PADDING_TEXT);
            sb.append(readString());
        }
        sb.append(", offset ");
        sb.append(this.offset);
        return new JSONException(sb.toString());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isInt() {
        byte b = this.bytes[this.offset];
        return (b >= -70 && b <= 72) || b == -84 || b == -83 || b == -85;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public Date readNullOrNewDate() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfNull() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -81) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void readNull() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        this.type = b;
        if (b == -81) {
            return;
        }
        throw new JSONException("null not match, " + ((int) this.type));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean readIfNull() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -81) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long readTypeHashCode() {
        int i;
        int i2;
        byte[] bArr = this.bytes;
        int i3 = this.offset;
        byte b = bArr[i3];
        this.strtype = b;
        if (b == 121 && (i = bArr[i3 + 1]) > 8 && i <= 63) {
            if (i <= 47) {
                i2 = i3 + 2;
            } else {
                i = ((i - 56) << 8) + (bArr[i3 + 2] & 255);
                i2 = i3 + 3;
            }
            long j = -3750763034362895579L;
            int i4 = 0;
            int i5 = i2;
            while (i4 < i) {
                j = (j ^ ((long) bArr[i5])) * 1099511628211L;
                i4++;
                i5++;
            }
            int i6 = bArr[i5];
            if (i6 >= 0 && i6 <= 47) {
                int i7 = i5 + 1;
                if (i6 == 0) {
                    this.symbol0Begin = i2;
                    this.symbol0Length = i;
                    this.symbol0StrType = b;
                    this.symbol0Hash = j;
                } else {
                    int i8 = i6 * 2;
                    int i9 = i8 + 2;
                    long[] jArr = this.symbols;
                    if (jArr == null) {
                        this.symbols = new long[Math.max(i9, 32)];
                    } else if (jArr.length < i9) {
                        this.symbols = Arrays.copyOf(jArr, i8 + 18);
                    }
                    this.symbols[i8 + 1] = (((long) i2) << 32) + (((long) i) << 8) + ((long) b);
                }
                this.strBegin = i2;
                this.strlen = i;
                this.offset = i7;
                return j;
            }
        }
        return readTypeHashCode0();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readTypeHashCode0() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        byte b;
        int int32Value;
        int int32Value2;
        long jHashCode64;
        int int32Value3;
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b2 = bArr[i];
        this.strtype = b2;
        byte b3 = b2;
        if (b2 == 127) {
            int i2 = i + 1;
            this.offset = i2;
            byte b4 = bArr[i2];
            this.strtype = b4;
            b3 = b4;
            b3 = b4;
            if (b4 >= -16 && b4 <= 72) {
                if (b4 <= 47) {
                    this.offset = i + 2;
                    int32Value3 = b4;
                } else {
                    int32Value3 = readInt32Value();
                }
                if (int32Value3 < 0) {
                    throw null;
                }
                if (int32Value3 == 0) {
                    this.strtype = this.symbol0StrType;
                    this.strlen = this.symbol0Length;
                    this.strBegin = this.symbol0Begin;
                    if (this.symbol0Hash == 0) {
                        this.symbol0Hash = getNameHashCode();
                    }
                    return this.symbol0Hash;
                }
                int i3 = int32Value3 * 2;
                long[] jArr = this.symbols;
                long j6 = jArr[i3 + 1];
                int i4 = (int) j6;
                this.strtype = (byte) i4;
                this.strlen = i4 >> 8;
                this.strBegin = (int) (j6 >> 32);
                long j7 = jArr[i3];
                if (j7 != 0) {
                    return j7;
                }
                long nameHashCode = getNameHashCode();
                this.symbols[i3] = nameHashCode;
                return nameHashCode;
            }
        }
        if (b3 >= -16 && b3 <= 72) {
            if (b3 <= 47) {
                this.offset++;
                int32Value2 = b3;
            } else if (b3 <= 63) {
                int i5 = this.offset;
                this.offset = i5 + 2;
                int32Value2 = ((b3 - 56) << 8) + (bArr[i5 + 1] & 255);
            } else {
                int32Value2 = readInt32Value();
            }
            if (int32Value2 == 0) {
                this.strtype = this.symbol0StrType;
                this.strlen = this.symbol0Length;
                this.strBegin = this.symbol0Begin;
                if (this.symbol0Hash == 0) {
                    this.symbol0Hash = Fnv.hashCode64(getString());
                }
                jHashCode64 = this.symbol0Hash;
            } else {
                if (int32Value2 < 0) {
                    this.strlen = b3;
                    throw null;
                }
                long[] jArr2 = this.symbols;
                int i6 = int32Value2 * 2;
                long j8 = jArr2[i6];
                if (j8 == 0) {
                    long j9 = jArr2[i6 + 1];
                    int i7 = (int) j9;
                    this.strtype = (byte) i7;
                    this.strlen = i7 >> 8;
                    this.strBegin = (int) (j9 >> 32);
                    jHashCode64 = Fnv.hashCode64(getString());
                } else {
                    jHashCode64 = j8;
                }
            }
            if (jHashCode64 != -1) {
                return jHashCode64;
            }
            throw typeRefNotFound(int32Value2);
        }
        int i8 = this.offset;
        int i9 = i8 + 1;
        this.offset = i9;
        this.strBegin = i9;
        if (b3 >= 73 && b3 <= 120) {
            this.strlen = b3 - 73;
        } else if (b3 == 121 || b3 == 122 || b3 == 123 || b3 == 124 || b3 == 125) {
            int i10 = bArr[i9];
            if (i10 >= -16 && i10 <= 47) {
                this.offset = i8 + 2;
                this.strlen = i10;
            } else if (i10 >= 48 && i10 <= 63) {
                this.offset = i8 + 3;
                this.strlen = ((i10 - 56) << 8) + (bArr[i8 + 2] & 255);
            } else {
                this.strlen = readLength();
            }
            this.strBegin = this.offset;
        } else {
            throw readStringError();
        }
        int i11 = this.strlen;
        if (i11 < 0) {
            throw null;
        }
        long j10 = -3750763034362895579L;
        if (b3 == 122) {
            int i12 = this.offset + i11;
            while (true) {
                int i13 = this.offset;
                if (i13 < i12) {
                    int iChar2_utf8 = bArr[i13];
                    if (iChar2_utf8 >= 0) {
                        this.offset = i13 + 1;
                    } else {
                        int i14 = iChar2_utf8 & 255;
                        switch (i14 >> 4) {
                            case 12:
                            case 13:
                                iChar2_utf8 = JSONReaderUTF8.char2_utf8(i14, bArr[i13 + 1], i13);
                                this.offset += 2;
                                break;
                            case 14:
                                iChar2_utf8 = JSONReaderUTF8.char2_utf8(i14, bArr[i13 + 1], bArr[i13 + 2], i13);
                                this.offset += 3;
                                break;
                            default:
                                throw new JSONException("malformed input around byte " + this.offset);
                        }
                    }
                    j10 = (j10 ^ ((long) iChar2_utf8)) * 1099511628211L;
                }
            }
        } else if (b3 == 123 || b3 == 125) {
            for (int i15 = 0; i15 < this.strlen; i15 += 2) {
                int i16 = this.offset;
                j10 = (j10 ^ ((long) ((char) ((bArr[(i16 + i15) + 1] & 255) | ((bArr[i16 + i15] & 255) << 8))))) * 1099511628211L;
            }
        } else if (b3 == 124) {
            for (int i17 = 0; i17 < this.strlen; i17 += 2) {
                int i18 = this.offset;
                j10 = (j10 ^ ((long) ((char) (((bArr[(i18 + i17) + 1] & 255) << 8) | (bArr[i18 + i17] & 255))))) * 1099511628211L;
            }
        } else {
            if (i11 <= 8) {
                int i19 = this.offset;
                long j11 = 0;
                for (int i20 = 0; i20 < this.strlen; i20++) {
                    int i21 = this.offset;
                    int i22 = bArr[i21];
                    if (i22 >= 0 && (i22 != 0 || bArr[i19] != 0)) {
                        switch (i20) {
                            case 0:
                                j11 = i22;
                                continue;
                                this.offset = i21 + 1;
                                break;
                            case 1:
                                j4 = i22 << 8;
                                j5 = 255;
                                break;
                            case 2:
                                j4 = i22 << 16;
                                j5 = 65535;
                                break;
                            case 3:
                                j4 = i22 << 24;
                                j5 = 16777215;
                                break;
                            case 4:
                                j4 = ((long) i22) << 32;
                                j5 = 4294967295L;
                                break;
                            case 5:
                                j4 = ((long) i22) << 40;
                                j5 = 1099511627775L;
                                break;
                            case 6:
                                j4 = ((long) i22) << 48;
                                j5 = 281474976710655L;
                                break;
                            case 7:
                                j4 = ((long) i22) << 56;
                                j5 = 72057594037927935L;
                                break;
                            default:
                                this.offset = i21 + 1;
                                break;
                        }
                        j11 = (j11 & j5) + j4;
                        this.offset = i21 + 1;
                    } else {
                        this.offset = i19;
                        j = 0;
                        j2 = 0;
                        if (j2 != j) {
                            j3 = j2;
                        } else {
                            for (int i23 = 0; i23 < this.strlen; i23++) {
                                int i24 = this.offset;
                                this.offset = i24 + 1;
                                j10 = (j10 ^ ((long) bArr[i24])) * 1099511628211L;
                            }
                        }
                    }
                }
                j2 = j11;
                j = 0;
                if (j2 != j) {
                }
            } else {
                j = 0;
                j2 = 0;
                if (j2 != j) {
                }
            }
            int i25 = this.offset;
            b = bArr[i25];
            this.type = b;
            if (b < -16 && b <= 47) {
                this.offset = i25 + 1;
                int32Value = b;
            } else {
                int32Value = readInt32Value();
            }
            if (int32Value != 0) {
                this.symbol0Begin = this.strBegin;
                this.symbol0Length = this.strlen;
                this.symbol0StrType = b3;
                this.symbol0Hash = j3;
            } else {
                int i26 = int32Value * 2;
                int i27 = i26 + 2;
                long[] jArr3 = this.symbols;
                if (jArr3 == null) {
                    this.symbols = new long[Math.max(i27, 32)];
                } else if (jArr3.length < i27) {
                    this.symbols = Arrays.copyOf(jArr3, i26 + 18);
                }
                this.symbols[i26 + 1] = (((long) this.strBegin) << 32) + (((long) this.strlen) << 8) + ((long) b3);
            }
            return j3;
        }
        j3 = j10;
        int i252 = this.offset;
        b = bArr[i252];
        this.type = b;
        if (b < -16) {
            int32Value = readInt32Value();
        }
        if (int32Value != 0) {
        }
        return j3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0335 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0150 A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readValueHashCode() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        this.strtype = b;
        this.strBegin = i2;
        if (b >= 73 && b <= 120) {
            this.strlen = b - 73;
        } else if (b == 121 || b == 122 || b == 123 || b == 124 || b == 125 || b == 127) {
            this.strlen = readLength();
            this.strBegin = this.offset;
        } else {
            throw readStringError();
        }
        int i3 = this.strlen;
        if (i3 < 0) {
            throw null;
        }
        if (b != 122) {
            if (b == 123) {
                int i4 = this.offset;
                char c = bArr[i4];
                if (c == -2 && bArr[i4 + 1] == -1) {
                    if (i3 <= 16) {
                        long j10 = 0;
                        for (int i5 = 2; i5 < this.strlen; i5 += 2) {
                            int i6 = i4 + i5;
                            char c2 = (char) ((bArr[i6 + 1] & 255) | ((bArr[i6] & 255) << 8));
                            if (c2 > 127 || (i5 == 0 && c2 == 0)) {
                                j10 = 0;
                                if (j10 != 0) {
                                    return j10;
                                }
                            } else {
                                byte b2 = (byte) c2;
                                switch ((i5 - 2) >> 1) {
                                    case 0:
                                        j10 = b2;
                                        continue;
                                        break;
                                    case 1:
                                        j8 = b2 << 8;
                                        j9 = j10 & 255;
                                        break;
                                    case 2:
                                        j8 = b2 << 16;
                                        j9 = j10 & 65535;
                                        break;
                                    case 3:
                                        j8 = b2 << 24;
                                        j9 = j10 & 16777215;
                                        break;
                                    case 4:
                                        j8 = ((long) b2) << 32;
                                        j9 = j10 & 4294967295L;
                                        break;
                                    case 5:
                                        j8 = ((long) b2) << 40;
                                        j9 = j10 & 1099511627775L;
                                        break;
                                    case 6:
                                        j8 = ((long) b2) << 48;
                                        j9 = j10 & 281474976710655L;
                                        break;
                                    case 7:
                                        j8 = ((long) b2) << 56;
                                        j9 = j10 & 72057594037927935L;
                                        break;
                                    default:
                                        break;
                                }
                                j10 = j9 + j8;
                            }
                        }
                        if (j10 != 0) {
                        }
                    }
                    j3 = -3750763034362895579L;
                    for (int i7 = 2; i7 < this.strlen; i7 += 2) {
                        int i8 = i4 + i7;
                        j3 = (j3 ^ ((long) ((char) ((bArr[i8 + 1] & 255) | ((bArr[i8] & 255) << 8))))) * 1099511628211L;
                    }
                } else if (c == -1 && bArr[i4 + 1] == -2) {
                    j3 = -3750763034362895579L;
                    for (int i9 = 2; i9 < this.strlen; i9 += 2) {
                        int i10 = i4 + i9;
                        j3 = (j3 ^ ((long) ((char) (((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255))))) * 1099511628211L;
                    }
                } else {
                    j3 = -3750763034362895579L;
                    for (int i11 = 0; i11 < this.strlen; i11 += 2) {
                        int i12 = i4 + i11;
                        j3 = (j3 ^ ((long) ((char) (((bArr[i12 + 1] & 255) << 8) | (bArr[i12] & 255))))) * 1099511628211L;
                    }
                }
            } else if (b == 125) {
                int i13 = this.offset;
                if (i3 <= 16) {
                    long j11 = 0;
                    for (int i14 = 0; i14 < this.strlen; i14 += 2) {
                        int i15 = i13 + i14;
                        char c3 = (char) ((bArr[i15 + 1] & 255) | ((bArr[i15] & 255) << 8));
                        if (c3 > 127 || (i14 == 0 && c3 == 0)) {
                            j11 = 0;
                            if (j11 != 0) {
                                return j11;
                            }
                        } else {
                            byte b3 = (byte) c3;
                            switch (i14 >> 1) {
                                case 0:
                                    j11 = b3;
                                    continue;
                                    break;
                                case 1:
                                    j6 = b3 << 8;
                                    j7 = j11 & 255;
                                    break;
                                case 2:
                                    j6 = b3 << 16;
                                    j7 = j11 & 65535;
                                    break;
                                case 3:
                                    j6 = b3 << 24;
                                    j7 = j11 & 16777215;
                                    break;
                                case 4:
                                    j6 = ((long) b3) << 32;
                                    j7 = j11 & 4294967295L;
                                    break;
                                case 5:
                                    j6 = ((long) b3) << 40;
                                    j7 = j11 & 1099511627775L;
                                    break;
                                case 6:
                                    j6 = ((long) b3) << 48;
                                    j7 = j11 & 281474976710655L;
                                    break;
                                case 7:
                                    j6 = ((long) b3) << 56;
                                    j7 = j11 & 72057594037927935L;
                                    break;
                                default:
                                    break;
                            }
                            j11 = j7 + j6;
                        }
                    }
                    if (j11 != 0) {
                    }
                }
                j3 = -3750763034362895579L;
                for (int i16 = 0; i16 < this.strlen; i16 += 2) {
                    int i17 = i13 + i16;
                    j3 = (j3 ^ ((long) ((char) ((bArr[i17 + 1] & 255) | ((bArr[i17] & 255) << 8))))) * 1099511628211L;
                }
            } else if (b == 124) {
                int i18 = this.offset;
                if (i3 <= 16) {
                    long j12 = 0;
                    for (int i19 = 0; i19 < this.strlen; i19 += 2) {
                        int i20 = i18 + i19;
                        char c4 = (char) (((bArr[i20 + 1] & 255) << 8) | (bArr[i20] & 255));
                        if (c4 > 127 || (i19 == 0 && c4 == 0)) {
                            j12 = 0;
                            if (j12 != 0) {
                                return j12;
                            }
                        } else {
                            byte b4 = (byte) c4;
                            switch (i19 >> 1) {
                                case 0:
                                    j12 = b4;
                                    continue;
                                    break;
                                case 1:
                                    j4 = b4 << 8;
                                    j5 = j12 & 255;
                                    break;
                                case 2:
                                    j4 = b4 << 16;
                                    j5 = j12 & 65535;
                                    break;
                                case 3:
                                    j4 = b4 << 24;
                                    j5 = j12 & 16777215;
                                    break;
                                case 4:
                                    j4 = ((long) b4) << 32;
                                    j5 = j12 & 4294967295L;
                                    break;
                                case 5:
                                    j4 = ((long) b4) << 40;
                                    j5 = j12 & 1099511627775L;
                                    break;
                                case 6:
                                    j4 = ((long) b4) << 48;
                                    j5 = j12 & 281474976710655L;
                                    break;
                                case 7:
                                    j4 = ((long) b4) << 56;
                                    j5 = j12 & 72057594037927935L;
                                    break;
                                default:
                                    break;
                            }
                            j12 = j5 + j4;
                        }
                    }
                    if (j12 != 0) {
                    }
                }
                j3 = -3750763034362895579L;
                for (int i21 = 0; i21 < this.strlen; i21 += 2) {
                    int i22 = i18 + i21;
                    j3 = (j3 ^ ((long) ((char) (((bArr[i22 + 1] & 255) << 8) | (bArr[i22] & 255))))) * 1099511628211L;
                }
            } else {
                if (i3 <= 8) {
                    int i23 = this.offset;
                    long j13 = 0;
                    for (int i24 = 0; i24 < this.strlen; i24++) {
                        int i25 = this.offset;
                        int i26 = bArr[i25];
                        if (i26 >= 0 && (i26 != 0 || bArr[i23] != 0)) {
                            switch (i24) {
                                case 0:
                                    j13 = i26;
                                    continue;
                                    this.offset = i25 + 1;
                                    break;
                                case 1:
                                    j = i26 << 8;
                                    j2 = j13 & 255;
                                    break;
                                case 2:
                                    j = i26 << 16;
                                    j2 = j13 & 65535;
                                    break;
                                case 3:
                                    j = i26 << 24;
                                    j2 = j13 & 16777215;
                                    break;
                                case 4:
                                    j = ((long) i26) << 32;
                                    j2 = j13 & 4294967295L;
                                    break;
                                case 5:
                                    j = ((long) i26) << 40;
                                    j2 = j13 & 1099511627775L;
                                    break;
                                case 6:
                                    j = ((long) i26) << 48;
                                    j2 = j13 & 281474976710655L;
                                    break;
                                case 7:
                                    j = ((long) i26) << 56;
                                    j2 = j13 & 72057594037927935L;
                                    break;
                                default:
                                    this.offset = i25 + 1;
                                    break;
                            }
                            j13 = j2 + j;
                            this.offset = i25 + 1;
                        } else {
                            this.offset = i23;
                            j13 = 0;
                            if (j13 != 0) {
                                return j13;
                            }
                        }
                    }
                    if (j13 != 0) {
                    }
                }
                long j14 = -3750763034362895579L;
                for (int i27 = 0; i27 < this.strlen; i27++) {
                    int i28 = this.offset;
                    this.offset = i28 + 1;
                    j14 = (((long) bArr[i28]) ^ j14) * 1099511628211L;
                }
                return j14;
            }
            return j3;
        }
        int i29 = this.offset + i3;
        long j15 = -3750763034362895579L;
        while (true) {
            int i30 = this.offset;
            if (i30 >= i29) {
                return j15;
            }
            int iChar2_utf8 = bArr[i30];
            if (iChar2_utf8 >= 0) {
                this.offset = i30 + 1;
            } else {
                int i31 = iChar2_utf8 & 255;
                switch (i31 >> 4) {
                    case 12:
                    case 13:
                        iChar2_utf8 = JSONReaderUTF8.char2_utf8(i31, bArr[i30 + 1], i30);
                        this.offset += 2;
                        break;
                    case 14:
                        iChar2_utf8 = JSONReaderUTF8.char2_utf8(i31, bArr[i30 + 1], bArr[i30 + 2], i30);
                        this.offset += 3;
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + this.offset);
                }
            }
            j15 = (((long) iChar2_utf8) ^ j15) * 1099511628211L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long getNameHashCode() {
        long j;
        long j2;
        int i = this.strBegin;
        int i2 = 0;
        long j3 = 0;
        int i3 = 0;
        while (i3 < this.strlen) {
            byte[] bArr = this.bytes;
            byte b = bArr[i];
            if (b < 0 || i3 >= 8 || (i3 == 0 && bArr[this.strBegin] == 0)) {
                i = this.strBegin;
                j3 = 0;
                if (j3 == 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i2 < this.strlen) {
                    j4 = (j4 ^ ((long) this.bytes[i])) * 1099511628211L;
                    i2++;
                    i++;
                }
                return j4;
            }
            switch (i3) {
                case 0:
                    j3 = b;
                    continue;
                    i3++;
                    i++;
                    break;
                case 1:
                    j = b << 8;
                    j2 = 255;
                    break;
                case 2:
                    j = b << 16;
                    j2 = 65535;
                    break;
                case 3:
                    j = b << 24;
                    j2 = 16777215;
                    break;
                case 4:
                    j = ((long) b) << 32;
                    j2 = 4294967295L;
                    break;
                case 5:
                    j = ((long) b) << 40;
                    j2 = 1099511627775L;
                    break;
                case 6:
                    j = ((long) b) << 48;
                    j2 = 281474976710655L;
                    break;
                case 7:
                    j = ((long) b) << 56;
                    j2 = 72057594037927935L;
                    break;
                default:
                    i3++;
                    i++;
                    break;
            }
            j3 = (j3 & j2) + j;
            i3++;
            i++;
        }
        if (j3 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getNameHashCodeLCase() {
        long j;
        long j2;
        int i = this.strBegin;
        int i2 = 0;
        long j3 = 0;
        int i3 = 0;
        while (i3 < this.strlen) {
            byte[] bArr = this.bytes;
            byte b = bArr[i];
            if (b < 0 || i3 >= 8 || (i3 == 0 && bArr[this.strBegin] == 0)) {
                i = this.strBegin;
                j3 = 0;
                if (j3 == 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i2 < this.strlen) {
                    int i4 = i + 1;
                    byte b2 = this.bytes[i];
                    if (b2 >= 65 && b2 <= 90) {
                        b2 = (byte) (b2 + 32);
                    }
                    if (b2 != 95 && b2 != 45 && b2 != 32) {
                        j4 = (j4 ^ ((long) b2)) * 1099511628211L;
                    }
                    i2++;
                    i = i4;
                }
                return j4;
            }
            if ((b != 95 && b != 45 && b != 32) || bArr[i + 1] == b) {
                if (b >= 65 && b <= 90) {
                    b = (byte) (b + 32);
                }
                switch (i3) {
                    case 0:
                        j3 = b;
                        break;
                    case 1:
                        j = b << 8;
                        j2 = 255;
                        j3 = (j3 & j2) + j;
                        break;
                    case 2:
                        j = b << 16;
                        j2 = 65535;
                        j3 = (j3 & j2) + j;
                        break;
                    case 3:
                        j = b << 24;
                        j2 = 16777215;
                        j3 = (j3 & j2) + j;
                        break;
                    case 4:
                        j = ((long) b) << 32;
                        j2 = 4294967295L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 5:
                        j = ((long) b) << 40;
                        j2 = 1099511627775L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 6:
                        j = ((long) b) << 48;
                        j2 = 281474976710655L;
                        j3 = (j3 & j2) + j;
                        break;
                    case 7:
                        j = ((long) b) << 56;
                        j2 = 72057594037927935L;
                        j3 = (j3 & j2) + j;
                        break;
                }
                i3++;
            }
            i++;
        }
        if (j3 == 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e1  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void skipValue() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b != 72) {
            if (b != 73) {
                switch (b) {
                    case BSError.BSDIFF_OLD_FILE_LOAD_FAILEDA /* -111 */:
                        this.offset += readInt32Value();
                        return;
                    case BSError.BSDIFF_OLD_FILE_INVALID /* -110 */:
                        readTypeHashCode();
                        skipValue();
                        return;
                    case BSError.BSDIFF_OOM /* -109 */:
                        if (isString()) {
                            skipName();
                            return;
                        }
                        throw notSupportType(b);
                    case -108:
                        return;
                    default:
                        switch (b) {
                            case -90:
                                while (true) {
                                    byte[] bArr2 = this.bytes;
                                    int i3 = this.offset;
                                    byte b2 = bArr2[i3];
                                    if (b2 == -91) {
                                        this.offset = i3 + 1;
                                        return;
                                    }
                                    byte[] bArr3 = FIXED_TYPE_SIZE;
                                    byte b3 = bArr3[b2 & 255];
                                    if (b3 > 0) {
                                        this.offset = i3 + b3;
                                    } else if (b3 == -1) {
                                        this.offset = i3 + 1;
                                        this.offset += readInt32Value();
                                    } else {
                                        skipName();
                                    }
                                    byte[] bArr4 = this.bytes;
                                    int i4 = this.offset;
                                    byte b4 = bArr3[bArr4[i4] & 255];
                                    if (b4 > 0) {
                                        this.offset = i4 + b4;
                                    } else if (b4 == -1) {
                                        this.offset = i4 + 1;
                                        this.offset += readInt32Value();
                                    } else {
                                        skipValue();
                                    }
                                }
                                break;
                            case -89:
                                this.offset = i + 4;
                                readInt32Value();
                                return;
                            case -88:
                                this.offset = i + 8;
                                readInt32Value();
                                return;
                            default:
                                switch (b) {
                                    case -86:
                                        this.offset = i + 8;
                                        readInt32Value();
                                        readString();
                                        return;
                                    case -85:
                                        this.offset = i + 9;
                                        return;
                                    case -84:
                                    case -83:
                                        break;
                                    default:
                                        switch (b) {
                                            case -81:
                                            case -80:
                                            case -79:
                                                return;
                                            default:
                                                switch (b) {
                                                    case -76:
                                                        readInt64Value();
                                                        return;
                                                    case -75:
                                                        break;
                                                    case -74:
                                                        readInt32Value();
                                                        return;
                                                    case -73:
                                                        break;
                                                    case -72:
                                                        readInt64Value();
                                                        return;
                                                    case -71:
                                                        readInt32Value();
                                                        readBigInteger();
                                                        return;
                                                    default:
                                                        switch (b) {
                                                            case -68:
                                                                this.offset = i + 3;
                                                                return;
                                                            case -67:
                                                                this.offset = i + 2;
                                                                return;
                                                            case -66:
                                                                break;
                                                            case -65:
                                                                break;
                                                            default:
                                                                switch (b) {
                                                                    case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                                                                    case 122:
                                                                    case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                                                                    case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                                                                    case 125:
                                                                        this.offset += readInt32Value();
                                                                        return;
                                                                    default:
                                                                        if (b < -16 || b > 47) {
                                                                            if (b < -40 || b > -17) {
                                                                                if (b >= 48 && b <= 63) {
                                                                                    this.offset = i + 2;
                                                                                    return;
                                                                                }
                                                                                if (b >= 64 && b <= 71) {
                                                                                    this.offset = i + 3;
                                                                                    return;
                                                                                }
                                                                                if (b >= 73 && b <= 120) {
                                                                                    this.offset = i2 + (b - 73);
                                                                                    return;
                                                                                }
                                                                                if (b >= -56 && b <= -41) {
                                                                                    this.offset = i + 2;
                                                                                    return;
                                                                                }
                                                                                if (b >= -64 && b <= -57) {
                                                                                    this.offset = i + 3;
                                                                                    return;
                                                                                }
                                                                                if (b >= -108 && b <= -92) {
                                                                                    int int32Value = b == -92 ? readInt32Value() : b - (-108);
                                                                                    for (int i5 = 0; i5 < int32Value; i5++) {
                                                                                        byte[] bArr5 = FIXED_TYPE_SIZE;
                                                                                        byte[] bArr6 = this.bytes;
                                                                                        int i6 = this.offset;
                                                                                        byte b5 = bArr5[bArr6[i6] & 255];
                                                                                        if (b5 > 0) {
                                                                                            this.offset = i6 + b5;
                                                                                        } else if (b5 == -1) {
                                                                                            this.offset = i6 + 1;
                                                                                            this.offset += readInt32Value();
                                                                                        } else {
                                                                                            skipValue();
                                                                                        }
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                throw notSupportType(b);
                                                                            }
                                                                            return;
                                                                        }
                                                                        return;
                                                                }
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                return;
            }
        }
        this.offset = i + 5;
    }

    public boolean skipName() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        this.strtype = b;
        if (b >= 73 && b <= 120) {
            this.offset = i2 + (b - 73);
            return true;
        }
        if (b == 121 || b == 122 || b == 123 || b == 124 || b == 125) {
            int length = readLength();
            this.strlen = length;
            this.offset += length;
            return true;
        }
        if (b == 127) {
            byte b2 = bArr[i2];
            if (b2 >= -16 && b2 <= 72) {
                readInt32Value();
                return true;
            }
            readString();
            readInt32Value();
            return true;
        }
        throw notSupportType(b);
    }

    public static JSONException notSupportType(byte b) {
        return new JSONException("name not support input : " + JSONB.typeName(b));
    }

    public final JSONException notSupportString() {
        throw new JSONException("readString not support type " + JSONB.typeName(this.strtype) + ", offset " + this.offset + "/" + this.bytes.length);
    }

    public final JSONException readInt32ValueError(byte b) {
        throw new JSONException("readInt32Value not support " + JSONB.typeName(b) + ", offset " + this.offset + "/" + this.bytes.length);
    }

    public final JSONException readInt64ValueError(byte b) {
        throw new JSONException("readInt64Value not support " + JSONB.typeName(b) + ", offset " + this.offset + "/" + this.bytes.length);
    }

    public final JSONException readStringError() {
        throw new JSONException("string value not support input " + JSONB.typeName(this.type) + " offset " + this.offset + "/" + this.bytes.length);
    }

    public static JSONException typeRefNotFound(int i) {
        throw new JSONException("type ref not found : " + i);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0096. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:79:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x073f  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String readFieldName() {
        Charset charset;
        String str;
        long j;
        byte b;
        long j2;
        byte b2;
        long j3;
        long j4;
        long j5;
        byte b3;
        long j6;
        long j7;
        int i;
        long j8;
        long j9;
        long j10;
        int i2;
        int i3;
        byte[] bArr = this.bytes;
        int i4 = this.offset;
        int i5 = i4 + 1;
        this.offset = i5;
        byte b4 = bArr[i4];
        this.strtype = b4;
        if (b4 == -81) {
            return null;
        }
        boolean z = b4 == 127;
        if (z) {
            b4 = bArr[i5];
            this.strtype = b4;
            if (b4 >= -16 && b4 <= 72) {
                int int32Value = readInt32Value();
                if (int32Value < 0) {
                    throw null;
                }
                if (int32Value == 0) {
                    this.strtype = this.symbol0StrType;
                    this.strlen = this.symbol0Length;
                    this.strBegin = this.symbol0Begin;
                    return getString();
                }
                long j11 = this.symbols[(int32Value * 2) + 1];
                int i6 = (int) j11;
                this.strtype = (byte) i6;
                this.strlen = i6 >> 8;
                this.strBegin = (int) (j11 >> 32);
                return getString();
            }
            this.offset = i4 + 2;
        }
        int i7 = this.offset;
        this.strBegin = i7;
        if (b4 < 73 || b4 > 121) {
            if (b4 == 122) {
                byte b5 = bArr[i7];
                if (b5 >= -16 && b5 <= 47) {
                    this.strlen = b5;
                    this.offset = i7 + 1;
                } else if (b5 >= 48 && b5 <= 63) {
                    this.strlen = ((b5 - 56) << 8) + (bArr[i7 + 1] & 255);
                    this.offset = i7 + 2;
                } else if (b5 >= 64 && b5 <= 71) {
                    this.strlen = getInt3(bArr, i7 + 1, b5);
                    this.offset += 3;
                } else {
                    this.strlen = readLength();
                }
                this.strBegin = this.offset;
                charset = StandardCharsets.UTF_8;
            } else if (b4 == 123) {
                this.strlen = readLength();
                this.strBegin = this.offset;
                charset = StandardCharsets.UTF_16;
            } else if (b4 == 124) {
                this.strlen = readLength();
                this.strBegin = this.offset;
                charset = StandardCharsets.UTF_16LE;
            } else if (b4 == 125) {
                this.strlen = readLength();
                this.strBegin = this.offset;
                charset = StandardCharsets.UTF_16BE;
            } else if (b4 == 126) {
                this.strlen = readLength();
                if (GB18030 == null) {
                    GB18030 = Charset.forName("GB18030");
                }
                charset = GB18030;
            } else {
                charset = StandardCharsets.UTF_8;
            }
            str = null;
        } else {
            if (b4 == 121) {
                this.strlen = readLength();
                this.strBegin = this.offset;
            } else {
                int i8 = b4 - 73;
                this.strlen = i8;
                if (JDKUtils.BIG_ENDIAN) {
                    switch (i8) {
                        case 1:
                            j3 = ((long) bArr[i7]) & 255;
                            j6 = -1;
                            break;
                        case 2:
                            j = (((long) bArr[i7 + 1]) & 255) << 8;
                            b = bArr[i7];
                            j7 = ((long) b) & 255;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 3:
                            j = ((long) (bArr[i7 + 2] << 16)) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b = bArr[i7];
                            j7 = ((long) b) & 255;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 4:
                            j3 = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                            j6 = -1;
                            break;
                        case 5:
                            j = ((long) bArr[i7 + 4]) << 32;
                            i = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                            j7 = ((long) i) & 4294967295L;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 6:
                            j = (((long) bArr[i7 + 5]) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32);
                            i = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                            j7 = ((long) i) & 4294967295L;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 7:
                            j = (((long) bArr[i7 + 6]) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32);
                            i = JDKUtils.UNSAFE.getInt(bArr, BASE + ((long) i7));
                            j7 = ((long) i) & 4294967295L;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 8:
                            j3 = JDKUtils.UNSAFE.getLong(bArr, BASE + ((long) i7));
                            j6 = -1;
                            break;
                        case 9:
                            j3 = bArr[i7];
                            j8 = JDKUtils.UNSAFE.getLong(bArr, BASE + ((long) i7) + 1);
                            j6 = j8;
                            break;
                        case 10:
                            Unsafe unsafe = JDKUtils.UNSAFE;
                            long j12 = BASE;
                            long j13 = i7;
                            j9 = unsafe.getShort(bArr, j12 + j13);
                            j10 = unsafe.getLong(bArr, j12 + j13 + 2);
                            j6 = j10;
                            j3 = j9;
                            break;
                        case 11:
                            j3 = ((long) (bArr[i7] << 16)) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7 + 2]) & 255);
                            j8 = JDKUtils.UNSAFE.getLong(bArr, BASE + ((long) i7) + 3);
                            j6 = j8;
                            break;
                        case 12:
                            Unsafe unsafe2 = JDKUtils.UNSAFE;
                            long j14 = BASE;
                            long j15 = i7;
                            j9 = unsafe2.getInt(bArr, j14 + j15);
                            j10 = unsafe2.getLong(bArr, j14 + j15 + 4);
                            j6 = j10;
                            j3 = j9;
                            break;
                        case 13:
                            long j16 = ((long) bArr[i7 + 4]) << 32;
                            Unsafe unsafe3 = JDKUtils.UNSAFE;
                            long j17 = BASE;
                            long j18 = i7;
                            j3 = j16 + (((long) unsafe3.getInt(bArr, j17 + j18)) & 4294967295L);
                            j8 = unsafe3.getLong(bArr, j17 + j18 + 5);
                            j6 = j8;
                            break;
                        case 14:
                            long j19 = (((long) bArr[i7 + 5]) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32);
                            Unsafe unsafe4 = JDKUtils.UNSAFE;
                            long j20 = BASE;
                            long j21 = i7;
                            j3 = j19 + (((long) unsafe4.getInt(bArr, j20 + j21)) & 4294967295L);
                            j8 = unsafe4.getLong(bArr, j20 + j21 + 6);
                            j6 = j8;
                            break;
                        case 15:
                            long j22 = (((long) bArr[i7 + 6]) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32);
                            Unsafe unsafe5 = JDKUtils.UNSAFE;
                            long j23 = BASE;
                            long j24 = i7;
                            j3 = j22 + (((long) unsafe5.getInt(bArr, j23 + j24)) & 4294967295L);
                            j8 = unsafe5.getLong(bArr, j23 + j24 + 7);
                            j6 = j8;
                            break;
                        case 16:
                            Unsafe unsafe6 = JDKUtils.UNSAFE;
                            long j25 = BASE;
                            long j26 = i7;
                            j3 = unsafe6.getLong(bArr, j25 + j26);
                            j8 = unsafe6.getLong(bArr, j25 + j26 + 8);
                            j6 = j8;
                            break;
                    }
                    i2 = this.strlen;
                    i3 = this.offset;
                    if (bArr[(i3 + i2) - 1] <= 0 || j3 == -1) {
                        str = null;
                        charset = StandardCharsets.ISO_8859_1;
                    } else if (j6 != -1) {
                        long j27 = j3 ^ j6;
                        JSONFactory.NameCacheEntry2[] nameCacheEntry2Arr = JSONFactory.NAME_CACHE2;
                        int length = ((int) (j27 ^ (j27 >>> 32))) & (nameCacheEntry2Arr.length - 1);
                        JSONFactory.NameCacheEntry2 nameCacheEntry2 = nameCacheEntry2Arr[length];
                        if (nameCacheEntry2 == null) {
                            str = getLatin1String(i3, i2);
                            nameCacheEntry2Arr[length] = new JSONFactory.NameCacheEntry2(str, j3, j6);
                            this.offset += i2;
                        } else if (nameCacheEntry2.value0 == j3 && nameCacheEntry2.value1 == j6) {
                            this.offset = i3 + i2;
                            str = nameCacheEntry2.name;
                        }
                        charset = StandardCharsets.ISO_8859_1;
                    } else {
                        NameCacheEntry[] nameCacheEntryArr = JSONFactory.NAME_CACHE;
                        int length2 = ((int) (j3 ^ (j3 >>> 32))) & (nameCacheEntryArr.length - 1);
                        NameCacheEntry nameCacheEntry = nameCacheEntryArr[length2];
                        if (nameCacheEntry == null) {
                            str = getLatin1String(i3, i2);
                            nameCacheEntryArr[length2] = new NameCacheEntry(str, j3);
                            this.offset += i2;
                        } else if (nameCacheEntry.value == j3) {
                            this.offset = i3 + i2;
                            str = nameCacheEntry.name;
                        }
                        charset = StandardCharsets.ISO_8859_1;
                    }
                } else {
                    switch (i8) {
                        case 3:
                            j = ((long) (bArr[i7 + 2] << 16)) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b = bArr[i7];
                            j7 = ((long) b) & 255;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 4:
                            j = ((long) (bArr[i7 + 3] << 24)) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b = bArr[i7];
                            j7 = ((long) b) & 255;
                            j3 = j + j7;
                            j6 = -1;
                            break;
                        case 5:
                            j2 = (((long) bArr[i7 + 4]) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b2 = bArr[i7];
                            j3 = j2 + (((long) b2) & 255);
                            j6 = -1;
                            break;
                        case 6:
                            j2 = (((long) bArr[i7 + 5]) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b2 = bArr[i7];
                            j3 = j2 + (((long) b2) & 255);
                            j6 = -1;
                            break;
                        case 7:
                            long j28 = (((long) bArr[i7 + 6]) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40);
                            byte b6 = bArr[i7 + 4];
                            j2 = j28 + ((((long) b6) & 255) << 32) + ((((long) b6) & 255) << 24) + ((((long) bArr[i7 + 3]) & 255) << 16) + ((((long) bArr[i7 + 2]) & 255) << 8);
                            b2 = bArr[i7];
                            j3 = j2 + (((long) b2) & 255);
                            j6 = -1;
                            break;
                        case 8:
                            j2 = (((long) bArr[i7 + 7]) << 56) + ((((long) bArr[i7 + 6]) & 255) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8);
                            b2 = bArr[i7];
                            j3 = j2 + (((long) b2) & 255);
                            j6 = -1;
                            break;
                        case 9:
                            j4 = bArr[i7];
                            j5 = (((long) bArr[i7 + 8]) << 56) + ((long) (bArr[i7 + 7] << 48)) + ((((long) bArr[i7 + 6]) & 255) << 40) + ((((long) bArr[i7 + 5]) & 255) << 32) + ((((long) bArr[i7 + 4]) & 255) << 24) + ((((long) bArr[i7 + 3]) & 255) << 16) + ((((long) bArr[i7 + 2]) & 255) << 8);
                            b3 = bArr[i7 + 1];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 10:
                            j4 = ((long) (bArr[i7 + 1] << 8)) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 9]) << 56) + ((((long) bArr[i7 + 8]) & 255) << 48) + ((((long) bArr[i7 + 7]) & 255) << 40) + ((((long) bArr[i7 + 6]) & 255) << 32) + ((((long) bArr[i7 + 5]) & 255) << 24) + ((((long) bArr[i7 + 4]) & 255) << 16) + ((((long) bArr[i7 + 3]) & 255) << 8);
                            b3 = bArr[i7 + 2];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 11:
                            j3 = ((long) (bArr[i7 + 2] << 16)) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j6 = (((long) bArr[i7 + 10]) << 56) + ((((long) bArr[i7 + 9]) & 255) << 48) + ((((long) bArr[i7 + 8]) & 255) << 40) + ((((long) bArr[i7 + 7]) & 255) << 32) + ((((long) bArr[i7 + 6]) & 255) << 24) + ((((long) bArr[i7 + 5]) & 255) << 16) + ((((long) bArr[i7 + 4]) & 255) << 8) + (((long) bArr[i7 + 3]) & 255);
                            break;
                        case 12:
                            j4 = ((long) (bArr[i7 + 3] << 24)) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 11]) << 56) + ((((long) bArr[i7 + 10]) & 255) << 48) + ((((long) bArr[i7 + 9]) & 255) << 40) + ((((long) bArr[i7 + 8]) & 255) << 32) + ((((long) bArr[i7 + 7]) & 255) << 24) + ((((long) bArr[i7 + 6]) & 255) << 16) + ((((long) bArr[i7 + 5]) & 255) << 8);
                            b3 = bArr[i7 + 4];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 13:
                            j4 = (((long) bArr[i7 + 4]) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 12]) << 56) + ((((long) bArr[i7 + 11]) & 255) << 48) + ((((long) bArr[i7 + 10]) & 255) << 40) + ((((long) bArr[i7 + 9]) & 255) << 32) + ((((long) bArr[i7 + 8]) & 255) << 24) + ((((long) bArr[i7 + 7]) & 255) << 16) + ((((long) bArr[i7 + 6]) & 255) << 8);
                            b3 = bArr[i7 + 5];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 14:
                            j4 = (((long) bArr[i7 + 5]) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 13]) << 56) + ((((long) bArr[i7 + 12]) & 255) << 48) + ((((long) bArr[i7 + 11]) & 255) << 40) + ((((long) bArr[i7 + 10]) & 255) << 32) + ((((long) bArr[i7 + 9]) & 255) << 24) + ((((long) bArr[i7 + 8]) & 255) << 16) + ((((long) bArr[i7 + 7]) & 255) << 8);
                            b3 = bArr[i7 + 6];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 15:
                            j4 = (((long) bArr[i7 + 6]) << 48) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 14]) << 56) + ((((long) bArr[i7 + 13]) & 255) << 48) + ((((long) bArr[i7 + 12]) & 255) << 40) + ((((long) bArr[i7 + 11]) & 255) << 32) + ((((long) bArr[i7 + 10]) & 255) << 24) + ((((long) bArr[i7 + 9]) & 255) << 16) + ((((long) bArr[i7 + 8]) & 255) << 8);
                            b3 = bArr[i7 + 7];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                        case 16:
                            j4 = (((long) bArr[i7 + 7]) << 56) + ((long) (bArr[i7 + 6] << 48)) + ((((long) bArr[i7 + 5]) & 255) << 40) + ((((long) bArr[i7 + 4]) & 255) << 32) + ((((long) bArr[i7 + 3]) & 255) << 24) + ((((long) bArr[i7 + 2]) & 255) << 16) + ((((long) bArr[i7 + 1]) & 255) << 8) + (((long) bArr[i7]) & 255);
                            j5 = (((long) bArr[i7 + 15]) << 56) + ((((long) bArr[i7 + 14]) & 255) << 48) + ((((long) bArr[i7 + 13]) & 255) << 40) + ((((long) bArr[i7 + 12]) & 255) << 32) + ((((long) bArr[i7 + 11]) & 255) << 24) + ((((long) bArr[i7 + 10]) & 255) << 16) + ((((long) bArr[i7 + 9]) & 255) << 8);
                            b3 = bArr[i7 + 8];
                            j6 = (((long) b3) & 255) + j5;
                            j3 = j4;
                            break;
                    }
                    i2 = this.strlen;
                    i3 = this.offset;
                    if (bArr[(i3 + i2) - 1] <= 0) {
                        str = null;
                        charset = StandardCharsets.ISO_8859_1;
                    }
                }
            }
            j3 = -1;
            j6 = -1;
            i2 = this.strlen;
            i3 = this.offset;
            if (bArr[(i3 + i2) - 1] <= 0) {
            }
        }
        int i9 = this.strlen;
        if (i9 < 0) {
            throw null;
        }
        if (str == null) {
            if (charset == StandardCharsets.ISO_8859_1 && JDKUtils.ANDROID_SDK_INT < 34) {
                char[] andSet = this.charBuf;
                if (andSet == null) {
                    andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
                    this.charBuf = andSet;
                }
                if (andSet == null || andSet.length < i9) {
                    andSet = new char[i9];
                    this.charBuf = andSet;
                }
                for (int i10 = 0; i10 < i9; i10++) {
                    andSet[i10] = (char) (bArr[this.offset + i10] & 255);
                }
                str = new String(andSet, 0, i9);
            }
            if (str == null) {
                str = new String(bArr, this.offset, this.strlen, charset);
            }
            this.offset += this.strlen;
        }
        if (z) {
            int int32Value2 = readInt32Value();
            if (int32Value2 == 0) {
                this.symbol0Begin = this.strBegin;
                this.symbol0Length = this.strlen;
                this.symbol0StrType = b4;
            } else {
                long[] jArr = this.symbols;
                if (jArr == null) {
                    int i11 = (int32Value2 * 2) + 2;
                    if (i11 < 32) {
                        i11 = 32;
                    }
                    this.symbols = new long[i11];
                } else if (jArr.length < (int32Value2 * 2) + 2) {
                    this.symbols = Arrays.copyOf(jArr, jArr.length + 16);
                }
                this.symbols[(int32Value2 * 2) + 1] = (((long) this.strBegin) << 32) + (((long) this.strlen) << 8) + ((long) b4);
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String getFieldName() {
        return getString();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String readString() {
        int length;
        String str;
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        this.strtype = b;
        if (b == -81) {
            return null;
        }
        this.strBegin = i2;
        if (b < 73 || b > 121) {
            return readStringNonAscii();
        }
        if (b == 121) {
            length = bArr[i2];
            if (length >= -16 && length <= 47) {
                this.offset = i + 2;
            } else if (length >= 48 && length <= 63) {
                length = ((length - 56) << 8) + (bArr[i + 2] & 255);
                this.offset = i + 3;
            } else if (length >= 64 && length <= 71) {
                length = getInt3(bArr, i + 2, length);
                this.offset += 3;
            } else {
                length = readLength();
            }
            this.strBegin = this.offset;
        } else {
            length = b - 73;
        }
        if (length < 0) {
            throw null;
        }
        this.strlen = length;
        if (JDKUtils.ANDROID_SDK_INT < 34) {
            char[] andSet = this.charBuf;
            if (andSet == null) {
                andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
                this.charBuf = andSet;
            }
            if (andSet == null || andSet.length < length) {
                andSet = new char[length];
                this.charBuf = andSet;
            }
            for (int i3 = 0; i3 < length; i3++) {
                andSet[i3] = (char) (this.bytes[this.offset + i3] & 255);
            }
            str = new String(andSet, 0, length);
        } else {
            str = new String(this.bytes, this.offset, length, StandardCharsets.ISO_8859_1);
        }
        this.offset += length;
        return (this.context.features & JSONReader.Feature.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public Date readDate() {
        LocalDateTime localDateTimeM1927of;
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        if (b == -87) {
            byte b2 = bArr[i + 3];
            this.offset = i + 5;
            localDateTimeM1927of = LocalDate.m1925of((bArr[i + 1] << 8) + (bArr[i + 2] & 255), b2, bArr[i + 4]).atStartOfDay();
        } else if (b == -88) {
            byte b3 = bArr[i + 6];
            this.offset = i + 8;
            localDateTimeM1927of = LocalDateTime.m1927of((bArr[i + 1] << 8) + (bArr[i + 2] & 255), bArr[i + 3], bArr[i + 4], bArr[i + 5], b3, bArr[i + 7], readInt32Value());
        } else {
            localDateTimeM1927of = null;
        }
        if (localDateTimeM1927of != null) {
            return localDateTimeM1927of.toInstant(this.context.getZoneId()).toDate();
        }
        long millis = DateUtils.parseMillis(readString(), ZoneId.DEFAULT_ZONE_ID);
        if (millis == 0) {
            return null;
        }
        return new Date(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String readStringNonAscii() {
        Charset charset;
        String utf16be;
        Charset charset2;
        byte b = this.strtype;
        if (b == 122) {
            byte[] bArr = this.bytes;
            int i = this.offset;
            byte b2 = bArr[i];
            if (b2 >= -16 && b2 <= 47) {
                this.strlen = b2;
                this.offset = i + 1;
            } else if (b2 >= 48 && b2 <= 63) {
                this.strlen = ((b2 - 56) << 8) + (bArr[i + 1] & 255);
                this.offset = i + 2;
            } else {
                this.strlen = readLength();
            }
            this.strBegin = this.offset;
            charset = StandardCharsets.UTF_8;
        } else {
            if (b != 123) {
                if (b == 124) {
                    utf16be = readUTF16LE();
                    charset2 = StandardCharsets.UTF_16LE;
                } else if (b == 125) {
                    utf16be = readUTF16BE();
                    if (utf16be != null) {
                        return utf16be;
                    }
                    charset2 = StandardCharsets.UTF_16BE;
                } else if (b == 126) {
                    readGB18030();
                    charset = GB18030;
                } else {
                    return readStringTypeNotMatch();
                }
                if (utf16be == null) {
                    return (this.context.features & JSONReader.Feature.TrimString.mask) != 0 ? utf16be.trim() : utf16be;
                }
                int i2 = this.strlen;
                if (i2 < 0) {
                    throw null;
                }
                String str = new String(this.bytes, this.offset, i2, charset2);
                this.offset += this.strlen;
                return (this.context.features & JSONReader.Feature.TrimString.mask) != 0 ? str.trim() : str;
            }
            this.strlen = readLength();
            this.strBegin = this.offset;
            charset = StandardCharsets.UTF_16;
        }
        charset2 = charset;
        utf16be = null;
        if (utf16be == null) {
        }
    }

    public final String readGB18030() {
        this.strlen = readLength();
        this.strBegin = this.offset;
        if (GB18030 != null) {
            return null;
        }
        GB18030 = Charset.forName("GB18030");
        return null;
    }

    public final String readUTF16BE() {
        this.strlen = readLength();
        this.strBegin = this.offset;
        return null;
    }

    public final String readUTF16LE() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            this.offset = i + 1;
            this.strlen = b;
        } else if (b >= 48 && b <= 63) {
            this.offset = i + 2;
            this.strlen = ((b - 56) << 8) + (bArr[i + 1] & 255);
        } else {
            this.strlen = readLength();
        }
        this.strBegin = this.offset;
        if (this.strlen == 0) {
            return "";
        }
        return null;
    }

    public final String readStringTypeNotMatch() {
        BigDecimal bigDecimal;
        byte b = this.strtype;
        if (b >= -16 && b <= 47) {
            return Byte.toString(b);
        }
        if (b >= 48 && b <= 63) {
            byte[] bArr = this.bytes;
            int i = this.offset;
            this.offset = i + 1;
            return Integer.toString(((b - 56) << 8) + (bArr[i] & 255));
        }
        if (b >= 64 && b <= 71) {
            int int3 = getInt3(this.bytes, this.offset, b);
            this.offset += 2;
            return Integer.toString(int3);
        }
        if (b >= -40 && b <= -17) {
            return Integer.toString(b + 32);
        }
        if (b >= -56 && b <= -41) {
            byte[] bArr2 = this.bytes;
            int i2 = this.offset;
            this.offset = i2 + 1;
            return Integer.toString(((b + 48) << 8) + (bArr2[i2] & 255));
        }
        if (b >= -64 && b <= -57) {
            byte[] bArr3 = this.bytes;
            int i3 = this.offset;
            int i4 = i3 + 1;
            int i5 = ((b + 60) << 16) + ((bArr3[i3] & 255) << 8);
            this.offset = i3 + 2;
            return Integer.toString(i5 + (bArr3[i4] & 255));
        }
        if (b == -110) {
            this.offset--;
            Object any = readAny();
            if (any == null) {
                return null;
            }
            return JSON.toJSONString(any, JSONWriter.Feature.WriteThrowableClassName);
        }
        if (b == -81) {
            return null;
        }
        if (b != 72) {
            if (b == -66) {
                long jReverseBytes = JDKUtils.UNSAFE.getLong(this.bytes, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                if (!JDKUtils.BIG_ENDIAN) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                this.offset += 8;
                return Long.toString(jReverseBytes);
            }
            if (b != -65) {
                switch (b) {
                    case -85:
                        long jReverseBytes2 = JDKUtils.UNSAFE.getLong(this.bytes, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                        }
                        return DateUtils.toString(jReverseBytes2, false, ZoneId.DEFAULT_ZONE_ID);
                    case -84:
                        long j = IOUtils.getInt(this.bytes, this.offset);
                        this.offset += 4;
                        return DateUtils.toString(j * 1000, false, ZoneId.DEFAULT_ZONE_ID);
                    case -83:
                        long j2 = IOUtils.getInt(this.bytes, this.offset);
                        this.offset += 4;
                        return DateUtils.toString(j2 * 60000, false, ZoneId.DEFAULT_ZONE_ID);
                    default:
                        switch (b) {
                            case -78:
                                return "0.0";
                            case -77:
                                return "1.0";
                            case -76:
                                return Double.toString(readInt64Value());
                            case -75:
                                long jReverseBytes3 = JDKUtils.UNSAFE.getLong(this.bytes, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                                this.offset += 8;
                                if (!JDKUtils.BIG_ENDIAN) {
                                    jReverseBytes3 = Long.reverseBytes(jReverseBytes3);
                                }
                                return Double.toString(Double.longBitsToDouble(jReverseBytes3));
                            case -74:
                                return Float.toString(readInt32Value());
                            case -73:
                                int i6 = IOUtils.getInt(this.bytes, this.offset);
                                this.offset += 4;
                                return Float.toString(Float.intBitsToFloat(i6));
                            case -72:
                            case -70:
                                return Long.toString(readInt64Value());
                            case -71:
                                int int32Value = readInt32Value();
                                BigInteger bigInteger = readBigInteger();
                                if (int32Value == 0) {
                                    bigDecimal = new BigDecimal(bigInteger);
                                } else {
                                    bigDecimal = new BigDecimal(bigInteger, int32Value);
                                }
                                return bigDecimal.toString();
                            case -69:
                                int int32Value2 = readInt32Value();
                                byte[] bArr4 = new byte[int32Value2];
                                System.arraycopy(this.bytes, this.offset, bArr4, 0, int32Value2);
                                this.offset += int32Value2;
                                return new BigInteger(bArr4).toString();
                            default:
                                throw notSupportString();
                        }
                }
            }
        }
        long j3 = IOUtils.getInt(this.bytes, this.offset);
        this.offset += 4;
        return Long.toString(j3);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String[] readStringArray() {
        if (nextIfMatch((byte) -110) && readTypeHashCode() != ObjectReaderImplStringArray.HASH_TYPE) {
            throw new JSONException(info("not support type " + getString()));
        }
        int iStartArray = startArray();
        if (iStartArray == -1) {
            return null;
        }
        String[] strArr = new String[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            strArr[i] = readString();
        }
        return strArr;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public char readCharValue() {
        int int32Value;
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        if (b == -112) {
            this.offset = i + 1;
            int32Value = readInt32Value();
        } else {
            if (b == 73) {
                this.offset = i + 1;
                return (char) 0;
            }
            if (b > 73 && b < 120) {
                this.offset = i + 2;
                int32Value = bArr[i + 1] & 255;
            } else {
                String string = readString();
                if (string == null || string.isEmpty()) {
                    return (char) 0;
                }
                return string.charAt(0);
            }
        }
        return (char) int32Value;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long[] readInt64ValueArray() {
        if (nextIfMatch((byte) -110)) {
            long typeHashCode = readTypeHashCode();
            if (typeHashCode != ObjectReaderImplInt64ValueArray.HASH_TYPE && typeHashCode != ObjectReaderImplInt64Array.HASH_TYPE && typeHashCode != ObjectReaderImplInt32Array.HASH_TYPE && typeHashCode != ObjectReaderImplInt32ValueArray.HASH_TYPE) {
                throw new JSONException(info("not support " + getString()));
            }
        }
        int iStartArray = startArray();
        if (iStartArray == -1) {
            return null;
        }
        long[] jArr = new long[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            jArr[i] = readInt64Value();
        }
        return jArr;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long readInt64Value() {
        long jReverseBytes;
        int i;
        long j;
        this.wasNull = false;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < -40 || b > -17) {
            if (b >= -56 && b <= -41) {
                jReverseBytes = ((b + 48) << 8) + (bArr[i3] & 255);
                i = i2 + 2;
            } else if (b >= -64 && b <= -57) {
                jReverseBytes = ((b + 60) << 16) + ((bArr[i3] & 255) << 8) + (bArr[i2 + 2] & 255);
                i = i2 + 3;
            } else if (b == -65) {
                jReverseBytes = IOUtils.getInt(bArr, i3);
                i = i2 + 5;
            } else if (b == -66) {
                jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                if (!JDKUtils.BIG_ENDIAN) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                i = i2 + 9;
            } else {
                this.offset = i3;
                return readInt64Value0(bArr, b);
            }
            long j2 = jReverseBytes;
            i3 = i;
            j = j2;
        } else {
            j = b + 32;
        }
        this.offset = i3;
        return j;
    }

    public final long readInt64Value0(byte[] bArr, byte b) {
        BigDecimal bigDecimal;
        if (b >= 48 && b <= 63) {
            this.offset = this.offset + 1;
            return ((b - 56) << 8) + (bArr[r0] & 255);
        }
        if (b >= -16 && b <= 47) {
            return b;
        }
        if (b >= 64 && b <= 71) {
            int int3 = getInt3(bArr, this.offset, b);
            this.offset += 2;
            return int3;
        }
        if (b == -71) {
            int int32Value = readInt32Value();
            BigInteger bigInteger = readBigInteger();
            if (int32Value == 0) {
                bigDecimal = new BigDecimal(bigInteger);
            } else {
                bigDecimal = new BigDecimal(bigInteger, int32Value);
            }
            return bigDecimal.longValue();
        }
        if (b == 72) {
            int i = IOUtils.getInt(bArr, this.offset);
            this.offset += 4;
            return i;
        }
        if (b == 124) {
            int int32Value2 = readInt32Value();
            String str = new String(bArr, this.offset, int32Value2, StandardCharsets.UTF_16LE);
            this.offset += int32Value2;
            if (str.indexOf(46) == -1) {
                return new BigInteger(str).intValue();
            }
            return TypeUtils.toBigDecimal(str).intValue();
        }
        if (b == -68) {
            int i2 = this.offset;
            int i3 = (bArr[i2 + 1] & 255) + (bArr[i2] << 8);
            this.offset = i2 + 2;
            return i3;
        }
        if (b == -67) {
            this.offset = this.offset + 1;
            return bArr[r7];
        }
        if (b == 121) {
            int int32Value3 = readInt32Value();
            String latin1String = getLatin1String(this.offset, int32Value3);
            this.offset += int32Value3;
            if (latin1String.indexOf(46) == -1) {
                return new BigInteger(latin1String).intValue();
            }
            return TypeUtils.toBigDecimal(latin1String).intValue();
        }
        if (b != 122) {
            switch (b) {
                case -85:
                    long j = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                    this.offset += 8;
                    return JDKUtils.BIG_ENDIAN ? j : Long.reverseBytes(j);
                case -84:
                    long j2 = IOUtils.getInt(bArr, this.offset);
                    this.offset += 4;
                    return j2 * 1000;
                case -83:
                    long j3 = IOUtils.getInt(bArr, this.offset);
                    this.offset += 4;
                    return j3 * 60000;
                default:
                    switch (b) {
                        case -81:
                            if ((this.context.features & JSONReader.Feature.ErrorOnNullForPrimitives.mask) != 0) {
                                throw new JSONException(info("long value not support input null"));
                            }
                            this.wasNull = true;
                            return 0L;
                        case -80:
                        case -78:
                            return 0L;
                        case -79:
                        case -77:
                            return 1L;
                        case -76:
                            return readInt64Value();
                        case -75:
                            this.offset--;
                            return (long) readDoubleValue();
                        case -74:
                            return readInt32Value();
                        case -73:
                            int i4 = IOUtils.getInt(bArr, this.offset);
                            this.offset += 4;
                            return (long) Float.intBitsToFloat(i4);
                        default:
                            if (b >= 73 && b <= 120) {
                                int i5 = b - 73;
                                String latin1String2 = getLatin1String(this.offset, i5);
                                this.offset += i5;
                                if (latin1String2.indexOf(46) == -1) {
                                    return new BigInteger(latin1String2).longValue();
                                }
                                return TypeUtils.toBigDecimal(latin1String2).longValue();
                            }
                            throw readInt64ValueError(b);
                    }
            }
        }
        int int32Value4 = readInt32Value();
        String str2 = new String(bArr, this.offset, int32Value4, StandardCharsets.UTF_8);
        this.offset += int32Value4;
        if (str2.indexOf(46) == -1) {
            return new BigInteger(str2).intValue();
        }
        return TypeUtils.toBigDecimal(str2).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int readInt32Value() {
        int i;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b >= -16) {
            i = b;
            if (b > 47) {
                if (b >= 48 && b <= 63) {
                    int i4 = ((b - 56) << 8) + (bArr[i3] & 255);
                    i3 = i2 + 2;
                    i = i4;
                } else if (b >= 64 && b <= 71) {
                    int int3 = getInt3(bArr, i3, b);
                    i3 = i2 + 3;
                    i = int3;
                } else if (b == 72) {
                    int i5 = IOUtils.getInt(bArr, i3);
                    i3 = i2 + 5;
                    i = i5;
                } else {
                    this.offset = i3;
                    return readInt32Value0(bArr, b);
                }
            }
        }
        this.offset = i3;
        return i;
    }

    public final int readInt32Value0(byte[] bArr, byte b) {
        BigDecimal bigDecimal;
        if (b >= -40 && b <= -17) {
            return b + 32;
        }
        if (b >= -56 && b <= -41) {
            int i = this.offset;
            this.offset = i + 1;
            return ((b + 48) << 8) + (bArr[i] & 255);
        }
        if (b >= -64 && b <= -57) {
            int i2 = this.offset;
            int i3 = i2 + 1;
            int i4 = ((b + 60) << 16) + ((bArr[i2] & 255) << 8);
            this.offset = i2 + 2;
            return i4 + (bArr[i3] & 255);
        }
        if (b != -84 && b != -83) {
            if (b == -71) {
                int int32Value = readInt32Value();
                BigInteger bigInteger = readBigInteger();
                if (int32Value == 0) {
                    bigDecimal = new BigDecimal(bigInteger);
                } else {
                    bigDecimal = new BigDecimal(bigInteger, int32Value);
                }
                return bigDecimal.intValue();
            }
            if (b == 124) {
                int int32Value2 = readInt32Value();
                String str = new String(bArr, this.offset, int32Value2, StandardCharsets.UTF_16LE);
                this.offset += int32Value2;
                if (str.indexOf(46) == -1) {
                    return new BigInteger(str).intValue();
                }
                return TypeUtils.toBigDecimal(str).intValue();
            }
            if (b == 121) {
                int int32Value3 = readInt32Value();
                String latin1String = getLatin1String(this.offset, int32Value3);
                this.offset += int32Value3;
                if (latin1String.indexOf(46) == -1) {
                    return new BigInteger(latin1String).intValue();
                }
                return TypeUtils.toBigDecimal(latin1String).intValue();
            }
            if (b != 122) {
                switch (b) {
                    case -81:
                        if ((this.context.features & JSONReader.Feature.ErrorOnNullForPrimitives.mask) != 0) {
                            throw new JSONException(info("int value not support input null"));
                        }
                        this.wasNull = true;
                        return 0;
                    case -80:
                    case -78:
                        return 0;
                    case -79:
                    case -77:
                        return 1;
                    case -76:
                        return (int) readInt64Value();
                    case -75:
                        this.offset--;
                        return (int) readDoubleValue();
                    case -74:
                        return readInt32Value();
                    case -73:
                        int i5 = IOUtils.getInt(bArr, this.offset);
                        this.offset += 4;
                        return (int) Float.intBitsToFloat(i5);
                    default:
                        switch (b) {
                            case -68:
                                int i6 = this.offset;
                                int i7 = (bArr[i6 + 1] & 255) + (bArr[i6] << 8);
                                this.offset = i6 + 2;
                                return i7;
                            case -67:
                                int i8 = this.offset;
                                this.offset = i8 + 1;
                                return bArr[i8];
                            case -66:
                                long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                                this.offset += 8;
                                if (!JDKUtils.BIG_ENDIAN) {
                                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                                }
                                return (int) jReverseBytes;
                            case -65:
                                break;
                            default:
                                if (b >= 73 && b <= 120) {
                                    int i9 = b - 73;
                                    String latin1String2 = getLatin1String(this.offset, i9);
                                    this.offset += i9;
                                    if (latin1String2.indexOf(46) == -1) {
                                        return new BigInteger(latin1String2).intValue();
                                    }
                                    return TypeUtils.toBigDecimal(latin1String2).intValue();
                                }
                                throw readInt32ValueError(b);
                        }
                        break;
                }
            } else {
                int int32Value4 = readInt32Value();
                String str2 = new String(bArr, this.offset, int32Value4, StandardCharsets.UTF_8);
                this.offset += int32Value4;
                if (str2.indexOf(46) == -1) {
                    return new BigInteger(str2).intValue();
                }
                return TypeUtils.toBigDecimal(str2).intValue();
            }
        }
        int i10 = IOUtils.getInt(bArr, this.offset);
        this.offset += 4;
        return i10;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isBinary() {
        return this.bytes[this.offset] == -111;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public byte[] readBinary() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        if (b != -111) {
            throw notSupportType(b);
        }
        int length = readLength();
        byte[] bArr2 = new byte[length];
        System.arraycopy(this.bytes, this.offset, bArr2, 0, length);
        this.offset += length;
        return bArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer readInt32() {
        int i;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b == -81) {
            this.offset = i3;
            return null;
        }
        if (b >= -16) {
            i = b;
            if (b > 47) {
                if (b >= 48 && b <= 63) {
                    int i4 = ((b - 56) << 8) + (bArr[i3] & 255);
                    i3 = i2 + 2;
                    i = i4;
                } else if (b >= 64 && b <= 71) {
                    int i5 = ((b - 68) << 16) + ((bArr[i3] & 255) << 8) + (bArr[i2 + 2] & 255);
                    i3 = i2 + 3;
                    i = i5;
                } else if (b == 72) {
                    int iReverseBytes = JDKUtils.UNSAFE.getInt(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                    if (!JDKUtils.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    i = iReverseBytes;
                    i3 = i2 + 5;
                } else {
                    this.offset = i3;
                    return Integer.valueOf(readInt32Value0(bArr, b));
                }
            }
        }
        this.offset = i3;
        return Integer.valueOf(i);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public Long readInt64() {
        long jReverseBytes;
        int i;
        long j;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b == -81) {
            this.offset = i3;
            return null;
        }
        if (b < -40 || b > -17) {
            if (b >= -56 && b <= -41) {
                jReverseBytes = ((b + 48) << 8) + (bArr[i3] & 255);
                i = i2 + 2;
            } else if (b >= -64 && b <= -57) {
                jReverseBytes = ((b + 60) << 16) + ((bArr[i3] & 255) << 8) + (bArr[i2 + 2] & 255);
                i = i2 + 3;
            } else if (b == -65) {
                int iReverseBytes = JDKUtils.UNSAFE.getInt(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                if (!JDKUtils.BIG_ENDIAN) {
                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                }
                jReverseBytes = iReverseBytes;
                i = i2 + 5;
            } else if (b == -66) {
                jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i3));
                if (!JDKUtils.BIG_ENDIAN) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                }
                i = i2 + 9;
            } else {
                this.offset = i3;
                return Long.valueOf(readInt64Value0(bArr, b));
            }
            long j2 = jReverseBytes;
            i3 = i;
            j = j2;
        } else {
            j = b + 32;
        }
        this.offset = i3;
        return Long.valueOf(j);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public float readFloatValue() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] == -73) {
            int iReverseBytes = JDKUtils.UNSAFE.getInt(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i) + 1);
            this.offset = i + 5;
            if (!JDKUtils.BIG_ENDIAN) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            return Float.intBitsToFloat(iReverseBytes);
        }
        return readFloat0();
    }

    public final float readFloat0() {
        BigDecimal bigDecimal;
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b != -71) {
            if (b != 72) {
                if (b == 124) {
                    int int32Value = readInt32Value();
                    String str = new String(bArr, this.offset, int32Value, StandardCharsets.UTF_16LE);
                    this.offset += int32Value;
                    if (str.indexOf(46) == -1) {
                        return new BigInteger(str).intValue();
                    }
                    return TypeUtils.toBigDecimal(str).intValue();
                }
                if (b == 121) {
                    int int32Value2 = readInt32Value();
                    String str2 = new String(bArr, this.offset, int32Value2, StandardCharsets.ISO_8859_1);
                    this.offset += int32Value2;
                    if (str2.indexOf(46) == -1) {
                        return new BigInteger(str2).intValue();
                    }
                    return TypeUtils.toBigDecimal(str2).intValue();
                }
                if (b != 122) {
                    switch (b) {
                        case -81:
                            if ((this.context.features & JSONReader.Feature.ErrorOnNullForPrimitives.mask) != 0) {
                                throw new JSONException(info("long value not support input null"));
                            }
                            this.wasNull = true;
                            return 0.0f;
                        case -80:
                        case -78:
                            return 0.0f;
                        case -79:
                        case -77:
                            return 1.0f;
                        case -76:
                            return readInt64Value();
                        case -75:
                            long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
                            this.offset += 8;
                            if (!JDKUtils.BIG_ENDIAN) {
                                jReverseBytes = Long.reverseBytes(jReverseBytes);
                            }
                            return (float) Double.longBitsToDouble(jReverseBytes);
                        case -74:
                            return readInt32Value();
                        default:
                            switch (b) {
                                case -68:
                                    int i3 = (bArr[i + 2] & 255) + (bArr[i2] << 8);
                                    this.offset = i + 3;
                                    return i3;
                                case -67:
                                    this.offset = i + 2;
                                    return bArr[i2];
                                case -66:
                                    long jReverseBytes2 = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
                                    this.offset += 8;
                                    if (!JDKUtils.BIG_ENDIAN) {
                                        jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                                    }
                                    return jReverseBytes2;
                                case -65:
                                    break;
                                default:
                                    if (b >= -16 && b <= 47) {
                                        return b;
                                    }
                                    if (b >= 48 && b <= 63) {
                                        this.offset = i + 2;
                                        return ((b - 56) << 8) + (bArr[i2] & 255);
                                    }
                                    if (b >= 64 && b <= 71) {
                                        int int3 = getInt3(bArr, i2, b);
                                        this.offset += 2;
                                        return int3;
                                    }
                                    if (b >= -40 && b <= -17) {
                                        return b + 32;
                                    }
                                    if (b >= -56 && b <= -41) {
                                        this.offset = i + 2;
                                        return ((b + 48) << 8) + (bArr[i2] & 255);
                                    }
                                    if (b >= -64 && b <= -57) {
                                        int i4 = i + 2;
                                        int i5 = ((b + 60) << 16) + ((bArr[i2] & 255) << 8);
                                        this.offset = i + 3;
                                        return i5 + (bArr[i4] & 255);
                                    }
                                    if (b >= 73 && b <= 120) {
                                        int i6 = b - 73;
                                        String latin1String = getLatin1String(i2, i6);
                                        this.offset += i6;
                                        if (latin1String.indexOf(46) == -1) {
                                            return new BigInteger(latin1String).intValue();
                                        }
                                        return TypeUtils.toBigDecimal(latin1String).intValue();
                                    }
                                    throw notSupportType(b);
                            }
                            break;
                    }
                } else {
                    int int32Value3 = readInt32Value();
                    String str3 = new String(bArr, this.offset, int32Value3, StandardCharsets.UTF_8);
                    this.offset += int32Value3;
                    if (str3.indexOf(46) == -1) {
                        return new BigInteger(str3).intValue();
                    }
                    return TypeUtils.toBigDecimal(str3).intValue();
                }
            }
            int i7 = IOUtils.getInt(bArr, i2);
            this.offset += 4;
            return i7;
        }
        int int32Value4 = readInt32Value();
        BigInteger bigInteger = readBigInteger();
        if (int32Value4 == 0) {
            bigDecimal = new BigDecimal(bigInteger);
        } else {
            bigDecimal = new BigDecimal(bigInteger, int32Value4);
        }
        return bigDecimal.intValue();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public double readDoubleValue() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] == -75) {
            long j = (((long) bArr[i + 8]) & 255) + ((((long) bArr[i + 7]) & 255) << 8) + ((((long) bArr[i + 6]) & 255) << 16) + ((((long) bArr[i + 5]) & 255) << 24) + ((((long) bArr[i + 4]) & 255) << 32) + ((((long) bArr[i + 3]) & 255) << 40) + ((255 & ((long) bArr[i + 2])) << 48) + (((long) bArr[i + 1]) << 56);
            this.offset = i + 9;
            return Double.longBitsToDouble(j);
        }
        return readDoubleValue0();
    }

    public final double readDoubleValue0() {
        BigDecimal bigDecimal;
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b == -74) {
            return readInt32Value();
        }
        if (b == -73) {
            int iReverseBytes = JDKUtils.UNSAFE.getInt(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
            this.offset += 4;
            if (!JDKUtils.BIG_ENDIAN) {
                iReverseBytes = Integer.reverseBytes(iReverseBytes);
            }
            return Float.intBitsToFloat(iReverseBytes);
        }
        if (b != -71) {
            if (b != 72) {
                if (b == 124) {
                    int int32Value = readInt32Value();
                    String str = new String(bArr, this.offset, int32Value, StandardCharsets.UTF_16LE);
                    this.offset += int32Value;
                    if (str.indexOf(46) == -1) {
                        return new BigInteger(str).intValue();
                    }
                    return TypeUtils.toBigDecimal(str).intValue();
                }
                if (b == 121) {
                    int int32Value2 = readInt32Value();
                    String str2 = new String(bArr, this.offset, int32Value2, StandardCharsets.ISO_8859_1);
                    this.offset += int32Value2;
                    if (str2.indexOf(46) == -1) {
                        return new BigInteger(str2).intValue();
                    }
                    return TypeUtils.toBigDecimal(str2).intValue();
                }
                if (b != 122) {
                    switch (b) {
                        case -81:
                            if ((this.context.features & JSONReader.Feature.ErrorOnNullForPrimitives.mask) != 0) {
                                throw new JSONException(info("long value not support input null"));
                            }
                            this.wasNull = true;
                            return 0.0d;
                        case -80:
                        case -78:
                            return 0.0d;
                        case -79:
                        case -77:
                            return 1.0d;
                        case -76:
                            return readInt64Value();
                        default:
                            switch (b) {
                                case -68:
                                    int i3 = (bArr[i + 2] & 255) + (bArr[i2] << 8);
                                    this.offset = i + 3;
                                    return i3;
                                case -67:
                                    this.offset = i + 2;
                                    return bArr[i2];
                                case -66:
                                    long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
                                    this.offset += 8;
                                    if (!JDKUtils.BIG_ENDIAN) {
                                        jReverseBytes = Long.reverseBytes(jReverseBytes);
                                    }
                                    return jReverseBytes;
                                case -65:
                                    break;
                                default:
                                    if (b >= -16 && b <= 47) {
                                        return b;
                                    }
                                    if (b >= 48 && b <= 63) {
                                        this.offset = i + 2;
                                        return ((b - 56) << 8) + (bArr[i2] & 255);
                                    }
                                    if (b >= 64 && b <= 71) {
                                        int int3 = getInt3(bArr, i2, b);
                                        this.offset += 2;
                                        return int3;
                                    }
                                    if (b >= -40 && b <= -17) {
                                        return ((long) (b - (-40))) - 8;
                                    }
                                    if (b >= -56 && b <= -41) {
                                        this.offset = i + 2;
                                        return ((b + 48) << 8) + (bArr[i2] & 255);
                                    }
                                    if (b >= -64 && b <= -57) {
                                        int i4 = i + 2;
                                        int i5 = ((b + 60) << 16) + ((bArr[i2] & 255) << 8);
                                        this.offset = i + 3;
                                        return i5 + (bArr[i4] & 255);
                                    }
                                    if (b >= 73 && b <= 120) {
                                        int i6 = b - 73;
                                        String latin1String = getLatin1String(i2, i6);
                                        this.offset += i6;
                                        if (latin1String.indexOf(46) == -1) {
                                            return new BigInteger(latin1String).intValue();
                                        }
                                        return TypeUtils.toBigDecimal(latin1String).intValue();
                                    }
                                    throw notSupportType(b);
                            }
                            break;
                    }
                } else {
                    int int32Value3 = readInt32Value();
                    String str3 = new String(bArr, this.offset, int32Value3, StandardCharsets.UTF_8);
                    this.offset += int32Value3;
                    if (str3.indexOf(46) == -1) {
                        return new BigInteger(str3).intValue();
                    }
                    return TypeUtils.toBigDecimal(str3).intValue();
                }
            }
            int iReverseBytes2 = JDKUtils.UNSAFE.getInt(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
            this.offset += 4;
            if (!JDKUtils.BIG_ENDIAN) {
                iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
            }
            return iReverseBytes2;
        }
        int int32Value4 = readInt32Value();
        BigInteger bigInteger = readBigInteger();
        if (int32Value4 == 0) {
            bigDecimal = new BigDecimal(bigInteger);
        } else {
            bigDecimal = new BigDecimal(bigInteger, int32Value4);
        }
        return bigDecimal.intValue();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void readNumber0() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public Number readNumber() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b >= -16 && b <= 47) {
            return Integer.valueOf(b);
        }
        if (b >= 48 && b <= 63) {
            this.offset = i + 2;
            return Integer.valueOf(((b - 56) << 8) + (bArr[i2] & 255));
        }
        if (b >= 64 && b <= 71) {
            int int3 = getInt3(bArr, i2, b);
            this.offset += 2;
            return Integer.valueOf(int3);
        }
        if (b >= -40 && b <= -17) {
            return Long.valueOf(((long) (b - (-40))) - 8);
        }
        if (b >= -56 && b <= -41) {
            this.offset = i + 2;
            return Integer.valueOf(((b + 48) << 8) + (bArr[i2] & 255));
        }
        if (b >= -64 && b <= -57) {
            int i3 = i + 2;
            int i4 = ((b + 60) << 16) + ((bArr[i2] & 255) << 8);
            this.offset = i + 3;
            return Integer.valueOf(i4 + (bArr[i3] & 255));
        }
        if (b == -110) {
            throw new JSONException("not support input type : ".concat(readString()));
        }
        if (b == 72) {
            int i5 = IOUtils.getInt(bArr, i2);
            this.offset += 4;
            return Integer.valueOf(i5);
        }
        if (b == 121) {
            int int32Value = readInt32Value();
            String latin1String = getLatin1String(this.offset, int32Value);
            this.offset += int32Value;
            return TypeUtils.toBigDecimal(latin1String);
        }
        if (b != 122) {
            switch (b) {
                case -81:
                    return null;
                case -80:
                case -78:
                    return Double.valueOf(0.0d);
                case -79:
                case -77:
                    return Double.valueOf(1.0d);
                case -76:
                    return Double.valueOf(readInt64Value());
                case -75:
                    long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
                    this.offset += 8;
                    if (!JDKUtils.BIG_ENDIAN) {
                        jReverseBytes = Long.reverseBytes(jReverseBytes);
                    }
                    return Double.valueOf(Double.longBitsToDouble(jReverseBytes));
                case -74:
                    return Float.valueOf(readInt32Value());
                case -73:
                    int i6 = IOUtils.getInt(bArr, i2);
                    this.offset += 4;
                    return Float.valueOf(Float.intBitsToFloat(i6));
                case -72:
                    return BigDecimal.valueOf(readInt64Value());
                case -71:
                    int int32Value2 = readInt32Value();
                    BigInteger bigInteger = readBigInteger();
                    if (int32Value2 == 0) {
                        return new BigDecimal(bigInteger);
                    }
                    return new BigDecimal(bigInteger, int32Value2);
                case -70:
                    return BigInteger.valueOf(readInt64Value());
                case -69:
                    int int32Value3 = readInt32Value();
                    byte[] bArr2 = new byte[int32Value3];
                    System.arraycopy(this.bytes, this.offset, bArr2, 0, int32Value3);
                    this.offset += int32Value3;
                    return new BigInteger(bArr2);
                case -68:
                    int i7 = (bArr[i + 2] & 255) + (bArr[i2] << 8);
                    this.offset = i + 3;
                    return Short.valueOf((short) i7);
                case -67:
                    this.offset = i + 2;
                    return Byte.valueOf(bArr[i2]);
                case -66:
                    long jReverseBytes2 = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
                    this.offset += 8;
                    if (!JDKUtils.BIG_ENDIAN) {
                        jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                    }
                    return Long.valueOf(jReverseBytes2);
                case -65:
                    int i8 = IOUtils.getInt(bArr, i2);
                    this.offset += 4;
                    return Long.valueOf(i8);
                default:
                    if (b >= 73 && b <= 120) {
                        int i9 = b - 73;
                        String latin1String2 = getLatin1String(i2, i9);
                        this.offset += i9;
                        return TypeUtils.toBigDecimal(latin1String2);
                    }
                    throw notSupportType(b);
            }
        }
        int int32Value4 = readInt32Value();
        String str = new String(this.bytes, this.offset, int32Value4, StandardCharsets.UTF_8);
        this.offset += int32Value4;
        return TypeUtils.toBigDecimal(str);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public BigDecimal readBigDecimal() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        if (b != -71) {
            if (b == -72) {
                return BigDecimal.valueOf(readInt64Value());
            }
            return readDecimal0(b);
        }
        int int32Value = readInt32Value();
        int i2 = this.offset;
        byte b2 = bArr[i2];
        if (b2 == -70) {
            this.offset = i2 + 1;
            return BigDecimal.valueOf(readInt64Value(), int32Value);
        }
        if (b2 == 72) {
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(IOUtils.getInt(bArr, i2 + 1), int32Value);
            this.offset += 5;
            return bigDecimalValueOf;
        }
        if (b2 == -66) {
            long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2) + 1);
            if (!JDKUtils.BIG_ENDIAN) {
                jReverseBytes = Long.reverseBytes(jReverseBytes);
            }
            BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(jReverseBytes, int32Value);
            this.offset += 9;
            return bigDecimalValueOf2;
        }
        BigInteger bigInteger = readBigInteger();
        if (int32Value == 0) {
            return new BigDecimal(bigInteger);
        }
        return new BigDecimal(bigInteger, int32Value);
    }

    public final BigDecimal readDecimal0(byte b) {
        if (b != 72) {
            if (b == 124) {
                int int32Value = readInt32Value();
                String str = new String(this.bytes, this.offset, int32Value, StandardCharsets.UTF_16LE);
                this.offset += int32Value;
                return TypeUtils.toBigDecimal(str);
            }
            if (b == 121) {
                int int32Value2 = readInt32Value();
                String str2 = new String(this.bytes, this.offset, int32Value2, StandardCharsets.ISO_8859_1);
                this.offset += int32Value2;
                return TypeUtils.toBigDecimal(str2);
            }
            if (b != 122) {
                switch (b) {
                    case -81:
                        return null;
                    case -80:
                    case -78:
                        return BigDecimal.ZERO;
                    case -79:
                    case -77:
                        return BigDecimal.ONE;
                    case -76:
                        return BigDecimal.valueOf(readInt64Value());
                    case -75:
                        long jReverseBytes = JDKUtils.UNSAFE.getLong(this.bytes, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                        this.offset += 8;
                        if (!JDKUtils.BIG_ENDIAN) {
                            jReverseBytes = Long.reverseBytes(jReverseBytes);
                        }
                        return BigDecimal.valueOf((long) Double.longBitsToDouble(jReverseBytes));
                    case -74:
                        return BigDecimal.valueOf(readInt32Value());
                    case -73:
                        int i = IOUtils.getInt(this.bytes, this.offset);
                        this.offset += 4;
                        return BigDecimal.valueOf((long) Float.intBitsToFloat(i));
                    default:
                        switch (b) {
                            case -69:
                                return new BigDecimal(readBigInteger());
                            case -68:
                                byte[] bArr = this.bytes;
                                int i2 = this.offset;
                                int i3 = (bArr[i2 + 1] & 255) + (bArr[i2] << 8);
                                this.offset = i2 + 2;
                                return BigDecimal.valueOf(i3);
                            case -67:
                                byte[] bArr2 = this.bytes;
                                this.offset = this.offset + 1;
                                return BigDecimal.valueOf(bArr2[r0]);
                            case -66:
                                long jReverseBytes2 = JDKUtils.UNSAFE.getLong(this.bytes, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                                this.offset += 8;
                                if (!JDKUtils.BIG_ENDIAN) {
                                    jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                                }
                                return BigDecimal.valueOf(jReverseBytes2);
                            case -65:
                                break;
                            default:
                                if (b >= -16 && b <= 47) {
                                    return BigDecimal.valueOf(b);
                                }
                                if (b >= 48 && b <= 63) {
                                    byte[] bArr3 = this.bytes;
                                    this.offset = this.offset + 1;
                                    return BigDecimal.valueOf(((b - 56) << 8) + (bArr3[r1] & 255));
                                }
                                if (b >= 64 && b <= 71) {
                                    int int3 = getInt3(this.bytes, this.offset, b);
                                    this.offset += 2;
                                    return BigDecimal.valueOf(int3);
                                }
                                if (b >= -40 && b <= -17) {
                                    return BigDecimal.valueOf(b + 32);
                                }
                                if (b >= -56 && b <= -41) {
                                    byte[] bArr4 = this.bytes;
                                    this.offset = this.offset + 1;
                                    return BigDecimal.valueOf(((b + 48) << 8) + (bArr4[r1] & 255));
                                }
                                if (b >= -64 && b <= -57) {
                                    byte[] bArr5 = this.bytes;
                                    int i4 = this.offset;
                                    int i5 = i4 + 1;
                                    int i6 = ((b + 60) << 16) + ((bArr5[i4] & 255) << 8);
                                    this.offset = i4 + 2;
                                    return BigDecimal.valueOf(i6 + (bArr5[i5] & 255));
                                }
                                if (b >= 73 && b <= 120) {
                                    int i7 = b - 73;
                                    String latin1String = getLatin1String(this.offset, i7);
                                    this.offset += i7;
                                    return TypeUtils.toBigDecimal(latin1String);
                                }
                                throw notSupportType(b);
                        }
                        break;
                }
            } else {
                int int32Value3 = readInt32Value();
                String str3 = new String(this.bytes, this.offset, int32Value3, StandardCharsets.UTF_8);
                this.offset += int32Value3;
                return TypeUtils.toBigDecimal(str3);
            }
        }
        int i8 = IOUtils.getInt(this.bytes, this.offset);
        this.offset += 4;
        return BigDecimal.valueOf(i8);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public BigInteger readBigInteger() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        if (b == -70) {
            return BigInteger.valueOf(readInt64Value());
        }
        if (b == -69) {
            int int32Value = readInt32Value();
            byte[] bArr2 = new byte[int32Value];
            System.arraycopy(this.bytes, this.offset, bArr2, 0, int32Value);
            this.offset += int32Value;
            return new BigInteger(bArr2);
        }
        return readBigInteger0(b);
    }

    public final BigInteger readBigInteger0(byte b) {
        BigDecimal bigDecimal;
        byte[] bArr = this.bytes;
        if (b == -111) {
            int int32Value = readInt32Value();
            byte[] bArr2 = new byte[int32Value];
            System.arraycopy(this.bytes, this.offset, bArr2, 0, int32Value);
            this.offset += int32Value;
            return new BigInteger(bArr2);
        }
        if (b != -71) {
            if (b != 72) {
                if (b == 124) {
                    int int32Value2 = readInt32Value();
                    String str = new String(bArr, this.offset, int32Value2, StandardCharsets.UTF_16LE);
                    this.offset += int32Value2;
                    if (str.indexOf(46) == -1) {
                        return new BigInteger(str);
                    }
                    return TypeUtils.toBigDecimal(str).toBigInteger();
                }
                if (b == 121) {
                    int int32Value3 = readInt32Value();
                    String str2 = new String(bArr, this.offset, int32Value3, StandardCharsets.ISO_8859_1);
                    this.offset += int32Value3;
                    if (str2.indexOf(46) == -1) {
                        return new BigInteger(str2);
                    }
                    return TypeUtils.toBigDecimal(str2).toBigInteger();
                }
                if (b != 122) {
                    switch (b) {
                        case -81:
                            return null;
                        case -80:
                        case -78:
                            return BigInteger.ZERO;
                        case -79:
                        case -77:
                            return BigInteger.ONE;
                        case -76:
                            return BigInteger.valueOf(readInt64Value());
                        case -75:
                            long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                            this.offset += 8;
                            if (!JDKUtils.BIG_ENDIAN) {
                                jReverseBytes = Long.reverseBytes(jReverseBytes);
                            }
                            return BigInteger.valueOf((long) Double.longBitsToDouble(jReverseBytes));
                        case -74:
                            return BigInteger.valueOf(readInt32Value());
                        case -73:
                            int i = IOUtils.getInt(bArr, this.offset);
                            this.offset += 4;
                            return BigInteger.valueOf((long) Float.intBitsToFloat(i));
                        default:
                            switch (b) {
                                case -68:
                                    int i2 = this.offset;
                                    int i3 = (bArr[i2 + 1] & 255) + (bArr[i2] << 8);
                                    this.offset = i2 + 2;
                                    return BigInteger.valueOf(i3);
                                case -67:
                                    this.offset = this.offset + 1;
                                    return BigInteger.valueOf(bArr[r7]);
                                case -66:
                                    long jReverseBytes2 = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) this.offset));
                                    this.offset += 8;
                                    if (!JDKUtils.BIG_ENDIAN) {
                                        jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                                    }
                                    return BigInteger.valueOf(jReverseBytes2);
                                case -65:
                                    break;
                                default:
                                    if (b >= -16 && b <= 47) {
                                        return BigInteger.valueOf(b);
                                    }
                                    if (b >= 48 && b <= 63) {
                                        this.offset = this.offset + 1;
                                        return BigInteger.valueOf(((b - 56) << 8) + (bArr[r1] & 255));
                                    }
                                    if (b >= 64 && b <= 71) {
                                        int int3 = getInt3(bArr, this.offset, b);
                                        this.offset += 2;
                                        return BigInteger.valueOf(int3);
                                    }
                                    if (b >= -40 && b <= -17) {
                                        return BigInteger.valueOf(b + 32);
                                    }
                                    if (b >= -56 && b <= -41) {
                                        this.offset = this.offset + 1;
                                        return BigInteger.valueOf(((b + 48) << 8) + (bArr[r1] & 255));
                                    }
                                    if (b >= -64 && b <= -57) {
                                        int i4 = this.offset;
                                        int i5 = i4 + 1;
                                        int i6 = ((b + 60) << 16) + ((bArr[i4] & 255) << 8);
                                        this.offset = i4 + 2;
                                        return BigInteger.valueOf(i6 + (bArr[i5] & 255));
                                    }
                                    if (b >= 73 && b <= 120) {
                                        int i7 = b - 73;
                                        String latin1String = getLatin1String(this.offset, i7);
                                        this.offset += i7;
                                        return new BigInteger(latin1String);
                                    }
                                    throw notSupportType(b);
                            }
                            break;
                    }
                } else {
                    int int32Value4 = readInt32Value();
                    String str3 = new String(bArr, this.offset, int32Value4, StandardCharsets.UTF_8);
                    this.offset += int32Value4;
                    if (str3.indexOf(46) == -1) {
                        return new BigInteger(str3);
                    }
                    return TypeUtils.toBigDecimal(str3).toBigInteger();
                }
            }
            int i8 = IOUtils.getInt(bArr, this.offset);
            this.offset += 4;
            return BigInteger.valueOf(i8);
        }
        int int32Value5 = readInt32Value();
        BigInteger bigInteger = readBigInteger();
        if (int32Value5 == 0) {
            bigDecimal = new BigDecimal(bigInteger);
        } else {
            bigDecimal = new BigDecimal(bigInteger, int32Value5);
        }
        return bigDecimal.toBigInteger();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public LocalDateTime readLocalDateTime() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        if (b != -88) {
            if (b == -81) {
                this.offset = i + 1;
                return null;
            }
            return readLocalDateTime0(b);
        }
        int i2 = (bArr[i + 1] << 8) + (bArr[i + 2] & 255);
        byte b2 = bArr[i + 3];
        byte b3 = bArr[i + 4];
        byte b4 = bArr[i + 5];
        int i3 = i + 7;
        byte b5 = bArr[i + 6];
        this.offset = i + 8;
        return LocalDateTime.m1927of(i2, b2, b3, b4, b5, bArr[i3], readInt32Value());
    }

    public final LocalDateTime readLocalDateTime0(int i) {
        if (i >= 73 && i <= 120) {
            int stringLength = getStringLength();
            switch (stringLength) {
                case 8:
                    LocalDate localDate8 = readLocalDate8();
                    if (localDate8 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate8, LocalTime.MIN);
                case 9:
                    LocalDate localDate9 = readLocalDate9();
                    if (localDate9 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate9, LocalTime.MIN);
                case 10:
                    LocalDate localDate10 = readLocalDate10();
                    if (localDate10 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate10, LocalTime.MIN);
                case 11:
                    LocalDate localDate11 = readLocalDate11();
                    if (localDate11 == null) {
                        return null;
                    }
                    return LocalDateTime.m1928of(localDate11, LocalTime.MIN);
                case 16:
                    return readLocalDateTime16();
                case 17:
                    return readLocalDateTime17();
                case 18:
                    return readLocalDateTime18();
                case 19:
                    return readLocalDateTime19();
                case 20:
                    return readLocalDateTime20();
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    LocalDateTime localDateTimeX = readLocalDateTimeX(stringLength);
                    if (localDateTimeX != null) {
                        return localDateTimeX;
                    }
                    ZonedDateTime zonedDateTimeX = readZonedDateTimeX(stringLength);
                    if (zonedDateTimeX != null) {
                        return zonedDateTimeX.dateTime;
                    }
                    break;
            }
            throw new JSONException("TODO : " + stringLength + ", " + readString());
        }
        throw notSupportType((byte) i);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public LocalDateTime readLocalDateTime12() {
        LocalDateTime localDateTime12;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 85 || (localDateTime12 = DateUtils.parseLocalDateTime12(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 13;
        return localDateTime12;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime14() {
        LocalDateTime localDateTime14;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 87 || (localDateTime14 = DateUtils.parseLocalDateTime14(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 15;
        return localDateTime14;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime16() {
        LocalDateTime localDateTime16;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 89 || (localDateTime16 = DateUtils.parseLocalDateTime16(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 17;
        return localDateTime16;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime17() {
        LocalDateTime localDateTime17;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 90 || (localDateTime17 = DateUtils.parseLocalDateTime17(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 18;
        return localDateTime17;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final ZonedDateTime readZonedDateTimeX(int i) {
        ZonedDateTime zonedDateTime;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        byte b = bArr[i2];
        this.type = b;
        if (b < 73 || b > 120) {
            throw new JSONException("date only support string input");
        }
        if (i < 19 || (zonedDateTime = DateUtils.parseZonedDateTime(bArr, i2 + 1, i, this.context.zoneId)) == null) {
            throw new JSONException("illegal LocalDateTime string : " + readString());
        }
        this.offset += i + 1;
        return zonedDateTime;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void skipComment() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public ZonedDateTime readZonedDateTime() {
        ZoneId zoneId;
        byte[] bArr = this.bytes;
        int i = this.offset;
        int i2 = i + 1;
        this.offset = i2;
        byte b = bArr[i];
        if (b != -66) {
            switch (b) {
                case -86:
                    byte b2 = bArr[i + 6];
                    this.offset = i + 8;
                    LocalDateTime localDateTimeM1927of = LocalDateTime.m1927of((bArr[i2] << 8) + (bArr[i + 2] & 255), bArr[i + 3], bArr[i + 4], bArr[i + 5], b2, bArr[i + 7], readInt32Value());
                    if (readValueHashCode() == -4800907791268808639L) {
                        zoneId = ZoneId.SHANGHAI_ZONE_ID;
                    } else {
                        String string = getString();
                        ZoneId zoneId2 = this.context.getZoneId();
                        zoneId = zoneId2.f4409id.equals(string) ? zoneId2 : DateUtils.getZoneId(string, ZoneId.SHANGHAI_ZONE_ID);
                    }
                    return ZonedDateTime.ofLocal(localDateTimeM1927of, zoneId);
                case -85:
                    break;
                case -84:
                    long j = IOUtils.getInt(bArr, i2);
                    this.offset += 4;
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(j, 0L), ZoneId.DEFAULT_ZONE_ID);
                case -83:
                    long j2 = IOUtils.getInt(bArr, i2);
                    this.offset += 4;
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(j2 * 60, 0L), ZoneId.DEFAULT_ZONE_ID);
                case -82:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(readInt64Value(), readInt32Value()), ZoneId.DEFAULT_ZONE_ID);
                default:
                    if (b >= 73 && b <= 120) {
                        this.offset = i;
                        return readZonedDateTimeX(b - 73);
                    }
                    throw new UnsupportedOperationException();
            }
        }
        long jReverseBytes = JDKUtils.UNSAFE.getLong(bArr, JDKUtils.ARRAY_BYTE_BASE_OFFSET + ((long) i2));
        this.offset += 8;
        if (!JDKUtils.BIG_ENDIAN) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
        }
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(jReverseBytes), ZoneId.DEFAULT_ZONE_ID);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public UUID readUUID() {
        long j;
        long j2;
        long j3;
        long j4;
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        int i2 = 16;
        if (b == -111) {
            int length = readLength();
            if (length != 16) {
                throw new JSONException("uuid not support " + length);
            }
            Unsafe unsafe = JDKUtils.UNSAFE;
            long j5 = JDKUtils.ARRAY_BYTE_BASE_OFFSET;
            long j6 = unsafe.getLong(bArr, ((long) this.offset) + j5);
            long jReverseBytes = unsafe.getLong(bArr, j5 + ((long) this.offset) + 8);
            this.offset += 16;
            boolean z = JDKUtils.BIG_ENDIAN;
            long jReverseBytes2 = z ? j6 : Long.reverseBytes(j6);
            if (!z) {
                jReverseBytes = Long.reverseBytes(jReverseBytes);
            }
            j = jReverseBytes;
            j2 = jReverseBytes2;
        } else {
            if (b == -81) {
                return null;
            }
            if (b != 105) {
                if (b == 109) {
                    byte b2 = bArr[i + 9];
                    byte b3 = bArr[i + 14];
                    byte b4 = bArr[i + 19];
                    byte b5 = bArr[i + 24];
                    if (b2 != 45 || b3 != 45 || b4 != 45 || b5 != 45) {
                        throw new JSONException("Invalid UUID string:  " + new String(bArr, this.offset, 36, StandardCharsets.ISO_8859_1));
                    }
                    long j7 = 0;
                    for (int i3 = 0; i3 < 8; i3++) {
                        j7 = (j7 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i3] - 48]);
                    }
                    for (int i4 = 9; i4 < 13; i4++) {
                        j7 = ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i4] - 48]) + (j7 << 4);
                    }
                    j2 = j7;
                    for (int i5 = 14; i5 < 18; i5++) {
                        j2 = (j2 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i5] - 48]);
                    }
                    j = 0;
                    for (int i6 = 19; i6 < 23; i6++) {
                        j = ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i6] - 48]) + (j << 4);
                    }
                    for (int i7 = 24; i7 < 36; i7++) {
                        j = (j << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i7] - 48]);
                    }
                    this.offset += 36;
                } else if (b == 121 || b == 122) {
                    int length2 = readLength();
                    if (length2 == 32) {
                        j2 = 0;
                        for (int i8 = 0; i8 < 16; i8++) {
                            j2 = (j2 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i8] - 48]);
                        }
                        j = 0;
                        while (i2 < 32) {
                            j = (j << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i2] - 48]);
                            i2++;
                        }
                        this.offset += 32;
                    } else if (length2 == 36) {
                        int i9 = this.offset;
                        byte b6 = bArr[i9 + 8];
                        byte b7 = bArr[i9 + 13];
                        byte b8 = bArr[i9 + 18];
                        byte b9 = bArr[i9 + 23];
                        if (b6 == 45 && b7 == 45 && b8 == 45 && b9 == 45) {
                            int i10 = 0;
                            long j8 = 0;
                            for (int i11 = 8; i10 < i11; i11 = 8) {
                                j8 = (j8 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i10] - 48]);
                                i10++;
                            }
                            for (int i12 = 9; i12 < 13; i12++) {
                                j8 = (j8 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i12] - 48]);
                            }
                            for (int i13 = 14; i13 < 18; i13++) {
                                j8 = (j8 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i13] - 48]);
                            }
                            long j9 = 0;
                            for (int i14 = 19; i14 < 23; i14++) {
                                j9 = (j9 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i14] - 48]);
                            }
                            for (int i15 = 24; i15 < 36; i15++) {
                                j9 = ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i15] - 48]) + (j9 << 4);
                            }
                            this.offset += 36;
                            j4 = j9;
                            j3 = j8;
                        } else {
                            j3 = 0;
                            j4 = 0;
                        }
                        j2 = j3;
                        j = j4;
                    } else {
                        String str = new String(bArr, this.offset, length2, StandardCharsets.UTF_8);
                        this.offset += length2;
                        throw new JSONException("Invalid UUID string:  " + str);
                    }
                } else {
                    throw notSupportType(b);
                }
            } else {
                j2 = 0;
                for (int i16 = 0; i16 < 16; i16++) {
                    j2 = (j2 << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i16] - 48]);
                }
                j = 0;
                while (i2 < 32) {
                    j = (j << 4) + ((long) JSONFactory.UUID_VALUES[bArr[this.offset + i2] - 48]);
                    i2++;
                }
                this.offset += 32;
            }
        }
        return new UUID(j2, j);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public Boolean readBool() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        if (b == -81) {
            return null;
        }
        if (b == -79) {
            return Boolean.TRUE;
        }
        if (b == -80) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(readBoolValue0(b));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean readBoolValue() {
        this.wasNull = false;
        byte[] bArr = this.bytes;
        int i = this.offset;
        this.offset = i + 1;
        byte b = bArr[i];
        if (b == -79) {
            return true;
        }
        if (b == -80) {
            return false;
        }
        return readBoolValue0(b);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean readBoolValue0(byte b) {
        int i;
        byte b2;
        int length;
        Charset charset;
        String str;
        byte[] bArr = this.bytes;
        if (b == -81) {
            if ((this.context.features & JSONReader.Feature.ErrorOnNullForPrimitives.mask) != 0) {
                throw new JSONException(info("long value not support input null"));
            }
            this.wasNull = true;
            return false;
        }
        if (b != 74) {
            if (b == 0) {
                return false;
            }
            if (b == 1) {
                return true;
            }
            if (b != 77) {
                if (b != 78) {
                    switch (b) {
                        case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                        case 122:
                            break;
                        case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                        case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                        case 125:
                            int length2 = readLength();
                            this.strlen = length2;
                            byte[] bArr2 = new byte[length2];
                            System.arraycopy(bArr, this.offset, bArr2, 0, length2);
                            if (b == 125) {
                                charset = StandardCharsets.UTF_16BE;
                            } else {
                                charset = b == 124 ? StandardCharsets.UTF_16LE : StandardCharsets.UTF_16;
                            }
                            str = new String(bArr2, charset);
                            this.offset += this.strlen;
                            switch (str) {
                                case "0":
                                case "N":
                                case "FALSE":
                                case "false":
                                    return false;
                                case "1":
                                case "Y":
                                case "TRUE":
                                case "true":
                                    return true;
                                default:
                                    throw new JSONException("not support input " + str);
                            }
                        default:
                            throw notSupportType(b);
                    }
                }
                length = readLength();
                this.strlen = length;
                if (length == 1) {
                    int i2 = this.offset;
                    byte b3 = bArr[i2];
                    if (b3 == 89) {
                        this.offset = i2 + 1;
                        return true;
                    }
                    if (b3 == 78) {
                        this.offset = i2 + 1;
                        return true;
                    }
                } else {
                    if (length == 4) {
                        int i3 = this.offset;
                        if (bArr[i3] == 116 && bArr[i3 + 1] == 114 && bArr[i3 + 2] == 117 && bArr[i3 + 3] == 101) {
                            this.offset = i3 + 4;
                            return true;
                        }
                    }
                    if (length == 5) {
                        int i4 = this.offset;
                        byte b4 = bArr[i4];
                        if (b4 == 102 && bArr[i4 + 1] == 97 && bArr[i4 + 2] == 108 && bArr[i4 + 3] == 115 && bArr[i4 + 4] == 101) {
                            this.offset = i4 + 5;
                            return false;
                        }
                        if (b4 == 70 && bArr[i4 + 1] == 65 && bArr[i4 + 2] == 76 && bArr[i4 + 3] == 83 && bArr[i4 + 4] == 69) {
                            this.offset = i4 + 5;
                            return false;
                        }
                    }
                }
                String str2 = new String(bArr, this.offset, length, StandardCharsets.ISO_8859_1);
                this.offset += this.strlen;
                throw new JSONException("not support input " + str2);
            }
            i = this.offset;
            b2 = bArr[i];
            if (b2 != 102 && bArr[i + 1] == 97 && bArr[i + 2] == 108 && bArr[i + 3] == 115 && bArr[i + 4] == 101) {
                this.offset = i + 5;
                return false;
            }
            if (b2 == 70 && bArr[i + 1] == 65 && bArr[i + 2] == 76 && bArr[i + 3] == 83 && bArr[i + 4] == 69) {
                this.offset = i + 5;
                return false;
            }
            length = readLength();
            this.strlen = length;
            if (length == 1) {
            }
            String str22 = new String(bArr, this.offset, length, StandardCharsets.ISO_8859_1);
            this.offset += this.strlen;
            throw new JSONException("not support input " + str22);
        }
        int i5 = this.offset;
        byte b5 = bArr[i5];
        if (b5 == 49 || b5 == 89) {
            this.offset = i5 + 1;
            return true;
        }
        if (b5 == 48 || b5 == 78) {
            this.offset = i5 + 1;
            return false;
        }
        int i6 = this.offset;
        byte b6 = bArr[i6];
        if (b6 == 116 && bArr[i6 + 1] == 114 && bArr[i6 + 2] == 117 && bArr[i6 + 3] == 101) {
            this.offset = i6 + 4;
            return true;
        }
        if (b6 == 84 && bArr[i6 + 1] == 82 && bArr[i6 + 2] == 85 && bArr[i6 + 3] == 69) {
            this.offset = i6 + 4;
            return true;
        }
        i = this.offset;
        b2 = bArr[i];
        if (b2 != 102) {
        }
        if (b2 == 70) {
            this.offset = i + 5;
            return false;
        }
        length = readLength();
        this.strlen = length;
        if (length == 1) {
        }
        String str222 = new String(bArr, this.offset, length, StandardCharsets.ISO_8859_1);
        this.offset += this.strlen;
        throw new JSONException("not support input " + str222);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfMatch(byte b) {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != b) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfMatchTypedAny() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != -110) {
            return false;
        }
        this.offset = i + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final int getStringLength() {
        byte b = this.bytes[this.offset];
        this.type = b;
        if (b < 73 || b >= 120) {
            throw new UnsupportedOperationException(JSONB.typeName(this.type));
        }
        return b - 73;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public LocalDate readLocalDate8() {
        LocalDate localDate8;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 81 || (localDate8 = DateUtils.parseLocalDate8(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 9;
        return localDate8;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public LocalDate readLocalDate9() {
        LocalDate localDate9;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 82 || (localDate9 = DateUtils.parseLocalDate9(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 10;
        return localDate9;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate10() {
        LocalDate localDate10;
        byte b = this.strtype;
        if ((b == 121 || b == 122) && this.strlen == 10) {
            localDate10 = DateUtils.parseLocalDate10(this.bytes, this.offset);
        } else {
            byte[] bArr = this.bytes;
            int i = this.offset;
            if (bArr[i] != 83 || (localDate10 = DateUtils.parseLocalDate10(bArr, i + 1)) == null) {
                throw new JSONException("date only support string input");
            }
        }
        this.offset += 11;
        return localDate10;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate11() {
        LocalDate localDate11;
        byte b = this.strtype;
        if ((b == 121 || b == 122) && this.strlen == 11) {
            localDate11 = DateUtils.parseLocalDate11(this.bytes, this.offset);
        } else {
            byte[] bArr = this.bytes;
            int i = this.offset;
            if (bArr[i] != 84 || (localDate11 = DateUtils.parseLocalDate11(bArr, i + 1)) == null) {
                throw new JSONException("date only support string input");
            }
        }
        this.offset += 12;
        return localDate11;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime18() {
        LocalDateTime localDateTime18;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 91 || (localDateTime18 = DateUtils.parseLocalDateTime18(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 19;
        return localDateTime18;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime20() {
        LocalDateTime localDateTime20;
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 93 || (localDateTime20 = DateUtils.parseLocalDateTime20(bArr, i + 1)) == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 21;
        return localDateTime20;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long readMillis19() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        if (bArr[i] != 92) {
            throw new JSONException("date only support string input");
        }
        long millis19 = DateUtils.parseMillis19(bArr, i + 1, this.context.zoneId);
        this.offset += 20;
        return millis19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime19() {
        byte[] bArr = this.bytes;
        int i = this.offset;
        byte b = bArr[i];
        this.type = b;
        if (b != 92) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime19 = DateUtils.parseLocalDateTime19(bArr, i + 1);
        if (localDateTime19 == null) {
            throw new JSONException("date only support string input");
        }
        this.offset += 20;
        return localDateTime19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTimeX(int i) {
        LocalDateTime localDateTimeX;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        byte b = bArr[i2];
        this.type = b;
        if (b < 73 || b > 120) {
            throw new JSONException("date only support string input");
        }
        if (i < 21 || i > 29 || (localDateTimeX = DateUtils.parseLocalDateTimeX(bArr, i2 + 1, i)) == null) {
            throw new JSONException("illegal LocalDateTime string : " + readString());
        }
        this.offset += i + 1;
        return localDateTimeX;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long readFieldNameHashCodeUnquote() {
        return readFieldNameHashCode();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfMatchIdent(char c, char c2, char c3, char c4, char c5) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public JSONReader.SavePoint mark() {
        return new JSONReader.SavePoint(this.offset, this.type);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void reset(JSONReader.SavePoint savePoint) {
        this.offset = savePoint.offset;
        this.type = (byte) savePoint.current;
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        byte[] bArr = this.valueBytes;
        if (bArr != null && bArr.length < 1048576) {
            JSONFactory.BYTES_UPDATER.lazySet(this.cacheItem, bArr);
        }
        char[] cArr = this.charBuf;
        if (cArr == null || cArr.length >= 1048576) {
            return;
        }
        JSONFactory.CHARS_UPDATER.lazySet(this.cacheItem, cArr);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isEnd() {
        return this.offset >= this.end;
    }
}
