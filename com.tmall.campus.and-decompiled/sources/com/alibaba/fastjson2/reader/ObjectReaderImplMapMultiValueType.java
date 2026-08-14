package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.MapMultiValueType;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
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
public class ObjectReaderImplMapMultiValueType implements ObjectReader {
    public final Function builder;
    public final Class instanceType;
    public final Class mapType;
    public final MapMultiValueType multiValueType;

    public ObjectReaderImplMapMultiValueType(MapMultiValueType mapMultiValueType) {
        this.multiValueType = mapMultiValueType;
        Class cls = mapMultiValueType.mapType;
        this.mapType = cls;
        String name = cls.getName();
        if (cls == Map.class || cls == AbstractMap.class || name.equals("java.util.Collections$SingletonMap")) {
            cls = HashMap.class;
        } else if (name.equals("java.util.Collections$UnmodifiableMap")) {
            cls = LinkedHashMap.class;
        } else if (cls == SortedMap.class) {
            cls = TreeMap.class;
        } else if (cls == ConcurrentMap.class) {
            cls = ConcurrentHashMap.class;
        } else if (cls == ConcurrentNavigableMap.class) {
            cls = ConcurrentSkipListMap.class;
        }
        this.instanceType = cls;
        this.builder = null;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        Class cls = this.instanceType;
        if (cls != null && !cls.isInterface()) {
            try {
                return this.instanceType.newInstance();
            } catch (Exception e) {
                throw new JSONException("create map error", e);
            }
        }
        return new HashMap();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Map jSONObject;
        Map map;
        Map map2;
        String str;
        Type type2;
        Object object;
        Object objPut;
        Map map3;
        Map innerMap;
        if (!jSONReader.nextIfObjectStart()) {
            if (jSONReader.nextIfNullOrEmptyString()) {
                return null;
            }
            throw new JSONException(jSONReader.info("expect '{', but '" + jSONReader.current() + DXBindingXConstant.SINGLE_QUOTE));
        }
        JSONReader.Context context = jSONReader.getContext();
        long j2 = context.features | j;
        Class cls = this.instanceType;
        if (cls == HashMap.class) {
            Supplier<Map> objectSupplier = context.getObjectSupplier();
            if (this.mapType == Map.class && objectSupplier != null) {
                map3 = objectSupplier.get();
                innerMap = TypeUtils.getInnerMap(map3);
            } else {
                map3 = new HashMap();
                innerMap = null;
            }
            map = map3;
            map2 = innerMap;
        } else {
            if (cls == JSONObject.class) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = (Map) createInstance(j2);
            }
            map = jSONObject;
            map2 = null;
        }
        Type type3 = null;
        while (!jSONReader.nextIfObjectEnd() && !jSONReader.isEnd()) {
            if (jSONReader.nextIfNull()) {
                if (!jSONReader.nextIfMatch(':')) {
                    throw new JSONException(jSONReader.info("illegal json"));
                }
                type2 = type3;
                str = null;
            } else {
                String fieldName = jSONReader.readFieldName();
                str = fieldName;
                type2 = this.multiValueType.getType(fieldName);
            }
            if (type2 == null) {
                object = jSONReader.readAny();
            } else {
                object = jSONReader.getObjectReader(type2).readObject(jSONReader, type2, obj, 0L);
            }
            if (object != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) == 0) {
                if (map2 != null) {
                    objPut = map2.put(str, object);
                } else {
                    objPut = map.put(str, object);
                }
                if (objPut != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & j2) != 0) {
                    if (objPut instanceof Collection) {
                        ((Collection) objPut).add(object);
                        map.put(str, objPut);
                    } else {
                        map.put(str, JSONArray.m1891of(objPut, object));
                    }
                }
            }
            type3 = type2;
        }
        jSONReader.nextIfComma();
        Function function = this.builder;
        return function != null ? function.apply(map) : map;
    }
}
