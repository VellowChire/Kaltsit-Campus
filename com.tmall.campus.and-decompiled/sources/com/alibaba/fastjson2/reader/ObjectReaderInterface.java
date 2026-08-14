package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderInterface<T> extends ObjectReaderAdapter<T> {
    public ObjectReaderInterface(Class cls, String str, String str2, long j, Supplier supplier, Function function, FieldReader[] fieldReaderArr) {
        super(cls, str, str2, j, supplier, function, fieldReaderArr);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.nextIfNull()) {
            return null;
        }
        ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.objectClass, getTypeNameHash(), this.features | j);
        if (objectReaderCheckAutoType != null && objectReaderCheckAutoType.getObjectClass() != this.objectClass) {
            return (T) objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        if (jSONReader.isArray()) {
            if (jSONReader.isSupportBeanArray()) {
                return readArrayMappingJSONBObject(jSONReader, type, obj, j);
            }
            throw new JSONException(jSONReader.info("expect object, but " + JSONB.typeName(jSONReader.getType())));
        }
        jSONReader.nextIfObjectStart();
        JSONObject jSONObject = new JSONObject();
        int i = 0;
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
                    jSONObject.put(jSONReader.getFieldName(), jSONReader.readAny());
                } else {
                    jSONObject.put(fieldReader.fieldName, fieldReader.readFieldValue(jSONReader));
                }
            }
            i++;
        }
        return (T) TypeUtils.newProxyInstance(this.objectClass, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        long j2;
        long j3;
        ObjectReader objectReaderAutoType;
        ObjectReader objectReaderAutoType2;
        String string;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, j);
        }
        if (jSONReader.nextIfNull()) {
            jSONReader.nextIfComma();
            return null;
        }
        if (jSONReader.isArray() && jSONReader.isSupportBeanArray(getFeatures() | j)) {
            return readArrayMappingObject(jSONReader, type, obj, j);
        }
        JSONObject jSONObject = new JSONObject();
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
        while (!jSONReader.nextIfObjectEnd()) {
            JSONReader.Context context = jSONReader.context;
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            JSONReader.AutoTypeBeforeHandler contextAutoTypeBeforeHandler = context.getContextAutoTypeBeforeHandler();
            if (i == 0 && fieldNameHashCode == getTypeKeyHash()) {
                long features = j | getFeatures() | context.features;
                if ((JSONReader.Feature.SupportAutoType.mask & features) != 0 || contextAutoTypeBeforeHandler != null) {
                    long typeHashCode = jSONReader.readTypeHashCode();
                    if (contextAutoTypeBeforeHandler != null) {
                        j2 = typeHashCode;
                        if (contextAutoTypeBeforeHandler.apply(typeHashCode, this.objectClass, features) == null) {
                            j3 = features;
                            Class<?> clsApply = contextAutoTypeBeforeHandler.apply(jSONReader.getString(), this.objectClass, j3);
                            if (clsApply != null) {
                                objectReaderAutoType = context.getObjectReader(clsApply);
                            }
                            if (objectReaderAutoType == null) {
                                objectReaderAutoType = autoType(context, j2);
                            }
                            if (objectReaderAutoType != null) {
                                string = jSONReader.getString();
                                objectReaderAutoType2 = context.getObjectReaderAutoType(string, this.objectClass, j3);
                                if (objectReaderAutoType2 == null) {
                                    throw new JSONException(jSONReader.info("No suitable ObjectReader found for" + string));
                                }
                            } else {
                                objectReaderAutoType2 = objectReaderAutoType;
                                string = null;
                            }
                            if (objectReaderAutoType2 == this) {
                                FieldReader fieldReader = objectReaderAutoType2.getFieldReader(fieldNameHashCode);
                                if (fieldReader != null && string == null) {
                                    string = jSONReader.getString();
                                }
                                T t = (T) objectReaderAutoType2.readObject(jSONReader, null, null, j | getFeatures());
                                if (fieldReader != null) {
                                    fieldReader.accept(t, string);
                                }
                                return t;
                            }
                        } else {
                            j3 = features;
                        }
                    } else {
                        j2 = typeHashCode;
                        j3 = features;
                    }
                    objectReaderAutoType = null;
                    if (objectReaderAutoType == null) {
                    }
                    if (objectReaderAutoType != null) {
                    }
                    if (objectReaderAutoType2 == this) {
                    }
                }
            } else {
                FieldReader fieldReader2 = getFieldReader(fieldNameHashCode);
                if (fieldReader2 == null && jSONReader.isSupportSmartMatch(j | getFeatures())) {
                    fieldReader2 = getFieldReaderLCase(jSONReader.getNameHashCodeLCase());
                }
                if (fieldReader2 == null) {
                    jSONObject.put(jSONReader.getFieldName(), jSONReader.readAny());
                } else {
                    jSONObject.put(fieldReader2.fieldName, fieldReader2.readFieldValue(jSONReader));
                }
            }
            i++;
        }
        jSONReader.nextIfComma();
        T t2 = (T) TypeUtils.newProxyInstance(this.objectClass, jSONObject);
        Function buildFunction = getBuildFunction();
        return buildFunction != null ? (T) buildFunction.apply(t2) : t2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(long j) {
        return (T) TypeUtils.newProxyInstance(this.objectClass, new JSONObject());
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T createInstance(Map map, long j) {
        JSONObject jSONObject;
        if (map instanceof JSONObject) {
            jSONObject = (JSONObject) map;
        } else {
            jSONObject = new JSONObject(map);
        }
        return (T) TypeUtils.newProxyInstance(this.objectClass, jSONObject);
    }
}
