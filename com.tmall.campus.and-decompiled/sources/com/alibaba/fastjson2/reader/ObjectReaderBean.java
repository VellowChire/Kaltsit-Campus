package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ObjectReaderBean<T> implements ObjectReader<T> {
    public JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler;
    public final Function buildFunction;
    public final Supplier<T> creator;
    public FieldReader extraFieldReader;
    public final long features;
    public boolean hasDefaultValue;
    public final Class objectClass;
    public final boolean serializable;
    public String typeName;
    public long typeNameHash;

    public void initStringFieldAsEmpty(Object obj) {
    }

    public ObjectReaderBean(Class cls, Supplier<T> supplier, String str, long j, Function function) {
        this.objectClass = cls;
        this.creator = supplier;
        this.buildFunction = function;
        this.features = j;
        this.typeName = str;
        this.typeNameHash = str != null ? Fnv.hashCode64(str) : 0L;
        this.serializable = cls != null && Serializable.class.isAssignableFrom(cls);
    }

    public String getTypeName() {
        Class cls;
        if (this.typeName == null && (cls = this.objectClass) != null) {
            this.typeName = TypeUtils.getTypeName(cls);
        }
        return this.typeName;
    }

    public long getTypeNameHash() {
        String typeName;
        if (this.typeNameHash == 0 && (typeName = getTypeName()) != null) {
            this.typeNameHash = Fnv.hashCode64(typeName);
        }
        return this.typeNameHash;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class<T> getObjectClass() {
        return this.objectClass;
    }

    public T processObjectInputSingleItemArray(JSONReader jSONReader, Type type, Object obj, long j) {
        String str = "expect {, but [, class " + this.typeName;
        if (obj != null) {
            str = str + ", parent fieldName " + obj;
        }
        String strInfo = jSONReader.info(str);
        if ((jSONReader.features(j) & JSONReader.Feature.SupportSmartMatch.mask) != 0) {
            if (type == null) {
                type = this.objectClass;
            }
            List array = jSONReader.readArray(type);
            if (array.size() == 1) {
                return (T) array.get(0);
            }
            if (array.size() == 0) {
                return null;
            }
            if (array.size() == 1) {
                return (T) array.get(0);
            }
        }
        throw new JSONException(strInfo);
    }

    public void processExtra(JSONReader jSONReader, Object obj, long j) {
        FieldReader fieldReaderLCase;
        FieldReader fieldReader = this.extraFieldReader;
        if (fieldReader != null && obj != null) {
            fieldReader.processExtra(jSONReader, obj);
            return;
        }
        if ((jSONReader.features(j) & JSONReader.Feature.SupportSmartMatch.mask) != 0) {
            String fieldName = jSONReader.getFieldName();
            if (fieldName.startsWith("is", 0) && (fieldReaderLCase = getFieldReaderLCase(Fnv.hashCode64LCase(fieldName.substring(2)))) != null && fieldReaderLCase.fieldClass == Boolean.class) {
                fieldReaderLCase.readFieldValue(jSONReader, obj);
                return;
            }
        }
        jSONReader.context.getClass();
        if ((jSONReader.features(j) & JSONReader.Feature.ErrorOnUnknownProperties.mask) != 0) {
            throw new JSONException("Unknown Property " + jSONReader.getFieldName());
        }
        jSONReader.skipValue();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public void acceptExtra(Object obj, String str, Object obj2, long j) {
        FieldReader fieldReader = this.extraFieldReader;
        if (fieldReader != null && obj != null) {
            fieldReader.acceptExtra(obj, str, obj2);
        } else {
            if ((j & JSONReader.Feature.ErrorOnUnknownProperties.mask) == 0) {
                return;
            }
            throw new JSONException("Unknown Property " + str);
        }
    }

    public final ObjectReader checkAutoType(JSONReader jSONReader, Class cls, long j) {
        if (!jSONReader.nextIfMatchTypedAny()) {
            return null;
        }
        long typeHashCode = jSONReader.readTypeHashCode();
        JSONReader.Context context = jSONReader.context;
        long jFeatures = jSONReader.features(this.features | j);
        JSONReader.AutoTypeBeforeHandler contextAutoTypeBeforeHandler = context.getContextAutoTypeBeforeHandler();
        if (contextAutoTypeBeforeHandler != null) {
            Class clsApply = contextAutoTypeBeforeHandler.apply(typeHashCode, (Class<?>) cls, j);
            if (clsApply == null) {
                String string = jSONReader.getString();
                Class<?> clsApply2 = contextAutoTypeBeforeHandler.apply(string, (Class<?>) cls, j);
                if (clsApply2 == null || cls.isAssignableFrom(clsApply2)) {
                    clsApply = clsApply2;
                } else {
                    if ((jSONReader.features(j) & JSONReader.Feature.IgnoreAutoTypeNotMatch.mask) == 0) {
                        throw new JSONException("type not match. " + string + " -> " + cls.getName());
                    }
                    clsApply = cls;
                }
            }
            return context.getObjectReader(clsApply);
        }
        ObjectReader objectReaderAutoType = jSONReader.getObjectReaderAutoType(typeHashCode, cls, j);
        if (objectReaderAutoType == null) {
            throw new JSONException(jSONReader.info("auotype not support"));
        }
        Class<T> objectClass = objectReaderAutoType.getObjectClass();
        if (cls == null || objectClass == null || cls.isAssignableFrom(objectClass)) {
            if (typeHashCode == getTypeNameHash()) {
                return this;
            }
            if ((JSONReader.Feature.SupportAutoType.mask & jFeatures) == 0) {
                return null;
            }
            return objectReaderAutoType;
        }
        if ((JSONReader.Feature.IgnoreAutoTypeNotMatch.mask & jFeatures) == 0) {
            throw new JSONException("type not match. " + this.typeName + " -> " + cls.getName());
        }
        return context.getObjectReader(cls);
    }

    public void readObject(JSONReader jSONReader, Object obj, long j) {
        if (jSONReader.nextIfNull()) {
            jSONReader.nextIfComma();
            return;
        }
        if (!jSONReader.nextIfObjectStart()) {
            throw new JSONException(jSONReader.info());
        }
        while (!jSONReader.nextIfObjectEnd()) {
            FieldReader fieldReader = getFieldReader(jSONReader.readFieldNameHashCode());
            if (fieldReader == null && jSONReader.isSupportSmartMatch(getFeatures() | j)) {
                fieldReader = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
            }
            if (fieldReader == null) {
                processExtra(jSONReader, obj, j);
            } else {
                fieldReader.readFieldValue(jSONReader, obj);
            }
        }
        jSONReader.nextIfComma();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00f9  */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        T t;
        long j2;
        ObjectReader objectReaderAutoType;
        String string;
        Class<?> clsApply;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, j);
        }
        if (jSONReader.nextIfNullOrEmptyString()) {
            jSONReader.nextIfComma();
            return null;
        }
        long jFeatures = jSONReader.features(getFeatures() | j);
        long j3 = 0;
        if (jSONReader.isArray()) {
            if ((JSONReader.Feature.SupportArrayToBean.mask & jFeatures) != 0) {
                return readArrayMappingObject(jSONReader, type, obj, j);
            }
            return processObjectInputSingleItemArray(jSONReader, type, obj, jFeatures);
        }
        if (!jSONReader.nextIfObjectStart()) {
            char cCurrent = jSONReader.current();
            if (cCurrent == 't' || cCurrent == 'f') {
                jSONReader.readBoolValue();
                return null;
            }
            if (cCurrent != '\"' && cCurrent != '\'' && cCurrent != '}') {
                throw new JSONException(jSONReader.info());
            }
        }
        int i = 0;
        T tCreateInstance = null;
        while (!jSONReader.nextIfObjectEnd()) {
            JSONReader.Context context = jSONReader.context;
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            JSONReader.AutoTypeBeforeHandler contextAutoTypeBeforeHandler = this.autoTypeBeforeHandler;
            if (contextAutoTypeBeforeHandler == null) {
                contextAutoTypeBeforeHandler = context.getContextAutoTypeBeforeHandler();
            }
            if (i == 0 && fieldNameHashCode == getTypeKeyHash()) {
                t = tCreateInstance;
                long features = context.features | getFeatures() | j;
                j2 = jFeatures;
                if ((JSONReader.Feature.SupportAutoType.mask & features) != j3 || contextAutoTypeBeforeHandler != null) {
                    long typeHashCode = jSONReader.readTypeHashCode();
                    if (contextAutoTypeBeforeHandler != null) {
                        ObjectReader objectReader = (contextAutoTypeBeforeHandler.apply(typeHashCode, this.objectClass, features) != null || (clsApply = contextAutoTypeBeforeHandler.apply(jSONReader.getString(), this.objectClass, features)) == null) ? null : context.getObjectReader(clsApply);
                        if (objectReader == null) {
                            objectReader = autoType(context, typeHashCode);
                        }
                        if (objectReader == null) {
                            string = jSONReader.getString();
                            objectReaderAutoType = context.getObjectReaderAutoType(string, this.objectClass, features);
                            if (objectReaderAutoType == null) {
                                throw new JSONException(jSONReader.info("No suitable ObjectReader found for" + string));
                            }
                        } else {
                            objectReaderAutoType = objectReader;
                            string = null;
                        }
                        if (objectReaderAutoType != this) {
                            FieldReader fieldReader = objectReaderAutoType.getFieldReader(fieldNameHashCode);
                            if (fieldReader != null && string == null) {
                                string = jSONReader.getString();
                            }
                            T t2 = (T) objectReaderAutoType.readObject(jSONReader, null, null, getFeatures() | j);
                            if (fieldReader != null) {
                                fieldReader.accept(t2, string);
                            }
                            return t2;
                        }
                        tCreateInstance = t;
                    }
                }
                i++;
                jFeatures = j2;
                j3 = 0;
            } else {
                t = tCreateInstance;
                j2 = jFeatures;
            }
            FieldReader fieldReader2 = getFieldReader(fieldNameHashCode);
            if (fieldReader2 == null && jSONReader.isSupportSmartMatch(getFeatures() | j)) {
                fieldReader2 = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
            }
            tCreateInstance = t == null ? createInstance(jSONReader.context.features | j) : t;
            if (fieldReader2 == null) {
                processExtra(jSONReader, tCreateInstance, j);
            } else {
                fieldReader2.readFieldValue(jSONReader, tCreateInstance);
            }
            i++;
            jFeatures = j2;
            j3 = 0;
        }
        if (tCreateInstance == null && (tCreateInstance = createInstance(j | jSONReader.context.features)) != null && (JSONReader.Feature.InitStringFieldAsEmpty.mask & jFeatures) != j3) {
            initStringFieldAsEmpty(tCreateInstance);
        }
        jSONReader.nextIfComma();
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? (T) buildFunction.apply(tCreateInstance) : tCreateInstance;
    }

    public void setAutoTypeBeforeHandler(JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler) {
        this.autoTypeBeforeHandler = autoTypeBeforeHandler;
    }
}
