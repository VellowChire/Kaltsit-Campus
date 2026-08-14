package com.alibaba.fastjson2.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ali.user.mobile.app.constant.UTConstant;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplEnum;
import com.alibaba.fastjson2.reader.ObjectReaderImplEnum2X4;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterPrimitiveImpl;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.taobao.android.weex_framework.util.AtomString;
import com.varbto.utils.api.UtilConst;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.p1590io.encoding.Base64;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class TypeUtils {
    public static final double[] BIG_10_POW;
    public static final BigInteger[] BIG_TEN_POWERS_TABLE_0;
    public static volatile BigInteger[] BIG_TEN_POWERS_TABLE_1;
    public static final Cache CACHE;
    public static final AtomicReferenceFieldUpdater<Cache, char[]> CHARS_UPDATER;
    public static final Class CLASS_SINGLE_LIST;
    public static final Class CLASS_SINGLE_SET;
    public static final Class CLASS_UNMODIFIABLE_LIST;
    public static final ParameterizedType PARAM_TYPE_LIST_STR;
    public static final float[] SINGLE_SMALL_10_POW;
    public static final double[] SMALL_10_POW;
    public static final double[] TINY_10_POW;

    public static class Cache {
        public volatile char[] chars;
    }

    static {
        Boolean bool = Boolean.TRUE;
        CLASS_SINGLE_SET = Collections.singleton(bool).getClass();
        CLASS_SINGLE_LIST = Collections.singletonList(bool).getClass();
        CLASS_UNMODIFIABLE_LIST = Collections.unmodifiableList(Collections.emptyList()).getClass();
        PARAM_TYPE_LIST_STR = new ParameterizedTypeImpl(List.class, String.class);
        SMALL_10_POW = new double[]{1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
        SINGLE_SMALL_10_POW = new float[]{1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
        BIG_10_POW = new double[]{1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};
        TINY_10_POW = new double[]{1.0E-16d, 1.0E-32d, 1.0E-64d, 1.0E-128d, 1.0E-256d};
        CACHE = new Cache();
        CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Cache.class, char[].class, "chars");
        BigInteger[] bigIntegerArr = new BigInteger[19];
        bigIntegerArr[0] = BigInteger.ONE;
        bigIntegerArr[1] = BigInteger.TEN;
        long j = 10;
        for (int i = 2; i < 19; i++) {
            j *= 10;
            bigIntegerArr[i] = BigInteger.valueOf(j);
        }
        BIG_TEN_POWERS_TABLE_0 = bigIntegerArr;
    }

    public static <T> T newProxyInstance(Class<T> cls, JSONObject jSONObject) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, jSONObject);
    }

    public static final class Mapping {
        public static final Map<Class, String> NAME_MAPPINGS;
        public static final Map<String, Class> TYPE_MAPPINGS;

        static {
            IdentityHashMap identityHashMap = new IdentityHashMap(192);
            NAME_MAPPINGS = identityHashMap;
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(256);
            TYPE_MAPPINGS = concurrentHashMap;
            identityHashMap.put(Byte.TYPE, UtilConst.CRASH_CAT_B);
            identityHashMap.put(Short.TYPE, "S");
            identityHashMap.put(Integer.TYPE, "I");
            identityHashMap.put(Long.TYPE, "J");
            identityHashMap.put(Float.TYPE, UTConstant.Args.UT_SUCCESS_F);
            identityHashMap.put(Double.TYPE, "D");
            identityHashMap.put(Character.TYPE, UtilConst.CRASH_CAT_C);
            identityHashMap.put(Boolean.TYPE, "Z");
            identityHashMap.put(Object[].class, "[O");
            identityHashMap.put(Object[][].class, "[[O");
            identityHashMap.put(byte[].class, "[B");
            identityHashMap.put(byte[][].class, "[[B");
            identityHashMap.put(short[].class, "[S");
            identityHashMap.put(short[][].class, "[[S");
            identityHashMap.put(int[].class, "[I");
            identityHashMap.put(int[][].class, "[[I");
            identityHashMap.put(long[].class, "[J");
            identityHashMap.put(long[][].class, "[[J");
            identityHashMap.put(float[].class, "[F");
            identityHashMap.put(float[][].class, "[[F");
            identityHashMap.put(double[].class, "[D");
            identityHashMap.put(double[][].class, "[[D");
            identityHashMap.put(char[].class, "[C");
            identityHashMap.put(char[][].class, "[[C");
            identityHashMap.put(boolean[].class, "[Z");
            identityHashMap.put(boolean[][].class, "[[Z");
            identityHashMap.put(Byte[].class, "[Byte");
            identityHashMap.put(Byte[][].class, "[[Byte");
            identityHashMap.put(Short[].class, "[Short");
            identityHashMap.put(Short[][].class, "[[Short");
            identityHashMap.put(Integer[].class, "[Integer");
            identityHashMap.put(Integer[][].class, "[[Integer");
            identityHashMap.put(Long[].class, "[Long");
            identityHashMap.put(Long[][].class, "[[Long");
            identityHashMap.put(Float[].class, "[Float");
            identityHashMap.put(Float[][].class, "[[Float");
            identityHashMap.put(Double[].class, "[Double");
            identityHashMap.put(Double[][].class, "[[Double");
            identityHashMap.put(Character[].class, "[Character");
            identityHashMap.put(Character[][].class, "[[Character");
            identityHashMap.put(Boolean[].class, "[Boolean");
            identityHashMap.put(Boolean[][].class, "[[Boolean");
            identityHashMap.put(String[].class, "[String");
            identityHashMap.put(String[][].class, "[[String");
            identityHashMap.put(BigDecimal[].class, "[BigDecimal");
            identityHashMap.put(BigDecimal[][].class, "[[BigDecimal");
            identityHashMap.put(BigInteger[].class, "[BigInteger");
            identityHashMap.put(BigInteger[][].class, "[[BigInteger");
            identityHashMap.put(UUID[].class, "[UUID");
            identityHashMap.put(UUID[][].class, "[[UUID");
            identityHashMap.put(Object.class, AtomString.ATOM_Object);
            identityHashMap.put(HashMap.class, "M");
            concurrentHashMap.put("HashMap", HashMap.class);
            concurrentHashMap.put("java.util.HashMap", HashMap.class);
            identityHashMap.put(LinkedHashMap.class, "LM");
            concurrentHashMap.put("LinkedHashMap", LinkedHashMap.class);
            concurrentHashMap.put("java.util.LinkedHashMap", LinkedHashMap.class);
            identityHashMap.put(TreeMap.class, "TM");
            concurrentHashMap.put("TreeMap", TreeMap.class);
            identityHashMap.put(ArrayList.class, "A");
            concurrentHashMap.put("ArrayList", ArrayList.class);
            concurrentHashMap.put("java.util.ArrayList", ArrayList.class);
            identityHashMap.put(LinkedList.class, "LA");
            concurrentHashMap.put("LA", LinkedList.class);
            concurrentHashMap.put("LinkedList", LinkedList.class);
            concurrentHashMap.put("java.util.LinkedList", LinkedList.class);
            concurrentHashMap.put("java.util.concurrent.ConcurrentLinkedQueue", ConcurrentLinkedQueue.class);
            identityHashMap.put(HashSet.class, "HashSet");
            identityHashMap.put(TreeSet.class, "TreeSet");
            identityHashMap.put(LinkedHashSet.class, "LinkedHashSet");
            identityHashMap.put(ConcurrentHashMap.class, "ConcurrentHashMap");
            identityHashMap.put(ConcurrentLinkedQueue.class, "ConcurrentLinkedQueue");
            identityHashMap.put(JSONObject.class, "JSONObject");
            identityHashMap.put(JSONArray.class, "JSONArray");
            identityHashMap.put(Currency.class, "Currency");
            identityHashMap.put(TimeUnit.class, "TimeUnit");
            Class[] clsArr = {Object.class, Cloneable.class, AutoCloseable.class, Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, LinkedList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, Currency.class, SimpleDateFormat.class, JSONObject.class, JSONArray.class, ConcurrentSkipListMap.class, ConcurrentSkipListSet.class};
            for (int i = 0; i < 68; i++) {
                Class cls = clsArr[i];
                String simpleName = cls.getSimpleName();
                Map<String, Class> map = TYPE_MAPPINGS;
                map.put(simpleName, cls);
                map.put(cls.getName(), cls);
                NAME_MAPPINGS.put(cls, simpleName);
            }
            Map<String, Class> map2 = TYPE_MAPPINGS;
            map2.put("JO10", JSONObject1O.class);
            map2.put("[O", Object[].class);
            map2.put("[Ljava.lang.Object;", Object[].class);
            map2.put("[java.lang.Object", Object[].class);
            map2.put("[Object", Object[].class);
            map2.put("StackTraceElement", StackTraceElement.class);
            map2.put("[StackTraceElement", StackTraceElement[].class);
            map2.put("java.util.Collections$UnmodifiableMap", Collections.unmodifiableMap(Collections.EMPTY_MAP).getClass());
            map2.put("java.util.Collections$UnmodifiableCollection", Collections.unmodifiableCollection(Collections.EMPTY_LIST).getClass());
            Class classJSONObject1x = JSONFactory.getClassJSONObject1x();
            if (classJSONObject1x != null) {
                map2.put("JO1", classJSONObject1x);
                map2.put(classJSONObject1x.getName(), classJSONObject1x);
            }
            Class classJSONArray1x = JSONFactory.getClassJSONArray1x();
            if (classJSONArray1x != null) {
                map2.put("JA1", classJSONArray1x);
                map2.put(classJSONArray1x.getName(), classJSONArray1x);
            }
            Map<Class, String> map3 = NAME_MAPPINGS;
            map3.put(new HashMap().keySet().getClass(), AtomString.ATOM_Set);
            map3.put(new LinkedHashMap().keySet().getClass(), AtomString.ATOM_Set);
            map3.put(new TreeMap().keySet().getClass(), AtomString.ATOM_Set);
            map3.put(new ConcurrentHashMap().keySet().getClass(), AtomString.ATOM_Set);
            map3.put(new ConcurrentSkipListMap().keySet().getClass(), AtomString.ATOM_Set);
            map2.put(AtomString.ATOM_Set, HashSet.class);
            map3.put(new HashMap().values().getClass(), "List");
            map3.put(new LinkedHashMap().values().getClass(), "List");
            map3.put(new TreeMap().values().getClass(), "List");
            map3.put(new ConcurrentHashMap().values().getClass(), "List");
            map3.put(new ConcurrentSkipListMap().values().getClass(), "List");
            map2.put("List", ArrayList.class);
            map2.put("java.util.ImmutableCollections$Map1", HashMap.class);
            map2.put("java.util.ImmutableCollections$MapN", LinkedHashMap.class);
            map2.put("java.util.ImmutableCollections$Set12", LinkedHashSet.class);
            map2.put("java.util.ImmutableCollections$SetN", LinkedHashSet.class);
            map2.put("java.util.ImmutableCollections$List12", ArrayList.class);
            map2.put("java.util.ImmutableCollections$ListN", ArrayList.class);
            map2.put("java.util.ImmutableCollections$SubList", ArrayList.class);
            for (Map.Entry<Class, String> entry : map3.entrySet()) {
                String value = entry.getValue();
                Map<String, Class> map4 = TYPE_MAPPINGS;
                if (map4.get(value) == null) {
                    map4.put(value, entry.getKey());
                }
            }
        }
    }

    public static Type intern(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return type;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        return (rawType == List.class && actualTypeArguments.length == 1 && actualTypeArguments[0] == String.class) ? PARAM_TYPE_LIST_STR : type;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: StringIndexOutOfBoundsException -> 0x010b, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050 A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3 A[PHI: r9 r14
  0x00f3: PHI (r9v4 int) = (r9v3 int), (r9v9 int), (r9v3 int) binds: [B:56:0x009d, B:85:0x00f2, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v4 int) binds: [B:56:0x009d, B:85:0x00f2, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5 A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe A[Catch: StringIndexOutOfBoundsException -> 0x010b, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010b, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fe, B:55:0x009b, B:10:0x001b, B:94:0x0103, B:95:0x010a), top: B:99:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double parseDouble(byte[] bArr, int i, int i2) throws NumberFormatException {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        boolean z4;
        byte b;
        int i8;
        int i9;
        int i10;
        char c;
        int i11 = i + i2;
        if (i2 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b2 = bArr[i];
        if (b2 == 43) {
            z = false;
        } else {
            if (b2 != 45) {
                i3 = i;
                z = false;
                z2 = false;
                char[] cArr = new char[i2];
                i4 = 0;
                z3 = false;
                i5 = 0;
                while (i3 < i11) {
                    byte b3 = bArr[i3];
                    if (b3 != 48) {
                        if (b3 != 46) {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i12 = i3 - i;
                        if (z2) {
                            i12--;
                        }
                        i5 = i12;
                        z3 = true;
                    } else {
                        i4++;
                    }
                    i3++;
                }
                int i13 = 0;
                i6 = 0;
                while (i3 < i11) {
                    byte b4 = bArr[i3];
                    if (b4 >= 49 && b4 <= 57) {
                        cArr[i13] = (char) b4;
                        i13++;
                        c = '.';
                        i6 = 0;
                    } else if (b4 != 48) {
                        c = '.';
                        if (b4 != 46) {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i14 = i3 - i;
                        if (z2) {
                            i14--;
                        }
                        i5 = i14;
                        z3 = true;
                    } else {
                        cArr[i13] = (char) b4;
                        i6++;
                        i13++;
                        c = '.';
                    }
                    i3++;
                }
                i7 = i13 - i6;
                z4 = i7 != 0;
                if (z4 || i4 != 0) {
                    int i15 = !z3 ? i5 - i4 : i7 + i6;
                    if (i3 >= i11 && ((b = bArr[i3]) == 101 || b == 69)) {
                        int i16 = i3 + 1;
                        byte b5 = bArr[i16];
                        if (b5 == 43) {
                            i8 = 1;
                        } else if (b5 != 45) {
                            i9 = 1;
                            i10 = i16;
                            int i17 = 0;
                            boolean z5 = false;
                            while (i10 < i11) {
                                if (i17 >= 214748364) {
                                    z5 = true;
                                }
                                int i18 = i10 + 1;
                                int i19 = bArr[i10];
                                if (i19 < 48 || i19 > 57) {
                                    break;
                                }
                                i17 = (i17 * 10) + (i19 - 48);
                                i10 = i18;
                            }
                            int i20 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                            i15 = (!z5 || i17 > i20) ? i9 * i20 : i15 + (i9 * i17);
                            if (i10 != i16) {
                                i3 = i10;
                                if (i3 < i11) {
                                }
                                if (z4) {
                                }
                            }
                        } else {
                            i8 = -1;
                        }
                        int i21 = i3 + 2;
                        i9 = i8;
                        i16 = i21;
                        i10 = i16;
                        int i172 = 0;
                        boolean z52 = false;
                        while (i10 < i11) {
                        }
                        int i202 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                        if (z52) {
                            if (i10 != i16) {
                            }
                        }
                    } else if (i3 < i11 || i3 == i11 - 1) {
                        if (z4) {
                            return 0.0d;
                        }
                        return doubleValue(z, i15, cArr, i7);
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i, i2) + "\"");
            }
            z = true;
        }
        i3 = i + 1;
        z2 = true;
        char[] cArr2 = new char[i2];
        i4 = 0;
        z3 = false;
        i5 = 0;
        while (i3 < i11) {
        }
        int i132 = 0;
        i6 = 0;
        while (i3 < i11) {
        }
        i7 = i132 - i6;
        if (i7 != 0) {
        }
        if (z4) {
            if (!z3) {
            }
            if (i3 >= i11) {
                if (i3 < i11) {
                }
                if (z4) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i, i2) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: StringIndexOutOfBoundsException -> 0x0109, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050 A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097 A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099 A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1 A[PHI: r9 r14
  0x00f1: PHI (r9v4 int) = (r9v3 int), (r9v9 int), (r9v3 int) binds: [B:56:0x009b, B:85:0x00f0, B:60:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v4 int) binds: [B:56:0x009b, B:85:0x00f0, B:60:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3 A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc A[Catch: StringIndexOutOfBoundsException -> 0x0109, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0109, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fc, B:55:0x0099, B:10:0x001b, B:94:0x0101, B:95:0x0108), top: B:99:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double parseDouble(char[] cArr, int i, int i2) throws NumberFormatException {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        boolean z4;
        char c;
        int i8;
        int i9;
        int i10;
        char c2;
        int i11 = i + i2;
        if (i2 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c3 = cArr[i];
        if (c3 == '+') {
            z = false;
        } else {
            if (c3 != '-') {
                i3 = i;
                z = false;
                z2 = false;
                char[] cArr2 = new char[i2];
                i4 = 0;
                z3 = false;
                i5 = 0;
                while (i3 < i11) {
                    char c4 = cArr[i3];
                    if (c4 != '0') {
                        if (c4 != '.') {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i12 = i3 - i;
                        if (z2) {
                            i12--;
                        }
                        i5 = i12;
                        z3 = true;
                    } else {
                        i4++;
                    }
                    i3++;
                }
                int i13 = 0;
                i6 = 0;
                while (i3 < i11) {
                    char c5 = cArr[i3];
                    if (c5 >= '1' && c5 <= '9') {
                        cArr2[i13] = c5;
                        i13++;
                        c2 = '.';
                        i6 = 0;
                    } else if (c5 != '0') {
                        c2 = '.';
                        if (c5 != '.') {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i14 = i3 - i;
                        if (z2) {
                            i14--;
                        }
                        i5 = i14;
                        z3 = true;
                    } else {
                        cArr2[i13] = c5;
                        i6++;
                        i13++;
                        c2 = '.';
                    }
                    i3++;
                }
                i7 = i13 - i6;
                z4 = i7 != 0;
                if (z4 || i4 != 0) {
                    int i15 = !z3 ? i5 - i4 : i7 + i6;
                    if (i3 >= i11 && ((c = cArr[i3]) == 'e' || c == 'E')) {
                        int i16 = i3 + 1;
                        char c6 = cArr[i16];
                        if (c6 == '+') {
                            i8 = 1;
                        } else if (c6 != '-') {
                            i9 = 1;
                            i10 = i16;
                            int i17 = 0;
                            boolean z5 = false;
                            while (i10 < i11) {
                                if (i17 >= 214748364) {
                                    z5 = true;
                                }
                                int i18 = i10 + 1;
                                char c7 = cArr[i10];
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                i17 = (i17 * 10) + (c7 - '0');
                                i10 = i18;
                            }
                            int i19 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                            i15 = (!z5 || i17 > i19) ? i9 * i19 : i15 + (i9 * i17);
                            if (i10 != i16) {
                                i3 = i10;
                                if (i3 < i11) {
                                }
                                if (z4) {
                                }
                            }
                        } else {
                            i8 = -1;
                        }
                        int i20 = i3 + 2;
                        i9 = i8;
                        i16 = i20;
                        i10 = i16;
                        int i172 = 0;
                        boolean z52 = false;
                        while (i10 < i11) {
                        }
                        int i192 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                        if (z52) {
                            if (i10 != i16) {
                            }
                        }
                    } else if (i3 < i11 || i3 == i11 - 1) {
                        if (z4) {
                            return 0.0d;
                        }
                        return doubleValue(z, i15, cArr2, i7);
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i, i2) + "\"");
            }
            z = true;
        }
        i3 = i + 1;
        z2 = true;
        char[] cArr22 = new char[i2];
        i4 = 0;
        z3 = false;
        i5 = 0;
        while (i3 < i11) {
        }
        int i132 = 0;
        i6 = 0;
        while (i3 < i11) {
        }
        i7 = i132 - i6;
        if (i7 != 0) {
        }
        if (z4) {
            if (!z3) {
            }
            if (i3 >= i11) {
                if (i3 < i11) {
                }
                if (z4) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i, i2) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: StringIndexOutOfBoundsException -> 0x010a, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050 A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3 A[PHI: r9 r14
  0x00f3: PHI (r9v4 int) = (r9v3 int), (r9v9 int), (r9v3 int) binds: [B:56:0x009d, B:85:0x00f2, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v4 int) binds: [B:56:0x009d, B:85:0x00f2, B:60:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5 A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd A[Catch: StringIndexOutOfBoundsException -> 0x010a, TryCatch #0 {StringIndexOutOfBoundsException -> 0x010a, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x0080, B:36:0x0067, B:40:0x0078, B:42:0x007c, B:45:0x0086, B:46:0x008b, B:47:0x008c, B:54:0x0099, B:57:0x009f, B:61:0x00a9, B:74:0x00ce, B:77:0x00da, B:78:0x00e2, B:82:0x00eb, B:83:0x00ee, B:68:0x00ba, B:87:0x00f5, B:92:0x00fd, B:55:0x009b, B:10:0x001b, B:94:0x0102, B:95:0x0109), top: B:99:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float parseFloat(byte[] bArr, int i, int i2) throws NumberFormatException {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        boolean z4;
        byte b;
        int i8;
        int i9;
        int i10;
        char c;
        int i11 = i + i2;
        if (i2 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b2 = bArr[i];
        if (b2 == 43) {
            z = false;
        } else {
            if (b2 != 45) {
                i3 = i;
                z = false;
                z2 = false;
                char[] cArr = new char[i2];
                i4 = 0;
                z3 = false;
                i5 = 0;
                while (i3 < i11) {
                    byte b3 = bArr[i3];
                    if (b3 != 48) {
                        if (b3 != 46) {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i12 = i3 - i;
                        if (z2) {
                            i12--;
                        }
                        i5 = i12;
                        z3 = true;
                    } else {
                        i4++;
                    }
                    i3++;
                }
                int i13 = 0;
                i6 = 0;
                while (i3 < i11) {
                    byte b4 = bArr[i3];
                    if (b4 >= 49 && b4 <= 57) {
                        cArr[i13] = (char) b4;
                        i13++;
                        c = '.';
                        i6 = 0;
                    } else if (b4 != 48) {
                        c = '.';
                        if (b4 != 46) {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i14 = i3 - i;
                        if (z2) {
                            i14--;
                        }
                        i5 = i14;
                        z3 = true;
                    } else {
                        cArr[i13] = (char) b4;
                        i6++;
                        i13++;
                        c = '.';
                    }
                    i3++;
                }
                i7 = i13 - i6;
                z4 = i7 != 0;
                if (z4 || i4 != 0) {
                    int i15 = !z3 ? i5 - i4 : i7 + i6;
                    if (i3 >= i11 && ((b = bArr[i3]) == 101 || b == 69)) {
                        int i16 = i3 + 1;
                        byte b5 = bArr[i16];
                        if (b5 == 43) {
                            i8 = 1;
                        } else if (b5 != 45) {
                            i9 = 1;
                            i10 = i16;
                            int i17 = 0;
                            boolean z5 = false;
                            while (i10 < i11) {
                                if (i17 >= 214748364) {
                                    z5 = true;
                                }
                                int i18 = i10 + 1;
                                int i19 = bArr[i10];
                                if (i19 < 48 || i19 > 57) {
                                    break;
                                }
                                i17 = (i17 * 10) + (i19 - 48);
                                i10 = i18;
                            }
                            int i20 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                            i15 = (!z5 || i17 > i20) ? i9 * i20 : i15 + (i9 * i17);
                            if (i10 != i16) {
                                i3 = i10;
                                if (i3 < i11) {
                                }
                                if (z4) {
                                }
                            }
                        } else {
                            i8 = -1;
                        }
                        int i21 = i3 + 2;
                        i9 = i8;
                        i16 = i21;
                        i10 = i16;
                        int i172 = 0;
                        boolean z52 = false;
                        while (i10 < i11) {
                        }
                        int i202 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                        if (z52) {
                            if (i10 != i16) {
                            }
                        }
                    } else if (i3 < i11 || i3 == i11 - 1) {
                        if (z4) {
                            return 0.0f;
                        }
                        return floatValue(z, i15, cArr, i7);
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i, i2) + "\"");
            }
            z = true;
        }
        i3 = i + 1;
        z2 = true;
        char[] cArr2 = new char[i2];
        i4 = 0;
        z3 = false;
        i5 = 0;
        while (i3 < i11) {
        }
        int i132 = 0;
        i6 = 0;
        while (i3 < i11) {
        }
        i7 = i132 - i6;
        if (i7 != 0) {
        }
        if (z4) {
            if (!z3) {
            }
            if (i3 >= i11) {
                if (i3 < i11) {
                }
                if (z4) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i, i2) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: StringIndexOutOfBoundsException -> 0x0108, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050 A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097 A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099 A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ec A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1 A[PHI: r9 r14
  0x00f1: PHI (r9v4 int) = (r9v3 int), (r9v9 int), (r9v3 int) binds: [B:56:0x009b, B:85:0x00f0, B:60:0x00a5] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v4 int) binds: [B:56:0x009b, B:85:0x00f0, B:60:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f3 A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb A[Catch: StringIndexOutOfBoundsException -> 0x0108, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0108, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002b, B:17:0x002f, B:24:0x003e, B:20:0x0036, B:22:0x003a, B:25:0x0043, B:26:0x0048, B:30:0x0050, B:33:0x0058, B:44:0x007e, B:36:0x0066, B:40:0x0076, B:42:0x007a, B:45:0x0084, B:46:0x0089, B:47:0x008a, B:54:0x0097, B:57:0x009d, B:61:0x00a7, B:74:0x00cc, B:77:0x00d8, B:78:0x00e0, B:82:0x00e9, B:83:0x00ec, B:68:0x00b8, B:87:0x00f3, B:92:0x00fb, B:55:0x0099, B:10:0x001b, B:94:0x0100, B:95:0x0107), top: B:99:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float parseFloat(char[] cArr, int i, int i2) throws NumberFormatException {
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        boolean z4;
        char c;
        int i8;
        int i9;
        int i10;
        char c2;
        int i11 = i + i2;
        if (i2 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c3 = cArr[i];
        if (c3 == '+') {
            z = false;
        } else {
            if (c3 != '-') {
                i3 = i;
                z = false;
                z2 = false;
                char[] cArr2 = new char[i2];
                i4 = 0;
                z3 = false;
                i5 = 0;
                while (i3 < i11) {
                    char c4 = cArr[i3];
                    if (c4 != '0') {
                        if (c4 != '.') {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i12 = i3 - i;
                        if (z2) {
                            i12--;
                        }
                        i5 = i12;
                        z3 = true;
                    } else {
                        i4++;
                    }
                    i3++;
                }
                int i13 = 0;
                i6 = 0;
                while (i3 < i11) {
                    char c5 = cArr[i3];
                    if (c5 >= '1' && c5 <= '9') {
                        cArr2[i13] = c5;
                        i13++;
                        c2 = '.';
                        i6 = 0;
                    } else if (c5 != '0') {
                        c2 = '.';
                        if (c5 != '.') {
                            break;
                        }
                        if (z3) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i14 = i3 - i;
                        if (z2) {
                            i14--;
                        }
                        i5 = i14;
                        z3 = true;
                    } else {
                        cArr2[i13] = c5;
                        i6++;
                        i13++;
                        c2 = '.';
                    }
                    i3++;
                }
                i7 = i13 - i6;
                z4 = i7 != 0;
                if (z4 || i4 != 0) {
                    int i15 = !z3 ? i5 - i4 : i7 + i6;
                    if (i3 >= i11 && ((c = cArr[i3]) == 'e' || c == 'E')) {
                        int i16 = i3 + 1;
                        char c6 = cArr[i16];
                        if (c6 == '+') {
                            i8 = 1;
                        } else if (c6 != '-') {
                            i9 = 1;
                            i10 = i16;
                            int i17 = 0;
                            boolean z5 = false;
                            while (i10 < i11) {
                                if (i17 >= 214748364) {
                                    z5 = true;
                                }
                                int i18 = i10 + 1;
                                char c7 = cArr[i10];
                                if (c7 < '0' || c7 > '9') {
                                    break;
                                }
                                i17 = (i17 * 10) + (c7 - '0');
                                i10 = i18;
                            }
                            int i19 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                            i15 = (!z5 || i17 > i19) ? i9 * i19 : i15 + (i9 * i17);
                            if (i10 != i16) {
                                i3 = i10;
                                if (i3 < i11) {
                                }
                                if (z4) {
                                }
                            }
                        } else {
                            i8 = -1;
                        }
                        int i20 = i3 + 2;
                        i9 = i8;
                        i16 = i20;
                        i10 = i16;
                        int i172 = 0;
                        boolean z52 = false;
                        while (i10 < i11) {
                        }
                        int i192 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR + i6;
                        if (z52) {
                            if (i10 != i16) {
                            }
                        }
                    } else if (i3 < i11 || i3 == i11 - 1) {
                        if (z4) {
                            return 0.0f;
                        }
                        return floatValue(z, i15, cArr2, i7);
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i, i2) + "\"");
            }
            z = true;
        }
        i3 = i + 1;
        z2 = true;
        char[] cArr22 = new char[i2];
        i4 = 0;
        z3 = false;
        i5 = 0;
        while (i3 < i11) {
        }
        int i132 = 0;
        i6 = 0;
        while (i3 < i11) {
        }
        i7 = i132 - i6;
        if (i7 != 0) {
        }
        if (z4) {
            if (!z3) {
            }
            if (i3 >= i11) {
                if (i3 < i11) {
                }
                if (z4) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i, i2) + "\"");
    }

    public static double doubleValue(boolean z, int i, char[] cArr, int i2) {
        double d;
        long j;
        int i3;
        int i4;
        FDBigInteger fDBigIntegerRightInplaceSub;
        boolean z2;
        int i5 = i2;
        int length = SMALL_10_POW.length - 1;
        int length2 = SINGLE_SMALL_10_POW.length;
        int iMin = Math.min(i5, 16);
        int i6 = cArr[0] - '0';
        int iMin2 = Math.min(iMin, 9);
        for (int i7 = 1; i7 < iMin2; i7++) {
            i6 = ((i6 * 10) + cArr[i7]) - 48;
        }
        long j2 = i6;
        while (iMin2 < iMin) {
            j2 = (j2 * 10) + ((long) (cArr[iMin2] - '0'));
            iMin2++;
        }
        double d2 = j2;
        int i8 = i - iMin;
        if (i5 <= 15) {
            if (i8 == 0 || d2 == 0.0d) {
                return z ? -d2 : d2;
            }
            if (i8 >= 0) {
                if (i8 <= length) {
                    double d3 = d2 * SMALL_10_POW[i8];
                    return z ? -d3 : d3;
                }
                int i9 = 15 - iMin;
                if (i8 <= length + i9) {
                    double[] dArr = SMALL_10_POW;
                    double d4 = d2 * dArr[i9] * dArr[i8 - i9];
                    return z ? -d4 : d4;
                }
            } else if (i8 >= (-length)) {
                double d5 = d2 / SMALL_10_POW[-i8];
                return z ? -d5 : d5;
            }
        }
        if (i8 > 0) {
            if (i > 309) {
                return z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            }
            int i10 = i8 & 15;
            if (i10 != 0) {
                d2 *= SMALL_10_POW[i10];
            }
            int i11 = i8 >> 4;
            if (i11 != 0) {
                int i12 = 0;
                while (i11 > 1) {
                    if ((i11 & 1) != 0) {
                        d2 *= BIG_10_POW[i12];
                    }
                    i12++;
                    i11 >>= 1;
                }
                double[] dArr2 = BIG_10_POW;
                double d6 = dArr2[i12] * d2;
                if (!Double.isInfinite(d6)) {
                    d2 = d6;
                } else {
                    if (Double.isInfinite((d2 / 2.0d) * dArr2[i12])) {
                        return z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    d = Double.MAX_VALUE;
                    d2 = d;
                }
            }
        } else if (i8 < 0) {
            int i13 = -i8;
            if (i < -325) {
                return z ? -0.0d : 0.0d;
            }
            int i14 = i13 & 15;
            if (i14 != 0) {
                d2 /= SMALL_10_POW[i14];
            }
            int i15 = i13 >> 4;
            if (i15 != 0) {
                int i16 = 0;
                while (i15 > 1) {
                    if ((i15 & 1) != 0) {
                        d2 *= TINY_10_POW[i16];
                    }
                    i16++;
                    i15 >>= 1;
                }
                double d7 = TINY_10_POW[i16];
                double d8 = d2 * d7;
                if (d8 != 0.0d) {
                    d2 = d8;
                } else {
                    if (d2 * 2.0d * d7 == 0.0d) {
                        return z ? -0.0d : 0.0d;
                    }
                    d = Double.MIN_VALUE;
                    d2 = d;
                }
            }
        }
        double d9 = d2;
        if (i5 > 1100) {
            cArr[1100] = '1';
            i5 = 1101;
        }
        int i17 = i5;
        FDBigInteger fDBigInteger = new FDBigInteger(j2, cArr, iMin, i17);
        int i18 = i - i17;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d9);
        int iMax = Math.max(0, -i18);
        int iMax2 = Math.max(0, i18);
        FDBigInteger fDBigIntegerMultByPow52 = fDBigInteger.multByPow52(iMax2, 0);
        fDBigIntegerMultByPow52.immutable = true;
        FDBigInteger fDBigIntegerLeftShift = null;
        int i19 = 0;
        while (true) {
            int i20 = (int) (jDoubleToRawLongBits >>> 52);
            long j3 = 4503599627370495L & jDoubleToRawLongBits;
            if (i20 > 0) {
                j = j3 | 4503599627370496L;
            } else {
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j3) - 11;
                j = j3 << iNumberOfLeadingZeros;
                i20 = 1 - iNumberOfLeadingZeros;
            }
            int i21 = i20 - 1023;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
            long j4 = j >>> iNumberOfTrailingZeros;
            int i22 = (i20 - 1075) + iNumberOfTrailingZeros;
            int i23 = 53 - iNumberOfTrailingZeros;
            if (i22 >= 0) {
                i4 = iMax + i22;
                i3 = iMax2;
            } else {
                i3 = iMax2 - i22;
                i4 = iMax;
            }
            int i24 = i21 <= -1023 ? i21 + iNumberOfTrailingZeros + 1023 : iNumberOfTrailingZeros + 1;
            int i25 = i4 + i24;
            int i26 = i3 + i24;
            int iMin3 = Math.min(i25, Math.min(i26, i4));
            int i27 = i26 - iMin3;
            int i28 = i4 - iMin3;
            FDBigInteger fDBigIntegerValueOfMulPow52 = FDBigInteger.valueOfMulPow52(j4, iMax, i25 - iMin3);
            if (fDBigIntegerLeftShift == null || i19 != i27) {
                fDBigIntegerLeftShift = fDBigIntegerMultByPow52.leftShift(i27);
                i19 = i27;
            }
            int iCmp = fDBigIntegerValueOfMulPow52.cmp(fDBigIntegerLeftShift);
            if (iCmp > 0) {
                fDBigIntegerRightInplaceSub = fDBigIntegerValueOfMulPow52.leftInplaceSub(fDBigIntegerLeftShift);
                if (i23 != 1 || i22 <= -1022 || i28 - 1 >= 0) {
                    z2 = true;
                } else {
                    fDBigIntegerRightInplaceSub = fDBigIntegerRightInplaceSub.leftShift(1);
                    z2 = true;
                    i28 = 0;
                }
            } else {
                if (iCmp >= 0) {
                    break;
                }
                fDBigIntegerRightInplaceSub = fDBigIntegerLeftShift.rightInplaceSub(fDBigIntegerValueOfMulPow52);
                z2 = false;
            }
            int iCmpPow52 = fDBigIntegerRightInplaceSub.cmpPow52(iMax, i28);
            if (iCmpPow52 < 0) {
                break;
            }
            if (iCmpPow52 != 0) {
                jDoubleToRawLongBits += z2 ? -1L : 1L;
                if (jDoubleToRawLongBits == 0 || jDoubleToRawLongBits == 9218868437227405312L) {
                    break;
                }
            } else if ((jDoubleToRawLongBits & 1) != 0) {
                jDoubleToRawLongBits += z2 ? -1L : 1L;
            }
        }
        if (z) {
            jDoubleToRawLongBits |= Long.MIN_VALUE;
        }
        return Double.longBitsToDouble(jDoubleToRawLongBits);
    }

    public static float floatValue(boolean z, int i, char[] cArr, int i2) {
        int i3;
        int i4;
        int i5;
        FDBigInteger fDBigIntegerRightInplaceSub;
        boolean z2;
        int i6 = i2;
        int length = SINGLE_SMALL_10_POW.length - 1;
        int i7 = 8;
        int iMin = Math.min(i6, 8);
        int i8 = cArr[0] - '0';
        for (int i9 = 1; i9 < iMin; i9++) {
            i8 = ((i8 * 10) + cArr[i9]) - 48;
        }
        float f = i8;
        int i10 = i - iMin;
        if (i6 <= 7) {
            if (i10 == 0 || f == 0.0f) {
                return z ? -f : f;
            }
            if (i10 >= 0) {
                if (i10 <= length) {
                    float f2 = f * SINGLE_SMALL_10_POW[i10];
                    return z ? -f2 : f2;
                }
                int i11 = 7 - iMin;
                if (i10 <= length + i11) {
                    float[] fArr = SINGLE_SMALL_10_POW;
                    float f3 = f * fArr[i11] * fArr[i10 - i11];
                    return z ? -f3 : f3;
                }
            } else if (i10 >= (-length)) {
                float f4 = f / SINGLE_SMALL_10_POW[-i10];
                return z ? -f4 : f4;
            }
        } else if (i >= i6 && i6 + i <= 15) {
            long j = i8;
            while (iMin < i6) {
                j = (j * 10) + ((long) (cArr[iMin] - '0'));
                iMin++;
            }
            float f5 = (float) (j * SMALL_10_POW[i - i6]);
            return z ? -f5 : f5;
        }
        double d = f;
        if (i10 > 0) {
            if (i > 39) {
                return z ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
            }
            int i12 = i10 & 15;
            if (i12 != 0) {
                d *= SMALL_10_POW[i12];
            }
            int i13 = i10 >> 4;
            if (i13 != 0) {
                int i14 = 0;
                while (i13 > 0) {
                    if ((i13 & 1) != 0) {
                        d *= BIG_10_POW[i14];
                    }
                    i14++;
                    i13 >>= 1;
                }
            }
        } else if (i10 < 0) {
            int i15 = -i10;
            if (i < -46) {
                return z ? -0.0f : 0.0f;
            }
            int i16 = i15 & 15;
            if (i16 != 0) {
                d /= SMALL_10_POW[i16];
            }
            int i17 = i15 >> 4;
            if (i17 != 0) {
                int i18 = 0;
                while (i17 > 0) {
                    if ((i17 & 1) != 0) {
                        d *= TINY_10_POW[i18];
                    }
                    i18++;
                    i17 >>= 1;
                }
            }
        }
        float fMax = Math.max(Float.MIN_VALUE, Math.min(Float.MAX_VALUE, (float) d));
        if (i6 > 200) {
            cArr[200] = '1';
            i6 = 201;
        }
        int i19 = i6;
        FDBigInteger fDBigInteger = new FDBigInteger(i8, cArr, iMin, i19);
        int i20 = i - i19;
        int iFloatToRawIntBits = Float.floatToRawIntBits(fMax);
        int iMax = Math.max(0, -i20);
        int iMax2 = Math.max(0, i20);
        FDBigInteger fDBigIntegerMultByPow52 = fDBigInteger.multByPow52(iMax2, 0);
        fDBigIntegerMultByPow52.immutable = true;
        FDBigInteger fDBigIntegerLeftShift = null;
        int i21 = 0;
        while (true) {
            int i22 = iFloatToRawIntBits >>> 23;
            int i23 = 8388607 & iFloatToRawIntBits;
            if (i22 > 0) {
                i3 = i23 | 8388608;
            } else {
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i23) - i7;
                i3 = i23 << iNumberOfLeadingZeros;
                i22 = 1 - iNumberOfLeadingZeros;
            }
            int i24 = i22 - 127;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i3);
            int i25 = i3 >>> iNumberOfTrailingZeros;
            int i26 = (i22 - 150) + iNumberOfTrailingZeros;
            int i27 = 24 - iNumberOfTrailingZeros;
            if (i26 >= 0) {
                i5 = iMax + i26;
                i4 = iMax2;
            } else {
                i4 = iMax2 - i26;
                i5 = iMax;
            }
            int i28 = i24 <= -127 ? i24 + iNumberOfTrailingZeros + ScanResult.TX_POWER_NOT_PRESENT : iNumberOfTrailingZeros + 1;
            int i29 = i5 + i28;
            int i30 = i4 + i28;
            int iMin2 = Math.min(i29, Math.min(i30, i5));
            int i31 = i30 - iMin2;
            int i32 = i5 - iMin2;
            FDBigInteger fDBigIntegerValueOfMulPow52 = FDBigInteger.valueOfMulPow52(i25, iMax, i29 - iMin2);
            if (fDBigIntegerLeftShift == null || i21 != i31) {
                fDBigIntegerLeftShift = fDBigIntegerMultByPow52.leftShift(i31);
                i21 = i31;
            }
            int iCmp = fDBigIntegerValueOfMulPow52.cmp(fDBigIntegerLeftShift);
            if (iCmp > 0) {
                fDBigIntegerRightInplaceSub = fDBigIntegerValueOfMulPow52.leftInplaceSub(fDBigIntegerLeftShift);
                if (i27 != 1 || i26 <= -126 || i32 - 1 >= 0) {
                    z2 = true;
                } else {
                    fDBigIntegerRightInplaceSub = fDBigIntegerRightInplaceSub.leftShift(1);
                    z2 = true;
                    i32 = 0;
                }
            } else {
                if (iCmp >= 0) {
                    break;
                }
                fDBigIntegerRightInplaceSub = fDBigIntegerLeftShift.rightInplaceSub(fDBigIntegerValueOfMulPow52);
                z2 = false;
            }
            int iCmpPow52 = fDBigIntegerRightInplaceSub.cmpPow52(iMax, i32);
            if (iCmpPow52 < 0) {
                break;
            }
            if (iCmpPow52 != 0) {
                iFloatToRawIntBits += z2 ? -1 : 1;
                if (iFloatToRawIntBits == 0 || iFloatToRawIntBits == 2139095040) {
                    break;
                }
                i7 = 8;
            } else if ((iFloatToRawIntBits & 1) != 0) {
                iFloatToRawIntBits += z2 ? -1 : 1;
            }
        }
        if (z) {
            iFloatToRawIntBits |= Integer.MIN_VALUE;
        }
        return Float.intBitsToFloat(iFloatToRawIntBits);
    }

    public static Class<?> getMapping(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getMapping(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            if (type2 instanceof Class) {
                return (Class) type2;
            }
            return getMapping(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return getMapping(upperBounds[0]);
            }
        }
        if (type instanceof GenericArrayType) {
            return getArrayClass(getClass(((GenericArrayType) type).getGenericComponentType()));
        }
        return Object.class;
    }

    public static Date toDate(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Instant) {
            return new Date(((Instant) obj).toEpochMilli());
        }
        if (obj instanceof ZonedDateTime) {
            return new Date(((ZonedDateTime) obj).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDate) {
            return new Date(((LocalDate) obj).atStartOfDay(ZoneId.DEFAULT_ZONE_ID).toInstant().toEpochMilli());
        }
        if (obj instanceof LocalDateTime) {
            return new Date(ZonedDateTime.m1934of((LocalDateTime) obj, ZoneId.DEFAULT_ZONE_ID).toInstant().toEpochMilli());
        }
        if (obj instanceof String) {
            long millis = DateUtils.parseMillis((String) obj, ZoneId.DEFAULT_ZONE_ID);
            if (millis == 0) {
                return null;
            }
            return new Date(millis);
        }
        if ((obj instanceof Long) || (obj instanceof Integer)) {
            return new Date(((Number) obj).longValue());
        }
        throw new JSONException("can not cast to Date from " + obj.getClass());
    }

    public static Instant toInstant(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Instant) {
            return (Instant) obj;
        }
        if (obj instanceof Date) {
            Instant.ofEpochMilli(((Date) obj).getTime());
        }
        if (obj instanceof ZonedDateTime) {
            return ((ZonedDateTime) obj).toInstant();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            if (str.charAt(0) != '\"') {
                str = Typography.quote + str + Typography.quote;
            }
            JSONReader jSONReaderM1908of = JSONReader.m1908of(str);
            try {
                Instant instant = (Instant) jSONReaderM1908of.read(Instant.class);
                jSONReaderM1908of.close();
                return instant;
            } catch (Throwable th) {
                if (jSONReaderM1908of != null) {
                    try {
                        jSONReaderM1908of.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        throw new JSONException("can not cast to Date from " + obj.getClass());
    }

    public static <T> T cast(Object obj, Type type) {
        return (T) cast(obj, type, JSONFactory.defaultObjectReaderProvider);
    }

    public static <T> T cast(Object obj, Type type, ObjectReaderProvider objectReaderProvider) {
        if (type instanceof Class) {
            return (T) cast(obj, (Class) type, objectReaderProvider);
        }
        if (obj instanceof Collection) {
            return (T) objectReaderProvider.getObjectReader(type).createInstance((Collection) obj);
        }
        if (obj instanceof Map) {
            return (T) objectReaderProvider.getObjectReader(type).createInstance((Map) obj, 0L);
        }
        return (T) JSON.parseObject(JSON.toJSONString(obj), type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj, Class<T> cls, ObjectReaderProvider objectReaderProvider) {
        long jLongValue;
        Function function;
        JSONReader jSONReaderM1908of;
        if (obj == 0) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        if (cls == Date.class) {
            return (T) toDate(obj);
        }
        if (cls == Instant.class) {
            return (T) toInstant(obj);
        }
        if (cls == String.class) {
            if (obj instanceof Character) {
                return (T) obj.toString();
            }
            return (T) JSON.toJSONString(obj);
        }
        if (cls == AtomicInteger.class) {
            return (T) new AtomicInteger(toIntValue(obj));
        }
        if (cls == AtomicLong.class) {
            return (T) new AtomicLong(toLongValue(obj));
        }
        if (cls == AtomicBoolean.class) {
            return (T) new AtomicBoolean(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Map) {
            return (T) objectReaderProvider.getObjectReader(cls).createInstance((Map) obj, 0L);
        }
        Function typeConvert = objectReaderProvider.getTypeConvert(obj.getClass(), cls);
        if (typeConvert != null) {
            return (T) typeConvert.apply(obj);
        }
        if (cls.isEnum()) {
            ObjectReader objectReader = JSONFactory.getDefaultObjectReaderProvider().getObjectReader(cls);
            if (objectReader instanceof ObjectReaderImplEnum) {
                if (obj instanceof Integer) {
                    return (T) ((ObjectReaderImplEnum) objectReader).m1919of(((Integer) obj).intValue());
                }
                return (T) objectReader.readObject(JSONReader.m1908of(JSON.toJSONString(obj)), null, null, 0L);
            }
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            char cCharAt = str.trim().charAt(0);
            if (cCharAt == '\"' || cCharAt == '{' || cCharAt == '[') {
                jSONReaderM1908of = JSONReader.m1908of(str);
            } else {
                jSONReaderM1908of = JSONReader.m1908of(JSON.toJSONString(str));
            }
            return (T) JSONFactory.getDefaultObjectReaderProvider().getObjectReader(cls).readObject(jSONReaderM1908of, null, null, 0L);
        }
        if (cls.isEnum() && (obj instanceof Integer)) {
            int iIntValue = ((Integer) obj).intValue();
            ObjectReader objectReader2 = JSONFactory.defaultObjectReaderProvider.getObjectReader(cls);
            if (objectReader2 instanceof ObjectReaderImplEnum) {
                return (T) ((ObjectReaderImplEnum) objectReader2).m1919of(iIntValue);
            }
            if (objectReader2 instanceof ObjectReaderImplEnum2X4) {
                return (T) ((ObjectReaderImplEnum2X4) objectReader2).getEnumByOrdinal(iIntValue);
            }
        }
        if (obj instanceof Collection) {
            return (T) objectReaderProvider.getObjectReader(cls).createInstance((Collection) obj);
        }
        String name = cls.getName();
        if ((obj instanceof Integer) || (obj instanceof Long)) {
            jLongValue = ((Number) obj).longValue();
            switch (name) {
                case "java.sql.Date":
                    return (T) new java.sql.Date(jLongValue);
                case "java.sql.Time":
                    return (T) new Time(jLongValue);
                case "java.sql.Timestamp":
                    return (T) new Timestamp(jLongValue);
            }
        }
        ObjectWriter objectWriter = JSONFactory.defaultObjectWriterProvider.getObjectWriter(obj.getClass());
        if ((objectWriter instanceof ObjectWriterPrimitiveImpl) && (function = ((ObjectWriterPrimitiveImpl) objectWriter).getFunction()) != null) {
            T t = (T) function.apply(obj);
            if (cls.isInstance(t)) {
                return t;
            }
        }
        throw new JSONException("can not cast to " + name + ", from " + obj.getClass());
    }

    public static String getTypeName(Type type) {
        if (type instanceof Class) {
            return getTypeName((Class) type);
        }
        return "<non-class>";
    }

    public static String getTypeName(Class cls) {
        String name;
        name = cls.getName();
        switch (name) {
            case "java.util.HashMap":
                return "M";
            case "java.util.ArrayList":
                return "A";
            case "com.alibaba.fastjson.JSONObject":
                return "JO1";
            case "com.alibaba.fastjson.JSONArray":
                return "JA1";
            case "java.util.List":
                return name;
            case "com.alibaba.fastjson2.JSONArray":
                return "JSONArray";
            case "java.lang.Object":
                return AtomString.ATOM_Object;
            case "com.alibaba.fastjson2.JSONObject":
                return "JSONObject";
            default:
                String str = Mapping.NAME_MAPPINGS.get(cls);
                if (str != null) {
                    return str;
                }
                int iIndexOf = name.indexOf(36);
                if (iIndexOf != -1 && isInteger(name.substring(iIndexOf + 1))) {
                    Class superclass = cls.getSuperclass();
                    if (Map.class.isAssignableFrom(superclass)) {
                        return getTypeName(superclass);
                    }
                }
                return name;
        }
    }

    public static Class getMapping(String str) {
        return Mapping.TYPE_MAPPINGS.get(str);
    }

    public static BigDecimal toBigDecimal(Object obj) {
        if (obj == null || (obj instanceof BigDecimal)) {
            return (BigDecimal) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigDecimal.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return new BigDecimal(str);
        }
        return (BigDecimal) cast(obj, BigDecimal.class, JSONFactory.defaultObjectReaderProvider);
    }

    public static BigDecimal toBigDecimal(float f) {
        byte[] bArr = new byte[15];
        return parseBigDecimal(bArr, 0, DoubleToDecimal.toString(f, bArr, 0, true));
    }

    public static BigDecimal toBigDecimal(double d) {
        byte[] bArr = new byte[24];
        return parseBigDecimal(bArr, 0, DoubleToDecimal.toString(d, bArr, 0, true));
    }

    public static BigDecimal toBigDecimal(String str) {
        if (str == null || str.isEmpty() || "null".equals(str)) {
            return null;
        }
        char[] charArray = str.toCharArray();
        return parseBigDecimal(charArray, 0, charArray.length);
    }

    public static BigInteger toBigInteger(Object obj) {
        if (obj == null || (obj instanceof BigInteger)) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return new BigInteger(str);
        }
        throw new JSONException("can not cast to bigint");
    }

    public static Long toLong(Object obj) {
        if (obj == null || (obj instanceof Long)) {
            return (Long) obj;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Long.valueOf(Long.parseLong(str));
        }
        throw new JSONException("can not cast to long, class " + obj.getClass());
    }

    public static long toLongValue(Object obj) {
        if (obj == null) {
            return 0L;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        }
        throw new JSONException("can not cast to long from " + obj.getClass());
    }

    public static long parseLong(char[] cArr, int i, int i2) {
        switch (i2) {
            case 1:
                char c = cArr[i];
                if (c >= '0' && c <= '9') {
                    return c - '0';
                }
                break;
            case 2:
                char c2 = cArr[i];
                char c3 = cArr[i + 1];
                if (c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9') {
                    return (((long) (c2 - '0')) * 10) + ((long) (c3 - '0'));
                }
                break;
            case 3:
                char c4 = cArr[i];
                char c5 = cArr[i + 1];
                char c6 = cArr[i + 2];
                if (c4 >= '0' && c4 <= '9' && c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                    return (((long) (c4 - '0')) * 100) + ((long) ((c5 - '0') * 10)) + ((long) (c6 - '0'));
                }
                break;
            case 4:
                char c7 = cArr[i];
                char c8 = cArr[i + 1];
                char c9 = cArr[i + 2];
                char c10 = cArr[i + 3];
                if (c7 >= '0' && c7 <= '9' && c8 >= '0' && c8 <= '9' && c9 >= '0' && c9 <= '9' && c10 >= '0' && c10 <= '9') {
                    return (((long) (c7 - '0')) * 1000) + ((long) ((c8 - '0') * 100)) + ((long) ((c9 - '0') * 10)) + ((long) (c10 - '0'));
                }
                break;
            case 5:
                char c11 = cArr[i];
                char c12 = cArr[i + 1];
                char c13 = cArr[i + 2];
                char c14 = cArr[i + 3];
                char c15 = cArr[i + 4];
                if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                    return (((long) (c11 - '0')) * 10000) + ((long) ((c12 - '0') * 1000)) + ((long) ((c13 - '0') * 100)) + ((long) ((c14 - '0') * 10)) + ((long) (c15 - '0'));
                }
                break;
            case 6:
                char c16 = cArr[i];
                char c17 = cArr[i + 1];
                char c18 = cArr[i + 2];
                char c19 = cArr[i + 3];
                char c20 = cArr[i + 4];
                char c21 = cArr[i + 5];
                if (c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9' && c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9') {
                    return (((long) (c16 - '0')) * 100000) + ((long) ((c17 - '0') * 10000)) + ((long) ((c18 - '0') * 1000)) + ((long) ((c19 - '0') * 100)) + ((long) ((c20 - '0') * 10)) + ((long) (c21 - '0'));
                }
                break;
            case 7:
                char c22 = cArr[i];
                char c23 = cArr[i + 1];
                char c24 = cArr[i + 2];
                char c25 = cArr[i + 3];
                char c26 = cArr[i + 4];
                char c27 = cArr[i + 5];
                char c28 = cArr[i + 6];
                if (c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9' && c24 >= '0' && c24 <= '9' && c25 >= '0' && c25 <= '9' && c26 >= '0' && c26 <= '9' && c27 >= '0' && c27 <= '9' && c28 >= '0' && c28 <= '9') {
                    return (((long) (c22 - '0')) * C11367C.MICROS_PER_SECOND) + ((long) ((c23 - '0') * 100000)) + ((long) ((c24 - '0') * 10000)) + ((long) ((c25 - '0') * 1000)) + ((long) ((c26 - '0') * 100)) + ((long) ((c27 - '0') * 10)) + ((long) (c28 - '0'));
                }
                break;
            case 8:
                char c29 = cArr[i];
                char c30 = cArr[i + 1];
                char c31 = cArr[i + 2];
                char c32 = cArr[i + 3];
                char c33 = cArr[i + 4];
                char c34 = cArr[i + 5];
                char c35 = cArr[i + 6];
                char c36 = cArr[i + 7];
                if (c29 >= '0' && c29 <= '9' && c30 >= '0' && c30 <= '9' && c31 >= '0' && c31 <= '9' && c32 >= '0' && c32 <= '9' && c33 >= '0' && c33 <= '9' && c34 >= '0' && c34 <= '9' && c35 >= '0' && c35 <= '9' && c36 >= '0' && c36 <= '9') {
                    return (((long) (c29 - '0')) * 10000000) + ((long) ((c30 - '0') * 1000000)) + ((long) ((c31 - '0') * 100000)) + ((long) ((c32 - '0') * 10000)) + ((long) ((c33 - '0') * 1000)) + ((long) ((c34 - '0') * 100)) + ((long) ((c35 - '0') * 10)) + ((long) (c36 - '0'));
                }
                break;
        }
        return Long.parseLong(new String(cArr, i, i2));
    }

    public static BigDecimal parseBigDecimal(char[] cArr, int i, int i2) {
        int i3;
        boolean z;
        if (cArr == null || i2 == 0) {
            return null;
        }
        if (cArr[i] == '-') {
            i3 = i + 1;
            z = true;
        } else {
            i3 = i;
            z = false;
        }
        if (i2 <= 20 || (z && i2 == 21)) {
            int i4 = i + i2;
            int i5 = -1;
            long j = 0;
            int i6 = 0;
            while (i3 < i4) {
                char c = cArr[i3];
                if (c != '.') {
                    if (c >= '0' && c <= '9') {
                        long j2 = j * 10;
                        if (((j | 10) >>> 31) == 0 || j2 / 10 == j) {
                            j = j2 + ((long) (c - '0'));
                            i3++;
                        }
                    }
                    j = -1;
                    break;
                }
                i6++;
                if (i6 > 1) {
                    break;
                }
                i5 = i3;
                i3++;
            }
            if (j >= 0 && i6 <= 1) {
                if (z) {
                    j = -j;
                }
                return BigDecimal.valueOf(j, i5 != -1 ? (i2 - (i5 - i)) - 1 : 0);
            }
        }
        return new BigDecimal(cArr, i, i2);
    }

    public static BigDecimal parseBigDecimal(byte[] bArr, int i, int i2) {
        int i3;
        boolean z;
        if (bArr == null || i2 == 0) {
            return null;
        }
        if (bArr[i] == 45) {
            i3 = i + 1;
            z = true;
        } else {
            i3 = i;
            z = false;
        }
        if (i2 <= 20 || (z && i2 == 21)) {
            int i4 = i + i2;
            int i5 = 0;
            int i6 = -1;
            long j = 0;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b != 46) {
                    if (b >= 48 && b <= 57) {
                        long j2 = j * 10;
                        if (((j | 10) >>> 31) == 0 || j2 / 10 == j) {
                            j = j2 + ((long) (b - 48));
                            i3++;
                        }
                    }
                    j = -1;
                    break;
                }
                i5++;
                if (i5 > 1) {
                    break;
                }
                i6 = i3;
                i3++;
            }
            if (j >= 0 && i5 <= 1) {
                if (z) {
                    j = -j;
                }
                return BigDecimal.valueOf(j, i6 != -1 ? (i2 - (i6 - i)) - 1 : 0);
            }
        }
        char[] cArr = new char[i2];
        for (int i7 = 0; i7 < i2; i7++) {
            cArr[i7] = (char) bArr[i + i7];
        }
        return new BigDecimal(cArr, 0, i2);
    }

    public static Integer toInteger(Object obj) {
        if (obj == null || (obj instanceof Integer)) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
            return null;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        throw new JSONException("can not cast to integer");
    }

    public static Byte toByte(Object obj) {
        if (obj == null || (obj instanceof Byte)) {
            return (Byte) obj;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        throw new JSONException("can not cast to byte");
    }

    public static byte toByteValue(Object obj) {
        if (obj == null) {
            return (byte) 0;
        }
        if (obj instanceof Byte) {
            return ((Byte) obj).byteValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).byteValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return (byte) 0;
            }
            return Byte.parseByte(str);
        }
        throw new JSONException("can not cast to byte");
    }

    public static Short toShort(Object obj) {
        if (obj == null || (obj instanceof Short)) {
            return (Short) obj;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        throw new JSONException("can not cast to byte");
    }

    public static short toShortValue(Object obj) {
        if (obj == null) {
            return (short) 0;
        }
        if (obj instanceof Short) {
            return ((Short) obj).shortValue();
        }
        if (obj instanceof Number) {
            return (byte) ((Number) obj).shortValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return (short) 0;
            }
            return Short.parseShort(str);
        }
        throw new JSONException("can not cast to byte");
    }

    public static int toIntValue(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return 0;
            }
            if (str.indexOf(46) != -1) {
                return new BigDecimal(str).intValueExact();
            }
            return Integer.parseInt(str);
        }
        throw new JSONException("can not cast to decimal");
    }

    public static boolean toBooleanValue(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return false;
            }
            return Boolean.parseBoolean(str);
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return true;
            }
            if (iIntValue == 0) {
                return false;
            }
        }
        throw new JSONException("can not cast to boolean");
    }

    public static Boolean toBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (obj instanceof Number) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 1) {
                return Boolean.TRUE;
            }
            if (iIntValue == 0) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException("can not cast to boolean");
    }

    public static float toFloatValue(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).floatValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return 0.0f;
            }
            return Float.parseFloat(str);
        }
        throw new JSONException("can not cast to decimal");
    }

    public static Float toFloat(Object obj) {
        if (obj == null || (obj instanceof Float)) {
            return (Float) obj;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(str));
        }
        throw new JSONException("can not cast to decimal");
    }

    public static double toDoubleValue(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        }
        throw new JSONException("can not cast to decimal");
    }

    public static Double toDouble(Object obj) {
        if (obj == null || (obj instanceof Double)) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(str));
        }
        throw new JSONException("can not cast to decimal");
    }

    public static Object getDefaultValue(Type type) {
        if (type == Integer.TYPE) {
            return 0;
        }
        if (type == Long.TYPE) {
            return 0L;
        }
        if (type == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (type == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Short.TYPE) {
            return (short) 0;
        }
        if (type == Byte.TYPE) {
            return (byte) 0;
        }
        return type == Character.TYPE ? (char) 0 : null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Class loadClass(String str) {
        if (str.length() >= 192) {
            return null;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    b = 0;
                }
                break;
            case -2010664371:
                if (str.equals("java.io.IOException")) {
                    b = 1;
                }
                break;
            case -1939501217:
                if (str.equals(AtomString.ATOM_Object)) {
                    b = 2;
                }
                break;
            case -1932803762:
                if (str.equals("HashMap")) {
                    b = 3;
                }
                break;
            case -1932797868:
                if (str.equals("HashSet")) {
                    b = 4;
                }
                break;
            case -1899270121:
                if (str.equals("java.util.LinkedList")) {
                    b = 5;
                }
                break;
            case -1808118735:
                if (str.equals(AtomString.ATOM_String)) {
                    b = 6;
                }
                break;
            case -1659005919:
                if (str.equals("ConcurrentLinkedQueue")) {
                    b = 7;
                }
                break;
            case -1418007307:
                if (str.equals("LinkedHashMap")) {
                    b = 8;
                }
                break;
            case -1418001413:
                if (str.equals("LinkedHashSet")) {
                    b = 9;
                }
                break;
            case -1402722386:
                if (str.equals("java.util.HashMap")) {
                    b = 10;
                }
                break;
            case -1402716492:
                if (str.equals("java.util.HashSet")) {
                    b = 11;
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    b = 12;
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    b = 13;
                }
                break;
            case -1374008726:
                if (str.equals("byte[]")) {
                    b = 14;
                }
                break;
            case -1361632968:
                if (str.equals("char[]")) {
                    b = 15;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    b = 16;
                }
                break;
            case -1114099497:
                if (str.equals("java.util.ArrayList")) {
                    b = 17;
                }
                break;
            case -1097129250:
                if (str.equals("long[]")) {
                    b = 18;
                }
                break;
            case -1074506598:
                if (str.equals("java.util.Collections$SingletonList")) {
                    b = 19;
                }
                break;
            case -958795145:
                if (str.equals("LinkedList")) {
                    b = 20;
                }
                break;
            case -766441794:
                if (str.equals("float[]")) {
                    b = 21;
                }
                break;
            case -530663260:
                if (str.equals("java.lang.Class")) {
                    b = 22;
                }
                break;
            case -413661986:
                if (str.equals("java.util.Collections$EmptyMap")) {
                    b = 23;
                }
                break;
            case -413656092:
                if (str.equals("java.util.Collections$EmptySet")) {
                    b = 24;
                }
                break;
            case -113680546:
                if (str.equals("Calendar")) {
                    b = 25;
                }
                break;
            case 65:
                if (str.equals("A")) {
                    b = 26;
                }
                break;
            case 66:
                if (str.equals(UtilConst.CRASH_CAT_B)) {
                    b = 27;
                }
                break;
            case 67:
                if (str.equals(UtilConst.CRASH_CAT_C)) {
                    b = 28;
                }
                break;
            case 68:
                if (str.equals("D")) {
                    b = 29;
                }
                break;
            case 70:
                if (str.equals(UTConstant.Args.UT_SUCCESS_F)) {
                    b = 30;
                }
                break;
            case 73:
                if (str.equals("I")) {
                    b = 31;
                }
                break;
            case 74:
                if (str.equals("J")) {
                    b = 32;
                }
                break;
            case 77:
                if (str.equals("M")) {
                    b = 33;
                }
                break;
            case 79:
                if (str.equals("O")) {
                    b = 34;
                }
                break;
            case 83:
                if (str.equals("S")) {
                    b = 35;
                }
                break;
            case 90:
                if (str.equals("Z")) {
                    b = 36;
                }
                break;
            case 2421:
                if (str.equals("LA")) {
                    b = 37;
                }
                break;
            case 2433:
                if (str.equals("LM")) {
                    b = 38;
                }
                break;
            case 2887:
                if (str.equals("[B")) {
                    b = 39;
                }
                break;
            case 2888:
                if (str.equals("[C")) {
                    b = 40;
                }
                break;
            case 2889:
                if (str.equals("[D")) {
                    b = 41;
                }
                break;
            case 2891:
                if (str.equals("[F")) {
                    b = 42;
                }
                break;
            case 2894:
                if (str.equals("[I")) {
                    b = 43;
                }
                break;
            case 2895:
                if (str.equals("[J")) {
                    b = 44;
                }
                break;
            case SecExceptionCode.SEC_ERROR_UT_ANDROID /* 2900 */:
                if (str.equals("[O")) {
                    b = 45;
                }
                break;
            case 2904:
                if (str.equals("[S")) {
                    b = 46;
                }
                break;
            case 2911:
                if (str.equals("[Z")) {
                    b = 47;
                }
                break;
            case 73612:
                if (str.equals("JO1")) {
                    b = 48;
                }
                break;
            case 77116:
                if (str.equals("Map")) {
                    b = DXNanoExpressionOPCode.OP_LOAD;
                }
                break;
            case 83010:
                if (str.equals(AtomString.ATOM_Set)) {
                    b = DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK;
                }
                break;
            case 104431:
                if (str.equals(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
                    b = DXNanoExpressionOPCode.MAX_COUNT;
                }
                break;
            case 2122702:
                if (str.equals("Date")) {
                    b = 52;
                }
                break;
            case 2368702:
                if (str.equals("List")) {
                    b = 53;
                }
                break;
            case 2616251:
                if (str.equals("UUID")) {
                    b = 54;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    b = 55;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    b = 56;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    b = 57;
                }
                break;
            case 61358428:
                if (str.equals("java.util.Collections$EmptyList")) {
                    b = 58;
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    b = 59;
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    b = 60;
                }
                break;
            case 97526364:
                if (str.equals(TypedValues.Custom.S_FLOAT)) {
                    b = Base64.padSymbol;
                }
                break;
            case 100361105:
                if (str.equals("int[]")) {
                    b = 62;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    b = InterfaceC5106c.f17082c;
                }
                break;
            case 179563853:
                if (str.equals("java.util.Arrays$ArrayList")) {
                    b = InterfaceC5106c.f17081b;
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    b = 65;
                }
                break;
            case 578806391:
                if (str.equals("ArrayList")) {
                    b = 66;
                }
                break;
            case 600988612:
                if (str.equals("TreeSet")) {
                    b = 67;
                }
                break;
            case 889669201:
                if (str.equals("java.util.Collections$UnmodifiableRandomAccessList")) {
                    b = 68;
                }
                break;
            case 935176422:
                if (str.equals("java.util.Collections$SingletonSet")) {
                    b = 69;
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    b = 70;
                }
                break;
            case 1131069988:
                if (str.equals("java.util.TreeSet")) {
                    b = 71;
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    b = 72;
                }
                break;
            case 1258621781:
                if (str.equals("java.util.LinkedHashMap")) {
                    b = 73;
                }
                break;
            case 1258627675:
                if (str.equals("java.util.LinkedHashSet")) {
                    b = 74;
                }
                break;
            case 1359468275:
                if (str.equals("double[]")) {
                    b = 75;
                }
                break;
            case 1372295063:
                if (str.equals("ConcurrentHashMap")) {
                    b = 76;
                }
                break;
            case 1645304908:
                if (str.equals("[String")) {
                    b = 77;
                }
                break;
            case 1752376903:
                if (str.equals("JSONObject")) {
                    b = 78;
                }
                break;
            case 2058423690:
                if (str.equals("boolean[]")) {
                    b = 79;
                }
                break;
            case 2067161310:
                if (str.equals("short[]")) {
                    b = 80;
                }
                break;
        }
        switch (b) {
            case 0:
                return Integer.class;
            case 1:
                return IOException.class;
            case 2:
            case 34:
            case 70:
                return Object.class;
            case 3:
            case 10:
            case 33:
                return HashMap.class;
            case 4:
            case 11:
                return HashSet.class;
            case 5:
            case 20:
            case 37:
                return LinkedList.class;
            case 6:
            case 72:
                return String.class;
            case 7:
                return ConcurrentLinkedQueue.class;
            case 8:
            case 38:
            case 73:
                return LinkedHashMap.class;
            case 9:
            case 74:
                return LinkedHashSet.class;
            case 12:
            case 49:
                return Map.class;
            case 13:
            case 50:
                return Set.class;
            case 14:
            case 39:
                return byte[].class;
            case 15:
            case 40:
                return char[].class;
            case 16:
            case 29:
                return Double.TYPE;
            case 17:
            case 26:
            case 66:
                return ArrayList.class;
            case 18:
            case 44:
                return long[].class;
            case 19:
                return CLASS_SINGLE_LIST;
            case 21:
            case 42:
                return float[].class;
            case 22:
                return Class.class;
            case 23:
                return Collections.EMPTY_MAP.getClass();
            case 24:
                return Collections.EMPTY_SET.getClass();
            case 25:
                return Calendar.class;
            case 27:
            case 55:
                return Byte.TYPE;
            case 28:
            case 56:
                return Character.TYPE;
            case 30:
            case 61:
                return Float.TYPE;
            case 31:
            case 51:
                return Integer.TYPE;
            case 32:
            case 57:
                return Long.TYPE;
            case 35:
            case 63:
                return Short.TYPE;
            case 36:
            case 59:
                return Boolean.TYPE;
            case 41:
            case 75:
                return double[].class;
            case 43:
            case 62:
                return int[].class;
            case 45:
                return Object[].class;
            case 46:
            case 80:
                return short[].class;
            case 47:
            case 79:
                return boolean[].class;
            case 48:
                str = "com.alibaba.fastjson.JSONObject";
                break;
            case 52:
                return Date.class;
            case 53:
            case 60:
                return List.class;
            case 54:
                return UUID.class;
            case 58:
                return Collections.EMPTY_LIST.getClass();
            case 64:
                return Arrays.asList(1).getClass();
            case 65:
                return Long.class;
            case 67:
            case 71:
                return TreeSet.class;
            case 68:
                return CLASS_UNMODIFIABLE_LIST;
            case 69:
                return CLASS_SINGLE_SET;
            case 76:
                return ConcurrentHashMap.class;
            case 77:
                return String[].class;
            case 78:
                return JSONObject.class;
        }
        Class cls = Mapping.TYPE_MAPPINGS.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.startsWith("java.util.ImmutableCollections$")) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                return CLASS_UNMODIFIABLE_LIST;
            }
        }
        if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
            str = str.substring(1, str.length() - 1);
        }
        if (str.charAt(0) == '[' || str.endsWith("[]")) {
            Class clsLoadClass = loadClass(str.charAt(0) == '[' ? str.substring(1) : str.substring(0, str.length() - 2));
            if (clsLoadClass == null) {
                throw new JSONException("load class error " + str);
            }
            return Array.newInstance((Class<?>) clsLoadClass, 0).getClass();
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                return contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException unused2) {
            }
        }
        try {
            try {
                return JSON.class.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused3) {
                return null;
            }
        } catch (ClassNotFoundException unused4) {
            return Class.forName(str);
        }
    }

    public static Class<?> getArrayClass(Class cls) {
        if (cls == Integer.TYPE) {
            return int[].class;
        }
        if (cls == Byte.TYPE) {
            return byte[].class;
        }
        if (cls == Short.TYPE) {
            return short[].class;
        }
        if (cls == Long.TYPE) {
            return long[].class;
        }
        if (cls == String.class) {
            return String[].class;
        }
        if (cls == Object.class) {
            return Object[].class;
        }
        return Array.newInstance((Class<?>) cls, 1).getClass();
    }

    public static Class<?> getClass(Type type) {
        if (type == null) {
            return null;
        }
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return getClass(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            if (type2 instanceof Class) {
                return (Class) type2;
            }
            return getClass(type2);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return getClass(upperBounds[0]);
            }
        }
        if (type instanceof GenericArrayType) {
            return getArrayClass(getClass(((GenericArrayType) type).getGenericComponentType()));
        }
        return Object.class;
    }

    public static Map getInnerMap(Map map) {
        return (Map) JSONFactory.getInnerMap().apply(map);
    }

    public static boolean isInteger(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-' || cCharAt == '+') {
            if (str.length() == 1) {
                return false;
            }
        } else if (cCharAt < '0' || cCharAt > '9') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return false;
            }
        }
        return true;
    }

    public static BigInteger power10(int i) {
        BigInteger[] bigIntegerArr = BIG_TEN_POWERS_TABLE_0;
        if (i < bigIntegerArr.length) {
            return bigIntegerArr[i];
        }
        BigInteger[] bigIntegerArr2 = BIG_TEN_POWERS_TABLE_1;
        if (bigIntegerArr2 == null) {
            BigInteger[] bigIntegerArr3 = new BigInteger[128];
            BigInteger bigIntegerMultiply = bigIntegerArr[18];
            for (int i2 = 19; i2 < 128; i2++) {
                bigIntegerMultiply = bigIntegerMultiply.multiply(BigInteger.TEN);
                bigIntegerArr3[i2] = bigIntegerMultiply;
            }
            BIG_TEN_POWERS_TABLE_1 = bigIntegerArr3;
            bigIntegerArr2 = bigIntegerArr3;
        }
        return bigIntegerArr2[i];
    }

    public static double doubleValue(int i, long j, int i2) {
        double d;
        double dScalb;
        double d2;
        double d3;
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j))) - ((long) Math.ceil(((double) i2) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -1076) {
            d2 = i;
            d3 = 0.0d;
        } else {
            if (jNumberOfLeadingZeros <= 1025) {
                if (i2 < 0) {
                    d = i;
                    dScalb = BigInteger.valueOf(j).multiply(power10(-i2)).doubleValue();
                } else if (i2 == 0) {
                    d = i;
                    dScalb = j;
                } else {
                    BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
                    int i3 = ((int) jNumberOfLeadingZeros) - 56;
                    BigInteger bigIntegerPower10 = power10(i2);
                    if (i3 <= 0) {
                        bigIntegerValueOf = bigIntegerValueOf.shiftLeft(-i3);
                    } else {
                        bigIntegerPower10 = bigIntegerPower10.shiftLeft(i3);
                    }
                    BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerValueOf.divideAndRemainder(bigIntegerPower10);
                    long jLongValue = bigIntegerArrDivideAndRemainder[0].longValue();
                    int iSignum = bigIntegerArrDivideAndRemainder[1].signum();
                    int i4 = (-1076) - i3;
                    if (9 - Long.numberOfLeadingZeros(jLongValue) >= i4) {
                        return ((double) i) * Math.scalb(((long) iSignum) | jLongValue, i3);
                    }
                    long jSignum = (jLongValue >> i4) | ((long) Long.signum(jLongValue & ((1 << i4) - 1))) | ((long) iSignum);
                    d = i;
                    dScalb = Math.scalb(jSignum, -1076);
                }
                return d * dScalb;
            }
            d2 = i;
            d3 = Double.POSITIVE_INFINITY;
        }
        return d2 * d3;
    }

    public static float floatValue(int i, long j, int i2) {
        float f;
        float fScalb;
        long jNumberOfLeadingZeros = ((long) (64 - Long.numberOfLeadingZeros(j))) - ((long) Math.ceil(((double) i2) * 3.321928094887362d));
        if (jNumberOfLeadingZeros < -151) {
            f = i;
            fScalb = 0.0f;
        } else if (jNumberOfLeadingZeros > 129) {
            f = i;
            fScalb = Float.POSITIVE_INFINITY;
        } else if (i2 < 0) {
            f = i;
            fScalb = BigInteger.valueOf(j).multiply(power10(-i2)).floatValue();
        } else {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
            int i3 = ((int) jNumberOfLeadingZeros) - 27;
            BigInteger bigIntegerPower10 = power10(i2);
            if (i3 <= 0) {
                bigIntegerValueOf = bigIntegerValueOf.shiftLeft(-i3);
            } else {
                bigIntegerPower10 = bigIntegerPower10.shiftLeft(i3);
            }
            BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerValueOf.divideAndRemainder(bigIntegerPower10);
            int iIntValue = bigIntegerArrDivideAndRemainder[0].intValue();
            int iSignum = bigIntegerArrDivideAndRemainder[1].signum();
            if (6 - Integer.numberOfLeadingZeros(iIntValue) >= (-151) - i3) {
                f = i;
                fScalb = Math.scalb(iSignum | iIntValue, i3);
            } else {
                f = i;
                fScalb = Math.scalb(iSignum | Integer.signum(((1 << r2) - 1) & iIntValue) | (iIntValue >> r2), -151);
            }
        }
        return f * fScalb;
    }
}
