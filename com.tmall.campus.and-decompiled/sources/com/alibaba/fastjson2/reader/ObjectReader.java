package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ObjectReader<T> {
    default void acceptExtra(Object obj, String str, Object obj2, long j) {
    }

    default Function getBuildFunction() {
        return null;
    }

    default long getFeatures() {
        return 0L;
    }

    default FieldReader getFieldReader(long j) {
        return null;
    }

    default FieldReader getFieldReaderLCase(long j) {
        return null;
    }

    default Class<T> getObjectClass() {
        return null;
    }

    default long getTypeKeyHash() {
        return 435678704704L;
    }

    T readObject(JSONReader jSONReader, Type type, Object obj, long j);

    default T createInstance() {
        return createInstance(0L);
    }

    default T createInstance(long j) {
        throw new UnsupportedOperationException();
    }

    default T createInstance(Collection collection) {
        throw new UnsupportedOperationException(getClass().getName());
    }

    default T createInstance(Map map, JSONReader.Feature... featureArr) {
        long j = 0;
        for (JSONReader.Feature feature : featureArr) {
            j |= feature.mask;
        }
        return createInstance(map, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    default T createInstance(Map map, long j) {
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        Object obj = map.get(getTypeKey());
        if (obj instanceof String) {
            String str = (String) obj;
            ObjectReader objectReaderAutoType = ((JSONReader.Feature.SupportAutoType.mask & j) != 0 || (this instanceof ObjectReaderSeeAlso)) ? autoType(objectReaderProvider, Fnv.hashCode64(str)) : null;
            if (objectReaderAutoType == null) {
                objectReaderAutoType = objectReaderProvider.getObjectReader(str, getObjectClass(), getFeatures() | j);
            }
            if (objectReaderAutoType != this && objectReaderAutoType != null) {
                return objectReaderAutoType.createInstance(map, j);
            }
        }
        T tCreateInstance = createInstance(0L);
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            Object value = entry.getValue();
            FieldReader fieldReader = getFieldReader(string);
            if (fieldReader == null) {
                acceptExtra(tCreateInstance, string, entry.getValue(), j);
            } else {
                fieldReader.acceptAny(tCreateInstance, value, j);
            }
        }
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? (T) buildFunction.apply(tCreateInstance) : tCreateInstance;
    }

    default String getTypeKey() {
        return "@type";
    }

    default FieldReader getFieldReader(String str) {
        long jHashCode64 = Fnv.hashCode64(str);
        FieldReader fieldReader = getFieldReader(jHashCode64);
        if (fieldReader != null) {
            return fieldReader;
        }
        long jHashCode64LCase = Fnv.hashCode64LCase(str);
        return jHashCode64LCase != jHashCode64 ? getFieldReaderLCase(jHashCode64LCase) : fieldReader;
    }

    default ObjectReader autoType(JSONReader.Context context, long j) {
        return context.getObjectReaderAutoType(j);
    }

    default ObjectReader autoType(ObjectReaderProvider objectReaderProvider, long j) {
        return objectReaderProvider.getObjectReader(j);
    }

    default T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.isArray() && jSONReader.isSupportBeanArray()) {
            return readArrayMappingJSONBObject(jSONReader, type, obj, j);
        }
        jSONReader.nextIfObjectStart();
        int i = 0;
        T tCreateInstance = null;
        while (!jSONReader.nextIfObjectEnd()) {
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            if (fieldNameHashCode == getTypeKeyHash() && i == 0) {
                long typeHashCode = jSONReader.readTypeHashCode();
                JSONReader.Context context = jSONReader.context;
                ObjectReader objectReaderAutoType = autoType(context, typeHashCode);
                if (objectReaderAutoType == null) {
                    String string = jSONReader.getString();
                    ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(string, null);
                    if (objectReaderAutoType2 == null) {
                        throw new JSONException(jSONReader.info("No suitable ObjectReader found for" + string));
                    }
                    objectReaderAutoType = objectReaderAutoType2;
                }
                if (objectReaderAutoType != this) {
                    return objectReaderAutoType.readJSONBObject(jSONReader, type, obj, j);
                }
            } else if (fieldNameHashCode != 0) {
                FieldReader fieldReader = getFieldReader(fieldNameHashCode);
                if (fieldReader == null && jSONReader.isSupportSmartMatch(getFeatures() | j)) {
                    fieldReader = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
                }
                if (fieldReader == null) {
                    jSONReader.skipValue();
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

    default T readArrayMappingJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        throw new UnsupportedOperationException();
    }

    default T readArrayMappingObject(JSONReader jSONReader, Type type, Object obj, long j) {
        throw new UnsupportedOperationException();
    }

    default T readObject(JSONReader jSONReader) {
        return readObject(jSONReader, null, null, getFeatures());
    }
}
