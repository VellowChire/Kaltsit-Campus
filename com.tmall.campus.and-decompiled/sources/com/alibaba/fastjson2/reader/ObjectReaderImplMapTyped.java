package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.ReferenceKey;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplMapTyped implements ObjectReader {
    public final Function builder;
    public final Constructor defaultConstructor;
    public final long features;
    public final Class instanceType;
    public ObjectReader keyObjectReader;
    public final Type keyType;
    public final Class mapType;
    public final Class valueClass;
    public ObjectReader valueObjectReader;
    public final Type valueType;

    public ObjectReaderImplMapTyped(Class cls, Class cls2, Type type, Type type2, long j, Function function) {
        Constructor<?> constructor = null;
        type = type == Object.class ? null : type;
        this.mapType = cls;
        this.instanceType = cls2;
        this.keyType = type;
        this.valueType = type2;
        this.valueClass = TypeUtils.getClass(type2);
        this.features = j;
        this.builder = function;
        Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
        int length = declaredConstructors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = declaredConstructors[i];
            if (constructor2.getParameterTypes().length == 0 && !Modifier.isPublic(constructor2.getModifiers())) {
                constructor2.setAccessible(true);
                constructor = constructor2;
                break;
            }
            i++;
        }
        this.defaultConstructor = constructor;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.mapType;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Map map, long j) {
        Map map2;
        Object string;
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        Class cls = this.instanceType;
        if (cls == Map.class || cls == HashMap.class) {
            map2 = new HashMap();
        } else {
            map2 = (Map) createInstance(j);
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Type type = this.keyType;
            if (type == null || type == String.class) {
                string = key.toString();
            } else {
                string = TypeUtils.cast(key, type);
            }
            if (value != null) {
                Class<?> cls2 = value.getClass();
                if (this.valueType == Object.class) {
                    continue;
                } else if (cls2 == JSONObject.class || cls2 == JSONFactory.getClassJSONObject1x()) {
                    if (this.valueObjectReader == null) {
                        this.valueObjectReader = objectReaderProvider.getObjectReader(this.valueType);
                    }
                    value = this.valueObjectReader.createInstance((JSONObject) value, j);
                } else if ((cls2 == JSONArray.class || cls2 == JSONFactory.getClassJSONArray1x()) && this.valueClass == List.class) {
                    if (this.valueObjectReader == null) {
                        this.valueObjectReader = objectReaderProvider.getObjectReader(this.valueType);
                    }
                    value = this.valueObjectReader.createInstance((JSONArray) value);
                } else {
                    Function typeConvert = objectReaderProvider.getTypeConvert(cls2, this.valueType);
                    if (typeConvert != null) {
                        value = typeConvert.apply(value);
                    } else if (value instanceof Map) {
                        Map map3 = (Map) value;
                        if (this.valueObjectReader == null) {
                            this.valueObjectReader = objectReaderProvider.getObjectReader(this.valueType);
                        }
                        try {
                            value = this.valueObjectReader.createInstance(map3, j);
                        } catch (Exception unused) {
                        }
                    } else if (value instanceof Collection) {
                        if (this.valueObjectReader == null) {
                            this.valueObjectReader = objectReaderProvider.getObjectReader(this.valueType);
                        }
                        value = this.valueObjectReader.createInstance((Collection) value);
                    } else if (!cls2.isInstance(value)) {
                        throw new JSONException("can not convert from " + cls2 + " to " + this.valueType);
                    }
                }
            }
            map2.put(string, value);
        }
        Function function = this.builder;
        return function != null ? function.apply(map2) : map2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        Class cls = this.instanceType;
        if (cls != null && !cls.isInterface()) {
            try {
                Constructor constructor = this.defaultConstructor;
                if (constructor != null) {
                    return constructor.newInstance(new Object[0]);
                }
                return this.instanceType.newInstance();
            } catch (Exception e) {
                throw new JSONException("create map error", e);
            }
        }
        return new HashMap();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        ObjectReader objectReaderCheckAutoType;
        Map map;
        Object fieldName;
        Object obj2;
        Object jSONBObject;
        Type type2;
        Function buildFunction = this.builder;
        if (jSONReader.getType() == -110) {
            objectReaderCheckAutoType = jSONReader.checkAutoType(this.mapType, 0L, this.features | j);
            if (objectReaderCheckAutoType != null && objectReaderCheckAutoType != this) {
                buildFunction = objectReaderCheckAutoType.getBuildFunction();
                if (!(objectReaderCheckAutoType instanceof ObjectReaderImplMap) && !(objectReaderCheckAutoType instanceof ObjectReaderImplMapTyped)) {
                    return objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
                }
            }
        } else {
            objectReaderCheckAutoType = null;
        }
        byte type3 = jSONReader.getType();
        if (type3 == -81) {
            jSONReader.next();
            return null;
        }
        if (type3 == -90) {
            jSONReader.next();
        }
        JSONReader.Context context = jSONReader.context;
        long j2 = j | context.features;
        if (objectReaderCheckAutoType != null) {
            map = (Map) objectReaderCheckAutoType.createInstance(j2);
        } else if (this.instanceType == HashMap.class) {
            map = new HashMap();
        } else {
            map = (Map) createInstance();
        }
        Map map2 = map;
        int i = 0;
        while (jSONReader.getType() != -91) {
            if (this.keyType == String.class || jSONReader.isString()) {
                fieldName = jSONReader.readFieldName();
            } else if (jSONReader.isReference()) {
                String reference = jSONReader.readReference();
                fieldName = new ReferenceKey(i);
                jSONReader.addResolveTask(map2, fieldName, JSONPath.m1906of(reference));
            } else {
                if (this.keyObjectReader == null && (type2 = this.keyType) != null) {
                    this.keyObjectReader = jSONReader.getObjectReader(type2);
                }
                ObjectReader objectReader = this.keyObjectReader;
                if (objectReader == null) {
                    fieldName = jSONReader.readAny();
                } else {
                    fieldName = objectReader.readJSONBObject(jSONReader, null, null, j);
                }
            }
            Object obj3 = fieldName;
            if (jSONReader.isReference()) {
                String reference2 = jSONReader.readReference();
                if ("..".equals(reference2)) {
                    map2.put(obj3, map2);
                } else {
                    jSONReader.addResolveTask(map2, obj3, JSONPath.m1906of(reference2));
                    if (!(map2 instanceof ConcurrentMap)) {
                        map2.put(obj3, null);
                    }
                }
            } else if (jSONReader.nextIfNull()) {
                map2.put(obj3, null);
            } else {
                if (this.valueType == Object.class) {
                    jSONBObject = jSONReader.readAny();
                    obj2 = obj3;
                } else {
                    obj2 = obj3;
                    ObjectReader objectReaderCheckAutoType2 = jSONReader.checkAutoType(this.valueClass, 0L, j);
                    if (objectReaderCheckAutoType2 != null && objectReaderCheckAutoType2 != this) {
                        jSONBObject = objectReaderCheckAutoType2.readJSONBObject(jSONReader, this.valueType, obj2, j);
                    } else {
                        if (this.valueObjectReader == null) {
                            this.valueObjectReader = context.provider.getObjectReader(this.valueType, (JSONReader.Feature.FieldBased.mask & j2) != 0);
                        }
                        jSONBObject = this.valueObjectReader.readJSONBObject(jSONReader, this.valueType, obj2, j);
                    }
                }
                if (jSONBObject != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) == 0) {
                    map2.put(obj2, jSONBObject);
                }
            }
            i++;
        }
        jSONReader.next();
        return buildFunction != null ? buildFunction.apply(map2) : map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0178  */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        int i;
        int i2;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        char c;
        Object object;
        Map map5;
        Object obj2;
        Object objPut;
        Map map6;
        Map innerMap;
        Object obj3 = null;
        if (jSONReader.nextIfObjectStart()) {
            i = 0;
        } else if (jSONReader.isTypeRedirect()) {
            jSONReader.setTypeRedirect(false);
            i = 1;
        } else {
            if (jSONReader.nextIfNullOrEmptyString()) {
                return null;
            }
            throw new JSONException(jSONReader.info("expect '{', but '" + jSONReader.current() + DXBindingXConstant.SINGLE_QUOTE));
        }
        JSONReader.Context context = jSONReader.context;
        long j2 = context.features | j;
        if (this.instanceType == HashMap.class) {
            Supplier<Map> objectSupplier = context.getObjectSupplier();
            if (this.mapType == Map.class && objectSupplier != null) {
                map6 = objectSupplier.get();
                innerMap = TypeUtils.getInnerMap(map6);
            } else {
                map6 = new HashMap();
                innerMap = null;
            }
            i2 = i;
            map = map6;
            map2 = innerMap;
        } else {
            i2 = i;
            map = (Map) createInstance(j2);
            map2 = null;
        }
        while (!jSONReader.nextIfObjectEnd() && !jSONReader.isEnd()) {
            if (jSONReader.nextIfNull()) {
                if (!jSONReader.nextIfMatch(':')) {
                    throw new JSONException(jSONReader.info("illegal json"));
                }
                map3 = map;
                obj2 = obj3;
                map4 = map2;
            } else {
                if (this.keyType == String.class) {
                    object = jSONReader.readFieldName();
                    if (i2 == 0 && (JSONReader.Feature.SupportAutoType.mask & j2) != 0 && object.equals(getTypeKey())) {
                        map3 = map;
                        map4 = map2;
                        ObjectReader objectReaderAutoType = jSONReader.getObjectReaderAutoType(jSONReader.readTypeHashCode(), this.mapType, j);
                        if (objectReaderAutoType != null && (objectReaderAutoType instanceof ObjectReaderImplMap) && !map3.getClass().equals(((ObjectReaderImplMap) objectReaderAutoType).instanceType)) {
                            map5 = (Map) objectReaderAutoType.createInstance(j);
                            map = map5;
                            i2++;
                            map2 = map4;
                            obj3 = null;
                        }
                    } else {
                        map3 = map;
                        map4 = map2;
                        if (object == null) {
                            object = jSONReader.readString();
                            if (!jSONReader.nextIfMatch(':')) {
                                throw new JSONException(jSONReader.info("illegal json"));
                            }
                        }
                        obj2 = object;
                    }
                } else {
                    map3 = map;
                    map4 = map2;
                    if (i2 == 0 && jSONReader.isEnabled(JSONReader.Feature.SupportAutoType) && jSONReader.current() == '\"') {
                        Type type2 = this.keyType;
                        if (!(type2 instanceof Class) || !Enum.class.isAssignableFrom((Class) type2)) {
                            String fieldName = jSONReader.readFieldName();
                            if (fieldName.equals(getTypeKey())) {
                                ObjectReader objectReaderAutoType2 = jSONReader.getObjectReaderAutoType(jSONReader.readTypeHashCode(), this.mapType, j);
                                if (objectReaderAutoType2 != null && (objectReaderAutoType2 instanceof ObjectReaderImplMap) && !map3.getClass().equals(((ObjectReaderImplMap) objectReaderAutoType2).instanceType)) {
                                    map5 = (Map) objectReaderAutoType2.createInstance(j);
                                    map = map5;
                                }
                            } else {
                                object = TypeUtils.cast(fieldName, this.keyType);
                                obj2 = object;
                            }
                        }
                    } else {
                        ObjectReader objectReader = this.keyObjectReader;
                        if (objectReader != null) {
                            c = ':';
                            object = objectReader.readObject(jSONReader, null, null, 0L);
                        } else {
                            c = ':';
                            object = jSONReader.read(this.keyType);
                        }
                        if (i2 != 0 || (JSONReader.Feature.SupportAutoType.mask & j2) == 0 || !object.equals(getTypeKey())) {
                            jSONReader.nextIfMatch(c);
                            obj2 = object;
                        }
                    }
                    i2++;
                    map2 = map4;
                    obj3 = null;
                }
                map = map3;
                i2++;
                map2 = map4;
                obj3 = null;
            }
            if (this.valueObjectReader == null) {
                this.valueObjectReader = context.provider.getObjectReader(this.valueType, (JSONReader.Feature.FieldBased.mask & j2) != 0);
            }
            Object object2 = this.valueObjectReader.readObject(jSONReader, this.valueType, obj, 0L);
            if (object2 != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) == 0) {
                if (map4 != null) {
                    objPut = map4.put(obj2, object2);
                } else {
                    objPut = map3.put(obj2, object2);
                }
                if (objPut != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & j2) != 0) {
                    if (objPut instanceof Collection) {
                        ((Collection) objPut).add(object2);
                        map3.put(obj2, objPut);
                    } else {
                        map3.put(obj2, JSONArray.m1891of(objPut, object2));
                    }
                }
            }
            map = map3;
            i2++;
            map2 = map4;
            obj3 = null;
        }
        Map map7 = map;
        jSONReader.nextIfComma();
        Function function = this.builder;
        return function != null ? function.apply(map7) : map7;
    }
}
