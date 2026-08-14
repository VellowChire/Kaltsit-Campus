package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderAdapter<T> extends ObjectReaderBean<T> {
    public final Constructor constructor;
    public final FieldReader[] fieldReaders;
    public final long[] hashCodes;
    public final long[] hashCodesLCase;
    public final short[] mapping;
    public final short[] mappingLCase;
    public final int parameterCount;
    public final Class[] seeAlso;
    public final Class seeAlsoDefault;
    public final Map<Long, Class> seeAlsoMapping;
    public final String[] seeAlsoNames;
    public final String typeKey;
    public final long typeKeyHashCode;

    public ObjectReaderAdapter(Class cls, String str, String str2, long j, Supplier<T> supplier, Function function, FieldReader... fieldReaderArr) {
        this(cls, str, str2, j, supplier, function, null, null, null, fieldReaderArr);
    }

    public ObjectReaderAdapter(Class cls, String str, String str2, long j, Supplier<T> supplier, Function function, Class[] clsArr, String[] strArr, Class cls2, FieldReader... fieldReaderArr) {
        Constructor defaultConstructor;
        FieldReader fieldReader;
        super(cls, supplier, str2, j, function);
        if (supplier instanceof ConstructorSupplier) {
            defaultConstructor = ((ConstructorSupplier) supplier).constructor;
        } else {
            defaultConstructor = cls == null ? null : BeanUtils.getDefaultConstructor(cls, true);
            if (defaultConstructor != null) {
                defaultConstructor.setAccessible(true);
            }
        }
        if (defaultConstructor != null) {
            this.parameterCount = defaultConstructor.getParameterTypes().length;
        } else {
            this.parameterCount = -1;
        }
        this.constructor = defaultConstructor;
        if (str == null || str.isEmpty()) {
            this.typeKey = "@type";
            this.typeKeyHashCode = 435678704704L;
        } else {
            this.typeKey = str;
            this.typeKeyHashCode = Fnv.hashCode64(str);
        }
        this.fieldReaders = fieldReaderArr;
        int length = fieldReaderArr.length;
        long[] jArr = new long[length];
        int length2 = fieldReaderArr.length;
        long[] jArr2 = new long[length2];
        for (int i = 0; i < fieldReaderArr.length; i++) {
            FieldReader fieldReader2 = fieldReaderArr[i];
            jArr[i] = fieldReader2.fieldNameHash;
            jArr2[i] = fieldReader2.fieldNameHashLCase;
            if (fieldReader2.isUnwrapped() && ((fieldReader = this.extraFieldReader) == null || !(fieldReader instanceof FieldReaderAnySetter))) {
                this.extraFieldReader = fieldReader2;
            }
            if (fieldReader2.defaultValue != null) {
                this.hasDefaultValue = true;
            }
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.hashCodes = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.mapping = new short[jArrCopyOf.length];
        for (int i2 = 0; i2 < length; i2++) {
            this.mapping[Arrays.binarySearch(this.hashCodes, jArr[i2])] = (short) i2;
        }
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, length2);
        this.hashCodesLCase = jArrCopyOf2;
        Arrays.sort(jArrCopyOf2);
        this.mappingLCase = new short[jArrCopyOf2.length];
        for (int i3 = 0; i3 < length2; i3++) {
            this.mappingLCase[Arrays.binarySearch(this.hashCodesLCase, jArr2[i3])] = (short) i3;
        }
        this.seeAlso = clsArr;
        if (clsArr != null) {
            this.seeAlsoMapping = new HashMap(clsArr.length);
            this.seeAlsoNames = new String[clsArr.length];
            for (int i4 = 0; i4 < clsArr.length; i4++) {
                Class cls3 = clsArr[i4];
                String simpleName = (strArr == null || strArr.length < i4 + 1) ? null : strArr[i4];
                if (simpleName == null || simpleName.isEmpty()) {
                    simpleName = cls3.getSimpleName();
                }
                this.seeAlsoMapping.put(Long.valueOf(Fnv.hashCode64(simpleName)), cls3);
                this.seeAlsoNames[i4] = simpleName;
            }
        } else {
            this.seeAlsoMapping = null;
            this.seeAlsoNames = null;
        }
        this.seeAlsoDefault = cls2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public final String getTypeKey() {
        return this.typeKey;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public final long getTypeKeyHash() {
        return this.typeKeyHashCode;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public final long getFeatures() {
        return this.features;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public final Function getBuildFunction() {
        return this.buildFunction;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T readArrayMappingObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        jSONReader.nextIfArrayStart();
        T t = this.creator.get();
        int i = 0;
        while (true) {
            FieldReader[] fieldReaderArr = this.fieldReaders;
            if (i >= fieldReaderArr.length) {
                break;
            }
            fieldReaderArr[i].readFieldValue(jSONReader, t);
            i++;
        }
        if (!jSONReader.nextIfArrayEnd()) {
            throw new JSONException(jSONReader.info("array to bean end error"));
        }
        jSONReader.nextIfComma();
        Function function = this.buildFunction;
        return function != null ? (T) function.apply(t) : t;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T readArrayMappingJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        FieldReader[] fieldReaderArr;
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        ObjectReader objectReaderCheckAutoType = checkAutoType(jSONReader, this.objectClass, this.features | j);
        if (objectReaderCheckAutoType != null && objectReaderCheckAutoType != this && objectReaderCheckAutoType.getObjectClass() != this.objectClass) {
            return (T) objectReaderCheckAutoType.readArrayMappingJSONBObject(jSONReader, type, obj, j);
        }
        int iStartArray = jSONReader.startArray();
        T tCreateInstance = createInstance(0L);
        int i = 0;
        while (true) {
            fieldReaderArr = this.fieldReaders;
            if (i >= fieldReaderArr.length) {
                break;
            }
            if (i < iStartArray) {
                fieldReaderArr[i].readFieldValue(jSONReader, tCreateInstance);
            }
            i++;
        }
        for (int length = fieldReaderArr.length; length < iStartArray; length++) {
            jSONReader.skipValue();
        }
        Function function = this.buildFunction;
        return function != null ? (T) function.apply(tCreateInstance) : tCreateInstance;
    }

    public void initDefaultValue(T t) {
        for (FieldReader fieldReader : this.fieldReaders) {
            Object obj = fieldReader.defaultValue;
            if (obj != null) {
                fieldReader.accept(t, obj);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(Collection collection) {
        T tCreateInstance = createInstance(0L);
        int i = 0;
        for (Object obj : collection) {
            FieldReader[] fieldReaderArr = this.fieldReaders;
            if (i >= fieldReaderArr.length) {
                break;
            }
            fieldReaderArr[i].accept(tCreateInstance, obj);
            i++;
        }
        return tCreateInstance;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(long j) {
        T t;
        Constructor constructor = this.constructor;
        if (constructor != null && this.parameterCount == 0) {
            try {
                t = (T) constructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
                throw new JSONException("create instance error, " + this.objectClass, e);
            }
        } else {
            Supplier<T> supplier = this.creator;
            if (supplier == null) {
                throw new JSONException("create instance error, " + this.objectClass);
            }
            t = supplier.get();
        }
        if (this.hasDefaultValue) {
            initDefaultValue(t);
        }
        return t;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public FieldReader getFieldReader(long j) {
        int iBinarySearch = Arrays.binarySearch(this.hashCodes, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.fieldReaders[this.mapping[iBinarySearch]];
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public FieldReader getFieldReaderLCase(long j) {
        int iBinarySearch = Arrays.binarySearch(this.hashCodesLCase, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.fieldReaders[this.mappingLCase[iBinarySearch]];
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.nextIfNull()) {
            return null;
        }
        ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.objectClass, getTypeNameHash(), this.features | j);
        if (objectReaderCheckAutoType != null && objectReaderCheckAutoType.getObjectClass() != this.objectClass) {
            return (T) objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        if (jSONReader.isArray()) {
            if (jSONReader.isSupportBeanArray()) {
                return readArrayMappingJSONBObject(jSONReader, type, obj, j);
            }
            throw new JSONException(jSONReader.info("expect object, but " + JSONB.typeName(jSONReader.getType())));
        }
        jSONReader.nextIfObjectStart();
        int i = 0;
        T tCreateInstance = null;
        while (!jSONReader.nextIfObjectEnd()) {
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            if (fieldNameHashCode == this.typeKeyHashCode && i == 0) {
                long valueHashCode = jSONReader.readValueHashCode();
                JSONReader.Context context = jSONReader.context;
                ObjectReader objectReaderAutoType = autoType(context, valueHashCode);
                if (objectReaderAutoType == null) {
                    String string = jSONReader.getString();
                    ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(string, null);
                    if (objectReaderAutoType2 == null) {
                        throw new JSONException(jSONReader.info("auotype not support : " + string));
                    }
                    objectReaderAutoType = objectReaderAutoType2;
                }
                if (objectReaderAutoType != this) {
                    jSONReader.setTypeRedirect(true);
                    return (T) objectReaderAutoType.readJSONBObject(jSONReader, type, obj, j);
                }
            } else if (fieldNameHashCode != 0) {
                FieldReader fieldReader = getFieldReader(fieldNameHashCode);
                if (fieldReader == null && jSONReader.isSupportSmartMatch(this.features | j)) {
                    fieldReader = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
                }
                if (fieldReader == null) {
                    processExtra(jSONReader, tCreateInstance, j);
                } else {
                    if (tCreateInstance == null) {
                        tCreateInstance = createInstance(jSONReader.context.features | j);
                    }
                    fieldReader.readFieldValue(jSONReader, tCreateInstance);
                }
            }
            i++;
        }
        return tCreateInstance == null ? createInstance(jSONReader.context.features | j) : tCreateInstance;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public ObjectReader autoType(ObjectReaderProvider objectReaderProvider, long j) {
        Map<Long, Class> map = this.seeAlsoMapping;
        if (map != null && map.size() > 0) {
            Class cls = this.seeAlsoMapping.get(Long.valueOf(j));
            if (cls == null) {
                return null;
            }
            return objectReaderProvider.getObjectReader(cls);
        }
        return objectReaderProvider.getObjectReader(j);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public ObjectReader autoType(JSONReader.Context context, long j) {
        Map<Long, Class> map = this.seeAlsoMapping;
        if (map != null && map.size() > 0) {
            Class cls = this.seeAlsoMapping.get(Long.valueOf(j));
            if (cls == null) {
                return null;
            }
            return context.getObjectReader(cls);
        }
        return context.getObjectReaderAutoType(j);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderBean
    public void initStringFieldAsEmpty(Object obj) {
        int i = 0;
        while (true) {
            FieldReader[] fieldReaderArr = this.fieldReaders;
            if (i >= fieldReaderArr.length) {
                return;
            }
            FieldReader fieldReader = fieldReaderArr[i];
            if (fieldReader.fieldClass == String.class) {
                fieldReader.accept(obj, "");
            }
            i++;
        }
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(Map map, long j) {
        ObjectReaderProvider defaultObjectReaderProvider = JSONFactory.getDefaultObjectReaderProvider();
        Object obj = map.get(this.typeKey);
        long j2 = this.features | j;
        if (obj instanceof String) {
            String str = (String) obj;
            ObjectReader objectReaderAutoType = ((JSONReader.Feature.SupportAutoType.mask & j) != 0 || (this instanceof ObjectReaderSeeAlso)) ? autoType(defaultObjectReaderProvider, Fnv.hashCode64(str)) : null;
            if (objectReaderAutoType == null) {
                objectReaderAutoType = defaultObjectReaderProvider.getObjectReader(str, getObjectClass(), j2);
            }
            if (objectReaderAutoType != this && objectReaderAutoType != null) {
                return (T) objectReaderAutoType.createInstance(map, j);
            }
        }
        T tCreateInstance = createInstance(0L);
        if (this.extraFieldReader == null && ((JSONReader.Feature.SupportSmartMatch.mask | JSONReader.Feature.ErrorOnUnknownProperties.mask) & j2) == 0) {
            long j3 = j2 & JSONReader.Feature.FieldBased.mask;
            int i = 0;
            boolean z = j3 != 0;
            while (true) {
                FieldReader[] fieldReaderArr = this.fieldReaders;
                if (i >= fieldReaderArr.length) {
                    break;
                }
                FieldReader fieldReader = fieldReaderArr[i];
                Object obj2 = map.get(fieldReader.fieldName);
                if (obj2 != null) {
                    Class<?> cls = obj2.getClass();
                    Type type = fieldReader.fieldType;
                    if (cls == type) {
                        fieldReader.accept(tCreateInstance, obj2);
                    } else if ((fieldReader instanceof FieldReaderList) && (obj2 instanceof JSONArray)) {
                        fieldReader.accept(tCreateInstance, fieldReader.getObjectReader(defaultObjectReaderProvider).createInstance((JSONArray) obj2));
                    } else if ((obj2 instanceof JSONObject) && type != JSONObject.class) {
                        fieldReader.accept(tCreateInstance, defaultObjectReaderProvider.getObjectReader(type, z).createInstance((JSONObject) obj2, j));
                    } else {
                        fieldReader.acceptAny(tCreateInstance, obj2, j);
                    }
                }
                i++;
            }
        } else {
            for (Map.Entry entry : map.entrySet()) {
                String string = entry.getKey().toString();
                Object value = entry.getValue();
                FieldReader fieldReader2 = getFieldReader(string);
                if (fieldReader2 == null) {
                    acceptExtra(tCreateInstance, string, entry.getValue(), j);
                } else if (value != null && value.getClass() == fieldReader2.fieldType) {
                    fieldReader2.accept(tCreateInstance, value);
                } else {
                    fieldReader2.acceptAny(tCreateInstance, value, j);
                }
            }
        }
        Function function = this.buildFunction;
        return function != null ? (T) function.apply(tCreateInstance) : tCreateInstance;
    }
}
