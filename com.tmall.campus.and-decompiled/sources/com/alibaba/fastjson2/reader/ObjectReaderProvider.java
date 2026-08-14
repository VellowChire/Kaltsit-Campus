package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.annotation.JSONBuilder;
import com.alibaba.fastjson2.annotation.JSONCreator;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.Consumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.IntFunction;
import com.alibaba.fastjson2.function.LongFunction;
import com.alibaba.fastjson2.function.impl.StringToAny;
import com.alibaba.fastjson2.function.impl.ToAny;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JdbcSupport$DateReader;
import com.alibaba.fastjson2.util.JdbcSupport$TimeReader;
import com.alibaba.fastjson2.util.JdbcSupport$TimestampReader;
import com.alibaba.fastjson2.util.MapMultiValueType;
import com.alibaba.fastjson2.util.MultiType;
import com.alibaba.fastjson2.util.ParameterizedTypeImpl;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.sql.DataSource;
import javax.sql.RowSet;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderProvider {
    public static ObjectReaderCachePair readerCache;
    public long[] acceptHashCodes;
    public JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler;
    public Consumer<Class> autoTypeHandler;
    public final LRUAutoTypeCache autoTypeList;
    public final ConcurrentMap<Type, ObjectReader> cache = new ConcurrentHashMap();
    public final ConcurrentMap<Type, ObjectReader> cacheFieldBased = new ConcurrentHashMap();
    public final ObjectReaderCreator creator;
    public long[] denyHashCodes;
    public final ConcurrentMap<Long, ObjectReader> hashCache;
    public final ConcurrentMap<Class, Class> mixInCache;
    public ConcurrentMap<Type, Map<Type, Function>> typeConverts;

    public static /* synthetic */ Object lambda$buildInitTypeConverts$0(Object obj) {
        return obj;
    }

    public static /* synthetic */ Object lambda$buildInitTypeConverts$1(Object obj) {
        return obj;
    }

    public static class ObjectReaderCachePair {
        public final long hashCode;
        public volatile int missCount;
        public final ObjectReader reader;

        public ObjectReaderCachePair(long j, ObjectReader objectReader) {
            this.hashCode = j;
            this.reader = objectReader;
        }
    }

    public void registerIfAbsent(long j, ObjectReader objectReader) {
        this.hashCache.put(Long.valueOf(j), objectReader);
    }

    public Class getMixIn(Class cls) {
        return this.mixInCache.get(cls);
    }

    public ObjectReaderCreator getCreator() {
        return this.creator;
    }

    public ObjectReaderProvider() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.hashCache = concurrentHashMap;
        this.mixInCache = new ConcurrentHashMap();
        this.autoTypeList = new LRUAutoTypeCache(1024);
        this.denyHashCodes = new long[]{-9164606388214699518L, -8754006975464705441L, -8720046426850100497L, -8649961213709896794L, -8614556368991373401L, -8382625455832334425L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149130139291498841L, -6149093380703242441L, -6088208984980396913L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5767141746063564198L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4836620931940850535L, -4733542790109620528L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3967588558552655563L, -3935185854875733362L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1650485814983027158L, -1589194880214235129L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -803541446955902575L, -731978084025273882L, -666475508176557463L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 744602970950881621L, 823641066473609950L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1268707909007641340L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3058452313624178956L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3740226159580918099L, 3794316665763266033L, 3977090344859527316L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4215053018660518963L, 4241163808635564644L, 4254584350247334433L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5120543992130540564L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5916409771425455946L, 5944107969236155580L, 6007332606592876737L, 6090377589998869205L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6800727078373023163L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7164889056054194741L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8064026652676081192L, 8389032537095247355L, 8488266005336625107L, 8537233257283452655L, 8735538376409180149L, 8838294710098435315L, 8861402923078831179L, 9140390920032557669L, 9140416208800006522L, 9144212112462101475L};
        this.acceptHashCodes = new long[]{-6293031534589903644L};
        concurrentHashMap.put(20315L, ObjectArrayReader.INSTANCE);
        concurrentHashMap.put(-4834614249632438472L, ObjectReaderImplString.INSTANCE);
        concurrentHashMap.put(77L, ObjectReaderImplMap.INSTANCE);
        this.creator = ObjectReaderCreator.INSTANCE;
    }

    public Function getTypeConvert(Type type, Type type2) {
        ConcurrentMap<Type, Map<Type, Function>> concurrentMapBuildInitTypeConverts = this.typeConverts;
        if (concurrentMapBuildInitTypeConverts == null) {
            concurrentMapBuildInitTypeConverts = buildInitTypeConverts();
            this.typeConverts = concurrentMapBuildInitTypeConverts;
        }
        Map<Type, Function> map = concurrentMapBuildInitTypeConverts.get(type);
        if (map == null) {
            return null;
        }
        return map.get(type2);
    }

    public static ConcurrentMap<Type, Map<Type, Function>> buildInitTypeConverts() {
        int i;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        registerTypeConvert(concurrentHashMap, Character.class, Character.TYPE, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda0
            @Override // com.alibaba.fastjson2.function.Function
            public final Object apply(Object obj) {
                return ObjectReaderProvider.lambda$buildInitTypeConverts$0(obj);
            }
        });
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Number.class, Float.class, Double.class, BigInteger.class, BigDecimal.class, AtomicInteger.class, AtomicLong.class};
        ToAny toAny = new ToAny(Boolean.class, null);
        int i2 = 0;
        while (true) {
            if (i2 >= 12) {
                break;
            }
            registerTypeConvert(concurrentHashMap, clsArr[i2], Boolean.class, toAny);
            i2++;
        }
        ToAny toAny2 = new ToAny(Boolean.class, Boolean.FALSE);
        for (int i3 = 0; i3 < 12; i3++) {
            registerTypeConvert(concurrentHashMap, clsArr[i3], Boolean.TYPE, toAny2);
        }
        ToAny toAny3 = new ToAny(String.class);
        for (int i4 = 0; i4 < 12; i4++) {
            registerTypeConvert(concurrentHashMap, clsArr[i4], String.class, toAny3);
        }
        Class<BigDecimal> cls = BigDecimal.class;
        ToAny toAny4 = new ToAny(cls);
        for (int i5 = 0; i5 < 12; i5++) {
            registerTypeConvert(concurrentHashMap, clsArr[i5], cls, toAny4);
        }
        Class<BigInteger> cls2 = BigInteger.class;
        ToAny toAny5 = new ToAny(cls2);
        for (int i6 = 0; i6 < 12; i6++) {
            registerTypeConvert(concurrentHashMap, clsArr[i6], cls2, toAny5);
        }
        ToAny toAny6 = new ToAny(Byte.class);
        for (int i7 = 0; i7 < 12; i7++) {
            registerTypeConvert(concurrentHashMap, clsArr[i7], Byte.class, toAny6);
        }
        ToAny toAny7 = new ToAny(Byte.class, (byte) 0);
        for (int i8 = 0; i8 < 12; i8++) {
            registerTypeConvert(concurrentHashMap, clsArr[i8], Byte.TYPE, toAny7);
        }
        ToAny toAny8 = new ToAny(Short.class);
        for (int i9 = 0; i9 < 12; i9++) {
            registerTypeConvert(concurrentHashMap, clsArr[i9], Short.class, toAny8);
        }
        ToAny toAny9 = new ToAny(Short.class, (short) 0);
        int i10 = 0;
        for (i = 12; i10 < i; i = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i10], Short.TYPE, toAny9);
            i10++;
        }
        Class<Integer> cls3 = Integer.class;
        ToAny toAny10 = new ToAny(cls3);
        int i11 = 0;
        for (int i12 = 12; i11 < i12; i12 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i11], cls3, toAny10);
            i11++;
        }
        ToAny toAny11 = new ToAny(cls3, 0);
        int i13 = 0;
        for (int i14 = 12; i13 < i14; i14 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i13], Integer.TYPE, toAny11);
            i13++;
            cls2 = cls2;
        }
        Class<BigInteger> cls4 = cls2;
        Class<Long> cls5 = Long.class;
        ToAny toAny12 = new ToAny(cls5);
        int i15 = 0;
        for (int i16 = 12; i15 < i16; i16 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i15], cls5, toAny12);
            i15++;
        }
        ToAny toAny13 = new ToAny(cls5, 0L);
        int i17 = 0;
        for (int i18 = 12; i17 < i18; i18 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i17], Long.TYPE, toAny13);
            i17++;
            cls = cls;
        }
        Class<BigDecimal> cls6 = cls;
        ToAny toAny14 = new ToAny(Float.class);
        int i19 = 0;
        for (int i20 = 12; i19 < i20; i20 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i19], Float.class, toAny14);
            i19++;
        }
        ToAny toAny15 = new ToAny(Float.class, Float.valueOf(0.0f));
        int i21 = 0;
        while (i21 < 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i21], Float.TYPE, toAny15);
            i21++;
            cls5 = cls5;
        }
        Class<Long> cls7 = cls5;
        ToAny toAny16 = new ToAny(Double.class);
        int i22 = 0;
        for (int i23 = 12; i22 < i23; i23 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i22], Double.class, toAny16);
            i22++;
        }
        ToAny toAny17 = new ToAny(Double.class, Double.valueOf(0.0d));
        int i24 = 0;
        for (int i25 = 12; i24 < i25; i25 = 12) {
            registerTypeConvert(concurrentHashMap, clsArr[i24], Double.TYPE, toAny17);
            i24++;
            cls3 = cls3;
        }
        Class<Integer> cls8 = cls3;
        ToAny toAny18 = new ToAny(Number.class, Double.valueOf(0.0d));
        for (int i26 = 0; i26 < 12; i26++) {
            registerTypeConvert(concurrentHashMap, clsArr[i26], Number.class, toAny18);
        }
        Class cls9 = Character.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls9, new StringToAny(cls9, '0'));
        Class cls10 = Boolean.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls10, new StringToAny(cls10, Boolean.FALSE));
        Class cls11 = Float.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls11, new StringToAny(cls11, Float.valueOf(0.0f)));
        Class cls12 = Double.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls12, new StringToAny(cls12, Double.valueOf(0.0d)));
        Class cls13 = Byte.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls13, new StringToAny(cls13, (byte) 0));
        Class cls14 = Short.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls14, new StringToAny(cls14, (short) 0));
        Class cls15 = Integer.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls15, new StringToAny(cls15, 0));
        Class cls16 = Long.TYPE;
        registerTypeConvert(concurrentHashMap, String.class, cls16, new StringToAny(cls16, 0L));
        registerTypeConvert(concurrentHashMap, String.class, Character.class, new StringToAny(Character.class, null));
        registerTypeConvert(concurrentHashMap, String.class, Boolean.class, new StringToAny(Boolean.class, null));
        registerTypeConvert(concurrentHashMap, String.class, Double.class, new StringToAny(Double.class, null));
        registerTypeConvert(concurrentHashMap, String.class, Float.class, new StringToAny(Float.class, null));
        registerTypeConvert(concurrentHashMap, String.class, Byte.class, new StringToAny(Byte.class, null));
        registerTypeConvert(concurrentHashMap, String.class, Short.class, new StringToAny(Short.class, null));
        registerTypeConvert(concurrentHashMap, String.class, cls8, new StringToAny(cls8, null));
        registerTypeConvert(concurrentHashMap, String.class, cls7, new StringToAny(cls7, null));
        registerTypeConvert(concurrentHashMap, String.class, cls6, new StringToAny(cls6, null));
        registerTypeConvert(concurrentHashMap, String.class, cls4, new StringToAny(cls4, null));
        registerTypeConvert(concurrentHashMap, String.class, Number.class, new StringToAny(cls6, null));
        registerTypeConvert(concurrentHashMap, String.class, Collection.class, new StringToAny(Collection.class, null));
        registerTypeConvert(concurrentHashMap, String.class, List.class, new StringToAny(List.class, null));
        registerTypeConvert(concurrentHashMap, String.class, JSONArray.class, new StringToAny(JSONArray.class, null));
        registerTypeConvert(concurrentHashMap, Boolean.class, cls10, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda1
            @Override // com.alibaba.fastjson2.function.Function
            public final Object apply(Object obj) {
                return ObjectReaderProvider.lambda$buildInitTypeConverts$1(obj);
            }
        });
        registerTypeConvert(concurrentHashMap, String.class, UUID.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda2
            @Override // com.alibaba.fastjson2.function.Function
            public final Object apply(Object obj) {
                return ObjectReaderProvider.lambda$buildInitTypeConverts$2(obj);
            }
        });
        return concurrentHashMap;
    }

    public static /* synthetic */ Object lambda$buildInitTypeConverts$2(Object obj) {
        if (obj == null || "null".equals(obj) || "".equals(obj)) {
            return null;
        }
        return UUID.fromString((String) obj);
    }

    public static Function registerTypeConvert(ConcurrentMap<Type, Map<Type, Function>> concurrentMap, Type type, Type type2, Function function) {
        Map<Type, Function> map = concurrentMap.get(type);
        if (map == null) {
            concurrentMap.put(type, new ConcurrentHashMap());
            map = concurrentMap.get(type);
        }
        return map.put(type2, function);
    }

    public ObjectReader getObjectReader(long j) {
        ObjectReaderCachePair objectReaderCachePair = readerCache;
        if (objectReaderCachePair != null) {
            if (objectReaderCachePair.hashCode == j) {
                return objectReaderCachePair.reader;
            }
            int i = objectReaderCachePair.missCount;
            objectReaderCachePair.missCount = i + 1;
            if (i > 16) {
                readerCache = null;
            }
        }
        ObjectReader objectReader = this.hashCache.get(new Long(j));
        if (objectReader != null && readerCache == null) {
            readerCache = new ObjectReaderCachePair(j, objectReader);
        }
        return objectReader;
    }

    public ObjectReader getObjectReader(String str, Class<?> cls, long j) {
        Class<?> clsCheckAutoType = checkAutoType(str, cls, j);
        if (clsCheckAutoType == null) {
            return null;
        }
        ObjectReader objectReader = getObjectReader(clsCheckAutoType, (j & JSONReader.Feature.FieldBased.mask) != 0);
        if (clsCheckAutoType != cls) {
            registerIfAbsent(Fnv.hashCode64(str), objectReader);
        }
        return objectReader;
    }

    public final void afterAutoType(String str, Class cls) {
        Consumer<Class> consumer = this.autoTypeHandler;
        if (consumer != null) {
            consumer.accept(cls);
        }
        synchronized (this.autoTypeList) {
            this.autoTypeList.put(str, new Date());
        }
    }

    public Class<?> checkAutoType(String str, Class<?> cls, long j) {
        Class<?> clsLoadClass;
        Class<?> clsApply;
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler = this.autoTypeBeforeHandler;
        if (autoTypeBeforeHandler != null && (clsApply = autoTypeBeforeHandler.apply(str, cls, j)) != null) {
            afterAutoType(str, clsApply);
            return clsApply;
        }
        int length = str.length();
        if (length >= 192) {
            throw new JSONException("autoType is not support. " + str);
        }
        if (str.charAt(0) == '[') {
            checkAutoType(str.substring(1), null, j);
        }
        if (cls != null && cls.getName().equals(str)) {
            afterAutoType(str, cls);
            return cls;
        }
        boolean z = (JSONReader.Feature.SupportAutoType.mask & j) != 0;
        long j2 = 1099511628211L;
        long j3 = -3750763034362895579L;
        if (z) {
            long j4 = -3750763034362895579L;
            int i = 0;
            while (i < length) {
                char cCharAt = str.charAt(i);
                int i2 = length;
                if (cCharAt == '$') {
                    cCharAt = '.';
                }
                long j5 = (j4 ^ ((long) cCharAt)) * 1099511628211L;
                if (Arrays.binarySearch(this.acceptHashCodes, j5) >= 0 && (clsLoadClass = TypeUtils.loadClass(str)) != null) {
                    if (cls != null && !cls.isAssignableFrom(clsLoadClass)) {
                        throw new JSONException("type not match. " + str + " -> " + cls.getName());
                    }
                    afterAutoType(str, clsLoadClass);
                    return clsLoadClass;
                }
                if (Arrays.binarySearch(this.denyHashCodes, j5) >= 0 && TypeUtils.getMapping(str) == null) {
                    throw new JSONException("autoType is not support. " + str);
                }
                i++;
                j4 = j5;
                length = i2;
            }
        }
        int i3 = length;
        if (!z) {
            int i4 = 0;
            while (i4 < i3) {
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '$') {
                    cCharAt2 = '.';
                }
                long j6 = (j3 ^ ((long) cCharAt2)) * j2;
                if (Arrays.binarySearch(this.denyHashCodes, j6) >= 0) {
                    throw new JSONException("autoType is not support. " + str);
                }
                if (Arrays.binarySearch(this.acceptHashCodes, j6) >= 0) {
                    Class<?> clsLoadClass2 = TypeUtils.loadClass(str);
                    if (clsLoadClass2 != null && cls != null && !cls.isAssignableFrom(clsLoadClass2)) {
                        throw new JSONException("type not match. " + str + " -> " + cls.getName());
                    }
                    afterAutoType(str, clsLoadClass2);
                    return clsLoadClass2;
                }
                i4++;
                j3 = j6;
                j2 = 1099511628211L;
            }
        }
        if (!z) {
            return null;
        }
        Class<?> mapping = TypeUtils.getMapping(str);
        if (mapping != null) {
            if (cls != null && cls != Object.class && mapping != HashMap.class && !cls.isAssignableFrom(mapping)) {
                throw new JSONException("type not match. " + str + " -> " + cls.getName());
            }
            afterAutoType(str, mapping);
            return mapping;
        }
        Class<?> clsLoadClass3 = TypeUtils.loadClass(str);
        if (clsLoadClass3 != null) {
            if (ClassLoader.class.isAssignableFrom(clsLoadClass3) || DataSource.class.isAssignableFrom(clsLoadClass3) || RowSet.class.isAssignableFrom(clsLoadClass3)) {
                throw new JSONException("autoType is not support. " + str);
            }
            if (cls != null) {
                if (cls.isAssignableFrom(clsLoadClass3)) {
                    afterAutoType(str, clsLoadClass3);
                    return clsLoadClass3;
                }
                if ((j & JSONReader.Feature.IgnoreAutoTypeNotMatch.mask) != 0) {
                    return cls;
                }
                throw new JSONException("type not match. " + str + " -> " + cls.getName());
            }
        }
        afterAutoType(str, clsLoadClass3);
        return clsLoadClass3;
    }

    public ObjectReader getObjectReader(Type type) {
        return getObjectReader(type, false);
    }

    public ObjectReader getObjectReader(Type type, boolean z) {
        ObjectReader objectReader;
        ObjectReader objectReader2;
        ObjectReader objectReader3;
        ObjectReader objectReaderPut;
        if (type == null) {
            type = Object.class;
        }
        if (z) {
            objectReader = this.cacheFieldBased.get(type);
        } else {
            objectReader = this.cache.get(type);
        }
        boolean z2 = true;
        if (objectReader == null && (type instanceof WildcardType)) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                objectReader = (z ? this.cacheFieldBased : this.cache).get(upperBounds[0]);
            }
        }
        if (objectReader != null) {
            return objectReader;
        }
        ObjectReader objectReaderModule = getObjectReaderModule(type);
        if (objectReaderModule != null) {
            if (z) {
                objectReaderPut = this.cacheFieldBased.put(type, objectReaderModule);
            } else {
                objectReaderPut = this.cache.put(type, objectReaderModule);
            }
            return objectReaderPut != null ? objectReaderPut : objectReaderModule;
        }
        if (type instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable) type).getBounds();
            if (bounds.length > 0) {
                Type type2 = bounds[0];
                if ((type2 instanceof Class) && (objectReader3 = getObjectReader(type2, z)) != null) {
                    ObjectReader previousObjectReader = getPreviousObjectReader(z, type, objectReader3);
                    return previousObjectReader != null ? previousObjectReader : objectReader3;
                }
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (rawType instanceof Class) {
                Class cls = (Class) rawType;
                Class superclass = cls;
                while (true) {
                    if (superclass == Object.class) {
                        z2 = false;
                        break;
                    }
                    if (superclass.getTypeParameters().length > 0) {
                        break;
                    }
                    superclass = superclass.getSuperclass();
                }
                if ((actualTypeArguments.length == 0 || !z2) && (objectReader2 = getObjectReader(cls, z)) != null) {
                    ObjectReader previousObjectReader2 = getPreviousObjectReader(z, type, objectReader2);
                    return previousObjectReader2 != null ? previousObjectReader2 : objectReader2;
                }
            }
        }
        ObjectReader objectReaderCreateObjectReader = getCreator().createObjectReader(TypeUtils.getMapping(type), type, z, this);
        ObjectReader previousObjectReader3 = getPreviousObjectReader(z, type, objectReaderCreateObjectReader);
        return previousObjectReader3 != null ? previousObjectReader3 : objectReaderCreateObjectReader;
    }

    public final ObjectReader getPreviousObjectReader(boolean z, Type type, ObjectReader objectReader) {
        if (z) {
            return this.cacheFieldBased.put(type, objectReader);
        }
        return this.cache.put(type, objectReader);
    }

    public static final class LRUAutoTypeCache extends LinkedHashMap<String, Date> {
        private final int maxSize;

        public LRUAutoTypeCache(int i) {
            super(16, 0.75f, false);
            this.maxSize = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Date> entry) {
            return size() > this.maxSize;
        }
    }

    public void getBeanInfo(final BeanInfo beanInfo, final Class<?> cls) {
        Class cls2 = this.mixInCache.get(cls);
        if (cls2 != null && cls2 != cls) {
            beanInfo.mixIn = true;
            for (Annotation annotation : cls2.getDeclaredAnnotations()) {
                if (annotation.annotationType() == JSONType.class) {
                    getBeanInfo1x(beanInfo, annotation);
                }
            }
            BeanUtils.staticMethod(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda18
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$getBeanInfo$5(beanInfo, cls, (Method) obj);
                }
            });
            BeanUtils.constructor(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda19
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$getBeanInfo$6(beanInfo, cls, (Constructor) obj);
                }
            });
        }
        Class<? super Object> cls3 = null;
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class && superclass != Enum.class; superclass = superclass.getSuperclass()) {
            BeanInfo beanInfo2 = new BeanInfo();
            getBeanInfo(beanInfo2, superclass);
            Class<?>[] clsArr = beanInfo2.seeAlso;
            if (clsArr != null) {
                int length = clsArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        cls3 = superclass;
                        break;
                    } else if (clsArr[i] == cls) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        if (cls3 != null) {
            getBeanInfo(beanInfo, cls3);
        }
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        for (Annotation annotation2 : declaredAnnotations) {
            if (annotation2.annotationType() == JSONType.class) {
                getBeanInfo1x(beanInfo, annotation2);
            }
        }
        for (Annotation annotation3 : declaredAnnotations) {
            String name = annotation3.annotationType().getName();
            if (name.equals("kotlin.Metadata")) {
                beanInfo.f79101kotlin = true;
            } else if (name.equals("com.alibaba.fastjson.annotation.JSONType")) {
                getBeanInfo1x(beanInfo, annotation3);
            }
        }
        BeanUtils.staticMethod(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda20
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$getBeanInfo$7(beanInfo, cls, (Method) obj);
            }
        });
        BeanUtils.constructor(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda21
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$getBeanInfo$8(beanInfo, cls, (Constructor) obj);
            }
        });
        if (beanInfo.creatorConstructor == null && (beanInfo.readerFeatures & JSONReader.Feature.FieldBased.mask) == 0 && beanInfo.f79101kotlin) {
            BeanUtils.getKotlinConstructor(cls, beanInfo);
            beanInfo.createParameterNames = BeanUtils.getKotlinConstructorParameters(cls);
        }
    }

    public final /* synthetic */ void lambda$getBeanInfo$5(BeanInfo beanInfo, Class cls, Method method) {
        getCreator(beanInfo, (Class<?>) cls, method);
    }

    public final /* synthetic */ void lambda$getBeanInfo$6(BeanInfo beanInfo, Class cls, Constructor constructor) {
        getCreator(beanInfo, (Class<?>) cls, constructor);
    }

    public final /* synthetic */ void lambda$getBeanInfo$7(BeanInfo beanInfo, Class cls, Method method) {
        getCreator(beanInfo, (Class<?>) cls, method);
    }

    public final /* synthetic */ void lambda$getBeanInfo$8(BeanInfo beanInfo, Class cls, Constructor constructor) {
        getCreator(beanInfo, (Class<?>) cls, constructor);
    }

    public void getBeanInfo1x(final BeanInfo beanInfo, final Annotation annotation) {
        BeanUtils.annotationMethods(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda24
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$getBeanInfo1x$9(annotation, beanInfo, (Method) obj);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void lambda$getBeanInfo1x$9(Annotation annotation, BeanInfo beanInfo, Method method) {
        Object objInvoke;
        byte b;
        String name = method.getName();
        int i = 0;
        try {
            objInvoke = method.invoke(annotation, new Object[0]);
            switch (name) {
                case "seeAlso":
                    Class<?>[] clsArr = (Class[]) objInvoke;
                    if (clsArr.length != 0) {
                        beanInfo.seeAlso = clsArr;
                        beanInfo.seeAlsoNames = new String[clsArr.length];
                        while (i < clsArr.length) {
                            Class<?> cls = clsArr[i];
                            BeanInfo beanInfo2 = new BeanInfo();
                            processSeeAlsoAnnotation(beanInfo2, cls);
                            String simpleName = beanInfo2.typeName;
                            if (simpleName == null || simpleName.isEmpty()) {
                                simpleName = cls.getSimpleName();
                            }
                            beanInfo.seeAlsoNames[i] = simpleName;
                            i++;
                        }
                        beanInfo.readerFeatures |= JSONReader.Feature.SupportAutoType.mask;
                        return;
                    }
                    return;
                case "seeAlsoDefault":
                    Class cls2 = (Class) objInvoke;
                    if (cls2 != Void.class) {
                        beanInfo.seeAlsoDefault = cls2;
                        break;
                    }
                    break;
                case "typeKey":
                    break;
                case "typeName":
                    String str = (String) objInvoke;
                    if (str.isEmpty()) {
                        return;
                    }
                    beanInfo.typeName = str;
                    return;
                case "naming":
                    beanInfo.namingStrategy = ((Enum) objInvoke).name();
                    return;
                case "ignores":
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length > 0) {
                        beanInfo.ignores = strArr;
                        return;
                    }
                    return;
                case "orders":
                    String[] strArr2 = (String[]) objInvoke;
                    if (strArr2.length != 0) {
                        beanInfo.orders = strArr2;
                        return;
                    }
                    return;
                case "deserializer":
                    Class cls3 = (Class) objInvoke;
                    if (ObjectReader.class.isAssignableFrom(cls3)) {
                        beanInfo.deserializer = cls3;
                        return;
                    }
                    return;
                case "parseFeatures":
                    for (Enum r0 : (Enum[]) objInvoke) {
                        String strName = r0.name();
                        switch (strName.hashCode()) {
                            case -1604251670:
                                b = strName.equals("TrimStringFieldValue") ? (byte) 3 : (byte) -1;
                                break;
                            case -894003883:
                                if (strName.equals("SupportArrayToBean")) {
                                    b = 1;
                                    break;
                                }
                                break;
                            case -200815016:
                                if (strName.equals("SupportAutoType")) {
                                    b = 0;
                                    break;
                                }
                                break;
                            case 2005790178:
                                if (strName.equals("InitStringFieldAsEmpty")) {
                                    b = 2;
                                    break;
                                }
                                break;
                            default:
                                break;
                        }
                        if (b == 0) {
                            beanInfo.readerFeatures |= JSONReader.Feature.SupportAutoType.mask;
                        } else if (b == 1) {
                            beanInfo.readerFeatures |= JSONReader.Feature.SupportArrayToBean.mask;
                        } else if (b == 2) {
                            beanInfo.readerFeatures |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                        }
                    }
                    return;
                case "deserializeFeatures":
                    JSONReader.Feature[] featureArr = (JSONReader.Feature[]) objInvoke;
                    while (i < featureArr.length) {
                        beanInfo.readerFeatures |= featureArr[i].mask;
                        i++;
                    }
                    return;
                case "builder":
                    Class<?> cls4 = (Class) objInvoke;
                    if (cls4 == Void.TYPE || cls4 == Void.class) {
                        return;
                    }
                    beanInfo.builder = cls4;
                    Annotation[] declaredAnnotations = cls4.getDeclaredAnnotations();
                    int length = declaredAnnotations.length;
                    while (i < length) {
                        Annotation annotation2 = declaredAnnotations[i];
                        Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
                        if (clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONPOJOBuilder")) {
                            getBeanInfo1xJSONPOJOBuilder(beanInfo, cls4, annotation2, clsAnnotationType);
                        } else {
                            JSONBuilder jSONBuilder = (JSONBuilder) BeanUtils.findAnnotation(cls4, JSONBuilder.class);
                            if (jSONBuilder != null) {
                                beanInfo.buildMethod = BeanUtils.buildMethod(cls4, jSONBuilder.buildMethod());
                                String strWithPrefix = jSONBuilder.withPrefix();
                                if (!strWithPrefix.isEmpty()) {
                                    beanInfo.builderWithPrefix = strWithPrefix;
                                }
                            }
                        }
                        i++;
                    }
                    if (beanInfo.buildMethod == null) {
                        beanInfo.buildMethod = BeanUtils.buildMethod(cls4, "build");
                    }
                    if (beanInfo.buildMethod == null) {
                        beanInfo.buildMethod = BeanUtils.buildMethod(cls4, AtomString.ATOM_EXT_create);
                        return;
                    }
                    return;
                case "deserializeUsing":
                    Class cls5 = (Class) objInvoke;
                    if (ObjectReader.class.isAssignableFrom(cls5)) {
                        beanInfo.deserializer = cls5;
                        return;
                    }
                    return;
                case "autoTypeBeforeHandler":
                case "autoTypeCheckHandler":
                    Class<? extends JSONReader.AutoTypeBeforeHandler> cls6 = (Class) objInvoke;
                    if (JSONReader.AutoTypeBeforeHandler.class.isAssignableFrom(cls6)) {
                        beanInfo.autoTypeBeforeHandler = cls6;
                        return;
                    }
                    return;
                default:
                    return;
            }
            String str2 = (String) objInvoke;
            if (str2.isEmpty()) {
                return;
            }
            beanInfo.typeKey = str2;
        } catch (Throwable unused) {
        }
    }

    public final void processSeeAlsoAnnotation(BeanInfo beanInfo, Class<?> cls) {
        Class cls2 = this.mixInCache.get(cls);
        if (cls2 != null && cls2 != cls) {
            beanInfo.mixIn = true;
            processSeeAlsoAnnotation(beanInfo, cls2.getDeclaredAnnotations());
        }
        processSeeAlsoAnnotation(beanInfo, cls.getDeclaredAnnotations());
    }

    public final void processSeeAlsoAnnotation(final BeanInfo beanInfo, Annotation[] annotationArr) {
        for (final Annotation annotation : annotationArr) {
            BeanUtils.annotationMethods(annotation.annotationType(), new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda26
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    ObjectReaderProvider.lambda$processSeeAlsoAnnotation$10(annotation, beanInfo, (Method) obj);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$processSeeAlsoAnnotation$10(Annotation annotation, BeanInfo beanInfo, Method method) {
        String name = method.getName();
        try {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            if (name.equals("typeName")) {
                String str = (String) objInvoke;
                if (str.isEmpty()) {
                    return;
                }
                beanInfo.typeName = str;
            }
        } catch (Throwable unused) {
        }
    }

    public void getFieldInfo(FieldInfo fieldInfo, Class cls, Constructor constructor, int i, Annotation[][] annotationArr) {
        Class cls2;
        Constructor declaredConstructor;
        Annotation[] annotationArr2 = null;
        if (cls != null && (cls2 = this.mixInCache.get(cls)) != null && cls2 != cls) {
            try {
                declaredConstructor = cls2.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                processAnnotation(fieldInfo, declaredConstructor.getParameterAnnotations()[i]);
            }
        }
        if (annotationArr == null) {
            annotationArr = constructor.getParameterAnnotations();
        }
        if (annotationArr.length != constructor.getParameterTypes().length) {
            i--;
        }
        if (i >= 0 && i < annotationArr.length) {
            annotationArr2 = annotationArr[i];
        }
        if (annotationArr2 == null || annotationArr2.length <= 0) {
            return;
        }
        processAnnotation(fieldInfo, annotationArr2);
    }

    public void getFieldInfo(FieldInfo fieldInfo, Class cls, Method method, int i) {
        Class cls2;
        Method method2;
        if (cls != null && (cls2 = this.mixInCache.get(cls)) != null && cls2 != cls) {
            try {
                method2 = cls2.getMethod(method.getName(), method.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                method2 = null;
            }
            if (method2 != null) {
                processAnnotation(fieldInfo, method2.getParameterAnnotations()[i]);
            }
        }
        processAnnotation(fieldInfo, method.getParameterAnnotations()[i]);
    }

    public void getFieldInfo(FieldInfo fieldInfo, Class cls, Field field) {
        Class cls2;
        Field declaredField;
        if (cls != null && (cls2 = this.mixInCache.get(cls)) != null && cls2 != cls) {
            try {
                declaredField = cls2.getDeclaredField(field.getName());
            } catch (Exception unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                getFieldInfo(fieldInfo, cls2, declaredField);
            }
        }
        Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
        if (declaredAnnotations.length > 0) {
            processAnnotation(fieldInfo, declaredAnnotations);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0076 A[PHI: r5
  0x0076: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:32:0x006a, B:34:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void getFieldInfo(FieldInfo fieldInfo, Class cls, Method method) {
        String str;
        String str2;
        char cCharAt;
        char cCharAt2;
        Method declaredMethod;
        Method method2;
        Method method3;
        String name = method.getName();
        String str3 = null;
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            if (superclass != Object.class && superclass != null && (method3 = BeanUtils.getMethod(superclass, method)) != null) {
                getFieldInfo(fieldInfo, superclass, method3);
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (cls2 != Serializable.class && (method2 = BeanUtils.getMethod(cls2, method)) != null && superclass != null) {
                    getFieldInfo(fieldInfo, superclass, method2);
                }
            }
            Class cls3 = this.mixInCache.get(cls);
            if (cls3 != null && cls3 != cls) {
                try {
                    declaredMethod = cls3.getDeclaredMethod(name, method.getParameterTypes());
                } catch (Exception unused) {
                    declaredMethod = null;
                }
                if (declaredMethod != null) {
                    getFieldInfo(fieldInfo, cls3, declaredMethod);
                }
            }
        }
        String strName = null;
        for (Annotation annotation : method.getDeclaredAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            JSONField jSONField = (JSONField) BeanUtils.findAnnotation(annotation, JSONField.class);
            if (jSONField != null) {
                getFieldInfo(fieldInfo, jSONField);
                strName = jSONField.name();
                if (jSONField != annotation) {
                    if (clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONField")) {
                        processJSONField1x(fieldInfo, annotation);
                    }
                }
            }
        }
        if (name.startsWith("set", 0)) {
            str = BeanUtils.setterName(name, (String) null);
        } else {
            str = BeanUtils.getterName(name, null);
        }
        String str4 = str;
        if (str4.length() <= 1 || (cCharAt = str4.charAt(0)) < 'A' || cCharAt > 'Z' || (cCharAt2 = str4.charAt(1)) < 'A' || cCharAt2 > 'Z' || !(strName == null || strName.isEmpty())) {
            str2 = null;
        } else {
            char[] charArray = str4.toCharArray();
            charArray[0] = (char) (charArray[0] + ' ');
            str3 = new String(charArray);
            charArray[1] = (char) (charArray[1] + ' ');
            str2 = new String(charArray);
        }
        BeanUtils.getFieldInfo(cls, fieldInfo, this, str4, str3, str2);
        if (str3 != null && fieldInfo.fieldName == null && fieldInfo.alternateNames == null) {
            fieldInfo.alternateNames = new String[]{str3, str2};
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void processAnnotation(FieldInfo fieldInfo, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            JSONField jSONField = (JSONField) BeanUtils.findAnnotation(annotation, JSONField.class);
            if (jSONField != null) {
                getFieldInfo(fieldInfo, jSONField);
                if (jSONField != annotation) {
                    if (clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONField")) {
                        processJSONField1x(fieldInfo, annotation);
                    }
                }
            }
        }
    }

    public final void processJSONField1x(final FieldInfo fieldInfo, final Annotation annotation) {
        BeanUtils.annotationMethods(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda17
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                ObjectReaderProvider.lambda$processJSONField1x$11(annotation, fieldInfo, (Method) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void lambda$processJSONField1x$11(Annotation annotation, FieldInfo fieldInfo, Method method) {
        Object objInvoke;
        byte b;
        String name = method.getName();
        try {
            objInvoke = method.invoke(annotation, new Object[0]);
            switch (name) {
                case "name":
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        fieldInfo.fieldName = str;
                        break;
                    }
                    break;
                case "format":
                    String str2 = (String) objInvoke;
                    if (!str2.isEmpty()) {
                        String strTrim = str2.trim();
                        if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                            strTrim = strTrim.replaceAll("T", "'T'");
                        }
                        fieldInfo.format = strTrim;
                        break;
                    }
                    break;
                case "label":
                    String str3 = (String) objInvoke;
                    if (!str3.isEmpty()) {
                        fieldInfo.label = str3;
                        break;
                    }
                    break;
                case "defaultValue":
                    String str4 = (String) objInvoke;
                    if (!str4.isEmpty()) {
                        fieldInfo.defaultValue = str4;
                        break;
                    }
                    break;
                case "alternateNames":
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        if (fieldInfo.alternateNames == null) {
                            fieldInfo.alternateNames = strArr;
                        } else {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            linkedHashSet.addAll(Arrays.asList(strArr));
                            linkedHashSet.addAll(Arrays.asList(fieldInfo.alternateNames));
                            fieldInfo.alternateNames = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                        }
                        break;
                    }
                    break;
                case "ordinal":
                    Integer num = (Integer) objInvoke;
                    if (num.intValue() != 0) {
                        fieldInfo.ordinal = num.intValue();
                        break;
                    }
                    break;
                case "deserialize":
                    if (!((Boolean) objInvoke).booleanValue()) {
                        fieldInfo.ignore = true;
                        break;
                    }
                    break;
                case "parseFeatures":
                    for (Enum r0 : (Enum[]) objInvoke) {
                        String strName = r0.name();
                        int iHashCode = strName.hashCode();
                        if (iHashCode != -894003883) {
                            if (iHashCode != -200815016) {
                                b = (iHashCode == 2005790178 && strName.equals("InitStringFieldAsEmpty")) ? (byte) 2 : (byte) -1;
                            } else if (strName.equals("SupportAutoType")) {
                                b = 0;
                            }
                        } else if (strName.equals("SupportArrayToBean")) {
                            b = 1;
                        }
                        if (b == 0) {
                            fieldInfo.features |= JSONReader.Feature.SupportAutoType.mask;
                        } else if (b == 1) {
                            fieldInfo.features |= JSONReader.Feature.SupportArrayToBean.mask;
                        } else if (b == 2) {
                            fieldInfo.features |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                        }
                    }
                    break;
                case "deserializeUsing":
                    Class<?> cls = (Class) objInvoke;
                    if (ObjectReader.class.isAssignableFrom(cls)) {
                        fieldInfo.readUsing = cls;
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public final void getFieldInfo(FieldInfo fieldInfo, JSONField jSONField) {
        if (jSONField == null) {
            return;
        }
        String strName = jSONField.name();
        if (!strName.isEmpty()) {
            fieldInfo.fieldName = strName;
        }
        String str = jSONField.format();
        if (!str.isEmpty()) {
            String strTrim = str.trim();
            if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
                strTrim = strTrim.replaceAll("T", "'T'");
            }
            fieldInfo.format = strTrim;
        }
        String strLabel = jSONField.label();
        if (!strLabel.isEmpty()) {
            fieldInfo.label = strLabel.trim();
        }
        String strDefaultValue = jSONField.defaultValue();
        if (!strDefaultValue.isEmpty()) {
            fieldInfo.defaultValue = strDefaultValue;
        }
        String strLocale = jSONField.locale();
        if (!strLocale.isEmpty()) {
            String[] strArrSplit = strLocale.split("_");
            if (strArrSplit.length == 2) {
                fieldInfo.locale = new Locale(strArrSplit[0], strArrSplit[1]);
            }
        }
        String[] strArrAlternateNames = jSONField.alternateNames();
        if (strArrAlternateNames.length != 0) {
            if (fieldInfo.alternateNames == null) {
                fieldInfo.alternateNames = strArrAlternateNames;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Collections.addAll(linkedHashSet, strArrAlternateNames);
                linkedHashSet.addAll(Arrays.asList(fieldInfo.alternateNames));
                fieldInfo.alternateNames = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
            }
        }
        if (!fieldInfo.ignore) {
            fieldInfo.ignore = !jSONField.deserialize();
        }
        for (JSONReader.Feature feature : jSONField.deserializeFeatures()) {
            fieldInfo.features |= feature.mask;
        }
        int iOrdinal = jSONField.ordinal();
        if (iOrdinal != 0) {
            fieldInfo.ordinal = iOrdinal;
        }
        if (jSONField.value()) {
            fieldInfo.features |= 281474976710656L;
        }
        if (jSONField.unwrapped()) {
            fieldInfo.features |= 562949953421312L;
        }
        if (jSONField.required()) {
            fieldInfo.required = true;
        }
        Class<?> clsDeserializeUsing = jSONField.deserializeUsing();
        if (ObjectReader.class.isAssignableFrom(clsDeserializeUsing)) {
            fieldInfo.readUsing = clsDeserializeUsing;
        }
    }

    public final void getBeanInfo1xJSONPOJOBuilder(final BeanInfo beanInfo, final Class<?> cls, final Annotation annotation, Class<? extends Annotation> cls2) {
        BeanUtils.annotationMethods(cls2, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda25
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                ObjectReaderProvider.lambda$getBeanInfo1xJSONPOJOBuilder$12(annotation, beanInfo, cls, (Method) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void lambda$getBeanInfo1xJSONPOJOBuilder$12(Annotation annotation, BeanInfo beanInfo, Class cls, Method method) {
        byte b;
        try {
            String name = method.getName();
            int iHashCode = name.hashCode();
            if (iHashCode != 2068281583) {
                b = (iHashCode == 2092901112 && name.equals("withPrefix")) ? (byte) 1 : (byte) -1;
            } else if (name.equals("buildMethod")) {
                b = 0;
            }
            if (b == 0) {
                beanInfo.buildMethod = BeanUtils.buildMethod(cls, (String) method.invoke(annotation, new Object[0]));
            } else {
                if (b != 1) {
                    return;
                }
                String str = (String) method.invoke(annotation, new Object[0]);
                if (str.isEmpty()) {
                    return;
                }
                beanInfo.builderWithPrefix = str;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[PHI: r3
  0x002e: PHI (r3v2 boolean) = (r3v1 boolean), (r3v7 boolean) binds: [B:8:0x001f, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void getCreator(final BeanInfo beanInfo, Class<?> cls, Constructor constructor) {
        Constructor<?> declaredConstructor;
        if (cls.isEnum()) {
            return;
        }
        boolean z = false;
        for (final Annotation annotation : constructor.getDeclaredAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            JSONCreator jSONCreator = (JSONCreator) BeanUtils.findAnnotation(annotation, JSONCreator.class);
            if (jSONCreator != null) {
                String[] strArrParameterNames = jSONCreator.parameterNames();
                if (strArrParameterNames.length != 0) {
                    beanInfo.createParameterNames = strArrParameterNames;
                }
                z = true;
                if (jSONCreator != annotation) {
                    String name = clsAnnotationType.getName();
                    if (name.equals("com.alibaba.fastjson.annotation.JSONCreator") || name.equals("com.alibaba.fastjson2.annotation.JSONCreator")) {
                        BeanUtils.annotationMethods(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda22
                            @Override // com.alibaba.fastjson2.function.Consumer
                            public final void accept(Object obj) {
                                ObjectReaderProvider.lambda$getCreator$13(annotation, beanInfo, (Method) obj);
                            }
                        });
                        z = true;
                    }
                }
            }
        }
        if (z) {
            try {
                declaredConstructor = cls.getDeclaredConstructor(constructor.getParameterTypes());
            } catch (NoSuchMethodException unused) {
                declaredConstructor = null;
            }
            if (declaredConstructor != null) {
                beanInfo.creatorConstructor = declaredConstructor;
            }
        }
    }

    public static /* synthetic */ void lambda$getCreator$13(Annotation annotation, BeanInfo beanInfo, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, new Object[0]);
                if (strArr.length != 0) {
                    beanInfo.createParameterNames = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void getCreator(final BeanInfo beanInfo, Class<?> cls, Method method) {
        if (method.getDeclaringClass() == Enum.class) {
            return;
        }
        String name = method.getName();
        if (cls.isEnum() && name.equals(AtomString.ATOM_values)) {
            return;
        }
        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
        int length = declaredAnnotations.length;
        Method declaredMethod = null;
        int i = 0;
        JSONCreator jSONCreator = null;
        boolean z = false;
        while (i < length) {
            final Annotation annotation = declaredAnnotations[i];
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            JSONCreator jSONCreator2 = (JSONCreator) BeanUtils.findAnnotation(annotation, JSONCreator.class);
            if (jSONCreator2 != annotation && clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONCreator")) {
                BeanUtils.annotationMethods(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda23
                    @Override // com.alibaba.fastjson2.function.Consumer
                    public final void accept(Object obj) {
                        ObjectReaderProvider.lambda$getCreator$14(annotation, beanInfo, (Method) obj);
                    }
                });
                z = true;
            }
            i++;
            jSONCreator = jSONCreator2;
        }
        if (jSONCreator != null) {
            String[] strArrParameterNames = jSONCreator.parameterNames();
            if (strArrParameterNames.length != 0) {
                beanInfo.createParameterNames = strArrParameterNames;
            }
        } else if (!z) {
            return;
        }
        try {
            declaredMethod = cls.getDeclaredMethod(name, method.getParameterTypes());
        } catch (NoSuchMethodException unused) {
        }
        if (declaredMethod != null) {
            beanInfo.createMethod = declaredMethod;
        }
    }

    public static /* synthetic */ void lambda$getCreator$14(Annotation annotation, BeanInfo beanInfo, Method method) {
        try {
            String name = method.getName();
            if (name.hashCode() == 1117066527 && name.equals("parameterNames")) {
                String[] strArr = (String[]) method.invoke(annotation, new Object[0]);
                if (strArr.length != 0) {
                    beanInfo.createParameterNames = strArr;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ObjectReader getObjectReaderModule(Type type) {
        String name;
        char c;
        char c2;
        byte b;
        if (type == String.class || type == CharSequence.class) {
            return ObjectReaderImplString.INSTANCE;
        }
        if (type == Character.TYPE || type == Character.class) {
            return ObjectReaderImplCharacter.INSTANCE;
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return ObjectReaderImplBoolean.INSTANCE;
        }
        if (type == Byte.TYPE || type == Byte.class) {
            return ObjectReaderImplByte.INSTANCE;
        }
        if (type == Short.TYPE || type == Short.class) {
            return ObjectReaderImplShort.INSTANCE;
        }
        Class<?> cls = Integer.TYPE;
        if (type == cls || type == Integer.class) {
            return ObjectReaderImplInteger.INSTANCE;
        }
        if (type == Long.TYPE || type == Long.class) {
            return ObjectReaderImplInt64.INSTANCE;
        }
        if (type == Float.TYPE || type == Float.class) {
            return ObjectReaderImplFloat.INSTANCE;
        }
        if (type == Double.TYPE || type == Double.class) {
            return ObjectReaderImplDouble.INSTANCE;
        }
        if (type == BigInteger.class) {
            return ObjectReaderImplBigInteger.INSTANCE;
        }
        if (type == BigDecimal.class) {
            return ObjectReaderImplBigDecimal.INSTANCE;
        }
        if (type == Number.class) {
            return ObjectReaderImplNumber.INSTANCE;
        }
        if (type == UUID.class) {
            return ObjectReaderImplUUID.INSTANCE;
        }
        if (type == AtomicBoolean.class) {
            return new ObjectReaderImplFromBoolean(AtomicBoolean.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda3
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return new AtomicBoolean(((Boolean) obj).booleanValue());
                }
            });
        }
        if (type == URI.class) {
            return new ObjectReaderImplFromString(URI.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda9
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return URI.create((String) obj);
                }
            });
        }
        if (type == Charset.class) {
            return new ObjectReaderImplFromString(Charset.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda10
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return Charset.forName((String) obj);
                }
            });
        }
        if (type == File.class) {
            return new ObjectReaderImplFromString(File.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda11
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return ObjectReaderProvider.lambda$getObjectReaderModule$16((String) obj);
                }
            });
        }
        if (type == URL.class) {
            return new ObjectReaderImplFromString(URL.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda12
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return ObjectReaderProvider.lambda$getObjectReaderModule$17((String) obj);
                }
            });
        }
        if (type == Pattern.class) {
            return new ObjectReaderImplFromString(Pattern.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda13
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return Pattern.compile((String) obj);
                }
            });
        }
        if (type == SimpleDateFormat.class) {
            return new ObjectReaderImplFromString(SimpleDateFormat.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda8
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return new SimpleDateFormat((String) obj);
                }
            });
        }
        if (type == Class.class) {
            return ObjectReaderImplClass.INSTANCE;
        }
        if (type == Method.class) {
            return new ObjectReaderImplMethod();
        }
        if (type == Field.class) {
            return new ObjectReaderImplField();
        }
        if (type == Type.class) {
            return ObjectReaderImplClass.INSTANCE;
        }
        boolean z = type instanceof Class;
        if (z) {
            name = ((Class) type).getName();
        } else {
            name = "";
        }
        if (type == Map.class || type == AbstractMap.class) {
            return ObjectReaderImplMap.m1921of(null, (Class) type, 0L);
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return typedMap((Class) type, ConcurrentHashMap.class, null, Object.class);
        }
        if (type == ConcurrentNavigableMap.class || type == ConcurrentSkipListMap.class) {
            return typedMap((Class) type, ConcurrentSkipListMap.class, null, Object.class);
        }
        if (type == SortedMap.class || type == NavigableMap.class || type == TreeMap.class) {
            return typedMap((Class) type, TreeMap.class, null, Object.class);
        }
        if (type == Calendar.class) {
            return ObjectReaderImplCalendar.INSTANCE;
        }
        if (type == Date.class) {
            return ObjectReaderImplDate.INSTANCE;
        }
        if (type == Locale.class) {
            return ObjectReaderImplLocale.INSTANCE;
        }
        if (type == Currency.class) {
            return ObjectReaderImplCurrency.INSTANCE;
        }
        if (type == ZoneId.class) {
            return new ObjectReaderImplFromString(ZoneId.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda14
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return ZoneId.m1931of((String) obj);
                }
            });
        }
        if (type == TimeZone.class) {
            return new ObjectReaderImplFromString(TimeZone.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda15
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return TimeZone.getTimeZone((String) obj);
                }
            });
        }
        if (type == char[].class) {
            return ObjectReaderImplCharValueArray.INSTANCE;
        }
        if (type == float[].class) {
            return ObjectReaderImplFloatValueArray.INSTANCE;
        }
        if (type == double[].class) {
            return ObjectReaderImplDoubleValueArray.INSTANCE;
        }
        if (type == boolean[].class) {
            return ObjectReaderImplBoolValueArray.INSTANCE;
        }
        if (type == byte[].class) {
            return ObjectReaderImplInt8ValueArray.INSTANCE;
        }
        if (type == short[].class) {
            return ObjectReaderImplInt16ValueArray.INSTANCE;
        }
        if (type == int[].class) {
            return ObjectReaderImplInt32ValueArray.INSTANCE;
        }
        if (type == long[].class) {
            return ObjectReaderImplInt64ValueArray.INSTANCE;
        }
        if (type == Byte[].class) {
            return ObjectReaderImplInt8Array.INSTANCE;
        }
        if (type == Short[].class) {
            return ObjectReaderImplInt16Array.INSTANCE;
        }
        if (type == Integer[].class) {
            return ObjectReaderImplInt32Array.INSTANCE;
        }
        if (type == Long[].class) {
            return ObjectReaderImplInt64Array.INSTANCE;
        }
        if (type == Float[].class) {
            return ObjectReaderImplFloatArray.INSTANCE;
        }
        if (type == Double[].class) {
            return ObjectReaderImplDoubleArray.INSTANCE;
        }
        if (type == Number[].class) {
            return ObjectReaderImplNumberArray.INSTANCE;
        }
        if (type == String[].class) {
            return ObjectReaderImplStringArray.INSTANCE;
        }
        if (type == AtomicInteger.class) {
            return new ObjectReaderImplFromInt(AtomicInteger.class, new IntFunction() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda16
                @Override // com.alibaba.fastjson2.function.IntFunction
                public final Object apply(int i) {
                    return new AtomicInteger(i);
                }
            });
        }
        if (type == AtomicLong.class) {
            return new ObjectReaderImplFromLong(AtomicLong.class, new LongFunction() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda4
                @Override // com.alibaba.fastjson2.function.LongFunction
                public final Object apply(long j) {
                    return new AtomicLong(j);
                }
            });
        }
        if (type == AtomicIntegerArray.class) {
            return new ObjectReaderImplInt32ValueArray(AtomicIntegerArray.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda5
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return new AtomicIntegerArray((int[]) obj);
                }
            });
        }
        if (type == AtomicLongArray.class) {
            return new ObjectReaderImplInt64ValueArray(AtomicLongArray.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda6
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj) {
                    return new AtomicLongArray((long[]) obj);
                }
            });
        }
        if (type == AtomicReference.class) {
            return ObjectReaderImplAtomicReference.INSTANCE;
        }
        if (type instanceof MultiType) {
            return new ObjectArrayReaderMultiType((MultiType) type);
        }
        if (type instanceof MapMultiValueType) {
            return new ObjectReaderImplMapMultiValueType((MapMultiValueType) type);
        }
        if (type == StringBuffer.class || type == StringBuilder.class) {
            try {
                Class cls2 = (Class) type;
                return new ObjectReaderImplValue(cls2, String.class, String.class, 0L, null, null, cls2.getConstructor(String.class), null, null);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
        if (type == Iterable.class || type == Collection.class || type == List.class || type == AbstractCollection.class || type == AbstractList.class || type == ArrayList.class) {
            return ObjectReaderImplList.m1920of(type, null, 0L);
        }
        if (type == Queue.class || type == Deque.class || type == AbstractSequentialList.class || type == LinkedList.class) {
            return ObjectReaderImplList.m1920of(type, null, 0L);
        }
        if (type == Set.class || type == AbstractSet.class || type == EnumSet.class) {
            return ObjectReaderImplList.m1920of(type, null, 0L);
        }
        if (type == NavigableSet.class || type == SortedSet.class) {
            return ObjectReaderImplList.m1920of(type, null, 0L);
        }
        if (type != ConcurrentLinkedQueue.class && type != ConcurrentSkipListSet.class && type != LinkedHashSet.class && type != HashSet.class) {
            String str = name;
            if (type != TreeSet.class && type != CopyOnWriteArrayList.class) {
                if (type == ObjectReaderImplList.CLASS_EMPTY_SET || type == ObjectReaderImplList.CLASS_EMPTY_LIST || type == ObjectReaderImplList.CLASS_SINGLETON || type == ObjectReaderImplList.CLASS_SINGLETON_LIST || type == ObjectReaderImplList.CLASS_ARRAYS_LIST || type == ObjectReaderImplList.CLASS_UNMODIFIABLE_COLLECTION || type == ObjectReaderImplList.CLASS_UNMODIFIABLE_LIST || type == ObjectReaderImplList.CLASS_UNMODIFIABLE_SET) {
                    return ObjectReaderImplList.m1920of(type, null, 0L);
                }
                if (type == TypeUtils.CLASS_SINGLE_SET) {
                    return ObjectReaderImplList.m1920of(type, null, 0L);
                }
                if (type == Object.class || type == Cloneable.class || type == Closeable.class || type == Serializable.class || type == Comparable.class) {
                    return ObjectReaderImplObject.INSTANCE;
                }
                if (type == Map.Entry.class) {
                    return new ObjectReaderImplMapEntry(null, null);
                }
                if (z) {
                    Class cls3 = (Class) type;
                    if (Map.class.isAssignableFrom(cls3)) {
                        return ObjectReaderImplMap.m1921of(null, cls3, 0L);
                    }
                    if (Collection.class.isAssignableFrom(cls3)) {
                        return ObjectReaderImplList.m1920of(cls3, cls3, 0L);
                    }
                    if (cls3.isArray()) {
                        if (cls3.getComponentType() == Object.class) {
                            return ObjectArrayReader.INSTANCE;
                        }
                        return new ObjectArrayTypedReader(cls3);
                    }
                    ObjectReaderCreator objectReaderCreator = JSONFactory.defaultObjectReaderProvider.creator;
                    if (cls3 == StackTraceElement.class) {
                        try {
                            Class<?>[] clsArr = new Class[4];
                            try {
                                clsArr[0] = String.class;
                                clsArr[1] = String.class;
                                clsArr[2] = String.class;
                                try {
                                    clsArr[3] = cls;
                                    Constructor constructor = cls3.getConstructor(clsArr);
                                    c = 4;
                                    try {
                                        String[] strArr = new String[4];
                                        strArr[0] = "className";
                                        strArr[1] = "methodName";
                                        strArr[2] = "fileName";
                                        c2 = 3;
                                        try {
                                            strArr[3] = AtomString.ATOM_lineNumber;
                                            return objectReaderCreator.createObjectReaderNoneDefaultConstructor(constructor, strArr);
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable unused2) {
                                        c2 = 3;
                                    }
                                } catch (Throwable unused3) {
                                    c2 = 3;
                                    c = 4;
                                }
                            } catch (Throwable unused4) {
                                c = 4;
                            }
                        } catch (Throwable unused5) {
                            c = 4;
                        }
                    } else {
                        c = 4;
                        c2 = 3;
                    }
                }
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Type rawType = parameterizedType.getRawType();
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    if (actualTypeArguments.length == 2) {
                        Type type2 = actualTypeArguments[0];
                        Type type3 = actualTypeArguments[1];
                        if (rawType == Map.class || rawType == AbstractMap.class || rawType == HashMap.class) {
                            return typedMap((Class) rawType, HashMap.class, type2, type3);
                        }
                        if (rawType == ConcurrentMap.class || rawType == ConcurrentHashMap.class) {
                            return typedMap((Class) rawType, ConcurrentHashMap.class, type2, type3);
                        }
                        if (rawType == ConcurrentNavigableMap.class || rawType == ConcurrentSkipListMap.class) {
                            return typedMap((Class) rawType, ConcurrentSkipListMap.class, type2, type3);
                        }
                        if (rawType == LinkedHashMap.class || rawType == TreeMap.class) {
                            Class cls4 = (Class) rawType;
                            return typedMap(cls4, cls4, type2, type3);
                        }
                        if (rawType == Map.Entry.class) {
                            return new ObjectReaderImplMapEntry(type2, type3);
                        }
                    }
                    if (actualTypeArguments.length == 1) {
                        Type type4 = actualTypeArguments[0];
                        Class<?> mapping = TypeUtils.getMapping(type4);
                        if (rawType == Iterable.class || rawType == Collection.class || rawType == List.class || rawType == AbstractCollection.class || rawType == AbstractList.class || rawType == ArrayList.class) {
                            if (mapping == String.class) {
                                return new ObjectReaderImplListStr((Class) rawType, ArrayList.class);
                            }
                            if (mapping == Long.class) {
                                return new ObjectReaderImplListInt64((Class) rawType, ArrayList.class);
                            }
                            return ObjectReaderImplList.m1920of(type, null, 0L);
                        }
                        if (rawType == Queue.class || rawType == Deque.class || rawType == AbstractSequentialList.class || rawType == LinkedList.class) {
                            if (mapping == String.class) {
                                return new ObjectReaderImplListStr((Class) rawType, LinkedList.class);
                            }
                            if (mapping == Long.class) {
                                return new ObjectReaderImplListInt64((Class) rawType, LinkedList.class);
                            }
                            return ObjectReaderImplList.m1920of(type, null, 0L);
                        }
                        if (rawType == Set.class || rawType == AbstractSet.class || rawType == EnumSet.class) {
                            if (mapping == String.class) {
                                return new ObjectReaderImplListStr((Class) rawType, HashSet.class);
                            }
                            if (mapping == Long.class) {
                                return new ObjectReaderImplListInt64((Class) rawType, HashSet.class);
                            }
                            return ObjectReaderImplList.m1920of(type, null, 0L);
                        }
                        if (rawType == NavigableSet.class || rawType == SortedSet.class) {
                            if (type4 == String.class) {
                                return new ObjectReaderImplListStr((Class) rawType, TreeSet.class);
                            }
                            if (mapping == Long.class) {
                                return new ObjectReaderImplListInt64((Class) rawType, TreeSet.class);
                            }
                            return ObjectReaderImplList.m1920of(type, null, 0L);
                        }
                        if (rawType == ConcurrentLinkedQueue.class || rawType == ConcurrentSkipListSet.class || rawType == LinkedHashSet.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == CopyOnWriteArrayList.class) {
                            if (type4 == String.class) {
                                Class cls5 = (Class) rawType;
                                return new ObjectReaderImplListStr(cls5, cls5);
                            }
                            if (mapping == Long.class) {
                                Class cls6 = (Class) rawType;
                                return new ObjectReaderImplListInt64(cls6, cls6);
                            }
                            return ObjectReaderImplList.m1920of(type, null, 0L);
                        }
                        if (rawType == AtomicReference.class) {
                            return new ObjectReaderImplAtomicReference(type4);
                        }
                        if (type4 instanceof WildcardType) {
                            return getObjectReaderModule(rawType);
                        }
                    }
                    return null;
                }
                if (type instanceof GenericArrayType) {
                    return new ObjectReaderImplGenericArray((GenericArrayType) type);
                }
                if (type instanceof WildcardType) {
                    Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                    if (upperBounds.length == 1) {
                        return getObjectReaderModule(upperBounds[0]);
                    }
                }
                if (type == ParameterizedType.class) {
                    return ObjectReaders.ofReflect(ParameterizedTypeImpl.class);
                }
                switch (str.hashCode()) {
                    case -1410806254:
                        b = !str.equals("java.util.JumboEnumSet") ? (byte) -1 : (byte) 0;
                        break;
                    case -720123389:
                        b = !str.equals("java.net.InetAddress") ? (byte) -1 : (byte) 1;
                        break;
                    case 1087757882:
                        b = !str.equals("java.sql.Date") ? (byte) -1 : (byte) 2;
                        break;
                    case 1088242009:
                        b = !str.equals("java.sql.Time") ? (byte) -1 : c2;
                        break;
                    case 1252880906:
                        b = !str.equals("java.sql.Timestamp") ? (byte) -1 : c;
                        break;
                    case 1539653772:
                        b = !str.equals("java.text.SimpleDateFormat") ? (byte) -1 : (byte) 5;
                        break;
                    case 1585284048:
                        b = !str.equals("java.net.InetSocketAddress") ? (byte) -1 : (byte) 6;
                        break;
                    case 1829465637:
                        b = !str.equals("java.util.RegularEnumSet") ? (byte) -1 : (byte) 7;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                    case 7:
                        return ObjectReaderImplList.m1920of(type, TypeUtils.getClass(type), 0L);
                    case 1:
                        return ObjectReaderImplValue.m1922of((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda7
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ObjectReaderProvider.lambda$getObjectReaderModule$20((String) obj);
                            }
                        });
                    case 2:
                        return new JdbcSupport$DateReader(null, null);
                    case 3:
                        return new JdbcSupport$TimeReader(null, null);
                    case 4:
                        return new JdbcSupport$TimestampReader(null, null);
                    case 5:
                        return ObjectReaderImplValue.m1922of((Class) type, String.class, new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderProvider$$ExternalSyntheticLambda8
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return new SimpleDateFormat((String) obj);
                            }
                        });
                    case 6:
                        return new ObjectReaderMisc((Class) type);
                    default:
                        return null;
                }
            }
        }
        return ObjectReaderImplList.m1920of(type, null, 0L);
    }

    public static /* synthetic */ File lambda$getObjectReaderModule$16(String str) {
        return new File(str);
    }

    public static /* synthetic */ URL lambda$getObjectReaderModule$17(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new JSONException("read URL error", e);
        }
    }

    public static /* synthetic */ InetAddress lambda$getObjectReaderModule$20(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e) {
            throw new JSONException("create address error", e);
        }
    }

    public static ObjectReader typedMap(Class cls, Class cls2, Type type, Type type2) {
        if ((type == null || type == String.class) && type2 == String.class) {
            return new ObjectReaderImplMapString(cls, cls2, 0L);
        }
        return new ObjectReaderImplMapTyped(cls, cls2, type, type2, 0L, null);
    }
}
