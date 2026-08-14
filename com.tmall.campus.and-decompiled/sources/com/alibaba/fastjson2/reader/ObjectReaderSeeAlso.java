package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderSeeAlso<T> extends ObjectReaderAdapter<T> {
    public ObjectReaderSeeAlso(Class cls, Supplier<T> supplier, String str, Class[] clsArr, String[] strArr, Class cls2, FieldReader... fieldReaderArr) {
        super(cls, str, null, JSONReader.Feature.SupportAutoType.mask, supplier, null, clsArr, strArr, cls2, fieldReaderArr);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(long j) {
        Supplier<T> supplier = this.creator;
        if (supplier == null) {
            return null;
        }
        return supplier.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017e  */
    @Override // com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        int i;
        Number number;
        String string;
        long j2;
        ObjectReader objectReaderAutoType;
        ObjectReader objectReaderAutoType2;
        String string2;
        Class cls;
        Class<?> clsApply;
        T t;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, j);
        }
        if (!this.serializable) {
            jSONReader.errorOnNoneSerializable(this.objectClass);
        }
        if (jSONReader.nextIfNull()) {
            jSONReader.nextIfComma();
            return null;
        }
        int i2 = 0;
        if (jSONReader.isString()) {
            long valueHashCode = jSONReader.readValueHashCode();
            Class[] clsArr = this.seeAlso;
            int length = clsArr.length;
            while (i2 < length) {
                Class cls2 = clsArr[i2];
                if (Enum.class.isAssignableFrom(cls2)) {
                    ObjectReader objectReader = jSONReader.getObjectReader(cls2);
                    if (objectReader instanceof ObjectReaderImplEnum) {
                        t = (T) ((ObjectReaderImplEnum) objectReader).getEnumByHashCode(valueHashCode);
                    } else {
                        t = objectReader instanceof ObjectReaderImplEnum2X4 ? (T) ((ObjectReaderImplEnum2X4) objectReader).getEnumByHashCode(valueHashCode) : null;
                    }
                    if (t != null) {
                        return t;
                    }
                }
                i2++;
            }
            throw new JSONException(jSONReader.info("not support input " + jSONReader.getString()));
        }
        JSONReader.SavePoint savePointMark = jSONReader.mark();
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
        T tCreateInstance = null;
        while (!jSONReader.nextIfObjectEnd()) {
            JSONReader.Context context = jSONReader.context;
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            JSONReader.AutoTypeBeforeHandler contextAutoTypeBeforeHandler = context.getContextAutoTypeBeforeHandler();
            if (fieldNameHashCode == getTypeKeyHash()) {
                i = i2;
                long features = context.features | getFeatures() | j;
                if ((JSONReader.Feature.SupportAutoType.mask & features) != j3 || contextAutoTypeBeforeHandler != null) {
                    long typeHashCode = jSONReader.readTypeHashCode();
                    if (typeHashCode == -1 && jSONReader.isNumber()) {
                        Number number2 = jSONReader.readNumber();
                        String string3 = number2.toString();
                        number = number2;
                        string = string3;
                        typeHashCode = Fnv.hashCode64(string3);
                    } else {
                        number = null;
                        string = null;
                    }
                    T t2 = tCreateInstance;
                    if (contextAutoTypeBeforeHandler != null) {
                        j2 = typeHashCode;
                        if (contextAutoTypeBeforeHandler.apply(j2, this.objectClass, features) == null && (clsApply = contextAutoTypeBeforeHandler.apply(jSONReader.getString(), this.objectClass, features)) != null) {
                            objectReaderAutoType = context.getObjectReader(clsApply);
                        }
                        if (objectReaderAutoType == null) {
                            objectReaderAutoType = autoType(context, j2);
                        }
                        if (objectReaderAutoType != null) {
                            string2 = jSONReader.getString();
                            objectReaderAutoType2 = context.getObjectReaderAutoType(string2, this.objectClass, features);
                            if (objectReaderAutoType2 == null && (cls = this.seeAlsoDefault) != null) {
                                objectReaderAutoType2 = context.getObjectReader(cls);
                            }
                            if (objectReaderAutoType2 == null) {
                                throw new JSONException(jSONReader.info("No suitable ObjectReader found for" + string2));
                            }
                        } else {
                            objectReaderAutoType2 = objectReaderAutoType;
                            string2 = null;
                        }
                        if (objectReaderAutoType2 == this) {
                            FieldReader fieldReader = objectReaderAutoType2.getFieldReader(fieldNameHashCode);
                            if (fieldReader == null || string2 != null) {
                                string = string2;
                            } else if (string == null) {
                                string = jSONReader.getString();
                            }
                            if (i != 0) {
                                jSONReader.reset(savePointMark);
                            }
                            T t3 = (T) objectReaderAutoType2.readObject(jSONReader, type, obj, getFeatures() | j);
                            if (fieldReader != null) {
                                if (number != null) {
                                    fieldReader.accept(t3, number);
                                } else {
                                    fieldReader.accept(t3, string);
                                }
                            }
                            return t3;
                        }
                        tCreateInstance = t2;
                    } else {
                        j2 = typeHashCode;
                    }
                    objectReaderAutoType = null;
                    if (objectReaderAutoType == null) {
                    }
                    if (objectReaderAutoType != null) {
                    }
                    if (objectReaderAutoType2 == this) {
                    }
                }
                i2 = i + 1;
                j3 = 0;
            } else {
                i = i2;
            }
            T t4 = tCreateInstance;
            FieldReader fieldReader2 = getFieldReader(fieldNameHashCode);
            if (fieldReader2 == null && jSONReader.isSupportSmartMatch(getFeatures() | j)) {
                fieldReader2 = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
            }
            tCreateInstance = t4 == null ? createInstance(jSONReader.context.features | j) : t4;
            if (fieldReader2 == null) {
                processExtra(jSONReader, tCreateInstance, j);
            } else {
                fieldReader2.readFieldValue(jSONReader, tCreateInstance);
            }
            i2 = i + 1;
            j3 = 0;
        }
        if (tCreateInstance == null) {
            tCreateInstance = createInstance(j | jSONReader.context.features);
        }
        jSONReader.nextIfComma();
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? (T) buildFunction.apply(tCreateInstance) : tCreateInstance;
    }
}
