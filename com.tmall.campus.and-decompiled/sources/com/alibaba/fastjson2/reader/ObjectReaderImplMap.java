package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JSONObject1O;
import com.alibaba.fastjson2.util.ReferenceKey;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplMap implements ObjectReader {
    public static final ObjectReaderImplMap INSTANCE = new ObjectReaderImplMap(null, HashMap.class, 77, HashMap.class, 0, null);
    public static final ObjectReaderImplMap INSTANCE_OBJECT = new ObjectReaderImplMap(null, JSONObject.class, -2622135058008237800L, JSONObject.class, 0, null);
    public final Function builder;
    public final boolean fastjson1x;
    public final long features;
    public final Type fieldType;
    public volatile boolean instanceError;
    public final Class instanceType;
    public Object mapSingleton;
    public final Class mapType;
    public final long mapTypeHash;

    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7  */
    /* JADX INFO: renamed from: of */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ObjectReader m1921of(Type type, Class cls, long j) {
        Type genericSuperclass;
        Class superclass;
        Class cls2;
        Function function;
        String name;
        Function singleMapBuilder;
        Function function2;
        if ("".equals(cls.getSimpleName())) {
            superclass = cls.getSuperclass();
            genericSuperclass = type == null ? cls.getGenericSuperclass() : type;
        } else {
            genericSuperclass = type;
            superclass = cls;
        }
        String name2 = cls.getName();
        if (cls == Map.class || cls == AbstractMap.class || name2.equals("java.util.Collections$SingletonMap")) {
            cls2 = HashMap.class;
        } else if (name2.equals("java.util.Collections$UnmodifiableMap")) {
            cls2 = LinkedHashMap.class;
        } else {
            if (cls == ConcurrentMap.class) {
                superclass = ConcurrentHashMap.class;
            } else if (cls == ConcurrentNavigableMap.class) {
                superclass = ConcurrentSkipListMap.class;
            } else {
                String typeName = TypeUtils.getTypeName(cls);
                typeName.hashCode();
                if (typeName.equals("java.util.Collections$SynchronizedSortedMap")) {
                    cls2 = TreeMap.class;
                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplMap$$ExternalSyntheticLambda1
                        @Override // com.alibaba.fastjson2.function.Function
                        public final Object apply(Object obj) {
                            return Collections.synchronizedSortedMap((SortedMap) obj);
                        }
                    };
                } else if (typeName.equals("java.util.Collections$SynchronizedMap")) {
                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplMap$$ExternalSyntheticLambda0
                        @Override // com.alibaba.fastjson2.function.Function
                        public final Object apply(Object obj) {
                            return Collections.synchronizedMap((Map) obj);
                        }
                    };
                    cls2 = HashMap.class;
                }
                if (genericSuperclass instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                    if (actualTypeArguments.length == 2 && !"org.springframework.util.LinkedMultiValueMap".equals(cls2.getName())) {
                        Type type2 = actualTypeArguments[0];
                        Type type3 = actualTypeArguments[1];
                        if (type2 == String.class && type3 == String.class && function == null) {
                            return new ObjectReaderImplMapString(cls, cls2, j);
                        }
                        return new ObjectReaderImplMapTyped(cls, cls2, type2, type3, 0L, function);
                    }
                }
                if (genericSuperclass == null && j == 0) {
                    if (cls != HashMap.class && cls2 == HashMap.class) {
                        return INSTANCE;
                    }
                    if (cls == JSONObject.class && cls2 == JSONObject.class) {
                        return INSTANCE_OBJECT;
                    }
                }
                name = cls2.getName();
                if (name.equals("com.alibaba.fastjson.JSONObject")) {
                    if (name.equals("java.util.Collections$EmptyMap")) {
                        return new ObjectReaderImplMap(cls2, j, Collections.EMPTY_MAP);
                    }
                    if (name.equals("kotlin.collections.EmptyMap")) {
                        try {
                            Field field = cls2.getField("INSTANCE");
                            if (!field.isAccessible()) {
                                field.setAccessible(true);
                            }
                            return new ObjectReaderImplMap(cls2, j, field.get(null));
                        } catch (IllegalAccessException e) {
                            e = e;
                            throw new IllegalStateException("Failed to get singleton of " + cls2, e);
                        } catch (NoSuchFieldException e2) {
                            e = e2;
                            throw new IllegalStateException("Failed to get singleton of " + cls2, e);
                        }
                    }
                    if (cls2 == JSONObject1O.class) {
                        singleMapBuilder = JSONFactory.getBuilderJSONObject1x();
                        cls2 = LinkedHashMap.class;
                    } else if (name2.equals("java.util.Collections$UnmodifiableMap")) {
                        singleMapBuilder = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplMap$$ExternalSyntheticLambda2
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return Collections.unmodifiableMap((Map) obj);
                            }
                        };
                    } else if (name2.equals("java.util.Collections$SingletonMap")) {
                        singleMapBuilder = new SingleMapBuilder();
                    }
                    function2 = singleMapBuilder;
                    return new ObjectReaderImplMap(genericSuperclass, cls, cls2, j, function2);
                }
                cls2 = HashMap.class;
                function2 = function;
                return new ObjectReaderImplMap(genericSuperclass, cls, cls2, j, function2);
            }
            cls2 = superclass;
        }
        function = null;
        if (genericSuperclass instanceof ParameterizedType) {
        }
        if (genericSuperclass == null) {
            if (cls != HashMap.class) {
            }
            if (cls == JSONObject.class) {
                return INSTANCE_OBJECT;
            }
        }
        name = cls2.getName();
        if (name.equals("com.alibaba.fastjson.JSONObject")) {
        }
        function2 = function;
        return new ObjectReaderImplMap(genericSuperclass, cls, cls2, j, function2);
    }

    public ObjectReaderImplMap(Class cls, long j, Object obj) {
        this(cls, cls, cls, j, null);
        this.mapSingleton = obj;
    }

    public ObjectReaderImplMap(Type type, Class cls, Class cls2, long j, Function function) {
        this(type, cls, Fnv.hashCode64(TypeUtils.getTypeName(cls)), cls2, j, function);
    }

    public ObjectReaderImplMap(Type type, Class cls, long j, Class cls2, long j2, Function function) {
        this.fieldType = type;
        this.mapType = cls;
        this.mapTypeHash = j;
        this.instanceType = cls2;
        this.features = j2;
        this.builder = function;
        this.fastjson1x = cls != null && cls.getName().equals("com.alibaba.fastjson.JSONObject");
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.mapType;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Function getBuildFunction() {
        return this.builder;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        Class cls = this.instanceType;
        if (cls == HashMap.class) {
            return new HashMap();
        }
        if (cls == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (cls == JSONObject.class) {
            return new JSONObject();
        }
        Object obj = this.mapSingleton;
        if (obj != null) {
            return obj;
        }
        String name = cls.getName();
        if (name.equals("java.util.ImmutableCollections$Map1")) {
            return new HashMap();
        }
        if (name.equals("java.util.ImmutableCollections$MapN")) {
            return new LinkedHashMap();
        }
        try {
            return this.instanceType.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create map error : " + this.instanceType);
        }
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Map map, long j) {
        if (this.mapType.isInstance(map)) {
            return map;
        }
        if (this.mapType == JSONObject.class) {
            return new JSONObject(map);
        }
        Map map2 = (Map) createInstance(j);
        map2.putAll(map);
        if (this.fastjson1x) {
            return JSONFactory.createJSONObject1(map2);
        }
        Function function = this.builder;
        return function != null ? function.apply(map2) : map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00f7 A[EDGE_INSN: B:113:0x00f7->B:47:0x00f7 BREAK  A[LOOP:0: B:45:0x00ef->B:107:0x01f1], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        JSONException jSONException;
        Map map;
        Map map2;
        Map jSONObject;
        int i;
        byte type2;
        Object any;
        Object obj2;
        Object obj3;
        Object obj4;
        Object any2;
        ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.mapType, this.mapTypeHash, this.features | j);
        if (objectReaderCheckAutoType != null && objectReaderCheckAutoType != this) {
            return objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        if (jSONReader.nextIfNull()) {
            return null;
        }
        jSONReader.nextIfMatch((byte) -90);
        long jFeatures = jSONReader.features(j);
        Supplier<Map> objectSupplier = jSONReader.context.getObjectSupplier();
        if (this.mapType == null && objectSupplier != null) {
            jSONObject = objectSupplier.get();
        } else {
            Class cls = this.instanceType;
            if (cls == HashMap.class) {
                jSONObject = new HashMap();
            } else if (cls == LinkedHashMap.class) {
                jSONObject = new LinkedHashMap();
            } else if (cls == JSONObject.class) {
                jSONObject = new JSONObject();
            } else if (cls != null && cls.getName().equals("java.util.Collections$EmptyMap")) {
                jSONObject = Collections.EMPTY_MAP;
            } else {
                if (this.instanceError) {
                    jSONException = null;
                    map = null;
                } else {
                    try {
                        map = (Map) this.instanceType.newInstance();
                        jSONException = null;
                    } catch (IllegalAccessException | InstantiationException unused) {
                        this.instanceError = true;
                        jSONException = new JSONException(jSONReader.info("create map error " + this.instanceType));
                        map = null;
                    }
                }
                if (this.instanceError && Map.class.isAssignableFrom(this.instanceType.getSuperclass())) {
                    try {
                        map = (Map) this.instanceType.getSuperclass().newInstance();
                        jSONException = null;
                    } catch (IllegalAccessException | InstantiationException unused2) {
                        if (jSONException == null) {
                            jSONException = new JSONException(jSONReader.info("create map error " + this.instanceType));
                        }
                    }
                }
                if (jSONException != null) {
                    throw jSONException;
                }
                map2 = map;
                i = 0;
                while (true) {
                    type2 = jSONReader.getType();
                    if (type2 != -91) {
                        break;
                    }
                    if (type2 >= 73) {
                        any = jSONReader.readFieldName();
                    } else if (jSONReader.nextIfMatch((byte) -109)) {
                        String string = jSONReader.readString();
                        ReferenceKey referenceKey = new ReferenceKey(i);
                        jSONReader.addResolveTask(map2, referenceKey, JSONPath.m1906of(string));
                        obj2 = referenceKey;
                        if (!jSONReader.isReference()) {
                            String reference = jSONReader.readReference();
                            if ("..".equals(reference)) {
                                map2.put(obj2, map2);
                            } else {
                                jSONReader.addResolveTask(map2, obj2, JSONPath.m1906of(reference));
                                map2.put(obj2, null);
                            }
                        } else {
                            byte type3 = jSONReader.getType();
                            if (type3 < 73 || type3 > 125) {
                                if (type3 == -110) {
                                    obj3 = obj2;
                                    ObjectReader objectReaderCheckAutoType2 = jSONReader.checkAutoType(Object.class, 0L, this.features | j);
                                    if (objectReaderCheckAutoType2 != null) {
                                        any2 = objectReaderCheckAutoType2.readJSONBObject(jSONReader, null, obj3, j);
                                    } else {
                                        any2 = jSONReader.readAny();
                                    }
                                } else {
                                    obj3 = obj2;
                                    if (type3 == -79) {
                                        any2 = Boolean.TRUE;
                                        jSONReader.next();
                                    } else if (type3 == -80) {
                                        any2 = Boolean.FALSE;
                                        jSONReader.next();
                                    } else if (type3 == -109) {
                                        String reference2 = jSONReader.readReference();
                                        if ("..".equals(reference2)) {
                                            obj4 = obj3;
                                            any2 = map2;
                                        } else {
                                            obj4 = obj3;
                                            jSONReader.addResolveTask(map2, obj4, JSONPath.m1906of(reference2));
                                            any2 = null;
                                        }
                                    } else {
                                        obj4 = obj3;
                                        if (type3 == -90) {
                                            any2 = jSONReader.readObject();
                                        } else if (type3 >= -108 && type3 <= -92) {
                                            any2 = jSONReader.readArray();
                                        } else {
                                            any2 = jSONReader.readAny();
                                        }
                                    }
                                }
                                obj4 = obj3;
                            } else {
                                any2 = jSONReader.readString();
                                obj4 = obj2;
                            }
                            if (any2 != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & jFeatures) == 0) {
                                map2.put(obj4, any2);
                            }
                        }
                        i++;
                    } else {
                        any = jSONReader.readAny();
                    }
                    obj2 = any;
                    if (!jSONReader.isReference()) {
                    }
                    i++;
                }
                jSONReader.next();
                if (!this.fastjson1x) {
                    return JSONFactory.createJSONObject1(map2);
                }
                Function function = this.builder;
                return function != null ? function.apply(map2) : map2;
            }
        }
        map2 = jSONObject;
        i = 0;
        while (true) {
            type2 = jSONReader.getType();
            if (type2 != -91) {
            }
            i++;
        }
        jSONReader.next();
        if (!this.fastjson1x) {
        }
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Map map;
        Class cls;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, j);
        }
        if (jSONReader.nextIfNull()) {
            return null;
        }
        JSONReader.Context context = jSONReader.context;
        Supplier<Map> objectSupplier = context.getObjectSupplier();
        if (objectSupplier != null && ((cls = this.mapType) == null || cls == JSONObject.class || "com.alibaba.fastjson.JSONObject".equals(cls.getName()))) {
            map = objectSupplier.get();
        } else {
            map = (Map) createInstance(context.features | j);
        }
        if (jSONReader.isString() && !jSONReader.isTypeRedirect()) {
            String string = jSONReader.readString();
            if (!string.isEmpty()) {
                JSONReader jSONReaderM1909of = JSONReader.m1909of(string, jSONReader.getContext());
                try {
                    jSONReaderM1909of.read(map, j);
                    jSONReaderM1909of.close();
                } catch (Throwable th) {
                    if (jSONReaderM1909of != null) {
                        try {
                            jSONReaderM1909of.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        } else {
            jSONReader.read(map, j);
        }
        jSONReader.nextIfComma();
        if (this.fastjson1x) {
            return JSONFactory.createJSONObject1(map);
        }
        Function function = this.builder;
        return function != null ? function.apply(map) : map;
    }

    public static final class SingleMapBuilder implements Function<Map, Map> {
        @Override // com.alibaba.fastjson2.function.Function
        public Map apply(Map map) {
            Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
            return Collections.singletonMap(entry.getKey(), entry.getValue());
        }
    }
}
