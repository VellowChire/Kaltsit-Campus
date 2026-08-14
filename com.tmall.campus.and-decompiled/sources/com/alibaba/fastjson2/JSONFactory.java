package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplList;
import com.alibaba.fastjson2.reader.ObjectReaderImplMap;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.util.NameCacheEntry;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONFactory {
    public static final ObjectReader<JSONArray> ARRAY_READER;
    public static final AtomicReferenceFieldUpdater<CacheItem, byte[]> BYTES_UPDATER;
    public static final CacheItem[] CACHE_ITEMS;
    public static final AtomicReferenceFieldUpdater<CacheItem, char[]> CHARS_UPDATER;
    public static Class JSON_ARRAY_CLASS_1x;
    public static Function JSON_OBJECT_1x_BUILDER;
    public static Function JSON_OBJECT_1x_INNER_MAP;
    public static Class JSON_OBJECT_CLASS_1x;
    public static volatile boolean JSON_REFLECT_1x_ERROR;
    public static final ObjectReader<JSONObject> OBJECT_READER;
    public static final char[] UUID_LOOKUP;
    public static final byte[] UUID_VALUES;
    public static Supplier<List> defaultArraySupplier;
    public static final ObjectReaderProvider defaultObjectReaderProvider;
    public static Supplier<Map> defaultObjectSupplier;
    public static final ObjectWriterProvider defaultObjectWriterProvider;
    public static long defaultReaderFeatures;
    public static String defaultReaderFormat;
    public static ZoneId defaultReaderZoneId;
    public static long defaultWriterFeatures;
    public static String defaultWriterFormat;
    public static ZoneId defaultWriterZoneId;
    public static final NameCacheEntry[] NAME_CACHE = new NameCacheEntry[8192];
    public static final NameCacheEntry2[] NAME_CACHE2 = new NameCacheEntry2[8192];
    public static final BigDecimal LOW = BigDecimal.valueOf(-9007199254740991L);
    public static final BigDecimal HIGH = BigDecimal.valueOf(9007199254740991L);
    public static final BigInteger LOW_BIGINT = BigInteger.valueOf(-9007199254740991L);
    public static final BigInteger HIGH_BIGINT = BigInteger.valueOf(9007199254740991L);

    /* JADX INFO: renamed from: CA */
    public static final char[] f4402CA = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};
    public static final int[] DIGITS2 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 10, 11, 12, 13, 14, 15};
    public static final float[] FLOAT_10_POW = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
    public static final double[] DOUBLE_10_POW = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
    public static final Double DOUBLE_ZERO = Double.valueOf(0.0d);

    public static final class CacheItem {
        public volatile byte[] bytes;
        public volatile char[] chars;
    }

    static {
        CacheItem[] cacheItemArr = new CacheItem[16];
        for (int i = 0; i < 16; i++) {
            cacheItemArr[i] = new CacheItem();
        }
        CACHE_ITEMS = cacheItemArr;
        CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(CacheItem.class, char[].class, "chars");
        BYTES_UPDATER = AtomicReferenceFieldUpdater.newUpdater(CacheItem.class, byte[].class, "bytes");
        defaultObjectWriterProvider = new ObjectWriterProvider();
        defaultObjectReaderProvider = new ObjectReaderProvider();
        ARRAY_READER = ObjectReaderImplList.JSON_ARRAY_READER;
        OBJECT_READER = ObjectReaderImplMap.INSTANCE_OBJECT;
        UUID_LOOKUP = new char[256];
        UUID_VALUES = new byte[55];
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = (i2 >> 4) & 15;
            int i4 = i2 & 15;
            UUID_LOOKUP[i2] = (char) (((i3 < 10 ? i3 + 48 : i3 + 87) << 8) + (i4 < 10 ? i4 + 48 : i4 + 87));
        }
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            int i5 = c - '0';
            UUID_VALUES[i5] = (byte) i5;
        }
        for (char c2 = 'a'; c2 <= 'f'; c2 = (char) (c2 + 1)) {
            UUID_VALUES[c2 - '0'] = (byte) (c2 - 'W');
        }
        for (char c3 = 'A'; c3 <= 'F'; c3 = (char) (c3 + 1)) {
            UUID_VALUES[c3 - '0'] = (byte) (c3 - '7');
        }
    }

    public static final class NameCacheEntry2 {
        public final String name;
        public final long value0;
        public final long value1;

        public NameCacheEntry2(String str, long j, long j2) {
            this.name = str;
            this.value0 = j;
            this.value1 = j2;
        }
    }

    public static JSONWriter.Context createWriteContext() {
        return new JSONWriter.Context(defaultObjectWriterProvider);
    }

    public static JSONWriter.Context createWriteContext(JSONWriter.Feature... featureArr) {
        return new JSONWriter.Context(defaultObjectWriterProvider, featureArr);
    }

    public static JSONReader.Context createReadContext() {
        return new JSONReader.Context(defaultObjectReaderProvider);
    }

    public static JSONReader.Context createReadContext(long j) {
        return new JSONReader.Context(defaultObjectReaderProvider, j);
    }

    public static JSONReader.Context createReadContext(JSONReader.Feature... featureArr) {
        return new JSONReader.Context(defaultObjectReaderProvider, featureArr);
    }

    public static JSONReader.Context createReadContext(ObjectReaderProvider objectReaderProvider, JSONReader.Feature... featureArr) {
        if (objectReaderProvider == null) {
            objectReaderProvider = defaultObjectReaderProvider;
        }
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider);
        context.config(featureArr);
        return context;
    }

    public static ObjectReaderProvider getDefaultObjectReaderProvider() {
        return defaultObjectReaderProvider;
    }

    public static Class getClassJSONObject1x() {
        if (JSON_OBJECT_CLASS_1x == null && !JSON_REFLECT_1x_ERROR) {
            try {
                JSON_OBJECT_CLASS_1x = com.alibaba.fastjson.JSONObject.class;
            } catch (Throwable unused) {
                JSON_REFLECT_1x_ERROR = true;
            }
        }
        return JSON_OBJECT_CLASS_1x;
    }

    public static Class getClassJSONArray1x() {
        if (JSON_ARRAY_CLASS_1x == null && !JSON_REFLECT_1x_ERROR) {
            try {
                JSON_ARRAY_CLASS_1x = com.alibaba.fastjson.JSONArray.class;
            } catch (Throwable unused) {
                JSON_REFLECT_1x_ERROR = true;
            }
        }
        return JSON_ARRAY_CLASS_1x;
    }

    public static Function getBuilderJSONObject1x() {
        if (JSON_OBJECT_1x_BUILDER == null && !JSON_REFLECT_1x_ERROR && getClassJSONObject1x() != null) {
            JSON_OBJECT_1x_BUILDER = new FJ1OjbectBuilder();
        }
        return JSON_OBJECT_1x_BUILDER;
    }

    public static Function getInnerMap() {
        if (JSON_OBJECT_1x_INNER_MAP == null && !JSON_REFLECT_1x_ERROR && getClassJSONObject1x() != null) {
            JSON_OBJECT_1x_INNER_MAP = new FJ1ObjectInnerSupplier();
        }
        return JSON_OBJECT_1x_INNER_MAP;
    }

    public static Map createJSONObject1(Map map) {
        return new com.alibaba.fastjson.JSONObject((Map<String, Object>) map);
    }

    public static final class FJ1ObjectInnerSupplier implements Function {
        public FJ1ObjectInnerSupplier() {
        }

        @Override // com.alibaba.fastjson2.function.Function
        public Object apply(Object obj) {
            return ((com.alibaba.fastjson.JSONObject) obj).getInnerMap();
        }
    }

    public static final class FJ1OjbectBuilder implements Function {
        public FJ1OjbectBuilder() {
        }

        @Override // com.alibaba.fastjson2.function.Function
        public Object apply(Object obj) {
            return new com.alibaba.fastjson.JSONObject((Map<String, Object>) obj);
        }
    }
}
