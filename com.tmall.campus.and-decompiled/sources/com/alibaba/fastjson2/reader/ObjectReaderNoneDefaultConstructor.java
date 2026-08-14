package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderNoneDefaultConstructor<T> extends ObjectReaderAdapter<T> {
    public final Function<Map<Long, Object>, T> creator;
    public final String[] paramNames;
    public final FieldReader[] setterFieldReaders;

    public ObjectReaderNoneDefaultConstructor(Class cls, String str, String str2, long j, Function<Map<Long, Object>, T> function, String[] strArr, FieldReader[] fieldReaderArr, FieldReader[] fieldReaderArr2, Class[] clsArr, String[] strArr2) {
        super(cls, str, str2, j, null, null, clsArr, strArr2, null, concat(fieldReaderArr, fieldReaderArr2));
        this.paramNames = strArr;
        this.creator = function;
        this.setterFieldReaders = fieldReaderArr2;
    }

    public static FieldReader[] concat(FieldReader[] fieldReaderArr, FieldReader[] fieldReaderArr2) {
        if (fieldReaderArr2 == null) {
            return fieldReaderArr;
        }
        int length = fieldReaderArr.length;
        FieldReader[] fieldReaderArr3 = (FieldReader[]) Arrays.copyOf(fieldReaderArr, fieldReaderArr2.length + length);
        System.arraycopy(fieldReaderArr2, 0, fieldReaderArr3, length, fieldReaderArr2.length);
        return fieldReaderArr3;
    }

    public T createInstanceNoneDefaultConstructor(Map<Long, Object> map) {
        return this.creator.apply(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReaderNoneDefaultConstructor, com.alibaba.fastjson2.reader.ObjectReaderNoneDefaultConstructor<T>] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.Map] */
    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        ?? EmptyMap;
        ObjectReader objectReaderCheckAutoType;
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        byte type2 = jSONReader.getType();
        HashMap map = null;
        if (type2 == -81) {
            jSONReader.next();
            return null;
        }
        if (type2 == -110 && (objectReaderCheckAutoType = jSONReader.checkAutoType(this.objectClass, getTypeNameHash(), this.features | j)) != null && objectReaderCheckAutoType != this) {
            return (T) objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        int i = 0;
        if (jSONReader.isArray()) {
            if (jSONReader.isSupportBeanArray()) {
                int iStartArray = jSONReader.startArray();
                int i2 = 0;
                EmptyMap = 0;
                while (i2 < iStartArray) {
                    FieldReader fieldReader = this.fieldReaders[i2];
                    Object fieldValue = fieldReader.readFieldValue(jSONReader);
                    if (EmptyMap == 0) {
                        EmptyMap = new LinkedHashMap();
                    }
                    EmptyMap.put(Long.valueOf(fieldReader.fieldNameHash), fieldValue);
                    i2++;
                    EmptyMap = EmptyMap;
                }
            } else {
                throw new JSONException(jSONReader.info("expect object, but " + JSONB.typeName(jSONReader.getType())));
            }
        } else {
            jSONReader.nextIfObjectStart();
            int i3 = 0;
            HashMap map2 = null;
            EmptyMap = 0;
            while (!jSONReader.nextIfObjectEnd()) {
                long fieldNameHashCode = jSONReader.readFieldNameHashCode();
                if (fieldNameHashCode != 0) {
                    if (fieldNameHashCode == 435678704704L && i3 == 0) {
                        long typeHashCode = jSONReader.readTypeHashCode();
                        JSONReader.Context context = jSONReader.context;
                        ObjectReader objectReaderAutoType = context.getObjectReaderAutoType(typeHashCode);
                        if (objectReaderAutoType == null) {
                            String string = jSONReader.getString();
                            ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(string, this.objectClass);
                            if (objectReaderAutoType2 == null) {
                                throw new JSONException(jSONReader.info("auotype not support : " + string));
                            }
                            objectReaderAutoType = objectReaderAutoType2;
                        }
                        T t = (T) objectReaderAutoType.readJSONBObject(jSONReader, type, obj, j);
                        jSONReader.nextIfComma();
                        return t;
                    }
                    FieldReader fieldReader2 = getFieldReader(fieldNameHashCode);
                    if (fieldReader2 == null) {
                        processExtra(jSONReader, null, j);
                    } else if (jSONReader.isReference()) {
                        jSONReader.next();
                        String string2 = jSONReader.readString();
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(Long.valueOf(fieldNameHashCode), string2);
                    } else {
                        Object fieldValue2 = fieldReader2.readFieldValue(jSONReader);
                        EmptyMap = EmptyMap;
                        if (EmptyMap == 0) {
                            EmptyMap = new LinkedHashMap();
                        }
                        EmptyMap.put(Long.valueOf(fieldReader2.fieldNameHash), fieldValue2);
                    }
                }
                i3++;
                EmptyMap = EmptyMap;
            }
            map = map2;
        }
        if (EmptyMap == 0) {
            EmptyMap = Collections.emptyMap();
        }
        T t2 = (T) createInstanceNoneDefaultConstructor(EmptyMap);
        if (this.setterFieldReaders != null) {
            while (true) {
                FieldReader[] fieldReaderArr = this.setterFieldReaders;
                if (i >= fieldReaderArr.length) {
                    break;
                }
                FieldReader fieldReader3 = fieldReaderArr[i];
                fieldReader3.accept(t2, EmptyMap.get(Long.valueOf(fieldReader3.fieldNameHash)));
                i++;
            }
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Long l = (Long) entry.getKey();
                String str = (String) entry.getValue();
                FieldReader fieldReader4 = getFieldReader(l.longValue());
                if ("..".equals(str)) {
                    fieldReader4.accept(t2, t2);
                } else {
                    fieldReader4.addResolveTask(jSONReader, t2, str);
                }
            }
        }
        return t2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReader
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        LinkedHashMap linkedHashMap;
        long j2;
        ObjectReader objectReaderAutoType;
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        LinkedHashMap linkedHashMap2 = null;
        int i = 0;
        if (jSONReader.isSupportBeanArray(this.features | j) && jSONReader.nextIfArrayStart()) {
            while (true) {
                FieldReader[] fieldReaderArr = this.fieldReaders;
                if (i >= fieldReaderArr.length) {
                    break;
                }
                Object fieldValue = fieldReaderArr[i].readFieldValue(jSONReader);
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                linkedHashMap2.put(Long.valueOf(this.fieldReaders[i].fieldNameHash), fieldValue);
                i++;
                linkedHashMap2 = linkedHashMap2;
            }
            if (!jSONReader.nextIfArrayEnd()) {
                throw new JSONException(jSONReader.info("array not end, " + jSONReader.current()));
            }
            jSONReader.nextIfComma();
            Map<Long, Object> mapEmptyMap = linkedHashMap2;
            if (linkedHashMap2 == null) {
                mapEmptyMap = Collections.emptyMap();
            }
            return createInstanceNoneDefaultConstructor(mapEmptyMap);
        }
        if (!jSONReader.nextIfObjectStart()) {
            if (jSONReader.isTypeRedirect()) {
                jSONReader.setTypeRedirect(false);
            } else if (jSONReader.nextIfNullOrEmptyString()) {
                return null;
            }
        }
        JSONReader.Context context = jSONReader.context;
        long j3 = this.features | j | context.features;
        LinkedHashMap linkedHashMap3 = null;
        int i2 = 0;
        while (!jSONReader.nextIfObjectEnd()) {
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            if (fieldNameHashCode != 0) {
                if (fieldNameHashCode == this.typeKeyHashCode && i2 == 0) {
                    long typeHashCode = jSONReader.readTypeHashCode();
                    if (typeHashCode != getTypeNameHash()) {
                        if ((JSONReader.Feature.SupportAutoType.mask & j3) != 0) {
                            objectReaderAutoType = jSONReader.getObjectReaderAutoType(typeHashCode, this.objectClass, this.features);
                        } else {
                            objectReaderAutoType = context.getObjectReaderAutoType(jSONReader.getString(), this.objectClass);
                        }
                        if (objectReaderAutoType == null) {
                            objectReaderAutoType = context.getObjectReaderAutoType(jSONReader.getString(), this.objectClass, this.features);
                        }
                        if (objectReaderAutoType != null) {
                            T t = (T) objectReaderAutoType.readObject(jSONReader, type, obj, 0L);
                            jSONReader.nextIfComma();
                            return t;
                        }
                    } else {
                        continue;
                    }
                } else {
                    FieldReader fieldReader = getFieldReader(fieldNameHashCode);
                    if (fieldReader == null && (JSONReader.Feature.SupportSmartMatch.mask & j3) != 0) {
                        fieldReader = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
                    }
                    if (fieldReader == null) {
                        processExtra(jSONReader, null, j);
                    } else {
                        Object fieldValue2 = fieldReader.readFieldValue(jSONReader);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        LinkedHashMap linkedHashMap4 = linkedHashMap3;
                        if (fieldReader instanceof FieldReaderObjectParam) {
                            j2 = ((FieldReaderObjectParam) fieldReader).paramNameHash;
                        } else {
                            j2 = fieldReader.fieldNameHash;
                        }
                        linkedHashMap4.put(Long.valueOf(j2), fieldValue2);
                        linkedHashMap3 = linkedHashMap4;
                    }
                }
            }
            i2++;
        }
        if (this.hasDefaultValue) {
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap();
            }
            linkedHashMap = linkedHashMap3;
            for (FieldReader fieldReader2 : this.fieldReaders) {
                if (fieldReader2.defaultValue != null && linkedHashMap.get(Long.valueOf(fieldReader2.fieldNameHash)) == null) {
                    linkedHashMap.put(Long.valueOf(fieldReader2.fieldNameHash), fieldReader2.defaultValue);
                }
            }
        } else {
            linkedHashMap = linkedHashMap3;
        }
        T tApply = this.creator.apply(linkedHashMap == null ? Collections.emptyMap() : linkedHashMap);
        if (this.setterFieldReaders != null && linkedHashMap != null) {
            while (true) {
                FieldReader[] fieldReaderArr2 = this.setterFieldReaders;
                if (i >= fieldReaderArr2.length) {
                    break;
                }
                FieldReader fieldReader3 = fieldReaderArr2[i];
                Object obj2 = linkedHashMap.get(Long.valueOf(fieldReader3.fieldNameHash));
                if (obj2 != null) {
                    fieldReader3.accept(tApply, obj2);
                }
                i++;
            }
        }
        jSONReader.nextIfComma();
        return tApply;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(Collection collection) {
        long j;
        Function typeConvert;
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            FieldReader[] fieldReaderArr = this.fieldReaders;
            if (i >= fieldReaderArr.length) {
                break;
            }
            FieldReader fieldReader = fieldReaderArr[i];
            if (next != null) {
                Class<?> cls = next.getClass();
                Class<?> cls2 = fieldReader.fieldClass;
                Type type = fieldReader.fieldType;
                if (!(type instanceof Class)) {
                    next = TypeUtils.cast(next, type, objectReaderProvider);
                } else if (cls != cls2 && (typeConvert = objectReaderProvider.getTypeConvert(cls, cls2)) != 0) {
                    next = typeConvert.apply(next);
                }
            }
            if (fieldReader instanceof FieldReaderObjectParam) {
                j = ((FieldReaderObjectParam) fieldReader).paramNameHash;
            } else {
                j = fieldReader.fieldNameHash;
            }
            linkedHashMap.put(Long.valueOf(j), next);
            i++;
        }
        return createInstanceNoneDefaultConstructor(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.alibaba.fastjson2.reader.ObjectReader, com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReaderNoneDefaultConstructor, com.alibaba.fastjson2.reader.ObjectReaderNoneDefaultConstructor<T>] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.alibaba.fastjson2.function.Function] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.alibaba.fastjson2.function.Function] */
    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(Map map, long j) {
        long j2;
        Class<?> cls;
        Class<?> cls2;
        ?? typeConvert;
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        Object obj = map.get(getTypeKey());
        ?? EmptyMap = 0;
        if (obj instanceof String) {
            String str = (String) obj;
            ObjectReader objectReaderAutoType = (JSONReader.Feature.SupportAutoType.mask & j) != 0 ? autoType(objectReaderProvider, Fnv.hashCode64(str)) : null;
            if (objectReaderAutoType == null) {
                objectReaderAutoType = objectReaderProvider.getObjectReader(str, getObjectClass(), getFeatures() | j);
            }
            if (objectReaderAutoType != this && objectReaderAutoType != null) {
                return (T) objectReaderAutoType.createInstance(map, j);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            FieldReader fieldReader = getFieldReader(string);
            if (fieldReader != null) {
                if (value != null && (cls = value.getClass()) != (cls2 = fieldReader.fieldClass) && (typeConvert = objectReaderProvider.getTypeConvert(cls, cls2)) != 0) {
                    value = typeConvert.apply(value);
                }
                if (EmptyMap == 0) {
                    EmptyMap = new LinkedHashMap();
                }
                if (fieldReader instanceof FieldReaderObjectParam) {
                    j2 = ((FieldReaderObjectParam) fieldReader).paramNameHash;
                } else {
                    j2 = fieldReader.fieldNameHash;
                }
                EmptyMap.put(Long.valueOf(j2), value);
            }
        }
        if (EmptyMap == 0) {
            EmptyMap = Collections.emptyMap();
        }
        T t = (T) createInstanceNoneDefaultConstructor(EmptyMap);
        int i = 0;
        while (true) {
            FieldReader[] fieldReaderArr = this.setterFieldReaders;
            if (i >= fieldReaderArr.length) {
                return t;
            }
            FieldReader fieldReader2 = fieldReaderArr[i];
            Object objCreateInstance = map.get(fieldReader2.fieldName);
            if (objCreateInstance != null) {
                Class<?> cls3 = objCreateInstance.getClass();
                Class<?> cls4 = fieldReader2.fieldClass;
                Type type = fieldReader2.fieldType;
                if (cls3 != cls4) {
                    ?? typeConvert2 = objectReaderProvider.getTypeConvert(cls3, cls4);
                    if (!(type instanceof Class)) {
                        objCreateInstance = TypeUtils.cast(objCreateInstance, type, objectReaderProvider);
                    } else if (typeConvert2 != 0) {
                        objCreateInstance = typeConvert2.apply(objCreateInstance);
                    } else if (objCreateInstance instanceof Map) {
                        objCreateInstance = fieldReader2.getObjectReader(JSONFactory.createReadContext(objectReaderProvider, new JSONReader.Feature[0])).createInstance((Map) objCreateInstance, fieldReader2.features | j);
                    }
                }
                fieldReader2.accept(t, objCreateInstance);
            }
            i++;
        }
    }
}
